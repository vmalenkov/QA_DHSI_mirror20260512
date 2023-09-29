package pageObjects.IPHIS;
import java.util.List;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.By;
import selenium_custom.support.pagefactory.FileBasedElementLocatorFactory;
import selenium_custom.support.pagefactory.SearchWith;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.PageFactory;
import utility.Properties;
import utility.ObjectRepository;

public class CaseSrh extends  pageObjects.BasePage {

public static final String PAGE = "IPHIS.CaseSrh";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_IPHIS.json";

@SearchWith (inPage = CaseSrh.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OutbreakTypeDropDown")
private WebElement OutbreakTypeDropDown;

@SearchWith (inPage = CaseSrh.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OutbreakNameTextBox")
private WebElement OutbreakNameTextBox;

@SearchWith (inPage = CaseSrh.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

public boolean verifyAttribute_OutbreakTypeDropDown(String attributeName, String expectedValue){
if(OutbreakTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OutbreakTypeDropDown(WebDriver driver, Properties properties){
if (getElement_OutbreakTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CaseSrh.PAGE, "OutbreakTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OutbreakTypeDropDown(driver, properties)==null) return null;
}
OutbreakTypeDropDown.isDisplayed();
return OutbreakTypeDropDown;
}

public WebElement verifyEnabled_OutbreakTypeDropDown(Properties properties) throws Exception {
try{
OutbreakTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OutbreakTypeDropDown.isEnabled()) {
throw new Exception("OutbreakTypeDropDown is not Enabled");
}
return OutbreakTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OutbreakTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CaseSrh.PAGE, "OutbreakTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OutbreakTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (OutbreakTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_OutbreakTypeDropDown(String inputdata, Properties properties){
new Select (OutbreakTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_OutbreakTypeDropDown(){
return new Select (OutbreakTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_OutbreakTypeDropDown(){
return new Select (OutbreakTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_OutbreakNameTextBox(String expectedValue, long millis) throws Exception {
OutbreakNameTextBox.clear();
if(expectedValue.trim().length()>0){
OutbreakNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OutbreakNameTextBox(Properties properties){
OutbreakNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OutbreakNameTextBox(Properties properties){
OutbreakNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OutbreakNameTextBox(){
return OutbreakNameTextBox.getAttribute("value");
}

public void assertText_OutbreakNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OutbreakNameTextBox.getText());
}

public boolean verifyText_OutbreakNameTextBox(String expectedValue){
if(OutbreakNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OutbreakNameTextBox(String attributeName, String expectedValue){
if(OutbreakNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OutbreakNameTextBox(WebDriver driver, Properties properties){
if (getElement_OutbreakNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CaseSrh.PAGE, "OutbreakNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OutbreakNameTextBox(driver, properties)==null) return null;
}
OutbreakNameTextBox.isDisplayed();
return OutbreakNameTextBox;
}

public WebElement verifyEnabled_OutbreakNameTextBox(Properties properties) throws Exception {
try{
OutbreakNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OutbreakNameTextBox.isEnabled()) {
throw new Exception("OutbreakNameTextBox is not Enabled");
}
return OutbreakNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OutbreakNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CaseSrh.PAGE, "OutbreakNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OutbreakNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OutbreakNameTextBox).perform();
OutbreakNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton(Properties properties){
SearchButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchButton).click(SearchButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchButton(String attributeName, String expectedValue){
if(SearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchButton(WebDriver driver, Properties properties){
if (getElement_SearchButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CaseSrh.PAGE, "SearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchButton(driver, properties)==null) return null;
}
SearchButton.isDisplayed();
return SearchButton;
}

public WebElement verifyEnabled_SearchButton(Properties properties) throws Exception {
try{
SearchButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchButton.isEnabled()) {
throw new Exception("SearchButton is not Enabled");
}
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CaseSrh.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "CaseSrh [OutbreakTypeDropDown]";
if (verifyPresent_OutbreakTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CaseSrh [OutbreakNameTextBox]";
if (verifyPresent_OutbreakNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CaseSrh [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
