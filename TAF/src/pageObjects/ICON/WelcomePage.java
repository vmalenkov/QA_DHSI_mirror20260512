package pageObjects.ICON;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import utility.Properties;
public class WelcomePage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//button[@id='immunization-submission-button']")
private WebElement SubmitImmunizationsButton;

@FindBy(how=How.XPATH, using=".//*[@id='icon-phu-header-link']")
private WebElement HeaderLabel;
private String defaultvalue_HeaderLabel = "Northwestern Health Unit";
public String defaultvalue_HeaderLabel (){
return defaultvalue_HeaderLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='role-myself-button']")
private WebElement ModalMySelfButton;

@FindBy(how=How.XPATH, using=".//*[@id='role-other-button']")
private WebElement ModalDependentButton;

@FindBy(how=How.XPATH, using=".//*[@id='aup-accept-button']")
private WebElement AcceptUsePolicyButton;

@FindBy(how=How.XPATH, using=".//*[@id='icon-phu-header-brand']/img")
private WebElement PHULogoWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='icon-phu-header-link']")
private WebElement PHUNameLink;

@FindBy(how=How.XPATH, using=".//*[@id='main-wrapper']/div/main/welcome/div/main/welcome-landing-page/div/div[2]/h3")
private WebElement UseThisSiteLabel;

@FindBy(how=How.XPATH, using=".//*[@id='main-wrapper']/div/main/welcome/div/main/welcome-login/div/div[1]/h3")
private WebElement OntarioImmIDPINLabel;

@FindBy(how=How.XPATH, using=".//*[@id='main-wrapper']/div/main/welcome/div/main/welcome-login/div/div[4]/h3")
private WebElement DontHaveOntarioImmIDPINLabel;

@FindBy(how=How.XPATH, using=".//*[@id='main-wrapper']/div/main/welcome/div/main/ontario-immunization-schedule/div/div[1]/h3")
private WebElement OntarioImmScheduleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='icon-translate-button']/language-selector/a")
private WebElement LanguageSelectLink;

@FindBy(how=How.XPATH, using=".//*[@id='home-link-one'][./span = 'Immunization of Schools Pupil Act, 1990 (ISPA)']")
private WebElement ImmunizationSchoolsPupilActLink;

@FindBy(how=How.XPATH, using=".//*[@id='home-link-two'][./span='Child Care and Early Years Act, 2014 (CCEYA).']")
private WebElement ChildCareActLink;

@FindBy(how=How.XPATH, using=".//*[@id='home-view-yellow-card']")
private WebElement ViewYellowCardButton;

@FindBy(how=How.XPATH, using=".//*[@id='home-view-overdue']")
private WebElement CheckUpcomingImmButton;

@FindBy(how=How.XPATH, using=".//*[@id='home-auth-submit']")
private WebElement AuthSubmitImmButton;

@FindBy(how=How.XPATH, using=".//a [@aria-label='Download Printable Ontario Immunization Schedule ']")
private WebElement DownloadPrintableScheduleLink;

@FindBy(how=How.XPATH, using=".//*[@id='home-oiid-link-one']")
private WebElement LearnMoreLink;

@FindBy(how=How.XPATH, using=".//*[@id='home-oiid-link-two']")
private WebElement OntarioImmunizationIDandPINLink;

@FindBy(how=How.XPATH, using=".//span [@class='icon-modal-close-button pull-right']")
private WebElement ModalCloseButton;

@FindBy(how=How.XPATH, using=".//*[@id='home-info-link-close']")
private WebElement ModalLearnMoreCloseButton;

@FindBy(how=How.XPATH, using=".//button [@class='btn-link navbar-link ng-binding']")
private WebElement ScrollToTopButton;

@FindBy(how=How.XPATH, using=".//a [@class='btn btn-link icon-phu-footer-phone ng-binding'][1]")
private WebElement PHUPhoneLink;

@FindBy(how=How.XPATH, using=".//*[@id='aup-decline-button']")
private WebElement DeclineUsePolicyButton;

public void click_SubmitImmunizationsButton(){
SubmitImmunizationsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitImmunizationsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitImmunizationsButton).click(SubmitImmunizationsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitImmunizationsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitImmunizationsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitImmunizationsButton(String attributeName, String expectedValue){
if(SubmitImmunizationsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitImmunizationsButton(){
try{
SubmitImmunizationsButton.isDisplayed();
return SubmitImmunizationsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HeaderLabel(){
HeaderLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HeaderLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderLabel).click(HeaderLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HeaderLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HeaderLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_HeaderLabel(){
try{
HeaderLabel.isDisplayed();
return HeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HeaderLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderLabel).perform();
HeaderLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ModalMySelfButton(){
ModalMySelfButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ModalMySelfButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ModalMySelfButton).click(ModalMySelfButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ModalMySelfButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ModalMySelfButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ModalMySelfButton(String attributeName, String expectedValue){
if(ModalMySelfButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ModalMySelfButton(){
try{
ModalMySelfButton.isDisplayed();
return ModalMySelfButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ModalDependentButton(){
ModalDependentButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ModalDependentButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ModalDependentButton).click(ModalDependentButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ModalDependentButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ModalDependentButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ModalDependentButton(String attributeName, String expectedValue){
if(ModalDependentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ModalDependentButton(){
try{
ModalDependentButton.isDisplayed();
return ModalDependentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AcceptUsePolicyButton(){
AcceptUsePolicyButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AcceptUsePolicyButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AcceptUsePolicyButton).click(AcceptUsePolicyButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AcceptUsePolicyButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AcceptUsePolicyButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AcceptUsePolicyButton(String attributeName, String expectedValue){
if(AcceptUsePolicyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AcceptUsePolicyButton(){
try{
AcceptUsePolicyButton.isDisplayed();
return AcceptUsePolicyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PHULogoWebElement(){
PHULogoWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PHULogoWebElement(){
try{
PHULogoWebElement.isDisplayed();
return PHULogoWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PHUNameLink(){
PHUNameLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PHUNameLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PHUNameLink).click(PHUNameLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PHUNameLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PHUNameLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PHUNameLink(){
try{
PHUNameLink.isDisplayed();
return PHUNameLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PHUNameLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PHUNameLink).perform();
PHUNameLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UseThisSiteLabel(){
UseThisSiteLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UseThisSiteLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UseThisSiteLabel).click(UseThisSiteLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UseThisSiteLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UseThisSiteLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_UseThisSiteLabel(){
try{
UseThisSiteLabel.isDisplayed();
return UseThisSiteLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UseThisSiteLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UseThisSiteLabel).perform();
UseThisSiteLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OntarioImmIDPINLabel(){
OntarioImmIDPINLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OntarioImmIDPINLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OntarioImmIDPINLabel).click(OntarioImmIDPINLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OntarioImmIDPINLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OntarioImmIDPINLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_OntarioImmIDPINLabel(){
try{
OntarioImmIDPINLabel.isDisplayed();
return OntarioImmIDPINLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OntarioImmIDPINLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OntarioImmIDPINLabel).perform();
OntarioImmIDPINLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DontHaveOntarioImmIDPINLabel(){
DontHaveOntarioImmIDPINLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DontHaveOntarioImmIDPINLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DontHaveOntarioImmIDPINLabel).click(DontHaveOntarioImmIDPINLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DontHaveOntarioImmIDPINLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DontHaveOntarioImmIDPINLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DontHaveOntarioImmIDPINLabel(){
try{
DontHaveOntarioImmIDPINLabel.isDisplayed();
return DontHaveOntarioImmIDPINLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DontHaveOntarioImmIDPINLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DontHaveOntarioImmIDPINLabel).perform();
DontHaveOntarioImmIDPINLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OntarioImmScheduleLabel(){
OntarioImmScheduleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OntarioImmScheduleLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OntarioImmScheduleLabel).click(OntarioImmScheduleLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OntarioImmScheduleLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OntarioImmScheduleLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_OntarioImmScheduleLabel(){
try{
OntarioImmScheduleLabel.isDisplayed();
return OntarioImmScheduleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OntarioImmScheduleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OntarioImmScheduleLabel).perform();
OntarioImmScheduleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LanguageSelectLink(){
LanguageSelectLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LanguageSelectLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LanguageSelectLink).click(LanguageSelectLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LanguageSelectLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LanguageSelectLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_LanguageSelectLink(){
try{
LanguageSelectLink.isDisplayed();
return LanguageSelectLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LanguageSelectLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LanguageSelectLink).perform();
LanguageSelectLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationSchoolsPupilActLink(){
ImmunizationSchoolsPupilActLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationSchoolsPupilActLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationSchoolsPupilActLink).click(ImmunizationSchoolsPupilActLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationSchoolsPupilActLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationSchoolsPupilActLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ImmunizationSchoolsPupilActLink(){
try{
ImmunizationSchoolsPupilActLink.isDisplayed();
return ImmunizationSchoolsPupilActLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationSchoolsPupilActLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationSchoolsPupilActLink).perform();
ImmunizationSchoolsPupilActLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ChildCareActLink(){
ChildCareActLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ChildCareActLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ChildCareActLink).click(ChildCareActLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ChildCareActLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ChildCareActLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ChildCareActLink(){
try{
ChildCareActLink.isDisplayed();
return ChildCareActLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ChildCareActLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ChildCareActLink).perform();
ChildCareActLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewYellowCardButton(){
ViewYellowCardButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewYellowCardButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ViewYellowCardButton).click(ViewYellowCardButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewYellowCardButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewYellowCardButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewYellowCardButton(String attributeName, String expectedValue){
if(ViewYellowCardButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewYellowCardButton(){
try{
ViewYellowCardButton.isDisplayed();
return ViewYellowCardButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CheckUpcomingImmButton(){
CheckUpcomingImmButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CheckUpcomingImmButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CheckUpcomingImmButton).click(CheckUpcomingImmButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CheckUpcomingImmButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CheckUpcomingImmButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CheckUpcomingImmButton(String attributeName, String expectedValue){
if(CheckUpcomingImmButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CheckUpcomingImmButton(){
try{
CheckUpcomingImmButton.isDisplayed();
return CheckUpcomingImmButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AuthSubmitImmButton(){
AuthSubmitImmButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AuthSubmitImmButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AuthSubmitImmButton).click(AuthSubmitImmButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AuthSubmitImmButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AuthSubmitImmButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AuthSubmitImmButton(String attributeName, String expectedValue){
if(AuthSubmitImmButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AuthSubmitImmButton(){
try{
AuthSubmitImmButton.isDisplayed();
return AuthSubmitImmButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DownloadPrintableScheduleLink(){
DownloadPrintableScheduleLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DownloadPrintableScheduleLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DownloadPrintableScheduleLink).click(DownloadPrintableScheduleLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DownloadPrintableScheduleLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DownloadPrintableScheduleLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DownloadPrintableScheduleLink(){
try{
DownloadPrintableScheduleLink.isDisplayed();
return DownloadPrintableScheduleLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DownloadPrintableScheduleLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DownloadPrintableScheduleLink).perform();
DownloadPrintableScheduleLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LearnMoreLink(){
LearnMoreLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LearnMoreLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LearnMoreLink).click(LearnMoreLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LearnMoreLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LearnMoreLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_LearnMoreLink(){
try{
LearnMoreLink.isDisplayed();
return LearnMoreLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LearnMoreLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LearnMoreLink).perform();
LearnMoreLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OntarioImmunizationIDandPINLink(){
OntarioImmunizationIDandPINLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OntarioImmunizationIDandPINLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OntarioImmunizationIDandPINLink).click(OntarioImmunizationIDandPINLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OntarioImmunizationIDandPINLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OntarioImmunizationIDandPINLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_OntarioImmunizationIDandPINLink(){
try{
OntarioImmunizationIDandPINLink.isDisplayed();
return OntarioImmunizationIDandPINLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OntarioImmunizationIDandPINLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OntarioImmunizationIDandPINLink).perform();
OntarioImmunizationIDandPINLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ModalCloseButton(){
ModalCloseButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ModalCloseButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ModalCloseButton).click(ModalCloseButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ModalCloseButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ModalCloseButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ModalCloseButton(String attributeName, String expectedValue){
if(ModalCloseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ModalCloseButton(){
try{
ModalCloseButton.isDisplayed();
return ModalCloseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ModalLearnMoreCloseButton(){
ModalLearnMoreCloseButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ModalLearnMoreCloseButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ModalLearnMoreCloseButton).click(ModalLearnMoreCloseButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ModalLearnMoreCloseButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ModalLearnMoreCloseButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ModalLearnMoreCloseButton(String attributeName, String expectedValue){
if(ModalLearnMoreCloseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ModalLearnMoreCloseButton(){
try{
ModalLearnMoreCloseButton.isDisplayed();
return ModalLearnMoreCloseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ScrollToTopButton(){
ScrollToTopButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ScrollToTopButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ScrollToTopButton).click(ScrollToTopButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ScrollToTopButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScrollToTopButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ScrollToTopButton(String attributeName, String expectedValue){
if(ScrollToTopButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScrollToTopButton(){
try{
ScrollToTopButton.isDisplayed();
return ScrollToTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PHUPhoneLink(){
PHUPhoneLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PHUPhoneLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PHUPhoneLink).click(PHUPhoneLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PHUPhoneLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PHUPhoneLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PHUPhoneLink(){
try{
PHUPhoneLink.isDisplayed();
return PHUPhoneLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PHUPhoneLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PHUPhoneLink).perform();
PHUPhoneLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeclineUsePolicyButton(){
DeclineUsePolicyButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeclineUsePolicyButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DeclineUsePolicyButton).click(DeclineUsePolicyButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeclineUsePolicyButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeclineUsePolicyButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeclineUsePolicyButton(String attributeName, String expectedValue){
if(DeclineUsePolicyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeclineUsePolicyButton(){
try{
DeclineUsePolicyButton.isDisplayed();
return DeclineUsePolicyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
