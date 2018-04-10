package pageObjects.Panorama;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import selenium_custom.support.pagefactory.FileBasedElementLocatorFactory;
import selenium_custom.support.pagefactory.SearchWith;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.PageFactory;
import utility.Properties;
import utility.ObjectRepository;

public class IMM_Reports extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.IMM_Reports";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StandardReportsLabel")
private WebElement StandardReportsLabel;
private String defaultvalue_StandardReportsLabel = "Reports";
public String defaultvalue_StandardReportsLabel (){
return defaultvalue_StandardReportsLabel;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShowImmReportButton")
private WebElement ShowImmReportButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenerateReportButton")
private WebElement GenerateReportButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScheduleReportButton")
private WebElement ScheduleReportButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetButton")
private WebElement ResetButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnButton")
private WebElement ReturnButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportFiltersLabel")
private WebElement ReportFiltersLabel;
private String defaultvalue_ReportFiltersLabel = "Report Filters";
public String defaultvalue_ReportFiltersLabel (){
return defaultvalue_ReportFiltersLabel;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PDFRadioButton")
private WebElement PDFRadioButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ExcelRadioButton")
private WebElement ExcelRadioButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DataRadioButton")
private WebElement DataRadioButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO10229Link")
private WebElement RO10229Link;
private String defaultvalue_RO10229Link = "RO10229-Personal Health Information access by date range";
public String defaultvalue_RO10229Link (){
return defaultvalue_RO10229Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO10229OrgTextBox")
private WebElement RO10229OrgTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO10229AccNameTextBox")
private WebElement RO10229AccNameTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO10229UserIDTextBox")
private WebElement RO10229UserIDTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO10229ClientIDTextBox")
private WebElement RO10229ClientIDTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO10229StartDateTextBox")
private WebElement RO10229StartDateTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO10229EndDateTextBox")
private WebElement RO10229EndDateTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO10229AvailableBussTextBox")
private WebElement RO10229AvailableBussTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO10229selectedBussTextBox")
private WebElement RO10229selectedBussTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO10229GroupbyLabel")
private WebElement RO10229GroupbyLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO10229GroupbyDropDown")
private WebElement RO10229GroupbyDropDown;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016Link")
private WebElement RO6016Link;
private String defaultvalue_RO6016Link = "RO6016-Alpha List by School JOrg SDL";
public String defaultvalue_RO6016Link (){
return defaultvalue_RO6016Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016BabyBirthEventLabel")
private WebElement RO6016BabyBirthEventLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016BabyBirthEventDropDown")
private WebElement RO6016BabyBirthEventDropDown;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016SDLLabel")
private WebElement RO6016SDLLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016SDLDropDown")
private WebElement RO6016SDLDropDown;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016SchoolLabel")
private WebElement RO6016SchoolLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016SchoolDropDown")
private WebElement RO6016SchoolDropDown;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016SchoolYearLabel")
private WebElement RO6016SchoolYearLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016SchoolYearDropDown")
private WebElement RO6016SchoolYearDropDown;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016GradeLabel")
private WebElement RO6016GradeLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016GradeDropDown")
private WebElement RO6016GradeDropDown;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016AvailableGenderTextBox")
private WebElement RO6016AvailableGenderTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016SelectedGenderTextBox")
private WebElement RO6016SelectedGenderTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016SelectAllGenderButton")
private WebElement RO6016SelectAllGenderButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016DOBFromTextBox")
private WebElement RO6016DOBFromTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016DOBToTextBox")
private WebElement RO6016DOBToTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016HCNLabel")
private WebElement RO6016HCNLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016HCNDropDown")
private WebElement RO6016HCNDropDown;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016StudentIDLabel")
private WebElement RO6016StudentIDLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016StudentIDDropDown")
private WebElement RO6016StudentIDDropDown;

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

public void click_ScheduleReportButton(){
ScheduleReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ScheduleReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ScheduleReportButton).click(ScheduleReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ScheduleReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScheduleReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ScheduleReportButton(String attributeName, String expectedValue){
if(ScheduleReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScheduleReportButton(){
if (getElement_ScheduleReportButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ScheduleReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ScheduleReportButton()==null) return null;
}
ScheduleReportButton.isDisplayed();
return ScheduleReportButton;
}

public WebElement verifyEnabled_ScheduleReportButton() throws Exception {
try{
ScheduleReportButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ScheduleReportButton.isEnabled()) {
throw new Exception("ScheduleReportButton is not Enabled");
}
return ScheduleReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScheduleReportButton(){
try{
return waitForObject(this.PAGE, "ScheduleReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ResetButton(){
ResetButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResetButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ResetButton).click(ResetButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResetButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetButton(String attributeName, String expectedValue){
if(ResetButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetButton(){
if (getElement_ResetButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ResetButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ResetButton()==null) return null;
}
ResetButton.isDisplayed();
return ResetButton;
}

public WebElement verifyEnabled_ResetButton() throws Exception {
try{
ResetButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ResetButton.isEnabled()) {
throw new Exception("ResetButton is not Enabled");
}
return ResetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetButton(){
try{
return waitForObject(this.PAGE, "ResetButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReturnButton(){
ReturnButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnButton).click(ReturnButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnButton(String attributeName, String expectedValue){
if(ReturnButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnButton(){
if (getElement_ReturnButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReturnButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReturnButton()==null) return null;
}
ReturnButton.isDisplayed();
return ReturnButton;
}

public WebElement verifyEnabled_ReturnButton() throws Exception {
try{
ReturnButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReturnButton.isEnabled()) {
throw new Exception("ReturnButton is not Enabled");
}
return ReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnButton(){
try{
return waitForObject(this.PAGE, "ReturnButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReportFiltersLabel(){
ReportFiltersLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReportFiltersLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReportFiltersLabel).click(ReportFiltersLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReportFiltersLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportFiltersLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ReportFiltersLabel(){
return ReportFiltersLabel.getText();
}

public void assertText_ReportFiltersLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReportFiltersLabel.getText());
}

public boolean verifyText_ReportFiltersLabel(String expectedValue){
if(ReportFiltersLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReportFiltersLabel(String attributeName, String expectedValue){
if(ReportFiltersLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportFiltersLabel(){
if (getElement_ReportFiltersLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReportFiltersLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReportFiltersLabel()==null) return null;
}
ReportFiltersLabel.isDisplayed();
return ReportFiltersLabel;
}

public WebElement verifyEnabled_ReportFiltersLabel() throws Exception {
try{
ReportFiltersLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReportFiltersLabel.isEnabled()) {
throw new Exception("ReportFiltersLabel is not Enabled");
}
return ReportFiltersLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportFiltersLabel(){
try{
return waitForObject(this.PAGE, "ReportFiltersLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReportFiltersLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReportFiltersLabel).perform();
ReportFiltersLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PDFRadioButton(String attributeName, String expectedValue){
if(PDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PDFRadioButton(){
if (getElement_PDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PDFRadioButton()==null) return null;
}
PDFRadioButton.isDisplayed();
return PDFRadioButton;
}

public WebElement verifyEnabled_PDFRadioButton() throws Exception {
try{
PDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PDFRadioButton.isEnabled()) {
throw new Exception("PDFRadioButton is not Enabled");
}
return PDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PDFRadioButton(){
try{
return waitForObject(this.PAGE, "PDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PDFRadioButton(){
if(!PDFRadioButton.isSelected()){
PDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_PDFRadioButton(){
return PDFRadioButton.isSelected();
}

public boolean verifyAttribute_ExcelRadioButton(String attributeName, String expectedValue){
if(ExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExcelRadioButton(){
if (getElement_ExcelRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ExcelRadioButton()==null) return null;
}
ExcelRadioButton.isDisplayed();
return ExcelRadioButton;
}

public WebElement verifyEnabled_ExcelRadioButton() throws Exception {
try{
ExcelRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ExcelRadioButton.isEnabled()) {
throw new Exception("ExcelRadioButton is not Enabled");
}
return ExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExcelRadioButton(){
try{
return waitForObject(this.PAGE, "ExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ExcelRadioButton(){
if(!ExcelRadioButton.isSelected()){
ExcelRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ExcelRadioButton(){
return ExcelRadioButton.isSelected();
}

public boolean verifyAttribute_DataRadioButton(String attributeName, String expectedValue){
if(DataRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DataRadioButton(){
if (getElement_DataRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DataRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DataRadioButton()==null) return null;
}
DataRadioButton.isDisplayed();
return DataRadioButton;
}

public WebElement verifyEnabled_DataRadioButton() throws Exception {
try{
DataRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DataRadioButton.isEnabled()) {
throw new Exception("DataRadioButton is not Enabled");
}
return DataRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DataRadioButton(){
try{
return waitForObject(this.PAGE, "DataRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DataRadioButton(){
if(!DataRadioButton.isSelected()){
DataRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_DataRadioButton(){
return DataRadioButton.isSelected();
}

public void click_RO10229Link(){
RO10229Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO10229Link_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229Link).click(RO10229Link).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO10229Link_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO10229Link);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO10229Link(){
return RO10229Link.getText();
}

public void assertText_RO10229Link(String expectedValue){
Assert.assertEquals(expectedValue, RO10229Link.getText());
}

public boolean verifyText_RO10229Link(String expectedValue){
if(RO10229Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO10229Link(String attributeName, String expectedValue){
if(RO10229Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO10229Link(){
if (getElement_RO10229Link() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO10229Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO10229Link()==null) return null;
}
RO10229Link.isDisplayed();
return RO10229Link;
}

public WebElement verifyEnabled_RO10229Link() throws Exception {
try{
RO10229Link.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO10229Link.isEnabled()) {
throw new Exception("RO10229Link is not Enabled");
}
return RO10229Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO10229Link(){
try{
return waitForObject(this.PAGE, "RO10229Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO10229Link(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229Link).perform();
RO10229Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO10229OrgTextBox(String expectedValue, long millis) throws Exception {
RO10229OrgTextBox.clear();
if(expectedValue.trim().length()>0){
RO10229OrgTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO10229OrgTextBox(){
RO10229OrgTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO10229OrgTextBox(){
RO10229OrgTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO10229OrgTextBox(){
return RO10229OrgTextBox.getAttribute("value");
}

public void assertText_RO10229OrgTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO10229OrgTextBox.getText());
}

public boolean verifyText_RO10229OrgTextBox(String expectedValue){
if(RO10229OrgTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO10229OrgTextBox(String attributeName, String expectedValue){
if(RO10229OrgTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO10229OrgTextBox(){
if (getElement_RO10229OrgTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO10229OrgTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO10229OrgTextBox()==null) return null;
}
RO10229OrgTextBox.isDisplayed();
return RO10229OrgTextBox;
}

public WebElement verifyEnabled_RO10229OrgTextBox() throws Exception {
try{
RO10229OrgTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO10229OrgTextBox.isEnabled()) {
throw new Exception("RO10229OrgTextBox is not Enabled");
}
return RO10229OrgTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO10229OrgTextBox(){
try{
return waitForObject(this.PAGE, "RO10229OrgTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO10229OrgTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229OrgTextBox).perform();
RO10229OrgTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO10229AccNameTextBox(String expectedValue, long millis) throws Exception {
RO10229AccNameTextBox.clear();
if(expectedValue.trim().length()>0){
RO10229AccNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO10229AccNameTextBox(){
RO10229AccNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO10229AccNameTextBox(){
RO10229AccNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO10229AccNameTextBox(){
return RO10229AccNameTextBox.getAttribute("value");
}

public void assertText_RO10229AccNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO10229AccNameTextBox.getText());
}

public boolean verifyText_RO10229AccNameTextBox(String expectedValue){
if(RO10229AccNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO10229AccNameTextBox(String attributeName, String expectedValue){
if(RO10229AccNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO10229AccNameTextBox(){
if (getElement_RO10229AccNameTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO10229AccNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO10229AccNameTextBox()==null) return null;
}
RO10229AccNameTextBox.isDisplayed();
return RO10229AccNameTextBox;
}

public WebElement verifyEnabled_RO10229AccNameTextBox() throws Exception {
try{
RO10229AccNameTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO10229AccNameTextBox.isEnabled()) {
throw new Exception("RO10229AccNameTextBox is not Enabled");
}
return RO10229AccNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO10229AccNameTextBox(){
try{
return waitForObject(this.PAGE, "RO10229AccNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO10229AccNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229AccNameTextBox).perform();
RO10229AccNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO10229UserIDTextBox(String expectedValue, long millis) throws Exception {
RO10229UserIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO10229UserIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO10229UserIDTextBox(){
RO10229UserIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO10229UserIDTextBox(){
RO10229UserIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO10229UserIDTextBox(){
return RO10229UserIDTextBox.getAttribute("value");
}

public void assertText_RO10229UserIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO10229UserIDTextBox.getText());
}

public boolean verifyText_RO10229UserIDTextBox(String expectedValue){
if(RO10229UserIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO10229UserIDTextBox(String attributeName, String expectedValue){
if(RO10229UserIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO10229UserIDTextBox(){
if (getElement_RO10229UserIDTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO10229UserIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO10229UserIDTextBox()==null) return null;
}
RO10229UserIDTextBox.isDisplayed();
return RO10229UserIDTextBox;
}

public WebElement verifyEnabled_RO10229UserIDTextBox() throws Exception {
try{
RO10229UserIDTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO10229UserIDTextBox.isEnabled()) {
throw new Exception("RO10229UserIDTextBox is not Enabled");
}
return RO10229UserIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO10229UserIDTextBox(){
try{
return waitForObject(this.PAGE, "RO10229UserIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO10229UserIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229UserIDTextBox).perform();
RO10229UserIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO10229ClientIDTextBox(String expectedValue, long millis) throws Exception {
RO10229ClientIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO10229ClientIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO10229ClientIDTextBox(){
RO10229ClientIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO10229ClientIDTextBox(){
RO10229ClientIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO10229ClientIDTextBox(){
return RO10229ClientIDTextBox.getAttribute("value");
}

public void assertText_RO10229ClientIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO10229ClientIDTextBox.getText());
}

public boolean verifyText_RO10229ClientIDTextBox(String expectedValue){
if(RO10229ClientIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO10229ClientIDTextBox(String attributeName, String expectedValue){
if(RO10229ClientIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO10229ClientIDTextBox(){
if (getElement_RO10229ClientIDTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO10229ClientIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO10229ClientIDTextBox()==null) return null;
}
RO10229ClientIDTextBox.isDisplayed();
return RO10229ClientIDTextBox;
}

public WebElement verifyEnabled_RO10229ClientIDTextBox() throws Exception {
try{
RO10229ClientIDTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO10229ClientIDTextBox.isEnabled()) {
throw new Exception("RO10229ClientIDTextBox is not Enabled");
}
return RO10229ClientIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO10229ClientIDTextBox(){
try{
return waitForObject(this.PAGE, "RO10229ClientIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO10229ClientIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229ClientIDTextBox).perform();
RO10229ClientIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO10229StartDateTextBox(String expectedValue, long millis) throws Exception {
RO10229StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO10229StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO10229StartDateTextBox(){
RO10229StartDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO10229StartDateTextBox(){
RO10229StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO10229StartDateTextBox(){
return RO10229StartDateTextBox.getAttribute("value");
}

public void assertText_RO10229StartDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO10229StartDateTextBox.getText());
}

public boolean verifyText_RO10229StartDateTextBox(String expectedValue){
if(RO10229StartDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO10229StartDateTextBox(String attributeName, String expectedValue){
if(RO10229StartDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO10229StartDateTextBox(){
if (getElement_RO10229StartDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO10229StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO10229StartDateTextBox()==null) return null;
}
RO10229StartDateTextBox.isDisplayed();
return RO10229StartDateTextBox;
}

public WebElement verifyEnabled_RO10229StartDateTextBox() throws Exception {
try{
RO10229StartDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO10229StartDateTextBox.isEnabled()) {
throw new Exception("RO10229StartDateTextBox is not Enabled");
}
return RO10229StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO10229StartDateTextBox(){
try{
return waitForObject(this.PAGE, "RO10229StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO10229StartDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229StartDateTextBox).perform();
RO10229StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO10229EndDateTextBox(String expectedValue, long millis) throws Exception {
RO10229EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO10229EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO10229EndDateTextBox(){
RO10229EndDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO10229EndDateTextBox(){
RO10229EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO10229EndDateTextBox(){
return RO10229EndDateTextBox.getAttribute("value");
}

public void assertText_RO10229EndDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO10229EndDateTextBox.getText());
}

public boolean verifyText_RO10229EndDateTextBox(String expectedValue){
if(RO10229EndDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO10229EndDateTextBox(String attributeName, String expectedValue){
if(RO10229EndDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO10229EndDateTextBox(){
if (getElement_RO10229EndDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO10229EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO10229EndDateTextBox()==null) return null;
}
RO10229EndDateTextBox.isDisplayed();
return RO10229EndDateTextBox;
}

public WebElement verifyEnabled_RO10229EndDateTextBox() throws Exception {
try{
RO10229EndDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO10229EndDateTextBox.isEnabled()) {
throw new Exception("RO10229EndDateTextBox is not Enabled");
}
return RO10229EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO10229EndDateTextBox(){
try{
return waitForObject(this.PAGE, "RO10229EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO10229EndDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229EndDateTextBox).perform();
RO10229EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO10229AvailableBussTextBox(String expectedValue, long millis) throws Exception {
RO10229AvailableBussTextBox.clear();
if(expectedValue.trim().length()>0){
RO10229AvailableBussTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO10229AvailableBussTextBox(){
RO10229AvailableBussTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO10229AvailableBussTextBox(){
RO10229AvailableBussTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO10229AvailableBussTextBox(){
return RO10229AvailableBussTextBox.getAttribute("value");
}

public void assertText_RO10229AvailableBussTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO10229AvailableBussTextBox.getText());
}

public boolean verifyText_RO10229AvailableBussTextBox(String expectedValue){
if(RO10229AvailableBussTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO10229AvailableBussTextBox(String attributeName, String expectedValue){
if(RO10229AvailableBussTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO10229AvailableBussTextBox(){
if (getElement_RO10229AvailableBussTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO10229AvailableBussTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO10229AvailableBussTextBox()==null) return null;
}
RO10229AvailableBussTextBox.isDisplayed();
return RO10229AvailableBussTextBox;
}

public WebElement verifyEnabled_RO10229AvailableBussTextBox() throws Exception {
try{
RO10229AvailableBussTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO10229AvailableBussTextBox.isEnabled()) {
throw new Exception("RO10229AvailableBussTextBox is not Enabled");
}
return RO10229AvailableBussTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO10229AvailableBussTextBox(){
try{
return waitForObject(this.PAGE, "RO10229AvailableBussTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO10229AvailableBussTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229AvailableBussTextBox).perform();
RO10229AvailableBussTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO10229selectedBussTextBox(String expectedValue, long millis) throws Exception {
RO10229selectedBussTextBox.clear();
if(expectedValue.trim().length()>0){
RO10229selectedBussTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO10229selectedBussTextBox(){
RO10229selectedBussTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO10229selectedBussTextBox(){
RO10229selectedBussTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO10229selectedBussTextBox(){
return RO10229selectedBussTextBox.getAttribute("value");
}

public void assertText_RO10229selectedBussTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO10229selectedBussTextBox.getText());
}

public boolean verifyText_RO10229selectedBussTextBox(String expectedValue){
if(RO10229selectedBussTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO10229selectedBussTextBox(String attributeName, String expectedValue){
if(RO10229selectedBussTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO10229selectedBussTextBox(){
if (getElement_RO10229selectedBussTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO10229selectedBussTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO10229selectedBussTextBox()==null) return null;
}
RO10229selectedBussTextBox.isDisplayed();
return RO10229selectedBussTextBox;
}

public WebElement verifyEnabled_RO10229selectedBussTextBox() throws Exception {
try{
RO10229selectedBussTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO10229selectedBussTextBox.isEnabled()) {
throw new Exception("RO10229selectedBussTextBox is not Enabled");
}
return RO10229selectedBussTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO10229selectedBussTextBox(){
try{
return waitForObject(this.PAGE, "RO10229selectedBussTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO10229selectedBussTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229selectedBussTextBox).perform();
RO10229selectedBussTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO10229GroupbyLabel(){
RO10229GroupbyLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO10229GroupbyLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229GroupbyLabel).click(RO10229GroupbyLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO10229GroupbyLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO10229GroupbyLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO10229GroupbyLabel(){
return RO10229GroupbyLabel.getText();
}

public void assertText_RO10229GroupbyLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO10229GroupbyLabel.getText());
}

public boolean verifyText_RO10229GroupbyLabel(String expectedValue){
if(RO10229GroupbyLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO10229GroupbyLabel(String attributeName, String expectedValue){
if(RO10229GroupbyLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO10229GroupbyLabel(){
if (getElement_RO10229GroupbyLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO10229GroupbyLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO10229GroupbyLabel()==null) return null;
}
RO10229GroupbyLabel.isDisplayed();
return RO10229GroupbyLabel;
}

public WebElement verifyEnabled_RO10229GroupbyLabel() throws Exception {
try{
RO10229GroupbyLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO10229GroupbyLabel.isEnabled()) {
throw new Exception("RO10229GroupbyLabel is not Enabled");
}
return RO10229GroupbyLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO10229GroupbyLabel(){
try{
return waitForObject(this.PAGE, "RO10229GroupbyLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO10229GroupbyLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229GroupbyLabel).perform();
RO10229GroupbyLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO10229GroupbyDropDown(String attributeName, String expectedValue){
if(RO10229GroupbyDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO10229GroupbyDropDown(){
if (getElement_RO10229GroupbyDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO10229GroupbyDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO10229GroupbyDropDown()==null) return null;
}
RO10229GroupbyDropDown.isDisplayed();
return RO10229GroupbyDropDown;
}

public WebElement verifyEnabled_RO10229GroupbyDropDown() throws Exception {
try{
RO10229GroupbyDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO10229GroupbyDropDown.isEnabled()) {
throw new Exception("RO10229GroupbyDropDown is not Enabled");
}
return RO10229GroupbyDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO10229GroupbyDropDown(){
try{
return waitForObject(this.PAGE, "RO10229GroupbyDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO10229GroupbyDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (RO10229GroupbyDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_RO10229GroupbyDropDown(String inputdata){
new Select (RO10229GroupbyDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_RO10229GroupbyDropDown(){
return new Select (RO10229GroupbyDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_RO10229GroupbyDropDown(){
return new Select (RO10229GroupbyDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_RO6016Link(){
RO6016Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016Link_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016Link).click(RO6016Link).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016Link_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016Link);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016Link(){
return RO6016Link.getText();
}

public void assertText_RO6016Link(String expectedValue){
Assert.assertEquals(expectedValue, RO6016Link.getText());
}

public boolean verifyText_RO6016Link(String expectedValue){
if(RO6016Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016Link(String attributeName, String expectedValue){
if(RO6016Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016Link(){
if (getElement_RO6016Link() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016Link()==null) return null;
}
RO6016Link.isDisplayed();
return RO6016Link;
}

public WebElement verifyEnabled_RO6016Link() throws Exception {
try{
RO6016Link.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016Link.isEnabled()) {
throw new Exception("RO6016Link is not Enabled");
}
return RO6016Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016Link(){
try{
return waitForObject(this.PAGE, "RO6016Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016Link(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016Link).perform();
RO6016Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016BabyBirthEventLabel(){
RO6016BabyBirthEventLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016BabyBirthEventLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016BabyBirthEventLabel).click(RO6016BabyBirthEventLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016BabyBirthEventLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016BabyBirthEventLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016BabyBirthEventLabel(){
return RO6016BabyBirthEventLabel.getText();
}

public void assertText_RO6016BabyBirthEventLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6016BabyBirthEventLabel.getText());
}

public boolean verifyText_RO6016BabyBirthEventLabel(String expectedValue){
if(RO6016BabyBirthEventLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016BabyBirthEventLabel(String attributeName, String expectedValue){
if(RO6016BabyBirthEventLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016BabyBirthEventLabel(){
if (getElement_RO6016BabyBirthEventLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016BabyBirthEventLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016BabyBirthEventLabel()==null) return null;
}
RO6016BabyBirthEventLabel.isDisplayed();
return RO6016BabyBirthEventLabel;
}

public WebElement verifyEnabled_RO6016BabyBirthEventLabel() throws Exception {
try{
RO6016BabyBirthEventLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016BabyBirthEventLabel.isEnabled()) {
throw new Exception("RO6016BabyBirthEventLabel is not Enabled");
}
return RO6016BabyBirthEventLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016BabyBirthEventLabel(){
try{
return waitForObject(this.PAGE, "RO6016BabyBirthEventLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016BabyBirthEventLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016BabyBirthEventLabel).perform();
RO6016BabyBirthEventLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6016BabyBirthEventDropDown(String attributeName, String expectedValue){
if(RO6016BabyBirthEventDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016BabyBirthEventDropDown(){
if (getElement_RO6016BabyBirthEventDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016BabyBirthEventDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016BabyBirthEventDropDown()==null) return null;
}
RO6016BabyBirthEventDropDown.isDisplayed();
return RO6016BabyBirthEventDropDown;
}

public WebElement verifyEnabled_RO6016BabyBirthEventDropDown() throws Exception {
try{
RO6016BabyBirthEventDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016BabyBirthEventDropDown.isEnabled()) {
throw new Exception("RO6016BabyBirthEventDropDown is not Enabled");
}
return RO6016BabyBirthEventDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016BabyBirthEventDropDown(){
try{
return waitForObject(this.PAGE, "RO6016BabyBirthEventDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6016BabyBirthEventDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (RO6016BabyBirthEventDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_RO6016BabyBirthEventDropDown(String inputdata){
new Select (RO6016BabyBirthEventDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_RO6016BabyBirthEventDropDown(){
return new Select (RO6016BabyBirthEventDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_RO6016BabyBirthEventDropDown(){
return new Select (RO6016BabyBirthEventDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_RO6016SDLLabel(){
RO6016SDLLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016SDLLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016SDLLabel).click(RO6016SDLLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016SDLLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016SDLLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016SDLLabel(){
return RO6016SDLLabel.getText();
}

public void assertText_RO6016SDLLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6016SDLLabel.getText());
}

public boolean verifyText_RO6016SDLLabel(String expectedValue){
if(RO6016SDLLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016SDLLabel(String attributeName, String expectedValue){
if(RO6016SDLLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016SDLLabel(){
if (getElement_RO6016SDLLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016SDLLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016SDLLabel()==null) return null;
}
RO6016SDLLabel.isDisplayed();
return RO6016SDLLabel;
}

public WebElement verifyEnabled_RO6016SDLLabel() throws Exception {
try{
RO6016SDLLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016SDLLabel.isEnabled()) {
throw new Exception("RO6016SDLLabel is not Enabled");
}
return RO6016SDLLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016SDLLabel(){
try{
return waitForObject(this.PAGE, "RO6016SDLLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016SDLLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016SDLLabel).perform();
RO6016SDLLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6016SDLDropDown(String attributeName, String expectedValue){
if(RO6016SDLDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016SDLDropDown(){
if (getElement_RO6016SDLDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016SDLDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016SDLDropDown()==null) return null;
}
RO6016SDLDropDown.isDisplayed();
return RO6016SDLDropDown;
}

public WebElement verifyEnabled_RO6016SDLDropDown() throws Exception {
try{
RO6016SDLDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016SDLDropDown.isEnabled()) {
throw new Exception("RO6016SDLDropDown is not Enabled");
}
return RO6016SDLDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016SDLDropDown(){
try{
return waitForObject(this.PAGE, "RO6016SDLDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6016SDLDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (RO6016SDLDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_RO6016SDLDropDown(String inputdata){
new Select (RO6016SDLDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_RO6016SDLDropDown(){
return new Select (RO6016SDLDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_RO6016SDLDropDown(){
return new Select (RO6016SDLDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_RO6016SchoolLabel(){
RO6016SchoolLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016SchoolLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016SchoolLabel).click(RO6016SchoolLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016SchoolLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016SchoolLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016SchoolLabel(){
return RO6016SchoolLabel.getText();
}

public void assertText_RO6016SchoolLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6016SchoolLabel.getText());
}

public boolean verifyText_RO6016SchoolLabel(String expectedValue){
if(RO6016SchoolLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016SchoolLabel(String attributeName, String expectedValue){
if(RO6016SchoolLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016SchoolLabel(){
if (getElement_RO6016SchoolLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016SchoolLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016SchoolLabel()==null) return null;
}
RO6016SchoolLabel.isDisplayed();
return RO6016SchoolLabel;
}

public WebElement verifyEnabled_RO6016SchoolLabel() throws Exception {
try{
RO6016SchoolLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016SchoolLabel.isEnabled()) {
throw new Exception("RO6016SchoolLabel is not Enabled");
}
return RO6016SchoolLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016SchoolLabel(){
try{
return waitForObject(this.PAGE, "RO6016SchoolLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016SchoolLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016SchoolLabel).perform();
RO6016SchoolLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6016SchoolDropDown(String attributeName, String expectedValue){
if(RO6016SchoolDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016SchoolDropDown(){
if (getElement_RO6016SchoolDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016SchoolDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016SchoolDropDown()==null) return null;
}
RO6016SchoolDropDown.isDisplayed();
return RO6016SchoolDropDown;
}

public WebElement verifyEnabled_RO6016SchoolDropDown() throws Exception {
try{
RO6016SchoolDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016SchoolDropDown.isEnabled()) {
throw new Exception("RO6016SchoolDropDown is not Enabled");
}
return RO6016SchoolDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016SchoolDropDown(){
try{
return waitForObject(this.PAGE, "RO6016SchoolDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6016SchoolDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (RO6016SchoolDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_RO6016SchoolDropDown(String inputdata){
new Select (RO6016SchoolDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_RO6016SchoolDropDown(){
return new Select (RO6016SchoolDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_RO6016SchoolDropDown(){
return new Select (RO6016SchoolDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_RO6016SchoolYearLabel(){
RO6016SchoolYearLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016SchoolYearLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016SchoolYearLabel).click(RO6016SchoolYearLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016SchoolYearLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016SchoolYearLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016SchoolYearLabel(){
return RO6016SchoolYearLabel.getText();
}

public void assertText_RO6016SchoolYearLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6016SchoolYearLabel.getText());
}

public boolean verifyText_RO6016SchoolYearLabel(String expectedValue){
if(RO6016SchoolYearLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016SchoolYearLabel(String attributeName, String expectedValue){
if(RO6016SchoolYearLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016SchoolYearLabel(){
if (getElement_RO6016SchoolYearLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016SchoolYearLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016SchoolYearLabel()==null) return null;
}
RO6016SchoolYearLabel.isDisplayed();
return RO6016SchoolYearLabel;
}

public WebElement verifyEnabled_RO6016SchoolYearLabel() throws Exception {
try{
RO6016SchoolYearLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016SchoolYearLabel.isEnabled()) {
throw new Exception("RO6016SchoolYearLabel is not Enabled");
}
return RO6016SchoolYearLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016SchoolYearLabel(){
try{
return waitForObject(this.PAGE, "RO6016SchoolYearLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016SchoolYearLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016SchoolYearLabel).perform();
RO6016SchoolYearLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6016SchoolYearDropDown(String attributeName, String expectedValue){
if(RO6016SchoolYearDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016SchoolYearDropDown(){
if (getElement_RO6016SchoolYearDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016SchoolYearDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016SchoolYearDropDown()==null) return null;
}
RO6016SchoolYearDropDown.isDisplayed();
return RO6016SchoolYearDropDown;
}

public WebElement verifyEnabled_RO6016SchoolYearDropDown() throws Exception {
try{
RO6016SchoolYearDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016SchoolYearDropDown.isEnabled()) {
throw new Exception("RO6016SchoolYearDropDown is not Enabled");
}
return RO6016SchoolYearDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016SchoolYearDropDown(){
try{
return waitForObject(this.PAGE, "RO6016SchoolYearDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6016SchoolYearDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (RO6016SchoolYearDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_RO6016SchoolYearDropDown(String inputdata){
new Select (RO6016SchoolYearDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_RO6016SchoolYearDropDown(){
return new Select (RO6016SchoolYearDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_RO6016SchoolYearDropDown(){
return new Select (RO6016SchoolYearDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_RO6016GradeLabel(){
RO6016GradeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016GradeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016GradeLabel).click(RO6016GradeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016GradeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016GradeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016GradeLabel(){
return RO6016GradeLabel.getText();
}

public void assertText_RO6016GradeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6016GradeLabel.getText());
}

public boolean verifyText_RO6016GradeLabel(String expectedValue){
if(RO6016GradeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016GradeLabel(String attributeName, String expectedValue){
if(RO6016GradeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016GradeLabel(){
if (getElement_RO6016GradeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016GradeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016GradeLabel()==null) return null;
}
RO6016GradeLabel.isDisplayed();
return RO6016GradeLabel;
}

public WebElement verifyEnabled_RO6016GradeLabel() throws Exception {
try{
RO6016GradeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016GradeLabel.isEnabled()) {
throw new Exception("RO6016GradeLabel is not Enabled");
}
return RO6016GradeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016GradeLabel(){
try{
return waitForObject(this.PAGE, "RO6016GradeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016GradeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016GradeLabel).perform();
RO6016GradeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6016GradeDropDown(String attributeName, String expectedValue){
if(RO6016GradeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016GradeDropDown(){
if (getElement_RO6016GradeDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016GradeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016GradeDropDown()==null) return null;
}
RO6016GradeDropDown.isDisplayed();
return RO6016GradeDropDown;
}

public WebElement verifyEnabled_RO6016GradeDropDown() throws Exception {
try{
RO6016GradeDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016GradeDropDown.isEnabled()) {
throw new Exception("RO6016GradeDropDown is not Enabled");
}
return RO6016GradeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016GradeDropDown(){
try{
return waitForObject(this.PAGE, "RO6016GradeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6016GradeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (RO6016GradeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_RO6016GradeDropDown(String inputdata){
new Select (RO6016GradeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_RO6016GradeDropDown(){
return new Select (RO6016GradeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_RO6016GradeDropDown(){
return new Select (RO6016GradeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_RO6016AvailableGenderTextBox(String expectedValue, long millis) throws Exception {
RO6016AvailableGenderTextBox.clear();
if(expectedValue.trim().length()>0){
RO6016AvailableGenderTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO6016AvailableGenderTextBox(){
RO6016AvailableGenderTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016AvailableGenderTextBox(){
RO6016AvailableGenderTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016AvailableGenderTextBox(){
return RO6016AvailableGenderTextBox.getAttribute("value");
}

public void assertText_RO6016AvailableGenderTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO6016AvailableGenderTextBox.getText());
}

public boolean verifyText_RO6016AvailableGenderTextBox(String expectedValue){
if(RO6016AvailableGenderTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016AvailableGenderTextBox(String attributeName, String expectedValue){
if(RO6016AvailableGenderTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016AvailableGenderTextBox(){
if (getElement_RO6016AvailableGenderTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016AvailableGenderTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016AvailableGenderTextBox()==null) return null;
}
RO6016AvailableGenderTextBox.isDisplayed();
return RO6016AvailableGenderTextBox;
}

public WebElement verifyEnabled_RO6016AvailableGenderTextBox() throws Exception {
try{
RO6016AvailableGenderTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016AvailableGenderTextBox.isEnabled()) {
throw new Exception("RO6016AvailableGenderTextBox is not Enabled");
}
return RO6016AvailableGenderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016AvailableGenderTextBox(){
try{
return waitForObject(this.PAGE, "RO6016AvailableGenderTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016AvailableGenderTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016AvailableGenderTextBox).perform();
RO6016AvailableGenderTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO6016SelectedGenderTextBox(String expectedValue, long millis) throws Exception {
RO6016SelectedGenderTextBox.clear();
if(expectedValue.trim().length()>0){
RO6016SelectedGenderTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO6016SelectedGenderTextBox(){
RO6016SelectedGenderTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016SelectedGenderTextBox(){
RO6016SelectedGenderTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016SelectedGenderTextBox(){
return RO6016SelectedGenderTextBox.getAttribute("value");
}

public void assertText_RO6016SelectedGenderTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO6016SelectedGenderTextBox.getText());
}

public boolean verifyText_RO6016SelectedGenderTextBox(String expectedValue){
if(RO6016SelectedGenderTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016SelectedGenderTextBox(String attributeName, String expectedValue){
if(RO6016SelectedGenderTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016SelectedGenderTextBox(){
if (getElement_RO6016SelectedGenderTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016SelectedGenderTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016SelectedGenderTextBox()==null) return null;
}
RO6016SelectedGenderTextBox.isDisplayed();
return RO6016SelectedGenderTextBox;
}

public WebElement verifyEnabled_RO6016SelectedGenderTextBox() throws Exception {
try{
RO6016SelectedGenderTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016SelectedGenderTextBox.isEnabled()) {
throw new Exception("RO6016SelectedGenderTextBox is not Enabled");
}
return RO6016SelectedGenderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016SelectedGenderTextBox(){
try{
return waitForObject(this.PAGE, "RO6016SelectedGenderTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016SelectedGenderTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016SelectedGenderTextBox).perform();
RO6016SelectedGenderTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016SelectAllGenderButton(){
RO6016SelectAllGenderButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016SelectAllGenderButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016SelectAllGenderButton).click(RO6016SelectAllGenderButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016SelectAllGenderButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016SelectAllGenderButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6016SelectAllGenderButton(String attributeName, String expectedValue){
if(RO6016SelectAllGenderButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016SelectAllGenderButton(){
if (getElement_RO6016SelectAllGenderButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016SelectAllGenderButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016SelectAllGenderButton()==null) return null;
}
RO6016SelectAllGenderButton.isDisplayed();
return RO6016SelectAllGenderButton;
}

public WebElement verifyEnabled_RO6016SelectAllGenderButton() throws Exception {
try{
RO6016SelectAllGenderButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016SelectAllGenderButton.isEnabled()) {
throw new Exception("RO6016SelectAllGenderButton is not Enabled");
}
return RO6016SelectAllGenderButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016SelectAllGenderButton(){
try{
return waitForObject(this.PAGE, "RO6016SelectAllGenderButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_RO6016DOBFromTextBox(String expectedValue, long millis) throws Exception {
RO6016DOBFromTextBox.clear();
if(expectedValue.trim().length()>0){
RO6016DOBFromTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO6016DOBFromTextBox(){
RO6016DOBFromTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016DOBFromTextBox(){
RO6016DOBFromTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016DOBFromTextBox(){
return RO6016DOBFromTextBox.getAttribute("value");
}

public void assertText_RO6016DOBFromTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO6016DOBFromTextBox.getText());
}

public boolean verifyText_RO6016DOBFromTextBox(String expectedValue){
if(RO6016DOBFromTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016DOBFromTextBox(String attributeName, String expectedValue){
if(RO6016DOBFromTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016DOBFromTextBox(){
if (getElement_RO6016DOBFromTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016DOBFromTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016DOBFromTextBox()==null) return null;
}
RO6016DOBFromTextBox.isDisplayed();
return RO6016DOBFromTextBox;
}

public WebElement verifyEnabled_RO6016DOBFromTextBox() throws Exception {
try{
RO6016DOBFromTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016DOBFromTextBox.isEnabled()) {
throw new Exception("RO6016DOBFromTextBox is not Enabled");
}
return RO6016DOBFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016DOBFromTextBox(){
try{
return waitForObject(this.PAGE, "RO6016DOBFromTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016DOBFromTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016DOBFromTextBox).perform();
RO6016DOBFromTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO6016DOBToTextBox(String expectedValue, long millis) throws Exception {
RO6016DOBToTextBox.clear();
if(expectedValue.trim().length()>0){
RO6016DOBToTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO6016DOBToTextBox(){
RO6016DOBToTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016DOBToTextBox(){
RO6016DOBToTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016DOBToTextBox(){
return RO6016DOBToTextBox.getAttribute("value");
}

public void assertText_RO6016DOBToTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO6016DOBToTextBox.getText());
}

public boolean verifyText_RO6016DOBToTextBox(String expectedValue){
if(RO6016DOBToTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016DOBToTextBox(String attributeName, String expectedValue){
if(RO6016DOBToTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016DOBToTextBox(){
if (getElement_RO6016DOBToTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016DOBToTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016DOBToTextBox()==null) return null;
}
RO6016DOBToTextBox.isDisplayed();
return RO6016DOBToTextBox;
}

public WebElement verifyEnabled_RO6016DOBToTextBox() throws Exception {
try{
RO6016DOBToTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016DOBToTextBox.isEnabled()) {
throw new Exception("RO6016DOBToTextBox is not Enabled");
}
return RO6016DOBToTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016DOBToTextBox(){
try{
return waitForObject(this.PAGE, "RO6016DOBToTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016DOBToTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016DOBToTextBox).perform();
RO6016DOBToTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016HCNLabel(){
RO6016HCNLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016HCNLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016HCNLabel).click(RO6016HCNLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016HCNLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016HCNLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016HCNLabel(){
return RO6016HCNLabel.getText();
}

public void assertText_RO6016HCNLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6016HCNLabel.getText());
}

public boolean verifyText_RO6016HCNLabel(String expectedValue){
if(RO6016HCNLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016HCNLabel(String attributeName, String expectedValue){
if(RO6016HCNLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016HCNLabel(){
if (getElement_RO6016HCNLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016HCNLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016HCNLabel()==null) return null;
}
RO6016HCNLabel.isDisplayed();
return RO6016HCNLabel;
}

public WebElement verifyEnabled_RO6016HCNLabel() throws Exception {
try{
RO6016HCNLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016HCNLabel.isEnabled()) {
throw new Exception("RO6016HCNLabel is not Enabled");
}
return RO6016HCNLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016HCNLabel(){
try{
return waitForObject(this.PAGE, "RO6016HCNLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016HCNLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016HCNLabel).perform();
RO6016HCNLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6016HCNDropDown(String attributeName, String expectedValue){
if(RO6016HCNDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016HCNDropDown(){
if (getElement_RO6016HCNDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016HCNDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016HCNDropDown()==null) return null;
}
RO6016HCNDropDown.isDisplayed();
return RO6016HCNDropDown;
}

public WebElement verifyEnabled_RO6016HCNDropDown() throws Exception {
try{
RO6016HCNDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016HCNDropDown.isEnabled()) {
throw new Exception("RO6016HCNDropDown is not Enabled");
}
return RO6016HCNDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016HCNDropDown(){
try{
return waitForObject(this.PAGE, "RO6016HCNDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6016HCNDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (RO6016HCNDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_RO6016HCNDropDown(String inputdata){
new Select (RO6016HCNDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_RO6016HCNDropDown(){
return new Select (RO6016HCNDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_RO6016HCNDropDown(){
return new Select (RO6016HCNDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_RO6016StudentIDLabel(){
RO6016StudentIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016StudentIDLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016StudentIDLabel).click(RO6016StudentIDLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO6016StudentIDLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016StudentIDLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016StudentIDLabel(){
return RO6016StudentIDLabel.getText();
}

public void assertText_RO6016StudentIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6016StudentIDLabel.getText());
}

public boolean verifyText_RO6016StudentIDLabel(String expectedValue){
if(RO6016StudentIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016StudentIDLabel(String attributeName, String expectedValue){
if(RO6016StudentIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016StudentIDLabel(){
if (getElement_RO6016StudentIDLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016StudentIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016StudentIDLabel()==null) return null;
}
RO6016StudentIDLabel.isDisplayed();
return RO6016StudentIDLabel;
}

public WebElement verifyEnabled_RO6016StudentIDLabel() throws Exception {
try{
RO6016StudentIDLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016StudentIDLabel.isEnabled()) {
throw new Exception("RO6016StudentIDLabel is not Enabled");
}
return RO6016StudentIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016StudentIDLabel(){
try{
return waitForObject(this.PAGE, "RO6016StudentIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016StudentIDLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016StudentIDLabel).perform();
RO6016StudentIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6016StudentIDDropDown(String attributeName, String expectedValue){
if(RO6016StudentIDDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016StudentIDDropDown(){
if (getElement_RO6016StudentIDDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO6016StudentIDDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO6016StudentIDDropDown()==null) return null;
}
RO6016StudentIDDropDown.isDisplayed();
return RO6016StudentIDDropDown;
}

public WebElement verifyEnabled_RO6016StudentIDDropDown() throws Exception {
try{
RO6016StudentIDDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO6016StudentIDDropDown.isEnabled()) {
throw new Exception("RO6016StudentIDDropDown is not Enabled");
}
return RO6016StudentIDDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016StudentIDDropDown(){
try{
return waitForObject(this.PAGE, "RO6016StudentIDDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6016StudentIDDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (RO6016StudentIDDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_RO6016StudentIDDropDown(String inputdata){
new Select (RO6016StudentIDDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_RO6016StudentIDDropDown(){
return new Select (RO6016StudentIDDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_RO6016StudentIDDropDown(){
return new Select (RO6016StudentIDDropDown).getFirstSelectedOption().getAttribute("value");
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "IMM_Reports [StandardReportsLabel]";
if (verifyPresent_StandardReportsLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [ShowImmReportButton]";
if (verifyPresent_ShowImmReportButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [GenerateReportButton]";
if (verifyPresent_GenerateReportButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [ScheduleReportButton]";
if (verifyPresent_ScheduleReportButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [ResetButton]";
if (verifyPresent_ResetButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [ReturnButton]";
if (verifyPresent_ReturnButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [ReportFiltersLabel]";
if (verifyPresent_ReportFiltersLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [PDFRadioButton]";
if (verifyPresent_PDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [ExcelRadioButton]";
if (verifyPresent_ExcelRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [DataRadioButton]";
if (verifyPresent_DataRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO10229Link]";
if (verifyPresent_RO10229Link() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO10229OrgTextBox]";
if (verifyPresent_RO10229OrgTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO10229AccNameTextBox]";
if (verifyPresent_RO10229AccNameTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO10229UserIDTextBox]";
if (verifyPresent_RO10229UserIDTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO10229ClientIDTextBox]";
if (verifyPresent_RO10229ClientIDTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO10229StartDateTextBox]";
if (verifyPresent_RO10229StartDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO10229EndDateTextBox]";
if (verifyPresent_RO10229EndDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO10229AvailableBussTextBox]";
if (verifyPresent_RO10229AvailableBussTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO10229selectedBussTextBox]";
if (verifyPresent_RO10229selectedBussTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO10229GroupbyLabel]";
if (verifyPresent_RO10229GroupbyLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO10229GroupbyDropDown]";
if (verifyPresent_RO10229GroupbyDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016Link]";
if (verifyPresent_RO6016Link() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016BabyBirthEventLabel]";
if (verifyPresent_RO6016BabyBirthEventLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016BabyBirthEventDropDown]";
if (verifyPresent_RO6016BabyBirthEventDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016SDLLabel]";
if (verifyPresent_RO6016SDLLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016SDLDropDown]";
if (verifyPresent_RO6016SDLDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016SchoolLabel]";
if (verifyPresent_RO6016SchoolLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016SchoolDropDown]";
if (verifyPresent_RO6016SchoolDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016SchoolYearLabel]";
if (verifyPresent_RO6016SchoolYearLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016SchoolYearDropDown]";
if (verifyPresent_RO6016SchoolYearDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016GradeLabel]";
if (verifyPresent_RO6016GradeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016GradeDropDown]";
if (verifyPresent_RO6016GradeDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016AvailableGenderTextBox]";
if (verifyPresent_RO6016AvailableGenderTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016SelectedGenderTextBox]";
if (verifyPresent_RO6016SelectedGenderTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016SelectAllGenderButton]";
if (verifyPresent_RO6016SelectAllGenderButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016DOBFromTextBox]";
if (verifyPresent_RO6016DOBFromTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016DOBToTextBox]";
if (verifyPresent_RO6016DOBToTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016HCNLabel]";
if (verifyPresent_RO6016HCNLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016HCNDropDown]";
if (verifyPresent_RO6016HCNDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016StudentIDLabel]";
if (verifyPresent_RO6016StudentIDLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016StudentIDDropDown]";
if (verifyPresent_RO6016StudentIDDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
