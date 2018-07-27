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

public class PanoramaDashboardPage extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.PanoramaDashboardPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = PanoramaDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PHIXLink")
private WebElement PHIXLink;

@SearchWith (inPage = PanoramaDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventoryButton")
private WebElement InventoryButton;

@SearchWith (inPage = PanoramaDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationButton")
private WebElement ImmunizationButton;

@SearchWith (inPage = PanoramaDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OIIDPINToolLink")
private WebElement OIIDPINToolLink;

@SearchWith (inPage = PanoramaDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "STIXLink")
private WebElement STIXLink;

@SearchWith (inPage = PanoramaDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SDLWebElement")
private WebElement SDLWebElement;

@SearchWith (inPage = PanoramaDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "WorkloadButton")
private WebElement WorkloadButton;

@SearchWith (inPage = PanoramaDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportingButton")
private WebElement ReportingButton;

@SearchWith (inPage = PanoramaDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DocMngtButton")
private WebElement DocMngtButton;

@SearchWith (inPage = PanoramaDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreenFlowButton")
private WebElement ScreenFlowButton;

@SearchWith (inPage = PanoramaDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HelpTopLink")
private WebElement HelpTopLink;
private String defaultvalue_HelpTopLink = "Help";
public String defaultvalue_HelpTopLink (){
return defaultvalue_HelpTopLink;
}


@SearchWith (inPage = PanoramaDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContactUsTopLink")
private WebElement ContactUsTopLink;
private String defaultvalue_ContactUsTopLink = "Contact Us";
public String defaultvalue_ContactUsTopLink (){
return defaultvalue_ContactUsTopLink;
}


@SearchWith (inPage = PanoramaDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HelpDeskLink")
private WebElement HelpDeskLink;
private String defaultvalue_HelpDeskLink = "Help Desk";
public String defaultvalue_HelpDeskLink (){
return defaultvalue_HelpDeskLink;
}


@SearchWith (inPage = PanoramaDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContactUsBottomLink")
private WebElement ContactUsBottomLink;
private String defaultvalue_ContactUsBottomLink = "Contact Us";
public String defaultvalue_ContactUsBottomLink (){
return defaultvalue_ContactUsBottomLink;
}


@SearchWith (inPage = PanoramaDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = PanoramaDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DashBoardVersionLabel")
private WebElement DashBoardVersionLabel;

@SearchWith (inPage = PanoramaDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CalendarWebElement")
private WebElement CalendarWebElement;

@SearchWith (inPage = PanoramaDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OIAAdminLink")
private WebElement OIAAdminLink;
private String defaultvalue_OIAAdminLink = "";
public String defaultvalue_OIAAdminLink (){
return defaultvalue_OIAAdminLink;
}


public void click_PHIXLink(){
PHIXLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PHIXLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PHIXLink).click(PHIXLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PHIXLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PHIXLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PHIXLink(){
return PHIXLink.getText();
}

public void assertText_PHIXLink(String expectedValue){
Assert.assertEquals(expectedValue, PHIXLink.getText());
}

public boolean verifyText_PHIXLink(String expectedValue){
if(PHIXLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PHIXLink(String attributeName, String expectedValue){
if(PHIXLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PHIXLink(){
if (getElement_PHIXLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PHIXLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PHIXLink()==null) return null;
}
PHIXLink.isDisplayed();
return PHIXLink;
}

public WebElement verifyEnabled_PHIXLink() throws Exception {
try{
PHIXLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PHIXLink.isEnabled()) {
throw new Exception("PHIXLink is not Enabled");
}
return PHIXLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PHIXLink(){
try{
return waitForObject(this.PAGE, "PHIXLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PHIXLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PHIXLink).perform();
PHIXLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InventoryButton(){
InventoryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InventoryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryButton).click(InventoryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InventoryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventoryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_InventoryButton(String attributeName, String expectedValue){
if(InventoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventoryButton(){
if (getElement_InventoryButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "InventoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_InventoryButton()==null) return null;
}
InventoryButton.isDisplayed();
return InventoryButton;
}

public WebElement verifyEnabled_InventoryButton() throws Exception {
try{
InventoryButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!InventoryButton.isEnabled()) {
throw new Exception("InventoryButton is not Enabled");
}
return InventoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventoryButton(){
try{
return waitForObject(this.PAGE, "InventoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ImmunizationButton(){
ImmunizationButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationButton).click(ImmunizationButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ImmunizationButton(String attributeName, String expectedValue){
if(ImmunizationButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationButton(){
if (getElement_ImmunizationButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ImmunizationButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ImmunizationButton()==null) return null;
}
ImmunizationButton.isDisplayed();
return ImmunizationButton;
}

public WebElement verifyEnabled_ImmunizationButton() throws Exception {
try{
ImmunizationButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ImmunizationButton.isEnabled()) {
throw new Exception("ImmunizationButton is not Enabled");
}
return ImmunizationButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationButton(){
try{
return waitForObject(this.PAGE, "ImmunizationButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_OIIDPINToolLink(){
OIIDPINToolLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OIIDPINToolLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OIIDPINToolLink).click(OIIDPINToolLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OIIDPINToolLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OIIDPINToolLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_OIIDPINToolLink(){
return OIIDPINToolLink.getText();
}

public void assertText_OIIDPINToolLink(String expectedValue){
Assert.assertEquals(expectedValue, OIIDPINToolLink.getText());
}

public boolean verifyText_OIIDPINToolLink(String expectedValue){
if(OIIDPINToolLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OIIDPINToolLink(String attributeName, String expectedValue){
if(OIIDPINToolLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OIIDPINToolLink(){
if (getElement_OIIDPINToolLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "OIIDPINToolLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_OIIDPINToolLink()==null) return null;
}
OIIDPINToolLink.isDisplayed();
return OIIDPINToolLink;
}

public WebElement verifyEnabled_OIIDPINToolLink() throws Exception {
try{
OIIDPINToolLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!OIIDPINToolLink.isEnabled()) {
throw new Exception("OIIDPINToolLink is not Enabled");
}
return OIIDPINToolLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OIIDPINToolLink(){
try{
return waitForObject(this.PAGE, "OIIDPINToolLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OIIDPINToolLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OIIDPINToolLink).perform();
OIIDPINToolLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_STIXLink(){
STIXLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_STIXLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(STIXLink).click(STIXLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_STIXLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", STIXLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_STIXLink(){
return STIXLink.getText();
}

public void assertText_STIXLink(String expectedValue){
Assert.assertEquals(expectedValue, STIXLink.getText());
}

public boolean verifyText_STIXLink(String expectedValue){
if(STIXLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_STIXLink(String attributeName, String expectedValue){
if(STIXLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_STIXLink(){
if (getElement_STIXLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "STIXLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_STIXLink()==null) return null;
}
STIXLink.isDisplayed();
return STIXLink;
}

public WebElement verifyEnabled_STIXLink() throws Exception {
try{
STIXLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!STIXLink.isEnabled()) {
throw new Exception("STIXLink is not Enabled");
}
return STIXLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_STIXLink(){
try{
return waitForObject(this.PAGE, "STIXLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_STIXLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(STIXLink).perform();
STIXLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SDLWebElement(){
SDLWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SDLWebElement(){
return SDLWebElement.getText();
}

public void assertText_SDLWebElement(String expectedValue){
Assert.assertEquals(expectedValue, SDLWebElement.getText());
}

public boolean verifyText_SDLWebElement(String expectedValue){
if(SDLWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SDLWebElement(String attributeName, String expectedValue){
if(SDLWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SDLWebElement(){
if (getElement_SDLWebElement() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SDLWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SDLWebElement()==null) return null;
}
SDLWebElement.isDisplayed();
return SDLWebElement;
}

public WebElement verifyEnabled_SDLWebElement() throws Exception {
try{
SDLWebElement.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SDLWebElement.isEnabled()) {
throw new Exception("SDLWebElement is not Enabled");
}
return SDLWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SDLWebElement(){
try{
return waitForObject(this.PAGE, "SDLWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_WorkloadButton(){
WorkloadButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_WorkloadButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(WorkloadButton).click(WorkloadButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_WorkloadButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", WorkloadButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_WorkloadButton(String attributeName, String expectedValue){
if(WorkloadButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WorkloadButton(){
if (getElement_WorkloadButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "WorkloadButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_WorkloadButton()==null) return null;
}
WorkloadButton.isDisplayed();
return WorkloadButton;
}

public WebElement verifyEnabled_WorkloadButton() throws Exception {
try{
WorkloadButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!WorkloadButton.isEnabled()) {
throw new Exception("WorkloadButton is not Enabled");
}
return WorkloadButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WorkloadButton(){
try{
return waitForObject(this.PAGE, "WorkloadButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReportingButton(){
ReportingButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReportingButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReportingButton).click(ReportingButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReportingButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportingButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReportingButton(String attributeName, String expectedValue){
if(ReportingButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportingButton(){
if (getElement_ReportingButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReportingButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReportingButton()==null) return null;
}
ReportingButton.isDisplayed();
return ReportingButton;
}

public WebElement verifyEnabled_ReportingButton() throws Exception {
try{
ReportingButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReportingButton.isEnabled()) {
throw new Exception("ReportingButton is not Enabled");
}
return ReportingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportingButton(){
try{
return waitForObject(this.PAGE, "ReportingButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DocMngtButton(){
DocMngtButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DocMngtButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DocMngtButton).click(DocMngtButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DocMngtButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DocMngtButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DocMngtButton(String attributeName, String expectedValue){
if(DocMngtButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DocMngtButton(){
if (getElement_DocMngtButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DocMngtButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DocMngtButton()==null) return null;
}
DocMngtButton.isDisplayed();
return DocMngtButton;
}

public WebElement verifyEnabled_DocMngtButton() throws Exception {
try{
DocMngtButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DocMngtButton.isEnabled()) {
throw new Exception("DocMngtButton is not Enabled");
}
return DocMngtButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DocMngtButton(){
try{
return waitForObject(this.PAGE, "DocMngtButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ScreenFlowButton(){
ScreenFlowButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ScreenFlowButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ScreenFlowButton).click(ScreenFlowButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ScreenFlowButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScreenFlowButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ScreenFlowButton(String attributeName, String expectedValue){
if(ScreenFlowButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreenFlowButton(){
if (getElement_ScreenFlowButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ScreenFlowButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ScreenFlowButton()==null) return null;
}
ScreenFlowButton.isDisplayed();
return ScreenFlowButton;
}

public WebElement verifyEnabled_ScreenFlowButton() throws Exception {
try{
ScreenFlowButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ScreenFlowButton.isEnabled()) {
throw new Exception("ScreenFlowButton is not Enabled");
}
return ScreenFlowButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreenFlowButton(){
try{
return waitForObject(this.PAGE, "ScreenFlowButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HelpTopLink(){
HelpTopLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HelpTopLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HelpTopLink).click(HelpTopLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HelpTopLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HelpTopLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HelpTopLink(){
return HelpTopLink.getText();
}

public void assertText_HelpTopLink(String expectedValue){
Assert.assertEquals(expectedValue, HelpTopLink.getText());
}

public boolean verifyText_HelpTopLink(String expectedValue){
if(HelpTopLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HelpTopLink(String attributeName, String expectedValue){
if(HelpTopLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HelpTopLink(){
if (getElement_HelpTopLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HelpTopLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HelpTopLink()==null) return null;
}
HelpTopLink.isDisplayed();
return HelpTopLink;
}

public WebElement verifyEnabled_HelpTopLink() throws Exception {
try{
HelpTopLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HelpTopLink.isEnabled()) {
throw new Exception("HelpTopLink is not Enabled");
}
return HelpTopLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HelpTopLink(){
try{
return waitForObject(this.PAGE, "HelpTopLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HelpTopLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HelpTopLink).perform();
HelpTopLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsTopLink(){
ContactUsTopLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsTopLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsTopLink).click(ContactUsTopLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsTopLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContactUsTopLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ContactUsTopLink(){
return ContactUsTopLink.getText();
}

public void assertText_ContactUsTopLink(String expectedValue){
Assert.assertEquals(expectedValue, ContactUsTopLink.getText());
}

public boolean verifyText_ContactUsTopLink(String expectedValue){
if(ContactUsTopLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactUsTopLink(String attributeName, String expectedValue){
if(ContactUsTopLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactUsTopLink(){
if (getElement_ContactUsTopLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ContactUsTopLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ContactUsTopLink()==null) return null;
}
ContactUsTopLink.isDisplayed();
return ContactUsTopLink;
}

public WebElement verifyEnabled_ContactUsTopLink() throws Exception {
try{
ContactUsTopLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ContactUsTopLink.isEnabled()) {
throw new Exception("ContactUsTopLink is not Enabled");
}
return ContactUsTopLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContactUsTopLink(){
try{
return waitForObject(this.PAGE, "ContactUsTopLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactUsTopLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsTopLink).perform();
ContactUsTopLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HelpDeskLink(){
HelpDeskLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HelpDeskLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HelpDeskLink).click(HelpDeskLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HelpDeskLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HelpDeskLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HelpDeskLink(){
return HelpDeskLink.getText();
}

public void assertText_HelpDeskLink(String expectedValue){
Assert.assertEquals(expectedValue, HelpDeskLink.getText());
}

public boolean verifyText_HelpDeskLink(String expectedValue){
if(HelpDeskLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HelpDeskLink(String attributeName, String expectedValue){
if(HelpDeskLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HelpDeskLink(){
if (getElement_HelpDeskLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HelpDeskLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HelpDeskLink()==null) return null;
}
HelpDeskLink.isDisplayed();
return HelpDeskLink;
}

public WebElement verifyEnabled_HelpDeskLink() throws Exception {
try{
HelpDeskLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HelpDeskLink.isEnabled()) {
throw new Exception("HelpDeskLink is not Enabled");
}
return HelpDeskLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HelpDeskLink(){
try{
return waitForObject(this.PAGE, "HelpDeskLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HelpDeskLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HelpDeskLink).perform();
HelpDeskLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsBottomLink(){
ContactUsBottomLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsBottomLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsBottomLink).click(ContactUsBottomLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsBottomLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContactUsBottomLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ContactUsBottomLink(){
return ContactUsBottomLink.getText();
}

public void assertText_ContactUsBottomLink(String expectedValue){
Assert.assertEquals(expectedValue, ContactUsBottomLink.getText());
}

public boolean verifyText_ContactUsBottomLink(String expectedValue){
if(ContactUsBottomLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactUsBottomLink(String attributeName, String expectedValue){
if(ContactUsBottomLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactUsBottomLink(){
if (getElement_ContactUsBottomLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ContactUsBottomLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ContactUsBottomLink()==null) return null;
}
ContactUsBottomLink.isDisplayed();
return ContactUsBottomLink;
}

public WebElement verifyEnabled_ContactUsBottomLink() throws Exception {
try{
ContactUsBottomLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ContactUsBottomLink.isEnabled()) {
throw new Exception("ContactUsBottomLink is not Enabled");
}
return ContactUsBottomLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContactUsBottomLink(){
try{
return waitForObject(this.PAGE, "ContactUsBottomLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactUsBottomLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsBottomLink).perform();
ContactUsBottomLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel(){
PageTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).click(PageTitleLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PageTitleLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PageTitleLabel(){
return PageTitleLabel.getText();
}

public void assertText_PageTitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, PageTitleLabel.getText());
}

public boolean verifyText_PageTitleLabel(String expectedValue){
if(PageTitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PageTitleLabel(String attributeName, String expectedValue){
if(PageTitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PageTitleLabel(){
if (getElement_PageTitleLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PageTitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PageTitleLabel()==null) return null;
}
PageTitleLabel.isDisplayed();
return PageTitleLabel;
}

public WebElement verifyEnabled_PageTitleLabel() throws Exception {
try{
PageTitleLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PageTitleLabel.isEnabled()) {
throw new Exception("PageTitleLabel is not Enabled");
}
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PageTitleLabel(){
try{
return waitForObject(this.PAGE, "PageTitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PageTitleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).perform();
PageTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DashBoardVersionLabel(){
DashBoardVersionLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DashBoardVersionLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DashBoardVersionLabel).click(DashBoardVersionLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DashBoardVersionLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DashBoardVersionLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_DashBoardVersionLabel(){
return DashBoardVersionLabel.getText();
}

public void assertText_DashBoardVersionLabel(String expectedValue){
Assert.assertEquals(expectedValue, DashBoardVersionLabel.getText());
}

public boolean verifyText_DashBoardVersionLabel(String expectedValue){
if(DashBoardVersionLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DashBoardVersionLabel(String attributeName, String expectedValue){
if(DashBoardVersionLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DashBoardVersionLabel(){
if (getElement_DashBoardVersionLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DashBoardVersionLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DashBoardVersionLabel()==null) return null;
}
DashBoardVersionLabel.isDisplayed();
return DashBoardVersionLabel;
}

public WebElement verifyEnabled_DashBoardVersionLabel() throws Exception {
try{
DashBoardVersionLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DashBoardVersionLabel.isEnabled()) {
throw new Exception("DashBoardVersionLabel is not Enabled");
}
return DashBoardVersionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DashBoardVersionLabel(){
try{
return waitForObject(this.PAGE, "DashBoardVersionLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DashBoardVersionLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DashBoardVersionLabel).perform();
DashBoardVersionLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CalendarWebElement(){
CalendarWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CalendarWebElement(){
return CalendarWebElement.getText();
}

public void assertText_CalendarWebElement(String expectedValue){
Assert.assertEquals(expectedValue, CalendarWebElement.getText());
}

public boolean verifyText_CalendarWebElement(String expectedValue){
if(CalendarWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CalendarWebElement(String attributeName, String expectedValue){
if(CalendarWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CalendarWebElement(){
if (getElement_CalendarWebElement() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CalendarWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CalendarWebElement()==null) return null;
}
CalendarWebElement.isDisplayed();
return CalendarWebElement;
}

public WebElement verifyEnabled_CalendarWebElement() throws Exception {
try{
CalendarWebElement.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CalendarWebElement.isEnabled()) {
throw new Exception("CalendarWebElement is not Enabled");
}
return CalendarWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CalendarWebElement(){
try{
return waitForObject(this.PAGE, "CalendarWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_OIAAdminLink(){
OIAAdminLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OIAAdminLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OIAAdminLink).click(OIAAdminLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OIAAdminLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OIAAdminLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_OIAAdminLink(){
return OIAAdminLink.getText();
}

public void assertText_OIAAdminLink(String expectedValue){
Assert.assertEquals(expectedValue, OIAAdminLink.getText());
}

public boolean verifyText_OIAAdminLink(String expectedValue){
if(OIAAdminLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OIAAdminLink(String attributeName, String expectedValue){
if(OIAAdminLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OIAAdminLink(){
if (getElement_OIAAdminLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "OIAAdminLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_OIAAdminLink()==null) return null;
}
OIAAdminLink.isDisplayed();
return OIAAdminLink;
}

public WebElement verifyEnabled_OIAAdminLink() throws Exception {
try{
OIAAdminLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!OIAAdminLink.isEnabled()) {
throw new Exception("OIAAdminLink is not Enabled");
}
return OIAAdminLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OIAAdminLink(){
try{
return waitForObject(this.PAGE, "OIAAdminLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OIAAdminLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OIAAdminLink).perform();
OIAAdminLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "PanoramaDashboardPage [PHIXLink]";
if (verifyPresent_PHIXLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [InventoryButton]";
if (verifyPresent_InventoryButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [ImmunizationButton]";
if (verifyPresent_ImmunizationButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [OIIDPINToolLink]";
if (verifyPresent_OIIDPINToolLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [STIXLink]";
if (verifyPresent_STIXLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [SDLWebElement]";
if (verifyPresent_SDLWebElement() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [WorkloadButton]";
if (verifyPresent_WorkloadButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [ReportingButton]";
if (verifyPresent_ReportingButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [DocMngtButton]";
if (verifyPresent_DocMngtButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [ScreenFlowButton]";
if (verifyPresent_ScreenFlowButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [HelpTopLink]";
if (verifyPresent_HelpTopLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [ContactUsTopLink]";
if (verifyPresent_ContactUsTopLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [HelpDeskLink]";
if (verifyPresent_HelpDeskLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [ContactUsBottomLink]";
if (verifyPresent_ContactUsBottomLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [PageTitleLabel]";
if (verifyPresent_PageTitleLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [DashBoardVersionLabel]";
if (verifyPresent_DashBoardVersionLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [CalendarWebElement]";
if (verifyPresent_CalendarWebElement() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [OIAAdminLink]";
if (verifyPresent_OIAAdminLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
