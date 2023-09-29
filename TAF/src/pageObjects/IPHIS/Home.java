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

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DemographicsLink")
private WebElement DemographicsLink;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Demographics_ClientSearchLink")
private WebElement Demographics_ClientSearchLink;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OutbreakLink")
private WebElement OutbreakLink;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Outbreak_CaseSearchLink")
private WebElement Outbreak_CaseSearchLink;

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

public void click_DemographicsLink(Properties properties){
DemographicsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DemographicsLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DemographicsLink).click(DemographicsLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DemographicsLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DemographicsLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DemographicsLink(){
return DemographicsLink.getText();
}

public void assertText_DemographicsLink(String expectedValue){
Assert.assertEquals(expectedValue, DemographicsLink.getText());
}

public boolean verifyText_DemographicsLink(String expectedValue){
if(DemographicsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DemographicsLink(String attributeName, String expectedValue){
if(DemographicsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DemographicsLink(WebDriver driver, Properties properties){
if (getElement_DemographicsLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "DemographicsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DemographicsLink(driver, properties)==null) return null;
}
DemographicsLink.isDisplayed();
return DemographicsLink;
}

public WebElement verifyEnabled_DemographicsLink(Properties properties) throws Exception {
try{
DemographicsLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DemographicsLink.isEnabled()) {
throw new Exception("DemographicsLink is not Enabled");
}
return DemographicsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DemographicsLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "DemographicsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DemographicsLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DemographicsLink).perform();
DemographicsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Demographics_ClientSearchLink(Properties properties){
Demographics_ClientSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Demographics_ClientSearchLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Demographics_ClientSearchLink).click(Demographics_ClientSearchLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Demographics_ClientSearchLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Demographics_ClientSearchLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Demographics_ClientSearchLink(){
return Demographics_ClientSearchLink.getText();
}

public void assertText_Demographics_ClientSearchLink(String expectedValue){
Assert.assertEquals(expectedValue, Demographics_ClientSearchLink.getText());
}

public boolean verifyText_Demographics_ClientSearchLink(String expectedValue){
if(Demographics_ClientSearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Demographics_ClientSearchLink(String attributeName, String expectedValue){
if(Demographics_ClientSearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Demographics_ClientSearchLink(WebDriver driver, Properties properties){
if (getElement_Demographics_ClientSearchLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "Demographics_ClientSearchLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Demographics_ClientSearchLink(driver, properties)==null) return null;
}
Demographics_ClientSearchLink.isDisplayed();
return Demographics_ClientSearchLink;
}

public WebElement verifyEnabled_Demographics_ClientSearchLink(Properties properties) throws Exception {
try{
Demographics_ClientSearchLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Demographics_ClientSearchLink.isEnabled()) {
throw new Exception("Demographics_ClientSearchLink is not Enabled");
}
return Demographics_ClientSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Demographics_ClientSearchLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "Demographics_ClientSearchLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Demographics_ClientSearchLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Demographics_ClientSearchLink).perform();
Demographics_ClientSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OutbreakLink(Properties properties){
OutbreakLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OutbreakLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OutbreakLink).click(OutbreakLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OutbreakLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OutbreakLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OutbreakLink(){
return OutbreakLink.getText();
}

public void assertText_OutbreakLink(String expectedValue){
Assert.assertEquals(expectedValue, OutbreakLink.getText());
}

public boolean verifyText_OutbreakLink(String expectedValue){
if(OutbreakLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OutbreakLink(String attributeName, String expectedValue){
if(OutbreakLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OutbreakLink(WebDriver driver, Properties properties){
if (getElement_OutbreakLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "OutbreakLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OutbreakLink(driver, properties)==null) return null;
}
OutbreakLink.isDisplayed();
return OutbreakLink;
}

public WebElement verifyEnabled_OutbreakLink(Properties properties) throws Exception {
try{
OutbreakLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OutbreakLink.isEnabled()) {
throw new Exception("OutbreakLink is not Enabled");
}
return OutbreakLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OutbreakLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "OutbreakLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OutbreakLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OutbreakLink).perform();
OutbreakLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Outbreak_CaseSearchLink(Properties properties){
Outbreak_CaseSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Outbreak_CaseSearchLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Outbreak_CaseSearchLink).click(Outbreak_CaseSearchLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Outbreak_CaseSearchLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Outbreak_CaseSearchLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Outbreak_CaseSearchLink(){
return Outbreak_CaseSearchLink.getText();
}

public void assertText_Outbreak_CaseSearchLink(String expectedValue){
Assert.assertEquals(expectedValue, Outbreak_CaseSearchLink.getText());
}

public boolean verifyText_Outbreak_CaseSearchLink(String expectedValue){
if(Outbreak_CaseSearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Outbreak_CaseSearchLink(String attributeName, String expectedValue){
if(Outbreak_CaseSearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Outbreak_CaseSearchLink(WebDriver driver, Properties properties){
if (getElement_Outbreak_CaseSearchLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "Outbreak_CaseSearchLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Outbreak_CaseSearchLink(driver, properties)==null) return null;
}
Outbreak_CaseSearchLink.isDisplayed();
return Outbreak_CaseSearchLink;
}

public WebElement verifyEnabled_Outbreak_CaseSearchLink(Properties properties) throws Exception {
try{
Outbreak_CaseSearchLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Outbreak_CaseSearchLink.isEnabled()) {
throw new Exception("Outbreak_CaseSearchLink is not Enabled");
}
return Outbreak_CaseSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Outbreak_CaseSearchLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "Outbreak_CaseSearchLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Outbreak_CaseSearchLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Outbreak_CaseSearchLink).perform();
Outbreak_CaseSearchLink.click();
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
action = "Home [DemographicsLink]";
if (verifyPresent_DemographicsLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [Demographics_ClientSearchLink]";
if (verifyPresent_Demographics_ClientSearchLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [OutbreakLink]";
if (verifyPresent_OutbreakLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [Outbreak_CaseSearchLink]";
if (verifyPresent_Outbreak_CaseSearchLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
