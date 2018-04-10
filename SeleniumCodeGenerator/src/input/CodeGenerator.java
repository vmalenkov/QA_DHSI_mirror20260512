package input;

import java.io.IOException;
import generator.PageObjectGenerator;



public class CodeGenerator {
	
	//change name of the page for which you want to generate code	
	//public static String pageName = "Panorama.IMM_QuickEntryPage";
	private static String targetPageName = "Panorama.SecurityWebPortalPage";
	
	//Framework parameters
	private static boolean doSourceFileUpdate = true;
	private static String sourcePath = "C:\\eclipse\\eclipse-workspace\\TAF\\src\\pageObjects";
	
	//public static String module = "INV"; //"IMM"
	public static String testDataFilePathINV = "./generatedCode/testData.xlsx";
	public static String testDataFilePathIMM = "./generatedCode/testDataIMM.xlsx";
	public static final String pageClassPath = "./generatedCode/";
	
	private static boolean isImm = false;
	public static String objectRepositoryJSONPathINV = "../TAF/common/locators_inv.json";
	public static String objectRepositoryJSONPathIMM = "../TAF/common/locators_imm.json";	
	
	//Paste locators below for which the Page Object Functions need to be generated	
/*	public By name_Txt=By.name("Login to Apply");	
	public By country_DD=By.name("Login to Apply");	
	public By gender_Rd=By.name("Login to Apply");
	public By tnc_Chk=By.name("Login to Apply");
	public By registerMe_Btn=By.name("Login to Apply");
	public By signIn_Lnk=By.name("Login to Apply");
	public By errorRegPage_WE=By.name("Login to Apply");
	public By WelcomeMsg_Lbl=By.name("Login to Apply");	*/
	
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
