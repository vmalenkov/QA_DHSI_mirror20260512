package pageObjects.OneId;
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

public class MyWorkspace extends  pageObjects.BasePage {

public static final String PAGE = "OneId.MyWorkspace";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_OneId.json";

@SearchWith (inPage = MyWorkspace.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PanoramaImmLink")
private WebElement PanoramaImmLink;

@SearchWith (inPage = MyWorkspace.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PanoramaImmStagingLink")
private WebElement PanoramaImmStagingLink;

@SearchWith (inPage = MyWorkspace.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OHISUATLink")
private WebElement OHISUATLink;

@SearchWith (inPage = MyWorkspace.PAGE, locatorsFile = ObjectRepositoryJSON, name = "WorkCategoryPPELabel")
private WebElement WorkCategoryPPELabel;

@SearchWith (inPage = MyWorkspace.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContinuePPEButton")
private WebElement ContinuePPEButton;

public void click_PanoramaImmLink(Properties properties){
PanoramaImmLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaImmLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaImmLink).click(PanoramaImmLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaImmLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaImmLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PanoramaImmLink(){
return PanoramaImmLink.getText();
}

public void assertText_PanoramaImmLink(String expectedValue){
Assert.assertEquals(expectedValue, PanoramaImmLink.getText());
}

public boolean verifyText_PanoramaImmLink(String expectedValue){
if(PanoramaImmLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PanoramaImmLink(String attributeName, String expectedValue){
if(PanoramaImmLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PanoramaImmLink(WebDriver driver, Properties properties){
if (getElement_PanoramaImmLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(MyWorkspace.PAGE, "PanoramaImmLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PanoramaImmLink(driver, properties)==null) return null;
}
PanoramaImmLink.isDisplayed();
return PanoramaImmLink;
}

public WebElement verifyEnabled_PanoramaImmLink(Properties properties) throws Exception {
try{
PanoramaImmLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PanoramaImmLink.isEnabled()) {
throw new Exception("PanoramaImmLink is not Enabled");
}
return PanoramaImmLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PanoramaImmLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, MyWorkspace.PAGE, "PanoramaImmLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PanoramaImmLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaImmLink).perform();
PanoramaImmLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaImmStagingLink(Properties properties){
PanoramaImmStagingLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaImmStagingLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaImmStagingLink).click(PanoramaImmStagingLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaImmStagingLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaImmStagingLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PanoramaImmStagingLink(){
return PanoramaImmStagingLink.getText();
}

public void assertText_PanoramaImmStagingLink(String expectedValue){
Assert.assertEquals(expectedValue, PanoramaImmStagingLink.getText());
}

public boolean verifyText_PanoramaImmStagingLink(String expectedValue){
if(PanoramaImmStagingLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PanoramaImmStagingLink(String attributeName, String expectedValue){
if(PanoramaImmStagingLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PanoramaImmStagingLink(WebDriver driver, Properties properties){
if (getElement_PanoramaImmStagingLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(MyWorkspace.PAGE, "PanoramaImmStagingLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PanoramaImmStagingLink(driver, properties)==null) return null;
}
PanoramaImmStagingLink.isDisplayed();
return PanoramaImmStagingLink;
}

public WebElement verifyEnabled_PanoramaImmStagingLink(Properties properties) throws Exception {
try{
PanoramaImmStagingLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PanoramaImmStagingLink.isEnabled()) {
throw new Exception("PanoramaImmStagingLink is not Enabled");
}
return PanoramaImmStagingLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PanoramaImmStagingLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, MyWorkspace.PAGE, "PanoramaImmStagingLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PanoramaImmStagingLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaImmStagingLink).perform();
PanoramaImmStagingLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OHISUATLink(Properties properties){
OHISUATLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OHISUATLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OHISUATLink).click(OHISUATLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OHISUATLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OHISUATLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OHISUATLink(){
return OHISUATLink.getText();
}

public void assertText_OHISUATLink(String expectedValue){
Assert.assertEquals(expectedValue, OHISUATLink.getText());
}

public boolean verifyText_OHISUATLink(String expectedValue){
if(OHISUATLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OHISUATLink(String attributeName, String expectedValue){
if(OHISUATLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OHISUATLink(WebDriver driver, Properties properties){
if (getElement_OHISUATLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(MyWorkspace.PAGE, "OHISUATLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OHISUATLink(driver, properties)==null) return null;
}
OHISUATLink.isDisplayed();
return OHISUATLink;
}

public WebElement verifyEnabled_OHISUATLink(Properties properties) throws Exception {
try{
OHISUATLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OHISUATLink.isEnabled()) {
throw new Exception("OHISUATLink is not Enabled");
}
return OHISUATLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OHISUATLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, MyWorkspace.PAGE, "OHISUATLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OHISUATLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OHISUATLink).perform();
OHISUATLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WorkCategoryPPELabel(Properties properties){
WorkCategoryPPELabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WorkCategoryPPELabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WorkCategoryPPELabel).click(WorkCategoryPPELabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WorkCategoryPPELabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", WorkCategoryPPELabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_WorkCategoryPPELabel(){
return WorkCategoryPPELabel.getText();
}

public void assertText_WorkCategoryPPELabel(String expectedValue){
Assert.assertEquals(expectedValue, WorkCategoryPPELabel.getText());
}

public boolean verifyText_WorkCategoryPPELabel(String expectedValue){
if(WorkCategoryPPELabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_WorkCategoryPPELabel(String attributeName, String expectedValue){
if(WorkCategoryPPELabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WorkCategoryPPELabel(WebDriver driver, Properties properties){
if (getElement_WorkCategoryPPELabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(MyWorkspace.PAGE, "WorkCategoryPPELabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_WorkCategoryPPELabel(driver, properties)==null) return null;
}
WorkCategoryPPELabel.isDisplayed();
return WorkCategoryPPELabel;
}

public WebElement verifyEnabled_WorkCategoryPPELabel(Properties properties) throws Exception {
try{
WorkCategoryPPELabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!WorkCategoryPPELabel.isEnabled()) {
throw new Exception("WorkCategoryPPELabel is not Enabled");
}
return WorkCategoryPPELabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WorkCategoryPPELabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, MyWorkspace.PAGE, "WorkCategoryPPELabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_WorkCategoryPPELabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WorkCategoryPPELabel).perform();
WorkCategoryPPELabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinuePPEButton(Properties properties){
ContinuePPEButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinuePPEButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContinuePPEButton).click(ContinuePPEButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinuePPEButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContinuePPEButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ContinuePPEButton(String attributeName, String expectedValue){
if(ContinuePPEButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContinuePPEButton(WebDriver driver, Properties properties){
if (getElement_ContinuePPEButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(MyWorkspace.PAGE, "ContinuePPEButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContinuePPEButton(driver, properties)==null) return null;
}
ContinuePPEButton.isDisplayed();
return ContinuePPEButton;
}

public WebElement verifyEnabled_ContinuePPEButton(Properties properties) throws Exception {
try{
ContinuePPEButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContinuePPEButton.isEnabled()) {
throw new Exception("ContinuePPEButton is not Enabled");
}
return ContinuePPEButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContinuePPEButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, MyWorkspace.PAGE, "ContinuePPEButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "MyWorkspace [PanoramaImmLink]";
if (verifyPresent_PanoramaImmLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "MyWorkspace [PanoramaImmStagingLink]";
if (verifyPresent_PanoramaImmStagingLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "MyWorkspace [OHISUATLink]";
if (verifyPresent_OHISUATLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "MyWorkspace [WorkCategoryPPELabel]";
if (verifyPresent_WorkCategoryPPELabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "MyWorkspace [ContinuePPEButton]";
if (verifyPresent_ContinuePPEButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
