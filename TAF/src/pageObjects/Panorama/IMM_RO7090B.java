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

public class IMM_RO7090B extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.IMM_RO7090B";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = IMM_RO7090B.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StandardReportsLabel")
private WebElement StandardReportsLabel;
private String defaultvalue_StandardReportsLabel = "Reports";
public String defaultvalue_StandardReportsLabel (){
return defaultvalue_StandardReportsLabel;
}


@SearchWith (inPage = IMM_RO7090B.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShowImmReportButton")
private WebElement ShowImmReportButton;

@SearchWith (inPage = IMM_RO7090B.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7090BLink")
private WebElement RO7090BLink;

@SearchWith (inPage = IMM_RO7090B.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportOutputRadioButton")
private WebElement ReportOutputRadioButton;

@SearchWith (inPage = IMM_RO7090B.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateFromTextBox")
private WebElement DateFromTextBox;

@SearchWith (inPage = IMM_RO7090B.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateToTextBox")
private WebElement DateToTextBox;

@SearchWith (inPage = IMM_RO7090B.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateFromYearTextBox")
private WebElement DateFromYearTextBox;

@SearchWith (inPage = IMM_RO7090B.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateFromMonthTextBox")
private WebElement DateFromMonthTextBox;

@SearchWith (inPage = IMM_RO7090B.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateFromDateTextBox")
private WebElement DateFromDateTextBox;

@SearchWith (inPage = IMM_RO7090B.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenerateReportButton")
private WebElement GenerateReportButton;

public void click_StandardReportsLabel(Properties properties){
StandardReportsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StandardReportsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StandardReportsLabel).click(StandardReportsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StandardReportsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StandardReportsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StandardReportsLabel(){
return StandardReportsLabel.getText();
}

public void assertText_StandardReportsLabel(String expectedValue){
Assert.assertEquals(expectedValue, StandardReportsLabel.getText());
}

public boolean verifyText_StandardReportsLabel(String expectedValue){
if(StandardReportsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StandardReportsLabel(String attributeName, String expectedValue){
if(StandardReportsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StandardReportsLabel(WebDriver driver, Properties properties){
if (getElement_StandardReportsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_RO7090B.PAGE, "StandardReportsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StandardReportsLabel(driver, properties)==null) return null;
}
StandardReportsLabel.isDisplayed();
return StandardReportsLabel;
}

public WebElement verifyEnabled_StandardReportsLabel(Properties properties) throws Exception {
try{
StandardReportsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StandardReportsLabel.isEnabled()) {
throw new Exception("StandardReportsLabel is not Enabled");
}
return StandardReportsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StandardReportsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_RO7090B.PAGE, "StandardReportsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StandardReportsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StandardReportsLabel).perform();
StandardReportsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowImmReportButton(Properties properties){
ShowImmReportButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowImmReportButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShowImmReportButton).click(ShowImmReportButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowImmReportButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowImmReportButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowImmReportButton(String attributeName, String expectedValue){
if(ShowImmReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowImmReportButton(WebDriver driver, Properties properties){
if (getElement_ShowImmReportButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_RO7090B.PAGE, "ShowImmReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShowImmReportButton(driver, properties)==null) return null;
}
ShowImmReportButton.isDisplayed();
return ShowImmReportButton;
}

public WebElement verifyEnabled_ShowImmReportButton(Properties properties) throws Exception {
try{
ShowImmReportButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShowImmReportButton.isEnabled()) {
throw new Exception("ShowImmReportButton is not Enabled");
}
return ShowImmReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShowImmReportButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_RO7090B.PAGE, "ShowImmReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO7090BLink(Properties properties){
RO7090BLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090BLink).click(RO7090BLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7090BLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7090BLink(){
return RO7090BLink.getText();
}

public void assertText_RO7090BLink(String expectedValue){
Assert.assertEquals(expectedValue, RO7090BLink.getText());
}

public boolean verifyText_RO7090BLink(String expectedValue){
if(RO7090BLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7090BLink(String attributeName, String expectedValue){
if(RO7090BLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090BLink(WebDriver driver, Properties properties){
if (getElement_RO7090BLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_RO7090B.PAGE, "RO7090BLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7090BLink(driver, properties)==null) return null;
}
RO7090BLink.isDisplayed();
return RO7090BLink;
}

public WebElement verifyEnabled_RO7090BLink(Properties properties) throws Exception {
try{
RO7090BLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7090BLink.isEnabled()) {
throw new Exception("RO7090BLink is not Enabled");
}
return RO7090BLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090BLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_RO7090B.PAGE, "RO7090BLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7090BLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090BLink).perform();
RO7090BLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReportOutputRadioButton(String attributeName, String expectedValue){
if(ReportOutputRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportOutputRadioButton(WebDriver driver, Properties properties){
if (getElement_ReportOutputRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_RO7090B.PAGE, "ReportOutputRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReportOutputRadioButton(driver, properties)==null) return null;
}
ReportOutputRadioButton.isDisplayed();
return ReportOutputRadioButton;
}

public WebElement verifyEnabled_ReportOutputRadioButton(Properties properties) throws Exception {
try{
ReportOutputRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReportOutputRadioButton.isEnabled()) {
throw new Exception("ReportOutputRadioButton is not Enabled");
}
return ReportOutputRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportOutputRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_RO7090B.PAGE, "ReportOutputRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReportOutputRadioButton(Properties properties){
if(!ReportOutputRadioButton.isSelected()){
ReportOutputRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ReportOutputRadioButton(){
return ReportOutputRadioButton.isSelected();
}

public void fill_DateFromTextBox(String expectedValue, long millis) throws Exception {
DateFromTextBox.clear();
if(expectedValue.trim().length()>0){
DateFromTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateFromTextBox(Properties properties){
DateFromTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateFromTextBox(Properties properties){
DateFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateFromTextBox(){
return DateFromTextBox.getAttribute("value");
}

public void assertText_DateFromTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateFromTextBox.getText());
}

public boolean verifyText_DateFromTextBox(String expectedValue){
if(DateFromTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateFromTextBox(String attributeName, String expectedValue){
if(DateFromTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateFromTextBox(WebDriver driver, Properties properties){
if (getElement_DateFromTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_RO7090B.PAGE, "DateFromTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateFromTextBox(driver, properties)==null) return null;
}
DateFromTextBox.isDisplayed();
return DateFromTextBox;
}

public WebElement verifyEnabled_DateFromTextBox(Properties properties) throws Exception {
try{
DateFromTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateFromTextBox.isEnabled()) {
throw new Exception("DateFromTextBox is not Enabled");
}
return DateFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateFromTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_RO7090B.PAGE, "DateFromTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateFromTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateFromTextBox).perform();
DateFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DateToTextBox(String expectedValue, long millis) throws Exception {
DateToTextBox.clear();
if(expectedValue.trim().length()>0){
DateToTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateToTextBox(Properties properties){
DateToTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateToTextBox(Properties properties){
DateToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateToTextBox(){
return DateToTextBox.getAttribute("value");
}

public void assertText_DateToTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateToTextBox.getText());
}

public boolean verifyText_DateToTextBox(String expectedValue){
if(DateToTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateToTextBox(String attributeName, String expectedValue){
if(DateToTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateToTextBox(WebDriver driver, Properties properties){
if (getElement_DateToTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_RO7090B.PAGE, "DateToTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateToTextBox(driver, properties)==null) return null;
}
DateToTextBox.isDisplayed();
return DateToTextBox;
}

public WebElement verifyEnabled_DateToTextBox(Properties properties) throws Exception {
try{
DateToTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateToTextBox.isEnabled()) {
throw new Exception("DateToTextBox is not Enabled");
}
return DateToTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateToTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_RO7090B.PAGE, "DateToTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateToTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateToTextBox).perform();
DateToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DateFromYearTextBox(String expectedValue, long millis) throws Exception {
DateFromYearTextBox.clear();
if(expectedValue.trim().length()>0){
DateFromYearTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateFromYearTextBox(Properties properties){
DateFromYearTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateFromYearTextBox(Properties properties){
DateFromYearTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateFromYearTextBox(){
return DateFromYearTextBox.getAttribute("value");
}

public void assertText_DateFromYearTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateFromYearTextBox.getText());
}

public boolean verifyText_DateFromYearTextBox(String expectedValue){
if(DateFromYearTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateFromYearTextBox(String attributeName, String expectedValue){
if(DateFromYearTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateFromYearTextBox(WebDriver driver, Properties properties){
if (getElement_DateFromYearTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_RO7090B.PAGE, "DateFromYearTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateFromYearTextBox(driver, properties)==null) return null;
}
DateFromYearTextBox.isDisplayed();
return DateFromYearTextBox;
}

public WebElement verifyEnabled_DateFromYearTextBox(Properties properties) throws Exception {
try{
DateFromYearTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateFromYearTextBox.isEnabled()) {
throw new Exception("DateFromYearTextBox is not Enabled");
}
return DateFromYearTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateFromYearTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_RO7090B.PAGE, "DateFromYearTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateFromYearTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateFromYearTextBox).perform();
DateFromYearTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DateFromMonthTextBox(String expectedValue, long millis) throws Exception {
DateFromMonthTextBox.clear();
if(expectedValue.trim().length()>0){
DateFromMonthTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateFromMonthTextBox(Properties properties){
DateFromMonthTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateFromMonthTextBox(Properties properties){
DateFromMonthTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateFromMonthTextBox(){
return DateFromMonthTextBox.getAttribute("value");
}

public void assertText_DateFromMonthTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateFromMonthTextBox.getText());
}

public boolean verifyText_DateFromMonthTextBox(String expectedValue){
if(DateFromMonthTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateFromMonthTextBox(String attributeName, String expectedValue){
if(DateFromMonthTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateFromMonthTextBox(WebDriver driver, Properties properties){
if (getElement_DateFromMonthTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_RO7090B.PAGE, "DateFromMonthTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateFromMonthTextBox(driver, properties)==null) return null;
}
DateFromMonthTextBox.isDisplayed();
return DateFromMonthTextBox;
}

public WebElement verifyEnabled_DateFromMonthTextBox(Properties properties) throws Exception {
try{
DateFromMonthTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateFromMonthTextBox.isEnabled()) {
throw new Exception("DateFromMonthTextBox is not Enabled");
}
return DateFromMonthTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateFromMonthTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_RO7090B.PAGE, "DateFromMonthTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateFromMonthTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateFromMonthTextBox).perform();
DateFromMonthTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DateFromDateTextBox(String expectedValue, long millis) throws Exception {
DateFromDateTextBox.clear();
if(expectedValue.trim().length()>0){
DateFromDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateFromDateTextBox(Properties properties){
DateFromDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateFromDateTextBox(Properties properties){
DateFromDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateFromDateTextBox(){
return DateFromDateTextBox.getAttribute("value");
}

public void assertText_DateFromDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateFromDateTextBox.getText());
}

public boolean verifyText_DateFromDateTextBox(String expectedValue){
if(DateFromDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateFromDateTextBox(String attributeName, String expectedValue){
if(DateFromDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateFromDateTextBox(WebDriver driver, Properties properties){
if (getElement_DateFromDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_RO7090B.PAGE, "DateFromDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateFromDateTextBox(driver, properties)==null) return null;
}
DateFromDateTextBox.isDisplayed();
return DateFromDateTextBox;
}

public WebElement verifyEnabled_DateFromDateTextBox(Properties properties) throws Exception {
try{
DateFromDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateFromDateTextBox.isEnabled()) {
throw new Exception("DateFromDateTextBox is not Enabled");
}
return DateFromDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateFromDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_RO7090B.PAGE, "DateFromDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateFromDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateFromDateTextBox).perform();
DateFromDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportButton(Properties properties){
GenerateReportButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenerateReportButton).click(GenerateReportButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenerateReportButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenerateReportButton(String attributeName, String expectedValue){
if(GenerateReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenerateReportButton(WebDriver driver, Properties properties){
if (getElement_GenerateReportButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_RO7090B.PAGE, "GenerateReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenerateReportButton(driver, properties)==null) return null;
}
GenerateReportButton.isDisplayed();
return GenerateReportButton;
}

public WebElement verifyEnabled_GenerateReportButton(Properties properties) throws Exception {
try{
GenerateReportButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenerateReportButton.isEnabled()) {
throw new Exception("GenerateReportButton is not Enabled");
}
return GenerateReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenerateReportButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_RO7090B.PAGE, "GenerateReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "IMM_RO7090B [StandardReportsLabel]";
if (verifyPresent_StandardReportsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_RO7090B [ShowImmReportButton]";
if (verifyPresent_ShowImmReportButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_RO7090B [RO7090BLink]";
if (verifyPresent_RO7090BLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_RO7090B [ReportOutputRadioButton]";
if (verifyPresent_ReportOutputRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_RO7090B [DateFromTextBox]";
if (verifyPresent_DateFromTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_RO7090B [DateToTextBox]";
if (verifyPresent_DateToTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_RO7090B [DateFromYearTextBox]";
if (verifyPresent_DateFromYearTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_RO7090B [DateFromMonthTextBox]";
if (verifyPresent_DateFromMonthTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_RO7090B [DateFromDateTextBox]";
if (verifyPresent_DateFromDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_RO7090B [GenerateReportButton]";
if (verifyPresent_GenerateReportButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
