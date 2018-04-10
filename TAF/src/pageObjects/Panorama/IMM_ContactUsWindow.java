package pageObjects.Panorama;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import selenium_custom.support.pagefactory.FileBasedElementLocatorFactory;
import selenium_custom.support.pagefactory.SearchWith;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.PageFactory;
import utility.Properties;
import utility.ObjectRepository;

public class IMM_ContactUsWindow extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.IMM_ContactUsWindow";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = IMM_ContactUsWindow.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContactUsBannerLabel")
private WebElement ContactUsBannerLabel;
private String defaultvalue_ContactUsBannerLabel = "Contact Us";
public String defaultvalue_ContactUsBannerLabel (){
return defaultvalue_ContactUsBannerLabel;
}


@SearchWith (inPage = IMM_ContactUsWindow.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CloseXButton")
private WebElement CloseXButton;

public void click_ContactUsBannerLabel(){
ContactUsBannerLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsBannerLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsBannerLabel).click(ContactUsBannerLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsBannerLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContactUsBannerLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ContactUsBannerLabel(){
return ContactUsBannerLabel.getText();
}

public void assertText_ContactUsBannerLabel(String expectedValue){
Assert.assertEquals(expectedValue, ContactUsBannerLabel.getText());
}

public boolean verifyText_ContactUsBannerLabel(String expectedValue){
if(ContactUsBannerLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactUsBannerLabel(String attributeName, String expectedValue){
if(ContactUsBannerLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactUsBannerLabel(){
if (getElement_ContactUsBannerLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ContactUsBannerLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ContactUsBannerLabel()==null) return null;
}
ContactUsBannerLabel.isDisplayed();
return ContactUsBannerLabel;
}

public WebElement verifyEnabled_ContactUsBannerLabel() throws Exception {
try{
ContactUsBannerLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ContactUsBannerLabel.isEnabled()) {
throw new Exception("ContactUsBannerLabel is not Enabled");
}
return ContactUsBannerLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContactUsBannerLabel(){
try{
return waitForObject(this.PAGE, "ContactUsBannerLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactUsBannerLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsBannerLabel).perform();
ContactUsBannerLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseXButton(){
CloseXButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseXButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CloseXButton).click(CloseXButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseXButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CloseXButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CloseXButton(String attributeName, String expectedValue){
if(CloseXButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CloseXButton(){
if (getElement_CloseXButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CloseXButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CloseXButton()==null) return null;
}
CloseXButton.isDisplayed();
return CloseXButton;
}

public WebElement verifyEnabled_CloseXButton() throws Exception {
try{
CloseXButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CloseXButton.isEnabled()) {
throw new Exception("CloseXButton is not Enabled");
}
return CloseXButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CloseXButton(){
try{
return waitForObject(this.PAGE, "CloseXButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "IMM_ContactUsWindow [ContactUsBannerLabel]";
if (verifyPresent_ContactUsBannerLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ContactUsWindow [CloseXButton]";
if (verifyPresent_CloseXButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
