package input;

import java.io.IOException;
import generator.PageObjectGenerator;



public class CodeGenerator {
	
	//change name of the page for which you want to generate code	
	//public static String pageName = "Panorama.IMM_QuickEntryPage";
	//Use tesDataIMM for Panorama.PanoramaDashboardPage and Panorama.TermsOfAccessPage
	private static String targetPageName = "Panorama.IMM_QuickEntryPage";
	
	//Framework parameters
	private static boolean doSourceFileUpdate = true;
	private static String sourcePath = "../TAF/src/pageObjects";
	
	//public static String module = "INV"; //"IMM"
	public static String testDataFilePathINV = "./generatedCode/testData.xlsx";
	public static String testDataFilePathIMM = "./generatedCode/testDataIMM.xlsx";
	public static final String pageClassPath = "./generatedCode/";
	
	private static boolean isImm = false;
	public static String objectRepositoryJSONPathINV = "../TAF/common/locators_inv.json";
	public static String objectRepositoryJSONPathIMM = "../TAF/common/locators_imm.json";	
	
	public static void main(String[] args) {	
		PageObjectGenerator pageObjectGenerator = new PageObjectGenerator();
		try {
		
			if (targetPageName.startsWith("Panorama.IMM")) {
				CodeGenerator.isImm = true;
				pageObjectGenerator.generatePageFromXLSX(doSourceFileUpdate,sourcePath,targetPageName,CodeGenerator.testDataFilePathIMM, CodeGenerator.objectRepositoryJSONPathIMM);
			}else {
				CodeGenerator.isImm = false;
				pageObjectGenerator.generatePageFromXLSX(doSourceFileUpdate,sourcePath,targetPageName,CodeGenerator.testDataFilePathINV, CodeGenerator.objectRepositoryJSONPathINV);
			}
			
			ObjectRepositoryUpdater objectRepositoryUpdater = new ObjectRepositoryUpdater();
			
			if(CodeGenerator.isImm) {
				objectRepositoryUpdater.run(true,CodeGenerator.testDataFilePathIMM, CodeGenerator.objectRepositoryJSONPathIMM);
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
