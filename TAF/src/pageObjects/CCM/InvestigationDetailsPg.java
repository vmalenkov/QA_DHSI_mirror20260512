package pageObjects.CCM;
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

public class InvestigationDetailsPg extends  pageObjects.BasePage {

public static final String PAGE = "CCM.InvestigationDetailsPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CCM.json";

@SearchWith (inPage = InvestigationDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InvestigationNumberLabel")
private WebElement InvestigationNumberLabel;

@SearchWith (inPage = InvestigationDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InvestigationRecorTypeLabel")
private WebElement InvestigationRecorTypeLabel;

@SearchWith (inPage = InvestigationDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportedDateLabel")
private WebElement ReportedDateLabel;

public void click_InvestigationNumberLabel(Properties properties){
InvestigationNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationNumberLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvestigationNumberLabel).click(InvestigationNumberLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationNumberLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InvestigationNumberLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InvestigationNumberLabel(){
return InvestigationNumberLabel.getText();
}

public void assertText_InvestigationNumberLabel(String expectedValue){
Assert.assertEquals(expectedValue, InvestigationNumberLabel.getText());
}

public boolean verifyText_InvestigationNumberLabel(String expectedValue){
if(InvestigationNumberLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InvestigationNumberLabel(String attributeName, String expectedValue){
if(InvestigationNumberLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InvestigationNumberLabel(WebDriver driver, Properties properties){
if (getElement_InvestigationNumberLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(InvestigationDetailsPg.PAGE, "InvestigationNumberLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InvestigationNumberLabel(driver, properties)==null) return null;
}
InvestigationNumberLabel.isDisplayed();
return InvestigationNumberLabel;
}

public WebElement verifyEnabled_InvestigationNumberLabel(Properties properties) throws Exception {
try{
InvestigationNumberLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InvestigationNumberLabel.isEnabled()) {
throw new Exception("InvestigationNumberLabel is not Enabled");
}
return InvestigationNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InvestigationNumberLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, InvestigationDetailsPg.PAGE, "InvestigationNumberLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InvestigationNumberLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvestigationNumberLabel).perform();
InvestigationNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationRecorTypeLabel(Properties properties){
InvestigationRecorTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationRecorTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvestigationRecorTypeLabel).click(InvestigationRecorTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationRecorTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InvestigationRecorTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InvestigationRecorTypeLabel(){
return InvestigationRecorTypeLabel.getText();
}

public void assertText_InvestigationRecorTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, InvestigationRecorTypeLabel.getText());
}

public boolean verifyText_InvestigationRecorTypeLabel(String expectedValue){
if(InvestigationRecorTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InvestigationRecorTypeLabel(String attributeName, String expectedValue){
if(InvestigationRecorTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InvestigationRecorTypeLabel(WebDriver driver, Properties properties){
if (getElement_InvestigationRecorTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(InvestigationDetailsPg.PAGE, "InvestigationRecorTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InvestigationRecorTypeLabel(driver, properties)==null) return null;
}
InvestigationRecorTypeLabel.isDisplayed();
return InvestigationRecorTypeLabel;
}

public WebElement verifyEnabled_InvestigationRecorTypeLabel(Properties properties) throws Exception {
try{
InvestigationRecorTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InvestigationRecorTypeLabel.isEnabled()) {
throw new Exception("InvestigationRecorTypeLabel is not Enabled");
}
return InvestigationRecorTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InvestigationRecorTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, InvestigationDetailsPg.PAGE, "InvestigationRecorTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InvestigationRecorTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvestigationRecorTypeLabel).perform();
InvestigationRecorTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportedDateLabel(Properties properties){
ReportedDateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportedDateLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportedDateLabel).click(ReportedDateLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportedDateLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportedDateLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReportedDateLabel(){
return ReportedDateLabel.getText();
}

public void assertText_ReportedDateLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReportedDateLabel.getText());
}

public boolean verifyText_ReportedDateLabel(String expectedValue){
if(ReportedDateLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReportedDateLabel(String attributeName, String expectedValue){
if(ReportedDateLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportedDateLabel(WebDriver driver, Properties properties){
if (getElement_ReportedDateLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(InvestigationDetailsPg.PAGE, "ReportedDateLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReportedDateLabel(driver, properties)==null) return null;
}
ReportedDateLabel.isDisplayed();
return ReportedDateLabel;
}

public WebElement verifyEnabled_ReportedDateLabel(Properties properties) throws Exception {
try{
ReportedDateLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReportedDateLabel.isEnabled()) {
throw new Exception("ReportedDateLabel is not Enabled");
}
return ReportedDateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportedDateLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, InvestigationDetailsPg.PAGE, "ReportedDateLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReportedDateLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportedDateLabel).perform();
ReportedDateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "InvestigationDetailsPg [InvestigationNumberLabel]";
if (verifyPresent_InvestigationNumberLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "InvestigationDetailsPg [InvestigationRecorTypeLabel]";
if (verifyPresent_InvestigationRecorTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "InvestigationDetailsPg [ReportedDateLabel]";
if (verifyPresent_ReportedDateLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
