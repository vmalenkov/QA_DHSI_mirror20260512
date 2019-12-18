package pageObjects.ICON;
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

public class VerifyImmunizationsPage extends  pageObjects.BasePage {

public static final String PAGE = "ICON.VerifyImmunizationsPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_icon.json";

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShowInfoButton")
private WebElement ShowInfoButton;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgentNameLabel")
private WebElement AgentNameLabel;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmsDateLabel")
private WebElement ImmsDateLabel;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstNameLabel")
private WebElement FirstNameLabel;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MiddleNameLabel")
private WebElement MiddleNameLabel;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastNameLabel")
private WebElement LastNameLabel;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SexLabel")
private WebElement SexLabel;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DOBLabel")
private WebElement DOBLabel;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HCNLabel")
private WebElement HCNLabel;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OIIDLabel")
private WebElement OIIDLabel;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OverdueList")
private WebElement OverdueList;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PrintPDFVersionButton")
private WebElement PrintPDFVersionButton;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitImmunizationsButton")
private WebElement SubmitImmunizationsButton;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "QuickSurveyButton")
private WebElement QuickSurveyButton;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnHomeButton")
private WebElement ReturnHomeButton;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MOHLTCImmsLink")
private WebElement MOHLTCImmsLink;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DownloadFileButton")
private WebElement DownloadFileButton;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClosePDFModalButton")
private WebElement ClosePDFModalButton;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnHomeQuickSurveyButton")
private WebElement ReturnHomeQuickSurveyButton;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnHomeContinueButton")
private WebElement ReturnHomeContinueButton;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnHomeCloseButton")
private WebElement ReturnHomeCloseButton;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AccessWarningCloseButton")
private WebElement AccessWarningCloseButton;

@SearchWith (inPage = VerifyImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AccessWarningHeaderWebElement")
private WebElement AccessWarningHeaderWebElement;

public void click_ShowInfoButton(Properties properties){
ShowInfoButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowInfoButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShowInfoButton).click(ShowInfoButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowInfoButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowInfoButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowInfoButton(String attributeName, String expectedValue){
if(ShowInfoButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowInfoButton(WebDriver driver, Properties properties){
if (getElement_ShowInfoButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "ShowInfoButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShowInfoButton(driver, properties)==null) return null;
}
ShowInfoButton.isDisplayed();
return ShowInfoButton;
}

public WebElement verifyEnabled_ShowInfoButton(Properties properties) throws Exception {
try{
ShowInfoButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShowInfoButton.isEnabled()) {
throw new Exception("ShowInfoButton is not Enabled");
}
return ShowInfoButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShowInfoButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "ShowInfoButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AgentNameLabel(Properties properties){
AgentNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentNameLabel).click(AgentNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AgentNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AgentNameLabel(){
return AgentNameLabel.getText();
}

public void assertText_AgentNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, AgentNameLabel.getText());
}

public boolean verifyText_AgentNameLabel(String expectedValue){
if(AgentNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AgentNameLabel(String attributeName, String expectedValue){
if(AgentNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgentNameLabel(WebDriver driver, Properties properties){
if (getElement_AgentNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "AgentNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AgentNameLabel(driver, properties)==null) return null;
}
AgentNameLabel.isDisplayed();
return AgentNameLabel;
}

public WebElement verifyEnabled_AgentNameLabel(Properties properties) throws Exception {
try{
AgentNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AgentNameLabel.isEnabled()) {
throw new Exception("AgentNameLabel is not Enabled");
}
return AgentNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgentNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "AgentNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AgentNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentNameLabel).perform();
AgentNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmsDateLabel(Properties properties){
ImmsDateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmsDateLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmsDateLabel).click(ImmsDateLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmsDateLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmsDateLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmsDateLabel(){
return ImmsDateLabel.getText();
}

public void assertText_ImmsDateLabel(String expectedValue){
Assert.assertEquals(expectedValue, ImmsDateLabel.getText());
}

public boolean verifyText_ImmsDateLabel(String expectedValue){
if(ImmsDateLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmsDateLabel(String attributeName, String expectedValue){
if(ImmsDateLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmsDateLabel(WebDriver driver, Properties properties){
if (getElement_ImmsDateLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "ImmsDateLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmsDateLabel(driver, properties)==null) return null;
}
ImmsDateLabel.isDisplayed();
return ImmsDateLabel;
}

public WebElement verifyEnabled_ImmsDateLabel(Properties properties) throws Exception {
try{
ImmsDateLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmsDateLabel.isEnabled()) {
throw new Exception("ImmsDateLabel is not Enabled");
}
return ImmsDateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmsDateLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "ImmsDateLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmsDateLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmsDateLabel).perform();
ImmsDateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameLabel(Properties properties){
FirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameLabel).click(FirstNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FirstNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FirstNameLabel(){
return FirstNameLabel.getText();
}

public void assertText_FirstNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, FirstNameLabel.getText());
}

public boolean verifyText_FirstNameLabel(String expectedValue){
if(FirstNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FirstNameLabel(String attributeName, String expectedValue){
if(FirstNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstNameLabel(WebDriver driver, Properties properties){
if (getElement_FirstNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "FirstNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FirstNameLabel(driver, properties)==null) return null;
}
FirstNameLabel.isDisplayed();
return FirstNameLabel;
}

public WebElement verifyEnabled_FirstNameLabel(Properties properties) throws Exception {
try{
FirstNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FirstNameLabel.isEnabled()) {
throw new Exception("FirstNameLabel is not Enabled");
}
return FirstNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "FirstNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameLabel).perform();
FirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MiddleNameLabel(Properties properties){
MiddleNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MiddleNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MiddleNameLabel).click(MiddleNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MiddleNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MiddleNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MiddleNameLabel(){
return MiddleNameLabel.getText();
}

public void assertText_MiddleNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, MiddleNameLabel.getText());
}

public boolean verifyText_MiddleNameLabel(String expectedValue){
if(MiddleNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MiddleNameLabel(String attributeName, String expectedValue){
if(MiddleNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MiddleNameLabel(WebDriver driver, Properties properties){
if (getElement_MiddleNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "MiddleNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MiddleNameLabel(driver, properties)==null) return null;
}
MiddleNameLabel.isDisplayed();
return MiddleNameLabel;
}

public WebElement verifyEnabled_MiddleNameLabel(Properties properties) throws Exception {
try{
MiddleNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MiddleNameLabel.isEnabled()) {
throw new Exception("MiddleNameLabel is not Enabled");
}
return MiddleNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MiddleNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "MiddleNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MiddleNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MiddleNameLabel).perform();
MiddleNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastNameLabel(Properties properties){
LastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastNameLabel).click(LastNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LastNameLabel(){
return LastNameLabel.getText();
}

public void assertText_LastNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, LastNameLabel.getText());
}

public boolean verifyText_LastNameLabel(String expectedValue){
if(LastNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LastNameLabel(String attributeName, String expectedValue){
if(LastNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastNameLabel(WebDriver driver, Properties properties){
if (getElement_LastNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "LastNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LastNameLabel(driver, properties)==null) return null;
}
LastNameLabel.isDisplayed();
return LastNameLabel;
}

public WebElement verifyEnabled_LastNameLabel(Properties properties) throws Exception {
try{
LastNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LastNameLabel.isEnabled()) {
throw new Exception("LastNameLabel is not Enabled");
}
return LastNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "LastNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastNameLabel).perform();
LastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SexLabel(Properties properties){
SexLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SexLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SexLabel).click(SexLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SexLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SexLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SexLabel(){
return SexLabel.getText();
}

public void assertText_SexLabel(String expectedValue){
Assert.assertEquals(expectedValue, SexLabel.getText());
}

public boolean verifyText_SexLabel(String expectedValue){
if(SexLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SexLabel(String attributeName, String expectedValue){
if(SexLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SexLabel(WebDriver driver, Properties properties){
if (getElement_SexLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "SexLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SexLabel(driver, properties)==null) return null;
}
SexLabel.isDisplayed();
return SexLabel;
}

public WebElement verifyEnabled_SexLabel(Properties properties) throws Exception {
try{
SexLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SexLabel.isEnabled()) {
throw new Exception("SexLabel is not Enabled");
}
return SexLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SexLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "SexLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SexLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SexLabel).perform();
SexLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBLabel(Properties properties){
DOBLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DOBLabel).click(DOBLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DOBLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DOBLabel(){
return DOBLabel.getText();
}

public void assertText_DOBLabel(String expectedValue){
Assert.assertEquals(expectedValue, DOBLabel.getText());
}

public boolean verifyText_DOBLabel(String expectedValue){
if(DOBLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DOBLabel(String attributeName, String expectedValue){
if(DOBLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DOBLabel(WebDriver driver, Properties properties){
if (getElement_DOBLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "DOBLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DOBLabel(driver, properties)==null) return null;
}
DOBLabel.isDisplayed();
return DOBLabel;
}

public WebElement verifyEnabled_DOBLabel(Properties properties) throws Exception {
try{
DOBLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DOBLabel.isEnabled()) {
throw new Exception("DOBLabel is not Enabled");
}
return DOBLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DOBLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "DOBLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DOBLabel).perform();
DOBLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HCNLabel(Properties properties){
HCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HCNLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HCNLabel).click(HCNLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HCNLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HCNLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HCNLabel(){
return HCNLabel.getText();
}

public void assertText_HCNLabel(String expectedValue){
Assert.assertEquals(expectedValue, HCNLabel.getText());
}

public boolean verifyText_HCNLabel(String expectedValue){
if(HCNLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HCNLabel(String attributeName, String expectedValue){
if(HCNLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HCNLabel(WebDriver driver, Properties properties){
if (getElement_HCNLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "HCNLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HCNLabel(driver, properties)==null) return null;
}
HCNLabel.isDisplayed();
return HCNLabel;
}

public WebElement verifyEnabled_HCNLabel(Properties properties) throws Exception {
try{
HCNLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HCNLabel.isEnabled()) {
throw new Exception("HCNLabel is not Enabled");
}
return HCNLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HCNLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "HCNLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HCNLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HCNLabel).perform();
HCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OIIDLabel(Properties properties){
OIIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OIIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OIIDLabel).click(OIIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OIIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OIIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OIIDLabel(){
return OIIDLabel.getText();
}

public void assertText_OIIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, OIIDLabel.getText());
}

public boolean verifyText_OIIDLabel(String expectedValue){
if(OIIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OIIDLabel(String attributeName, String expectedValue){
if(OIIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OIIDLabel(WebDriver driver, Properties properties){
if (getElement_OIIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "OIIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OIIDLabel(driver, properties)==null) return null;
}
OIIDLabel.isDisplayed();
return OIIDLabel;
}

public WebElement verifyEnabled_OIIDLabel(Properties properties) throws Exception {
try{
OIIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OIIDLabel.isEnabled()) {
throw new Exception("OIIDLabel is not Enabled");
}
return OIIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OIIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "OIIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OIIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OIIDLabel).perform();
OIIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_OverdueList(String attributeName, String expectedValue){
if(OverdueList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OverdueList(WebDriver driver, Properties properties){
if (getElement_OverdueList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "OverdueList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OverdueList(driver, properties)==null) return null;
}
OverdueList.isDisplayed();
return OverdueList;
}

public WebElement verifyEnabled_OverdueList(Properties properties) throws Exception {
try{
OverdueList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OverdueList.isEnabled()) {
throw new Exception("OverdueList is not Enabled");
}
return OverdueList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OverdueList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "OverdueList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OverdueList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = OverdueList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_OverdueList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = OverdueList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintPDFVersionButton(Properties properties){
PrintPDFVersionButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintPDFVersionButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PrintPDFVersionButton).click(PrintPDFVersionButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintPDFVersionButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintPDFVersionButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintPDFVersionButton(String attributeName, String expectedValue){
if(PrintPDFVersionButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintPDFVersionButton(WebDriver driver, Properties properties){
if (getElement_PrintPDFVersionButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "PrintPDFVersionButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PrintPDFVersionButton(driver, properties)==null) return null;
}
PrintPDFVersionButton.isDisplayed();
return PrintPDFVersionButton;
}

public WebElement verifyEnabled_PrintPDFVersionButton(Properties properties) throws Exception {
try{
PrintPDFVersionButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PrintPDFVersionButton.isEnabled()) {
throw new Exception("PrintPDFVersionButton is not Enabled");
}
return PrintPDFVersionButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintPDFVersionButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "PrintPDFVersionButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SubmitImmunizationsButton(Properties properties){
SubmitImmunizationsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitImmunizationsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitImmunizationsButton).click(SubmitImmunizationsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitImmunizationsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitImmunizationsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitImmunizationsButton(String attributeName, String expectedValue){
if(SubmitImmunizationsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitImmunizationsButton(WebDriver driver, Properties properties){
if (getElement_SubmitImmunizationsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "SubmitImmunizationsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubmitImmunizationsButton(driver, properties)==null) return null;
}
SubmitImmunizationsButton.isDisplayed();
return SubmitImmunizationsButton;
}

public WebElement verifyEnabled_SubmitImmunizationsButton(Properties properties) throws Exception {
try{
SubmitImmunizationsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubmitImmunizationsButton.isEnabled()) {
throw new Exception("SubmitImmunizationsButton is not Enabled");
}
return SubmitImmunizationsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitImmunizationsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "SubmitImmunizationsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_QuickSurveyButton(Properties properties){
QuickSurveyButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QuickSurveyButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(QuickSurveyButton).click(QuickSurveyButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QuickSurveyButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QuickSurveyButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_QuickSurveyButton(String attributeName, String expectedValue){
if(QuickSurveyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QuickSurveyButton(WebDriver driver, Properties properties){
if (getElement_QuickSurveyButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "QuickSurveyButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_QuickSurveyButton(driver, properties)==null) return null;
}
QuickSurveyButton.isDisplayed();
return QuickSurveyButton;
}

public WebElement verifyEnabled_QuickSurveyButton(Properties properties) throws Exception {
try{
QuickSurveyButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!QuickSurveyButton.isEnabled()) {
throw new Exception("QuickSurveyButton is not Enabled");
}
return QuickSurveyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QuickSurveyButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "QuickSurveyButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReturnHomeButton(Properties properties){
ReturnHomeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnHomeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnHomeButton).click(ReturnHomeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnHomeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnHomeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnHomeButton(String attributeName, String expectedValue){
if(ReturnHomeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnHomeButton(WebDriver driver, Properties properties){
if (getElement_ReturnHomeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "ReturnHomeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReturnHomeButton(driver, properties)==null) return null;
}
ReturnHomeButton.isDisplayed();
return ReturnHomeButton;
}

public WebElement verifyEnabled_ReturnHomeButton(Properties properties) throws Exception {
try{
ReturnHomeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReturnHomeButton.isEnabled()) {
throw new Exception("ReturnHomeButton is not Enabled");
}
return ReturnHomeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnHomeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "ReturnHomeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_MOHLTCImmsLink(Properties properties){
MOHLTCImmsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MOHLTCImmsLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MOHLTCImmsLink).click(MOHLTCImmsLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MOHLTCImmsLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MOHLTCImmsLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MOHLTCImmsLink(){
return MOHLTCImmsLink.getText();
}

public void assertText_MOHLTCImmsLink(String expectedValue){
Assert.assertEquals(expectedValue, MOHLTCImmsLink.getText());
}

public boolean verifyText_MOHLTCImmsLink(String expectedValue){
if(MOHLTCImmsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MOHLTCImmsLink(String attributeName, String expectedValue){
if(MOHLTCImmsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MOHLTCImmsLink(WebDriver driver, Properties properties){
if (getElement_MOHLTCImmsLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "MOHLTCImmsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MOHLTCImmsLink(driver, properties)==null) return null;
}
MOHLTCImmsLink.isDisplayed();
return MOHLTCImmsLink;
}

public WebElement verifyEnabled_MOHLTCImmsLink(Properties properties) throws Exception {
try{
MOHLTCImmsLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MOHLTCImmsLink.isEnabled()) {
throw new Exception("MOHLTCImmsLink is not Enabled");
}
return MOHLTCImmsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MOHLTCImmsLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "MOHLTCImmsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MOHLTCImmsLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MOHLTCImmsLink).perform();
MOHLTCImmsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DownloadFileButton(Properties properties){
DownloadFileButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DownloadFileButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DownloadFileButton).click(DownloadFileButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DownloadFileButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DownloadFileButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DownloadFileButton(String attributeName, String expectedValue){
if(DownloadFileButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DownloadFileButton(WebDriver driver, Properties properties){
if (getElement_DownloadFileButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "DownloadFileButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DownloadFileButton(driver, properties)==null) return null;
}
DownloadFileButton.isDisplayed();
return DownloadFileButton;
}

public WebElement verifyEnabled_DownloadFileButton(Properties properties) throws Exception {
try{
DownloadFileButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DownloadFileButton.isEnabled()) {
throw new Exception("DownloadFileButton is not Enabled");
}
return DownloadFileButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DownloadFileButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "DownloadFileButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClosePDFModalButton(Properties properties){
ClosePDFModalButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClosePDFModalButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClosePDFModalButton).click(ClosePDFModalButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClosePDFModalButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClosePDFModalButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClosePDFModalButton(String attributeName, String expectedValue){
if(ClosePDFModalButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClosePDFModalButton(WebDriver driver, Properties properties){
if (getElement_ClosePDFModalButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "ClosePDFModalButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClosePDFModalButton(driver, properties)==null) return null;
}
ClosePDFModalButton.isDisplayed();
return ClosePDFModalButton;
}

public WebElement verifyEnabled_ClosePDFModalButton(Properties properties) throws Exception {
try{
ClosePDFModalButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClosePDFModalButton.isEnabled()) {
throw new Exception("ClosePDFModalButton is not Enabled");
}
return ClosePDFModalButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClosePDFModalButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "ClosePDFModalButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReturnHomeQuickSurveyButton(Properties properties){
ReturnHomeQuickSurveyButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnHomeQuickSurveyButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnHomeQuickSurveyButton).click(ReturnHomeQuickSurveyButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnHomeQuickSurveyButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnHomeQuickSurveyButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnHomeQuickSurveyButton(String attributeName, String expectedValue){
if(ReturnHomeQuickSurveyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnHomeQuickSurveyButton(WebDriver driver, Properties properties){
if (getElement_ReturnHomeQuickSurveyButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "ReturnHomeQuickSurveyButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReturnHomeQuickSurveyButton(driver, properties)==null) return null;
}
ReturnHomeQuickSurveyButton.isDisplayed();
return ReturnHomeQuickSurveyButton;
}

public WebElement verifyEnabled_ReturnHomeQuickSurveyButton(Properties properties) throws Exception {
try{
ReturnHomeQuickSurveyButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReturnHomeQuickSurveyButton.isEnabled()) {
throw new Exception("ReturnHomeQuickSurveyButton is not Enabled");
}
return ReturnHomeQuickSurveyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnHomeQuickSurveyButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "ReturnHomeQuickSurveyButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReturnHomeContinueButton(Properties properties){
ReturnHomeContinueButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnHomeContinueButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnHomeContinueButton).click(ReturnHomeContinueButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnHomeContinueButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnHomeContinueButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnHomeContinueButton(String attributeName, String expectedValue){
if(ReturnHomeContinueButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnHomeContinueButton(WebDriver driver, Properties properties){
if (getElement_ReturnHomeContinueButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "ReturnHomeContinueButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReturnHomeContinueButton(driver, properties)==null) return null;
}
ReturnHomeContinueButton.isDisplayed();
return ReturnHomeContinueButton;
}

public WebElement verifyEnabled_ReturnHomeContinueButton(Properties properties) throws Exception {
try{
ReturnHomeContinueButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReturnHomeContinueButton.isEnabled()) {
throw new Exception("ReturnHomeContinueButton is not Enabled");
}
return ReturnHomeContinueButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnHomeContinueButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "ReturnHomeContinueButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReturnHomeCloseButton(Properties properties){
ReturnHomeCloseButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnHomeCloseButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnHomeCloseButton).click(ReturnHomeCloseButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnHomeCloseButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnHomeCloseButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnHomeCloseButton(String attributeName, String expectedValue){
if(ReturnHomeCloseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnHomeCloseButton(WebDriver driver, Properties properties){
if (getElement_ReturnHomeCloseButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "ReturnHomeCloseButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReturnHomeCloseButton(driver, properties)==null) return null;
}
ReturnHomeCloseButton.isDisplayed();
return ReturnHomeCloseButton;
}

public WebElement verifyEnabled_ReturnHomeCloseButton(Properties properties) throws Exception {
try{
ReturnHomeCloseButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReturnHomeCloseButton.isEnabled()) {
throw new Exception("ReturnHomeCloseButton is not Enabled");
}
return ReturnHomeCloseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnHomeCloseButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "ReturnHomeCloseButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AccessWarningCloseButton(Properties properties){
AccessWarningCloseButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AccessWarningCloseButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AccessWarningCloseButton).click(AccessWarningCloseButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AccessWarningCloseButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AccessWarningCloseButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AccessWarningCloseButton(String attributeName, String expectedValue){
if(AccessWarningCloseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AccessWarningCloseButton(WebDriver driver, Properties properties){
if (getElement_AccessWarningCloseButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "AccessWarningCloseButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AccessWarningCloseButton(driver, properties)==null) return null;
}
AccessWarningCloseButton.isDisplayed();
return AccessWarningCloseButton;
}

public WebElement verifyEnabled_AccessWarningCloseButton(Properties properties) throws Exception {
try{
AccessWarningCloseButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AccessWarningCloseButton.isEnabled()) {
throw new Exception("AccessWarningCloseButton is not Enabled");
}
return AccessWarningCloseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AccessWarningCloseButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "AccessWarningCloseButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AccessWarningHeaderWebElement(Properties properties){
AccessWarningHeaderWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AccessWarningHeaderWebElement(){
return AccessWarningHeaderWebElement.getText();
}

public void assertText_AccessWarningHeaderWebElement(String expectedValue){
Assert.assertEquals(expectedValue, AccessWarningHeaderWebElement.getText());
}

public boolean verifyText_AccessWarningHeaderWebElement(String expectedValue){
if(AccessWarningHeaderWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AccessWarningHeaderWebElement(String attributeName, String expectedValue){
if(AccessWarningHeaderWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AccessWarningHeaderWebElement(WebDriver driver, Properties properties){
if (getElement_AccessWarningHeaderWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyImmunizationsPage.PAGE, "AccessWarningHeaderWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AccessWarningHeaderWebElement(driver, properties)==null) return null;
}
AccessWarningHeaderWebElement.isDisplayed();
return AccessWarningHeaderWebElement;
}

public WebElement verifyEnabled_AccessWarningHeaderWebElement(Properties properties) throws Exception {
try{
AccessWarningHeaderWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AccessWarningHeaderWebElement.isEnabled()) {
throw new Exception("AccessWarningHeaderWebElement is not Enabled");
}
return AccessWarningHeaderWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AccessWarningHeaderWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyImmunizationsPage.PAGE, "AccessWarningHeaderWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "VerifyImmunizationsPage [ShowInfoButton]";
if (verifyPresent_ShowInfoButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [AgentNameLabel]";
if (verifyPresent_AgentNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [ImmsDateLabel]";
if (verifyPresent_ImmsDateLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [FirstNameLabel]";
if (verifyPresent_FirstNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [MiddleNameLabel]";
if (verifyPresent_MiddleNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [LastNameLabel]";
if (verifyPresent_LastNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [SexLabel]";
if (verifyPresent_SexLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [DOBLabel]";
if (verifyPresent_DOBLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [HCNLabel]";
if (verifyPresent_HCNLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [OIIDLabel]";
if (verifyPresent_OIIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [OverdueList]";
if (verifyPresent_OverdueList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [PrintPDFVersionButton]";
if (verifyPresent_PrintPDFVersionButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [SubmitImmunizationsButton]";
if (verifyPresent_SubmitImmunizationsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [QuickSurveyButton]";
if (verifyPresent_QuickSurveyButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [ReturnHomeButton]";
if (verifyPresent_ReturnHomeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [MOHLTCImmsLink]";
if (verifyPresent_MOHLTCImmsLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [DownloadFileButton]";
if (verifyPresent_DownloadFileButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [ClosePDFModalButton]";
if (verifyPresent_ClosePDFModalButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [ReturnHomeQuickSurveyButton]";
if (verifyPresent_ReturnHomeQuickSurveyButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [ReturnHomeContinueButton]";
if (verifyPresent_ReturnHomeContinueButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [ReturnHomeCloseButton]";
if (verifyPresent_ReturnHomeCloseButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [AccessWarningCloseButton]";
if (verifyPresent_AccessWarningCloseButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyImmunizationsPage [AccessWarningHeaderWebElement]";
if (verifyPresent_AccessWarningHeaderWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
