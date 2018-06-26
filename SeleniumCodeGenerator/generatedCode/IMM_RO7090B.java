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

public void click_StandardReportsLabel(){
StandardReportsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StandardReportsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StandardReportsLabel).click(StandardReportsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StandardReportsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StandardReportsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_StandardReportsLabel(){
if (getElement_StandardReportsLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "StandardReportsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_StandardReportsLabel()==null) return null;
}
StandardReportsLabel.isDisplayed();
return StandardReportsLabel;
}

public WebElement verifyEnabled_StandardReportsLabel() throws Exception {
try{
StandardReportsLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!StandardReportsLabel.isEnabled()) {
throw new Exception("StandardReportsLabel is not Enabled");
}
return StandardReportsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StandardReportsLabel(){
try{
return waitForObject(this.PAGE, "StandardReportsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StandardReportsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StandardReportsLabel).perform();
StandardReportsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowImmReportButton(){
ShowImmReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowImmReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShowImmReportButton).click(ShowImmReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowImmReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowImmReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowImmReportButton(String attributeName, String expectedValue){
if(ShowImmReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowImmReportButton(){
if (getElement_ShowImmReportButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ShowImmReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ShowImmReportButton()==null) return null;
}
ShowImmReportButton.isDisplayed();
return ShowImmReportButton;
}

public WebElement verifyEnabled_ShowImmReportButton() throws Exception {
try{
ShowImmReportButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ShowImmReportButton.isEnabled()) {
throw new Exception("ShowImmReportButton is not Enabled");
}
return ShowImmReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShowImmReportButton(){
try{
return waitForObject(this.PAGE, "ShowImmReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO7090BLink(){
RO7090BLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090BLink).click(RO7090BLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7090BLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO7090BLink(){
if (getElement_RO7090BLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO7090BLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO7090BLink()==null) return null;
}
RO7090BLink.isDisplayed();
return RO7090BLink;
}

public WebElement verifyEnabled_RO7090BLink() throws Exception {
try{
RO7090BLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO7090BLink.isEnabled()) {
throw new Exception("RO7090BLink is not Enabled");
}
return RO7090BLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090BLink(){
try{
return waitForObject(this.PAGE, "RO7090BLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7090BLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090BLink).perform();
RO7090BLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReportOutputRadioButton(String attributeName, String expectedValue){
if(ReportOutputRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportOutputRadioButton(){
if (getElement_ReportOutputRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReportOutputRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReportOutputRadioButton()==null) return null;
}
ReportOutputRadioButton.isDisplayed();
return ReportOutputRadioButton;
}

public WebElement verifyEnabled_ReportOutputRadioButton() throws Exception {
try{
ReportOutputRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReportOutputRadioButton.isEnabled()) {
throw new Exception("ReportOutputRadioButton is not Enabled");
}
return ReportOutputRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportOutputRadioButton(){
try{
return waitForObject(this.PAGE, "ReportOutputRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReportOutputRadioButton(){
if(!ReportOutputRadioButton.isSelected()){
ReportOutputRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public  void clear_DateFromTextBox(){
DateFromTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DateFromTextBox(){
DateFromTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DateFromTextBox(){
if (getElement_DateFromTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DateFromTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DateFromTextBox()==null) return null;
}
DateFromTextBox.isDisplayed();
return DateFromTextBox;
}

public WebElement verifyEnabled_DateFromTextBox() throws Exception {
try{
DateFromTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DateFromTextBox.isEnabled()) {
throw new Exception("DateFromTextBox is not Enabled");
}
return DateFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateFromTextBox(){
try{
return waitForObject(this.PAGE, "DateFromTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateFromTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DateFromTextBox).perform();
DateFromTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DateToTextBox(String expectedValue, long millis) throws Exception {
DateToTextBox.clear();
if(expectedValue.trim().length()>0){
DateToTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateToTextBox(){
DateToTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DateToTextBox(){
DateToTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DateToTextBox(){
if (getElement_DateToTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DateToTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DateToTextBox()==null) return null;
}
DateToTextBox.isDisplayed();
return DateToTextBox;
}

public WebElement verifyEnabled_DateToTextBox() throws Exception {
try{
DateToTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DateToTextBox.isEnabled()) {
throw new Exception("DateToTextBox is not Enabled");
}
return DateToTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateToTextBox(){
try{
return waitForObject(this.PAGE, "DateToTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateToTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DateToTextBox).perform();
DateToTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DateFromYearTextBox(String expectedValue, long millis) throws Exception {
DateFromYearTextBox.clear();
if(expectedValue.trim().length()>0){
DateFromYearTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateFromYearTextBox(){
DateFromYearTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DateFromYearTextBox(){
DateFromYearTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DateFromYearTextBox(){
if (getElement_DateFromYearTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DateFromYearTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DateFromYearTextBox()==null) return null;
}
DateFromYearTextBox.isDisplayed();
return DateFromYearTextBox;
}

public WebElement verifyEnabled_DateFromYearTextBox() throws Exception {
try{
DateFromYearTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DateFromYearTextBox.isEnabled()) {
throw new Exception("DateFromYearTextBox is not Enabled");
}
return DateFromYearTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateFromYearTextBox(){
try{
return waitForObject(this.PAGE, "DateFromYearTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateFromYearTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DateFromYearTextBox).perform();
DateFromYearTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DateFromMonthTextBox(String expectedValue, long millis) throws Exception {
DateFromMonthTextBox.clear();
if(expectedValue.trim().length()>0){
DateFromMonthTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateFromMonthTextBox(){
DateFromMonthTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DateFromMonthTextBox(){
DateFromMonthTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DateFromMonthTextBox(){
if (getElement_DateFromMonthTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DateFromMonthTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DateFromMonthTextBox()==null) return null;
}
DateFromMonthTextBox.isDisplayed();
return DateFromMonthTextBox;
}

public WebElement verifyEnabled_DateFromMonthTextBox() throws Exception {
try{
DateFromMonthTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DateFromMonthTextBox.isEnabled()) {
throw new Exception("DateFromMonthTextBox is not Enabled");
}
return DateFromMonthTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateFromMonthTextBox(){
try{
return waitForObject(this.PAGE, "DateFromMonthTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateFromMonthTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DateFromMonthTextBox).perform();
DateFromMonthTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DateFromDateTextBox(String expectedValue, long millis) throws Exception {
DateFromDateTextBox.clear();
if(expectedValue.trim().length()>0){
DateFromDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateFromDateTextBox(){
DateFromDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DateFromDateTextBox(){
DateFromDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DateFromDateTextBox(){
if (getElement_DateFromDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DateFromDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DateFromDateTextBox()==null) return null;
}
DateFromDateTextBox.isDisplayed();
return DateFromDateTextBox;
}

public WebElement verifyEnabled_DateFromDateTextBox() throws Exception {
try{
DateFromDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DateFromDateTextBox.isEnabled()) {
throw new Exception("DateFromDateTextBox is not Enabled");
}
return DateFromDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateFromDateTextBox(){
try{
return waitForObject(this.PAGE, "DateFromDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateFromDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DateFromDateTextBox).perform();
DateFromDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportButton(){
GenerateReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(GenerateReportButton).click(GenerateReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenerateReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenerateReportButton(String attributeName, String expectedValue){
if(GenerateReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenerateReportButton(){
if (getElement_GenerateReportButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "GenerateReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_GenerateReportButton()==null) return null;
}
GenerateReportButton.isDisplayed();
return GenerateReportButton;
}

public WebElement verifyEnabled_GenerateReportButton() throws Exception {
try{
GenerateReportButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!GenerateReportButton.isEnabled()) {
throw new Exception("GenerateReportButton is not Enabled");
}
return GenerateReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenerateReportButton(){
try{
return waitForObject(this.PAGE, "GenerateReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "IMM_RO7090B [StandardReportsLabel]";
if (verifyPresent_StandardReportsLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_RO7090B [ShowImmReportButton]";
if (verifyPresent_ShowImmReportButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_RO7090B [RO7090BLink]";
if (verifyPresent_RO7090BLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_RO7090B [ReportOutputRadioButton]";
if (verifyPresent_ReportOutputRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_RO7090B [DateFromTextBox]";
if (verifyPresent_DateFromTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_RO7090B [DateToTextBox]";
if (verifyPresent_DateToTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_RO7090B [DateFromYearTextBox]";
if (verifyPresent_DateFromYearTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_RO7090B [DateFromMonthTextBox]";
if (verifyPresent_DateFromMonthTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_RO7090B [DateFromDateTextBox]";
if (verifyPresent_DateFromDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_RO7090B [GenerateReportButton]";
if (verifyPresent_GenerateReportButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
