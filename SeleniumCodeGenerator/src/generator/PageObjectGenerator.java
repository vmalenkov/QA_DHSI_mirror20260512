package generator;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
//import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import javax.swing.JOptionPane;

//import org.junit.Assert;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.WebDriver;

//import com.aventstack.extentreports.ExtentTest;

//import com.aventstack.extentreports.Status;

//import appModules.BaseAction;
import by.Field;
import csvReader.ExcelUtils;
import input.CodeGenerator;
//import input.CodeGenerator;
//import pageObjects.Panorama.SecurityWebPortalPage;
//import selenium_custom.support.pagefactory.SearchWith;
//import pageObjects.BasePage;

public class PageObjectGenerator {

	// private static final String
	// pageObjectMethodsFilePath="./generatedCode/code_pom.txt";
	private  BufferedWriter outPageCode = null;
	
	private String pageClassPath;

	
	// private BufferedWriter outPageCode;
	List<Field> fields = null;

	private  String verifyPageMethod;
	private ArrayList <String> verifyPageBody = null;
	

	public int generatePageFromXLSX(boolean doSourceFileUpdate, String sourcePath, String targetPageName,String testDataFilePath, String objectRepositoryJSONPath)
			throws Exception {
		// List <Page> pages = new ArrayList<Page>();
		int ret = 0;
		String pageCompleteName = "";
	    String pageName = "";
		String pageSubpackage = "";
		String[] pagePath;
		//if (targetPageName.startsWith("Panorama.IMM")) {
		//	testDataFilePath = "./generatedCode/testDataIMM.xlsx";
		//	isImm = true;
		//}else {
		//	testDataFilePath = "./generatedCode/testData.xlsx";
		//	isImm = false;
		//}
		// TODO: Read testData.xlsx
		ExcelUtils.setExcelFile(testDataFilePath);
		//TODO:
		if (targetPageName.isEmpty()) {
		//	return;
			//TODO: yes = 0; no = 1
			if( JOptionPane.showConfirmDialog(null,
				    "Are you sure you want to regenerate all pages in " + testDataFilePath + "?",
				    "Warning!!!",
				    JOptionPane.YES_NO_OPTION) == 1) {
				return -1;
			}
		}

		for (int pageInd = 0; pageInd < ExcelUtils.getSheetsCount(); pageInd++) {
			pageCompleteName = ExcelUtils.setSheet(pageInd);
			
			//TODO:
			if(!targetPageName.isEmpty()) {
			if (!targetPageName.contains(pageCompleteName)) {
				continue;
			}
			}

			pagePath = pageCompleteName.split("\\.");

			if (pagePath.length > 1) {
				pageSubpackage = pagePath[0];
				pageName = pagePath[1];
			}
			fields = new ArrayList<Field>();
			verifyPageBody = new ArrayList<String>();
			// TODO: Open PageObject file
			this.openPageClass(pageSubpackage, pageName,objectRepositoryJSONPath);
			// TODO: Add class members
			this.addClassMembers(pageCompleteName, pageName);
			// TODO: Add fields methods
			this.generatePageMethods(fields.toArray(new Field[0]), pageName);
			
			//TODO: add page very method			
			this.buildPageMethodVerifyPage(pageName);
			
			// TODO: Close PageObject file
			this.closePageClass(pageName);

			// TODO: Build VerifyPage method str
			buildMethodVerifyPage(pageSubpackage,pageName);
			System.out.println(verifyPageMethod);

			if (doSourceFileUpdate) {
				this.updateSource(CodeGenerator.pageClassPath, sourcePath + File.separator + pageSubpackage, pageName + ".java");
			}
		}
		
		return ret;
	}

	private void updateSource(String sourcePath, String destPath, String fileName) throws IOException {
		// File dir = new File(".");
		BufferedReader in = null;
		BufferedWriter out = null;
		try {
			// String source = dir.getCanonicalPath() + File.separator + "Code.txt";
			String source = new File(sourcePath).getCanonicalPath() + File.separator + fileName;
			String dest = new File(destPath).getCanonicalPath() + File.separator + fileName;

			File fin = new File(source);
			FileInputStream fis = new FileInputStream(fin);
			in = new BufferedReader(new InputStreamReader(fis));

			FileWriter fstream = new FileWriter(dest, false);
			out = new BufferedWriter(fstream);

			String aLine = null;
			while ((aLine = in.readLine()) != null) {
				out.write(aLine);
				out.newLine();
			}
		} catch (Exception e) {
			throw e;
		} finally {
			in.close();
			out.close();
		}
	}

	private void openPageClass(String pageSubpackage, String pageName,String objectRepositoryJSONPath) throws IOException {
		pageClassPath = CodeGenerator.pageClassPath + pageName + ".java";

		clearFile();

		outPageCode = null;
		outPageCode = new BufferedWriter(new FileWriter(pageClassPath, true));

		outPageCode.write("package pageObjects" + ((pageSubpackage.length() > 0) ? "." + pageSubpackage : "") + ";");
		outPageCode.newLine();
		
		outPageCode.write("import java.util.List;");
		outPageCode.newLine();
		outPageCode.write("import org.junit.Assert;");
		outPageCode.newLine();
		outPageCode.write("import org.openqa.selenium.WebDriver;");
		outPageCode.newLine();
		outPageCode.write("import org.openqa.selenium.WebElement;");
		outPageCode.newLine();
		outPageCode.write("import org.openqa.selenium.interactions.Actions;");
		outPageCode.newLine();
		outPageCode.write("import org.openqa.selenium.JavascriptExecutor;");
		outPageCode.newLine();
		//import org.openqa.selenium.By;
		outPageCode.write("import org.openqa.selenium.By;");		
		outPageCode.newLine();
		outPageCode.write("import selenium_custom.support.pagefactory.FileBasedElementLocatorFactory;");
		outPageCode.newLine();
		outPageCode.write("import selenium_custom.support.pagefactory.SearchWith;");
		outPageCode.newLine();
		outPageCode.write("import com.aventstack.extentreports.ExtentTest;");
		outPageCode.newLine();
		outPageCode.write("import org.openqa.selenium.support.ui.Select;");
		outPageCode.newLine();
		outPageCode.write("import org.openqa.selenium.support.PageFactory;");
		outPageCode.newLine();
		outPageCode.write("import utility.Properties;");
		outPageCode.newLine();
		outPageCode.write("import utility.ObjectRepository;");
		outPageCode.newLine();
		outPageCode.newLine();
		outPageCode.write("public class " + pageName + " extends  pageObjects.BasePage {");
		outPageCode.newLine();
		outPageCode.newLine();
		outPageCode.write("public static final String PAGE = \"" + pageSubpackage + "." + pageName + "\";");
		outPageCode.newLine();
		outPageCode.write("public static final String ObjectRepositoryJSON = \"" + objectRepositoryJSONPath + "\";");		
		outPageCode.newLine();
		
		outPageCode.close();
	}

	private void addClassMembers(String pageCompleteName, String pageName) throws Exception {
		verifyPageMethod = "";		

		outPageCode = new BufferedWriter(new FileWriter(pageClassPath, true));

		ExcelUtils.setSheet(pageCompleteName);

		for (int row = 1; row < ExcelUtils.getRowCount(pageCompleteName); row++) {
			Field field = new Field(ExcelUtils.getCellData(row, 0), ExcelUtils.getCellData(row, 1),
					ExcelUtils.getCellData(row, 2), ExcelUtils.getCellData(row, 3), ExcelUtils.getCellData(row, 4),
					ExcelUtils.getCellData(row, 5));

			fields.add(field);
			outPageCode.newLine();
			//outPageCode.write("@FindBy(how=How." + field.identifyBy + ", using=\"" + field.identifier + "\")");
			outPageCode.write("@SearchWith (inPage = "+pageName+".PAGE, locatorsFile = ObjectRepositoryJSON, name = \"" + field.objectLabel + "\")");
			
			outPageCode.newLine();
			outPageCode.write("private WebElement " + field.objectLabel + ";");
			if (!field.expectedValue.equalsIgnoreCase("NA")) {
				outPageCode.newLine();
				outPageCode.write(
						"private String defaultvalue_" + field.objectLabel + " = \"" + field.expectedValue + "\";");
				outPageCode.newLine();
				outPageCode.write("public String defaultvalue_" + field.objectLabel + " (){");
				outPageCode.newLine();
				outPageCode.write("return defaultvalue_" + field.objectLabel + ";");
				outPageCode.newLine();
				outPageCode.write("}");
				outPageCode.newLine();
			}
			outPageCode.newLine();

			// TODO: add verify member to verifyPageMethod
			if (field.addToPageVerify) {
				addMemberToVerifyPage(pageName, field.objectLabel);
				
				verifyPageBody.add("action = \""+pageName+" ["+field.objectLabel+"]\";");
				//verifyPageBody.add("verifyEllementPresent(\""+field.objectLabel+"\", this, action, driver, test);");
				verifyPageBody.add("if (verifyPresent_" + field.objectLabel + "(driver, properties) == null) {");
				verifyPageBody.add("test.fail(action + \" - not present\");");
				verifyPageBody.add("} else {");
				verifyPageBody.add("test.pass(action + \" - verified\");");
				verifyPageBody.add("}");
				
			}

		}
		outPageCode.close();
	}

	private void closePageClass(String pageName) throws IOException {
		// pageClassPath = pageClassPath + pageName + ".java";

		outPageCode = null;
		outPageCode = new BufferedWriter(new FileWriter(pageClassPath, true));
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
		outPageCode.close();

		pageClassPath = pageClassPath.replace(pageName + ".java", "");
	}

	/**
	 * To generate code for Page Object Methods in to a file
	 * 
	 * @param fields
	 *            Fields[] fields or locators for which code to be generated
	 * 
	 */
	public void generatePageMethods(Field[] fields, String pageName) throws IOException {

		// pageObjectMethodsFilePath="./generatedCode/code_pom.txt";

		// clearFile();
		
		
		for (Field field : fields) {
			String fieldName = field.objectName;
			System.out.println("Object: " + fieldName);
			this.addObjectMethods(field, pageName);
			
		}
	}

	/**
	 * To clear the file in which code will be generated
	 * 
	 */
	private void clearFile() throws IOException {
		// out=null;
		outPageCode = new BufferedWriter(new FileWriter(pageClassPath, false));
		outPageCode.close();

	}

	/**
	 * TO generate code for Text boxes
	 * 
	 * @param filedname
	 *            String
	 * 
	 */
	private void addObjectMethods(Field field, String pageName) throws IOException {
		List<String> methodType = getMethodTypesToBeGenerated(field.objectType);
		if (methodType.size() > 0)
			outPageCode = new BufferedWriter(new FileWriter(pageClassPath, true));

		if (methodType.contains("fill")) {
			// ********Fill**************************
			this.fillMethod(field);
		}
		// ********Clear**************************
		if (methodType.contains("clear")) {
			this.clearMethod(field);

		}
		// ********Click**************************
		if (methodType.contains("click")) {
			this.clickMethod(field);
		}

		// ********ClickActions**************************
		if (methodType.contains("clickactions")) {
			this.clickActionsMethod(field);
		}

		// ********clickjavascriptexecutor**************************
		if (methodType.contains("clickjavascriptexecutor")) {
			this.clickJavascriptExecutorMethod(field);
		}

		// ********GetText**************************
		if (methodType.contains("gettext")) {
			if (field.objectType.equalsIgnoreCase("TextBox")) {
				this.getAttributeValueMethod(field);
			} else {
				this.gettextMethod(field);
			}
		}

		// ********AssertText**************************
		if (methodType.contains("asserttext")) {
			this.asserttextMethod(field);
		}
		// ********VerifyText**************************
		if (methodType.contains("verifytext")) {
			this.verifytextMethod(field);
		}
		// VerifyAttribute
		if (methodType.contains("verifyattribute")) {
			this.verifyattributeMethod(field);
		}
		// verifyPresent
		if (methodType.contains("verifypresent")) {
			this.verifypresentMethod(field, pageName);
		}
		//verifyEnabledMethod
		if (methodType.contains("verifyenabled")) {
			this.verifyenabledMethod(field);
		}
		// getElement
		if (methodType.contains("getelement")) {
			this.getelementMethod(field, pageName);
		}
		// ************hoverover
		if (methodType.contains("hoverover")) {
			this.hoveroverMethod(field);
		}
		// ************select
		if (methodType.contains("select")) {
			if (field.objectType.equalsIgnoreCase("DropDown")) {
				this.selectFromDropDownMethod(field);
			}else if (field.objectType.equalsIgnoreCase("List")) {
				this.selectFromListMethod(field);
			} else {
				this.selectMethod(field);
			}

		}
		if (methodType.contains("selectbyind")) {
			if (field.objectType.equalsIgnoreCase("List")) {
				this.selectByIndFromListMethod(field);
			}
			
		}
		if (methodType.contains("deselect")) {
			if (field.objectType.equalsIgnoreCase("DropDown")) {
				this.unselectFromDropDownMethod(field);
			} else {
				this.deselectMethod(field);
			}
		}
		// ************getSelectedText
		if (methodType.contains("getselectedtext")) {
			this.getSelectedDropDownTextMethod(field);
		}
		// ************getSelectedId
		if (methodType.contains("getselectedid")) {
			this.getSelectedIDDropDownMethod(field);
		}
		// ************isSelected
		if (methodType.contains("isselected")) {
			this.isselectedMethod(field);
		}
		outPageCode.close();
	}

	private void clickMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public void click_" + field.objectLabel + "(Properties properties){");
		outPageCode.newLine();
		outPageCode.write(field.objectLabel + ".click();");
		outPageCode.newLine();
		outPageCode.write("try{Thread.sleep(properties.waitShort);}catch(Exception e){}");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}

	private void clickActionsMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public void click_" + field.objectLabel + "_Actions(WebDriver driver, Properties properties){");
		outPageCode.newLine();
		outPageCode.write("Actions builder = new Actions(driver);");
		outPageCode.newLine();
		outPageCode
				.write("builder.moveToElement(" + field.objectLabel + ").click(" + field.objectLabel + ").perform();");
		outPageCode.newLine();
		outPageCode.write("try{Thread.sleep(properties.waitShort);}catch(Exception e){}");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}

	private void clickJavascriptExecutorMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public void click_" + field.objectLabel + "_JavascriptExecutor(WebDriver driver, Properties properties){");
		outPageCode.newLine();
		outPageCode.write("JavascriptExecutor executor = (JavascriptExecutor) driver;");
		outPageCode.newLine();
		outPageCode
				.write("executor.executeScript(\"arguments[0].click();window.focus();\", " + field.objectLabel + ");");
		outPageCode.newLine();
		outPageCode.write("try{Thread.sleep(properties.waitShort);}catch(Exception e){}");

		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}

	private void hoveroverMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public void hoverover_" + field.objectLabel + "(WebDriver driver, Properties properties){");
		outPageCode.newLine();
		outPageCode.write("Actions builder = new Actions(driver);");
		outPageCode.newLine();
		outPageCode.write("builder.moveToElement(" + field.objectLabel + ").perform();");
		outPageCode.newLine();
		outPageCode.write(field.objectLabel + ".click();");
		outPageCode.newLine();
		outPageCode.write("try{Thread.sleep(properties.waitShort);}catch(Exception e){}");

		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}

	private void gettextMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public String getText_" + field.objectLabel + "(){");
		outPageCode.newLine();

		outPageCode.write("return " + field.objectLabel + ".getText();");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();

	}

	private void asserttextMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public void assertText_" + field.objectLabel + "(String expectedValue){");
		outPageCode.newLine();

		outPageCode.write("Assert.assertEquals(expectedValue, " + field.objectLabel + ".getText());");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}

	private void verifytextMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public boolean verifyText_" + field.objectLabel + "(String expectedValue){");
		outPageCode.newLine();
		outPageCode.write("if(" + field.objectLabel + ".getText().equalsIgnoreCase(expectedValue) ){");
		outPageCode.newLine();
		outPageCode.write("return true;");
		outPageCode.newLine();
		outPageCode.write("}else{");
		outPageCode.newLine();
		outPageCode.write("return false;");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}

	private void verifyattributeMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public boolean verifyAttribute_" + field.objectLabel
				+ "(String attributeName, String expectedValue){");
		outPageCode.newLine();
		outPageCode
				.write("if(" + field.objectLabel + ".getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){");
		outPageCode.newLine();
		outPageCode.write("return true;");
		outPageCode.newLine();
		outPageCode.write("}else{");
		outPageCode.newLine();
		outPageCode.write("return false;");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}

	private void verifypresentMethod(Field field, String pageName) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public WebElement verifyPresent_" + field.objectLabel + "(WebDriver driver, Properties properties){");
		outPageCode.newLine();
		outPageCode.write("if (getElement_"+field.objectLabel+"(driver, properties) == null) {");
		outPageCode.newLine();
		outPageCode.write("if(properties.reportingLevel < 4) return null;");
		outPageCode.newLine();
		outPageCode.write("ObjectRepository.updateRepository("+ pageName +".PAGE, \""+field.objectLabel+"\");");
		outPageCode.newLine();
		outPageCode.write("PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);");
		outPageCode.newLine();
		outPageCode.write("if (getElement_"+ field.objectLabel+"(driver, properties)==null) return null;");
		outPageCode.newLine();		
		outPageCode.write("}");
		outPageCode.newLine();
		
		outPageCode.write(field.objectLabel + ".isDisplayed();");
		outPageCode.newLine();
		
		outPageCode.write("return "+field.objectLabel+";");
		outPageCode.newLine();		
		
		outPageCode.write("}");
		outPageCode.newLine();
	}
	
	private void verifyenabledMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public WebElement verifyEnabled_" + field.objectLabel + "(Properties properties) throws Exception {");
		outPageCode.newLine();
		outPageCode.write("try{");
		outPageCode.newLine();
		outPageCode.write(field.objectLabel + ".isDisplayed();");
		outPageCode.newLine();
		outPageCode.write("Thread.sleep(properties.waitLong);");
		outPageCode.newLine();
		outPageCode.write("if(!"+field.objectLabel+".isEnabled()) {");
		outPageCode.newLine();
		outPageCode.write("throw new Exception(\""+field.objectLabel+" is not Enabled\");");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
		outPageCode.write("return " + field.objectLabel + ";");
		outPageCode.newLine();
		outPageCode.write("}catch (org.openqa.selenium.NoSuchElementException e){");
		outPageCode.newLine();
		outPageCode.write("return null;");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}

	private void getelementMethod(Field field, String pageName) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public WebElement getElement_" + field.objectLabel + "(WebDriver driver, Properties properties){");
		outPageCode.newLine();
		outPageCode.write("try{");
		outPageCode.newLine();
		outPageCode.write("return waitForObject(driver, properties, "+ pageName +".PAGE, \""+field.objectLabel+"\");");
		outPageCode.newLine();
		outPageCode.write("}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){");
		outPageCode.newLine();
		outPageCode.write("return null;");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}

	private void isselectedMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public boolean isChecked_" + field.objectLabel + "(){");
		outPageCode.newLine();
		outPageCode.write("return " + field.objectLabel + ".isSelected();");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}

	// private void selectMethod(Field field) throws IOException{
	// outPageCode.newLine();
	// outPageCode.write("public void select_"+field.objectLabel+"(){");
	// outPageCode.newLine();
	// outPageCode.write(field.objectLabel + ".click();");
	// outPageCode.newLine();
	// outPageCode.write("}");
	// outPageCode.newLine();
	// }

	private void selectMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public void select_" + field.objectLabel + "(Properties properties){");
		outPageCode.newLine();
		outPageCode.write("if(!" + field.objectLabel + ".isSelected()){");
		outPageCode.newLine();
		outPageCode.write(field.objectLabel + ".click();");
		outPageCode.newLine();
		outPageCode.write("try{Thread.sleep(properties.waitShort);}catch(Exception e){}");

		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}

	private void deselectMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public void deSelect_" + field.objectLabel + "(Properties properties){");
		outPageCode.newLine();
		outPageCode.write("if(" + field.objectLabel + ".isSelected()){");
		outPageCode.newLine();
		outPageCode.write(field.objectLabel + ".click();");
		outPageCode.newLine();
		outPageCode.write("try{Thread.sleep(properties.waitShort);}catch(Exception e){}");

		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}

	private void fillMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write(
				"public void fill_" + field.objectLabel + "(String expectedValue, long millis) throws Exception {");
		outPageCode.newLine();
		outPageCode.write(field.objectLabel + ".clear();");
		outPageCode.newLine();
		outPageCode.write("if(expectedValue.trim().length()>0){");
		outPageCode.newLine();
		outPageCode.write(field.objectLabel + ".sendKeys(expectedValue);");
		outPageCode.newLine();
		outPageCode.write("if(millis >0) {Thread.sleep(millis);}");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}

	private void clearMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public  void clear_" + field.objectLabel + "(Properties properties){");
		outPageCode.newLine();
		outPageCode.write(field.objectLabel + ".clear();");
		outPageCode.newLine();
		outPageCode.write("try{Thread.sleep(properties.waitShort);}catch(Exception e){}");

		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();

	}

	private void getAttributeValueMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public String getText_" + field.objectLabel + "(){");
		outPageCode.newLine();
		outPageCode.write("return " + field.objectLabel + ".getAttribute(" + "\"value\"" + ");");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}
	
	private void selectFromListMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public void select_" + field.objectLabel + "(String inputdata, Properties properties){");
		outPageCode.newLine();
		outPageCode.write("if(inputdata.trim().length()==0)return;");
		outPageCode.newLine(); //List<WebElement> options = RO6016BabyBirthEventDropDown.findElements(By.tagName("li"));
		outPageCode.write("List<WebElement> options = " + field.objectLabel + ".findElements(By.tagName(\"li\"));");
		outPageCode.newLine();
		outPageCode.write("for (WebElement option : options) {");
		outPageCode.newLine();
		outPageCode.write("if (option.getText().equalsIgnoreCase(inputdata)) {");
		outPageCode.newLine();
		outPageCode.write("option.click();");
		outPageCode.newLine();
		outPageCode.write("break;}}");
		outPageCode.newLine();
		outPageCode.write("try{Thread.sleep(properties.waitShort);}catch(Exception e){}");

		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}
	
	private void selectByIndFromListMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public void selectbyind_" + field.objectLabel + "(int inputdata, Properties properties) throws Exception {");
		outPageCode.newLine();
		outPageCode.write("if(inputdata < 0)return;");
		outPageCode.newLine(); //List<WebElement> options = RO6016BabyBirthEventDropDown.findElements(By.tagName("li"));
		outPageCode.write("List<WebElement> options = " + field.objectLabel + ".findElements(By.tagName(\"li\"));");
		outPageCode.newLine();
		outPageCode.write("if (inputdata > options.size()-1) throw new Exception (\"Inputdata [\" + inputdata + \"] is out of range [\" + options.size() + \"]\");");
		outPageCode.newLine();
		outPageCode.write("options.get(inputdata).click();");
		outPageCode.newLine();
		outPageCode.write("try{Thread.sleep(properties.waitShort);}catch(Exception e){}");

		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}

	private void selectFromDropDownMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public void select_" + field.objectLabel + "(String inputdata, Properties properties){");
		outPageCode.newLine();
		outPageCode.write("if(inputdata.trim().length()==0)return;");
		outPageCode.newLine();
		outPageCode.write("new Select (" + field.objectLabel + ").selectByVisibleText(inputdata);");
		outPageCode.newLine();
		outPageCode.write("try{Thread.sleep(properties.waitShort);}catch(Exception e){}");

		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}

	private void unselectFromDropDownMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public void deSelect_" + field.objectLabel + "(String inputdata, Properties properties){");
		outPageCode.newLine();
		outPageCode.write("new Select (" + field.objectLabel + ").deselectByVisibleText(inputdata);");
		outPageCode.newLine();
		outPageCode.write("try{Thread.sleep(properties.waitShort);}catch(Exception e){}");

		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}

	private void getSelectedDropDownTextMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public String getSelectedText_" + field.objectLabel + "(){");
		outPageCode.newLine();
		outPageCode.write("return new Select (" + field.objectLabel + ").getFirstSelectedOption().getText();");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}

	private void getSelectedIDDropDownMethod(Field field) throws IOException {
		outPageCode.newLine();
		outPageCode.write("public String getSelectedID_" + field.objectLabel + "(){");
		outPageCode.newLine();
		outPageCode.write(
				"return new Select (" + field.objectLabel + ").getFirstSelectedOption().getAttribute(\"value\");");
		outPageCode.newLine();
		outPageCode.write("}");
		outPageCode.newLine();
	}

	/**
	 * TO get particular property from config
	 * 
	 * @param propertyName
	 *            String
	 * 
	 */

	public String getPropertyValue(String propertyName) {

		String directory = System.getProperty("user.dir");

		String propFileName = directory + "/config.properties";

		File file = new File(propFileName);

		FileInputStream fileInput = null;

		try {
			fileInput = new FileInputStream(file);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		Properties prop = new Properties();

		try {
			prop.load(fileInput);
		} catch (IOException e) {
			e.printStackTrace();
		}
		String propertyValue = prop.getProperty(propertyName);

		return propertyValue;
	}

	/**
	 * To get method types for particular element type in to list
	 * 
	 * @param methodType
	 *            String
	 * 
	 */

	private List<String> getMethodTypesToBeGenerated(String methodType) {
		List<String> methodTypesList = new ArrayList<String>();
		String methods = getPropertyValue(methodType);
		String[] methodTypesString = methods.toLowerCase().split(",");
		for (int i = 0; i < methodTypesString.length; i++) {
			methodTypesList.add(methodTypesString[i]);
		}

		return methodTypesList;
	}

	private void addMemberToVerifyPage(String pageName, String memberName) {
		verifyPageMethod += "action = \"" + pageName + " [" + memberName + "]\";";
		verifyPageMethod += "\n";
		verifyPageMethod += "if(" + pageName + ".verifyPresent_" + memberName + "(driver,properties)!=null) {";
		verifyPageMethod += "\n";
		verifyPageMethod += "test.pass(action + \" - verified\");";
		verifyPageMethod += "\n";
		verifyPageMethod += "}else {";
		verifyPageMethod += "\n";
		verifyPageMethod += "test.fail(action + \" - not present\");";
		verifyPageMethod += "\n";
		verifyPageMethod += "}";
		verifyPageMethod += "\n\n";
	}

	private void buildMethodVerifyPage(String pageSubpackage, String pageName) {
		verifyPageMethod = "public static void Validate" + pageName
				+ "(WebDriver driver,ExtentTest test,Properties properties) throws Exception{\n"
				+ "String action = \"\";\n"
				+ "boolean isPass = true;\n"
				+ "try{\n"
				+ "pageObjects."+pageSubpackage+"." + pageName + " " + pageName
				//+ " = PageFactory.initElements(driver, pageObjects."+pageSubpackage+"." + pageName + ".class);\n\n"
				+"=(pageObjects."+pageSubpackage+"." + pageName+")BasePage.getWebPage(pageObjects."+pageSubpackage+"." + pageName+".PAGE, driver);\n\n"
				+ verifyPageMethod + "\n";
//pageObjects.PEAR.WelcomePage WelcomePage=(pageObjects.PEAR.WelcomePage)BasePage.getWebPage(pageObjects.PEAR.WelcomePage.PAGE, driver);
		verifyPageMethod += "if (test.getStatus() != Status.PASS) {\n"
				+ "BaseAction.takeScreenShot(action, test, driver, reportFolder);\n" + "}\n" + "}catch (Exception e){\n"
				+ "test.fail(action + \" - failed\");\n" + "throw e;\n" + "}\n" + "}";
	}
	
	private void buildPageMethodVerifyPage(String pageName) throws Exception {
		if(this.verifyPageBody.size()==0) {
			return;
		}
		
		try {
			outPageCode = new BufferedWriter(new FileWriter(pageClassPath, true));
			
			outPageCode.write("public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {");
			outPageCode.newLine();
			outPageCode.write("String action = \"\";");
			outPageCode.newLine();
			outPageCode.write("try {");
			outPageCode.newLine();
			
			for(String line : this.verifyPageBody) {
				outPageCode.write(line);
				outPageCode.newLine();
			}
			
			outPageCode.write("} catch (Exception e) {");
			outPageCode.newLine();
			outPageCode.write("test.fail(action + \" - failed\");");
			outPageCode.newLine();
			outPageCode.write("throw e;");
			outPageCode.newLine();
			outPageCode.write("}}");
			outPageCode.newLine();
		}catch (Exception e) {
			throw e;
		}finally {
			outPageCode.close();
		}
	}

}
