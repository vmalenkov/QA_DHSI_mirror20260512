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

public class IMM_Immunizations extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.IMM_Immunizations";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationsLabel")
private WebElement ImmunizationsLabel;
private String defaultvalue_ImmunizationsLabel = "Immunizations";
public String defaultvalue_ImmunizationsLabel (){
return defaultvalue_ImmunizationsLabel;
}


@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ForecastByAgentButton")
private WebElement ForecastByAgentButton;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RefreshForecastButton")
private WebElement RefreshForecastButton;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddOneImmunizationButton")
private WebElement AddOneImmunizationButton;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddNonProviderButton")
private WebElement AddNonProviderButton;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddImmunizationsLabel")
private WebElement AddImmunizationsLabel;
private String defaultvalue_AddImmunizationsLabel = "Add Immunization";
public String defaultvalue_AddImmunizationsLabel (){
return defaultvalue_AddImmunizationsLabel;
}


@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgentButton")
private WebElement AgentButton;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgentLabel")
private WebElement AgentLabel;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateAdministeredTextBox")
private WebElement DateAdministeredTextBox;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TimeAdministeredTextBox")
private WebElement TimeAdministeredTextBox;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConsentButton")
private WebElement ConsentButton;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConsentObtainedLabel")
private WebElement ConsentObtainedLabel;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProviderTextBox")
private WebElement ProviderTextBox;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProviderLabel")
private WebElement ProviderLabel;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNumberButton")
private WebElement LotNumberButton;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNumberLabel")
private WebElement LotNumberLabel;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SiteButton")
private WebElement SiteButton;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SiteLabel")
private WebElement SiteLabel;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RouteButton")
private WebElement RouteButton;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RouteLabel")
private WebElement RouteLabel;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ApplyButton")
private WebElement ApplyButton;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectRadioButton")
private WebElement SelectRadioButton;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationsSavedLabel")
private WebElement ImmunizationsSavedLabel;
private String defaultvalue_ImmunizationsSavedLabel = "The Client Immunization Profile was successfully updated.";
public String defaultvalue_ImmunizationsSavedLabel (){
return defaultvalue_ImmunizationsSavedLabel;
}


@SearchWith (inPage = IMM_Immunizations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CloseAddImmButton")
private WebElement CloseAddImmButton;

public void click_ImmunizationsLabel(Properties properties){
ImmunizationsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationsLabel).click(ImmunizationsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationsLabel(){
return ImmunizationsLabel.getText();
}

public void assertText_ImmunizationsLabel(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationsLabel.getText());
}

public boolean verifyText_ImmunizationsLabel(String expectedValue){
if(ImmunizationsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationsLabel(String attributeName, String expectedValue){
if(ImmunizationsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationsLabel(WebDriver driver, Properties properties){
if (getElement_ImmunizationsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "ImmunizationsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizationsLabel(driver, properties)==null) return null;
}
ImmunizationsLabel.isDisplayed();
return ImmunizationsLabel;
}

public WebElement verifyEnabled_ImmunizationsLabel(Properties properties) throws Exception {
try{
ImmunizationsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizationsLabel.isEnabled()) {
throw new Exception("ImmunizationsLabel is not Enabled");
}
return ImmunizationsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "ImmunizationsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationsLabel).perform();
ImmunizationsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ForecastByAgentButton(Properties properties){
ForecastByAgentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ForecastByAgentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ForecastByAgentButton).click(ForecastByAgentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ForecastByAgentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ForecastByAgentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ForecastByAgentButton(String attributeName, String expectedValue){
if(ForecastByAgentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ForecastByAgentButton(WebDriver driver, Properties properties){
if (getElement_ForecastByAgentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "ForecastByAgentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ForecastByAgentButton(driver, properties)==null) return null;
}
ForecastByAgentButton.isDisplayed();
return ForecastByAgentButton;
}

public WebElement verifyEnabled_ForecastByAgentButton(Properties properties) throws Exception {
try{
ForecastByAgentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ForecastByAgentButton.isEnabled()) {
throw new Exception("ForecastByAgentButton is not Enabled");
}
return ForecastByAgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ForecastByAgentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "ForecastByAgentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RefreshForecastButton(Properties properties){
RefreshForecastButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RefreshForecastButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RefreshForecastButton).click(RefreshForecastButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RefreshForecastButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RefreshForecastButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RefreshForecastButton(String attributeName, String expectedValue){
if(RefreshForecastButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RefreshForecastButton(WebDriver driver, Properties properties){
if (getElement_RefreshForecastButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "RefreshForecastButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RefreshForecastButton(driver, properties)==null) return null;
}
RefreshForecastButton.isDisplayed();
return RefreshForecastButton;
}

public WebElement verifyEnabled_RefreshForecastButton(Properties properties) throws Exception {
try{
RefreshForecastButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RefreshForecastButton.isEnabled()) {
throw new Exception("RefreshForecastButton is not Enabled");
}
return RefreshForecastButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RefreshForecastButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "RefreshForecastButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddOneImmunizationButton(Properties properties){
AddOneImmunizationButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOneImmunizationButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddOneImmunizationButton).click(AddOneImmunizationButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOneImmunizationButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddOneImmunizationButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddOneImmunizationButton(String attributeName, String expectedValue){
if(AddOneImmunizationButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOneImmunizationButton(WebDriver driver, Properties properties){
if (getElement_AddOneImmunizationButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "AddOneImmunizationButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddOneImmunizationButton(driver, properties)==null) return null;
}
AddOneImmunizationButton.isDisplayed();
return AddOneImmunizationButton;
}

public WebElement verifyEnabled_AddOneImmunizationButton(Properties properties) throws Exception {
try{
AddOneImmunizationButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddOneImmunizationButton.isEnabled()) {
throw new Exception("AddOneImmunizationButton is not Enabled");
}
return AddOneImmunizationButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOneImmunizationButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "AddOneImmunizationButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddNonProviderButton(Properties properties){
AddNonProviderButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddNonProviderButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddNonProviderButton).click(AddNonProviderButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddNonProviderButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddNonProviderButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddNonProviderButton(String attributeName, String expectedValue){
if(AddNonProviderButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddNonProviderButton(WebDriver driver, Properties properties){
if (getElement_AddNonProviderButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "AddNonProviderButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddNonProviderButton(driver, properties)==null) return null;
}
AddNonProviderButton.isDisplayed();
return AddNonProviderButton;
}

public WebElement verifyEnabled_AddNonProviderButton(Properties properties) throws Exception {
try{
AddNonProviderButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddNonProviderButton.isEnabled()) {
throw new Exception("AddNonProviderButton is not Enabled");
}
return AddNonProviderButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddNonProviderButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "AddNonProviderButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddImmunizationsLabel(Properties properties){
AddImmunizationsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddImmunizationsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddImmunizationsLabel).click(AddImmunizationsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddImmunizationsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddImmunizationsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddImmunizationsLabel(){
return AddImmunizationsLabel.getText();
}

public void assertText_AddImmunizationsLabel(String expectedValue){
Assert.assertEquals(expectedValue, AddImmunizationsLabel.getText());
}

public boolean verifyText_AddImmunizationsLabel(String expectedValue){
if(AddImmunizationsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddImmunizationsLabel(String attributeName, String expectedValue){
if(AddImmunizationsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddImmunizationsLabel(WebDriver driver, Properties properties){
if (getElement_AddImmunizationsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "AddImmunizationsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddImmunizationsLabel(driver, properties)==null) return null;
}
AddImmunizationsLabel.isDisplayed();
return AddImmunizationsLabel;
}

public WebElement verifyEnabled_AddImmunizationsLabel(Properties properties) throws Exception {
try{
AddImmunizationsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddImmunizationsLabel.isEnabled()) {
throw new Exception("AddImmunizationsLabel is not Enabled");
}
return AddImmunizationsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddImmunizationsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "AddImmunizationsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddImmunizationsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddImmunizationsLabel).perform();
AddImmunizationsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentButton(Properties properties){
AgentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentButton).click(AgentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AgentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AgentButton(String attributeName, String expectedValue){
if(AgentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgentButton(WebDriver driver, Properties properties){
if (getElement_AgentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "AgentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AgentButton(driver, properties)==null) return null;
}
AgentButton.isDisplayed();
return AgentButton;
}

public WebElement verifyEnabled_AgentButton(Properties properties) throws Exception {
try{
AgentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AgentButton.isEnabled()) {
throw new Exception("AgentButton is not Enabled");
}
return AgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "AgentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AgentLabel(Properties properties){
AgentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentLabel).click(AgentLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AgentLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AgentLabel(){
return AgentLabel.getText();
}

public void assertText_AgentLabel(String expectedValue){
Assert.assertEquals(expectedValue, AgentLabel.getText());
}

public boolean verifyText_AgentLabel(String expectedValue){
if(AgentLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AgentLabel(String attributeName, String expectedValue){
if(AgentLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgentLabel(WebDriver driver, Properties properties){
if (getElement_AgentLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "AgentLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AgentLabel(driver, properties)==null) return null;
}
AgentLabel.isDisplayed();
return AgentLabel;
}

public WebElement verifyEnabled_AgentLabel(Properties properties) throws Exception {
try{
AgentLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AgentLabel.isEnabled()) {
throw new Exception("AgentLabel is not Enabled");
}
return AgentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgentLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "AgentLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AgentLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentLabel).perform();
AgentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DateAdministeredTextBox(String expectedValue, long millis) throws Exception {
DateAdministeredTextBox.clear();
if(expectedValue.trim().length()>0){
DateAdministeredTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateAdministeredTextBox(Properties properties){
DateAdministeredTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateAdministeredTextBox(Properties properties){
DateAdministeredTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateAdministeredTextBox(){
return DateAdministeredTextBox.getAttribute("value");
}

public void assertText_DateAdministeredTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateAdministeredTextBox.getText());
}

public boolean verifyText_DateAdministeredTextBox(String expectedValue){
if(DateAdministeredTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateAdministeredTextBox(String attributeName, String expectedValue){
if(DateAdministeredTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateAdministeredTextBox(WebDriver driver, Properties properties){
if (getElement_DateAdministeredTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "DateAdministeredTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateAdministeredTextBox(driver, properties)==null) return null;
}
DateAdministeredTextBox.isDisplayed();
return DateAdministeredTextBox;
}

public WebElement verifyEnabled_DateAdministeredTextBox(Properties properties) throws Exception {
try{
DateAdministeredTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateAdministeredTextBox.isEnabled()) {
throw new Exception("DateAdministeredTextBox is not Enabled");
}
return DateAdministeredTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateAdministeredTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "DateAdministeredTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateAdministeredTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateAdministeredTextBox).perform();
DateAdministeredTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_TimeAdministeredTextBox(String expectedValue, long millis) throws Exception {
TimeAdministeredTextBox.clear();
if(expectedValue.trim().length()>0){
TimeAdministeredTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_TimeAdministeredTextBox(Properties properties){
TimeAdministeredTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TimeAdministeredTextBox(Properties properties){
TimeAdministeredTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TimeAdministeredTextBox(){
return TimeAdministeredTextBox.getAttribute("value");
}

public void assertText_TimeAdministeredTextBox(String expectedValue){
Assert.assertEquals(expectedValue, TimeAdministeredTextBox.getText());
}

public boolean verifyText_TimeAdministeredTextBox(String expectedValue){
if(TimeAdministeredTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TimeAdministeredTextBox(String attributeName, String expectedValue){
if(TimeAdministeredTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TimeAdministeredTextBox(WebDriver driver, Properties properties){
if (getElement_TimeAdministeredTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "TimeAdministeredTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TimeAdministeredTextBox(driver, properties)==null) return null;
}
TimeAdministeredTextBox.isDisplayed();
return TimeAdministeredTextBox;
}

public WebElement verifyEnabled_TimeAdministeredTextBox(Properties properties) throws Exception {
try{
TimeAdministeredTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TimeAdministeredTextBox.isEnabled()) {
throw new Exception("TimeAdministeredTextBox is not Enabled");
}
return TimeAdministeredTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TimeAdministeredTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "TimeAdministeredTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TimeAdministeredTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TimeAdministeredTextBox).perform();
TimeAdministeredTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConsentButton(Properties properties){
ConsentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConsentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConsentButton).click(ConsentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConsentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConsentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ConsentButton(String attributeName, String expectedValue){
if(ConsentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConsentButton(WebDriver driver, Properties properties){
if (getElement_ConsentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "ConsentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ConsentButton(driver, properties)==null) return null;
}
ConsentButton.isDisplayed();
return ConsentButton;
}

public WebElement verifyEnabled_ConsentButton(Properties properties) throws Exception {
try{
ConsentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ConsentButton.isEnabled()) {
throw new Exception("ConsentButton is not Enabled");
}
return ConsentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConsentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "ConsentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ConsentObtainedLabel(Properties properties){
ConsentObtainedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConsentObtainedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConsentObtainedLabel).click(ConsentObtainedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConsentObtainedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConsentObtainedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ConsentObtainedLabel(){
return ConsentObtainedLabel.getText();
}

public void assertText_ConsentObtainedLabel(String expectedValue){
Assert.assertEquals(expectedValue, ConsentObtainedLabel.getText());
}

public boolean verifyText_ConsentObtainedLabel(String expectedValue){
if(ConsentObtainedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ConsentObtainedLabel(String attributeName, String expectedValue){
if(ConsentObtainedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConsentObtainedLabel(WebDriver driver, Properties properties){
if (getElement_ConsentObtainedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "ConsentObtainedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ConsentObtainedLabel(driver, properties)==null) return null;
}
ConsentObtainedLabel.isDisplayed();
return ConsentObtainedLabel;
}

public WebElement verifyEnabled_ConsentObtainedLabel(Properties properties) throws Exception {
try{
ConsentObtainedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ConsentObtainedLabel.isEnabled()) {
throw new Exception("ConsentObtainedLabel is not Enabled");
}
return ConsentObtainedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConsentObtainedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "ConsentObtainedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ConsentObtainedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConsentObtainedLabel).perform();
ConsentObtainedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ProviderTextBox(String expectedValue, long millis) throws Exception {
ProviderTextBox.clear();
if(expectedValue.trim().length()>0){
ProviderTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProviderTextBox(Properties properties){
ProviderTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProviderTextBox(Properties properties){
ProviderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProviderTextBox(){
return ProviderTextBox.getAttribute("value");
}

public void assertText_ProviderTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProviderTextBox.getText());
}

public boolean verifyText_ProviderTextBox(String expectedValue){
if(ProviderTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProviderTextBox(String attributeName, String expectedValue){
if(ProviderTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProviderTextBox(WebDriver driver, Properties properties){
if (getElement_ProviderTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "ProviderTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProviderTextBox(driver, properties)==null) return null;
}
ProviderTextBox.isDisplayed();
return ProviderTextBox;
}

public WebElement verifyEnabled_ProviderTextBox(Properties properties) throws Exception {
try{
ProviderTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProviderTextBox.isEnabled()) {
throw new Exception("ProviderTextBox is not Enabled");
}
return ProviderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProviderTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "ProviderTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProviderTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProviderTextBox).perform();
ProviderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProviderLabel(Properties properties){
ProviderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProviderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProviderLabel).click(ProviderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProviderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProviderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProviderLabel(){
return ProviderLabel.getText();
}

public void assertText_ProviderLabel(String expectedValue){
Assert.assertEquals(expectedValue, ProviderLabel.getText());
}

public boolean verifyText_ProviderLabel(String expectedValue){
if(ProviderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProviderLabel(String attributeName, String expectedValue){
if(ProviderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProviderLabel(WebDriver driver, Properties properties){
if (getElement_ProviderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "ProviderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProviderLabel(driver, properties)==null) return null;
}
ProviderLabel.isDisplayed();
return ProviderLabel;
}

public WebElement verifyEnabled_ProviderLabel(Properties properties) throws Exception {
try{
ProviderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProviderLabel.isEnabled()) {
throw new Exception("ProviderLabel is not Enabled");
}
return ProviderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProviderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "ProviderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProviderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProviderLabel).perform();
ProviderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberButton(Properties properties){
LotNumberButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberButton).click(LotNumberButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LotNumberButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LotNumberButton(String attributeName, String expectedValue){
if(LotNumberButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotNumberButton(WebDriver driver, Properties properties){
if (getElement_LotNumberButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "LotNumberButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LotNumberButton(driver, properties)==null) return null;
}
LotNumberButton.isDisplayed();
return LotNumberButton;
}

public WebElement verifyEnabled_LotNumberButton(Properties properties) throws Exception {
try{
LotNumberButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LotNumberButton.isEnabled()) {
throw new Exception("LotNumberButton is not Enabled");
}
return LotNumberButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotNumberButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "LotNumberButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_LotNumberLabel(Properties properties){
LotNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberLabel).click(LotNumberLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LotNumberLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LotNumberLabel(){
return LotNumberLabel.getText();
}

public void assertText_LotNumberLabel(String expectedValue){
Assert.assertEquals(expectedValue, LotNumberLabel.getText());
}

public boolean verifyText_LotNumberLabel(String expectedValue){
if(LotNumberLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LotNumberLabel(String attributeName, String expectedValue){
if(LotNumberLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotNumberLabel(WebDriver driver, Properties properties){
if (getElement_LotNumberLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "LotNumberLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LotNumberLabel(driver, properties)==null) return null;
}
LotNumberLabel.isDisplayed();
return LotNumberLabel;
}

public WebElement verifyEnabled_LotNumberLabel(Properties properties) throws Exception {
try{
LotNumberLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LotNumberLabel.isEnabled()) {
throw new Exception("LotNumberLabel is not Enabled");
}
return LotNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotNumberLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "LotNumberLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LotNumberLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberLabel).perform();
LotNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SiteButton(Properties properties){
SiteButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SiteButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SiteButton).click(SiteButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SiteButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SiteButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SiteButton(String attributeName, String expectedValue){
if(SiteButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SiteButton(WebDriver driver, Properties properties){
if (getElement_SiteButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "SiteButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SiteButton(driver, properties)==null) return null;
}
SiteButton.isDisplayed();
return SiteButton;
}

public WebElement verifyEnabled_SiteButton(Properties properties) throws Exception {
try{
SiteButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SiteButton.isEnabled()) {
throw new Exception("SiteButton is not Enabled");
}
return SiteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SiteButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "SiteButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SiteLabel(Properties properties){
SiteLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SiteLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SiteLabel).click(SiteLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SiteLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SiteLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SiteLabel(){
return SiteLabel.getText();
}

public void assertText_SiteLabel(String expectedValue){
Assert.assertEquals(expectedValue, SiteLabel.getText());
}

public boolean verifyText_SiteLabel(String expectedValue){
if(SiteLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SiteLabel(String attributeName, String expectedValue){
if(SiteLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SiteLabel(WebDriver driver, Properties properties){
if (getElement_SiteLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "SiteLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SiteLabel(driver, properties)==null) return null;
}
SiteLabel.isDisplayed();
return SiteLabel;
}

public WebElement verifyEnabled_SiteLabel(Properties properties) throws Exception {
try{
SiteLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SiteLabel.isEnabled()) {
throw new Exception("SiteLabel is not Enabled");
}
return SiteLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SiteLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "SiteLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SiteLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SiteLabel).perform();
SiteLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RouteButton(Properties properties){
RouteButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RouteButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RouteButton).click(RouteButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RouteButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RouteButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RouteButton(String attributeName, String expectedValue){
if(RouteButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RouteButton(WebDriver driver, Properties properties){
if (getElement_RouteButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "RouteButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RouteButton(driver, properties)==null) return null;
}
RouteButton.isDisplayed();
return RouteButton;
}

public WebElement verifyEnabled_RouteButton(Properties properties) throws Exception {
try{
RouteButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RouteButton.isEnabled()) {
throw new Exception("RouteButton is not Enabled");
}
return RouteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RouteButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "RouteButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RouteLabel(Properties properties){
RouteLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RouteLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RouteLabel).click(RouteLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RouteLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RouteLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RouteLabel(){
return RouteLabel.getText();
}

public void assertText_RouteLabel(String expectedValue){
Assert.assertEquals(expectedValue, RouteLabel.getText());
}

public boolean verifyText_RouteLabel(String expectedValue){
if(RouteLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RouteLabel(String attributeName, String expectedValue){
if(RouteLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RouteLabel(WebDriver driver, Properties properties){
if (getElement_RouteLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "RouteLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RouteLabel(driver, properties)==null) return null;
}
RouteLabel.isDisplayed();
return RouteLabel;
}

public WebElement verifyEnabled_RouteLabel(Properties properties) throws Exception {
try{
RouteLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RouteLabel.isEnabled()) {
throw new Exception("RouteLabel is not Enabled");
}
return RouteLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RouteLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "RouteLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RouteLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RouteLabel).perform();
RouteLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton(Properties properties){
ApplyButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ApplyButton).click(ApplyButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplyButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyButton(String attributeName, String expectedValue){
if(ApplyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyButton(WebDriver driver, Properties properties){
if (getElement_ApplyButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "ApplyButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ApplyButton(driver, properties)==null) return null;
}
ApplyButton.isDisplayed();
return ApplyButton;
}

public WebElement verifyEnabled_ApplyButton(Properties properties) throws Exception {
try{
ApplyButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ApplyButton.isEnabled()) {
throw new Exception("ApplyButton is not Enabled");
}
return ApplyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApplyButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "ApplyButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SelectRadioButton(String attributeName, String expectedValue){
if(SelectRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectRadioButton(WebDriver driver, Properties properties){
if (getElement_SelectRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "SelectRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectRadioButton(driver, properties)==null) return null;
}
SelectRadioButton.isDisplayed();
return SelectRadioButton;
}

public WebElement verifyEnabled_SelectRadioButton(Properties properties) throws Exception {
try{
SelectRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectRadioButton.isEnabled()) {
throw new Exception("SelectRadioButton is not Enabled");
}
return SelectRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "SelectRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectRadioButton(Properties properties){
if(!SelectRadioButton.isSelected()){
SelectRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectRadioButton(){
return SelectRadioButton.isSelected();
}

public void click_SaveButton(Properties properties){
SaveButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveButton).click(SaveButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveButton(String attributeName, String expectedValue){
if(SaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveButton(WebDriver driver, Properties properties){
if (getElement_SaveButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "SaveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveButton(driver, properties)==null) return null;
}
SaveButton.isDisplayed();
return SaveButton;
}

public WebElement verifyEnabled_SaveButton(Properties properties) throws Exception {
try{
SaveButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveButton.isEnabled()) {
throw new Exception("SaveButton is not Enabled");
}
return SaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ImmunizationsSavedLabel(Properties properties){
ImmunizationsSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationsSavedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationsSavedLabel).click(ImmunizationsSavedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationsSavedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationsSavedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationsSavedLabel(){
return ImmunizationsSavedLabel.getText();
}

public void assertText_ImmunizationsSavedLabel(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationsSavedLabel.getText());
}

public boolean verifyText_ImmunizationsSavedLabel(String expectedValue){
if(ImmunizationsSavedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationsSavedLabel(String attributeName, String expectedValue){
if(ImmunizationsSavedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationsSavedLabel(WebDriver driver, Properties properties){
if (getElement_ImmunizationsSavedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "ImmunizationsSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizationsSavedLabel(driver, properties)==null) return null;
}
ImmunizationsSavedLabel.isDisplayed();
return ImmunizationsSavedLabel;
}

public WebElement verifyEnabled_ImmunizationsSavedLabel(Properties properties) throws Exception {
try{
ImmunizationsSavedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizationsSavedLabel.isEnabled()) {
throw new Exception("ImmunizationsSavedLabel is not Enabled");
}
return ImmunizationsSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationsSavedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "ImmunizationsSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationsSavedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationsSavedLabel).perform();
ImmunizationsSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseAddImmButton(Properties properties){
CloseAddImmButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseAddImmButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CloseAddImmButton).click(CloseAddImmButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseAddImmButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CloseAddImmButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CloseAddImmButton(String attributeName, String expectedValue){
if(CloseAddImmButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CloseAddImmButton(WebDriver driver, Properties properties){
if (getElement_CloseAddImmButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Immunizations.PAGE, "CloseAddImmButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CloseAddImmButton(driver, properties)==null) return null;
}
CloseAddImmButton.isDisplayed();
return CloseAddImmButton;
}

public WebElement verifyEnabled_CloseAddImmButton(Properties properties) throws Exception {
try{
CloseAddImmButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CloseAddImmButton.isEnabled()) {
throw new Exception("CloseAddImmButton is not Enabled");
}
return CloseAddImmButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CloseAddImmButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Immunizations.PAGE, "CloseAddImmButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "IMM_Immunizations [ImmunizationsLabel]";
if (verifyPresent_ImmunizationsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [ForecastByAgentButton]";
if (verifyPresent_ForecastByAgentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [RefreshForecastButton]";
if (verifyPresent_RefreshForecastButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [AddOneImmunizationButton]";
if (verifyPresent_AddOneImmunizationButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [AddNonProviderButton]";
if (verifyPresent_AddNonProviderButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [AddImmunizationsLabel]";
if (verifyPresent_AddImmunizationsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [AgentButton]";
if (verifyPresent_AgentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [AgentLabel]";
if (verifyPresent_AgentLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [DateAdministeredTextBox]";
if (verifyPresent_DateAdministeredTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [TimeAdministeredTextBox]";
if (verifyPresent_TimeAdministeredTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [ConsentButton]";
if (verifyPresent_ConsentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [ConsentObtainedLabel]";
if (verifyPresent_ConsentObtainedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [ProviderTextBox]";
if (verifyPresent_ProviderTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [ProviderLabel]";
if (verifyPresent_ProviderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [LotNumberButton]";
if (verifyPresent_LotNumberButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [LotNumberLabel]";
if (verifyPresent_LotNumberLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [SiteButton]";
if (verifyPresent_SiteButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [SiteLabel]";
if (verifyPresent_SiteLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [RouteButton]";
if (verifyPresent_RouteButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [RouteLabel]";
if (verifyPresent_RouteLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [ApplyButton]";
if (verifyPresent_ApplyButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [SelectRadioButton]";
if (verifyPresent_SelectRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [ImmunizationsSavedLabel]";
if (verifyPresent_ImmunizationsSavedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [CloseAddImmButton]";
if (verifyPresent_CloseAddImmButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
