package pageObjects.CPP;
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

public class Eligibility extends  pageObjects.BasePage {

public static final String PAGE = "CPP.Eligibility";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CPP.json";

@SearchWith (inPage = Eligibility.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TitleLabel")
private WebElement TitleLabel;
private String defaultvalue_TitleLabel = "Eligibility confirmation";
public String defaultvalue_TitleLabel (){
return defaultvalue_TitleLabel;
}


@SearchWith (inPage = Eligibility.PAGE, locatorsFile = ObjectRepositoryJSON, name = "YesLabel")
private WebElement YesLabel;

@SearchWith (inPage = Eligibility.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LocalPHULink")
private WebElement LocalPHULink;

@SearchWith (inPage = Eligibility.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NoLabel")
private WebElement NoLabel;

@SearchWith (inPage = Eligibility.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BackToMenuButton")
private WebElement BackToMenuButton;

@SearchWith (inPage = Eligibility.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContinueButton")
private WebElement ContinueButton;

@SearchWith (inPage = Eligibility.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotEligibleLabel")
private WebElement NotEligibleLabel;
private String defaultvalue_NotEligibleLabel = "You are not eligible to book your COVID-19 vaccine appointment.";
public String defaultvalue_NotEligibleLabel (){
return defaultvalue_NotEligibleLabel;
}


public void click_TitleLabel(Properties properties){
TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TitleLabel).click(TitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TitleLabel(){
return TitleLabel.getText();
}

public void assertText_TitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, TitleLabel.getText());
}

public boolean verifyText_TitleLabel(String expectedValue){
if(TitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TitleLabel(String attributeName, String expectedValue){
if(TitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TitleLabel(WebDriver driver, Properties properties){
if (getElement_TitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Eligibility.PAGE, "TitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TitleLabel(driver, properties)==null) return null;
}
TitleLabel.isDisplayed();
return TitleLabel;
}

public WebElement verifyEnabled_TitleLabel(Properties properties) throws Exception {
try{
TitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TitleLabel.isEnabled()) {
throw new Exception("TitleLabel is not Enabled");
}
return TitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Eligibility.PAGE, "TitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TitleLabel).perform();
TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_YesLabel(Properties properties){
YesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_YesLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(YesLabel).click(YesLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_YesLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", YesLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_YesLabel(){
return YesLabel.getText();
}

public void assertText_YesLabel(String expectedValue){
Assert.assertEquals(expectedValue, YesLabel.getText());
}

public boolean verifyText_YesLabel(String expectedValue){
if(YesLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_YesLabel(String attributeName, String expectedValue){
if(YesLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_YesLabel(WebDriver driver, Properties properties){
if (getElement_YesLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Eligibility.PAGE, "YesLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_YesLabel(driver, properties)==null) return null;
}
YesLabel.isDisplayed();
return YesLabel;
}

public WebElement verifyEnabled_YesLabel(Properties properties) throws Exception {
try{
YesLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!YesLabel.isEnabled()) {
throw new Exception("YesLabel is not Enabled");
}
return YesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_YesLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Eligibility.PAGE, "YesLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_YesLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(YesLabel).perform();
YesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LocalPHULink(Properties properties){
LocalPHULink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LocalPHULink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LocalPHULink).click(LocalPHULink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LocalPHULink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LocalPHULink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LocalPHULink(){
return LocalPHULink.getText();
}

public void assertText_LocalPHULink(String expectedValue){
Assert.assertEquals(expectedValue, LocalPHULink.getText());
}

public boolean verifyText_LocalPHULink(String expectedValue){
if(LocalPHULink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LocalPHULink(String attributeName, String expectedValue){
if(LocalPHULink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LocalPHULink(WebDriver driver, Properties properties){
if (getElement_LocalPHULink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Eligibility.PAGE, "LocalPHULink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LocalPHULink(driver, properties)==null) return null;
}
LocalPHULink.isDisplayed();
return LocalPHULink;
}

public WebElement verifyEnabled_LocalPHULink(Properties properties) throws Exception {
try{
LocalPHULink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LocalPHULink.isEnabled()) {
throw new Exception("LocalPHULink is not Enabled");
}
return LocalPHULink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LocalPHULink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Eligibility.PAGE, "LocalPHULink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LocalPHULink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LocalPHULink).perform();
LocalPHULink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoLabel(Properties properties){
NoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NoLabel).click(NoLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NoLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NoLabel(){
return NoLabel.getText();
}

public void assertText_NoLabel(String expectedValue){
Assert.assertEquals(expectedValue, NoLabel.getText());
}

public boolean verifyText_NoLabel(String expectedValue){
if(NoLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NoLabel(String attributeName, String expectedValue){
if(NoLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NoLabel(WebDriver driver, Properties properties){
if (getElement_NoLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Eligibility.PAGE, "NoLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NoLabel(driver, properties)==null) return null;
}
NoLabel.isDisplayed();
return NoLabel;
}

public WebElement verifyEnabled_NoLabel(Properties properties) throws Exception {
try{
NoLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NoLabel.isEnabled()) {
throw new Exception("NoLabel is not Enabled");
}
return NoLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NoLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Eligibility.PAGE, "NoLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NoLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NoLabel).perform();
NoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToMenuButton(Properties properties){
BackToMenuButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToMenuButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BackToMenuButton).click(BackToMenuButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToMenuButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BackToMenuButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BackToMenuButton(String attributeName, String expectedValue){
if(BackToMenuButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BackToMenuButton(WebDriver driver, Properties properties){
if (getElement_BackToMenuButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Eligibility.PAGE, "BackToMenuButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BackToMenuButton(driver, properties)==null) return null;
}
BackToMenuButton.isDisplayed();
return BackToMenuButton;
}

public WebElement verifyEnabled_BackToMenuButton(Properties properties) throws Exception {
try{
BackToMenuButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BackToMenuButton.isEnabled()) {
throw new Exception("BackToMenuButton is not Enabled");
}
return BackToMenuButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BackToMenuButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Eligibility.PAGE, "BackToMenuButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ContinueButton(Properties properties){
ContinueButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContinueButton).click(ContinueButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContinueButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ContinueButton(String attributeName, String expectedValue){
if(ContinueButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContinueButton(WebDriver driver, Properties properties){
if (getElement_ContinueButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Eligibility.PAGE, "ContinueButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContinueButton(driver, properties)==null) return null;
}
ContinueButton.isDisplayed();
return ContinueButton;
}

public WebElement verifyEnabled_ContinueButton(Properties properties) throws Exception {
try{
ContinueButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContinueButton.isEnabled()) {
throw new Exception("ContinueButton is not Enabled");
}
return ContinueButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContinueButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Eligibility.PAGE, "ContinueButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NotEligibleLabel(Properties properties){
NotEligibleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NotEligibleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NotEligibleLabel).click(NotEligibleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NotEligibleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NotEligibleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NotEligibleLabel(){
return NotEligibleLabel.getText();
}

public void assertText_NotEligibleLabel(String expectedValue){
Assert.assertEquals(expectedValue, NotEligibleLabel.getText());
}

public boolean verifyText_NotEligibleLabel(String expectedValue){
if(NotEligibleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NotEligibleLabel(String attributeName, String expectedValue){
if(NotEligibleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NotEligibleLabel(WebDriver driver, Properties properties){
if (getElement_NotEligibleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Eligibility.PAGE, "NotEligibleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NotEligibleLabel(driver, properties)==null) return null;
}
NotEligibleLabel.isDisplayed();
return NotEligibleLabel;
}

public WebElement verifyEnabled_NotEligibleLabel(Properties properties) throws Exception {
try{
NotEligibleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NotEligibleLabel.isEnabled()) {
throw new Exception("NotEligibleLabel is not Enabled");
}
return NotEligibleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NotEligibleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Eligibility.PAGE, "NotEligibleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NotEligibleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NotEligibleLabel).perform();
NotEligibleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "Eligibility [TitleLabel]";
if (verifyPresent_TitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Eligibility [YesLabel]";
if (verifyPresent_YesLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Eligibility [LocalPHULink]";
if (verifyPresent_LocalPHULink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Eligibility [NoLabel]";
if (verifyPresent_NoLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Eligibility [BackToMenuButton]";
if (verifyPresent_BackToMenuButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Eligibility [ContinueButton]";
if (verifyPresent_ContinueButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Eligibility [NotEligibleLabel]";
if (verifyPresent_NotEligibleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
