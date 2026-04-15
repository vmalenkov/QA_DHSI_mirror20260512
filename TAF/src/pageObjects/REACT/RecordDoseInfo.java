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

public class RecordDoseInfo extends  pageObjects.BasePage {

public static final String PAGE = "REACT.RecordDoseInfo";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_REACTIMM.json";

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgentLabel")
private WebElement AgentLabel;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TradeNameLabel")
private WebElement TradeNameLabel;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNumberLabel")
private WebElement LotNumberLabel;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateOfAdministrationLabel")
private WebElement DateOfAdministrationLabel;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateOfAdministrationTimeLabel")
private WebElement DateOfAdministrationTimeLabel;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RouteTextBox")
private WebElement RouteTextBox;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RouteButton")
private WebElement RouteButton;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RouteList")
private WebElement RouteList;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SiteTextBox")
private WebElement SiteTextBox;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SiteButton")
private WebElement SiteButton;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SiteList")
private WebElement SiteList;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReasonForImmunizationTextBox")
private WebElement ReasonForImmunizationTextBox;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReasonForImmunizationButton")
private WebElement ReasonForImmunizationButton;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReasonForImmunizationList")
private WebElement ReasonForImmunizationList;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProviderTextBox")
private WebElement ProviderTextBox;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProviderButton")
private WebElement ProviderButton;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProviderList")
private WebElement ProviderList;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SDLTextBox")
private WebElement SDLTextBox;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SDLButton")
private WebElement SDLButton;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SDLList")
private WebElement SDLList;

@SearchWith (inPage = RecordDoseInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SkipButton")
private WebElement SkipButton;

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
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "AgentLabel");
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
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "AgentLabel");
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
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "TradeNameLabel");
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
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "TradeNameLabel");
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
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "LotNumberLabel");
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
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "LotNumberLabel");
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

public void click_DateOfAdministrationLabel(Properties properties){
DateOfAdministrationLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateOfAdministrationLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateOfAdministrationLabel).click(DateOfAdministrationLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateOfAdministrationLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DateOfAdministrationLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateOfAdministrationLabel(){
return DateOfAdministrationLabel.getText();
}

public void assertText_DateOfAdministrationLabel(String expectedValue){
Assert.assertEquals(expectedValue, DateOfAdministrationLabel.getText());
}

public boolean verifyText_DateOfAdministrationLabel(String expectedValue){
if(DateOfAdministrationLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateOfAdministrationLabel(String attributeName, String expectedValue){
if(DateOfAdministrationLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateOfAdministrationLabel(WebDriver driver, Properties properties){
if (getElement_DateOfAdministrationLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "DateOfAdministrationLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateOfAdministrationLabel(driver, properties)==null) return null;
}
DateOfAdministrationLabel.isDisplayed();
return DateOfAdministrationLabel;
}

public WebElement verifyEnabled_DateOfAdministrationLabel(Properties properties) throws Exception {
try{
DateOfAdministrationLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateOfAdministrationLabel.isEnabled()) {
throw new Exception("DateOfAdministrationLabel is not Enabled");
}
return DateOfAdministrationLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateOfAdministrationLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "DateOfAdministrationLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateOfAdministrationLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateOfAdministrationLabel).perform();
DateOfAdministrationLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateOfAdministrationTimeLabel(Properties properties){
DateOfAdministrationTimeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateOfAdministrationTimeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateOfAdministrationTimeLabel).click(DateOfAdministrationTimeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateOfAdministrationTimeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DateOfAdministrationTimeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateOfAdministrationTimeLabel(){
return DateOfAdministrationTimeLabel.getText();
}

public void assertText_DateOfAdministrationTimeLabel(String expectedValue){
Assert.assertEquals(expectedValue, DateOfAdministrationTimeLabel.getText());
}

public boolean verifyText_DateOfAdministrationTimeLabel(String expectedValue){
if(DateOfAdministrationTimeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateOfAdministrationTimeLabel(String attributeName, String expectedValue){
if(DateOfAdministrationTimeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateOfAdministrationTimeLabel(WebDriver driver, Properties properties){
if (getElement_DateOfAdministrationTimeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "DateOfAdministrationTimeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateOfAdministrationTimeLabel(driver, properties)==null) return null;
}
DateOfAdministrationTimeLabel.isDisplayed();
return DateOfAdministrationTimeLabel;
}

public WebElement verifyEnabled_DateOfAdministrationTimeLabel(Properties properties) throws Exception {
try{
DateOfAdministrationTimeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateOfAdministrationTimeLabel.isEnabled()) {
throw new Exception("DateOfAdministrationTimeLabel is not Enabled");
}
return DateOfAdministrationTimeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateOfAdministrationTimeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "DateOfAdministrationTimeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateOfAdministrationTimeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateOfAdministrationTimeLabel).perform();
DateOfAdministrationTimeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RouteTextBox(String expectedValue, long millis) throws Exception {
RouteTextBox.clear();
if(expectedValue.trim().length()>0){
RouteTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RouteTextBox(Properties properties){
RouteTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RouteTextBox(Properties properties){
RouteTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RouteTextBox(){
return RouteTextBox.getAttribute("value");
}

public void assertText_RouteTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RouteTextBox.getText());
}

public boolean verifyText_RouteTextBox(String expectedValue){
if(RouteTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RouteTextBox(String attributeName, String expectedValue){
if(RouteTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RouteTextBox(WebDriver driver, Properties properties){
if (getElement_RouteTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "RouteTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RouteTextBox(driver, properties)==null) return null;
}
RouteTextBox.isDisplayed();
return RouteTextBox;
}

public WebElement verifyEnabled_RouteTextBox(Properties properties) throws Exception {
try{
RouteTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RouteTextBox.isEnabled()) {
throw new Exception("RouteTextBox is not Enabled");
}
return RouteTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RouteTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "RouteTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RouteTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RouteTextBox).perform();
RouteTextBox.click();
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
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "RouteButton");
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
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "RouteButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RouteList(String attributeName, String expectedValue){
if(RouteList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RouteList(WebDriver driver, Properties properties){
if (getElement_RouteList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "RouteList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RouteList(driver, properties)==null) return null;
}
RouteList.isDisplayed();
return RouteList;
}

public WebElement verifyEnabled_RouteList(Properties properties) throws Exception {
try{
RouteList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RouteList.isEnabled()) {
throw new Exception("RouteList is not Enabled");
}
return RouteList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RouteList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "RouteList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RouteList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RouteList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RouteList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RouteList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SiteTextBox(String expectedValue, long millis) throws Exception {
SiteTextBox.clear();
if(expectedValue.trim().length()>0){
SiteTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SiteTextBox(Properties properties){
SiteTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SiteTextBox(Properties properties){
SiteTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SiteTextBox(){
return SiteTextBox.getAttribute("value");
}

public void assertText_SiteTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SiteTextBox.getText());
}

public boolean verifyText_SiteTextBox(String expectedValue){
if(SiteTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SiteTextBox(String attributeName, String expectedValue){
if(SiteTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SiteTextBox(WebDriver driver, Properties properties){
if (getElement_SiteTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "SiteTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SiteTextBox(driver, properties)==null) return null;
}
SiteTextBox.isDisplayed();
return SiteTextBox;
}

public WebElement verifyEnabled_SiteTextBox(Properties properties) throws Exception {
try{
SiteTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SiteTextBox.isEnabled()) {
throw new Exception("SiteTextBox is not Enabled");
}
return SiteTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SiteTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "SiteTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SiteTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SiteTextBox).perform();
SiteTextBox.click();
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
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "SiteButton");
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
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "SiteButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SiteList(String attributeName, String expectedValue){
if(SiteList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SiteList(WebDriver driver, Properties properties){
if (getElement_SiteList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "SiteList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SiteList(driver, properties)==null) return null;
}
SiteList.isDisplayed();
return SiteList;
}

public WebElement verifyEnabled_SiteList(Properties properties) throws Exception {
try{
SiteList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SiteList.isEnabled()) {
throw new Exception("SiteList is not Enabled");
}
return SiteList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SiteList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "SiteList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SiteList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = SiteList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_SiteList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = SiteList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ReasonForImmunizationTextBox(String expectedValue, long millis) throws Exception {
ReasonForImmunizationTextBox.clear();
if(expectedValue.trim().length()>0){
ReasonForImmunizationTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReasonForImmunizationTextBox(Properties properties){
ReasonForImmunizationTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonForImmunizationTextBox(Properties properties){
ReasonForImmunizationTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReasonForImmunizationTextBox(){
return ReasonForImmunizationTextBox.getAttribute("value");
}

public void assertText_ReasonForImmunizationTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReasonForImmunizationTextBox.getText());
}

public boolean verifyText_ReasonForImmunizationTextBox(String expectedValue){
if(ReasonForImmunizationTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReasonForImmunizationTextBox(String attributeName, String expectedValue){
if(ReasonForImmunizationTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReasonForImmunizationTextBox(WebDriver driver, Properties properties){
if (getElement_ReasonForImmunizationTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "ReasonForImmunizationTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReasonForImmunizationTextBox(driver, properties)==null) return null;
}
ReasonForImmunizationTextBox.isDisplayed();
return ReasonForImmunizationTextBox;
}

public WebElement verifyEnabled_ReasonForImmunizationTextBox(Properties properties) throws Exception {
try{
ReasonForImmunizationTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReasonForImmunizationTextBox.isEnabled()) {
throw new Exception("ReasonForImmunizationTextBox is not Enabled");
}
return ReasonForImmunizationTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReasonForImmunizationTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "ReasonForImmunizationTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReasonForImmunizationTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReasonForImmunizationTextBox).perform();
ReasonForImmunizationTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonForImmunizationButton(Properties properties){
ReasonForImmunizationButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonForImmunizationButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReasonForImmunizationButton).click(ReasonForImmunizationButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonForImmunizationButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReasonForImmunizationButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReasonForImmunizationButton(String attributeName, String expectedValue){
if(ReasonForImmunizationButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReasonForImmunizationButton(WebDriver driver, Properties properties){
if (getElement_ReasonForImmunizationButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "ReasonForImmunizationButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReasonForImmunizationButton(driver, properties)==null) return null;
}
ReasonForImmunizationButton.isDisplayed();
return ReasonForImmunizationButton;
}

public WebElement verifyEnabled_ReasonForImmunizationButton(Properties properties) throws Exception {
try{
ReasonForImmunizationButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReasonForImmunizationButton.isEnabled()) {
throw new Exception("ReasonForImmunizationButton is not Enabled");
}
return ReasonForImmunizationButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReasonForImmunizationButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "ReasonForImmunizationButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_ReasonForImmunizationList(String attributeName, String expectedValue){
if(ReasonForImmunizationList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReasonForImmunizationList(WebDriver driver, Properties properties){
if (getElement_ReasonForImmunizationList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "ReasonForImmunizationList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReasonForImmunizationList(driver, properties)==null) return null;
}
ReasonForImmunizationList.isDisplayed();
return ReasonForImmunizationList;
}

public WebElement verifyEnabled_ReasonForImmunizationList(Properties properties) throws Exception {
try{
ReasonForImmunizationList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReasonForImmunizationList.isEnabled()) {
throw new Exception("ReasonForImmunizationList is not Enabled");
}
return ReasonForImmunizationList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReasonForImmunizationList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "ReasonForImmunizationList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReasonForImmunizationList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = ReasonForImmunizationList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_ReasonForImmunizationList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = ReasonForImmunizationList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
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
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "ProviderTextBox");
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
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "ProviderTextBox");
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

public void click_ProviderButton(Properties properties){
ProviderButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProviderButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProviderButton).click(ProviderButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProviderButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProviderButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProviderButton(String attributeName, String expectedValue){
if(ProviderButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProviderButton(WebDriver driver, Properties properties){
if (getElement_ProviderButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "ProviderButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProviderButton(driver, properties)==null) return null;
}
ProviderButton.isDisplayed();
return ProviderButton;
}

public WebElement verifyEnabled_ProviderButton(Properties properties) throws Exception {
try{
ProviderButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProviderButton.isEnabled()) {
throw new Exception("ProviderButton is not Enabled");
}
return ProviderButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProviderButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "ProviderButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_ProviderList(String attributeName, String expectedValue){
if(ProviderList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProviderList(WebDriver driver, Properties properties){
if (getElement_ProviderList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "ProviderList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProviderList(driver, properties)==null) return null;
}
ProviderList.isDisplayed();
return ProviderList;
}

public WebElement verifyEnabled_ProviderList(Properties properties) throws Exception {
try{
ProviderList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProviderList.isEnabled()) {
throw new Exception("ProviderList is not Enabled");
}
return ProviderList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProviderList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "ProviderList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ProviderList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = ProviderList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_ProviderList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = ProviderList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SDLTextBox(String expectedValue, long millis) throws Exception {
SDLTextBox.clear();
if(expectedValue.trim().length()>0){
SDLTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SDLTextBox(Properties properties){
SDLTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SDLTextBox(Properties properties){
SDLTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SDLTextBox(){
return SDLTextBox.getAttribute("value");
}

public void assertText_SDLTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SDLTextBox.getText());
}

public boolean verifyText_SDLTextBox(String expectedValue){
if(SDLTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SDLTextBox(String attributeName, String expectedValue){
if(SDLTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SDLTextBox(WebDriver driver, Properties properties){
if (getElement_SDLTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "SDLTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SDLTextBox(driver, properties)==null) return null;
}
SDLTextBox.isDisplayed();
return SDLTextBox;
}

public WebElement verifyEnabled_SDLTextBox(Properties properties) throws Exception {
try{
SDLTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SDLTextBox.isEnabled()) {
throw new Exception("SDLTextBox is not Enabled");
}
return SDLTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SDLTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "SDLTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SDLTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SDLTextBox).perform();
SDLTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SDLButton(Properties properties){
SDLButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SDLButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SDLButton).click(SDLButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SDLButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SDLButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SDLButton(String attributeName, String expectedValue){
if(SDLButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SDLButton(WebDriver driver, Properties properties){
if (getElement_SDLButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "SDLButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SDLButton(driver, properties)==null) return null;
}
SDLButton.isDisplayed();
return SDLButton;
}

public WebElement verifyEnabled_SDLButton(Properties properties) throws Exception {
try{
SDLButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SDLButton.isEnabled()) {
throw new Exception("SDLButton is not Enabled");
}
return SDLButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SDLButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "SDLButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SDLList(String attributeName, String expectedValue){
if(SDLList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SDLList(WebDriver driver, Properties properties){
if (getElement_SDLList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "SDLList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SDLList(driver, properties)==null) return null;
}
SDLList.isDisplayed();
return SDLList;
}

public WebElement verifyEnabled_SDLList(Properties properties) throws Exception {
try{
SDLList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SDLList.isEnabled()) {
throw new Exception("SDLList is not Enabled");
}
return SDLList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SDLList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "SDLList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SDLList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = SDLList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_SDLList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = SDLList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SkipButton(Properties properties){
SkipButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SkipButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SkipButton).click(SkipButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SkipButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SkipButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SkipButton(String attributeName, String expectedValue){
if(SkipButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SkipButton(WebDriver driver, Properties properties){
if (getElement_SkipButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(RecordDoseInfo.PAGE, "SkipButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SkipButton(driver, properties)==null) return null;
}
SkipButton.isDisplayed();
return SkipButton;
}

public WebElement verifyEnabled_SkipButton(Properties properties) throws Exception {
try{
SkipButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SkipButton.isEnabled()) {
throw new Exception("SkipButton is not Enabled");
}
return SkipButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SkipButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, RecordDoseInfo.PAGE, "SkipButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "RecordDoseInfo [AgentLabel]";
if (verifyPresent_AgentLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "RecordDoseInfo [TradeNameLabel]";
if (verifyPresent_TradeNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "RecordDoseInfo [LotNumberLabel]";
if (verifyPresent_LotNumberLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "RecordDoseInfo [DateOfAdministrationLabel]";
if (verifyPresent_DateOfAdministrationLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "RecordDoseInfo [DateOfAdministrationTimeLabel]";
if (verifyPresent_DateOfAdministrationTimeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "RecordDoseInfo [RouteTextBox]";
if (verifyPresent_RouteTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "RecordDoseInfo [RouteButton]";
if (verifyPresent_RouteButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "RecordDoseInfo [SiteTextBox]";
if (verifyPresent_SiteTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "RecordDoseInfo [SiteButton]";
if (verifyPresent_SiteButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "RecordDoseInfo [ReasonForImmunizationTextBox]";
if (verifyPresent_ReasonForImmunizationTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "RecordDoseInfo [ReasonForImmunizationButton]";
if (verifyPresent_ReasonForImmunizationButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "RecordDoseInfo [ProviderTextBox]";
if (verifyPresent_ProviderTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "RecordDoseInfo [ProviderButton]";
if (verifyPresent_ProviderButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "RecordDoseInfo [SDLTextBox]";
if (verifyPresent_SDLTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "RecordDoseInfo [SDLButton]";
if (verifyPresent_SDLButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "RecordDoseInfo [SkipButton]";
if (verifyPresent_SkipButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
