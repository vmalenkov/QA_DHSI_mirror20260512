package pageObjects.CCM;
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

public class Modules extends  pageObjects.BasePage {

public static final String PAGE = "CCM.Modules";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CCM.json";

@SearchWith (inPage = Modules.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContactTracingLabel")
private WebElement ContactTracingLabel;

@SearchWith (inPage = Modules.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ModulesButton")
private WebElement ModulesButton;

@SearchWith (inPage = Modules.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InvestigationsLabel")
private WebElement InvestigationsLabel;

@SearchWith (inPage = Modules.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientsLabel")
private WebElement ClientsLabel;

@SearchWith (inPage = Modules.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TasksLabel")
private WebElement TasksLabel;

@SearchWith (inPage = Modules.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OutbreaksLabel")
private WebElement OutbreaksLabel;

@SearchWith (inPage = Modules.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ExposuresLabel")
private WebElement ExposuresLabel;

@SearchWith (inPage = Modules.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LocationsLabel")
private WebElement LocationsLabel;

@SearchWith (inPage = Modules.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PHUStageTablesLabel")
private WebElement PHUStageTablesLabel;

@SearchWith (inPage = Modules.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportsLabel")
private WebElement ReportsLabel;

@SearchWith (inPage = Modules.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GlobalSearchTextBox")
private WebElement GlobalSearchTextBox;

@SearchWith (inPage = Modules.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = Modules.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CloseButton")
private WebElement CloseButton;

public void click_ContactTracingLabel(Properties properties){
ContactTracingLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactTracingLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContactTracingLabel).click(ContactTracingLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactTracingLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContactTracingLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ContactTracingLabel(){
return ContactTracingLabel.getText();
}

public void assertText_ContactTracingLabel(String expectedValue){
Assert.assertEquals(expectedValue, ContactTracingLabel.getText());
}

public boolean verifyText_ContactTracingLabel(String expectedValue){
if(ContactTracingLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactTracingLabel(String attributeName, String expectedValue){
if(ContactTracingLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactTracingLabel(WebDriver driver, Properties properties){
if (getElement_ContactTracingLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Modules.PAGE, "ContactTracingLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContactTracingLabel(driver, properties)==null) return null;
}
ContactTracingLabel.isDisplayed();
return ContactTracingLabel;
}

public WebElement verifyEnabled_ContactTracingLabel(Properties properties) throws Exception {
try{
ContactTracingLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContactTracingLabel.isEnabled()) {
throw new Exception("ContactTracingLabel is not Enabled");
}
return ContactTracingLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContactTracingLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Modules.PAGE, "ContactTracingLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactTracingLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContactTracingLabel).perform();
ContactTracingLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ModulesButton(Properties properties){
ModulesButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ModulesButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ModulesButton).click(ModulesButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ModulesButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ModulesButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ModulesButton(String attributeName, String expectedValue){
if(ModulesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ModulesButton(WebDriver driver, Properties properties){
if (getElement_ModulesButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Modules.PAGE, "ModulesButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ModulesButton(driver, properties)==null) return null;
}
ModulesButton.isDisplayed();
return ModulesButton;
}

public WebElement verifyEnabled_ModulesButton(Properties properties) throws Exception {
try{
ModulesButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ModulesButton.isEnabled()) {
throw new Exception("ModulesButton is not Enabled");
}
return ModulesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ModulesButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Modules.PAGE, "ModulesButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_InvestigationsLabel(Properties properties){
InvestigationsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvestigationsLabel).click(InvestigationsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InvestigationsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InvestigationsLabel(){
return InvestigationsLabel.getText();
}

public void assertText_InvestigationsLabel(String expectedValue){
Assert.assertEquals(expectedValue, InvestigationsLabel.getText());
}

public boolean verifyText_InvestigationsLabel(String expectedValue){
if(InvestigationsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InvestigationsLabel(String attributeName, String expectedValue){
if(InvestigationsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InvestigationsLabel(WebDriver driver, Properties properties){
if (getElement_InvestigationsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Modules.PAGE, "InvestigationsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InvestigationsLabel(driver, properties)==null) return null;
}
InvestigationsLabel.isDisplayed();
return InvestigationsLabel;
}

public WebElement verifyEnabled_InvestigationsLabel(Properties properties) throws Exception {
try{
InvestigationsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InvestigationsLabel.isEnabled()) {
throw new Exception("InvestigationsLabel is not Enabled");
}
return InvestigationsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InvestigationsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Modules.PAGE, "InvestigationsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InvestigationsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvestigationsLabel).perform();
InvestigationsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientsLabel(Properties properties){
ClientsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientsLabel).click(ClientsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientsLabel(){
return ClientsLabel.getText();
}

public void assertText_ClientsLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientsLabel.getText());
}

public boolean verifyText_ClientsLabel(String expectedValue){
if(ClientsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientsLabel(String attributeName, String expectedValue){
if(ClientsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientsLabel(WebDriver driver, Properties properties){
if (getElement_ClientsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Modules.PAGE, "ClientsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientsLabel(driver, properties)==null) return null;
}
ClientsLabel.isDisplayed();
return ClientsLabel;
}

public WebElement verifyEnabled_ClientsLabel(Properties properties) throws Exception {
try{
ClientsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientsLabel.isEnabled()) {
throw new Exception("ClientsLabel is not Enabled");
}
return ClientsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Modules.PAGE, "ClientsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientsLabel).perform();
ClientsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TasksLabel(Properties properties){
TasksLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TasksLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TasksLabel).click(TasksLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TasksLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TasksLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TasksLabel(){
return TasksLabel.getText();
}

public void assertText_TasksLabel(String expectedValue){
Assert.assertEquals(expectedValue, TasksLabel.getText());
}

public boolean verifyText_TasksLabel(String expectedValue){
if(TasksLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TasksLabel(String attributeName, String expectedValue){
if(TasksLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TasksLabel(WebDriver driver, Properties properties){
if (getElement_TasksLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Modules.PAGE, "TasksLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TasksLabel(driver, properties)==null) return null;
}
TasksLabel.isDisplayed();
return TasksLabel;
}

public WebElement verifyEnabled_TasksLabel(Properties properties) throws Exception {
try{
TasksLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TasksLabel.isEnabled()) {
throw new Exception("TasksLabel is not Enabled");
}
return TasksLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TasksLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Modules.PAGE, "TasksLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TasksLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TasksLabel).perform();
TasksLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OutbreaksLabel(Properties properties){
OutbreaksLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OutbreaksLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OutbreaksLabel).click(OutbreaksLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OutbreaksLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OutbreaksLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OutbreaksLabel(){
return OutbreaksLabel.getText();
}

public void assertText_OutbreaksLabel(String expectedValue){
Assert.assertEquals(expectedValue, OutbreaksLabel.getText());
}

public boolean verifyText_OutbreaksLabel(String expectedValue){
if(OutbreaksLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OutbreaksLabel(String attributeName, String expectedValue){
if(OutbreaksLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OutbreaksLabel(WebDriver driver, Properties properties){
if (getElement_OutbreaksLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Modules.PAGE, "OutbreaksLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OutbreaksLabel(driver, properties)==null) return null;
}
OutbreaksLabel.isDisplayed();
return OutbreaksLabel;
}

public WebElement verifyEnabled_OutbreaksLabel(Properties properties) throws Exception {
try{
OutbreaksLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OutbreaksLabel.isEnabled()) {
throw new Exception("OutbreaksLabel is not Enabled");
}
return OutbreaksLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OutbreaksLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Modules.PAGE, "OutbreaksLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OutbreaksLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OutbreaksLabel).perform();
OutbreaksLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExposuresLabel(Properties properties){
ExposuresLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExposuresLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExposuresLabel).click(ExposuresLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExposuresLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ExposuresLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ExposuresLabel(){
return ExposuresLabel.getText();
}

public void assertText_ExposuresLabel(String expectedValue){
Assert.assertEquals(expectedValue, ExposuresLabel.getText());
}

public boolean verifyText_ExposuresLabel(String expectedValue){
if(ExposuresLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ExposuresLabel(String attributeName, String expectedValue){
if(ExposuresLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExposuresLabel(WebDriver driver, Properties properties){
if (getElement_ExposuresLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Modules.PAGE, "ExposuresLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ExposuresLabel(driver, properties)==null) return null;
}
ExposuresLabel.isDisplayed();
return ExposuresLabel;
}

public WebElement verifyEnabled_ExposuresLabel(Properties properties) throws Exception {
try{
ExposuresLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ExposuresLabel.isEnabled()) {
throw new Exception("ExposuresLabel is not Enabled");
}
return ExposuresLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExposuresLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Modules.PAGE, "ExposuresLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ExposuresLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExposuresLabel).perform();
ExposuresLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LocationsLabel(Properties properties){
LocationsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LocationsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LocationsLabel).click(LocationsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LocationsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LocationsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LocationsLabel(){
return LocationsLabel.getText();
}

public void assertText_LocationsLabel(String expectedValue){
Assert.assertEquals(expectedValue, LocationsLabel.getText());
}

public boolean verifyText_LocationsLabel(String expectedValue){
if(LocationsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LocationsLabel(String attributeName, String expectedValue){
if(LocationsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LocationsLabel(WebDriver driver, Properties properties){
if (getElement_LocationsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Modules.PAGE, "LocationsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LocationsLabel(driver, properties)==null) return null;
}
LocationsLabel.isDisplayed();
return LocationsLabel;
}

public WebElement verifyEnabled_LocationsLabel(Properties properties) throws Exception {
try{
LocationsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LocationsLabel.isEnabled()) {
throw new Exception("LocationsLabel is not Enabled");
}
return LocationsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LocationsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Modules.PAGE, "LocationsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LocationsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LocationsLabel).perform();
LocationsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PHUStageTablesLabel(Properties properties){
PHUStageTablesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PHUStageTablesLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PHUStageTablesLabel).click(PHUStageTablesLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PHUStageTablesLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PHUStageTablesLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PHUStageTablesLabel(){
return PHUStageTablesLabel.getText();
}

public void assertText_PHUStageTablesLabel(String expectedValue){
Assert.assertEquals(expectedValue, PHUStageTablesLabel.getText());
}

public boolean verifyText_PHUStageTablesLabel(String expectedValue){
if(PHUStageTablesLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PHUStageTablesLabel(String attributeName, String expectedValue){
if(PHUStageTablesLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PHUStageTablesLabel(WebDriver driver, Properties properties){
if (getElement_PHUStageTablesLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Modules.PAGE, "PHUStageTablesLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PHUStageTablesLabel(driver, properties)==null) return null;
}
PHUStageTablesLabel.isDisplayed();
return PHUStageTablesLabel;
}

public WebElement verifyEnabled_PHUStageTablesLabel(Properties properties) throws Exception {
try{
PHUStageTablesLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PHUStageTablesLabel.isEnabled()) {
throw new Exception("PHUStageTablesLabel is not Enabled");
}
return PHUStageTablesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PHUStageTablesLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Modules.PAGE, "PHUStageTablesLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PHUStageTablesLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PHUStageTablesLabel).perform();
PHUStageTablesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportsLabel(Properties properties){
ReportsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportsLabel).click(ReportsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReportsLabel(){
return ReportsLabel.getText();
}

public void assertText_ReportsLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReportsLabel.getText());
}

public boolean verifyText_ReportsLabel(String expectedValue){
if(ReportsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReportsLabel(String attributeName, String expectedValue){
if(ReportsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportsLabel(WebDriver driver, Properties properties){
if (getElement_ReportsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Modules.PAGE, "ReportsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReportsLabel(driver, properties)==null) return null;
}
ReportsLabel.isDisplayed();
return ReportsLabel;
}

public WebElement verifyEnabled_ReportsLabel(Properties properties) throws Exception {
try{
ReportsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReportsLabel.isEnabled()) {
throw new Exception("ReportsLabel is not Enabled");
}
return ReportsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Modules.PAGE, "ReportsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReportsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportsLabel).perform();
ReportsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_GlobalSearchTextBox(String expectedValue, long millis) throws Exception {
GlobalSearchTextBox.clear();
if(expectedValue.trim().length()>0){
GlobalSearchTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_GlobalSearchTextBox(Properties properties){
GlobalSearchTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GlobalSearchTextBox(Properties properties){
GlobalSearchTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_GlobalSearchTextBox(){
return GlobalSearchTextBox.getAttribute("value");
}

public void assertText_GlobalSearchTextBox(String expectedValue){
Assert.assertEquals(expectedValue, GlobalSearchTextBox.getText());
}

public boolean verifyText_GlobalSearchTextBox(String expectedValue){
if(GlobalSearchTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GlobalSearchTextBox(String attributeName, String expectedValue){
if(GlobalSearchTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GlobalSearchTextBox(WebDriver driver, Properties properties){
if (getElement_GlobalSearchTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Modules.PAGE, "GlobalSearchTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GlobalSearchTextBox(driver, properties)==null) return null;
}
GlobalSearchTextBox.isDisplayed();
return GlobalSearchTextBox;
}

public WebElement verifyEnabled_GlobalSearchTextBox(Properties properties) throws Exception {
try{
GlobalSearchTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GlobalSearchTextBox.isEnabled()) {
throw new Exception("GlobalSearchTextBox is not Enabled");
}
return GlobalSearchTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GlobalSearchTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Modules.PAGE, "GlobalSearchTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GlobalSearchTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GlobalSearchTextBox).perform();
GlobalSearchTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton(Properties properties){
SearchButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchButton).click(SearchButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchButton(String attributeName, String expectedValue){
if(SearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchButton(WebDriver driver, Properties properties){
if (getElement_SearchButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Modules.PAGE, "SearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchButton(driver, properties)==null) return null;
}
SearchButton.isDisplayed();
return SearchButton;
}

public WebElement verifyEnabled_SearchButton(Properties properties) throws Exception {
try{
SearchButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchButton.isEnabled()) {
throw new Exception("SearchButton is not Enabled");
}
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Modules.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CloseButton(Properties properties){
CloseButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CloseButton).click(CloseButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CloseButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CloseButton(String attributeName, String expectedValue){
if(CloseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CloseButton(WebDriver driver, Properties properties){
if (getElement_CloseButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Modules.PAGE, "CloseButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CloseButton(driver, properties)==null) return null;
}
CloseButton.isDisplayed();
return CloseButton;
}

public WebElement verifyEnabled_CloseButton(Properties properties) throws Exception {
try{
CloseButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CloseButton.isEnabled()) {
throw new Exception("CloseButton is not Enabled");
}
return CloseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CloseButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Modules.PAGE, "CloseButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "Modules [ContactTracingLabel]";
if (verifyPresent_ContactTracingLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Modules [ModulesButton]";
if (verifyPresent_ModulesButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Modules [InvestigationsLabel]";
if (verifyPresent_InvestigationsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Modules [ClientsLabel]";
if (verifyPresent_ClientsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Modules [TasksLabel]";
if (verifyPresent_TasksLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Modules [OutbreaksLabel]";
if (verifyPresent_OutbreaksLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Modules [ExposuresLabel]";
if (verifyPresent_ExposuresLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Modules [LocationsLabel]";
if (verifyPresent_LocationsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Modules [PHUStageTablesLabel]";
if (verifyPresent_PHUStageTablesLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Modules [ReportsLabel]";
if (verifyPresent_ReportsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Modules [GlobalSearchTextBox]";
if (verifyPresent_GlobalSearchTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Modules [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Modules [CloseButton]";
if (verifyPresent_CloseButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
