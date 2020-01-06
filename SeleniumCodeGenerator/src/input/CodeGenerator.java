package input;

import java.io.IOException;
import generator.PageObjectGenerator;



public class CodeGenerator {
	
	//TODO: Code Gen Configurations
	//change name of the page for which you want to generate code	
	//public static String pageName = "Panorama.IMM_QuickEntryPage";
	//Use tesDataIMM for Panorama.PanoramaDashboardPage and Panorama.TermsOfAccessPage
	private static String targetPageName = "";//"Panorama.INV_ReportFilterPg";//"ICON.EnterPINPage"; //"Panorama.INV_ReportFilterPg";
	private static APP app = APP.EXTENTIONS;
	
	//Framework parameters
	private static boolean doSourceFileUpdate = true;
	private static String sourcePath = "../TAF/src/pageObjects";
	
	//public static String module = "INV"; //"IMM"
	public static String testDataFilePathINV = "./generatedCode/testDataINV.xlsx";
	public static String testDataFilePathIMM = "./generatedCode/testDataIMM.xlsx";
	public static String testDataFilePathICON = "./generatedCode/testDataICON.xlsx";
	public static String testDataFilePathEXTENTIONS = "./generatedCode/testDataEXTENTIONS.xlsx";
	public static final String pageClassPath = "./generatedCode/";
	
	//private static boolean isImm = false;
	private static enum APP {		  
		  IMM,
		  ICON,
		  INV,
		  EXTENTIONS
		};
	
	
	public static String objectRepositoryJSONPathINV = "../TAF/common/locators_inv.json";
	public static String objectRepositoryJSONPathIMM = "../TAF/common/locators_imm.json";	
	public static String objectRepositoryJSONPathICON = "../TAF/common/locators_icon.json";
	public static String objectRepositoryJSONPathEXTENTIONS = "../TAF/common/locators_extentions.json";
	
	public static void main(String[] args) {	
		PageObjectGenerator pageObjectGenerator = new PageObjectGenerator();
		int generatePageFromXLSXRes = 0;
		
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
			default:
				throw new RuntimeException("Case is not implemented [" + CodeGenerator.app + "]");

			}
			
/*			if(CodeGenerator.app == APP.IMM) {	
				generatePageFromXLSXRes = pageObjectGenerator.generatePageFromXLSX(doSourceFileUpdate,sourcePath,targetPageName,CodeGenerator.testDataFilePathIMM, CodeGenerator.objectRepositoryJSONPathIMM);
			}else if(CodeGenerator.app == APP.ICON) {	
				generatePageFromXLSXRes = pageObjectGenerator.generatePageFromXLSX(doSourceFileUpdate,sourcePath,targetPageName,CodeGenerator.testDataFilePathICON, CodeGenerator.objectRepositoryJSONPathICON);
			}else {
				generatePageFromXLSXRes = pageObjectGenerator.generatePageFromXLSX(doSourceFileUpdate,sourcePath,targetPageName,CodeGenerator.testDataFilePathINV, CodeGenerator.objectRepositoryJSONPathINV);
			}

			
			generatePageFromXLSXRes = pageObjectGenerator.generatePageFromXLSX(doSourceFileUpdate,sourcePath,targetPageName,testDataFilePath, objectRepositoryJSONPath);
*/			
			if(pageObjectGenerator.generatePageFromXLSX(doSourceFileUpdate,sourcePath,targetPageName,testDataFilePath, objectRepositoryJSONPath)<0) {
				System.out.println("Process is terminated");
				return;
			}
			
			ObjectRepositoryUpdater objectRepositoryUpdater = new ObjectRepositoryUpdater();
			
/*			if(CodeGenerator.app == APP.IMM) {
				objectRepositoryUpdater.run(true,CodeGenerator.testDataFilePathIMM, CodeGenerator.objectRepositoryJSONPathIMM);
			}else if(CodeGenerator.app == APP.ICON) {
				objectRepositoryUpdater.run(true,CodeGenerator.testDataFilePathICON, CodeGenerator.objectRepositoryJSONPathICON);
			}else {
				objectRepositoryUpdater.run(true,CodeGenerator.testDataFilePathINV, CodeGenerator.objectRepositoryJSONPathINV);
			}
*/			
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
