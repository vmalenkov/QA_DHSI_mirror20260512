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

public class VABConfirmation extends  pageObjects.BasePage {

public static final String PAGE = "CPP.VABConfirmation";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CPP.json";

@SearchWith (inPage = VABConfirmation.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SuccessMessageLabel")
private WebElement SuccessMessageLabel;
private String defaultvalue_SuccessMessageLabel = "Your appointment is successfully booked.";
public String defaultvalue_SuccessMessageLabel (){
return defaultvalue_SuccessMessageLabel;
}


@SearchWith (inPage = VABConfirmation.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConfirmationCodeLabel")
private WebElement ConfirmationCodeLabel;

public void click_SuccessMessageLabel(Properties properties){
SuccessMessageLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SuccessMessageLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SuccessMessageLabel).click(SuccessMessageLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SuccessMessageLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SuccessMessageLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SuccessMessageLabel(){
return SuccessMessageLabel.getText();
}

public void assertText_SuccessMessageLabel(String expectedValue){
Assert.assertEquals(expectedValue, SuccessMessageLabel.getText());
}

public boolean verifyText_SuccessMessageLabel(String expectedValue){
if(SuccessMessageLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SuccessMessageLabel(String attributeName, String expectedValue){
if(SuccessMessageLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SuccessMessageLabel(WebDriver driver, Properties properties){
if (getElement_SuccessMessageLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABConfirmation.PAGE, "SuccessMessageLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SuccessMessageLabel(driver, properties)==null) return null;
}
SuccessMessageLabel.isDisplayed();
return SuccessMessageLabel;
}

public WebElement verifyEnabled_SuccessMessageLabel(Properties properties) throws Exception {
try{
SuccessMessageLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SuccessMessageLabel.isEnabled()) {
throw new Exception("SuccessMessageLabel is not Enabled");
}
return SuccessMessageLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SuccessMessageLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABConfirmation.PAGE, "SuccessMessageLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SuccessMessageLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SuccessMessageLabel).perform();
SuccessMessageLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmationCodeLabel(Properties properties){
ConfirmationCodeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmationCodeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmationCodeLabel).click(ConfirmationCodeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmationCodeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConfirmationCodeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ConfirmationCodeLabel(){
return ConfirmationCodeLabel.getText();
}

public void assertText_ConfirmationCodeLabel(String expectedValue){
Assert.assertEquals(expectedValue, ConfirmationCodeLabel.getText());
}

public boolean verifyText_ConfirmationCodeLabel(String expectedValue){
if(ConfirmationCodeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ConfirmationCodeLabel(String attributeName, String expectedValue){
if(ConfirmationCodeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConfirmationCodeLabel(WebDriver driver, Properties properties){
if (getElement_ConfirmationCodeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABConfirmation.PAGE, "ConfirmationCodeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ConfirmationCodeLabel(driver, properties)==null) return null;
}
ConfirmationCodeLabel.isDisplayed();
return ConfirmationCodeLabel;
}

public WebElement verifyEnabled_ConfirmationCodeLabel(Properties properties) throws Exception {
try{
ConfirmationCodeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ConfirmationCodeLabel.isEnabled()) {
throw new Exception("ConfirmationCodeLabel is not Enabled");
}
return ConfirmationCodeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConfirmationCodeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABConfirmation.PAGE, "ConfirmationCodeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ConfirmationCodeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmationCodeLabel).perform();
ConfirmationCodeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "VABConfirmation [SuccessMessageLabel]";
if (verifyPresent_SuccessMessageLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABConfirmation [ConfirmationCodeLabel]";
if (verifyPresent_ConfirmationCodeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
