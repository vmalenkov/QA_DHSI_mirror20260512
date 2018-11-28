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

public void click_ImmunizationsLabel(){
ImmunizationsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationsLabel).click(ImmunizationsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ImmunizationsLabel(){
if (getElement_ImmunizationsLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ImmunizationsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ImmunizationsLabel()==null) return null;
}
ImmunizationsLabel.isDisplayed();
return ImmunizationsLabel;
}

public WebElement verifyEnabled_ImmunizationsLabel() throws Exception {
try{
ImmunizationsLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ImmunizationsLabel.isEnabled()) {
throw new Exception("ImmunizationsLabel is not Enabled");
}
return ImmunizationsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationsLabel(){
try{
return waitForObject(this.PAGE, "ImmunizationsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationsLabel).perform();
ImmunizationsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ForecastByAgentButton(){
ForecastByAgentButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ForecastByAgentButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ForecastByAgentButton).click(ForecastByAgentButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ForecastByAgentButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ForecastByAgentButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ForecastByAgentButton(String attributeName, String expectedValue){
if(ForecastByAgentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ForecastByAgentButton(){
if (getElement_ForecastByAgentButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ForecastByAgentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ForecastByAgentButton()==null) return null;
}
ForecastByAgentButton.isDisplayed();
return ForecastByAgentButton;
}

public WebElement verifyEnabled_ForecastByAgentButton() throws Exception {
try{
ForecastByAgentButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ForecastByAgentButton.isEnabled()) {
throw new Exception("ForecastByAgentButton is not Enabled");
}
return ForecastByAgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ForecastByAgentButton(){
try{
return waitForObject(this.PAGE, "ForecastByAgentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RefreshForecastButton(){
RefreshForecastButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RefreshForecastButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RefreshForecastButton).click(RefreshForecastButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RefreshForecastButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RefreshForecastButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RefreshForecastButton(String attributeName, String expectedValue){
if(RefreshForecastButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RefreshForecastButton(){
if (getElement_RefreshForecastButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RefreshForecastButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RefreshForecastButton()==null) return null;
}
RefreshForecastButton.isDisplayed();
return RefreshForecastButton;
}

public WebElement verifyEnabled_RefreshForecastButton() throws Exception {
try{
RefreshForecastButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RefreshForecastButton.isEnabled()) {
throw new Exception("RefreshForecastButton is not Enabled");
}
return RefreshForecastButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RefreshForecastButton(){
try{
return waitForObject(this.PAGE, "RefreshForecastButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddOneImmunizationButton(){
AddOneImmunizationButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddOneImmunizationButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddOneImmunizationButton).click(AddOneImmunizationButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddOneImmunizationButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddOneImmunizationButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddOneImmunizationButton(String attributeName, String expectedValue){
if(AddOneImmunizationButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOneImmunizationButton(){
if (getElement_AddOneImmunizationButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AddOneImmunizationButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AddOneImmunizationButton()==null) return null;
}
AddOneImmunizationButton.isDisplayed();
return AddOneImmunizationButton;
}

public WebElement verifyEnabled_AddOneImmunizationButton() throws Exception {
try{
AddOneImmunizationButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AddOneImmunizationButton.isEnabled()) {
throw new Exception("AddOneImmunizationButton is not Enabled");
}
return AddOneImmunizationButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOneImmunizationButton(){
try{
return waitForObject(this.PAGE, "AddOneImmunizationButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddNonProviderButton(){
AddNonProviderButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddNonProviderButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddNonProviderButton).click(AddNonProviderButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddNonProviderButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddNonProviderButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddNonProviderButton(String attributeName, String expectedValue){
if(AddNonProviderButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddNonProviderButton(){
if (getElement_AddNonProviderButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AddNonProviderButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AddNonProviderButton()==null) return null;
}
AddNonProviderButton.isDisplayed();
return AddNonProviderButton;
}

public WebElement verifyEnabled_AddNonProviderButton() throws Exception {
try{
AddNonProviderButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AddNonProviderButton.isEnabled()) {
throw new Exception("AddNonProviderButton is not Enabled");
}
return AddNonProviderButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddNonProviderButton(){
try{
return waitForObject(this.PAGE, "AddNonProviderButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddImmunizationsLabel(){
AddImmunizationsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddImmunizationsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddImmunizationsLabel).click(AddImmunizationsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddImmunizationsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddImmunizationsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_AddImmunizationsLabel(){
if (getElement_AddImmunizationsLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AddImmunizationsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AddImmunizationsLabel()==null) return null;
}
AddImmunizationsLabel.isDisplayed();
return AddImmunizationsLabel;
}

public WebElement verifyEnabled_AddImmunizationsLabel() throws Exception {
try{
AddImmunizationsLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AddImmunizationsLabel.isEnabled()) {
throw new Exception("AddImmunizationsLabel is not Enabled");
}
return AddImmunizationsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddImmunizationsLabel(){
try{
return waitForObject(this.PAGE, "AddImmunizationsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddImmunizationsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddImmunizationsLabel).perform();
AddImmunizationsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AgentButton(){
AgentButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AgentButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AgentButton).click(AgentButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AgentButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AgentButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AgentButton(String attributeName, String expectedValue){
if(AgentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgentButton(){
if (getElement_AgentButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AgentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AgentButton()==null) return null;
}
AgentButton.isDisplayed();
return AgentButton;
}

public WebElement verifyEnabled_AgentButton() throws Exception {
try{
AgentButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AgentButton.isEnabled()) {
throw new Exception("AgentButton is not Enabled");
}
return AgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgentButton(){
try{
return waitForObject(this.PAGE, "AgentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AgentLabel(){
AgentLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AgentLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AgentLabel).click(AgentLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AgentLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AgentLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_AgentLabel(){
if (getElement_AgentLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AgentLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AgentLabel()==null) return null;
}
AgentLabel.isDisplayed();
return AgentLabel;
}

public WebElement verifyEnabled_AgentLabel() throws Exception {
try{
AgentLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AgentLabel.isEnabled()) {
throw new Exception("AgentLabel is not Enabled");
}
return AgentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgentLabel(){
try{
return waitForObject(this.PAGE, "AgentLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AgentLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AgentLabel).perform();
AgentLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DateAdministeredTextBox(String expectedValue, long millis) throws Exception {
DateAdministeredTextBox.clear();
if(expectedValue.trim().length()>0){
DateAdministeredTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateAdministeredTextBox(){
DateAdministeredTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DateAdministeredTextBox(){
DateAdministeredTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DateAdministeredTextBox(){
if (getElement_DateAdministeredTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DateAdministeredTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DateAdministeredTextBox()==null) return null;
}
DateAdministeredTextBox.isDisplayed();
return DateAdministeredTextBox;
}

public WebElement verifyEnabled_DateAdministeredTextBox() throws Exception {
try{
DateAdministeredTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DateAdministeredTextBox.isEnabled()) {
throw new Exception("DateAdministeredTextBox is not Enabled");
}
return DateAdministeredTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateAdministeredTextBox(){
try{
return waitForObject(this.PAGE, "DateAdministeredTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateAdministeredTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DateAdministeredTextBox).perform();
DateAdministeredTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_TimeAdministeredTextBox(String expectedValue, long millis) throws Exception {
TimeAdministeredTextBox.clear();
if(expectedValue.trim().length()>0){
TimeAdministeredTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_TimeAdministeredTextBox(){
TimeAdministeredTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TimeAdministeredTextBox(){
TimeAdministeredTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_TimeAdministeredTextBox(){
if (getElement_TimeAdministeredTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "TimeAdministeredTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_TimeAdministeredTextBox()==null) return null;
}
TimeAdministeredTextBox.isDisplayed();
return TimeAdministeredTextBox;
}

public WebElement verifyEnabled_TimeAdministeredTextBox() throws Exception {
try{
TimeAdministeredTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!TimeAdministeredTextBox.isEnabled()) {
throw new Exception("TimeAdministeredTextBox is not Enabled");
}
return TimeAdministeredTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TimeAdministeredTextBox(){
try{
return waitForObject(this.PAGE, "TimeAdministeredTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TimeAdministeredTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(TimeAdministeredTextBox).perform();
TimeAdministeredTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConsentButton(){
ConsentButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConsentButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ConsentButton).click(ConsentButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConsentButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConsentButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ConsentButton(String attributeName, String expectedValue){
if(ConsentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConsentButton(){
if (getElement_ConsentButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ConsentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ConsentButton()==null) return null;
}
ConsentButton.isDisplayed();
return ConsentButton;
}

public WebElement verifyEnabled_ConsentButton() throws Exception {
try{
ConsentButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ConsentButton.isEnabled()) {
throw new Exception("ConsentButton is not Enabled");
}
return ConsentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConsentButton(){
try{
return waitForObject(this.PAGE, "ConsentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ConsentObtainedLabel(){
ConsentObtainedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConsentObtainedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ConsentObtainedLabel).click(ConsentObtainedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConsentObtainedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConsentObtainedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ConsentObtainedLabel(){
if (getElement_ConsentObtainedLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ConsentObtainedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ConsentObtainedLabel()==null) return null;
}
ConsentObtainedLabel.isDisplayed();
return ConsentObtainedLabel;
}

public WebElement verifyEnabled_ConsentObtainedLabel() throws Exception {
try{
ConsentObtainedLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ConsentObtainedLabel.isEnabled()) {
throw new Exception("ConsentObtainedLabel is not Enabled");
}
return ConsentObtainedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConsentObtainedLabel(){
try{
return waitForObject(this.PAGE, "ConsentObtainedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ConsentObtainedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ConsentObtainedLabel).perform();
ConsentObtainedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ProviderTextBox(String expectedValue, long millis) throws Exception {
ProviderTextBox.clear();
if(expectedValue.trim().length()>0){
ProviderTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProviderTextBox(){
ProviderTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProviderTextBox(){
ProviderTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ProviderTextBox(){
if (getElement_ProviderTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProviderTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProviderTextBox()==null) return null;
}
ProviderTextBox.isDisplayed();
return ProviderTextBox;
}

public WebElement verifyEnabled_ProviderTextBox() throws Exception {
try{
ProviderTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProviderTextBox.isEnabled()) {
throw new Exception("ProviderTextBox is not Enabled");
}
return ProviderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProviderTextBox(){
try{
return waitForObject(this.PAGE, "ProviderTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProviderTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProviderTextBox).perform();
ProviderTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProviderLabel(){
ProviderLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProviderLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProviderLabel).click(ProviderLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProviderLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProviderLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ProviderLabel(){
if (getElement_ProviderLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProviderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProviderLabel()==null) return null;
}
ProviderLabel.isDisplayed();
return ProviderLabel;
}

public WebElement verifyEnabled_ProviderLabel() throws Exception {
try{
ProviderLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProviderLabel.isEnabled()) {
throw new Exception("ProviderLabel is not Enabled");
}
return ProviderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProviderLabel(){
try{
return waitForObject(this.PAGE, "ProviderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProviderLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProviderLabel).perform();
ProviderLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberButton(){
LotNumberButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberButton).click(LotNumberButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LotNumberButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LotNumberButton(String attributeName, String expectedValue){
if(LotNumberButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotNumberButton(){
if (getElement_LotNumberButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "LotNumberButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_LotNumberButton()==null) return null;
}
LotNumberButton.isDisplayed();
return LotNumberButton;
}

public WebElement verifyEnabled_LotNumberButton() throws Exception {
try{
LotNumberButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LotNumberButton.isEnabled()) {
throw new Exception("LotNumberButton is not Enabled");
}
return LotNumberButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotNumberButton(){
try{
return waitForObject(this.PAGE, "LotNumberButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_LotNumberLabel(){
LotNumberLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberLabel).click(LotNumberLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LotNumberLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_LotNumberLabel(){
if (getElement_LotNumberLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "LotNumberLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_LotNumberLabel()==null) return null;
}
LotNumberLabel.isDisplayed();
return LotNumberLabel;
}

public WebElement verifyEnabled_LotNumberLabel() throws Exception {
try{
LotNumberLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LotNumberLabel.isEnabled()) {
throw new Exception("LotNumberLabel is not Enabled");
}
return LotNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotNumberLabel(){
try{
return waitForObject(this.PAGE, "LotNumberLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LotNumberLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberLabel).perform();
LotNumberLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SiteButton(){
SiteButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SiteButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SiteButton).click(SiteButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SiteButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SiteButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SiteButton(String attributeName, String expectedValue){
if(SiteButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SiteButton(){
if (getElement_SiteButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SiteButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SiteButton()==null) return null;
}
SiteButton.isDisplayed();
return SiteButton;
}

public WebElement verifyEnabled_SiteButton() throws Exception {
try{
SiteButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SiteButton.isEnabled()) {
throw new Exception("SiteButton is not Enabled");
}
return SiteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SiteButton(){
try{
return waitForObject(this.PAGE, "SiteButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SiteLabel(){
SiteLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SiteLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SiteLabel).click(SiteLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SiteLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SiteLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SiteLabel(){
if (getElement_SiteLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SiteLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SiteLabel()==null) return null;
}
SiteLabel.isDisplayed();
return SiteLabel;
}

public WebElement verifyEnabled_SiteLabel() throws Exception {
try{
SiteLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SiteLabel.isEnabled()) {
throw new Exception("SiteLabel is not Enabled");
}
return SiteLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SiteLabel(){
try{
return waitForObject(this.PAGE, "SiteLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SiteLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SiteLabel).perform();
SiteLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RouteButton(){
RouteButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RouteButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RouteButton).click(RouteButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RouteButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RouteButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RouteButton(String attributeName, String expectedValue){
if(RouteButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RouteButton(){
if (getElement_RouteButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RouteButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RouteButton()==null) return null;
}
RouteButton.isDisplayed();
return RouteButton;
}

public WebElement verifyEnabled_RouteButton() throws Exception {
try{
RouteButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RouteButton.isEnabled()) {
throw new Exception("RouteButton is not Enabled");
}
return RouteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RouteButton(){
try{
return waitForObject(this.PAGE, "RouteButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RouteLabel(){
RouteLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RouteLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RouteLabel).click(RouteLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RouteLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RouteLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RouteLabel(){
if (getElement_RouteLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RouteLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RouteLabel()==null) return null;
}
RouteLabel.isDisplayed();
return RouteLabel;
}

public WebElement verifyEnabled_RouteLabel() throws Exception {
try{
RouteLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RouteLabel.isEnabled()) {
throw new Exception("RouteLabel is not Enabled");
}
return RouteLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RouteLabel(){
try{
return waitForObject(this.PAGE, "RouteLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RouteLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RouteLabel).perform();
RouteLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton(){
ApplyButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ApplyButton).click(ApplyButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplyButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyButton(String attributeName, String expectedValue){
if(ApplyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyButton(){
if (getElement_ApplyButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ApplyButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ApplyButton()==null) return null;
}
ApplyButton.isDisplayed();
return ApplyButton;
}

public WebElement verifyEnabled_ApplyButton() throws Exception {
try{
ApplyButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ApplyButton.isEnabled()) {
throw new Exception("ApplyButton is not Enabled");
}
return ApplyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApplyButton(){
try{
return waitForObject(this.PAGE, "ApplyButton");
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

public WebElement verifyPresent_SelectRadioButton(){
if (getElement_SelectRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SelectRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SelectRadioButton()==null) return null;
}
SelectRadioButton.isDisplayed();
return SelectRadioButton;
}

public WebElement verifyEnabled_SelectRadioButton() throws Exception {
try{
SelectRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SelectRadioButton.isEnabled()) {
throw new Exception("SelectRadioButton is not Enabled");
}
return SelectRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectRadioButton(){
try{
return waitForObject(this.PAGE, "SelectRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectRadioButton(){
if(!SelectRadioButton.isSelected()){
SelectRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectRadioButton(){
return SelectRadioButton.isSelected();
}

public void click_SaveButton(){
SaveButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveButton).click(SaveButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveButton(String attributeName, String expectedValue){
if(SaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveButton(){
if (getElement_SaveButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SaveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SaveButton()==null) return null;
}
SaveButton.isDisplayed();
return SaveButton;
}

public WebElement verifyEnabled_SaveButton() throws Exception {
try{
SaveButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SaveButton.isEnabled()) {
throw new Exception("SaveButton is not Enabled");
}
return SaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveButton(){
try{
return waitForObject(this.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ImmunizationsSavedLabel(){
ImmunizationsSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationsSavedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationsSavedLabel).click(ImmunizationsSavedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationsSavedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationsSavedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ImmunizationsSavedLabel(){
if (getElement_ImmunizationsSavedLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ImmunizationsSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ImmunizationsSavedLabel()==null) return null;
}
ImmunizationsSavedLabel.isDisplayed();
return ImmunizationsSavedLabel;
}

public WebElement verifyEnabled_ImmunizationsSavedLabel() throws Exception {
try{
ImmunizationsSavedLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ImmunizationsSavedLabel.isEnabled()) {
throw new Exception("ImmunizationsSavedLabel is not Enabled");
}
return ImmunizationsSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationsSavedLabel(){
try{
return waitForObject(this.PAGE, "ImmunizationsSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationsSavedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationsSavedLabel).perform();
ImmunizationsSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseAddImmButton(){
CloseAddImmButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseAddImmButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CloseAddImmButton).click(CloseAddImmButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseAddImmButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CloseAddImmButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CloseAddImmButton(String attributeName, String expectedValue){
if(CloseAddImmButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CloseAddImmButton(){
if (getElement_CloseAddImmButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CloseAddImmButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CloseAddImmButton()==null) return null;
}
CloseAddImmButton.isDisplayed();
return CloseAddImmButton;
}

public WebElement verifyEnabled_CloseAddImmButton() throws Exception {
try{
CloseAddImmButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CloseAddImmButton.isEnabled()) {
throw new Exception("CloseAddImmButton is not Enabled");
}
return CloseAddImmButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CloseAddImmButton(){
try{
return waitForObject(this.PAGE, "CloseAddImmButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "IMM_Immunizations [ImmunizationsLabel]";
if (verifyPresent_ImmunizationsLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [ForecastByAgentButton]";
if (verifyPresent_ForecastByAgentButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [RefreshForecastButton]";
if (verifyPresent_RefreshForecastButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [AddOneImmunizationButton]";
if (verifyPresent_AddOneImmunizationButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [AddNonProviderButton]";
if (verifyPresent_AddNonProviderButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [AddImmunizationsLabel]";
if (verifyPresent_AddImmunizationsLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [AgentButton]";
if (verifyPresent_AgentButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [AgentLabel]";
if (verifyPresent_AgentLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [DateAdministeredTextBox]";
if (verifyPresent_DateAdministeredTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [TimeAdministeredTextBox]";
if (verifyPresent_TimeAdministeredTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [ConsentButton]";
if (verifyPresent_ConsentButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [ConsentObtainedLabel]";
if (verifyPresent_ConsentObtainedLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [ProviderTextBox]";
if (verifyPresent_ProviderTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [ProviderLabel]";
if (verifyPresent_ProviderLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [LotNumberButton]";
if (verifyPresent_LotNumberButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [LotNumberLabel]";
if (verifyPresent_LotNumberLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [SiteButton]";
if (verifyPresent_SiteButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [SiteLabel]";
if (verifyPresent_SiteLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [RouteButton]";
if (verifyPresent_RouteButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [RouteLabel]";
if (verifyPresent_RouteLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [ApplyButton]";
if (verifyPresent_ApplyButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [SelectRadioButton]";
if (verifyPresent_SelectRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [SaveButton]";
if (verifyPresent_SaveButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [ImmunizationsSavedLabel]";
if (verifyPresent_ImmunizationsSavedLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Immunizations [CloseAddImmButton]";
if (verifyPresent_CloseAddImmButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
