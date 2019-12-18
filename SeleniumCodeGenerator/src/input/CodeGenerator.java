package input;

import java.io.IOException;
import generator.PageObjectGenerator;



public class CodeGenerator {
	
	//change name of the page for which you want to generate code	
	//public static String pageName = "Panorama.IMM_QuickEntryPage";
	//Use tesDataIMM for Panorama.PanoramaDashboardPage and Panorama.TermsOfAccessPage
	private static String targetPageName = "Panorama.INV_ReportFilterPg";//"ICON.EnterPINPage"; //"Panorama.INV_ReportFilterPg";
	private static APP app = APP.INV_AND_OTHERS;
	
	//Framework parameters
	private static boolean doSourceFileUpdate = true;
	private static String sourcePath = "../TAF/src/pageObjects";
	
	//public static String module = "INV"; //"IMM"
	public static String testDataFilePathINV = "./generatedCode/testData.xlsx";
	public static String testDataFilePathIMM = "./generatedCode/testDataIMM.xlsx";
	public static String testDataFilePathICON = "./generatedCode/testDataICON.xlsx";
	public static final String pageClassPath = "./generatedCode/";
	
	//private static boolean isImm = false;
	private static enum APP {		  
		  IMM,
		  ICON,
		  INV_AND_OTHERS,
		};
	
	
	public static String objectRepositoryJSONPathINV = "../TAF/common/locators_inv.json";
	public static String objectRepositoryJSONPathIMM = "../TAF/common/locators_imm.json";	
	public static String objectRepositoryJSONPathICON = "../TAF/common/locators_icon.json";
	
	public static void main(String[] args) {	
		PageObjectGenerator pageObjectGenerator = new PageObjectGenerator();
		int generatePageFromXLSXRes = 0;
		try {
			
			//if (targetPageName.startsWith("Panorama.IMM")) {
			if(CodeGenerator.app == APP.IMM) {	
				//CodeGenerator.isImm = true;
				//CodeGenerator.app = APP.IMM;
				generatePageFromXLSXRes = pageObjectGenerator.generatePageFromXLSX(doSourceFileUpdate,sourcePath,targetPageName,CodeGenerator.testDataFilePathIMM, CodeGenerator.objectRepositoryJSONPathIMM);
			//}else if (targetPageName.startsWith("ICON.")) {
			}else if(CodeGenerator.app == APP.ICON) {	
				//CodeGenerator.isImm = true;
				//CodeGenerator.app = APP.ICON;
				generatePageFromXLSXRes = pageObjectGenerator.generatePageFromXLSX(doSourceFileUpdate,sourcePath,targetPageName,CodeGenerator.testDataFilePathICON, CodeGenerator.objectRepositoryJSONPathICON);
			}else {
				//CodeGenerator.isImm = false;
				//CodeGenerator.app = APP.INV_AND_OTHERS;
				generatePageFromXLSXRes = pageObjectGenerator.generatePageFromXLSX(doSourceFileUpdate,sourcePath,targetPageName,CodeGenerator.testDataFilePathINV, CodeGenerator.objectRepositoryJSONPathINV);
			}
			
			if(generatePageFromXLSXRes<0) {
				System.out.println("Process is terminated");
				return;
			}
			
			ObjectRepositoryUpdater objectRepositoryUpdater = new ObjectRepositoryUpdater();
			
			//if(CodeGenerator.isImm) {
			if(CodeGenerator.app == APP.IMM) {
				objectRepositoryUpdater.run(true,CodeGenerator.testDataFilePathIMM, CodeGenerator.objectRepositoryJSONPathIMM);
			}else if(CodeGenerator.app == APP.ICON) {
				objectRepositoryUpdater.run(true,CodeGenerator.testDataFilePathICON, CodeGenerator.objectRepositoryJSONPathICON);
			}else {
				objectRepositoryUpdater.run(true,CodeGenerator.testDataFilePathINV, CodeGenerator.objectRepositoryJSONPathINV);
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
