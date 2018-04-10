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
public class PanoramaDashboardPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='referenceLinks']/a[text()=' Public Health Information Exchange']")
private WebElement PHIXLink;

@FindBy(how=How.XPATH, using=".//*[@id='referenceLinks']/a[text()='Ontario Immunization ID (OIID) PIN Tool']")
private WebElement OIIDPINToolLink;

@FindBy(how=How.XPATH, using=".//*[@id='referenceLinks']/a[text()='STIX']")
private WebElement STIXLink;

@FindBy(how=How.XPATH, using=".//a[text()='Inventory']")
private WebElement InventoryButton;

@FindBy(how=How.XPATH, using=".//a[text()='Immunization']")
private WebElement ImmunizationButton;

@FindBy(how=How.XPATH, using=".//*[@id='SDL']")
private WebElement SDLWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='Workload']")
private WebElement WorkloadButton;

@FindBy(how=How.XPATH, using=".//*[@id='Reporting']")
private WebElement ReportingButton;

@FindBy(how=How.XPATH, using=".//*[@id='DocMngt']")
private WebElement DocMngtButton;

@FindBy(how=How.XPATH, using=".//*[@id='ScreenFlow']")
private WebElement ScreenFlowButton;

@FindBy(how=How.XPATH, using=".//*[@id='EPHStopNav']/table[2]/tbody/tr/td[1]/a")
private WebElement HelpTopLink;
private String defaultvalue_HelpTopLink = "Help";
public String defaultvalue_HelpTopLink (){
return defaultvalue_HelpTopLink;
}


@FindBy(how=How.XPATH, using=".//*[@id='EPHStopNav']/table[2]/tbody/tr/td[2]/a")
private WebElement ContactUsTopLink;
private String defaultvalue_ContactUsTopLink = "Contact Us";
public String defaultvalue_ContactUsTopLink (){
return defaultvalue_ContactUsTopLink;
}


@FindBy(how=How.XPATH, using=".//*[@id='pageForm']/table/tbody/tr[1]/td[1]/table/tbody/tr/td/table/tbody/tr[6]/td/table/tbody/tr[1]/td[2]/a")
private WebElement HelpDeskLink;
private String defaultvalue_HelpDeskLink = "Help Desk";
public String defaultvalue_HelpDeskLink (){
return defaultvalue_HelpDeskLink;
}


@FindBy(how=How.XPATH, using=".//*[@id='footer_gray']/tbody/tr/td/div/a[1]")
private WebElement ContactUsBottomLink;
private String defaultvalue_ContactUsBottomLink = "Contact Us";
public String defaultvalue_ContactUsBottomLink (){
return defaultvalue_ContactUsBottomLink;
}


@FindBy(how=How.XPATH, using=".//*[@id='title-prov']/b")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='footer_gray']/tbody/tr/td/i/tt")
private WebElement DashBoardVersionLabel;

@FindBy(how=How.XPATH, using=".//*[@id='defaultInline']")
private WebElement CalendarWebElement;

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
try{
PHIXLink.isDisplayed();
return PHIXLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PHIXLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PHIXLink).perform();
PHIXLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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
try{
OIIDPINToolLink.isDisplayed();
return OIIDPINToolLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
STIXLink.isDisplayed();
return STIXLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_STIXLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(STIXLink).perform();
STIXLink.click();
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
try{
InventoryButton.isDisplayed();
return InventoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ImmunizationButton.isDisplayed();
return ImmunizationButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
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
try{
SDLWebElement.isDisplayed();
return SDLWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
WorkloadButton.isDisplayed();
return WorkloadButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ReportingButton.isDisplayed();
return ReportingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
DocMngtButton.isDisplayed();
return DocMngtButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ScreenFlowButton.isDisplayed();
return ScreenFlowButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
HelpTopLink.isDisplayed();
return HelpTopLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ContactUsTopLink.isDisplayed();
return ContactUsTopLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
HelpDeskLink.isDisplayed();
return HelpDeskLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ContactUsBottomLink.isDisplayed();
return ContactUsBottomLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
PageTitleLabel.isDisplayed();
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
DashBoardVersionLabel.isDisplayed();
return DashBoardVersionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
CalendarWebElement.isDisplayed();
return CalendarWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
