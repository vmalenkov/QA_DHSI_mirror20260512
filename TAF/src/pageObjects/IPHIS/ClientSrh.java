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

public class ClientSrh extends  pageObjects.BasePage {

public static final String PAGE = "IPHIS.ClientSrh";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_IPHIS.json";

@SearchWith (inPage = ClientSrh.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HNTextBox")
private WebElement HNTextBox;

@SearchWith (inPage = ClientSrh.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LNTextBox")
private WebElement LNTextBox;

@SearchWith (inPage = ClientSrh.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FNTextBox")
private WebElement FNTextBox;

@SearchWith (inPage = ClientSrh.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenderDropDown")
private WebElement GenderDropDown;

@SearchWith (inPage = ClientSrh.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientIDTextBox")
private WebElement ClientIDTextBox;

@SearchWith (inPage = ClientSrh.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

public void fill_HNTextBox(String expectedValue, long millis) throws Exception {
HNTextBox.clear();
if(expectedValue.trim().length()>0){
HNTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HNTextBox(Properties properties){
HNTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HNTextBox(Properties properties){
HNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HNTextBox(){
return HNTextBox.getAttribute("value");
}

public void assertText_HNTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HNTextBox.getText());
}

public boolean verifyText_HNTextBox(String expectedValue){
if(HNTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HNTextBox(String attributeName, String expectedValue){
if(HNTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HNTextBox(WebDriver driver, Properties properties){
if (getElement_HNTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSrh.PAGE, "HNTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HNTextBox(driver, properties)==null) return null;
}
HNTextBox.isDisplayed();
return HNTextBox;
}

public WebElement verifyEnabled_HNTextBox(Properties properties) throws Exception {
try{
HNTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HNTextBox.isEnabled()) {
throw new Exception("HNTextBox is not Enabled");
}
return HNTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HNTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSrh.PAGE, "HNTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HNTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HNTextBox).perform();
HNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_LNTextBox(String expectedValue, long millis) throws Exception {
LNTextBox.clear();
if(expectedValue.trim().length()>0){
LNTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LNTextBox(Properties properties){
LNTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LNTextBox(Properties properties){
LNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LNTextBox(){
return LNTextBox.getAttribute("value");
}

public void assertText_LNTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LNTextBox.getText());
}

public boolean verifyText_LNTextBox(String expectedValue){
if(LNTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LNTextBox(String attributeName, String expectedValue){
if(LNTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LNTextBox(WebDriver driver, Properties properties){
if (getElement_LNTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSrh.PAGE, "LNTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LNTextBox(driver, properties)==null) return null;
}
LNTextBox.isDisplayed();
return LNTextBox;
}

public WebElement verifyEnabled_LNTextBox(Properties properties) throws Exception {
try{
LNTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LNTextBox.isEnabled()) {
throw new Exception("LNTextBox is not Enabled");
}
return LNTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LNTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSrh.PAGE, "LNTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LNTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LNTextBox).perform();
LNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_FNTextBox(String expectedValue, long millis) throws Exception {
FNTextBox.clear();
if(expectedValue.trim().length()>0){
FNTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_FNTextBox(Properties properties){
FNTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FNTextBox(Properties properties){
FNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FNTextBox(){
return FNTextBox.getAttribute("value");
}

public void assertText_FNTextBox(String expectedValue){
Assert.assertEquals(expectedValue, FNTextBox.getText());
}

public boolean verifyText_FNTextBox(String expectedValue){
if(FNTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FNTextBox(String attributeName, String expectedValue){
if(FNTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FNTextBox(WebDriver driver, Properties properties){
if (getElement_FNTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSrh.PAGE, "FNTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FNTextBox(driver, properties)==null) return null;
}
FNTextBox.isDisplayed();
return FNTextBox;
}

public WebElement verifyEnabled_FNTextBox(Properties properties) throws Exception {
try{
FNTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FNTextBox.isEnabled()) {
throw new Exception("FNTextBox is not Enabled");
}
return FNTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FNTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSrh.PAGE, "FNTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FNTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FNTextBox).perform();
FNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenderDropDown(String attributeName, String expectedValue){
if(GenderDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenderDropDown(WebDriver driver, Properties properties){
if (getElement_GenderDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSrh.PAGE, "GenderDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenderDropDown(driver, properties)==null) return null;
}
GenderDropDown.isDisplayed();
return GenderDropDown;
}

public WebElement verifyEnabled_GenderDropDown(Properties properties) throws Exception {
try{
GenderDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenderDropDown.isEnabled()) {
throw new Exception("GenderDropDown is not Enabled");
}
return GenderDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenderDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSrh.PAGE, "GenderDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GenderDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (GenderDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_GenderDropDown(String inputdata, Properties properties){
new Select (GenderDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_GenderDropDown(){
return new Select (GenderDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_GenderDropDown(){
return new Select (GenderDropDown).getFirstSelectedOption().getAttribute("value");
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
ObjectRepository.updateRepository(ClientSrh.PAGE, "ClientIDTextBox");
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
return waitForObject(driver, properties, ClientSrh.PAGE, "ClientIDTextBox");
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
ObjectRepository.updateRepository(ClientSrh.PAGE, "SearchButton");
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
return waitForObject(driver, properties, ClientSrh.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ClientSrh [HNTextBox]";
if (verifyPresent_HNTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSrh [LNTextBox]";
if (verifyPresent_LNTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSrh [FNTextBox]";
if (verifyPresent_FNTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSrh [GenderDropDown]";
if (verifyPresent_GenderDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSrh [ClientIDTextBox]";
if (verifyPresent_ClientIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSrh [SearchButton]";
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
