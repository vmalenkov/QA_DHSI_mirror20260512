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

@SearchWith (inPage = CaseSrh.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientIDTextBox")
private WebElement ClientIDTextBox;

@SearchWith (inPage = CaseSrh.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientSubSrh_SearchButton")
private WebElement ClientSubSrh_SearchButton;

@SearchWith (inPage = CaseSrh.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientSubSrh_ClientSelectButton")
private WebElement ClientSubSrh_ClientSelectButton;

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

public void fill_ClientIDTextBox(String expectedValue, long millis) throws Exception {
ClientIDTextBox.clear();
if(expectedValue.trim().length()>0){
ClientIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClientIDTextBox(Properties properties){
ClientIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientIDTextBox(Properties properties){
ClientIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientIDTextBox(){
return ClientIDTextBox.getAttribute("value");
}

public void assertText_ClientIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ClientIDTextBox.getText());
}

public boolean verifyText_ClientIDTextBox(String expectedValue){
if(ClientIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientIDTextBox(String attributeName, String expectedValue){
if(ClientIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientIDTextBox(WebDriver driver, Properties properties){
if (getElement_ClientIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CaseSrh.PAGE, "ClientIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientIDTextBox(driver, properties)==null) return null;
}
ClientIDTextBox.isDisplayed();
return ClientIDTextBox;
}

public WebElement verifyEnabled_ClientIDTextBox(Properties properties) throws Exception {
try{
ClientIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientIDTextBox.isEnabled()) {
throw new Exception("ClientIDTextBox is not Enabled");
}
return ClientIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CaseSrh.PAGE, "ClientIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientIDTextBox).perform();
ClientIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSubSrh_SearchButton(Properties properties){
ClientSubSrh_SearchButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSubSrh_SearchButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSubSrh_SearchButton).click(ClientSubSrh_SearchButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSubSrh_SearchButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientSubSrh_SearchButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClientSubSrh_SearchButton(String attributeName, String expectedValue){
if(ClientSubSrh_SearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSubSrh_SearchButton(WebDriver driver, Properties properties){
if (getElement_ClientSubSrh_SearchButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CaseSrh.PAGE, "ClientSubSrh_SearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientSubSrh_SearchButton(driver, properties)==null) return null;
}
ClientSubSrh_SearchButton.isDisplayed();
return ClientSubSrh_SearchButton;
}

public WebElement verifyEnabled_ClientSubSrh_SearchButton(Properties properties) throws Exception {
try{
ClientSubSrh_SearchButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientSubSrh_SearchButton.isEnabled()) {
throw new Exception("ClientSubSrh_SearchButton is not Enabled");
}
return ClientSubSrh_SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSubSrh_SearchButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CaseSrh.PAGE, "ClientSubSrh_SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClientSubSrh_ClientSelectButton(Properties properties){
ClientSubSrh_ClientSelectButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSubSrh_ClientSelectButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSubSrh_ClientSelectButton).click(ClientSubSrh_ClientSelectButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSubSrh_ClientSelectButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientSubSrh_ClientSelectButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClientSubSrh_ClientSelectButton(String attributeName, String expectedValue){
if(ClientSubSrh_ClientSelectButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSubSrh_ClientSelectButton(WebDriver driver, Properties properties){
if (getElement_ClientSubSrh_ClientSelectButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CaseSrh.PAGE, "ClientSubSrh_ClientSelectButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientSubSrh_ClientSelectButton(driver, properties)==null) return null;
}
ClientSubSrh_ClientSelectButton.isDisplayed();
return ClientSubSrh_ClientSelectButton;
}

public WebElement verifyEnabled_ClientSubSrh_ClientSelectButton(Properties properties) throws Exception {
try{
ClientSubSrh_ClientSelectButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientSubSrh_ClientSelectButton.isEnabled()) {
throw new Exception("ClientSubSrh_ClientSelectButton is not Enabled");
}
return ClientSubSrh_ClientSelectButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSubSrh_ClientSelectButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CaseSrh.PAGE, "ClientSubSrh_ClientSelectButton");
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
action = "CaseSrh [ClientIDTextBox]";
if (verifyPresent_ClientIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CaseSrh [ClientSubSrh_SearchButton]";
if (verifyPresent_ClientSubSrh_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CaseSrh [ClientSubSrh_ClientSelectButton]";
if (verifyPresent_ClientSubSrh_ClientSelectButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
