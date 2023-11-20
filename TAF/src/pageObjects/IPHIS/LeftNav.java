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

public class LeftNav extends  pageObjects.BasePage {

public static final String PAGE = "IPHIS.LeftNav";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_IPHIS.json";

@SearchWith (inPage = LeftNav.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DemographicsLink")
private WebElement DemographicsLink;

@SearchWith (inPage = LeftNav.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Demographics_ClientSearchLink")
private WebElement Demographics_ClientSearchLink;

@SearchWith (inPage = LeftNav.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OutbreakLink")
private WebElement OutbreakLink;

@SearchWith (inPage = LeftNav.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Outbreak_DescriptionLink")
private WebElement Outbreak_DescriptionLink;

@SearchWith (inPage = LeftNav.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Outbreak_ManagementLink")
private WebElement Outbreak_ManagementLink;

@SearchWith (inPage = LeftNav.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Outbreak_CaseSearchLink")
private WebElement Outbreak_CaseSearchLink;

@SearchWith (inPage = LeftNav.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LogoffLink")
private WebElement LogoffLink;

@SearchWith (inPage = LeftNav.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Logoff_LogoffLink")
private WebElement Logoff_LogoffLink;

@SearchWith (inPage = LeftNav.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Logoff_LogoffAndCloseLink")
private WebElement Logoff_LogoffAndCloseLink;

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
ObjectRepository.updateRepository(LeftNav.PAGE, "DemographicsLink");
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
return waitForObject(driver, properties, LeftNav.PAGE, "DemographicsLink");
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
ObjectRepository.updateRepository(LeftNav.PAGE, "Demographics_ClientSearchLink");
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
return waitForObject(driver, properties, LeftNav.PAGE, "Demographics_ClientSearchLink");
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
ObjectRepository.updateRepository(LeftNav.PAGE, "OutbreakLink");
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
return waitForObject(driver, properties, LeftNav.PAGE, "OutbreakLink");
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

public void click_Outbreak_DescriptionLink(Properties properties){
Outbreak_DescriptionLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Outbreak_DescriptionLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Outbreak_DescriptionLink).click(Outbreak_DescriptionLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Outbreak_DescriptionLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Outbreak_DescriptionLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Outbreak_DescriptionLink(){
return Outbreak_DescriptionLink.getText();
}

public void assertText_Outbreak_DescriptionLink(String expectedValue){
Assert.assertEquals(expectedValue, Outbreak_DescriptionLink.getText());
}

public boolean verifyText_Outbreak_DescriptionLink(String expectedValue){
if(Outbreak_DescriptionLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Outbreak_DescriptionLink(String attributeName, String expectedValue){
if(Outbreak_DescriptionLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Outbreak_DescriptionLink(WebDriver driver, Properties properties){
if (getElement_Outbreak_DescriptionLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LeftNav.PAGE, "Outbreak_DescriptionLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Outbreak_DescriptionLink(driver, properties)==null) return null;
}
Outbreak_DescriptionLink.isDisplayed();
return Outbreak_DescriptionLink;
}

public WebElement verifyEnabled_Outbreak_DescriptionLink(Properties properties) throws Exception {
try{
Outbreak_DescriptionLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Outbreak_DescriptionLink.isEnabled()) {
throw new Exception("Outbreak_DescriptionLink is not Enabled");
}
return Outbreak_DescriptionLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Outbreak_DescriptionLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LeftNav.PAGE, "Outbreak_DescriptionLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Outbreak_DescriptionLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Outbreak_DescriptionLink).perform();
Outbreak_DescriptionLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Outbreak_ManagementLink(Properties properties){
Outbreak_ManagementLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Outbreak_ManagementLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Outbreak_ManagementLink).click(Outbreak_ManagementLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Outbreak_ManagementLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Outbreak_ManagementLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Outbreak_ManagementLink(){
return Outbreak_ManagementLink.getText();
}

public void assertText_Outbreak_ManagementLink(String expectedValue){
Assert.assertEquals(expectedValue, Outbreak_ManagementLink.getText());
}

public boolean verifyText_Outbreak_ManagementLink(String expectedValue){
if(Outbreak_ManagementLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Outbreak_ManagementLink(String attributeName, String expectedValue){
if(Outbreak_ManagementLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Outbreak_ManagementLink(WebDriver driver, Properties properties){
if (getElement_Outbreak_ManagementLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LeftNav.PAGE, "Outbreak_ManagementLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Outbreak_ManagementLink(driver, properties)==null) return null;
}
Outbreak_ManagementLink.isDisplayed();
return Outbreak_ManagementLink;
}

public WebElement verifyEnabled_Outbreak_ManagementLink(Properties properties) throws Exception {
try{
Outbreak_ManagementLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Outbreak_ManagementLink.isEnabled()) {
throw new Exception("Outbreak_ManagementLink is not Enabled");
}
return Outbreak_ManagementLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Outbreak_ManagementLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LeftNav.PAGE, "Outbreak_ManagementLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Outbreak_ManagementLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Outbreak_ManagementLink).perform();
Outbreak_ManagementLink.click();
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
ObjectRepository.updateRepository(LeftNav.PAGE, "Outbreak_CaseSearchLink");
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
return waitForObject(driver, properties, LeftNav.PAGE, "Outbreak_CaseSearchLink");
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

public void click_LogoffLink(Properties properties){
LogoffLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LogoffLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LogoffLink).click(LogoffLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LogoffLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LogoffLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LogoffLink(){
return LogoffLink.getText();
}

public void assertText_LogoffLink(String expectedValue){
Assert.assertEquals(expectedValue, LogoffLink.getText());
}

public boolean verifyText_LogoffLink(String expectedValue){
if(LogoffLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LogoffLink(String attributeName, String expectedValue){
if(LogoffLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LogoffLink(WebDriver driver, Properties properties){
if (getElement_LogoffLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LeftNav.PAGE, "LogoffLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LogoffLink(driver, properties)==null) return null;
}
LogoffLink.isDisplayed();
return LogoffLink;
}

public WebElement verifyEnabled_LogoffLink(Properties properties) throws Exception {
try{
LogoffLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LogoffLink.isEnabled()) {
throw new Exception("LogoffLink is not Enabled");
}
return LogoffLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LogoffLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LeftNav.PAGE, "LogoffLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LogoffLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LogoffLink).perform();
LogoffLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Logoff_LogoffLink(Properties properties){
Logoff_LogoffLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Logoff_LogoffLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Logoff_LogoffLink).click(Logoff_LogoffLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Logoff_LogoffLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Logoff_LogoffLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Logoff_LogoffLink(){
return Logoff_LogoffLink.getText();
}

public void assertText_Logoff_LogoffLink(String expectedValue){
Assert.assertEquals(expectedValue, Logoff_LogoffLink.getText());
}

public boolean verifyText_Logoff_LogoffLink(String expectedValue){
if(Logoff_LogoffLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Logoff_LogoffLink(String attributeName, String expectedValue){
if(Logoff_LogoffLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Logoff_LogoffLink(WebDriver driver, Properties properties){
if (getElement_Logoff_LogoffLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LeftNav.PAGE, "Logoff_LogoffLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Logoff_LogoffLink(driver, properties)==null) return null;
}
Logoff_LogoffLink.isDisplayed();
return Logoff_LogoffLink;
}

public WebElement verifyEnabled_Logoff_LogoffLink(Properties properties) throws Exception {
try{
Logoff_LogoffLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Logoff_LogoffLink.isEnabled()) {
throw new Exception("Logoff_LogoffLink is not Enabled");
}
return Logoff_LogoffLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Logoff_LogoffLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LeftNav.PAGE, "Logoff_LogoffLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Logoff_LogoffLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Logoff_LogoffLink).perform();
Logoff_LogoffLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Logoff_LogoffAndCloseLink(Properties properties){
Logoff_LogoffAndCloseLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Logoff_LogoffAndCloseLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Logoff_LogoffAndCloseLink).click(Logoff_LogoffAndCloseLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Logoff_LogoffAndCloseLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Logoff_LogoffAndCloseLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Logoff_LogoffAndCloseLink(){
return Logoff_LogoffAndCloseLink.getText();
}

public void assertText_Logoff_LogoffAndCloseLink(String expectedValue){
Assert.assertEquals(expectedValue, Logoff_LogoffAndCloseLink.getText());
}

public boolean verifyText_Logoff_LogoffAndCloseLink(String expectedValue){
if(Logoff_LogoffAndCloseLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Logoff_LogoffAndCloseLink(String attributeName, String expectedValue){
if(Logoff_LogoffAndCloseLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Logoff_LogoffAndCloseLink(WebDriver driver, Properties properties){
if (getElement_Logoff_LogoffAndCloseLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LeftNav.PAGE, "Logoff_LogoffAndCloseLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Logoff_LogoffAndCloseLink(driver, properties)==null) return null;
}
Logoff_LogoffAndCloseLink.isDisplayed();
return Logoff_LogoffAndCloseLink;
}

public WebElement verifyEnabled_Logoff_LogoffAndCloseLink(Properties properties) throws Exception {
try{
Logoff_LogoffAndCloseLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Logoff_LogoffAndCloseLink.isEnabled()) {
throw new Exception("Logoff_LogoffAndCloseLink is not Enabled");
}
return Logoff_LogoffAndCloseLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Logoff_LogoffAndCloseLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LeftNav.PAGE, "Logoff_LogoffAndCloseLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Logoff_LogoffAndCloseLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Logoff_LogoffAndCloseLink).perform();
Logoff_LogoffAndCloseLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "LeftNav [DemographicsLink]";
if (verifyPresent_DemographicsLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LeftNav [Demographics_ClientSearchLink]";
if (verifyPresent_Demographics_ClientSearchLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LeftNav [OutbreakLink]";
if (verifyPresent_OutbreakLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LeftNav [Outbreak_DescriptionLink]";
if (verifyPresent_Outbreak_DescriptionLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LeftNav [Outbreak_ManagementLink]";
if (verifyPresent_Outbreak_ManagementLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LeftNav [Outbreak_CaseSearchLink]";
if (verifyPresent_Outbreak_CaseSearchLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LeftNav [LogoffLink]";
if (verifyPresent_LogoffLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LeftNav [Logoff_LogoffLink]";
if (verifyPresent_Logoff_LogoffLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LeftNav [Logoff_LogoffAndCloseLink]";
if (verifyPresent_Logoff_LogoffAndCloseLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
