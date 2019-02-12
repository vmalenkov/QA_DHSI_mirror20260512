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
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitImmunizationsButton")
private WebElement SubmitImmunizationsButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HeaderLabel")
private WebElement HeaderLabel;
private String defaultvalue_HeaderLabel = "Northwestern Health Unit";
public String defaultvalue_HeaderLabel (){
return defaultvalue_HeaderLabel;
}


@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ModalMySelfButton")
private WebElement ModalMySelfButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ModalDependentButton")
private WebElement ModalDependentButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AcceptUsePolicyButton")
private WebElement AcceptUsePolicyButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PHULogoWebElement")
private WebElement PHULogoWebElement;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PHUNameLink")
private WebElement PHUNameLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UseThisSiteLabel")
private WebElement UseThisSiteLabel;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OntarioImmIDPINLabel")
private WebElement OntarioImmIDPINLabel;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DontHaveOntarioImmIDPINLabel")
private WebElement DontHaveOntarioImmIDPINLabel;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OntarioImmScheduleLabel")
private WebElement OntarioImmScheduleLabel;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LanguageSelectLink")
private WebElement LanguageSelectLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationSchoolsPupilActLink")
private WebElement ImmunizationSchoolsPupilActLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ChildCareActLink")
private WebElement ChildCareActLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewYellowCardButton")
private WebElement ViewYellowCardButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CheckUpcomingImmButton")
private WebElement CheckUpcomingImmButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AuthSubmitImmButton")
private WebElement AuthSubmitImmButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DownloadPrintableScheduleLink")
private WebElement DownloadPrintableScheduleLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LearnMoreLink")
private WebElement LearnMoreLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OntarioImmunizationIDandPINLink")
private WebElement OntarioImmunizationIDandPINLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ModalCloseButton")
private WebElement ModalCloseButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ModalLearnMoreCloseButton")
private WebElement ModalLearnMoreCloseButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScrollToTopButton")
private WebElement ScrollToTopButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PHUPhoneLink")
private WebElement PHUPhoneLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeclineUsePolicyButton")
private WebElement DeclineUsePolicyButton;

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
ObjectRepository.updateRepository(WelcomePage.PAGE, "SubmitImmunizationsButton");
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
return waitForObject(driver, properties, WelcomePage.PAGE, "SubmitImmunizationsButton");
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

public void click_ModalMySelfButton(Properties properties){
ModalMySelfButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ModalMySelfButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ModalMySelfButton).click(ModalMySelfButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ModalMySelfButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ModalMySelfButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ModalMySelfButton(String attributeName, String expectedValue){
if(ModalMySelfButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ModalMySelfButton(WebDriver driver, Properties properties){
if (getElement_ModalMySelfButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "ModalMySelfButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ModalMySelfButton(driver, properties)==null) return null;
}
ModalMySelfButton.isDisplayed();
return ModalMySelfButton;
}

public WebElement verifyEnabled_ModalMySelfButton(Properties properties) throws Exception {
try{
ModalMySelfButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ModalMySelfButton.isEnabled()) {
throw new Exception("ModalMySelfButton is not Enabled");
}
return ModalMySelfButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ModalMySelfButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "ModalMySelfButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ModalDependentButton(Properties properties){
ModalDependentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ModalDependentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ModalDependentButton).click(ModalDependentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ModalDependentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ModalDependentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ModalDependentButton(String attributeName, String expectedValue){
if(ModalDependentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ModalDependentButton(WebDriver driver, Properties properties){
if (getElement_ModalDependentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "ModalDependentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ModalDependentButton(driver, properties)==null) return null;
}
ModalDependentButton.isDisplayed();
return ModalDependentButton;
}

public WebElement verifyEnabled_ModalDependentButton(Properties properties) throws Exception {
try{
ModalDependentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ModalDependentButton.isEnabled()) {
throw new Exception("ModalDependentButton is not Enabled");
}
return ModalDependentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ModalDependentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "ModalDependentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AcceptUsePolicyButton(Properties properties){
AcceptUsePolicyButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AcceptUsePolicyButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AcceptUsePolicyButton).click(AcceptUsePolicyButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AcceptUsePolicyButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AcceptUsePolicyButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AcceptUsePolicyButton(String attributeName, String expectedValue){
if(AcceptUsePolicyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AcceptUsePolicyButton(WebDriver driver, Properties properties){
if (getElement_AcceptUsePolicyButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "AcceptUsePolicyButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AcceptUsePolicyButton(driver, properties)==null) return null;
}
AcceptUsePolicyButton.isDisplayed();
return AcceptUsePolicyButton;
}

public WebElement verifyEnabled_AcceptUsePolicyButton(Properties properties) throws Exception {
try{
AcceptUsePolicyButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AcceptUsePolicyButton.isEnabled()) {
throw new Exception("AcceptUsePolicyButton is not Enabled");
}
return AcceptUsePolicyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AcceptUsePolicyButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "AcceptUsePolicyButton");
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

public void click_OntarioImmIDPINLabel(Properties properties){
OntarioImmIDPINLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OntarioImmIDPINLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OntarioImmIDPINLabel).click(OntarioImmIDPINLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OntarioImmIDPINLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OntarioImmIDPINLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OntarioImmIDPINLabel(){
return OntarioImmIDPINLabel.getText();
}

public void assertText_OntarioImmIDPINLabel(String expectedValue){
Assert.assertEquals(expectedValue, OntarioImmIDPINLabel.getText());
}

public boolean verifyText_OntarioImmIDPINLabel(String expectedValue){
if(OntarioImmIDPINLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OntarioImmIDPINLabel(String attributeName, String expectedValue){
if(OntarioImmIDPINLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OntarioImmIDPINLabel(WebDriver driver, Properties properties){
if (getElement_OntarioImmIDPINLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "OntarioImmIDPINLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OntarioImmIDPINLabel(driver, properties)==null) return null;
}
OntarioImmIDPINLabel.isDisplayed();
return OntarioImmIDPINLabel;
}

public WebElement verifyEnabled_OntarioImmIDPINLabel(Properties properties) throws Exception {
try{
OntarioImmIDPINLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OntarioImmIDPINLabel.isEnabled()) {
throw new Exception("OntarioImmIDPINLabel is not Enabled");
}
return OntarioImmIDPINLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OntarioImmIDPINLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "OntarioImmIDPINLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OntarioImmIDPINLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OntarioImmIDPINLabel).perform();
OntarioImmIDPINLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DontHaveOntarioImmIDPINLabel(Properties properties){
DontHaveOntarioImmIDPINLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DontHaveOntarioImmIDPINLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DontHaveOntarioImmIDPINLabel).click(DontHaveOntarioImmIDPINLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DontHaveOntarioImmIDPINLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DontHaveOntarioImmIDPINLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DontHaveOntarioImmIDPINLabel(){
return DontHaveOntarioImmIDPINLabel.getText();
}

public void assertText_DontHaveOntarioImmIDPINLabel(String expectedValue){
Assert.assertEquals(expectedValue, DontHaveOntarioImmIDPINLabel.getText());
}

public boolean verifyText_DontHaveOntarioImmIDPINLabel(String expectedValue){
if(DontHaveOntarioImmIDPINLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DontHaveOntarioImmIDPINLabel(String attributeName, String expectedValue){
if(DontHaveOntarioImmIDPINLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DontHaveOntarioImmIDPINLabel(WebDriver driver, Properties properties){
if (getElement_DontHaveOntarioImmIDPINLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "DontHaveOntarioImmIDPINLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DontHaveOntarioImmIDPINLabel(driver, properties)==null) return null;
}
DontHaveOntarioImmIDPINLabel.isDisplayed();
return DontHaveOntarioImmIDPINLabel;
}

public WebElement verifyEnabled_DontHaveOntarioImmIDPINLabel(Properties properties) throws Exception {
try{
DontHaveOntarioImmIDPINLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DontHaveOntarioImmIDPINLabel.isEnabled()) {
throw new Exception("DontHaveOntarioImmIDPINLabel is not Enabled");
}
return DontHaveOntarioImmIDPINLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DontHaveOntarioImmIDPINLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "DontHaveOntarioImmIDPINLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DontHaveOntarioImmIDPINLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DontHaveOntarioImmIDPINLabel).perform();
DontHaveOntarioImmIDPINLabel.click();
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

public void click_ViewYellowCardButton(Properties properties){
ViewYellowCardButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewYellowCardButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ViewYellowCardButton).click(ViewYellowCardButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewYellowCardButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewYellowCardButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewYellowCardButton(String attributeName, String expectedValue){
if(ViewYellowCardButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewYellowCardButton(WebDriver driver, Properties properties){
if (getElement_ViewYellowCardButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "ViewYellowCardButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ViewYellowCardButton(driver, properties)==null) return null;
}
ViewYellowCardButton.isDisplayed();
return ViewYellowCardButton;
}

public WebElement verifyEnabled_ViewYellowCardButton(Properties properties) throws Exception {
try{
ViewYellowCardButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ViewYellowCardButton.isEnabled()) {
throw new Exception("ViewYellowCardButton is not Enabled");
}
return ViewYellowCardButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ViewYellowCardButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "ViewYellowCardButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CheckUpcomingImmButton(Properties properties){
CheckUpcomingImmButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CheckUpcomingImmButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CheckUpcomingImmButton).click(CheckUpcomingImmButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CheckUpcomingImmButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CheckUpcomingImmButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CheckUpcomingImmButton(String attributeName, String expectedValue){
if(CheckUpcomingImmButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CheckUpcomingImmButton(WebDriver driver, Properties properties){
if (getElement_CheckUpcomingImmButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "CheckUpcomingImmButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CheckUpcomingImmButton(driver, properties)==null) return null;
}
CheckUpcomingImmButton.isDisplayed();
return CheckUpcomingImmButton;
}

public WebElement verifyEnabled_CheckUpcomingImmButton(Properties properties) throws Exception {
try{
CheckUpcomingImmButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CheckUpcomingImmButton.isEnabled()) {
throw new Exception("CheckUpcomingImmButton is not Enabled");
}
return CheckUpcomingImmButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CheckUpcomingImmButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "CheckUpcomingImmButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AuthSubmitImmButton(Properties properties){
AuthSubmitImmButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AuthSubmitImmButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AuthSubmitImmButton).click(AuthSubmitImmButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AuthSubmitImmButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AuthSubmitImmButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AuthSubmitImmButton(String attributeName, String expectedValue){
if(AuthSubmitImmButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AuthSubmitImmButton(WebDriver driver, Properties properties){
if (getElement_AuthSubmitImmButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "AuthSubmitImmButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AuthSubmitImmButton(driver, properties)==null) return null;
}
AuthSubmitImmButton.isDisplayed();
return AuthSubmitImmButton;
}

public WebElement verifyEnabled_AuthSubmitImmButton(Properties properties) throws Exception {
try{
AuthSubmitImmButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AuthSubmitImmButton.isEnabled()) {
throw new Exception("AuthSubmitImmButton is not Enabled");
}
return AuthSubmitImmButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AuthSubmitImmButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "AuthSubmitImmButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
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

public void click_LearnMoreLink(Properties properties){
LearnMoreLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LearnMoreLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LearnMoreLink).click(LearnMoreLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LearnMoreLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LearnMoreLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LearnMoreLink(){
return LearnMoreLink.getText();
}

public void assertText_LearnMoreLink(String expectedValue){
Assert.assertEquals(expectedValue, LearnMoreLink.getText());
}

public boolean verifyText_LearnMoreLink(String expectedValue){
if(LearnMoreLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LearnMoreLink(String attributeName, String expectedValue){
if(LearnMoreLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LearnMoreLink(WebDriver driver, Properties properties){
if (getElement_LearnMoreLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "LearnMoreLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LearnMoreLink(driver, properties)==null) return null;
}
LearnMoreLink.isDisplayed();
return LearnMoreLink;
}

public WebElement verifyEnabled_LearnMoreLink(Properties properties) throws Exception {
try{
LearnMoreLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LearnMoreLink.isEnabled()) {
throw new Exception("LearnMoreLink is not Enabled");
}
return LearnMoreLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LearnMoreLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "LearnMoreLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LearnMoreLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LearnMoreLink).perform();
LearnMoreLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OntarioImmunizationIDandPINLink(Properties properties){
OntarioImmunizationIDandPINLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OntarioImmunizationIDandPINLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OntarioImmunizationIDandPINLink).click(OntarioImmunizationIDandPINLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OntarioImmunizationIDandPINLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OntarioImmunizationIDandPINLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OntarioImmunizationIDandPINLink(){
return OntarioImmunizationIDandPINLink.getText();
}

public void assertText_OntarioImmunizationIDandPINLink(String expectedValue){
Assert.assertEquals(expectedValue, OntarioImmunizationIDandPINLink.getText());
}

public boolean verifyText_OntarioImmunizationIDandPINLink(String expectedValue){
if(OntarioImmunizationIDandPINLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OntarioImmunizationIDandPINLink(String attributeName, String expectedValue){
if(OntarioImmunizationIDandPINLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OntarioImmunizationIDandPINLink(WebDriver driver, Properties properties){
if (getElement_OntarioImmunizationIDandPINLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "OntarioImmunizationIDandPINLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OntarioImmunizationIDandPINLink(driver, properties)==null) return null;
}
OntarioImmunizationIDandPINLink.isDisplayed();
return OntarioImmunizationIDandPINLink;
}

public WebElement verifyEnabled_OntarioImmunizationIDandPINLink(Properties properties) throws Exception {
try{
OntarioImmunizationIDandPINLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OntarioImmunizationIDandPINLink.isEnabled()) {
throw new Exception("OntarioImmunizationIDandPINLink is not Enabled");
}
return OntarioImmunizationIDandPINLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OntarioImmunizationIDandPINLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "OntarioImmunizationIDandPINLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OntarioImmunizationIDandPINLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OntarioImmunizationIDandPINLink).perform();
OntarioImmunizationIDandPINLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ModalCloseButton(Properties properties){
ModalCloseButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ModalCloseButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ModalCloseButton).click(ModalCloseButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ModalCloseButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ModalCloseButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ModalCloseButton(String attributeName, String expectedValue){
if(ModalCloseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ModalCloseButton(WebDriver driver, Properties properties){
if (getElement_ModalCloseButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "ModalCloseButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ModalCloseButton(driver, properties)==null) return null;
}
ModalCloseButton.isDisplayed();
return ModalCloseButton;
}

public WebElement verifyEnabled_ModalCloseButton(Properties properties) throws Exception {
try{
ModalCloseButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ModalCloseButton.isEnabled()) {
throw new Exception("ModalCloseButton is not Enabled");
}
return ModalCloseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ModalCloseButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "ModalCloseButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ModalLearnMoreCloseButton(Properties properties){
ModalLearnMoreCloseButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ModalLearnMoreCloseButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ModalLearnMoreCloseButton).click(ModalLearnMoreCloseButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ModalLearnMoreCloseButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ModalLearnMoreCloseButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ModalLearnMoreCloseButton(String attributeName, String expectedValue){
if(ModalLearnMoreCloseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ModalLearnMoreCloseButton(WebDriver driver, Properties properties){
if (getElement_ModalLearnMoreCloseButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "ModalLearnMoreCloseButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ModalLearnMoreCloseButton(driver, properties)==null) return null;
}
ModalLearnMoreCloseButton.isDisplayed();
return ModalLearnMoreCloseButton;
}

public WebElement verifyEnabled_ModalLearnMoreCloseButton(Properties properties) throws Exception {
try{
ModalLearnMoreCloseButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ModalLearnMoreCloseButton.isEnabled()) {
throw new Exception("ModalLearnMoreCloseButton is not Enabled");
}
return ModalLearnMoreCloseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ModalLearnMoreCloseButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "ModalLearnMoreCloseButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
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

public void click_DeclineUsePolicyButton(Properties properties){
DeclineUsePolicyButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeclineUsePolicyButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeclineUsePolicyButton).click(DeclineUsePolicyButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeclineUsePolicyButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeclineUsePolicyButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeclineUsePolicyButton(String attributeName, String expectedValue){
if(DeclineUsePolicyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeclineUsePolicyButton(WebDriver driver, Properties properties){
if (getElement_DeclineUsePolicyButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "DeclineUsePolicyButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeclineUsePolicyButton(driver, properties)==null) return null;
}
DeclineUsePolicyButton.isDisplayed();
return DeclineUsePolicyButton;
}

public WebElement verifyEnabled_DeclineUsePolicyButton(Properties properties) throws Exception {
try{
DeclineUsePolicyButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeclineUsePolicyButton.isEnabled()) {
throw new Exception("DeclineUsePolicyButton is not Enabled");
}
return DeclineUsePolicyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeclineUsePolicyButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "DeclineUsePolicyButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "WelcomePage [SubmitImmunizationsButton]";
if (verifyPresent_SubmitImmunizationsButton(driver, properties) == null) {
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
action = "WelcomePage [ModalMySelfButton]";
if (verifyPresent_ModalMySelfButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [ModalDependentButton]";
if (verifyPresent_ModalDependentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [AcceptUsePolicyButton]";
if (verifyPresent_AcceptUsePolicyButton(driver, properties) == null) {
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
action = "WelcomePage [OntarioImmIDPINLabel]";
if (verifyPresent_OntarioImmIDPINLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [DontHaveOntarioImmIDPINLabel]";
if (verifyPresent_DontHaveOntarioImmIDPINLabel(driver, properties) == null) {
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
action = "WelcomePage [ViewYellowCardButton]";
if (verifyPresent_ViewYellowCardButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [CheckUpcomingImmButton]";
if (verifyPresent_CheckUpcomingImmButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [AuthSubmitImmButton]";
if (verifyPresent_AuthSubmitImmButton(driver, properties) == null) {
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
action = "WelcomePage [LearnMoreLink]";
if (verifyPresent_LearnMoreLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [OntarioImmunizationIDandPINLink]";
if (verifyPresent_OntarioImmunizationIDandPINLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [ModalCloseButton]";
if (verifyPresent_ModalCloseButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [ModalLearnMoreCloseButton]";
if (verifyPresent_ModalLearnMoreCloseButton(driver, properties) == null) {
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
action = "WelcomePage [DeclineUsePolicyButton]";
if (verifyPresent_DeclineUsePolicyButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
