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

public class RecordConsent extends  pageObjects.BasePage {

public static final String PAGE = "REACT.RecordConsent";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_REACTIMM.json";

@SearchWith (inPage = RecordConsent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgentLabel")
private WebElement AgentLabel;

@SearchWith (inPage = RecordConsent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TradeNameLabel")
private WebElement TradeNameLabel;

@SearchWith (inPage = RecordConsent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNumberLabel")
private WebElement LotNumberLabel;

@SearchWith (inPage = RecordConsent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GrantConsentForServiceRadioButton")
private WebElement GrantConsentForServiceRadioButton;

@SearchWith (inPage = RecordConsent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RefuseConsentForServiceRadioButton")
private WebElement RefuseConsentForServiceRadioButton;

@SearchWith (inPage = RecordConsent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SkipAgentRadioButton")
private WebElement SkipAgentRadioButton;

@SearchWith (inPage = RecordConsent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GivenByClientRadioButton")
private WebElement GivenByClientRadioButton;

@SearchWith (inPage = RecordConsent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GivenByOtherRelationRadioButton")
private WebElement GivenByOtherRelationRadioButton;

@SearchWith (inPage = RecordConsent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GrantConsentToAllAgentsButton")
private WebElement GrantConsentToAllAgentsButton;

@SearchWith (inPage = RecordConsent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgentCountLabel")
private WebElement AgentCountLabel;

@SearchWith (inPage = RecordConsent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConsentAlreadyGrantedLabel")
private WebElement ConsentAlreadyGrantedLabel;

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
ObjectRepository.updateRepository(RecordConsent.PAGE, "AgentLabel");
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
return waitForObject(driver, properties, RecordConsent.PAGE, "AgentLabel");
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

public void click_TradeNameLabel(Properties properties){
TradeNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TradeNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TradeNameLabel).click(TradeNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TradeNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TradeNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TradeNameLabel(){
return TradeNameLabel.getText();
}

public void assertText_TradeNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, TradeNameLabel.getText());
}

public boolean verifyText_TradeNameLabel(String expectedValue){
if(TradeNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TradeNameLabel(String attributeName, String expectedValue){
if(TradeNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TradeNameLabel(WebDriver driver, Properties properties){
if (getElement_TradeNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordConsent.PAGE, "TradeNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TradeNameLabel(driver, properties)==null) return null;
}
TradeNameLabel.isDisplayed();
return TradeNameLabel;
}

public WebElement verifyEnabled_TradeNameLabel(Properties properties) throws Exception {
try{
TradeNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TradeNameLabel.isEnabled()) {
throw new Exception("TradeNameLabel is not Enabled");
}
return TradeNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TradeNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordConsent.PAGE, "TradeNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TradeNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TradeNameLabel).perform();
TradeNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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
ObjectRepository.updateRepository(RecordConsent.PAGE, "LotNumberLabel");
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
return waitForObject(driver, properties, RecordConsent.PAGE, "LotNumberLabel");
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

public boolean verifyAttribute_GrantConsentForServiceRadioButton(String attributeName, String expectedValue){
if(GrantConsentForServiceRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GrantConsentForServiceRadioButton(WebDriver driver, Properties properties){
if (getElement_GrantConsentForServiceRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordConsent.PAGE, "GrantConsentForServiceRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GrantConsentForServiceRadioButton(driver, properties)==null) return null;
}
GrantConsentForServiceRadioButton.isDisplayed();
return GrantConsentForServiceRadioButton;
}

public WebElement verifyEnabled_GrantConsentForServiceRadioButton(Properties properties) throws Exception {
try{
GrantConsentForServiceRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GrantConsentForServiceRadioButton.isEnabled()) {
throw new Exception("GrantConsentForServiceRadioButton is not Enabled");
}
return GrantConsentForServiceRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GrantConsentForServiceRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordConsent.PAGE, "GrantConsentForServiceRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GrantConsentForServiceRadioButton(Properties properties){
if(!GrantConsentForServiceRadioButton.isSelected()){
GrantConsentForServiceRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_GrantConsentForServiceRadioButton(){
return GrantConsentForServiceRadioButton.isSelected();
}

public boolean verifyAttribute_RefuseConsentForServiceRadioButton(String attributeName, String expectedValue){
if(RefuseConsentForServiceRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RefuseConsentForServiceRadioButton(WebDriver driver, Properties properties){
if (getElement_RefuseConsentForServiceRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordConsent.PAGE, "RefuseConsentForServiceRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RefuseConsentForServiceRadioButton(driver, properties)==null) return null;
}
RefuseConsentForServiceRadioButton.isDisplayed();
return RefuseConsentForServiceRadioButton;
}

public WebElement verifyEnabled_RefuseConsentForServiceRadioButton(Properties properties) throws Exception {
try{
RefuseConsentForServiceRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RefuseConsentForServiceRadioButton.isEnabled()) {
throw new Exception("RefuseConsentForServiceRadioButton is not Enabled");
}
return RefuseConsentForServiceRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RefuseConsentForServiceRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordConsent.PAGE, "RefuseConsentForServiceRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RefuseConsentForServiceRadioButton(Properties properties){
if(!RefuseConsentForServiceRadioButton.isSelected()){
RefuseConsentForServiceRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RefuseConsentForServiceRadioButton(){
return RefuseConsentForServiceRadioButton.isSelected();
}

public boolean verifyAttribute_SkipAgentRadioButton(String attributeName, String expectedValue){
if(SkipAgentRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SkipAgentRadioButton(WebDriver driver, Properties properties){
if (getElement_SkipAgentRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordConsent.PAGE, "SkipAgentRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SkipAgentRadioButton(driver, properties)==null) return null;
}
SkipAgentRadioButton.isDisplayed();
return SkipAgentRadioButton;
}

public WebElement verifyEnabled_SkipAgentRadioButton(Properties properties) throws Exception {
try{
SkipAgentRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SkipAgentRadioButton.isEnabled()) {
throw new Exception("SkipAgentRadioButton is not Enabled");
}
return SkipAgentRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SkipAgentRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordConsent.PAGE, "SkipAgentRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SkipAgentRadioButton(Properties properties){
if(!SkipAgentRadioButton.isSelected()){
SkipAgentRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SkipAgentRadioButton(){
return SkipAgentRadioButton.isSelected();
}

public boolean verifyAttribute_GivenByClientRadioButton(String attributeName, String expectedValue){
if(GivenByClientRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GivenByClientRadioButton(WebDriver driver, Properties properties){
if (getElement_GivenByClientRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordConsent.PAGE, "GivenByClientRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GivenByClientRadioButton(driver, properties)==null) return null;
}
GivenByClientRadioButton.isDisplayed();
return GivenByClientRadioButton;
}

public WebElement verifyEnabled_GivenByClientRadioButton(Properties properties) throws Exception {
try{
GivenByClientRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GivenByClientRadioButton.isEnabled()) {
throw new Exception("GivenByClientRadioButton is not Enabled");
}
return GivenByClientRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GivenByClientRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordConsent.PAGE, "GivenByClientRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GivenByClientRadioButton(Properties properties){
if(!GivenByClientRadioButton.isSelected()){
GivenByClientRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_GivenByClientRadioButton(){
return GivenByClientRadioButton.isSelected();
}

public boolean verifyAttribute_GivenByOtherRelationRadioButton(String attributeName, String expectedValue){
if(GivenByOtherRelationRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GivenByOtherRelationRadioButton(WebDriver driver, Properties properties){
if (getElement_GivenByOtherRelationRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordConsent.PAGE, "GivenByOtherRelationRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GivenByOtherRelationRadioButton(driver, properties)==null) return null;
}
GivenByOtherRelationRadioButton.isDisplayed();
return GivenByOtherRelationRadioButton;
}

public WebElement verifyEnabled_GivenByOtherRelationRadioButton(Properties properties) throws Exception {
try{
GivenByOtherRelationRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GivenByOtherRelationRadioButton.isEnabled()) {
throw new Exception("GivenByOtherRelationRadioButton is not Enabled");
}
return GivenByOtherRelationRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GivenByOtherRelationRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordConsent.PAGE, "GivenByOtherRelationRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GivenByOtherRelationRadioButton(Properties properties){
if(!GivenByOtherRelationRadioButton.isSelected()){
GivenByOtherRelationRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_GivenByOtherRelationRadioButton(){
return GivenByOtherRelationRadioButton.isSelected();
}

public void click_GrantConsentToAllAgentsButton(Properties properties){
GrantConsentToAllAgentsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GrantConsentToAllAgentsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GrantConsentToAllAgentsButton).click(GrantConsentToAllAgentsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GrantConsentToAllAgentsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GrantConsentToAllAgentsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GrantConsentToAllAgentsButton(String attributeName, String expectedValue){
if(GrantConsentToAllAgentsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GrantConsentToAllAgentsButton(WebDriver driver, Properties properties){
if (getElement_GrantConsentToAllAgentsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordConsent.PAGE, "GrantConsentToAllAgentsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GrantConsentToAllAgentsButton(driver, properties)==null) return null;
}
GrantConsentToAllAgentsButton.isDisplayed();
return GrantConsentToAllAgentsButton;
}

public WebElement verifyEnabled_GrantConsentToAllAgentsButton(Properties properties) throws Exception {
try{
GrantConsentToAllAgentsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GrantConsentToAllAgentsButton.isEnabled()) {
throw new Exception("GrantConsentToAllAgentsButton is not Enabled");
}
return GrantConsentToAllAgentsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GrantConsentToAllAgentsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordConsent.PAGE, "GrantConsentToAllAgentsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AgentCountLabel(Properties properties){
AgentCountLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentCountLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentCountLabel).click(AgentCountLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentCountLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AgentCountLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AgentCountLabel(){
return AgentCountLabel.getText();
}

public void assertText_AgentCountLabel(String expectedValue){
Assert.assertEquals(expectedValue, AgentCountLabel.getText());
}

public boolean verifyText_AgentCountLabel(String expectedValue){
if(AgentCountLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AgentCountLabel(String attributeName, String expectedValue){
if(AgentCountLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgentCountLabel(WebDriver driver, Properties properties){
if (getElement_AgentCountLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordConsent.PAGE, "AgentCountLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AgentCountLabel(driver, properties)==null) return null;
}
AgentCountLabel.isDisplayed();
return AgentCountLabel;
}

public WebElement verifyEnabled_AgentCountLabel(Properties properties) throws Exception {
try{
AgentCountLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AgentCountLabel.isEnabled()) {
throw new Exception("AgentCountLabel is not Enabled");
}
return AgentCountLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgentCountLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordConsent.PAGE, "AgentCountLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AgentCountLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentCountLabel).perform();
AgentCountLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConsentAlreadyGrantedLabel(Properties properties){
ConsentAlreadyGrantedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConsentAlreadyGrantedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConsentAlreadyGrantedLabel).click(ConsentAlreadyGrantedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConsentAlreadyGrantedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConsentAlreadyGrantedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ConsentAlreadyGrantedLabel(){
return ConsentAlreadyGrantedLabel.getText();
}

public void assertText_ConsentAlreadyGrantedLabel(String expectedValue){
Assert.assertEquals(expectedValue, ConsentAlreadyGrantedLabel.getText());
}

public boolean verifyText_ConsentAlreadyGrantedLabel(String expectedValue){
if(ConsentAlreadyGrantedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ConsentAlreadyGrantedLabel(String attributeName, String expectedValue){
if(ConsentAlreadyGrantedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConsentAlreadyGrantedLabel(WebDriver driver, Properties properties){
if (getElement_ConsentAlreadyGrantedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordConsent.PAGE, "ConsentAlreadyGrantedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ConsentAlreadyGrantedLabel(driver, properties)==null) return null;
}
ConsentAlreadyGrantedLabel.isDisplayed();
return ConsentAlreadyGrantedLabel;
}

public WebElement verifyEnabled_ConsentAlreadyGrantedLabel(Properties properties) throws Exception {
try{
ConsentAlreadyGrantedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ConsentAlreadyGrantedLabel.isEnabled()) {
throw new Exception("ConsentAlreadyGrantedLabel is not Enabled");
}
return ConsentAlreadyGrantedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConsentAlreadyGrantedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordConsent.PAGE, "ConsentAlreadyGrantedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ConsentAlreadyGrantedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConsentAlreadyGrantedLabel).perform();
ConsentAlreadyGrantedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "RecordConsent [AgentLabel]";
if (verifyPresent_AgentLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "RecordConsent [TradeNameLabel]";
if (verifyPresent_TradeNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "RecordConsent [LotNumberLabel]";
if (verifyPresent_LotNumberLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "RecordConsent [AgentCountLabel]";
if (verifyPresent_AgentCountLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
