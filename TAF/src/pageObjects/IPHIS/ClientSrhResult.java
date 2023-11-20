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

public class ClientSrhResult extends  pageObjects.BasePage {

public static final String PAGE = "IPHIS.ClientSrhResult";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_IPHIS.json";

@SearchWith (inPage = ClientSrhResult.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ExactNameMatch_HeaderTextBox")
private WebElement ExactNameMatch_HeaderTextBox;

@SearchWith (inPage = ClientSrhResult.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientID_HeaderTextBox")
private WebElement ClientID_HeaderTextBox;

@SearchWith (inPage = ClientSrhResult.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientSrhResult_NoClientLabel")
private WebElement ClientSrhResult_NoClientLabel;

@SearchWith (inPage = ClientSrhResult.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientID_1st_ClientWebElement")
private WebElement ClientID_1st_ClientWebElement;

@SearchWith (inPage = ClientSrhResult.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Select_1st_ClientButton")
private WebElement Select_1st_ClientButton;

@SearchWith (inPage = ClientSrhResult.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Detail_1st_ClientButton")
private WebElement Detail_1st_ClientButton;

@SearchWith (inPage = ClientSrhResult.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddClientButton")
private WebElement AddClientButton;

public void fill_ExactNameMatch_HeaderTextBox(String expectedValue, long millis) throws Exception {
ExactNameMatch_HeaderTextBox.clear();
if(expectedValue.trim().length()>0){
ExactNameMatch_HeaderTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ExactNameMatch_HeaderTextBox(Properties properties){
ExactNameMatch_HeaderTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExactNameMatch_HeaderTextBox(Properties properties){
ExactNameMatch_HeaderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ExactNameMatch_HeaderTextBox(){
return ExactNameMatch_HeaderTextBox.getAttribute("value");
}

public void assertText_ExactNameMatch_HeaderTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ExactNameMatch_HeaderTextBox.getText());
}

public boolean verifyText_ExactNameMatch_HeaderTextBox(String expectedValue){
if(ExactNameMatch_HeaderTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ExactNameMatch_HeaderTextBox(String attributeName, String expectedValue){
if(ExactNameMatch_HeaderTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExactNameMatch_HeaderTextBox(WebDriver driver, Properties properties){
if (getElement_ExactNameMatch_HeaderTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSrhResult.PAGE, "ExactNameMatch_HeaderTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ExactNameMatch_HeaderTextBox(driver, properties)==null) return null;
}
ExactNameMatch_HeaderTextBox.isDisplayed();
return ExactNameMatch_HeaderTextBox;
}

public WebElement verifyEnabled_ExactNameMatch_HeaderTextBox(Properties properties) throws Exception {
try{
ExactNameMatch_HeaderTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ExactNameMatch_HeaderTextBox.isEnabled()) {
throw new Exception("ExactNameMatch_HeaderTextBox is not Enabled");
}
return ExactNameMatch_HeaderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExactNameMatch_HeaderTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSrhResult.PAGE, "ExactNameMatch_HeaderTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ExactNameMatch_HeaderTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExactNameMatch_HeaderTextBox).perform();
ExactNameMatch_HeaderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ClientID_HeaderTextBox(String expectedValue, long millis) throws Exception {
ClientID_HeaderTextBox.clear();
if(expectedValue.trim().length()>0){
ClientID_HeaderTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClientID_HeaderTextBox(Properties properties){
ClientID_HeaderTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientID_HeaderTextBox(Properties properties){
ClientID_HeaderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientID_HeaderTextBox(){
return ClientID_HeaderTextBox.getAttribute("value");
}

public void assertText_ClientID_HeaderTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ClientID_HeaderTextBox.getText());
}

public boolean verifyText_ClientID_HeaderTextBox(String expectedValue){
if(ClientID_HeaderTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientID_HeaderTextBox(String attributeName, String expectedValue){
if(ClientID_HeaderTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientID_HeaderTextBox(WebDriver driver, Properties properties){
if (getElement_ClientID_HeaderTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSrhResult.PAGE, "ClientID_HeaderTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientID_HeaderTextBox(driver, properties)==null) return null;
}
ClientID_HeaderTextBox.isDisplayed();
return ClientID_HeaderTextBox;
}

public WebElement verifyEnabled_ClientID_HeaderTextBox(Properties properties) throws Exception {
try{
ClientID_HeaderTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientID_HeaderTextBox.isEnabled()) {
throw new Exception("ClientID_HeaderTextBox is not Enabled");
}
return ClientID_HeaderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientID_HeaderTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSrhResult.PAGE, "ClientID_HeaderTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientID_HeaderTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientID_HeaderTextBox).perform();
ClientID_HeaderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSrhResult_NoClientLabel(Properties properties){
ClientSrhResult_NoClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSrhResult_NoClientLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSrhResult_NoClientLabel).click(ClientSrhResult_NoClientLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSrhResult_NoClientLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientSrhResult_NoClientLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientSrhResult_NoClientLabel(){
return ClientSrhResult_NoClientLabel.getText();
}

public void assertText_ClientSrhResult_NoClientLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientSrhResult_NoClientLabel.getText());
}

public boolean verifyText_ClientSrhResult_NoClientLabel(String expectedValue){
if(ClientSrhResult_NoClientLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientSrhResult_NoClientLabel(String attributeName, String expectedValue){
if(ClientSrhResult_NoClientLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSrhResult_NoClientLabel(WebDriver driver, Properties properties){
if (getElement_ClientSrhResult_NoClientLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSrhResult.PAGE, "ClientSrhResult_NoClientLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientSrhResult_NoClientLabel(driver, properties)==null) return null;
}
ClientSrhResult_NoClientLabel.isDisplayed();
return ClientSrhResult_NoClientLabel;
}

public WebElement verifyEnabled_ClientSrhResult_NoClientLabel(Properties properties) throws Exception {
try{
ClientSrhResult_NoClientLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientSrhResult_NoClientLabel.isEnabled()) {
throw new Exception("ClientSrhResult_NoClientLabel is not Enabled");
}
return ClientSrhResult_NoClientLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSrhResult_NoClientLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSrhResult.PAGE, "ClientSrhResult_NoClientLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientSrhResult_NoClientLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSrhResult_NoClientLabel).perform();
ClientSrhResult_NoClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientID_1st_ClientWebElement(Properties properties){
ClientID_1st_ClientWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientID_1st_ClientWebElement(){
return ClientID_1st_ClientWebElement.getText();
}

public void assertText_ClientID_1st_ClientWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ClientID_1st_ClientWebElement.getText());
}

public boolean verifyText_ClientID_1st_ClientWebElement(String expectedValue){
if(ClientID_1st_ClientWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientID_1st_ClientWebElement(String attributeName, String expectedValue){
if(ClientID_1st_ClientWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientID_1st_ClientWebElement(WebDriver driver, Properties properties){
if (getElement_ClientID_1st_ClientWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSrhResult.PAGE, "ClientID_1st_ClientWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientID_1st_ClientWebElement(driver, properties)==null) return null;
}
ClientID_1st_ClientWebElement.isDisplayed();
return ClientID_1st_ClientWebElement;
}

public WebElement verifyEnabled_ClientID_1st_ClientWebElement(Properties properties) throws Exception {
try{
ClientID_1st_ClientWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientID_1st_ClientWebElement.isEnabled()) {
throw new Exception("ClientID_1st_ClientWebElement is not Enabled");
}
return ClientID_1st_ClientWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientID_1st_ClientWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSrhResult.PAGE, "ClientID_1st_ClientWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_Select_1st_ClientButton(Properties properties){
Select_1st_ClientButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Select_1st_ClientButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Select_1st_ClientButton).click(Select_1st_ClientButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Select_1st_ClientButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Select_1st_ClientButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_Select_1st_ClientButton(String attributeName, String expectedValue){
if(Select_1st_ClientButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Select_1st_ClientButton(WebDriver driver, Properties properties){
if (getElement_Select_1st_ClientButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSrhResult.PAGE, "Select_1st_ClientButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Select_1st_ClientButton(driver, properties)==null) return null;
}
Select_1st_ClientButton.isDisplayed();
return Select_1st_ClientButton;
}

public WebElement verifyEnabled_Select_1st_ClientButton(Properties properties) throws Exception {
try{
Select_1st_ClientButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Select_1st_ClientButton.isEnabled()) {
throw new Exception("Select_1st_ClientButton is not Enabled");
}
return Select_1st_ClientButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Select_1st_ClientButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSrhResult.PAGE, "Select_1st_ClientButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_Detail_1st_ClientButton(Properties properties){
Detail_1st_ClientButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Detail_1st_ClientButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Detail_1st_ClientButton).click(Detail_1st_ClientButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Detail_1st_ClientButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Detail_1st_ClientButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_Detail_1st_ClientButton(String attributeName, String expectedValue){
if(Detail_1st_ClientButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Detail_1st_ClientButton(WebDriver driver, Properties properties){
if (getElement_Detail_1st_ClientButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSrhResult.PAGE, "Detail_1st_ClientButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Detail_1st_ClientButton(driver, properties)==null) return null;
}
Detail_1st_ClientButton.isDisplayed();
return Detail_1st_ClientButton;
}

public WebElement verifyEnabled_Detail_1st_ClientButton(Properties properties) throws Exception {
try{
Detail_1st_ClientButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Detail_1st_ClientButton.isEnabled()) {
throw new Exception("Detail_1st_ClientButton is not Enabled");
}
return Detail_1st_ClientButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Detail_1st_ClientButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSrhResult.PAGE, "Detail_1st_ClientButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddClientButton(Properties properties){
AddClientButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddClientButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddClientButton).click(AddClientButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddClientButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddClientButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddClientButton(String attributeName, String expectedValue){
if(AddClientButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddClientButton(WebDriver driver, Properties properties){
if (getElement_AddClientButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSrhResult.PAGE, "AddClientButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddClientButton(driver, properties)==null) return null;
}
AddClientButton.isDisplayed();
return AddClientButton;
}

public WebElement verifyEnabled_AddClientButton(Properties properties) throws Exception {
try{
AddClientButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddClientButton.isEnabled()) {
throw new Exception("AddClientButton is not Enabled");
}
return AddClientButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddClientButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSrhResult.PAGE, "AddClientButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ClientSrhResult [ExactNameMatch_HeaderTextBox]";
if (verifyPresent_ExactNameMatch_HeaderTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSrhResult [ClientID_HeaderTextBox]";
if (verifyPresent_ClientID_HeaderTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSrhResult [ClientSrhResult_NoClientLabel]";
if (verifyPresent_ClientSrhResult_NoClientLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSrhResult [ClientID_1st_ClientWebElement]";
if (verifyPresent_ClientID_1st_ClientWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSrhResult [Select_1st_ClientButton]";
if (verifyPresent_Select_1st_ClientButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSrhResult [Detail_1st_ClientButton]";
if (verifyPresent_Detail_1st_ClientButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSrhResult [AddClientButton]";
if (verifyPresent_AddClientButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
