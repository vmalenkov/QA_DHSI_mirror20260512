package TestEngine;

import utility.ExcelUtils;
import utility.ObjectRepository;
import utility.Properties;
//import utility.SqLiteUtil;
import utility.Util;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.file.Files;

import org.apache.commons.io.FileUtils;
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

public class TestEngine {

	int vrowCount;
	String reportName = "";
	String reportFolder = "";
	ExtentHtmlReporter htmlReporter;
	ExtentReports report;
	ExtentTest test;
	String result;
	ExtentTest scenario;
	Hashtable<String, String> tcLog = new Hashtable<String, String>();
	String lastTC;
	boolean openReport = true;
	HashMap<String, WebDriver> sessionsList = new HashMap<String, WebDriver>();
	Properties properties = new Properties();

	public TestEngine() {

	}

	public TestEngine(Properties p) {
		this.properties = p;
	}

	@BeforeMethod
	public void setUp() throws Exception {
		Util.printLog(null, "java.version: " + System.getProperty("java.version"), 5, properties);
		Util.printLog(null, "java.version: " + System.getProperty("java.home"), 5, properties);
		
		File dir = null;

		if (properties.doClearLogs) {
//			Util.printLog(null,
//					"@BeforeMethod - Logs deleted [" + SqLiteUtil.deleteRunLog(properties.logURL, null) + "]", 6,
//					properties);

			dir = new File(properties.reportsPath);
			for (File sub : dir.listFiles()) {
				String supPath = sub.getCanonicalPath();
				FileUtils.forceDelete(sub);
				Util.printLog(null, "@BeforeMethod - Results deleted [" + supPath + "]", 6, properties);
			}
		}

//		properties.runid = SqLiteUtil.openRun(properties.logURL, null);
		reportFolder = properties.reportsPath + properties.testSuiteNM.substring(0, properties.testSuiteNM.indexOf('.'))
				+ " " + properties.environment + " " + Util.getTimeStamp("yyyyMMdd_HHmmss");
		dir = new File(reportFolder);
		dir.mkdir();

		File source = new File(properties.testSuite);
		File dest = new File(reportFolder + "/" + properties.testSuiteNM);
		Files.copy(source.toPath(), dest.toPath());

		properties.testSuite = reportFolder + "/" + properties.testSuiteNM;

		reportName = reportFolder + "/" + properties.testSuiteNM.replace(".xlsx", "") + " " + properties.environment
				+ " " + Util.getTimeStamp("yyyyMMdd_HHmmss") + ".html";
		htmlReporter = new ExtentHtmlReporter(reportName);
		htmlReporter.config().setDocumentTitle(properties.testSuiteNM.replace(".xlsx", "") + " Test Results");
		htmlReporter.config().setReportName(properties.testSuiteNM.replace(".xlsx", " ") + properties.environment);
		htmlReporter.config().setChartVisibilityOnOpen(true);
		report = new ExtentReports();

		BaseAction.reportFolder = reportFolder;

		Util.printLog(null, "@BeforeMethod - COMPLETED", 5, properties);
	}

	@Test
	public void executeTestCases() throws Exception {

		String isExecute = null;
		String testCase = null;
		String testData = null;
		String dependOn = null;
		String sessionNM = null;
		String testScenario = null;
		String testScenarioPreviuos = null;
		int scenarioCount = 0;
		int i = 1;
		int currentTC = 0;
		WebDriver driver = Util.initBrowser(properties.browserType, properties.brBinaryPath, properties);
		this.sessionsList.put("default", driver);
		properties.driver = driver;
		report.attachReporter(htmlReporter);
		System.out.println("Thread ID = " + Thread.currentThread().getId());
		System.out.println("p.driver = " + properties.driver.toString());
		ExcelUtils ExcelUtils = new ExcelUtils();
//		int totalTCCount = ExcelUtils.setExcelFile(properties.testSuite, "TestCases");
		int totalTCCount = ExcelUtils.setExcelFile(properties.testSuite, "TestCases") - 1;//JZ:remove 1st row(header) in testcases tab
		
		//while (i < ExcelUtils.setExcelFile(properties.testSuite, "TestCases")) {
//		while (i < totalTCCount) {
		while (i <= totalTCCount) {//JZ:remove 1st row(header) in testcases tab
			ExcelUtils.setExcelSheet("TestCases");
			Boolean dependOnFail = false;
			//int totalTCCount = ExcelUtils.getRowCount("TestCases");
			currentTC++;

			isExecute = ExcelUtils.getCellData(i, 0);
			testCase = ExcelUtils.getCellData(i, 1);
			if(testCase.isEmpty()) {
				break;
			}
			testData = ExcelUtils.getCellData(i, 2);
			dependOn = ExcelUtils.getCellData(i, 3);
			sessionNM = ExcelUtils.getCellData(i, 4).toLowerCase();
			try {
				  //if(ExcelUtils.getCellData(i, 5) != null || !ExcelUtils.getCellData(i, 5).equals(""))
				  testScenario = ExcelUtils.getCellData(i, 5);
				  testScenarioPreviuos = ExcelUtils.getCellData(i-1, 5);
			    } catch (Exception e) {
			}
//			if (!testData.equalsIgnoreCase("NA")) {
//				try {
//					ExcelUtils.setExcelSheet(properties.environment);
//				} catch (Exception e) {
//					this.openReport = false;
//					throw e;
//				}
//			}

			if (!dependOn.toUpperCase().equals("NA")) {
				if (dependOn.equalsIgnoreCase("!ABOVE!"))
					dependOn = this.lastTC;
				try {
					if (tcLog.get(dependOn).equals("Fail")) {
						dependOnFail = true;
					}
				} catch (Exception e) {
					dependOnFail = true;
				}

			}
			if (isExecute.toUpperCase().equals("YES") && !dependOnFail) {
				if (!testData.equalsIgnoreCase("NA")) {
					try {
						ExcelUtils.setExcelSheet(properties.environment);
					} catch (Exception e) {
						this.openReport = false;
						throw e;
					}
				}
				
				if (this.sessionsList.containsKey(sessionNM)) {
					driver = this.sessionsList.get(sessionNM);
				} else {
					driver = Util.initBrowser(properties.browserType, properties.brBinaryPath, properties);
					this.sessionsList.put(sessionNM, driver);
				}
				if(testScenario != null && !testScenario.trim().equals("") && !testScenario.toUpperCase().equals("PANORAMA")) {
					if(!testScenarioPreviuos.equals(testScenario))
					scenario = report.createTest("TC" + (++scenarioCount) + " " + testScenario);
					if(scenario != null) {
					test = scenario.createNode(testCase);
					} else {
						test = report.createTest(testCase);
					}
				} else {
				test = report.createTest(testCase);
				}				
				String[] testObjects = testCase.split("\\.");
				String testObjectPath = "";

				for (int j = 0; j < testObjects.length - 1; j++) {
					testObjectPath += testObjects[j] + ".";
				}
				if(scenario != null) {
				Util.printLog(null, "STARTED - " + testScenario + " " + testCase + " - STARTED", 5, properties);
				} else {
					Util.printLog(null, "STARTED - " + testCase + " - STARTED", 5, properties);
				}

				try {
					Class<?> testClass = Class
							.forName("testCases." + testObjectPath.substring(0, testObjectPath.length() - 1));

					Object oTest = testClass.newInstance();
					Method method = testClass.getMethod(testObjects[testObjects.length - 1], WebDriver.class,
							Properties.class, ExcelUtils.class, String.class, ExtentReports.class, ExtentTest.class,
							String.class, String.class);

					result = (String) method.invoke(oTest, driver, properties, ExcelUtils, testData, report, test,
							result, reportFolder);

					if (!result.equalsIgnoreCase("Pass")) {
						properties.runStatus = 2;
						properties.runComments += testCase + "[" + result + "];" + System.lineSeparator();

						if (Util.isAlertPresent(driver)) {
							System.out.println(Util.isAlertPresent(driver));
							driver.switchTo().alert().accept();
							Thread.sleep(properties.waitLong);
						}

						Method methodTakeScreenShot = testClass.getMethod("takeScreenShot", String.class,
								ExtentTest.class, WebDriver.class, String.class);
						methodTakeScreenShot.invoke(oTest, testCase, test, driver, reportFolder);
					}

					this.tcLog.put(testCase, result);
					this.lastTC = testCase;
					report.flush();
					if(scenario != null) {
					Util.printLog(null,	"COMPLETED - " + testScenario + " " + testCase + " (" + currentTC + " of " + totalTCCount + ") - COMPLETED", 5, properties);
					} else {
						Util.printLog(null,	"COMPLETED - " + testCase + " (" + currentTC + " of " + totalTCCount + ") - COMPLETED", 5, properties);
					}

					if (Util.isAlertPresent(driver)) {
						System.out.println(Util.isAlertPresent(driver));
						driver.switchTo().alert().accept();
						Thread.sleep(properties.waitLong * 2);
					}

					Util.isUIblocked(driver, properties);

				} catch (Exception e) {
					test.error(e.getMessage());
					report.flush();
					properties.runStatus = 3;
					properties.runComments = testCase + " Error: " + e.getMessage();
					e.printStackTrace();
					Util.printLog(null, testCase + " - COMPLETED with Exception", 4, properties);
					if (Util.isAlertPresent(driver)) {
						System.out.println(Util.isAlertPresent(driver));
						driver.switchTo().alert().accept();
						
					}
					Thread.sleep(properties.waitImplicit);
					Util.isUIblocked(driver, properties);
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
			// TODO: save object repository
			try {
				if (properties.reportingLevel == 4) {
					ObjectRepository.saveObjectRepository();
				}
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

			Thread.sleep(properties.waitLong);
			//driver.quit(); //AK-uncommented to stop browser unreachable exception
			
			for (WebDriver session : this.sessionsList.values()) {
				//session.quit(); //AK-Commented to stop browser unreachable exception
			  }
			
			if (openReport) {
				// "C:\\Program Files\\Internet Explorer\\iexplore.exe "
				
				try {
					String chromeEXEPath = "C:\\Program Files (x86)\\Google\\Chrome\\Application\\chrome.exe";
					
					if (!new File(chromeEXEPath).exists()) {
						chromeEXEPath = "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe";
						if (!new File(chromeEXEPath).exists()) {
							chromeEXEPath="";							
						}
					}
					
					if(!chromeEXEPath.isEmpty()) {
						Runtime.getRuntime()
								.exec(new String[] { chromeEXEPath,
										(new File(reportName)).getCanonicalPath() });
					}else {
						System.out.println("Cannot open Chrome for Report");
					}
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

//		try {
//			SqLiteUtil.closeRun(properties.logURL, properties.runid, properties.runComments, properties.runStatus);
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		Util.printLog(null, "@AfterMethod - COMPLETED", 4, properties);
	}

}
