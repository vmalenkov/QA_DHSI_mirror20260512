package TestEngine;

import utility.ExcelUtils;
import utility.ObjectRepository;
import utility.Properties;
import utility.SqLiteUtil;
import utility.Util;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URL;
import java.nio.file.Files;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Sheet;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

import appModules.BaseAction;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.concurrent.TimeUnit;

public class TestEngine {
	
	int vrowCount;
	// String sPath =
	// "C:/01.MOH/02.Func/02.Automation/PHIX/framework/Common/testdata/TestData.xlsx";
	String reportName = "";
	String reportFolder = "";
	ExtentHtmlReporter htmlReporter;
	static ExtentReports report;
	static ExtentTest test;
	String result;
	//static Hashtable<String, String> hashtable = new Hashtable<String, String>();
	Hashtable<String, String> tcLog = new Hashtable<String, String>();
	String lastTC;
	boolean openReport = true;
	HashMap<String, WebDriver> sessionsList = new HashMap<String, WebDriver>();
	
//	String logURL = "jdbc:sqlite:C:/01.MOH/02.Func/02.Automation/PHIX/framework/TAF/common/testdata/taf.db";
//	int runid = 0;
//	int runStatus = 1;
//	String runComments = "";

	@BeforeMethod
	public void setUp() throws Exception {
		//TODO: Autoit test
		//Util.fileDialog();
		
		File dir = null;
		readConfig();
		//Util.generateClient();
		if(Properties.doClearLogs){
			Util.printLog(null,"@BeforeMethod - Logs deleted [" + SqLiteUtil.deleteRunLog(Properties.logURL,null) + "]",6);
			
			dir = new File(Properties.reportsPath);
			for (File sub : dir.listFiles()) {
				String supPath = sub.getCanonicalPath();
				FileUtils.forceDelete(sub);
				Util.printLog(null,"@BeforeMethod - Results deleted [" + supPath + "]",6);
	        }
		}
		
		Properties.runid = SqLiteUtil.openRun(Properties.logURL,null);	
		reportFolder = Properties.reportsPath + Properties.testSuiteNM.substring(0, Properties.testSuiteNM.indexOf('.'))
				+ " " + Properties.environment + " " + Util.getTimeStamp("yyyyMMdd_HHmmss");
		dir = new File(reportFolder);
		dir.mkdir();

		File source = new File(Properties.testSuite);
		File dest = new File(reportFolder + "/" + Properties.testSuiteNM);
		Files.copy(source.toPath(), dest.toPath());
		
		Properties.testSuite = reportFolder + "/" + Properties.testSuiteNM;

		reportName = reportFolder + "/" + Properties.testSuiteNM.replace(".xls", "") + " " + Properties.environment
				+ " " + Util.getTimeStamp("yyyyMMdd_HHmmss") + ".html";
		htmlReporter = new ExtentHtmlReporter(reportName);
		htmlReporter.config().setDocumentTitle(Properties.testSuiteNM.replace(".xls", "") + " Test Results");
		htmlReporter.config().setReportName(Properties.testSuiteNM.replace(".xls", " ") + Properties.environment);
		htmlReporter.config().setChartVisibilityOnOpen(true);
		report = new ExtentReports();

		//try {
			//Runtime.getRuntime().exec("taskkill /F /IM iexplore.exe");
			// Runtime.getRuntime().exec("taskkill /F /IM IEDriverServer.exe");

		//} catch (IOException e) {
		//	e.printStackTrace();
		//}

		Properties.driver = Util.initBrowser(Properties.browserType, Properties.brBinaryPath);
		this.sessionsList.put("default", Properties.driver);
		
		BaseAction.reportFolder = reportFolder;

		Util.printLog(null,"@BeforeMethod - COMPLETED",5);
	}

	@Test
	public void executeTestCases() throws Exception {
		String isExecute = null;
		String testCase = null;
		String testData = null;
		String dependOn = null;
		String sessionNM = null;
		int i = 1;
		int currentTC = 0;

		report.attachReporter(htmlReporter);

		while (i < ExcelUtils.setExcelFile(Properties.testSuite, "TestCases")) {
			Boolean dependOnFail = false;
			int totalTCCount = ExcelUtils.getRowCount("TestCases");
			currentTC++;
			
			try {
				isExecute = ExcelUtils.getCellData(i, 0);
				testCase = ExcelUtils.getCellData(i, 1);
				testData = ExcelUtils.getCellData(i, 2);
				dependOn = ExcelUtils.getCellData(i, 3);
				sessionNM = ExcelUtils.getCellData(i, 4).toLowerCase();
				ExcelUtils.setExcelFile(Properties.environment);

			} catch (Exception e) {
				e.printStackTrace();
			}
			if (!dependOn.toUpperCase().equals("NA")) {
				if(dependOn.equalsIgnoreCase("!ABOVE!")) dependOn = this.lastTC;
				try {
					if (tcLog.get(dependOn).equals("Fail")) {
						dependOnFail = true;
					}
				} catch (Exception e) {
					dependOnFail = true;
				}

			}
			if (isExecute.toUpperCase().equals("YES") && !dependOnFail) {
				if (this.sessionsList.containsKey(sessionNM)) {
					Properties.driver = this.sessionsList.get(sessionNM);
				} else {
					Properties.driver = Util.initBrowser(Properties.browserType, Properties.brBinaryPath);
					this.sessionsList.put(sessionNM, Properties.driver);
				}
				
				test = report.createTest(testCase);

				String[] testObjects = testCase.split("\\.");
				String testObjectPath = "";

				for (int j = 0; j < testObjects.length - 1; j++) {
					testObjectPath += testObjects[j] + ".";
				}				
				
				Util.printLog(null,"STARTED - " + testCase + " - STARTED",5);
				
				try {
					Class<?> testClass = Class
							.forName("testCases." + testObjectPath.substring(0, testObjectPath.length() - 1));

					Object oTest = testClass.newInstance();
					Method method = testClass.getMethod(testObjects[testObjects.length - 1], WebDriver.class,
							String.class, ExtentReports.class, ExtentTest.class, String.class, String.class);

					result = (String) method.invoke(oTest, Properties.driver, testData, report, test, result, reportFolder);
					
					if(!result.equalsIgnoreCase("Pass")){
						Properties.runStatus = 2;
						Properties.runComments += testCase + "[" + result + "];" + System.lineSeparator();
						
						Method methodTakeScreenShot = testClass.getMethod("takeScreenShot", String.class, ExtentTest.class,
																			WebDriver.class, String.class);
						methodTakeScreenShot.invoke(oTest, testCase,test,Properties.driver, reportFolder);
					}
					
					this.tcLog.put(testCase, result);
					this.lastTC = testCase;
					report.flush();
					
					Util.printLog(null,"COMPLETED - " + testCase + " ("+ currentTC + " off " + totalTCCount + ") - COMPLETED" ,5);
					
					if(Util.isAlertPresent()){
			            System.out.println(Util.isAlertPresent());
			            Properties.driver.switchTo().alert().accept();
			            Thread.sleep(Properties.waitLong * 2);
			        }
					
					Util.isUIblocked();
					
				} catch (Exception e) {
					test.error(e.getMessage());
					report.flush();					
					Properties.runStatus = 3;
					Properties.runComments = testCase + " Error: " + e.getMessage();
					e.printStackTrace();
					Util.printLog(null,testCase + " - COMPLETED with Exception",4);
					if(Util.isAlertPresent()){
			            System.out.println(Util.isAlertPresent());
			            Properties.driver.switchTo().alert().accept();
			            Thread.sleep(Properties.waitLong * 2);
			        }
					Util.isUIblocked();
				}
			} else {
				test = report.createTest(testCase);
				htmlReporter.setAppendExisting(true);
				if (dependOnFail) {
					test.skip("Skipped due to depends on " + dependOn);
				} else {
					test.skip("Skipped");
				}
				report.flush();
			}
			i++;
		}
	}

	@AfterMethod
	public void tearDown() {
		try {
			//TODO: save object repository
			try {
				if(Properties.reportingLevel==4) {
					ObjectRepository.saveObjectRepository();
				}
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
			Thread.sleep(Properties.waitLong * 2);
			// driver.quit();
			for (WebDriver session : this.sessionsList.values()) {
				session.quit();
			}

			if (openReport) {
				//"C:\\Program Files\\Internet Explorer\\iexplore.exe "
				try {
					Runtime.getRuntime().exec(new String [] {"C:/Program Files (x86)/Google/Chrome/Application/chrome.exe" 
															,(new File(reportName)).getCanonicalPath()
															});
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		try {
			SqLiteUtil.closeRun(Properties.logURL, Properties.runid, Properties.runComments, Properties.runStatus);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Util.printLog(null,"@AfterMethod - COMPLETED",4);
	}

	private void readConfig() throws Exception {
		URL location = TestEngine.class.getProtectionDomain().getCodeSource().getLocation();
		Util.printLog(null,location.getFile(),6);
		Util.printLog(null,new File(location.getFile(), Properties.utilityPath).getAbsolutePath(),6);

		Sheet sheet = Util.getXLCSheets(Properties.utilityPath, null)[0];

		String ExecPath = sheet.getRow(1).getCell(1).getStringCellValue();// .getCell(1,
																			// 1).getContents();
		Properties.testSuiteNM = sheet.getRow(2).getCell(1).getStringCellValue();// getCell(1,
																					// 2).getContents();
		Properties.testSuite = ExecPath + "TestSuites/" + Properties.testSuiteNM;
		Properties.testScript = ExecPath + "TestCases/";
		Properties.objectRepository = ExecPath + sheet.getRow(3).getCell(1).getStringCellValue();// .getCell(1,
																									// 3).getContents();
		Properties.reportsPath = sheet.getRow(4).getCell(1).getStringCellValue();
		Properties.paramsDelimiter = sheet.getRow(5).getCell(1).getStringCellValue();// getCell(1,
																						// 5).getContents();
		Properties.datasetsDelimiter = sheet.getRow(6).getCell(1).getStringCellValue();// getCell(1,
																						// 6).getContents();
		Properties.browserType = sheet.getRow(7).getCell(1).getStringCellValue();// getCell(1,
																					// 7).getContents();
		Properties.reportingLevel = (int) sheet.getRow(8).getCell(1).getNumericCellValue();// getCell(1,
																							// 8).getContents());
		Properties.pageEngineRepositoryPath = sheet.getRow(9).getCell(1).getStringCellValue();// getCell(1,
																								// 9).getContents();
		Properties.dateFormatShort = sheet.getRow(10).getCell(1).getStringCellValue();// getCell(1,
																						// 10).getContents();
		Properties.dateFormat = sheet.getRow(11).getCell(1).getStringCellValue();// getCell(1,
																					// 11).getContents();
		Properties.timeFormat = sheet.getRow(11).getCell(1).getStringCellValue();// getCell(1,
																					// 11).getContents();
		Properties.brBinaryPath = sheet.getRow(13).getCell(1).getStringCellValue();// getCell(1,
																					// 13).getContents();
		Properties.numberOfRetries = (int) sheet.getRow(14).getCell(1).getNumericCellValue();// getCell(1,
																								// 14).getContents());
		Properties.waitShort = (int) sheet.getRow(15).getCell(1).getNumericCellValue();
		Properties.waitLong = (int) sheet.getRow(16).getCell(1).getNumericCellValue();
		Properties.waitImplicit = (int) sheet.getRow(17).getCell(1).getNumericCellValue();
		Properties.defaultProvince = sheet.getRow(18).getCell(1).getStringCellValue();
		Properties.environment = sheet.getRow(19).getCell(1).getStringCellValue();
		Properties.doClearLogs = ((int) sheet.getRow(20).getCell(1).getNumericCellValue()==1);
		Properties.fireBugPath = sheet.getRow(21).getCell(1).getStringCellValue();
		Properties.fireBugVersion = sheet.getRow(22).getCell(1).getStringCellValue();
		Properties.firePathPath = sheet.getRow(23).getCell(1).getStringCellValue();
	}

}
