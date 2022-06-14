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

public class PanoramaSFAPPs extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.PanoramaSFAPPs";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = PanoramaSFAPPs.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TitleLabel")
private WebElement TitleLabel;
private String defaultvalue_TitleLabel = "List of MOH Applications";
public String defaultvalue_TitleLabel (){
return defaultvalue_TitleLabel;
}


@SearchWith (inPage = PanoramaSFAPPs.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PanoramaLink")
private WebElement PanoramaLink;

@SearchWith (inPage = PanoramaSFAPPs.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PearLink")
private WebElement PearLink;

@SearchWith (inPage = PanoramaSFAPPs.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CCMLink")
private WebElement CCMLink;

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
ObjectRepository.updateRepository(PanoramaSFAPPs.PAGE, "TitleLabel");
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
return waitForObject(driver, properties, PanoramaSFAPPs.PAGE, "TitleLabel");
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

public void click_PanoramaLink(Properties properties){
PanoramaLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaLink).click(PanoramaLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PanoramaLink(){
return PanoramaLink.getText();
}

public void assertText_PanoramaLink(String expectedValue){
Assert.assertEquals(expectedValue, PanoramaLink.getText());
}

public boolean verifyText_PanoramaLink(String expectedValue){
if(PanoramaLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PanoramaLink(String attributeName, String expectedValue){
if(PanoramaLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PanoramaLink(WebDriver driver, Properties properties){
if (getElement_PanoramaLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaSFAPPs.PAGE, "PanoramaLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PanoramaLink(driver, properties)==null) return null;
}
PanoramaLink.isDisplayed();
return PanoramaLink;
}

public WebElement verifyEnabled_PanoramaLink(Properties properties) throws Exception {
try{
PanoramaLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PanoramaLink.isEnabled()) {
throw new Exception("PanoramaLink is not Enabled");
}
return PanoramaLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PanoramaLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaSFAPPs.PAGE, "PanoramaLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PanoramaLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaLink).perform();
PanoramaLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PearLink(Properties properties){
PearLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PearLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PearLink).click(PearLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PearLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PearLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PearLink(){
return PearLink.getText();
}

public void assertText_PearLink(String expectedValue){
Assert.assertEquals(expectedValue, PearLink.getText());
}

public boolean verifyText_PearLink(String expectedValue){
if(PearLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PearLink(String attributeName, String expectedValue){
if(PearLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PearLink(WebDriver driver, Properties properties){
if (getElement_PearLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaSFAPPs.PAGE, "PearLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PearLink(driver, properties)==null) return null;
}
PearLink.isDisplayed();
return PearLink;
}

public WebElement verifyEnabled_PearLink(Properties properties) throws Exception {
try{
PearLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PearLink.isEnabled()) {
throw new Exception("PearLink is not Enabled");
}
return PearLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PearLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaSFAPPs.PAGE, "PearLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PearLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PearLink).perform();
PearLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CCMLink(Properties properties){
CCMLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CCMLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CCMLink).click(CCMLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CCMLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CCMLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CCMLink(){
return CCMLink.getText();
}

public void assertText_CCMLink(String expectedValue){
Assert.assertEquals(expectedValue, CCMLink.getText());
}

public boolean verifyText_CCMLink(String expectedValue){
if(CCMLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CCMLink(String attributeName, String expectedValue){
if(CCMLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CCMLink(WebDriver driver, Properties properties){
if (getElement_CCMLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaSFAPPs.PAGE, "CCMLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CCMLink(driver, properties)==null) return null;
}
CCMLink.isDisplayed();
return CCMLink;
}

public WebElement verifyEnabled_CCMLink(Properties properties) throws Exception {
try{
CCMLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CCMLink.isEnabled()) {
throw new Exception("CCMLink is not Enabled");
}
return CCMLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CCMLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaSFAPPs.PAGE, "CCMLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CCMLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CCMLink).perform();
CCMLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "PanoramaSFAPPs [TitleLabel]";
if (verifyPresent_TitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaSFAPPs [PanoramaLink]";
if (verifyPresent_PanoramaLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaSFAPPs [PearLink]";
if (verifyPresent_PearLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaSFAPPs [CCMLink]";
if (verifyPresent_CCMLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
