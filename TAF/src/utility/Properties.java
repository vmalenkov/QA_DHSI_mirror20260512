package utility;

import org.apache.poi.ss.usermodel.Sheet;
import org.openqa.selenium.WebDriver;

import ae.common.data.DataRow;
import ae.common.data.DataSet;
//import jxl.Sheet;

///Desc: Object to manage properties global for execution
public class Properties {
	public static final String utilityPath = "././Common/XLS/AutomationEngineConfigurations.xls";
	//public static final String ObjectRepositoryINV = "./Common/locators_inv.json";
	//public static final String ObjectRepositoryIMM = "./Common/locators_imm.json";
	
	//public static final String runFlag = "r";
	public static WebDriver driver;
	public static String testSuiteNM;	
	public static String testSuite;
	public static String testScript;
	public static String objectRepository;
	public static String reportsPath;
	public static String browserType;
	public static String pageEngineRepositoryPath;
		
	//Reporting level: 0=>execution; 1=>collect log; 2=>debug; 3=>debug wit play-back highlight
	public static int reportingLevel = 2;
	public static String dateFormatShort = "yyyy/MM/dd";
	public static String dateFormat = "yyyy/MM/dd";
	public static String timeFormat = "yyyy/MM/dd";
	public static String paramsDelimiter = "";
	public static String datasetsDelimiter = "";
	//public static String firefoxBinary = "";
	public static String brBinaryPath = "../Common/SeleniumResources/IEDriverServer.exe";
	public static int numberOfRetries = 3;
	
	public static int rowCnt;
	
	public static String environment;
	
			
	private DataSet data = null;
	private String dataPath = null;
	
	public String execResultDetails = null;
	
	public static int waitShort;
	public static int waitLong;
	public static int waitImplicit;
	
	public static String defaultProvince;
	
	public static String logURL = "jdbc:sqlite:./common/testdata/taf.db";
	public static int runid = 0;
	public static int runStatus = 1;
	public static String runComments = "";
	
	public static String host = "";
	public static String user = "";
	public static String psw = "";
	
	
	public static boolean doClearLogs = false;
	
	public static String fireBugPath = "";
	public static String fireBugVersion = "";
	public static String firePathPath = "";
	
		
	public void setTestData(DataSet data){
		this.data = data;
	}	
	
	public void loadData(String tcInstructionTarget,String tcTargetAction) throws Exception{
		Sheet [] xlsSheets = null;
		dataPath = tcInstructionTarget;
		
		if(tcTargetAction.length()>0){
			xlsSheets = Util.getXLCSheets(dataPath, tcTargetAction.split(Properties.datasetsDelimiter));
		}else{
			xlsSheets = Util.getXLCSheets(dataPath, null);
		}
		
		if(xlsSheets == null){
			throw new Exception("Cannot find Data Table [" + tcInstructionTarget + "]");
		}
		
		if (data == null) data = new DataSet();
		
		data.load(xlsSheets);		
	}
	
	public void putDynamicValue(String [] tcActionDataParams, String val) throws Exception{
		
		if (val.equalsIgnoreCase("Invalid syntax")) {
			throw new Exception("Extracted Value is wrong [Invalid syntax]");
		} 
		
		if(tcActionDataParams.length!=3){
			throw new Exception("AutomationEngineProperties ERROR - Expect ActionData as <TABLE:=COLUMN:=ROW_NB>");
		}
		this.data.get(tcActionDataParams[0]).get(Integer.parseInt(tcActionDataParams[2])).put(tcActionDataParams[1], val);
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
	
	//public void saveData(String xlsDestinationPath) throws Exception{
	//	if (data==null)return;
	//	
	//	Util.saveDataSet(dataPath, xlsDestinationPath, data);
	//}
	
	//TODO:
	//Messages management
	/*
	private HashMap <String,HashMap <String,HashMap <String,String>>> messages = new HashMap<String,HashMap <String,HashMap <String,String>>>(); 
	
	public void putMessage(String tcNm, String tsNm, String msg){
		HashMap <String,HashMap <String,String>> testCase = null;
		
		if(messages.containsKey(tcNm)){
			testCase = messages.get(tcNm);
		}else{
			testCase = new HashMap <String,HashMap <String,String>>();
		}
		
		HashMap <String,String> testStep = null;
		
		if(testCase.containsKey(tsNm)){
			testStep = testCase.get(tsNm);
		}else{
			testStep = new HashMap <String,String>();
		}
		
		testStep.put(tsNm, msg);	
		testCase.put(tcNm, testStep);
		messages.put(tcNm, testCase);
	}
	//get test execution messages
	public String getMessages(){
		String ret = "";
			
		return ret;
	}
		
	//get test case messages
	public String getMessages(String tcNm){
		String ret = "";
		
		return ret;
	}
	
	//get test step messages
	public String getMessages(String tcNm,String tsNm){
		String ret = "";		
		HashMap <String,String> testCase = messages.get(tcNm);
		
		for(String testStep : testCase.keySet()){
			if(ret.length()==0) ret = testStep;
			
			ret += System.getProperty("line.separator") + "    " + testCase.get(testStep);
		}
		
		return ret;
	}
	*/
}
