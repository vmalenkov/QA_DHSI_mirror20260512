package pageObjects.REACT;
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

public class ImmProfile extends  pageObjects.BasePage {

public static final String PAGE = "REACT.ImmProfile";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_REACTIMM.json";

@SearchWith (inPage = ImmProfile.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationSummaryLink")
private WebElement ImmunizationSummaryLink;

@SearchWith (inPage = ImmProfile.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ForecastByAgentAntigenLink")
private WebElement ForecastByAgentAntigenLink;

@SearchWith (inPage = ImmProfile.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ForecastByDiseaseLink")
private WebElement ForecastByDiseaseLink;

public void click_ImmunizationSummaryLink(Properties properties){
ImmunizationSummaryLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationSummaryLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationSummaryLink).click(ImmunizationSummaryLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationSummaryLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationSummaryLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationSummaryLink(){
return ImmunizationSummaryLink.getText();
}

public void assertText_ImmunizationSummaryLink(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationSummaryLink.getText());
}

public boolean verifyText_ImmunizationSummaryLink(String expectedValue){
if(ImmunizationSummaryLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationSummaryLink(String attributeName, String expectedValue){
if(ImmunizationSummaryLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationSummaryLink(WebDriver driver, Properties properties){
if (getElement_ImmunizationSummaryLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmProfile.PAGE, "ImmunizationSummaryLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizationSummaryLink(driver, properties)==null) return null;
}
ImmunizationSummaryLink.isDisplayed();
return ImmunizationSummaryLink;
}

public WebElement verifyEnabled_ImmunizationSummaryLink(Properties properties) throws Exception {
try{
ImmunizationSummaryLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizationSummaryLink.isEnabled()) {
throw new Exception("ImmunizationSummaryLink is not Enabled");
}
return ImmunizationSummaryLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationSummaryLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmProfile.PAGE, "ImmunizationSummaryLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationSummaryLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationSummaryLink).perform();
ImmunizationSummaryLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ForecastByAgentAntigenLink(Properties properties){
ForecastByAgentAntigenLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ForecastByAgentAntigenLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ForecastByAgentAntigenLink).click(ForecastByAgentAntigenLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ForecastByAgentAntigenLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ForecastByAgentAntigenLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ForecastByAgentAntigenLink(){
return ForecastByAgentAntigenLink.getText();
}

public void assertText_ForecastByAgentAntigenLink(String expectedValue){
Assert.assertEquals(expectedValue, ForecastByAgentAntigenLink.getText());
}

public boolean verifyText_ForecastByAgentAntigenLink(String expectedValue){
if(ForecastByAgentAntigenLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ForecastByAgentAntigenLink(String attributeName, String expectedValue){
if(ForecastByAgentAntigenLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ForecastByAgentAntigenLink(WebDriver driver, Properties properties){
if (getElement_ForecastByAgentAntigenLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmProfile.PAGE, "ForecastByAgentAntigenLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ForecastByAgentAntigenLink(driver, properties)==null) return null;
}
ForecastByAgentAntigenLink.isDisplayed();
return ForecastByAgentAntigenLink;
}

public WebElement verifyEnabled_ForecastByAgentAntigenLink(Properties properties) throws Exception {
try{
ForecastByAgentAntigenLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ForecastByAgentAntigenLink.isEnabled()) {
throw new Exception("ForecastByAgentAntigenLink is not Enabled");
}
return ForecastByAgentAntigenLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ForecastByAgentAntigenLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmProfile.PAGE, "ForecastByAgentAntigenLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ForecastByAgentAntigenLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ForecastByAgentAntigenLink).perform();
ForecastByAgentAntigenLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ForecastByDiseaseLink(Properties properties){
ForecastByDiseaseLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ForecastByDiseaseLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ForecastByDiseaseLink).click(ForecastByDiseaseLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ForecastByDiseaseLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ForecastByDiseaseLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ForecastByDiseaseLink(){
return ForecastByDiseaseLink.getText();
}

public void assertText_ForecastByDiseaseLink(String expectedValue){
Assert.assertEquals(expectedValue, ForecastByDiseaseLink.getText());
}

public boolean verifyText_ForecastByDiseaseLink(String expectedValue){
if(ForecastByDiseaseLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ForecastByDiseaseLink(String attributeName, String expectedValue){
if(ForecastByDiseaseLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ForecastByDiseaseLink(WebDriver driver, Properties properties){
if (getElement_ForecastByDiseaseLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmProfile.PAGE, "ForecastByDiseaseLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ForecastByDiseaseLink(driver, properties)==null) return null;
}
ForecastByDiseaseLink.isDisplayed();
return ForecastByDiseaseLink;
}

public WebElement verifyEnabled_ForecastByDiseaseLink(Properties properties) throws Exception {
try{
ForecastByDiseaseLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ForecastByDiseaseLink.isEnabled()) {
throw new Exception("ForecastByDiseaseLink is not Enabled");
}
return ForecastByDiseaseLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ForecastByDiseaseLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmProfile.PAGE, "ForecastByDiseaseLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ForecastByDiseaseLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ForecastByDiseaseLink).perform();
ForecastByDiseaseLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ImmProfile [ImmunizationSummaryLink]";
if (verifyPresent_ImmunizationSummaryLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmProfile [ForecastByAgentAntigenLink]";
if (verifyPresent_ForecastByAgentAntigenLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmProfile [ForecastByDiseaseLink]";
if (verifyPresent_ForecastByDiseaseLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
