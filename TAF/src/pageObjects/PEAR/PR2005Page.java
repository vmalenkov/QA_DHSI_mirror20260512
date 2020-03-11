package pageObjects.PEAR;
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

public class PR2005Page extends  pageObjects.BasePage {

public static final String PAGE = "PEAR.PR2005Page";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_pear.json";

@SearchWith (inPage = PR2005Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TitleLabel")
private WebElement TitleLabel;

@SearchWith (inPage = PR2005Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizingAgentList")
private WebElement ImmunizingAgentList;

@SearchWith (inPage = PR2005Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizingAgentSelectAllLink")
private WebElement ImmunizingAgentSelectAllLink;

@SearchWith (inPage = PR2005Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NextButton")
private WebElement NextButton;

@SearchWith (inPage = PR2005Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdministeredDateFromTextBox")
private WebElement AdministeredDateFromTextBox;

@SearchWith (inPage = PR2005Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdministeredDateFromHidenTextBox")
private WebElement AdministeredDateFromHidenTextBox;

@SearchWith (inPage = PR2005Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdministeredDateToTextBox")
private WebElement AdministeredDateToTextBox;

@SearchWith (inPage = PR2005Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdministeredDateToHidenTextBox")
private WebElement AdministeredDateToHidenTextBox;

@SearchWith (inPage = PR2005Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OKButton")
private WebElement OKButton;

@SearchWith (inPage = PR2005Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Report_LegalFooterLabel")
private WebElement Report_LegalFooterLabel;

@SearchWith (inPage = PR2005Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Report_PR2006Link")
private WebElement Report_PR2006Link;

@SearchWith (inPage = PR2005Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BottomLink")
private WebElement BottomLink;

public void click_TitleLabel(Properties properties){
TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TitleLabel).click(TitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TitleLabel(){
return TitleLabel.getText();
}

public void assertText_TitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, TitleLabel.getText());
}

public boolean verifyText_TitleLabel(String expectedValue){
if(TitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TitleLabel(String attributeName, String expectedValue){
if(TitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TitleLabel(WebDriver driver, Properties properties){
if (getElement_TitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2005Page.PAGE, "TitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TitleLabel(driver, properties)==null) return null;
}
TitleLabel.isDisplayed();
return TitleLabel;
}

public WebElement verifyEnabled_TitleLabel(Properties properties) throws Exception {
try{
TitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TitleLabel.isEnabled()) {
throw new Exception("TitleLabel is not Enabled");
}
return TitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2005Page.PAGE, "TitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TitleLabel).perform();
TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ImmunizingAgentList(String attributeName, String expectedValue){
if(ImmunizingAgentList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizingAgentList(WebDriver driver, Properties properties){
if (getElement_ImmunizingAgentList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2005Page.PAGE, "ImmunizingAgentList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizingAgentList(driver, properties)==null) return null;
}
ImmunizingAgentList.isDisplayed();
return ImmunizingAgentList;
}

public WebElement verifyEnabled_ImmunizingAgentList(Properties properties) throws Exception {
try{
ImmunizingAgentList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizingAgentList.isEnabled()) {
throw new Exception("ImmunizingAgentList is not Enabled");
}
return ImmunizingAgentList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizingAgentList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2005Page.PAGE, "ImmunizingAgentList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ImmunizingAgentList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = ImmunizingAgentList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_ImmunizingAgentList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = ImmunizingAgentList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizingAgentSelectAllLink(Properties properties){
ImmunizingAgentSelectAllLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizingAgentSelectAllLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizingAgentSelectAllLink).click(ImmunizingAgentSelectAllLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizingAgentSelectAllLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizingAgentSelectAllLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizingAgentSelectAllLink(){
return ImmunizingAgentSelectAllLink.getText();
}

public void assertText_ImmunizingAgentSelectAllLink(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizingAgentSelectAllLink.getText());
}

public boolean verifyText_ImmunizingAgentSelectAllLink(String expectedValue){
if(ImmunizingAgentSelectAllLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizingAgentSelectAllLink(String attributeName, String expectedValue){
if(ImmunizingAgentSelectAllLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizingAgentSelectAllLink(WebDriver driver, Properties properties){
if (getElement_ImmunizingAgentSelectAllLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2005Page.PAGE, "ImmunizingAgentSelectAllLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizingAgentSelectAllLink(driver, properties)==null) return null;
}
ImmunizingAgentSelectAllLink.isDisplayed();
return ImmunizingAgentSelectAllLink;
}

public WebElement verifyEnabled_ImmunizingAgentSelectAllLink(Properties properties) throws Exception {
try{
ImmunizingAgentSelectAllLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizingAgentSelectAllLink.isEnabled()) {
throw new Exception("ImmunizingAgentSelectAllLink is not Enabled");
}
return ImmunizingAgentSelectAllLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizingAgentSelectAllLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2005Page.PAGE, "ImmunizingAgentSelectAllLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizingAgentSelectAllLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizingAgentSelectAllLink).perform();
ImmunizingAgentSelectAllLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton(Properties properties){
NextButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NextButton).click(NextButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NextButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NextButton(String attributeName, String expectedValue){
if(NextButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NextButton(WebDriver driver, Properties properties){
if (getElement_NextButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2005Page.PAGE, "NextButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NextButton(driver, properties)==null) return null;
}
NextButton.isDisplayed();
return NextButton;
}

public WebElement verifyEnabled_NextButton(Properties properties) throws Exception {
try{
NextButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NextButton.isEnabled()) {
throw new Exception("NextButton is not Enabled");
}
return NextButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NextButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2005Page.PAGE, "NextButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_AdministeredDateFromTextBox(String expectedValue, long millis) throws Exception {
AdministeredDateFromTextBox.clear();
if(expectedValue.trim().length()>0){
AdministeredDateFromTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AdministeredDateFromTextBox(Properties properties){
AdministeredDateFromTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdministeredDateFromTextBox(Properties properties){
AdministeredDateFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdministeredDateFromTextBox(){
return AdministeredDateFromTextBox.getAttribute("value");
}

public void assertText_AdministeredDateFromTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AdministeredDateFromTextBox.getText());
}

public boolean verifyText_AdministeredDateFromTextBox(String expectedValue){
if(AdministeredDateFromTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdministeredDateFromTextBox(String attributeName, String expectedValue){
if(AdministeredDateFromTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdministeredDateFromTextBox(WebDriver driver, Properties properties){
if (getElement_AdministeredDateFromTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2005Page.PAGE, "AdministeredDateFromTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdministeredDateFromTextBox(driver, properties)==null) return null;
}
AdministeredDateFromTextBox.isDisplayed();
return AdministeredDateFromTextBox;
}

public WebElement verifyEnabled_AdministeredDateFromTextBox(Properties properties) throws Exception {
try{
AdministeredDateFromTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdministeredDateFromTextBox.isEnabled()) {
throw new Exception("AdministeredDateFromTextBox is not Enabled");
}
return AdministeredDateFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdministeredDateFromTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2005Page.PAGE, "AdministeredDateFromTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdministeredDateFromTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdministeredDateFromTextBox).perform();
AdministeredDateFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AdministeredDateFromHidenTextBox(String expectedValue, long millis) throws Exception {
AdministeredDateFromHidenTextBox.clear();
if(expectedValue.trim().length()>0){
AdministeredDateFromHidenTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AdministeredDateFromHidenTextBox(Properties properties){
AdministeredDateFromHidenTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdministeredDateFromHidenTextBox(Properties properties){
AdministeredDateFromHidenTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdministeredDateFromHidenTextBox(){
return AdministeredDateFromHidenTextBox.getAttribute("value");
}

public void assertText_AdministeredDateFromHidenTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AdministeredDateFromHidenTextBox.getText());
}

public boolean verifyText_AdministeredDateFromHidenTextBox(String expectedValue){
if(AdministeredDateFromHidenTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdministeredDateFromHidenTextBox(String attributeName, String expectedValue){
if(AdministeredDateFromHidenTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdministeredDateFromHidenTextBox(WebDriver driver, Properties properties){
if (getElement_AdministeredDateFromHidenTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2005Page.PAGE, "AdministeredDateFromHidenTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdministeredDateFromHidenTextBox(driver, properties)==null) return null;
}
AdministeredDateFromHidenTextBox.isDisplayed();
return AdministeredDateFromHidenTextBox;
}

public WebElement verifyEnabled_AdministeredDateFromHidenTextBox(Properties properties) throws Exception {
try{
AdministeredDateFromHidenTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdministeredDateFromHidenTextBox.isEnabled()) {
throw new Exception("AdministeredDateFromHidenTextBox is not Enabled");
}
return AdministeredDateFromHidenTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdministeredDateFromHidenTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2005Page.PAGE, "AdministeredDateFromHidenTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdministeredDateFromHidenTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdministeredDateFromHidenTextBox).perform();
AdministeredDateFromHidenTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AdministeredDateToTextBox(String expectedValue, long millis) throws Exception {
AdministeredDateToTextBox.clear();
if(expectedValue.trim().length()>0){
AdministeredDateToTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AdministeredDateToTextBox(Properties properties){
AdministeredDateToTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdministeredDateToTextBox(Properties properties){
AdministeredDateToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdministeredDateToTextBox(){
return AdministeredDateToTextBox.getAttribute("value");
}

public void assertText_AdministeredDateToTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AdministeredDateToTextBox.getText());
}

public boolean verifyText_AdministeredDateToTextBox(String expectedValue){
if(AdministeredDateToTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdministeredDateToTextBox(String attributeName, String expectedValue){
if(AdministeredDateToTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdministeredDateToTextBox(WebDriver driver, Properties properties){
if (getElement_AdministeredDateToTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2005Page.PAGE, "AdministeredDateToTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdministeredDateToTextBox(driver, properties)==null) return null;
}
AdministeredDateToTextBox.isDisplayed();
return AdministeredDateToTextBox;
}

public WebElement verifyEnabled_AdministeredDateToTextBox(Properties properties) throws Exception {
try{
AdministeredDateToTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdministeredDateToTextBox.isEnabled()) {
throw new Exception("AdministeredDateToTextBox is not Enabled");
}
return AdministeredDateToTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdministeredDateToTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2005Page.PAGE, "AdministeredDateToTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdministeredDateToTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdministeredDateToTextBox).perform();
AdministeredDateToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AdministeredDateToHidenTextBox(String expectedValue, long millis) throws Exception {
AdministeredDateToHidenTextBox.clear();
if(expectedValue.trim().length()>0){
AdministeredDateToHidenTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AdministeredDateToHidenTextBox(Properties properties){
AdministeredDateToHidenTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdministeredDateToHidenTextBox(Properties properties){
AdministeredDateToHidenTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdministeredDateToHidenTextBox(){
return AdministeredDateToHidenTextBox.getAttribute("value");
}

public void assertText_AdministeredDateToHidenTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AdministeredDateToHidenTextBox.getText());
}

public boolean verifyText_AdministeredDateToHidenTextBox(String expectedValue){
if(AdministeredDateToHidenTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdministeredDateToHidenTextBox(String attributeName, String expectedValue){
if(AdministeredDateToHidenTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdministeredDateToHidenTextBox(WebDriver driver, Properties properties){
if (getElement_AdministeredDateToHidenTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2005Page.PAGE, "AdministeredDateToHidenTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdministeredDateToHidenTextBox(driver, properties)==null) return null;
}
AdministeredDateToHidenTextBox.isDisplayed();
return AdministeredDateToHidenTextBox;
}

public WebElement verifyEnabled_AdministeredDateToHidenTextBox(Properties properties) throws Exception {
try{
AdministeredDateToHidenTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdministeredDateToHidenTextBox.isEnabled()) {
throw new Exception("AdministeredDateToHidenTextBox is not Enabled");
}
return AdministeredDateToHidenTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdministeredDateToHidenTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2005Page.PAGE, "AdministeredDateToHidenTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdministeredDateToHidenTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdministeredDateToHidenTextBox).perform();
AdministeredDateToHidenTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OKButton(Properties properties){
OKButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OKButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OKButton).click(OKButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OKButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OKButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_OKButton(String attributeName, String expectedValue){
if(OKButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OKButton(WebDriver driver, Properties properties){
if (getElement_OKButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2005Page.PAGE, "OKButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OKButton(driver, properties)==null) return null;
}
OKButton.isDisplayed();
return OKButton;
}

public WebElement verifyEnabled_OKButton(Properties properties) throws Exception {
try{
OKButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OKButton.isEnabled()) {
throw new Exception("OKButton is not Enabled");
}
return OKButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OKButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2005Page.PAGE, "OKButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_Report_LegalFooterLabel(Properties properties){
Report_LegalFooterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Report_LegalFooterLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Report_LegalFooterLabel).click(Report_LegalFooterLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Report_LegalFooterLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Report_LegalFooterLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Report_LegalFooterLabel(){
return Report_LegalFooterLabel.getText();
}

public void assertText_Report_LegalFooterLabel(String expectedValue){
Assert.assertEquals(expectedValue, Report_LegalFooterLabel.getText());
}

public boolean verifyText_Report_LegalFooterLabel(String expectedValue){
if(Report_LegalFooterLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Report_LegalFooterLabel(String attributeName, String expectedValue){
if(Report_LegalFooterLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Report_LegalFooterLabel(WebDriver driver, Properties properties){
if (getElement_Report_LegalFooterLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2005Page.PAGE, "Report_LegalFooterLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Report_LegalFooterLabel(driver, properties)==null) return null;
}
Report_LegalFooterLabel.isDisplayed();
return Report_LegalFooterLabel;
}

public WebElement verifyEnabled_Report_LegalFooterLabel(Properties properties) throws Exception {
try{
Report_LegalFooterLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Report_LegalFooterLabel.isEnabled()) {
throw new Exception("Report_LegalFooterLabel is not Enabled");
}
return Report_LegalFooterLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Report_LegalFooterLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2005Page.PAGE, "Report_LegalFooterLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Report_LegalFooterLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Report_LegalFooterLabel).perform();
Report_LegalFooterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Report_PR2006Link(Properties properties){
Report_PR2006Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Report_PR2006Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Report_PR2006Link).click(Report_PR2006Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Report_PR2006Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Report_PR2006Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Report_PR2006Link(){
return Report_PR2006Link.getText();
}

public void assertText_Report_PR2006Link(String expectedValue){
Assert.assertEquals(expectedValue, Report_PR2006Link.getText());
}

public boolean verifyText_Report_PR2006Link(String expectedValue){
if(Report_PR2006Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Report_PR2006Link(String attributeName, String expectedValue){
if(Report_PR2006Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Report_PR2006Link(WebDriver driver, Properties properties){
if (getElement_Report_PR2006Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2005Page.PAGE, "Report_PR2006Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Report_PR2006Link(driver, properties)==null) return null;
}
Report_PR2006Link.isDisplayed();
return Report_PR2006Link;
}

public WebElement verifyEnabled_Report_PR2006Link(Properties properties) throws Exception {
try{
Report_PR2006Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Report_PR2006Link.isEnabled()) {
throw new Exception("Report_PR2006Link is not Enabled");
}
return Report_PR2006Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Report_PR2006Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2005Page.PAGE, "Report_PR2006Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Report_PR2006Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Report_PR2006Link).perform();
Report_PR2006Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BottomLink(Properties properties){
BottomLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BottomLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BottomLink).click(BottomLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BottomLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BottomLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_BottomLink(){
return BottomLink.getText();
}

public void assertText_BottomLink(String expectedValue){
Assert.assertEquals(expectedValue, BottomLink.getText());
}

public boolean verifyText_BottomLink(String expectedValue){
if(BottomLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_BottomLink(String attributeName, String expectedValue){
if(BottomLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BottomLink(WebDriver driver, Properties properties){
if (getElement_BottomLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2005Page.PAGE, "BottomLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BottomLink(driver, properties)==null) return null;
}
BottomLink.isDisplayed();
return BottomLink;
}

public WebElement verifyEnabled_BottomLink(Properties properties) throws Exception {
try{
BottomLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BottomLink.isEnabled()) {
throw new Exception("BottomLink is not Enabled");
}
return BottomLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BottomLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2005Page.PAGE, "BottomLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_BottomLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BottomLink).perform();
BottomLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "PR2005Page [TitleLabel]";
if (verifyPresent_TitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PR2005Page [ImmunizingAgentList]";
if (verifyPresent_ImmunizingAgentList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PR2005Page [ImmunizingAgentSelectAllLink]";
if (verifyPresent_ImmunizingAgentSelectAllLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PR2005Page [NextButton]";
if (verifyPresent_NextButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
