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

public class Home extends  pageObjects.BasePage {

public static final String PAGE = "IPHIS.Home";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_IPHIS.json";

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "iPHISHeaderLabel")
private WebElement iPHISHeaderLabel;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "iPHISWelcomeTitleLabel")
private WebElement iPHISWelcomeTitleLabel;

public void click_iPHISHeaderLabel(Properties properties){
iPHISHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_iPHISHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(iPHISHeaderLabel).click(iPHISHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_iPHISHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", iPHISHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_iPHISHeaderLabel(){
return iPHISHeaderLabel.getText();
}

public void assertText_iPHISHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, iPHISHeaderLabel.getText());
}

public boolean verifyText_iPHISHeaderLabel(String expectedValue){
if(iPHISHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_iPHISHeaderLabel(String attributeName, String expectedValue){
if(iPHISHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_iPHISHeaderLabel(WebDriver driver, Properties properties){
if (getElement_iPHISHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "iPHISHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_iPHISHeaderLabel(driver, properties)==null) return null;
}
iPHISHeaderLabel.isDisplayed();
return iPHISHeaderLabel;
}

public WebElement verifyEnabled_iPHISHeaderLabel(Properties properties) throws Exception {
try{
iPHISHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!iPHISHeaderLabel.isEnabled()) {
throw new Exception("iPHISHeaderLabel is not Enabled");
}
return iPHISHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_iPHISHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "iPHISHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_iPHISHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(iPHISHeaderLabel).perform();
iPHISHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_iPHISWelcomeTitleLabel(Properties properties){
iPHISWelcomeTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_iPHISWelcomeTitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(iPHISWelcomeTitleLabel).click(iPHISWelcomeTitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_iPHISWelcomeTitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", iPHISWelcomeTitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_iPHISWelcomeTitleLabel(){
return iPHISWelcomeTitleLabel.getText();
}

public void assertText_iPHISWelcomeTitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, iPHISWelcomeTitleLabel.getText());
}

public boolean verifyText_iPHISWelcomeTitleLabel(String expectedValue){
if(iPHISWelcomeTitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_iPHISWelcomeTitleLabel(String attributeName, String expectedValue){
if(iPHISWelcomeTitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_iPHISWelcomeTitleLabel(WebDriver driver, Properties properties){
if (getElement_iPHISWelcomeTitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "iPHISWelcomeTitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_iPHISWelcomeTitleLabel(driver, properties)==null) return null;
}
iPHISWelcomeTitleLabel.isDisplayed();
return iPHISWelcomeTitleLabel;
}

public WebElement verifyEnabled_iPHISWelcomeTitleLabel(Properties properties) throws Exception {
try{
iPHISWelcomeTitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!iPHISWelcomeTitleLabel.isEnabled()) {
throw new Exception("iPHISWelcomeTitleLabel is not Enabled");
}
return iPHISWelcomeTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_iPHISWelcomeTitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "iPHISWelcomeTitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_iPHISWelcomeTitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(iPHISWelcomeTitleLabel).perform();
iPHISWelcomeTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "Home [iPHISHeaderLabel]";
if (verifyPresent_iPHISHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [iPHISWelcomeTitleLabel]";
if (verifyPresent_iPHISWelcomeTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
