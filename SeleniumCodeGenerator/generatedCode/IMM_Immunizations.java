package pageObjects.Panorama;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import utility.Properties;
public class IMM_Immunizations extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='layout-toolbar-title']")
private WebElement ImmunizationsLabel;
private String defaultvalue_ImmunizationsLabel = "Immunizations";
public String defaultvalue_ImmunizationsLabel (){
return defaultvalue_ImmunizationsLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:forecastByAgent_Panel_toggler']/span")
private WebElement ForecastByAgentButton;

@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:j_id_3_904:forecastByAgent_RefreshButton:commandButtonId']")
private WebElement RefreshForecastButton;

@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:immsDetails_dataTable:menuButtonSingle:commandMenuButtonId']")
private WebElement AddOneImmunizationButton;

@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:immsDetails_dataTable:menuButtonSingle:immsDetailsFactoryAddButton2:btnAdd']")
private WebElement AddNonProviderButton;

@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:immsDetails_dataTable:immsDetails_Factory:factoryToolbarTop']/div[1]/span/div")
private WebElement AddImmunizationsLabel;
private String defaultvalue_AddImmunizationsLabel = "Add Immunization";
public String defaultvalue_AddImmunizationsLabel (){
return defaultvalue_AddImmunizationsLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:immsDetails_dataTable:immsDetails_Factory:immsDetailssection_recordImms_agentiterm:selectOneMenu']/div[3]/span")
private WebElement AgentButton;

@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:immsDetails_dataTable:immsDetails_Factory:immsDetailssection_recordImms_agentiterm:selectOneMenu_10']")
private WebElement AgentLabel;

@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:immsDetails_dataTable:immsDetails_Factory:immsDetailssection_dateAdministedDate:dateInput_input']")
private WebElement DateAdministeredTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:immsDetails_dataTable:immsDetails_Factory:immsDetailssection_dateAdministedDate:timeInput:timeInput']")
private WebElement TimeAdministeredTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:immsDetails_dataTable:immsDetails_Factory:immsDetailssection_consentReadinessReasonSelect:iTermSelectOneMenu']/div[3]/span")
private WebElement ConsentButton;

@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:immsDetails_dataTable:immsDetails_Factory:immsDetailssection_consentReadinessReasonSelect:iTermSelectOneMenu_1']")
private WebElement ConsentObtainedLabel;

@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:immsDetails_dataTable:immsDetails_Factory:immsDetailssection_providerFinder:providerAutoComplete:autoComplete_input']")
private WebElement ProviderTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:immsDetails_dataTable:immsDetails_Factory:immsDetailssection_providerFinder:providerAutoComplete:autoComplete_panel']/ul/li/span[2]")
private WebElement ProviderLabel;

@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:immsDetails_dataTable:immsDetails_Factory:addimmsdetails_vaccDetailssection1_LotInfo:lotNumberSelect:selectOneMenu']/div[3]/span")
private WebElement LotNumberButton;

@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:immsDetails_dataTable:immsDetails_Factory:addimmsdetails_vaccDetailssection1_LotInfo:lotNumberSelect:selectOneMenu_2']")
private WebElement LotNumberLabel;

@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:immsDetails_dataTable:immsDetails_Factory:addimmsdetails_vaccDetailssection1createImms_siteSelOne:iTermSelectOneMenu']/div[3]/span")
private WebElement SiteButton;

@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:immsDetails_dataTable:immsDetails_Factory:addimmsdetails_vaccDetailssection1createImms_siteSelOne:iTermSelectOneMenu_3']")
private WebElement SiteLabel;

@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:immsDetails_dataTable:immsDetails_Factory:addimmsdetails_vaccDetailssection1createImms_routeSelOne:iTermSelectOneMenu']/div[3]/span")
private WebElement RouteButton;

@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:immsDetails_dataTable:immsDetails_Factory:addimmsdetails_vaccDetailssection1createImms_routeSelOne:iTermSelectOneMenu_2']")
private WebElement RouteLabel;

@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:immsDetails_dataTable:immsDetails_Factory:Bottom_btnApplyAdd']")
private WebElement ApplyButton;

@FindBy(how=How.XPATH, using=".//*[@id='recordImmsForm:immsDetails_dataTable:dataTable_data']/tr[1]/td[1]/div/div[2]/span")
private WebElement SelectRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='actionMenuSave:commandButtonId']")
private WebElement SaveButton;

@FindBy(how=How.XPATH, using=".//*[@id='infoMessage_container']/div/div/div[2]/span")
private WebElement ImmunizationsSavedLabel;
private String defaultvalue_ImmunizationsSavedLabel = "The Client Immunization Profile was successfully updated.";
public String defaultvalue_ImmunizationsSavedLabel (){
return defaultvalue_ImmunizationsSavedLabel;
}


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
try{
ImmunizationsLabel.isDisplayed();
return ImmunizationsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ForecastByAgentButton.isDisplayed();
return ForecastByAgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
RefreshForecastButton.isDisplayed();
return RefreshForecastButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AddOneImmunizationButton.isDisplayed();
return AddOneImmunizationButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AddNonProviderButton.isDisplayed();
return AddNonProviderButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AddImmunizationsLabel.isDisplayed();
return AddImmunizationsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AgentButton.isDisplayed();
return AgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AgentLabel.isDisplayed();
return AgentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
DateAdministeredTextBox.isDisplayed();
return DateAdministeredTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
TimeAdministeredTextBox.isDisplayed();
return TimeAdministeredTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ConsentButton.isDisplayed();
return ConsentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ConsentObtainedLabel.isDisplayed();
return ConsentObtainedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ProviderTextBox.isDisplayed();
return ProviderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ProviderLabel.isDisplayed();
return ProviderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
LotNumberButton.isDisplayed();
return LotNumberButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
LotNumberLabel.isDisplayed();
return LotNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SiteButton.isDisplayed();
return SiteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SiteLabel.isDisplayed();
return SiteLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
RouteButton.isDisplayed();
return RouteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
RouteLabel.isDisplayed();
return RouteLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ApplyButton.isDisplayed();
return ApplyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SelectRadioButton.isDisplayed();
return SelectRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SaveButton.isDisplayed();
return SaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ImmunizationsSavedLabel.isDisplayed();
return ImmunizationsSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationsSavedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationsSavedLabel).perform();
ImmunizationsSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
