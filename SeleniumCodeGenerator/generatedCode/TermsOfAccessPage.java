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

public class TermsOfAccessPage extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.TermsOfAccessPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = TermsOfAccessPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgreeCheckBox")
private WebElement AgreeCheckBox;

@SearchWith (inPage = TermsOfAccessPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LaunchPanoramaImmunizationApplicationButton")
private WebElement LaunchPanoramaImmunizationApplicationButton;

@SearchWith (inPage = TermsOfAccessPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LaunchPanoramaImmunizationApplication31Button")
private WebElement LaunchPanoramaImmunizationApplication31Button;

public boolean verifyAttribute_AgreeCheckBox(String attributeName, String expectedValue){
if(AgreeCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgreeCheckBox(WebDriver driver, Properties properties){
if (getElement_AgreeCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(TermsOfAccessPage.PAGE, "AgreeCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AgreeCheckBox(driver, properties)==null) return null;
}
AgreeCheckBox.isDisplayed();
return AgreeCheckBox;
}

public WebElement verifyEnabled_AgreeCheckBox(Properties properties) throws Exception {
try{
AgreeCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AgreeCheckBox.isEnabled()) {
throw new Exception("AgreeCheckBox is not Enabled");
}
return AgreeCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgreeCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, TermsOfAccessPage.PAGE, "AgreeCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AgreeCheckBox(Properties properties){
if(!AgreeCheckBox.isSelected()){
AgreeCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_AgreeCheckBox(Properties properties){
if(AgreeCheckBox.isSelected()){
AgreeCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_AgreeCheckBox(){
return AgreeCheckBox.isSelected();
}

public void click_LaunchPanoramaImmunizationApplicationButton(Properties properties){
LaunchPanoramaImmunizationApplicationButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LaunchPanoramaImmunizationApplicationButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LaunchPanoramaImmunizationApplicationButton).click(LaunchPanoramaImmunizationApplicationButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LaunchPanoramaImmunizationApplicationButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LaunchPanoramaImmunizationApplicationButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LaunchPanoramaImmunizationApplicationButton(String attributeName, String expectedValue){
if(LaunchPanoramaImmunizationApplicationButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LaunchPanoramaImmunizationApplicationButton(WebDriver driver, Properties properties){
if (getElement_LaunchPanoramaImmunizationApplicationButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(TermsOfAccessPage.PAGE, "LaunchPanoramaImmunizationApplicationButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LaunchPanoramaImmunizationApplicationButton(driver, properties)==null) return null;
}
LaunchPanoramaImmunizationApplicationButton.isDisplayed();
return LaunchPanoramaImmunizationApplicationButton;
}

public WebElement verifyEnabled_LaunchPanoramaImmunizationApplicationButton(Properties properties) throws Exception {
try{
LaunchPanoramaImmunizationApplicationButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LaunchPanoramaImmunizationApplicationButton.isEnabled()) {
throw new Exception("LaunchPanoramaImmunizationApplicationButton is not Enabled");
}
return LaunchPanoramaImmunizationApplicationButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LaunchPanoramaImmunizationApplicationButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, TermsOfAccessPage.PAGE, "LaunchPanoramaImmunizationApplicationButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_LaunchPanoramaImmunizationApplication31Button(Properties properties){
LaunchPanoramaImmunizationApplication31Button.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LaunchPanoramaImmunizationApplication31Button_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LaunchPanoramaImmunizationApplication31Button).click(LaunchPanoramaImmunizationApplication31Button).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LaunchPanoramaImmunizationApplication31Button_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LaunchPanoramaImmunizationApplication31Button);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LaunchPanoramaImmunizationApplication31Button(String attributeName, String expectedValue){
if(LaunchPanoramaImmunizationApplication31Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LaunchPanoramaImmunizationApplication31Button(WebDriver driver, Properties properties){
if (getElement_LaunchPanoramaImmunizationApplication31Button(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(TermsOfAccessPage.PAGE, "LaunchPanoramaImmunizationApplication31Button");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LaunchPanoramaImmunizationApplication31Button(driver, properties)==null) return null;
}
LaunchPanoramaImmunizationApplication31Button.isDisplayed();
return LaunchPanoramaImmunizationApplication31Button;
}

public WebElement verifyEnabled_LaunchPanoramaImmunizationApplication31Button(Properties properties) throws Exception {
try{
LaunchPanoramaImmunizationApplication31Button.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LaunchPanoramaImmunizationApplication31Button.isEnabled()) {
throw new Exception("LaunchPanoramaImmunizationApplication31Button is not Enabled");
}
return LaunchPanoramaImmunizationApplication31Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LaunchPanoramaImmunizationApplication31Button(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, TermsOfAccessPage.PAGE, "LaunchPanoramaImmunizationApplication31Button");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "TermsOfAccessPage [AgreeCheckBox]";
if (verifyPresent_AgreeCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "TermsOfAccessPage [LaunchPanoramaImmunizationApplicationButton]";
if (verifyPresent_LaunchPanoramaImmunizationApplicationButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "TermsOfAccessPage [LaunchPanoramaImmunizationApplication31Button]";
if (verifyPresent_LaunchPanoramaImmunizationApplication31Button(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
