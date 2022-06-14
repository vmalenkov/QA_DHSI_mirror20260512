package pageObjects.Panorama;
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

public class PanoramaSF extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.PanoramaSF";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = PanoramaSF.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TitleLabel")
private WebElement TitleLabel;
private String defaultvalue_TitleLabel = "Panorama SF Portal";
public String defaultvalue_TitleLabel (){
return defaultvalue_TitleLabel;
}


@SearchWith (inPage = PanoramaSF.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TermsOfUseLabel")
private WebElement TermsOfUseLabel;

@SearchWith (inPage = PanoramaSF.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GlobalLoginButton")
private WebElement GlobalLoginButton;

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
ObjectRepository.updateRepository(PanoramaSF.PAGE, "TitleLabel");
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
return waitForObject(driver, properties, PanoramaSF.PAGE, "TitleLabel");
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

public void click_TermsOfUseLabel(Properties properties){
TermsOfUseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TermsOfUseLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TermsOfUseLabel).click(TermsOfUseLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TermsOfUseLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TermsOfUseLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TermsOfUseLabel(){
return TermsOfUseLabel.getText();
}

public void assertText_TermsOfUseLabel(String expectedValue){
Assert.assertEquals(expectedValue, TermsOfUseLabel.getText());
}

public boolean verifyText_TermsOfUseLabel(String expectedValue){
if(TermsOfUseLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TermsOfUseLabel(String attributeName, String expectedValue){
if(TermsOfUseLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TermsOfUseLabel(WebDriver driver, Properties properties){
if (getElement_TermsOfUseLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaSF.PAGE, "TermsOfUseLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TermsOfUseLabel(driver, properties)==null) return null;
}
TermsOfUseLabel.isDisplayed();
return TermsOfUseLabel;
}

public WebElement verifyEnabled_TermsOfUseLabel(Properties properties) throws Exception {
try{
TermsOfUseLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TermsOfUseLabel.isEnabled()) {
throw new Exception("TermsOfUseLabel is not Enabled");
}
return TermsOfUseLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TermsOfUseLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaSF.PAGE, "TermsOfUseLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TermsOfUseLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TermsOfUseLabel).perform();
TermsOfUseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GlobalLoginButton(Properties properties){
GlobalLoginButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GlobalLoginButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GlobalLoginButton).click(GlobalLoginButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GlobalLoginButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GlobalLoginButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GlobalLoginButton(String attributeName, String expectedValue){
if(GlobalLoginButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GlobalLoginButton(WebDriver driver, Properties properties){
if (getElement_GlobalLoginButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaSF.PAGE, "GlobalLoginButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GlobalLoginButton(driver, properties)==null) return null;
}
GlobalLoginButton.isDisplayed();
return GlobalLoginButton;
}

public WebElement verifyEnabled_GlobalLoginButton(Properties properties) throws Exception {
try{
GlobalLoginButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GlobalLoginButton.isEnabled()) {
throw new Exception("GlobalLoginButton is not Enabled");
}
return GlobalLoginButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GlobalLoginButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaSF.PAGE, "GlobalLoginButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "PanoramaSF [TitleLabel]";
if (verifyPresent_TitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaSF [TermsOfUseLabel]";
if (verifyPresent_TermsOfUseLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaSF [GlobalLoginButton]";
if (verifyPresent_GlobalLoginButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
