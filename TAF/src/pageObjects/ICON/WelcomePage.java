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

public class WelcomePage extends  pageObjects.BasePage {

public static final String PAGE = "ICON.WelcomePage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_icon.json";

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewOrSubmitImmsButton")
private WebElement ViewOrSubmitImmsButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HeaderLabel")
private WebElement HeaderLabel;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PHUHeaderLink")
private WebElement PHUHeaderLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PHUNameFooterLink")
private WebElement PHUNameFooterLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PersonalDeviceButton")
private WebElement PersonalDeviceButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PublicDeviceButton")
private WebElement PublicDeviceButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PHULogoWebElement")
private WebElement PHULogoWebElement;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PHUNameLink")
private WebElement PHUNameLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UseThisSiteLabel")
private WebElement UseThisSiteLabel;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NeedImmsRecordLabel")
private WebElement NeedImmsRecordLabel;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HowToUseLabel")
private WebElement HowToUseLabel;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OntarioImmScheduleLabel")
private WebElement OntarioImmScheduleLabel;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OntarioImmScheduleWebElement")
private WebElement OntarioImmScheduleWebElement;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LanguageSelectLink")
private WebElement LanguageSelectLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationSchoolsPupilActLink")
private WebElement ImmunizationSchoolsPupilActLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ChildCareActLink")
private WebElement ChildCareActLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DownloadPrintableScheduleLink")
private WebElement DownloadPrintableScheduleLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScrollToTopButton")
private WebElement ScrollToTopButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PHUPhoneLink")
private WebElement PHUPhoneLink;

public void click_ViewOrSubmitImmsButton(Properties properties){
ViewOrSubmitImmsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewOrSubmitImmsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ViewOrSubmitImmsButton).click(ViewOrSubmitImmsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewOrSubmitImmsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewOrSubmitImmsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewOrSubmitImmsButton(String attributeName, String expectedValue){
if(ViewOrSubmitImmsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewOrSubmitImmsButton(WebDriver driver, Properties properties){
if (getElement_ViewOrSubmitImmsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "ViewOrSubmitImmsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ViewOrSubmitImmsButton(driver, properties)==null) return null;
}
ViewOrSubmitImmsButton.isDisplayed();
return ViewOrSubmitImmsButton;
}

public WebElement verifyEnabled_ViewOrSubmitImmsButton(Properties properties) throws Exception {
try{
ViewOrSubmitImmsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ViewOrSubmitImmsButton.isEnabled()) {
throw new Exception("ViewOrSubmitImmsButton is not Enabled");
}
return ViewOrSubmitImmsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ViewOrSubmitImmsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "ViewOrSubmitImmsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HeaderLabel(Properties properties){
HeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderLabel).click(HeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HeaderLabel(){
return HeaderLabel.getText();
}

public void assertText_HeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, HeaderLabel.getText());
}

public boolean verifyText_HeaderLabel(String expectedValue){
if(HeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HeaderLabel(String attributeName, String expectedValue){
if(HeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HeaderLabel(WebDriver driver, Properties properties){
if (getElement_HeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "HeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HeaderLabel(driver, properties)==null) return null;
}
HeaderLabel.isDisplayed();
return HeaderLabel;
}

public WebElement verifyEnabled_HeaderLabel(Properties properties) throws Exception {
try{
HeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HeaderLabel.isEnabled()) {
throw new Exception("HeaderLabel is not Enabled");
}
return HeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "HeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderLabel).perform();
HeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PHUHeaderLink(Properties properties){
PHUHeaderLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PHUHeaderLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PHUHeaderLink).click(PHUHeaderLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PHUHeaderLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PHUHeaderLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PHUHeaderLink(){
return PHUHeaderLink.getText();
}

public void assertText_PHUHeaderLink(String expectedValue){
Assert.assertEquals(expectedValue, PHUHeaderLink.getText());
}

public boolean verifyText_PHUHeaderLink(String expectedValue){
if(PHUHeaderLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PHUHeaderLink(String attributeName, String expectedValue){
if(PHUHeaderLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PHUHeaderLink(WebDriver driver, Properties properties){
if (getElement_PHUHeaderLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "PHUHeaderLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PHUHeaderLink(driver, properties)==null) return null;
}
PHUHeaderLink.isDisplayed();
return PHUHeaderLink;
}

public WebElement verifyEnabled_PHUHeaderLink(Properties properties) throws Exception {
try{
PHUHeaderLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PHUHeaderLink.isEnabled()) {
throw new Exception("PHUHeaderLink is not Enabled");
}
return PHUHeaderLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PHUHeaderLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "PHUHeaderLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PHUHeaderLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PHUHeaderLink).perform();
PHUHeaderLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PHUNameFooterLink(Properties properties){
PHUNameFooterLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PHUNameFooterLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PHUNameFooterLink).click(PHUNameFooterLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PHUNameFooterLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PHUNameFooterLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PHUNameFooterLink(){
return PHUNameFooterLink.getText();
}

public void assertText_PHUNameFooterLink(String expectedValue){
Assert.assertEquals(expectedValue, PHUNameFooterLink.getText());
}

public boolean verifyText_PHUNameFooterLink(String expectedValue){
if(PHUNameFooterLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PHUNameFooterLink(String attributeName, String expectedValue){
if(PHUNameFooterLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PHUNameFooterLink(WebDriver driver, Properties properties){
if (getElement_PHUNameFooterLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "PHUNameFooterLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PHUNameFooterLink(driver, properties)==null) return null;
}
PHUNameFooterLink.isDisplayed();
return PHUNameFooterLink;
}

public WebElement verifyEnabled_PHUNameFooterLink(Properties properties) throws Exception {
try{
PHUNameFooterLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PHUNameFooterLink.isEnabled()) {
throw new Exception("PHUNameFooterLink is not Enabled");
}
return PHUNameFooterLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PHUNameFooterLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "PHUNameFooterLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PHUNameFooterLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PHUNameFooterLink).perform();
PHUNameFooterLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PersonalDeviceButton(Properties properties){
PersonalDeviceButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PersonalDeviceButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PersonalDeviceButton).click(PersonalDeviceButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PersonalDeviceButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PersonalDeviceButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PersonalDeviceButton(String attributeName, String expectedValue){
if(PersonalDeviceButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PersonalDeviceButton(WebDriver driver, Properties properties){
if (getElement_PersonalDeviceButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "PersonalDeviceButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PersonalDeviceButton(driver, properties)==null) return null;
}
PersonalDeviceButton.isDisplayed();
return PersonalDeviceButton;
}

public WebElement verifyEnabled_PersonalDeviceButton(Properties properties) throws Exception {
try{
PersonalDeviceButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PersonalDeviceButton.isEnabled()) {
throw new Exception("PersonalDeviceButton is not Enabled");
}
return PersonalDeviceButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PersonalDeviceButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "PersonalDeviceButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PublicDeviceButton(Properties properties){
PublicDeviceButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PublicDeviceButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PublicDeviceButton).click(PublicDeviceButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PublicDeviceButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PublicDeviceButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PublicDeviceButton(String attributeName, String expectedValue){
if(PublicDeviceButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PublicDeviceButton(WebDriver driver, Properties properties){
if (getElement_PublicDeviceButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "PublicDeviceButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PublicDeviceButton(driver, properties)==null) return null;
}
PublicDeviceButton.isDisplayed();
return PublicDeviceButton;
}

public WebElement verifyEnabled_PublicDeviceButton(Properties properties) throws Exception {
try{
PublicDeviceButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PublicDeviceButton.isEnabled()) {
throw new Exception("PublicDeviceButton is not Enabled");
}
return PublicDeviceButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PublicDeviceButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "PublicDeviceButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PHULogoWebElement(Properties properties){
PHULogoWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PHULogoWebElement(){
return PHULogoWebElement.getText();
}

public void assertText_PHULogoWebElement(String expectedValue){
Assert.assertEquals(expectedValue, PHULogoWebElement.getText());
}

public boolean verifyText_PHULogoWebElement(String expectedValue){
if(PHULogoWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PHULogoWebElement(String attributeName, String expectedValue){
if(PHULogoWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PHULogoWebElement(WebDriver driver, Properties properties){
if (getElement_PHULogoWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "PHULogoWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PHULogoWebElement(driver, properties)==null) return null;
}
PHULogoWebElement.isDisplayed();
return PHULogoWebElement;
}

public WebElement verifyEnabled_PHULogoWebElement(Properties properties) throws Exception {
try{
PHULogoWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PHULogoWebElement.isEnabled()) {
throw new Exception("PHULogoWebElement is not Enabled");
}
return PHULogoWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PHULogoWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "PHULogoWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PHUNameLink(Properties properties){
PHUNameLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PHUNameLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PHUNameLink).click(PHUNameLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PHUNameLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PHUNameLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PHUNameLink(){
return PHUNameLink.getText();
}

public void assertText_PHUNameLink(String expectedValue){
Assert.assertEquals(expectedValue, PHUNameLink.getText());
}

public boolean verifyText_PHUNameLink(String expectedValue){
if(PHUNameLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PHUNameLink(String attributeName, String expectedValue){
if(PHUNameLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PHUNameLink(WebDriver driver, Properties properties){
if (getElement_PHUNameLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "PHUNameLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PHUNameLink(driver, properties)==null) return null;
}
PHUNameLink.isDisplayed();
return PHUNameLink;
}

public WebElement verifyEnabled_PHUNameLink(Properties properties) throws Exception {
try{
PHUNameLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PHUNameLink.isEnabled()) {
throw new Exception("PHUNameLink is not Enabled");
}
return PHUNameLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PHUNameLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "PHUNameLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PHUNameLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PHUNameLink).perform();
PHUNameLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UseThisSiteLabel(Properties properties){
UseThisSiteLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UseThisSiteLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UseThisSiteLabel).click(UseThisSiteLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UseThisSiteLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UseThisSiteLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_UseThisSiteLabel(){
return UseThisSiteLabel.getText();
}

public void assertText_UseThisSiteLabel(String expectedValue){
Assert.assertEquals(expectedValue, UseThisSiteLabel.getText());
}

public boolean verifyText_UseThisSiteLabel(String expectedValue){
if(UseThisSiteLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UseThisSiteLabel(String attributeName, String expectedValue){
if(UseThisSiteLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UseThisSiteLabel(WebDriver driver, Properties properties){
if (getElement_UseThisSiteLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "UseThisSiteLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UseThisSiteLabel(driver, properties)==null) return null;
}
UseThisSiteLabel.isDisplayed();
return UseThisSiteLabel;
}

public WebElement verifyEnabled_UseThisSiteLabel(Properties properties) throws Exception {
try{
UseThisSiteLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UseThisSiteLabel.isEnabled()) {
throw new Exception("UseThisSiteLabel is not Enabled");
}
return UseThisSiteLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UseThisSiteLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "UseThisSiteLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UseThisSiteLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UseThisSiteLabel).perform();
UseThisSiteLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NeedImmsRecordLabel(Properties properties){
NeedImmsRecordLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NeedImmsRecordLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NeedImmsRecordLabel).click(NeedImmsRecordLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NeedImmsRecordLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NeedImmsRecordLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NeedImmsRecordLabel(){
return NeedImmsRecordLabel.getText();
}

public void assertText_NeedImmsRecordLabel(String expectedValue){
Assert.assertEquals(expectedValue, NeedImmsRecordLabel.getText());
}

public boolean verifyText_NeedImmsRecordLabel(String expectedValue){
if(NeedImmsRecordLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NeedImmsRecordLabel(String attributeName, String expectedValue){
if(NeedImmsRecordLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NeedImmsRecordLabel(WebDriver driver, Properties properties){
if (getElement_NeedImmsRecordLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "NeedImmsRecordLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NeedImmsRecordLabel(driver, properties)==null) return null;
}
NeedImmsRecordLabel.isDisplayed();
return NeedImmsRecordLabel;
}

public WebElement verifyEnabled_NeedImmsRecordLabel(Properties properties) throws Exception {
try{
NeedImmsRecordLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NeedImmsRecordLabel.isEnabled()) {
throw new Exception("NeedImmsRecordLabel is not Enabled");
}
return NeedImmsRecordLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NeedImmsRecordLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "NeedImmsRecordLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NeedImmsRecordLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NeedImmsRecordLabel).perform();
NeedImmsRecordLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HowToUseLabel(Properties properties){
HowToUseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HowToUseLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HowToUseLabel).click(HowToUseLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HowToUseLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HowToUseLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HowToUseLabel(){
return HowToUseLabel.getText();
}

public void assertText_HowToUseLabel(String expectedValue){
Assert.assertEquals(expectedValue, HowToUseLabel.getText());
}

public boolean verifyText_HowToUseLabel(String expectedValue){
if(HowToUseLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HowToUseLabel(String attributeName, String expectedValue){
if(HowToUseLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HowToUseLabel(WebDriver driver, Properties properties){
if (getElement_HowToUseLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "HowToUseLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HowToUseLabel(driver, properties)==null) return null;
}
HowToUseLabel.isDisplayed();
return HowToUseLabel;
}

public WebElement verifyEnabled_HowToUseLabel(Properties properties) throws Exception {
try{
HowToUseLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HowToUseLabel.isEnabled()) {
throw new Exception("HowToUseLabel is not Enabled");
}
return HowToUseLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HowToUseLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "HowToUseLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HowToUseLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HowToUseLabel).perform();
HowToUseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OntarioImmScheduleLabel(Properties properties){
OntarioImmScheduleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OntarioImmScheduleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OntarioImmScheduleLabel).click(OntarioImmScheduleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OntarioImmScheduleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OntarioImmScheduleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OntarioImmScheduleLabel(){
return OntarioImmScheduleLabel.getText();
}

public void assertText_OntarioImmScheduleLabel(String expectedValue){
Assert.assertEquals(expectedValue, OntarioImmScheduleLabel.getText());
}

public boolean verifyText_OntarioImmScheduleLabel(String expectedValue){
if(OntarioImmScheduleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OntarioImmScheduleLabel(String attributeName, String expectedValue){
if(OntarioImmScheduleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OntarioImmScheduleLabel(WebDriver driver, Properties properties){
if (getElement_OntarioImmScheduleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "OntarioImmScheduleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OntarioImmScheduleLabel(driver, properties)==null) return null;
}
OntarioImmScheduleLabel.isDisplayed();
return OntarioImmScheduleLabel;
}

public WebElement verifyEnabled_OntarioImmScheduleLabel(Properties properties) throws Exception {
try{
OntarioImmScheduleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OntarioImmScheduleLabel.isEnabled()) {
throw new Exception("OntarioImmScheduleLabel is not Enabled");
}
return OntarioImmScheduleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OntarioImmScheduleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "OntarioImmScheduleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OntarioImmScheduleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OntarioImmScheduleLabel).perform();
OntarioImmScheduleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OntarioImmScheduleWebElement(Properties properties){
OntarioImmScheduleWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OntarioImmScheduleWebElement(){
return OntarioImmScheduleWebElement.getText();
}

public void assertText_OntarioImmScheduleWebElement(String expectedValue){
Assert.assertEquals(expectedValue, OntarioImmScheduleWebElement.getText());
}

public boolean verifyText_OntarioImmScheduleWebElement(String expectedValue){
if(OntarioImmScheduleWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OntarioImmScheduleWebElement(String attributeName, String expectedValue){
if(OntarioImmScheduleWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OntarioImmScheduleWebElement(WebDriver driver, Properties properties){
if (getElement_OntarioImmScheduleWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "OntarioImmScheduleWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OntarioImmScheduleWebElement(driver, properties)==null) return null;
}
OntarioImmScheduleWebElement.isDisplayed();
return OntarioImmScheduleWebElement;
}

public WebElement verifyEnabled_OntarioImmScheduleWebElement(Properties properties) throws Exception {
try{
OntarioImmScheduleWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OntarioImmScheduleWebElement.isEnabled()) {
throw new Exception("OntarioImmScheduleWebElement is not Enabled");
}
return OntarioImmScheduleWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OntarioImmScheduleWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "OntarioImmScheduleWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_LanguageSelectLink(Properties properties){
LanguageSelectLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LanguageSelectLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LanguageSelectLink).click(LanguageSelectLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LanguageSelectLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LanguageSelectLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LanguageSelectLink(){
return LanguageSelectLink.getText();
}

public void assertText_LanguageSelectLink(String expectedValue){
Assert.assertEquals(expectedValue, LanguageSelectLink.getText());
}

public boolean verifyText_LanguageSelectLink(String expectedValue){
if(LanguageSelectLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LanguageSelectLink(String attributeName, String expectedValue){
if(LanguageSelectLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LanguageSelectLink(WebDriver driver, Properties properties){
if (getElement_LanguageSelectLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "LanguageSelectLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LanguageSelectLink(driver, properties)==null) return null;
}
LanguageSelectLink.isDisplayed();
return LanguageSelectLink;
}

public WebElement verifyEnabled_LanguageSelectLink(Properties properties) throws Exception {
try{
LanguageSelectLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LanguageSelectLink.isEnabled()) {
throw new Exception("LanguageSelectLink is not Enabled");
}
return LanguageSelectLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LanguageSelectLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "LanguageSelectLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LanguageSelectLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LanguageSelectLink).perform();
LanguageSelectLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationSchoolsPupilActLink(Properties properties){
ImmunizationSchoolsPupilActLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationSchoolsPupilActLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationSchoolsPupilActLink).click(ImmunizationSchoolsPupilActLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationSchoolsPupilActLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationSchoolsPupilActLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationSchoolsPupilActLink(){
return ImmunizationSchoolsPupilActLink.getText();
}

public void assertText_ImmunizationSchoolsPupilActLink(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationSchoolsPupilActLink.getText());
}

public boolean verifyText_ImmunizationSchoolsPupilActLink(String expectedValue){
if(ImmunizationSchoolsPupilActLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationSchoolsPupilActLink(String attributeName, String expectedValue){
if(ImmunizationSchoolsPupilActLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationSchoolsPupilActLink(WebDriver driver, Properties properties){
if (getElement_ImmunizationSchoolsPupilActLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "ImmunizationSchoolsPupilActLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizationSchoolsPupilActLink(driver, properties)==null) return null;
}
ImmunizationSchoolsPupilActLink.isDisplayed();
return ImmunizationSchoolsPupilActLink;
}

public WebElement verifyEnabled_ImmunizationSchoolsPupilActLink(Properties properties) throws Exception {
try{
ImmunizationSchoolsPupilActLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizationSchoolsPupilActLink.isEnabled()) {
throw new Exception("ImmunizationSchoolsPupilActLink is not Enabled");
}
return ImmunizationSchoolsPupilActLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationSchoolsPupilActLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "ImmunizationSchoolsPupilActLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationSchoolsPupilActLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationSchoolsPupilActLink).perform();
ImmunizationSchoolsPupilActLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChildCareActLink(Properties properties){
ChildCareActLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChildCareActLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ChildCareActLink).click(ChildCareActLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChildCareActLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ChildCareActLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ChildCareActLink(){
return ChildCareActLink.getText();
}

public void assertText_ChildCareActLink(String expectedValue){
Assert.assertEquals(expectedValue, ChildCareActLink.getText());
}

public boolean verifyText_ChildCareActLink(String expectedValue){
if(ChildCareActLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ChildCareActLink(String attributeName, String expectedValue){
if(ChildCareActLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ChildCareActLink(WebDriver driver, Properties properties){
if (getElement_ChildCareActLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "ChildCareActLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ChildCareActLink(driver, properties)==null) return null;
}
ChildCareActLink.isDisplayed();
return ChildCareActLink;
}

public WebElement verifyEnabled_ChildCareActLink(Properties properties) throws Exception {
try{
ChildCareActLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ChildCareActLink.isEnabled()) {
throw new Exception("ChildCareActLink is not Enabled");
}
return ChildCareActLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ChildCareActLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "ChildCareActLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ChildCareActLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ChildCareActLink).perform();
ChildCareActLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DownloadPrintableScheduleLink(Properties properties){
DownloadPrintableScheduleLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DownloadPrintableScheduleLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DownloadPrintableScheduleLink).click(DownloadPrintableScheduleLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DownloadPrintableScheduleLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DownloadPrintableScheduleLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DownloadPrintableScheduleLink(){
return DownloadPrintableScheduleLink.getText();
}

public void assertText_DownloadPrintableScheduleLink(String expectedValue){
Assert.assertEquals(expectedValue, DownloadPrintableScheduleLink.getText());
}

public boolean verifyText_DownloadPrintableScheduleLink(String expectedValue){
if(DownloadPrintableScheduleLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DownloadPrintableScheduleLink(String attributeName, String expectedValue){
if(DownloadPrintableScheduleLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DownloadPrintableScheduleLink(WebDriver driver, Properties properties){
if (getElement_DownloadPrintableScheduleLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "DownloadPrintableScheduleLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DownloadPrintableScheduleLink(driver, properties)==null) return null;
}
DownloadPrintableScheduleLink.isDisplayed();
return DownloadPrintableScheduleLink;
}

public WebElement verifyEnabled_DownloadPrintableScheduleLink(Properties properties) throws Exception {
try{
DownloadPrintableScheduleLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DownloadPrintableScheduleLink.isEnabled()) {
throw new Exception("DownloadPrintableScheduleLink is not Enabled");
}
return DownloadPrintableScheduleLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DownloadPrintableScheduleLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "DownloadPrintableScheduleLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DownloadPrintableScheduleLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DownloadPrintableScheduleLink).perform();
DownloadPrintableScheduleLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScrollToTopButton(Properties properties){
ScrollToTopButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScrollToTopButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScrollToTopButton).click(ScrollToTopButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScrollToTopButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScrollToTopButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ScrollToTopButton(String attributeName, String expectedValue){
if(ScrollToTopButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScrollToTopButton(WebDriver driver, Properties properties){
if (getElement_ScrollToTopButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "ScrollToTopButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScrollToTopButton(driver, properties)==null) return null;
}
ScrollToTopButton.isDisplayed();
return ScrollToTopButton;
}

public WebElement verifyEnabled_ScrollToTopButton(Properties properties) throws Exception {
try{
ScrollToTopButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScrollToTopButton.isEnabled()) {
throw new Exception("ScrollToTopButton is not Enabled");
}
return ScrollToTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScrollToTopButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "ScrollToTopButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PHUPhoneLink(Properties properties){
PHUPhoneLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PHUPhoneLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PHUPhoneLink).click(PHUPhoneLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PHUPhoneLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PHUPhoneLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PHUPhoneLink(){
return PHUPhoneLink.getText();
}

public void assertText_PHUPhoneLink(String expectedValue){
Assert.assertEquals(expectedValue, PHUPhoneLink.getText());
}

public boolean verifyText_PHUPhoneLink(String expectedValue){
if(PHUPhoneLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PHUPhoneLink(String attributeName, String expectedValue){
if(PHUPhoneLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PHUPhoneLink(WebDriver driver, Properties properties){
if (getElement_PHUPhoneLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "PHUPhoneLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PHUPhoneLink(driver, properties)==null) return null;
}
PHUPhoneLink.isDisplayed();
return PHUPhoneLink;
}

public WebElement verifyEnabled_PHUPhoneLink(Properties properties) throws Exception {
try{
PHUPhoneLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PHUPhoneLink.isEnabled()) {
throw new Exception("PHUPhoneLink is not Enabled");
}
return PHUPhoneLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PHUPhoneLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "PHUPhoneLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PHUPhoneLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PHUPhoneLink).perform();
PHUPhoneLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "WelcomePage [ViewOrSubmitImmsButton]";
if (verifyPresent_ViewOrSubmitImmsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [HeaderLabel]";
if (verifyPresent_HeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [PHUHeaderLink]";
if (verifyPresent_PHUHeaderLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [PHUNameFooterLink]";
if (verifyPresent_PHUNameFooterLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [PersonalDeviceButton]";
if (verifyPresent_PersonalDeviceButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [PublicDeviceButton]";
if (verifyPresent_PublicDeviceButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [PHULogoWebElement]";
if (verifyPresent_PHULogoWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [PHUNameLink]";
if (verifyPresent_PHUNameLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [UseThisSiteLabel]";
if (verifyPresent_UseThisSiteLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [NeedImmsRecordLabel]";
if (verifyPresent_NeedImmsRecordLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [HowToUseLabel]";
if (verifyPresent_HowToUseLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [OntarioImmScheduleLabel]";
if (verifyPresent_OntarioImmScheduleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [OntarioImmScheduleWebElement]";
if (verifyPresent_OntarioImmScheduleWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [LanguageSelectLink]";
if (verifyPresent_LanguageSelectLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [ImmunizationSchoolsPupilActLink]";
if (verifyPresent_ImmunizationSchoolsPupilActLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [ChildCareActLink]";
if (verifyPresent_ChildCareActLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [DownloadPrintableScheduleLink]";
if (verifyPresent_DownloadPrintableScheduleLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [ScrollToTopButton]";
if (verifyPresent_ScrollToTopButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [PHUPhoneLink]";
if (verifyPresent_PHUPhoneLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
