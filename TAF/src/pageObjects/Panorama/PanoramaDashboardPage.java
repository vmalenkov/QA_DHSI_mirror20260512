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

public void click_PHIXLink(Properties properties){
PHIXLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PHIXLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PHIXLink).click(PHIXLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PHIXLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PHIXLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PHIXLink(WebDriver driver, Properties properties){
if (getElement_PHIXLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaDashboardPage.PAGE, "PHIXLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PHIXLink(driver, properties)==null) return null;
}
PHIXLink.isDisplayed();
return PHIXLink;
}

public WebElement verifyEnabled_PHIXLink(Properties properties) throws Exception {
try{
PHIXLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PHIXLink.isEnabled()) {
throw new Exception("PHIXLink is not Enabled");
}
return PHIXLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PHIXLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaDashboardPage.PAGE, "PHIXLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PHIXLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PHIXLink).perform();
PHIXLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryButton(Properties properties){
InventoryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryButton).click(InventoryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventoryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_InventoryButton(String attributeName, String expectedValue){
if(InventoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventoryButton(WebDriver driver, Properties properties){
if (getElement_InventoryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaDashboardPage.PAGE, "InventoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InventoryButton(driver, properties)==null) return null;
}
InventoryButton.isDisplayed();
return InventoryButton;
}

public WebElement verifyEnabled_InventoryButton(Properties properties) throws Exception {
try{
InventoryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InventoryButton.isEnabled()) {
throw new Exception("InventoryButton is not Enabled");
}
return InventoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventoryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaDashboardPage.PAGE, "InventoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ImmunizationButton(Properties properties){
ImmunizationButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationButton).click(ImmunizationButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ImmunizationButton(String attributeName, String expectedValue){
if(ImmunizationButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationButton(WebDriver driver, Properties properties){
if (getElement_ImmunizationButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaDashboardPage.PAGE, "ImmunizationButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizationButton(driver, properties)==null) return null;
}
ImmunizationButton.isDisplayed();
return ImmunizationButton;
}

public WebElement verifyEnabled_ImmunizationButton(Properties properties) throws Exception {
try{
ImmunizationButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizationButton.isEnabled()) {
throw new Exception("ImmunizationButton is not Enabled");
}
return ImmunizationButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaDashboardPage.PAGE, "ImmunizationButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_OIIDPINToolLink(Properties properties){
OIIDPINToolLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OIIDPINToolLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OIIDPINToolLink).click(OIIDPINToolLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OIIDPINToolLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OIIDPINToolLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_OIIDPINToolLink(WebDriver driver, Properties properties){
if (getElement_OIIDPINToolLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaDashboardPage.PAGE, "OIIDPINToolLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OIIDPINToolLink(driver, properties)==null) return null;
}
OIIDPINToolLink.isDisplayed();
return OIIDPINToolLink;
}

public WebElement verifyEnabled_OIIDPINToolLink(Properties properties) throws Exception {
try{
OIIDPINToolLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OIIDPINToolLink.isEnabled()) {
throw new Exception("OIIDPINToolLink is not Enabled");
}
return OIIDPINToolLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OIIDPINToolLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaDashboardPage.PAGE, "OIIDPINToolLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OIIDPINToolLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OIIDPINToolLink).perform();
OIIDPINToolLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_STIXLink(Properties properties){
STIXLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_STIXLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(STIXLink).click(STIXLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_STIXLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", STIXLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_STIXLink(WebDriver driver, Properties properties){
if (getElement_STIXLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaDashboardPage.PAGE, "STIXLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_STIXLink(driver, properties)==null) return null;
}
STIXLink.isDisplayed();
return STIXLink;
}

public WebElement verifyEnabled_STIXLink(Properties properties) throws Exception {
try{
STIXLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!STIXLink.isEnabled()) {
throw new Exception("STIXLink is not Enabled");
}
return STIXLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_STIXLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaDashboardPage.PAGE, "STIXLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_STIXLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(STIXLink).perform();
STIXLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SDLWebElement(Properties properties){
SDLWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SDLWebElement(WebDriver driver, Properties properties){
if (getElement_SDLWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaDashboardPage.PAGE, "SDLWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SDLWebElement(driver, properties)==null) return null;
}
SDLWebElement.isDisplayed();
return SDLWebElement;
}

public WebElement verifyEnabled_SDLWebElement(Properties properties) throws Exception {
try{
SDLWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SDLWebElement.isEnabled()) {
throw new Exception("SDLWebElement is not Enabled");
}
return SDLWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SDLWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaDashboardPage.PAGE, "SDLWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_WorkloadButton(Properties properties){
WorkloadButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WorkloadButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WorkloadButton).click(WorkloadButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WorkloadButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", WorkloadButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_WorkloadButton(String attributeName, String expectedValue){
if(WorkloadButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WorkloadButton(WebDriver driver, Properties properties){
if (getElement_WorkloadButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaDashboardPage.PAGE, "WorkloadButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_WorkloadButton(driver, properties)==null) return null;
}
WorkloadButton.isDisplayed();
return WorkloadButton;
}

public WebElement verifyEnabled_WorkloadButton(Properties properties) throws Exception {
try{
WorkloadButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!WorkloadButton.isEnabled()) {
throw new Exception("WorkloadButton is not Enabled");
}
return WorkloadButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WorkloadButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaDashboardPage.PAGE, "WorkloadButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReportingButton(Properties properties){
ReportingButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportingButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportingButton).click(ReportingButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportingButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportingButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReportingButton(String attributeName, String expectedValue){
if(ReportingButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportingButton(WebDriver driver, Properties properties){
if (getElement_ReportingButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaDashboardPage.PAGE, "ReportingButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReportingButton(driver, properties)==null) return null;
}
ReportingButton.isDisplayed();
return ReportingButton;
}

public WebElement verifyEnabled_ReportingButton(Properties properties) throws Exception {
try{
ReportingButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReportingButton.isEnabled()) {
throw new Exception("ReportingButton is not Enabled");
}
return ReportingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportingButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaDashboardPage.PAGE, "ReportingButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DocMngtButton(Properties properties){
DocMngtButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DocMngtButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DocMngtButton).click(DocMngtButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DocMngtButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DocMngtButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DocMngtButton(String attributeName, String expectedValue){
if(DocMngtButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DocMngtButton(WebDriver driver, Properties properties){
if (getElement_DocMngtButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaDashboardPage.PAGE, "DocMngtButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DocMngtButton(driver, properties)==null) return null;
}
DocMngtButton.isDisplayed();
return DocMngtButton;
}

public WebElement verifyEnabled_DocMngtButton(Properties properties) throws Exception {
try{
DocMngtButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DocMngtButton.isEnabled()) {
throw new Exception("DocMngtButton is not Enabled");
}
return DocMngtButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DocMngtButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaDashboardPage.PAGE, "DocMngtButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ScreenFlowButton(Properties properties){
ScreenFlowButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreenFlowButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreenFlowButton).click(ScreenFlowButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreenFlowButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScreenFlowButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ScreenFlowButton(String attributeName, String expectedValue){
if(ScreenFlowButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreenFlowButton(WebDriver driver, Properties properties){
if (getElement_ScreenFlowButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaDashboardPage.PAGE, "ScreenFlowButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScreenFlowButton(driver, properties)==null) return null;
}
ScreenFlowButton.isDisplayed();
return ScreenFlowButton;
}

public WebElement verifyEnabled_ScreenFlowButton(Properties properties) throws Exception {
try{
ScreenFlowButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScreenFlowButton.isEnabled()) {
throw new Exception("ScreenFlowButton is not Enabled");
}
return ScreenFlowButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreenFlowButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaDashboardPage.PAGE, "ScreenFlowButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HelpTopLink(Properties properties){
HelpTopLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HelpTopLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HelpTopLink).click(HelpTopLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HelpTopLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HelpTopLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_HelpTopLink(WebDriver driver, Properties properties){
if (getElement_HelpTopLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaDashboardPage.PAGE, "HelpTopLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HelpTopLink(driver, properties)==null) return null;
}
HelpTopLink.isDisplayed();
return HelpTopLink;
}

public WebElement verifyEnabled_HelpTopLink(Properties properties) throws Exception {
try{
HelpTopLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HelpTopLink.isEnabled()) {
throw new Exception("HelpTopLink is not Enabled");
}
return HelpTopLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HelpTopLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaDashboardPage.PAGE, "HelpTopLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HelpTopLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HelpTopLink).perform();
HelpTopLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsTopLink(Properties properties){
ContactUsTopLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsTopLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsTopLink).click(ContactUsTopLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsTopLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContactUsTopLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ContactUsTopLink(WebDriver driver, Properties properties){
if (getElement_ContactUsTopLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaDashboardPage.PAGE, "ContactUsTopLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContactUsTopLink(driver, properties)==null) return null;
}
ContactUsTopLink.isDisplayed();
return ContactUsTopLink;
}

public WebElement verifyEnabled_ContactUsTopLink(Properties properties) throws Exception {
try{
ContactUsTopLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContactUsTopLink.isEnabled()) {
throw new Exception("ContactUsTopLink is not Enabled");
}
return ContactUsTopLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContactUsTopLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaDashboardPage.PAGE, "ContactUsTopLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactUsTopLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsTopLink).perform();
ContactUsTopLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HelpDeskLink(Properties properties){
HelpDeskLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HelpDeskLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HelpDeskLink).click(HelpDeskLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HelpDeskLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HelpDeskLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_HelpDeskLink(WebDriver driver, Properties properties){
if (getElement_HelpDeskLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaDashboardPage.PAGE, "HelpDeskLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HelpDeskLink(driver, properties)==null) return null;
}
HelpDeskLink.isDisplayed();
return HelpDeskLink;
}

public WebElement verifyEnabled_HelpDeskLink(Properties properties) throws Exception {
try{
HelpDeskLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HelpDeskLink.isEnabled()) {
throw new Exception("HelpDeskLink is not Enabled");
}
return HelpDeskLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HelpDeskLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaDashboardPage.PAGE, "HelpDeskLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HelpDeskLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HelpDeskLink).perform();
HelpDeskLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsBottomLink(Properties properties){
ContactUsBottomLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsBottomLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsBottomLink).click(ContactUsBottomLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsBottomLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContactUsBottomLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ContactUsBottomLink(WebDriver driver, Properties properties){
if (getElement_ContactUsBottomLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaDashboardPage.PAGE, "ContactUsBottomLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContactUsBottomLink(driver, properties)==null) return null;
}
ContactUsBottomLink.isDisplayed();
return ContactUsBottomLink;
}

public WebElement verifyEnabled_ContactUsBottomLink(Properties properties) throws Exception {
try{
ContactUsBottomLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContactUsBottomLink.isEnabled()) {
throw new Exception("ContactUsBottomLink is not Enabled");
}
return ContactUsBottomLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContactUsBottomLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaDashboardPage.PAGE, "ContactUsBottomLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactUsBottomLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsBottomLink).perform();
ContactUsBottomLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel(Properties properties){
PageTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).click(PageTitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PageTitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PageTitleLabel(WebDriver driver, Properties properties){
if (getElement_PageTitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaDashboardPage.PAGE, "PageTitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PageTitleLabel(driver, properties)==null) return null;
}
PageTitleLabel.isDisplayed();
return PageTitleLabel;
}

public WebElement verifyEnabled_PageTitleLabel(Properties properties) throws Exception {
try{
PageTitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PageTitleLabel.isEnabled()) {
throw new Exception("PageTitleLabel is not Enabled");
}
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PageTitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaDashboardPage.PAGE, "PageTitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PageTitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).perform();
PageTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DashBoardVersionLabel(Properties properties){
DashBoardVersionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DashBoardVersionLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DashBoardVersionLabel).click(DashBoardVersionLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DashBoardVersionLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DashBoardVersionLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DashBoardVersionLabel(WebDriver driver, Properties properties){
if (getElement_DashBoardVersionLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaDashboardPage.PAGE, "DashBoardVersionLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DashBoardVersionLabel(driver, properties)==null) return null;
}
DashBoardVersionLabel.isDisplayed();
return DashBoardVersionLabel;
}

public WebElement verifyEnabled_DashBoardVersionLabel(Properties properties) throws Exception {
try{
DashBoardVersionLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DashBoardVersionLabel.isEnabled()) {
throw new Exception("DashBoardVersionLabel is not Enabled");
}
return DashBoardVersionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DashBoardVersionLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaDashboardPage.PAGE, "DashBoardVersionLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DashBoardVersionLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DashBoardVersionLabel).perform();
DashBoardVersionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CalendarWebElement(Properties properties){
CalendarWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_CalendarWebElement(WebDriver driver, Properties properties){
if (getElement_CalendarWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaDashboardPage.PAGE, "CalendarWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CalendarWebElement(driver, properties)==null) return null;
}
CalendarWebElement.isDisplayed();
return CalendarWebElement;
}

public WebElement verifyEnabled_CalendarWebElement(Properties properties) throws Exception {
try{
CalendarWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CalendarWebElement.isEnabled()) {
throw new Exception("CalendarWebElement is not Enabled");
}
return CalendarWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CalendarWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaDashboardPage.PAGE, "CalendarWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_OIAAdminLink(Properties properties){
OIAAdminLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OIAAdminLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OIAAdminLink).click(OIAAdminLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OIAAdminLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OIAAdminLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_OIAAdminLink(WebDriver driver, Properties properties){
if (getElement_OIAAdminLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaDashboardPage.PAGE, "OIAAdminLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OIAAdminLink(driver, properties)==null) return null;
}
OIAAdminLink.isDisplayed();
return OIAAdminLink;
}

public WebElement verifyEnabled_OIAAdminLink(Properties properties) throws Exception {
try{
OIAAdminLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OIAAdminLink.isEnabled()) {
throw new Exception("OIAAdminLink is not Enabled");
}
return OIAAdminLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OIAAdminLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaDashboardPage.PAGE, "OIAAdminLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OIAAdminLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OIAAdminLink).perform();
OIAAdminLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "PanoramaDashboardPage [PHIXLink]";
if (verifyPresent_PHIXLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [InventoryButton]";
if (verifyPresent_InventoryButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [ImmunizationButton]";
if (verifyPresent_ImmunizationButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [OIIDPINToolLink]";
if (verifyPresent_OIIDPINToolLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [STIXLink]";
if (verifyPresent_STIXLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [SDLWebElement]";
if (verifyPresent_SDLWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [WorkloadButton]";
if (verifyPresent_WorkloadButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [ReportingButton]";
if (verifyPresent_ReportingButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [DocMngtButton]";
if (verifyPresent_DocMngtButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [ScreenFlowButton]";
if (verifyPresent_ScreenFlowButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [HelpTopLink]";
if (verifyPresent_HelpTopLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [ContactUsTopLink]";
if (verifyPresent_ContactUsTopLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [HelpDeskLink]";
if (verifyPresent_HelpDeskLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [ContactUsBottomLink]";
if (verifyPresent_ContactUsBottomLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [DashBoardVersionLabel]";
if (verifyPresent_DashBoardVersionLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [CalendarWebElement]";
if (verifyPresent_CalendarWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaDashboardPage [OIAAdminLink]";
if (verifyPresent_OIAAdminLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
