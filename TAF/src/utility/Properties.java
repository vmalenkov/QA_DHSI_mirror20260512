package utility;

import org.apache.poi.ss.usermodel.Sheet;
import org.openqa.selenium.WebDriver;
import ae.common.data.DataRow;
import ae.common.data.DataSet;
//import jxl.Sheet;

///Desc: Object to manage properties global for execution
public class Properties {

	public static String utilityPath = "././Common/XLS/AutomationEngineConfigurations.xlsx";
	//public static final String ObjectRepositoryINV = "./Common/locators_inv.json";
	//public static final String ObjectRepositoryIMM = "./Common/locators_imm.json";
	
	//public static final String runFlag = "r";
	public WebDriver driver;
	
	public String testSuiteNM;	
	public String testSuite;
	public String testScript;
	public String objectRepository;
	public String reportsPath;
	public String browserType;
	public String pageEngineRepositoryPath;
		
	//Reporting level: 0=>execution; 1=>collect log; 2=>debug; 3=>debug wit play-back highlight
	public int reportingLevel = 2;
	public String dateFormatShort = "yyyy/MM/dd";
	public String dateFormat = "yyyy/MM/dd";
	public String timeFormat = "yyyy/MM/dd";
	public String paramsDelimiter = "";
	public String datasetsDelimiter = "";
	//public static String firefoxBinary = "";
	public String brBinaryPath = "../Common/SeleniumResources/IEDriverServer.exe";
	public int numberOfRetries = 3;
	
	public int rowCnt;
	
	public String environment;
	
			
	private DataSet data = null;
	private String dataPath = null;
	
	public String execResultDetails = null;
	
	public int waitShort;
	public int waitLong;
	public int waitImplicit;
	
	public String defaultProvince;
	
	public String logURL = "jdbc:sqlite:./common/testdata/taf.db";
	public int runid = 0;
	public int runStatus = 1;
	public String runComments = "";
	
	public String host = "";
	public String user = "";
	public String psw = "";
	
	
	public boolean doClearLogs = false;
	
	public String fireBugPath = "";
	public String fireBugVersion = "";
	public String firePathPath = "";
	
	public boolean quiteSessions = false;
	
	public String boReportRequest = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
	
	public int defaultRandomStringLen = 20;
	
	public appModules.IPHIS.IPHISParametersContainer iPHIS_PC = new appModules.IPHIS.IPHISParametersContainer();
	
	public Properties() {
		try {
			Sheet sheet = Util.getXLCSheets(Properties.utilityPath, null)[0];
			readConfig(sheet,1);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public Properties(Sheet sheet, int configCol) {
		try {
			
			readConfig(sheet, configCol);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
		
	public void setTestData(DataSet data){
		this.data = data;
	}	
	
	public void loadData(String tcInstructionTarget,String tcTargetAction, Properties properties) throws Exception{
		Sheet [] xlsSheets = null;
		dataPath = tcInstructionTarget;
		
		if(tcTargetAction.length()>0){
			xlsSheets = Util.getXLCSheets(dataPath, tcTargetAction.split(datasetsDelimiter));
		}else{
			xlsSheets = Util.getXLCSheets(dataPath, null);
		}
		
		if(xlsSheets == null){
			throw new Exception("Cannot find Data Table [" + tcInstructionTarget + "]");
		}
		
		if (data == null) data = new DataSet();
		
		data.load(xlsSheets, properties);		
	}
	
	public void putDynamicValue(String [] tcActionDataParams, String val, Properties properties) throws Exception{
		
		if (val.equalsIgnoreCase("Invalid syntax")) {
			throw new Exception("Extracted Value is wrong [Invalid syntax]");
		} 
		
		if(tcActionDataParams.length!=3){
			throw new Exception("AutomationEngineProperties ERROR - Expect ActionData as <TABLE:=COLUMN:=ROW_NB>");
		}
		this.data.get(tcActionDataParams[0]).get(Integer.parseInt(tcActionDataParams[2])).put(tcActionDataParams[1], val, properties);
	}	
	
	public String getTestData(String [] tcActionDataParams) throws Exception{
		
		if (tcActionDataParams == null){
			return null;
		}
		
		if (tcActionDataParams.length == 3) {
			if (data == null){
				throw new Exception("FW Exception: Keyword [ImportData] must be executed prior using of data-table parameter");
			}
			
			return data.get(tcActionDataParams[0]).get(Integer.valueOf(tcActionDataParams[2])).get(tcActionDataParams[1]);
		}
		
		return tcActionDataParams[0];
	}
	
	public DataRow getTestDataRow(String dtName, int dtRowNb) throws Exception{
		return data.get(dtName).get(dtRowNb);
	}
	
	private boolean readConfig(Sheet sheet, int configCol) throws Exception {
		
		//Sheet sheet = Util.getXLCSheets(utilityPath, null)[0];
		
		if (sheet.getRow(1).getCell(configCol) == null) {
			return false;
		}
		
		String ExecPath = sheet.getRow(1).getCell(configCol).getStringCellValue();// .getCell(1,
																			// 1).getContents();		
		testSuiteNM = sheet.getRow(2).getCell(configCol).getStringCellValue();// getCell(1,
																					// 2).getContents();
		testSuite = ExecPath + "TestSuites/" + testSuiteNM;
		testScript = ExecPath + "TestCases/";
		objectRepository = ExecPath + sheet.getRow(3).getCell(configCol).getStringCellValue();// .getCell(1,
																									// 3).getContents();
		reportsPath = sheet.getRow(4).getCell(configCol).getStringCellValue();
		paramsDelimiter = sheet.getRow(5).getCell(configCol).getStringCellValue();// getCell(1,
																						// 5).getContents();
		datasetsDelimiter = sheet.getRow(6).getCell(configCol).getStringCellValue();// getCell(1,
																						// 6).getContents();
		browserType = sheet.getRow(7).getCell(configCol).getStringCellValue();// getCell(1,
																					// 7).getContents();
		reportingLevel = (int) sheet.getRow(8).getCell(configCol).getNumericCellValue();// getCell(1,
																							// 8).getContents());
		pageEngineRepositoryPath = sheet.getRow(9).getCell(configCol).getStringCellValue();// getCell(1,
																								// 9).getContents();
		dateFormatShort = sheet.getRow(10).getCell(configCol).getStringCellValue();// getCell(1,
																						// 10).getContents();
		dateFormat = sheet.getRow(11).getCell(configCol).getStringCellValue();// getCell(1,
																					// 11).getContents();
		timeFormat = sheet.getRow(11).getCell(configCol).getStringCellValue();// getCell(1,
																					// 11).getContents();
		brBinaryPath = sheet.getRow(13).getCell(configCol).getStringCellValue();// getCell(1,
																					// 13).getContents();
		numberOfRetries = (int) sheet.getRow(14).getCell(configCol).getNumericCellValue();// getCell(1,
																								// 14).getContents());
		waitShort = (int) sheet.getRow(15).getCell(configCol).getNumericCellValue();
		waitLong = (int) sheet.getRow(16).getCell(configCol).getNumericCellValue();
		waitImplicit = (int) sheet.getRow(17).getCell(configCol).getNumericCellValue();
		defaultProvince = sheet.getRow(18).getCell(configCol).getStringCellValue();
		environment = sheet.getRow(19).getCell(configCol).getStringCellValue();
		doClearLogs = ((int) sheet.getRow(20).getCell(configCol).getNumericCellValue()==1);
		fireBugPath = sheet.getRow(21).getCell(configCol).getStringCellValue();
		fireBugVersion = sheet.getRow(22).getCell(configCol).getStringCellValue();
		firePathPath = sheet.getRow(23).getCell(configCol).getStringCellValue();		
		
		return true;
	}
}
