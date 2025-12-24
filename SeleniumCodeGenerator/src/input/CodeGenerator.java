package input;

import java.io.IOException;
import generator.PageObjectGenerator;



public class CodeGenerator {
	
	//TODO: Code Gen Configurations
	//change name of the page for which you want to generate code	
	//public static String pageName = "Panorama.IMM_QuickEntryPage";
	//Use tesDataIMM for Panorama.PanoramaDashboardPage and Panorama.TermsOfAccessPage
	private static String targetPageName = "REACT.ImmunizeClient";
	private static APP app = APP.REACT;
	
	//Framework parameters
	private static boolean doSourceFileUpdate = true;
	private static String sourcePath = "../TAF/src/pageObjects";
	
	//public static String module = "INV"; //"IMM"
	public static String testDataFilePathINV = "./generatedCode/testDataINV.xlsx";
	public static String testDataFilePathIMM = "./generatedCode/testDataIMM.xlsx";
	public static String testDataFilePathICON = "./generatedCode/testDataICON.xlsx";
	public static String testDataFilePathEXTENTIONS = "./generatedCode/testDataEXTENTIONS.xlsx";
	public static String testDataFilePathPEAR = "./generatedCode/testDataPEAR.xlsx";
	public static String testDataFilePathCCM = "./generatedCode/testDataCCM.xlsx";
	public static String testDataFilePathCPP = "./generatedCode/testDataCPP.xlsx";
	public static String testDataFilePathCovax = "./generatedCode/testDataCovax.xlsx";
	public static String testDataFilePathIPHIS = "./generatedCode/testDataIPHIS.xlsx";
	public static String testDataFilePathOHISS = "./generatedCode/testDataOHISS.xlsx";
	public static String testDataFilePathOneId = "./generatedCode/testDataOneId.xlsx";
	public static String testDataFilePathREACT = "./generatedCode/testDataREACTIMM.xlsx";
	public static final String pageClassPath = "./generatedCode/";
	
	//private static boolean isImm = false;
	private static enum APP {		  
		  IMM,
		  ICON,
		  INV,
		  EXTENTIONS,
		  PEAR,
		  CCM,
		  CPP,
		  COVAX,
		  IPHIS,
		  OHISS,
		  ONEID,
		  REACT
		};
	
	
	public static String objectRepositoryJSONPathINV = "../TAF/common/locators_inv.json";
	public static String objectRepositoryJSONPathIMM = "../TAF/common/locators_imm.json";	
	public static String objectRepositoryJSONPathICON = "../TAF/common/locators_icon.json";
	public static String objectRepositoryJSONPathEXTENTIONS = "../TAF/common/locators_extentions.json";
	public static String objectRepositoryJSONPathPEAR = "../TAF/common/locators_pear.json";
	public static String objectRepositoryJSONPathCCM = "../TAF/common/locators_CCM.json";
	public static String objectRepositoryJSONPathCPP = "../TAF/common/locators_CPP.json";
	public static String objectRepositoryJSONPathCovax = "../TAF/common/locators_Covax.json";
	public static String objectRepositoryJSONPathIPHIS = "../TAF/common/locators_IPHIS.json";
	public static String objectRepositoryJSONPathOHISS = "../TAF/common/locators_OHISS.json";
	public static String objectRepositoryJSONPathOneId = "../TAF/common/locators_OneId.json";
	public static String objectRepositoryJSONPathREACTIMM = "../TAF/common/locators_REACTIMM.json";
	public static void main(String[] args) {	
		PageObjectGenerator pageObjectGenerator = new PageObjectGenerator();
		//int generatePageFromXLSXRes = 0;
		
		String testDataFilePath;
		String objectRepositoryJSONPath;
		try {
			
			switch (CodeGenerator.app) {
			case IMM:
				testDataFilePath = CodeGenerator.testDataFilePathIMM;
				objectRepositoryJSONPath = CodeGenerator.objectRepositoryJSONPathIMM;
				break;
			case INV:
				testDataFilePath = CodeGenerator.testDataFilePathINV;
				objectRepositoryJSONPath = CodeGenerator.objectRepositoryJSONPathINV;
				break;
			case ICON:
				testDataFilePath = CodeGenerator.testDataFilePathICON;
				objectRepositoryJSONPath = CodeGenerator.objectRepositoryJSONPathICON;
				break;
			case EXTENTIONS:
				testDataFilePath = CodeGenerator.testDataFilePathEXTENTIONS;
				objectRepositoryJSONPath = CodeGenerator.objectRepositoryJSONPathEXTENTIONS;
				break;
			case PEAR:
				testDataFilePath = CodeGenerator.testDataFilePathPEAR;
				objectRepositoryJSONPath = CodeGenerator.objectRepositoryJSONPathPEAR;
				break;
			case CCM:
				testDataFilePath = CodeGenerator.testDataFilePathCCM;
				objectRepositoryJSONPath = CodeGenerator.objectRepositoryJSONPathCCM;
				break;
			case CPP:
				testDataFilePath = CodeGenerator.testDataFilePathCPP;
				objectRepositoryJSONPath = CodeGenerator.objectRepositoryJSONPathCPP;
				break;
			case COVAX:
				testDataFilePath = CodeGenerator.testDataFilePathCovax;
				objectRepositoryJSONPath = CodeGenerator.objectRepositoryJSONPathCovax;
				break;
			case IPHIS:
				testDataFilePath = CodeGenerator.testDataFilePathIPHIS;
				objectRepositoryJSONPath = CodeGenerator.objectRepositoryJSONPathIPHIS;
				break;
			case OHISS:
				testDataFilePath = CodeGenerator.testDataFilePathOHISS;
				objectRepositoryJSONPath = CodeGenerator.objectRepositoryJSONPathOHISS;
				break;
			case ONEID:
				testDataFilePath = CodeGenerator.testDataFilePathOneId;
				objectRepositoryJSONPath = CodeGenerator.objectRepositoryJSONPathOneId;
				break;
			case REACT:
				testDataFilePath = CodeGenerator.testDataFilePathREACT;
				objectRepositoryJSONPath = CodeGenerator.objectRepositoryJSONPathREACTIMM;
				break;
			default:
				throw new RuntimeException("Case is not implemented [" + CodeGenerator.app + "]");

			}			
			
			if(pageObjectGenerator.generatePageFromXLSX(doSourceFileUpdate,sourcePath,targetPageName,testDataFilePath, objectRepositoryJSONPath)<0) {
				System.out.println("Process is terminated");
				return;
			}
			
			ObjectRepositoryUpdater objectRepositoryUpdater = new ObjectRepositoryUpdater();			
		
			objectRepositoryUpdater.run(true,testDataFilePath, objectRepositoryJSONPath);
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
