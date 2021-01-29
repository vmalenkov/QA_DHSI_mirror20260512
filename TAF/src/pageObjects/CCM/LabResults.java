package pageObjects.CCM;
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

public class LabResults extends  pageObjects.BasePage {

public static final String PAGE = "CCM.LabResults";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CCM.json";

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewButton")
private WebElement NewButton;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewLabResultsLabel")
private WebElement NewLabResultsLabel;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportingLabNameLabel")
private WebElement ReportingLabNameLabel;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UniqueExternalIDTextBox")
private WebElement UniqueExternalIDTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TestNameTextBox")
private WebElement TestNameTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IPHISCaseIdTextBox")
private WebElement IPHISCaseIdTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LabOrderIDTextBox")
private WebElement LabOrderIDTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TestCodeLabel")
private WebElement TestCodeLabel;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TestFacilityNameTextBox")
private WebElement TestFacilityNameTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResultedTestCodeLabel")
private WebElement ResultedTestCodeLabel;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InterpretationValueLabel")
private WebElement InterpretationValueLabel;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ObservationCodeLabel")
private WebElement ObservationCodeLabel;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ObservationValueTextBox")
private WebElement ObservationValueTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ObservationResultStatusLabel")
private WebElement ObservationResultStatusLabel;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SpecimenSourceTypeTextBox")
private WebElement SpecimenSourceTypeTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CollectionDateTextBox")
private WebElement CollectionDateTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CollectionDateTimeTextBox")
private WebElement CollectionDateTimeTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SpecimenSourceTextTextBox")
private WebElement SpecimenSourceTextTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SpecimenReceivedDateTextBox")
private WebElement SpecimenReceivedDateTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SpecimenReceivedDateTimeTextBox")
private WebElement SpecimenReceivedDateTimeTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportedDateTextBox")
private WebElement ReportedDateTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportedDateTimeTextBox")
private WebElement ReportedDateTimeTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TestRequestResultStatusLabel")
private WebElement TestRequestResultStatusLabel;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BodySiteTextBox")
private WebElement BodySiteTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SourceSystemfieldLabel")
private WebElement SourceSystemfieldLabel;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PlacerRequisitionIdTextBox")
private WebElement PlacerRequisitionIdTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequisitionDateTextBox")
private WebElement RequisitionDateTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequisitionDateTimeTextBox")
private WebElement RequisitionDateTimeTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OrderingPracGivenNameTextBox")
private WebElement OrderingPracGivenNameTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OrderingPracSecondNameTextBox")
private WebElement OrderingPracSecondNameTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OrderingPracFamilyNameTextBox")
private WebElement OrderingPracFamilyNameTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OrderingProviderCityTextBox")
private WebElement OrderingProviderCityTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OrderingPracAddressTextBox")
private WebElement OrderingPracAddressTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OrderingProviderProvinceTextBox")
private WebElement OrderingProviderProvinceTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OrderingProviderNumberTextBox")
private WebElement OrderingProviderNumberTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OrderingProviderPostCodeTextBox")
private WebElement OrderingProviderPostCodeTextBox;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveAndNewButton")
private WebElement SaveAndNewButton;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewLabResultValueLabel")
private WebElement NewLabResultValueLabel;

@SearchWith (inPage = LabResults.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CloseButton")
private WebElement CloseButton;

public void click_NewButton(Properties properties){
NewButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewButton).click(NewButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NewButton(String attributeName, String expectedValue){
if(NewButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewButton(WebDriver driver, Properties properties){
if (getElement_NewButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "NewButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewButton(driver, properties)==null) return null;
}
NewButton.isDisplayed();
return NewButton;
}

public WebElement verifyEnabled_NewButton(Properties properties) throws Exception {
try{
NewButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewButton.isEnabled()) {
throw new Exception("NewButton is not Enabled");
}
return NewButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "NewButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NewLabResultsLabel(Properties properties){
NewLabResultsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewLabResultsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewLabResultsLabel).click(NewLabResultsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewLabResultsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewLabResultsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NewLabResultsLabel(){
return NewLabResultsLabel.getText();
}

public void assertText_NewLabResultsLabel(String expectedValue){
Assert.assertEquals(expectedValue, NewLabResultsLabel.getText());
}

public boolean verifyText_NewLabResultsLabel(String expectedValue){
if(NewLabResultsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NewLabResultsLabel(String attributeName, String expectedValue){
if(NewLabResultsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewLabResultsLabel(WebDriver driver, Properties properties){
if (getElement_NewLabResultsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "NewLabResultsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewLabResultsLabel(driver, properties)==null) return null;
}
NewLabResultsLabel.isDisplayed();
return NewLabResultsLabel;
}

public WebElement verifyEnabled_NewLabResultsLabel(Properties properties) throws Exception {
try{
NewLabResultsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewLabResultsLabel.isEnabled()) {
throw new Exception("NewLabResultsLabel is not Enabled");
}
return NewLabResultsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewLabResultsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "NewLabResultsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NewLabResultsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewLabResultsLabel).perform();
NewLabResultsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportingLabNameLabel(Properties properties){
ReportingLabNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportingLabNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportingLabNameLabel).click(ReportingLabNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportingLabNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportingLabNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReportingLabNameLabel(){
return ReportingLabNameLabel.getText();
}

public void assertText_ReportingLabNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReportingLabNameLabel.getText());
}

public boolean verifyText_ReportingLabNameLabel(String expectedValue){
if(ReportingLabNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReportingLabNameLabel(String attributeName, String expectedValue){
if(ReportingLabNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportingLabNameLabel(WebDriver driver, Properties properties){
if (getElement_ReportingLabNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "ReportingLabNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReportingLabNameLabel(driver, properties)==null) return null;
}
ReportingLabNameLabel.isDisplayed();
return ReportingLabNameLabel;
}

public WebElement verifyEnabled_ReportingLabNameLabel(Properties properties) throws Exception {
try{
ReportingLabNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReportingLabNameLabel.isEnabled()) {
throw new Exception("ReportingLabNameLabel is not Enabled");
}
return ReportingLabNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportingLabNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "ReportingLabNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReportingLabNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportingLabNameLabel).perform();
ReportingLabNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_UniqueExternalIDTextBox(String expectedValue, long millis) throws Exception {
UniqueExternalIDTextBox.clear();
if(expectedValue.trim().length()>0){
UniqueExternalIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_UniqueExternalIDTextBox(Properties properties){
UniqueExternalIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UniqueExternalIDTextBox(Properties properties){
UniqueExternalIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_UniqueExternalIDTextBox(){
return UniqueExternalIDTextBox.getAttribute("value");
}

public void assertText_UniqueExternalIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, UniqueExternalIDTextBox.getText());
}

public boolean verifyText_UniqueExternalIDTextBox(String expectedValue){
if(UniqueExternalIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UniqueExternalIDTextBox(String attributeName, String expectedValue){
if(UniqueExternalIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UniqueExternalIDTextBox(WebDriver driver, Properties properties){
if (getElement_UniqueExternalIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "UniqueExternalIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UniqueExternalIDTextBox(driver, properties)==null) return null;
}
UniqueExternalIDTextBox.isDisplayed();
return UniqueExternalIDTextBox;
}

public WebElement verifyEnabled_UniqueExternalIDTextBox(Properties properties) throws Exception {
try{
UniqueExternalIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UniqueExternalIDTextBox.isEnabled()) {
throw new Exception("UniqueExternalIDTextBox is not Enabled");
}
return UniqueExternalIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UniqueExternalIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "UniqueExternalIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UniqueExternalIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UniqueExternalIDTextBox).perform();
UniqueExternalIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_TestNameTextBox(String expectedValue, long millis) throws Exception {
TestNameTextBox.clear();
if(expectedValue.trim().length()>0){
TestNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_TestNameTextBox(Properties properties){
TestNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TestNameTextBox(Properties properties){
TestNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TestNameTextBox(){
return TestNameTextBox.getAttribute("value");
}

public void assertText_TestNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, TestNameTextBox.getText());
}

public boolean verifyText_TestNameTextBox(String expectedValue){
if(TestNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TestNameTextBox(String attributeName, String expectedValue){
if(TestNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TestNameTextBox(WebDriver driver, Properties properties){
if (getElement_TestNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "TestNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TestNameTextBox(driver, properties)==null) return null;
}
TestNameTextBox.isDisplayed();
return TestNameTextBox;
}

public WebElement verifyEnabled_TestNameTextBox(Properties properties) throws Exception {
try{
TestNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TestNameTextBox.isEnabled()) {
throw new Exception("TestNameTextBox is not Enabled");
}
return TestNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TestNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "TestNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TestNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TestNameTextBox).perform();
TestNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_IPHISCaseIdTextBox(String expectedValue, long millis) throws Exception {
IPHISCaseIdTextBox.clear();
if(expectedValue.trim().length()>0){
IPHISCaseIdTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_IPHISCaseIdTextBox(Properties properties){
IPHISCaseIdTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IPHISCaseIdTextBox(Properties properties){
IPHISCaseIdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_IPHISCaseIdTextBox(){
return IPHISCaseIdTextBox.getAttribute("value");
}

public void assertText_IPHISCaseIdTextBox(String expectedValue){
Assert.assertEquals(expectedValue, IPHISCaseIdTextBox.getText());
}

public boolean verifyText_IPHISCaseIdTextBox(String expectedValue){
if(IPHISCaseIdTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_IPHISCaseIdTextBox(String attributeName, String expectedValue){
if(IPHISCaseIdTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IPHISCaseIdTextBox(WebDriver driver, Properties properties){
if (getElement_IPHISCaseIdTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "IPHISCaseIdTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_IPHISCaseIdTextBox(driver, properties)==null) return null;
}
IPHISCaseIdTextBox.isDisplayed();
return IPHISCaseIdTextBox;
}

public WebElement verifyEnabled_IPHISCaseIdTextBox(Properties properties) throws Exception {
try{
IPHISCaseIdTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!IPHISCaseIdTextBox.isEnabled()) {
throw new Exception("IPHISCaseIdTextBox is not Enabled");
}
return IPHISCaseIdTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IPHISCaseIdTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "IPHISCaseIdTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_IPHISCaseIdTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(IPHISCaseIdTextBox).perform();
IPHISCaseIdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_LabOrderIDTextBox(String expectedValue, long millis) throws Exception {
LabOrderIDTextBox.clear();
if(expectedValue.trim().length()>0){
LabOrderIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LabOrderIDTextBox(Properties properties){
LabOrderIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LabOrderIDTextBox(Properties properties){
LabOrderIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LabOrderIDTextBox(){
return LabOrderIDTextBox.getAttribute("value");
}

public void assertText_LabOrderIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LabOrderIDTextBox.getText());
}

public boolean verifyText_LabOrderIDTextBox(String expectedValue){
if(LabOrderIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LabOrderIDTextBox(String attributeName, String expectedValue){
if(LabOrderIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LabOrderIDTextBox(WebDriver driver, Properties properties){
if (getElement_LabOrderIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "LabOrderIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LabOrderIDTextBox(driver, properties)==null) return null;
}
LabOrderIDTextBox.isDisplayed();
return LabOrderIDTextBox;
}

public WebElement verifyEnabled_LabOrderIDTextBox(Properties properties) throws Exception {
try{
LabOrderIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LabOrderIDTextBox.isEnabled()) {
throw new Exception("LabOrderIDTextBox is not Enabled");
}
return LabOrderIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LabOrderIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "LabOrderIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LabOrderIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LabOrderIDTextBox).perform();
LabOrderIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TestCodeLabel(Properties properties){
TestCodeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TestCodeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TestCodeLabel).click(TestCodeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TestCodeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TestCodeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TestCodeLabel(){
return TestCodeLabel.getText();
}

public void assertText_TestCodeLabel(String expectedValue){
Assert.assertEquals(expectedValue, TestCodeLabel.getText());
}

public boolean verifyText_TestCodeLabel(String expectedValue){
if(TestCodeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TestCodeLabel(String attributeName, String expectedValue){
if(TestCodeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TestCodeLabel(WebDriver driver, Properties properties){
if (getElement_TestCodeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "TestCodeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TestCodeLabel(driver, properties)==null) return null;
}
TestCodeLabel.isDisplayed();
return TestCodeLabel;
}

public WebElement verifyEnabled_TestCodeLabel(Properties properties) throws Exception {
try{
TestCodeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TestCodeLabel.isEnabled()) {
throw new Exception("TestCodeLabel is not Enabled");
}
return TestCodeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TestCodeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "TestCodeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TestCodeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TestCodeLabel).perform();
TestCodeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_TestFacilityNameTextBox(String expectedValue, long millis) throws Exception {
TestFacilityNameTextBox.clear();
if(expectedValue.trim().length()>0){
TestFacilityNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_TestFacilityNameTextBox(Properties properties){
TestFacilityNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TestFacilityNameTextBox(Properties properties){
TestFacilityNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TestFacilityNameTextBox(){
return TestFacilityNameTextBox.getAttribute("value");
}

public void assertText_TestFacilityNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, TestFacilityNameTextBox.getText());
}

public boolean verifyText_TestFacilityNameTextBox(String expectedValue){
if(TestFacilityNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TestFacilityNameTextBox(String attributeName, String expectedValue){
if(TestFacilityNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TestFacilityNameTextBox(WebDriver driver, Properties properties){
if (getElement_TestFacilityNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "TestFacilityNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TestFacilityNameTextBox(driver, properties)==null) return null;
}
TestFacilityNameTextBox.isDisplayed();
return TestFacilityNameTextBox;
}

public WebElement verifyEnabled_TestFacilityNameTextBox(Properties properties) throws Exception {
try{
TestFacilityNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TestFacilityNameTextBox.isEnabled()) {
throw new Exception("TestFacilityNameTextBox is not Enabled");
}
return TestFacilityNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TestFacilityNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "TestFacilityNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TestFacilityNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TestFacilityNameTextBox).perform();
TestFacilityNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResultedTestCodeLabel(Properties properties){
ResultedTestCodeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResultedTestCodeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ResultedTestCodeLabel).click(ResultedTestCodeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResultedTestCodeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResultedTestCodeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ResultedTestCodeLabel(){
return ResultedTestCodeLabel.getText();
}

public void assertText_ResultedTestCodeLabel(String expectedValue){
Assert.assertEquals(expectedValue, ResultedTestCodeLabel.getText());
}

public boolean verifyText_ResultedTestCodeLabel(String expectedValue){
if(ResultedTestCodeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ResultedTestCodeLabel(String attributeName, String expectedValue){
if(ResultedTestCodeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResultedTestCodeLabel(WebDriver driver, Properties properties){
if (getElement_ResultedTestCodeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "ResultedTestCodeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ResultedTestCodeLabel(driver, properties)==null) return null;
}
ResultedTestCodeLabel.isDisplayed();
return ResultedTestCodeLabel;
}

public WebElement verifyEnabled_ResultedTestCodeLabel(Properties properties) throws Exception {
try{
ResultedTestCodeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ResultedTestCodeLabel.isEnabled()) {
throw new Exception("ResultedTestCodeLabel is not Enabled");
}
return ResultedTestCodeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResultedTestCodeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "ResultedTestCodeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ResultedTestCodeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ResultedTestCodeLabel).perform();
ResultedTestCodeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InterpretationValueLabel(Properties properties){
InterpretationValueLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InterpretationValueLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InterpretationValueLabel).click(InterpretationValueLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InterpretationValueLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InterpretationValueLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InterpretationValueLabel(){
return InterpretationValueLabel.getText();
}

public void assertText_InterpretationValueLabel(String expectedValue){
Assert.assertEquals(expectedValue, InterpretationValueLabel.getText());
}

public boolean verifyText_InterpretationValueLabel(String expectedValue){
if(InterpretationValueLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InterpretationValueLabel(String attributeName, String expectedValue){
if(InterpretationValueLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InterpretationValueLabel(WebDriver driver, Properties properties){
if (getElement_InterpretationValueLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "InterpretationValueLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InterpretationValueLabel(driver, properties)==null) return null;
}
InterpretationValueLabel.isDisplayed();
return InterpretationValueLabel;
}

public WebElement verifyEnabled_InterpretationValueLabel(Properties properties) throws Exception {
try{
InterpretationValueLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InterpretationValueLabel.isEnabled()) {
throw new Exception("InterpretationValueLabel is not Enabled");
}
return InterpretationValueLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InterpretationValueLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "InterpretationValueLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InterpretationValueLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InterpretationValueLabel).perform();
InterpretationValueLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ObservationCodeLabel(Properties properties){
ObservationCodeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ObservationCodeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ObservationCodeLabel).click(ObservationCodeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ObservationCodeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ObservationCodeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ObservationCodeLabel(){
return ObservationCodeLabel.getText();
}

public void assertText_ObservationCodeLabel(String expectedValue){
Assert.assertEquals(expectedValue, ObservationCodeLabel.getText());
}

public boolean verifyText_ObservationCodeLabel(String expectedValue){
if(ObservationCodeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ObservationCodeLabel(String attributeName, String expectedValue){
if(ObservationCodeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ObservationCodeLabel(WebDriver driver, Properties properties){
if (getElement_ObservationCodeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "ObservationCodeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ObservationCodeLabel(driver, properties)==null) return null;
}
ObservationCodeLabel.isDisplayed();
return ObservationCodeLabel;
}

public WebElement verifyEnabled_ObservationCodeLabel(Properties properties) throws Exception {
try{
ObservationCodeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ObservationCodeLabel.isEnabled()) {
throw new Exception("ObservationCodeLabel is not Enabled");
}
return ObservationCodeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ObservationCodeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "ObservationCodeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ObservationCodeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ObservationCodeLabel).perform();
ObservationCodeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ObservationValueTextBox(String expectedValue, long millis) throws Exception {
ObservationValueTextBox.clear();
if(expectedValue.trim().length()>0){
ObservationValueTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ObservationValueTextBox(Properties properties){
ObservationValueTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ObservationValueTextBox(Properties properties){
ObservationValueTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ObservationValueTextBox(){
return ObservationValueTextBox.getAttribute("value");
}

public void assertText_ObservationValueTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ObservationValueTextBox.getText());
}

public boolean verifyText_ObservationValueTextBox(String expectedValue){
if(ObservationValueTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ObservationValueTextBox(String attributeName, String expectedValue){
if(ObservationValueTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ObservationValueTextBox(WebDriver driver, Properties properties){
if (getElement_ObservationValueTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "ObservationValueTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ObservationValueTextBox(driver, properties)==null) return null;
}
ObservationValueTextBox.isDisplayed();
return ObservationValueTextBox;
}

public WebElement verifyEnabled_ObservationValueTextBox(Properties properties) throws Exception {
try{
ObservationValueTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ObservationValueTextBox.isEnabled()) {
throw new Exception("ObservationValueTextBox is not Enabled");
}
return ObservationValueTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ObservationValueTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "ObservationValueTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ObservationValueTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ObservationValueTextBox).perform();
ObservationValueTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ObservationResultStatusLabel(Properties properties){
ObservationResultStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ObservationResultStatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ObservationResultStatusLabel).click(ObservationResultStatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ObservationResultStatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ObservationResultStatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ObservationResultStatusLabel(){
return ObservationResultStatusLabel.getText();
}

public void assertText_ObservationResultStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, ObservationResultStatusLabel.getText());
}

public boolean verifyText_ObservationResultStatusLabel(String expectedValue){
if(ObservationResultStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ObservationResultStatusLabel(String attributeName, String expectedValue){
if(ObservationResultStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ObservationResultStatusLabel(WebDriver driver, Properties properties){
if (getElement_ObservationResultStatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "ObservationResultStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ObservationResultStatusLabel(driver, properties)==null) return null;
}
ObservationResultStatusLabel.isDisplayed();
return ObservationResultStatusLabel;
}

public WebElement verifyEnabled_ObservationResultStatusLabel(Properties properties) throws Exception {
try{
ObservationResultStatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ObservationResultStatusLabel.isEnabled()) {
throw new Exception("ObservationResultStatusLabel is not Enabled");
}
return ObservationResultStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ObservationResultStatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "ObservationResultStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ObservationResultStatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ObservationResultStatusLabel).perform();
ObservationResultStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SpecimenSourceTypeTextBox(String expectedValue, long millis) throws Exception {
SpecimenSourceTypeTextBox.clear();
if(expectedValue.trim().length()>0){
SpecimenSourceTypeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SpecimenSourceTypeTextBox(Properties properties){
SpecimenSourceTypeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SpecimenSourceTypeTextBox(Properties properties){
SpecimenSourceTypeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SpecimenSourceTypeTextBox(){
return SpecimenSourceTypeTextBox.getAttribute("value");
}

public void assertText_SpecimenSourceTypeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SpecimenSourceTypeTextBox.getText());
}

public boolean verifyText_SpecimenSourceTypeTextBox(String expectedValue){
if(SpecimenSourceTypeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SpecimenSourceTypeTextBox(String attributeName, String expectedValue){
if(SpecimenSourceTypeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SpecimenSourceTypeTextBox(WebDriver driver, Properties properties){
if (getElement_SpecimenSourceTypeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "SpecimenSourceTypeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SpecimenSourceTypeTextBox(driver, properties)==null) return null;
}
SpecimenSourceTypeTextBox.isDisplayed();
return SpecimenSourceTypeTextBox;
}

public WebElement verifyEnabled_SpecimenSourceTypeTextBox(Properties properties) throws Exception {
try{
SpecimenSourceTypeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SpecimenSourceTypeTextBox.isEnabled()) {
throw new Exception("SpecimenSourceTypeTextBox is not Enabled");
}
return SpecimenSourceTypeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SpecimenSourceTypeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "SpecimenSourceTypeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SpecimenSourceTypeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SpecimenSourceTypeTextBox).perform();
SpecimenSourceTypeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CollectionDateTextBox(String expectedValue, long millis) throws Exception {
CollectionDateTextBox.clear();
if(expectedValue.trim().length()>0){
CollectionDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CollectionDateTextBox(Properties properties){
CollectionDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CollectionDateTextBox(Properties properties){
CollectionDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CollectionDateTextBox(){
return CollectionDateTextBox.getAttribute("value");
}

public void assertText_CollectionDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CollectionDateTextBox.getText());
}

public boolean verifyText_CollectionDateTextBox(String expectedValue){
if(CollectionDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CollectionDateTextBox(String attributeName, String expectedValue){
if(CollectionDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CollectionDateTextBox(WebDriver driver, Properties properties){
if (getElement_CollectionDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "CollectionDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CollectionDateTextBox(driver, properties)==null) return null;
}
CollectionDateTextBox.isDisplayed();
return CollectionDateTextBox;
}

public WebElement verifyEnabled_CollectionDateTextBox(Properties properties) throws Exception {
try{
CollectionDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CollectionDateTextBox.isEnabled()) {
throw new Exception("CollectionDateTextBox is not Enabled");
}
return CollectionDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CollectionDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "CollectionDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CollectionDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CollectionDateTextBox).perform();
CollectionDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CollectionDateTimeTextBox(String expectedValue, long millis) throws Exception {
CollectionDateTimeTextBox.clear();
if(expectedValue.trim().length()>0){
CollectionDateTimeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CollectionDateTimeTextBox(Properties properties){
CollectionDateTimeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CollectionDateTimeTextBox(Properties properties){
CollectionDateTimeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CollectionDateTimeTextBox(){
return CollectionDateTimeTextBox.getAttribute("value");
}

public void assertText_CollectionDateTimeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CollectionDateTimeTextBox.getText());
}

public boolean verifyText_CollectionDateTimeTextBox(String expectedValue){
if(CollectionDateTimeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CollectionDateTimeTextBox(String attributeName, String expectedValue){
if(CollectionDateTimeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CollectionDateTimeTextBox(WebDriver driver, Properties properties){
if (getElement_CollectionDateTimeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "CollectionDateTimeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CollectionDateTimeTextBox(driver, properties)==null) return null;
}
CollectionDateTimeTextBox.isDisplayed();
return CollectionDateTimeTextBox;
}

public WebElement verifyEnabled_CollectionDateTimeTextBox(Properties properties) throws Exception {
try{
CollectionDateTimeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CollectionDateTimeTextBox.isEnabled()) {
throw new Exception("CollectionDateTimeTextBox is not Enabled");
}
return CollectionDateTimeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CollectionDateTimeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "CollectionDateTimeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CollectionDateTimeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CollectionDateTimeTextBox).perform();
CollectionDateTimeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SpecimenSourceTextTextBox(String expectedValue, long millis) throws Exception {
SpecimenSourceTextTextBox.clear();
if(expectedValue.trim().length()>0){
SpecimenSourceTextTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SpecimenSourceTextTextBox(Properties properties){
SpecimenSourceTextTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SpecimenSourceTextTextBox(Properties properties){
SpecimenSourceTextTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SpecimenSourceTextTextBox(){
return SpecimenSourceTextTextBox.getAttribute("value");
}

public void assertText_SpecimenSourceTextTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SpecimenSourceTextTextBox.getText());
}

public boolean verifyText_SpecimenSourceTextTextBox(String expectedValue){
if(SpecimenSourceTextTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SpecimenSourceTextTextBox(String attributeName, String expectedValue){
if(SpecimenSourceTextTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SpecimenSourceTextTextBox(WebDriver driver, Properties properties){
if (getElement_SpecimenSourceTextTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "SpecimenSourceTextTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SpecimenSourceTextTextBox(driver, properties)==null) return null;
}
SpecimenSourceTextTextBox.isDisplayed();
return SpecimenSourceTextTextBox;
}

public WebElement verifyEnabled_SpecimenSourceTextTextBox(Properties properties) throws Exception {
try{
SpecimenSourceTextTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SpecimenSourceTextTextBox.isEnabled()) {
throw new Exception("SpecimenSourceTextTextBox is not Enabled");
}
return SpecimenSourceTextTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SpecimenSourceTextTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "SpecimenSourceTextTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SpecimenSourceTextTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SpecimenSourceTextTextBox).perform();
SpecimenSourceTextTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SpecimenReceivedDateTextBox(String expectedValue, long millis) throws Exception {
SpecimenReceivedDateTextBox.clear();
if(expectedValue.trim().length()>0){
SpecimenReceivedDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SpecimenReceivedDateTextBox(Properties properties){
SpecimenReceivedDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SpecimenReceivedDateTextBox(Properties properties){
SpecimenReceivedDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SpecimenReceivedDateTextBox(){
return SpecimenReceivedDateTextBox.getAttribute("value");
}

public void assertText_SpecimenReceivedDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SpecimenReceivedDateTextBox.getText());
}

public boolean verifyText_SpecimenReceivedDateTextBox(String expectedValue){
if(SpecimenReceivedDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SpecimenReceivedDateTextBox(String attributeName, String expectedValue){
if(SpecimenReceivedDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SpecimenReceivedDateTextBox(WebDriver driver, Properties properties){
if (getElement_SpecimenReceivedDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "SpecimenReceivedDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SpecimenReceivedDateTextBox(driver, properties)==null) return null;
}
SpecimenReceivedDateTextBox.isDisplayed();
return SpecimenReceivedDateTextBox;
}

public WebElement verifyEnabled_SpecimenReceivedDateTextBox(Properties properties) throws Exception {
try{
SpecimenReceivedDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SpecimenReceivedDateTextBox.isEnabled()) {
throw new Exception("SpecimenReceivedDateTextBox is not Enabled");
}
return SpecimenReceivedDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SpecimenReceivedDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "SpecimenReceivedDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SpecimenReceivedDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SpecimenReceivedDateTextBox).perform();
SpecimenReceivedDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SpecimenReceivedDateTimeTextBox(String expectedValue, long millis) throws Exception {
SpecimenReceivedDateTimeTextBox.clear();
if(expectedValue.trim().length()>0){
SpecimenReceivedDateTimeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SpecimenReceivedDateTimeTextBox(Properties properties){
SpecimenReceivedDateTimeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SpecimenReceivedDateTimeTextBox(Properties properties){
SpecimenReceivedDateTimeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SpecimenReceivedDateTimeTextBox(){
return SpecimenReceivedDateTimeTextBox.getAttribute("value");
}

public void assertText_SpecimenReceivedDateTimeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SpecimenReceivedDateTimeTextBox.getText());
}

public boolean verifyText_SpecimenReceivedDateTimeTextBox(String expectedValue){
if(SpecimenReceivedDateTimeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SpecimenReceivedDateTimeTextBox(String attributeName, String expectedValue){
if(SpecimenReceivedDateTimeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SpecimenReceivedDateTimeTextBox(WebDriver driver, Properties properties){
if (getElement_SpecimenReceivedDateTimeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "SpecimenReceivedDateTimeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SpecimenReceivedDateTimeTextBox(driver, properties)==null) return null;
}
SpecimenReceivedDateTimeTextBox.isDisplayed();
return SpecimenReceivedDateTimeTextBox;
}

public WebElement verifyEnabled_SpecimenReceivedDateTimeTextBox(Properties properties) throws Exception {
try{
SpecimenReceivedDateTimeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SpecimenReceivedDateTimeTextBox.isEnabled()) {
throw new Exception("SpecimenReceivedDateTimeTextBox is not Enabled");
}
return SpecimenReceivedDateTimeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SpecimenReceivedDateTimeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "SpecimenReceivedDateTimeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SpecimenReceivedDateTimeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SpecimenReceivedDateTimeTextBox).perform();
SpecimenReceivedDateTimeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ReportedDateTextBox(String expectedValue, long millis) throws Exception {
ReportedDateTextBox.clear();
if(expectedValue.trim().length()>0){
ReportedDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReportedDateTextBox(Properties properties){
ReportedDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportedDateTextBox(Properties properties){
ReportedDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReportedDateTextBox(){
return ReportedDateTextBox.getAttribute("value");
}

public void assertText_ReportedDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReportedDateTextBox.getText());
}

public boolean verifyText_ReportedDateTextBox(String expectedValue){
if(ReportedDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReportedDateTextBox(String attributeName, String expectedValue){
if(ReportedDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportedDateTextBox(WebDriver driver, Properties properties){
if (getElement_ReportedDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "ReportedDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReportedDateTextBox(driver, properties)==null) return null;
}
ReportedDateTextBox.isDisplayed();
return ReportedDateTextBox;
}

public WebElement verifyEnabled_ReportedDateTextBox(Properties properties) throws Exception {
try{
ReportedDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReportedDateTextBox.isEnabled()) {
throw new Exception("ReportedDateTextBox is not Enabled");
}
return ReportedDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportedDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "ReportedDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReportedDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportedDateTextBox).perform();
ReportedDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ReportedDateTimeTextBox(String expectedValue, long millis) throws Exception {
ReportedDateTimeTextBox.clear();
if(expectedValue.trim().length()>0){
ReportedDateTimeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReportedDateTimeTextBox(Properties properties){
ReportedDateTimeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportedDateTimeTextBox(Properties properties){
ReportedDateTimeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReportedDateTimeTextBox(){
return ReportedDateTimeTextBox.getAttribute("value");
}

public void assertText_ReportedDateTimeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReportedDateTimeTextBox.getText());
}

public boolean verifyText_ReportedDateTimeTextBox(String expectedValue){
if(ReportedDateTimeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReportedDateTimeTextBox(String attributeName, String expectedValue){
if(ReportedDateTimeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportedDateTimeTextBox(WebDriver driver, Properties properties){
if (getElement_ReportedDateTimeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "ReportedDateTimeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReportedDateTimeTextBox(driver, properties)==null) return null;
}
ReportedDateTimeTextBox.isDisplayed();
return ReportedDateTimeTextBox;
}

public WebElement verifyEnabled_ReportedDateTimeTextBox(Properties properties) throws Exception {
try{
ReportedDateTimeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReportedDateTimeTextBox.isEnabled()) {
throw new Exception("ReportedDateTimeTextBox is not Enabled");
}
return ReportedDateTimeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportedDateTimeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "ReportedDateTimeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReportedDateTimeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportedDateTimeTextBox).perform();
ReportedDateTimeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TestRequestResultStatusLabel(Properties properties){
TestRequestResultStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TestRequestResultStatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TestRequestResultStatusLabel).click(TestRequestResultStatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TestRequestResultStatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TestRequestResultStatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TestRequestResultStatusLabel(){
return TestRequestResultStatusLabel.getText();
}

public void assertText_TestRequestResultStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, TestRequestResultStatusLabel.getText());
}

public boolean verifyText_TestRequestResultStatusLabel(String expectedValue){
if(TestRequestResultStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TestRequestResultStatusLabel(String attributeName, String expectedValue){
if(TestRequestResultStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TestRequestResultStatusLabel(WebDriver driver, Properties properties){
if (getElement_TestRequestResultStatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "TestRequestResultStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TestRequestResultStatusLabel(driver, properties)==null) return null;
}
TestRequestResultStatusLabel.isDisplayed();
return TestRequestResultStatusLabel;
}

public WebElement verifyEnabled_TestRequestResultStatusLabel(Properties properties) throws Exception {
try{
TestRequestResultStatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TestRequestResultStatusLabel.isEnabled()) {
throw new Exception("TestRequestResultStatusLabel is not Enabled");
}
return TestRequestResultStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TestRequestResultStatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "TestRequestResultStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TestRequestResultStatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TestRequestResultStatusLabel).perform();
TestRequestResultStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_BodySiteTextBox(String expectedValue, long millis) throws Exception {
BodySiteTextBox.clear();
if(expectedValue.trim().length()>0){
BodySiteTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_BodySiteTextBox(Properties properties){
BodySiteTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BodySiteTextBox(Properties properties){
BodySiteTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_BodySiteTextBox(){
return BodySiteTextBox.getAttribute("value");
}

public void assertText_BodySiteTextBox(String expectedValue){
Assert.assertEquals(expectedValue, BodySiteTextBox.getText());
}

public boolean verifyText_BodySiteTextBox(String expectedValue){
if(BodySiteTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_BodySiteTextBox(String attributeName, String expectedValue){
if(BodySiteTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BodySiteTextBox(WebDriver driver, Properties properties){
if (getElement_BodySiteTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "BodySiteTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BodySiteTextBox(driver, properties)==null) return null;
}
BodySiteTextBox.isDisplayed();
return BodySiteTextBox;
}

public WebElement verifyEnabled_BodySiteTextBox(Properties properties) throws Exception {
try{
BodySiteTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BodySiteTextBox.isEnabled()) {
throw new Exception("BodySiteTextBox is not Enabled");
}
return BodySiteTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BodySiteTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "BodySiteTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_BodySiteTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BodySiteTextBox).perform();
BodySiteTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SourceSystemfieldLabel(Properties properties){
SourceSystemfieldLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SourceSystemfieldLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SourceSystemfieldLabel).click(SourceSystemfieldLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SourceSystemfieldLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SourceSystemfieldLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SourceSystemfieldLabel(){
return SourceSystemfieldLabel.getText();
}

public void assertText_SourceSystemfieldLabel(String expectedValue){
Assert.assertEquals(expectedValue, SourceSystemfieldLabel.getText());
}

public boolean verifyText_SourceSystemfieldLabel(String expectedValue){
if(SourceSystemfieldLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SourceSystemfieldLabel(String attributeName, String expectedValue){
if(SourceSystemfieldLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SourceSystemfieldLabel(WebDriver driver, Properties properties){
if (getElement_SourceSystemfieldLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "SourceSystemfieldLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SourceSystemfieldLabel(driver, properties)==null) return null;
}
SourceSystemfieldLabel.isDisplayed();
return SourceSystemfieldLabel;
}

public WebElement verifyEnabled_SourceSystemfieldLabel(Properties properties) throws Exception {
try{
SourceSystemfieldLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SourceSystemfieldLabel.isEnabled()) {
throw new Exception("SourceSystemfieldLabel is not Enabled");
}
return SourceSystemfieldLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SourceSystemfieldLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "SourceSystemfieldLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SourceSystemfieldLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SourceSystemfieldLabel).perform();
SourceSystemfieldLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PlacerRequisitionIdTextBox(String expectedValue, long millis) throws Exception {
PlacerRequisitionIdTextBox.clear();
if(expectedValue.trim().length()>0){
PlacerRequisitionIdTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PlacerRequisitionIdTextBox(Properties properties){
PlacerRequisitionIdTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PlacerRequisitionIdTextBox(Properties properties){
PlacerRequisitionIdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PlacerRequisitionIdTextBox(){
return PlacerRequisitionIdTextBox.getAttribute("value");
}

public void assertText_PlacerRequisitionIdTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PlacerRequisitionIdTextBox.getText());
}

public boolean verifyText_PlacerRequisitionIdTextBox(String expectedValue){
if(PlacerRequisitionIdTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PlacerRequisitionIdTextBox(String attributeName, String expectedValue){
if(PlacerRequisitionIdTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PlacerRequisitionIdTextBox(WebDriver driver, Properties properties){
if (getElement_PlacerRequisitionIdTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "PlacerRequisitionIdTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PlacerRequisitionIdTextBox(driver, properties)==null) return null;
}
PlacerRequisitionIdTextBox.isDisplayed();
return PlacerRequisitionIdTextBox;
}

public WebElement verifyEnabled_PlacerRequisitionIdTextBox(Properties properties) throws Exception {
try{
PlacerRequisitionIdTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PlacerRequisitionIdTextBox.isEnabled()) {
throw new Exception("PlacerRequisitionIdTextBox is not Enabled");
}
return PlacerRequisitionIdTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PlacerRequisitionIdTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "PlacerRequisitionIdTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PlacerRequisitionIdTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PlacerRequisitionIdTextBox).perform();
PlacerRequisitionIdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RequisitionDateTextBox(String expectedValue, long millis) throws Exception {
RequisitionDateTextBox.clear();
if(expectedValue.trim().length()>0){
RequisitionDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RequisitionDateTextBox(Properties properties){
RequisitionDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionDateTextBox(Properties properties){
RequisitionDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequisitionDateTextBox(){
return RequisitionDateTextBox.getAttribute("value");
}

public void assertText_RequisitionDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RequisitionDateTextBox.getText());
}

public boolean verifyText_RequisitionDateTextBox(String expectedValue){
if(RequisitionDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequisitionDateTextBox(String attributeName, String expectedValue){
if(RequisitionDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequisitionDateTextBox(WebDriver driver, Properties properties){
if (getElement_RequisitionDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "RequisitionDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequisitionDateTextBox(driver, properties)==null) return null;
}
RequisitionDateTextBox.isDisplayed();
return RequisitionDateTextBox;
}

public WebElement verifyEnabled_RequisitionDateTextBox(Properties properties) throws Exception {
try{
RequisitionDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequisitionDateTextBox.isEnabled()) {
throw new Exception("RequisitionDateTextBox is not Enabled");
}
return RequisitionDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequisitionDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "RequisitionDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequisitionDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionDateTextBox).perform();
RequisitionDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RequisitionDateTimeTextBox(String expectedValue, long millis) throws Exception {
RequisitionDateTimeTextBox.clear();
if(expectedValue.trim().length()>0){
RequisitionDateTimeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RequisitionDateTimeTextBox(Properties properties){
RequisitionDateTimeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionDateTimeTextBox(Properties properties){
RequisitionDateTimeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequisitionDateTimeTextBox(){
return RequisitionDateTimeTextBox.getAttribute("value");
}

public void assertText_RequisitionDateTimeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RequisitionDateTimeTextBox.getText());
}

public boolean verifyText_RequisitionDateTimeTextBox(String expectedValue){
if(RequisitionDateTimeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequisitionDateTimeTextBox(String attributeName, String expectedValue){
if(RequisitionDateTimeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequisitionDateTimeTextBox(WebDriver driver, Properties properties){
if (getElement_RequisitionDateTimeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "RequisitionDateTimeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequisitionDateTimeTextBox(driver, properties)==null) return null;
}
RequisitionDateTimeTextBox.isDisplayed();
return RequisitionDateTimeTextBox;
}

public WebElement verifyEnabled_RequisitionDateTimeTextBox(Properties properties) throws Exception {
try{
RequisitionDateTimeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequisitionDateTimeTextBox.isEnabled()) {
throw new Exception("RequisitionDateTimeTextBox is not Enabled");
}
return RequisitionDateTimeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequisitionDateTimeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "RequisitionDateTimeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequisitionDateTimeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionDateTimeTextBox).perform();
RequisitionDateTimeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_OrderingPracGivenNameTextBox(String expectedValue, long millis) throws Exception {
OrderingPracGivenNameTextBox.clear();
if(expectedValue.trim().length()>0){
OrderingPracGivenNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OrderingPracGivenNameTextBox(Properties properties){
OrderingPracGivenNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OrderingPracGivenNameTextBox(Properties properties){
OrderingPracGivenNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OrderingPracGivenNameTextBox(){
return OrderingPracGivenNameTextBox.getAttribute("value");
}

public void assertText_OrderingPracGivenNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OrderingPracGivenNameTextBox.getText());
}

public boolean verifyText_OrderingPracGivenNameTextBox(String expectedValue){
if(OrderingPracGivenNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OrderingPracGivenNameTextBox(String attributeName, String expectedValue){
if(OrderingPracGivenNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OrderingPracGivenNameTextBox(WebDriver driver, Properties properties){
if (getElement_OrderingPracGivenNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "OrderingPracGivenNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OrderingPracGivenNameTextBox(driver, properties)==null) return null;
}
OrderingPracGivenNameTextBox.isDisplayed();
return OrderingPracGivenNameTextBox;
}

public WebElement verifyEnabled_OrderingPracGivenNameTextBox(Properties properties) throws Exception {
try{
OrderingPracGivenNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OrderingPracGivenNameTextBox.isEnabled()) {
throw new Exception("OrderingPracGivenNameTextBox is not Enabled");
}
return OrderingPracGivenNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OrderingPracGivenNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "OrderingPracGivenNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OrderingPracGivenNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OrderingPracGivenNameTextBox).perform();
OrderingPracGivenNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_OrderingPracSecondNameTextBox(String expectedValue, long millis) throws Exception {
OrderingPracSecondNameTextBox.clear();
if(expectedValue.trim().length()>0){
OrderingPracSecondNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OrderingPracSecondNameTextBox(Properties properties){
OrderingPracSecondNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OrderingPracSecondNameTextBox(Properties properties){
OrderingPracSecondNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OrderingPracSecondNameTextBox(){
return OrderingPracSecondNameTextBox.getAttribute("value");
}

public void assertText_OrderingPracSecondNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OrderingPracSecondNameTextBox.getText());
}

public boolean verifyText_OrderingPracSecondNameTextBox(String expectedValue){
if(OrderingPracSecondNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OrderingPracSecondNameTextBox(String attributeName, String expectedValue){
if(OrderingPracSecondNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OrderingPracSecondNameTextBox(WebDriver driver, Properties properties){
if (getElement_OrderingPracSecondNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "OrderingPracSecondNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OrderingPracSecondNameTextBox(driver, properties)==null) return null;
}
OrderingPracSecondNameTextBox.isDisplayed();
return OrderingPracSecondNameTextBox;
}

public WebElement verifyEnabled_OrderingPracSecondNameTextBox(Properties properties) throws Exception {
try{
OrderingPracSecondNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OrderingPracSecondNameTextBox.isEnabled()) {
throw new Exception("OrderingPracSecondNameTextBox is not Enabled");
}
return OrderingPracSecondNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OrderingPracSecondNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "OrderingPracSecondNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OrderingPracSecondNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OrderingPracSecondNameTextBox).perform();
OrderingPracSecondNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_OrderingPracFamilyNameTextBox(String expectedValue, long millis) throws Exception {
OrderingPracFamilyNameTextBox.clear();
if(expectedValue.trim().length()>0){
OrderingPracFamilyNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OrderingPracFamilyNameTextBox(Properties properties){
OrderingPracFamilyNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OrderingPracFamilyNameTextBox(Properties properties){
OrderingPracFamilyNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OrderingPracFamilyNameTextBox(){
return OrderingPracFamilyNameTextBox.getAttribute("value");
}

public void assertText_OrderingPracFamilyNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OrderingPracFamilyNameTextBox.getText());
}

public boolean verifyText_OrderingPracFamilyNameTextBox(String expectedValue){
if(OrderingPracFamilyNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OrderingPracFamilyNameTextBox(String attributeName, String expectedValue){
if(OrderingPracFamilyNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OrderingPracFamilyNameTextBox(WebDriver driver, Properties properties){
if (getElement_OrderingPracFamilyNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "OrderingPracFamilyNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OrderingPracFamilyNameTextBox(driver, properties)==null) return null;
}
OrderingPracFamilyNameTextBox.isDisplayed();
return OrderingPracFamilyNameTextBox;
}

public WebElement verifyEnabled_OrderingPracFamilyNameTextBox(Properties properties) throws Exception {
try{
OrderingPracFamilyNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OrderingPracFamilyNameTextBox.isEnabled()) {
throw new Exception("OrderingPracFamilyNameTextBox is not Enabled");
}
return OrderingPracFamilyNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OrderingPracFamilyNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "OrderingPracFamilyNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OrderingPracFamilyNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OrderingPracFamilyNameTextBox).perform();
OrderingPracFamilyNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_OrderingProviderCityTextBox(String expectedValue, long millis) throws Exception {
OrderingProviderCityTextBox.clear();
if(expectedValue.trim().length()>0){
OrderingProviderCityTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OrderingProviderCityTextBox(Properties properties){
OrderingProviderCityTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OrderingProviderCityTextBox(Properties properties){
OrderingProviderCityTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OrderingProviderCityTextBox(){
return OrderingProviderCityTextBox.getAttribute("value");
}

public void assertText_OrderingProviderCityTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OrderingProviderCityTextBox.getText());
}

public boolean verifyText_OrderingProviderCityTextBox(String expectedValue){
if(OrderingProviderCityTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OrderingProviderCityTextBox(String attributeName, String expectedValue){
if(OrderingProviderCityTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OrderingProviderCityTextBox(WebDriver driver, Properties properties){
if (getElement_OrderingProviderCityTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "OrderingProviderCityTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OrderingProviderCityTextBox(driver, properties)==null) return null;
}
OrderingProviderCityTextBox.isDisplayed();
return OrderingProviderCityTextBox;
}

public WebElement verifyEnabled_OrderingProviderCityTextBox(Properties properties) throws Exception {
try{
OrderingProviderCityTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OrderingProviderCityTextBox.isEnabled()) {
throw new Exception("OrderingProviderCityTextBox is not Enabled");
}
return OrderingProviderCityTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OrderingProviderCityTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "OrderingProviderCityTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OrderingProviderCityTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OrderingProviderCityTextBox).perform();
OrderingProviderCityTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_OrderingPracAddressTextBox(String expectedValue, long millis) throws Exception {
OrderingPracAddressTextBox.clear();
if(expectedValue.trim().length()>0){
OrderingPracAddressTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OrderingPracAddressTextBox(Properties properties){
OrderingPracAddressTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OrderingPracAddressTextBox(Properties properties){
OrderingPracAddressTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OrderingPracAddressTextBox(){
return OrderingPracAddressTextBox.getAttribute("value");
}

public void assertText_OrderingPracAddressTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OrderingPracAddressTextBox.getText());
}

public boolean verifyText_OrderingPracAddressTextBox(String expectedValue){
if(OrderingPracAddressTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OrderingPracAddressTextBox(String attributeName, String expectedValue){
if(OrderingPracAddressTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OrderingPracAddressTextBox(WebDriver driver, Properties properties){
if (getElement_OrderingPracAddressTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "OrderingPracAddressTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OrderingPracAddressTextBox(driver, properties)==null) return null;
}
OrderingPracAddressTextBox.isDisplayed();
return OrderingPracAddressTextBox;
}

public WebElement verifyEnabled_OrderingPracAddressTextBox(Properties properties) throws Exception {
try{
OrderingPracAddressTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OrderingPracAddressTextBox.isEnabled()) {
throw new Exception("OrderingPracAddressTextBox is not Enabled");
}
return OrderingPracAddressTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OrderingPracAddressTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "OrderingPracAddressTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OrderingPracAddressTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OrderingPracAddressTextBox).perform();
OrderingPracAddressTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_OrderingProviderProvinceTextBox(String expectedValue, long millis) throws Exception {
OrderingProviderProvinceTextBox.clear();
if(expectedValue.trim().length()>0){
OrderingProviderProvinceTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OrderingProviderProvinceTextBox(Properties properties){
OrderingProviderProvinceTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OrderingProviderProvinceTextBox(Properties properties){
OrderingProviderProvinceTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OrderingProviderProvinceTextBox(){
return OrderingProviderProvinceTextBox.getAttribute("value");
}

public void assertText_OrderingProviderProvinceTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OrderingProviderProvinceTextBox.getText());
}

public boolean verifyText_OrderingProviderProvinceTextBox(String expectedValue){
if(OrderingProviderProvinceTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OrderingProviderProvinceTextBox(String attributeName, String expectedValue){
if(OrderingProviderProvinceTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OrderingProviderProvinceTextBox(WebDriver driver, Properties properties){
if (getElement_OrderingProviderProvinceTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "OrderingProviderProvinceTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OrderingProviderProvinceTextBox(driver, properties)==null) return null;
}
OrderingProviderProvinceTextBox.isDisplayed();
return OrderingProviderProvinceTextBox;
}

public WebElement verifyEnabled_OrderingProviderProvinceTextBox(Properties properties) throws Exception {
try{
OrderingProviderProvinceTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OrderingProviderProvinceTextBox.isEnabled()) {
throw new Exception("OrderingProviderProvinceTextBox is not Enabled");
}
return OrderingProviderProvinceTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OrderingProviderProvinceTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "OrderingProviderProvinceTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OrderingProviderProvinceTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OrderingProviderProvinceTextBox).perform();
OrderingProviderProvinceTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_OrderingProviderNumberTextBox(String expectedValue, long millis) throws Exception {
OrderingProviderNumberTextBox.clear();
if(expectedValue.trim().length()>0){
OrderingProviderNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OrderingProviderNumberTextBox(Properties properties){
OrderingProviderNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OrderingProviderNumberTextBox(Properties properties){
OrderingProviderNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OrderingProviderNumberTextBox(){
return OrderingProviderNumberTextBox.getAttribute("value");
}

public void assertText_OrderingProviderNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OrderingProviderNumberTextBox.getText());
}

public boolean verifyText_OrderingProviderNumberTextBox(String expectedValue){
if(OrderingProviderNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OrderingProviderNumberTextBox(String attributeName, String expectedValue){
if(OrderingProviderNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OrderingProviderNumberTextBox(WebDriver driver, Properties properties){
if (getElement_OrderingProviderNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "OrderingProviderNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OrderingProviderNumberTextBox(driver, properties)==null) return null;
}
OrderingProviderNumberTextBox.isDisplayed();
return OrderingProviderNumberTextBox;
}

public WebElement verifyEnabled_OrderingProviderNumberTextBox(Properties properties) throws Exception {
try{
OrderingProviderNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OrderingProviderNumberTextBox.isEnabled()) {
throw new Exception("OrderingProviderNumberTextBox is not Enabled");
}
return OrderingProviderNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OrderingProviderNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "OrderingProviderNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OrderingProviderNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OrderingProviderNumberTextBox).perform();
OrderingProviderNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_OrderingProviderPostCodeTextBox(String expectedValue, long millis) throws Exception {
OrderingProviderPostCodeTextBox.clear();
if(expectedValue.trim().length()>0){
OrderingProviderPostCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OrderingProviderPostCodeTextBox(Properties properties){
OrderingProviderPostCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OrderingProviderPostCodeTextBox(Properties properties){
OrderingProviderPostCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OrderingProviderPostCodeTextBox(){
return OrderingProviderPostCodeTextBox.getAttribute("value");
}

public void assertText_OrderingProviderPostCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OrderingProviderPostCodeTextBox.getText());
}

public boolean verifyText_OrderingProviderPostCodeTextBox(String expectedValue){
if(OrderingProviderPostCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OrderingProviderPostCodeTextBox(String attributeName, String expectedValue){
if(OrderingProviderPostCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OrderingProviderPostCodeTextBox(WebDriver driver, Properties properties){
if (getElement_OrderingProviderPostCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "OrderingProviderPostCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OrderingProviderPostCodeTextBox(driver, properties)==null) return null;
}
OrderingProviderPostCodeTextBox.isDisplayed();
return OrderingProviderPostCodeTextBox;
}

public WebElement verifyEnabled_OrderingProviderPostCodeTextBox(Properties properties) throws Exception {
try{
OrderingProviderPostCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OrderingProviderPostCodeTextBox.isEnabled()) {
throw new Exception("OrderingProviderPostCodeTextBox is not Enabled");
}
return OrderingProviderPostCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OrderingProviderPostCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "OrderingProviderPostCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OrderingProviderPostCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OrderingProviderPostCodeTextBox).perform();
OrderingProviderPostCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton(Properties properties){
CancelButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelButton).click(CancelButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelButton(String attributeName, String expectedValue){
if(CancelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelButton(WebDriver driver, Properties properties){
if (getElement_CancelButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "CancelButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelButton(driver, properties)==null) return null;
}
CancelButton.isDisplayed();
return CancelButton;
}

public WebElement verifyEnabled_CancelButton(Properties properties) throws Exception {
try{
CancelButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelButton.isEnabled()) {
throw new Exception("CancelButton is not Enabled");
}
return CancelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveAndNewButton(Properties properties){
SaveAndNewButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndNewButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAndNewButton).click(SaveAndNewButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndNewButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAndNewButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAndNewButton(String attributeName, String expectedValue){
if(SaveAndNewButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAndNewButton(WebDriver driver, Properties properties){
if (getElement_SaveAndNewButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "SaveAndNewButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveAndNewButton(driver, properties)==null) return null;
}
SaveAndNewButton.isDisplayed();
return SaveAndNewButton;
}

public WebElement verifyEnabled_SaveAndNewButton(Properties properties) throws Exception {
try{
SaveAndNewButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveAndNewButton.isEnabled()) {
throw new Exception("SaveAndNewButton is not Enabled");
}
return SaveAndNewButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveAndNewButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "SaveAndNewButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveButton(Properties properties){
SaveButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveButton).click(SaveButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveButton(String attributeName, String expectedValue){
if(SaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveButton(WebDriver driver, Properties properties){
if (getElement_SaveButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "SaveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveButton(driver, properties)==null) return null;
}
SaveButton.isDisplayed();
return SaveButton;
}

public WebElement verifyEnabled_SaveButton(Properties properties) throws Exception {
try{
SaveButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveButton.isEnabled()) {
throw new Exception("SaveButton is not Enabled");
}
return SaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NewLabResultValueLabel(Properties properties){
NewLabResultValueLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewLabResultValueLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewLabResultValueLabel).click(NewLabResultValueLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewLabResultValueLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewLabResultValueLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NewLabResultValueLabel(){
return NewLabResultValueLabel.getText();
}

public void assertText_NewLabResultValueLabel(String expectedValue){
Assert.assertEquals(expectedValue, NewLabResultValueLabel.getText());
}

public boolean verifyText_NewLabResultValueLabel(String expectedValue){
if(NewLabResultValueLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NewLabResultValueLabel(String attributeName, String expectedValue){
if(NewLabResultValueLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewLabResultValueLabel(WebDriver driver, Properties properties){
if (getElement_NewLabResultValueLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "NewLabResultValueLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewLabResultValueLabel(driver, properties)==null) return null;
}
NewLabResultValueLabel.isDisplayed();
return NewLabResultValueLabel;
}

public WebElement verifyEnabled_NewLabResultValueLabel(Properties properties) throws Exception {
try{
NewLabResultValueLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewLabResultValueLabel.isEnabled()) {
throw new Exception("NewLabResultValueLabel is not Enabled");
}
return NewLabResultValueLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewLabResultValueLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "NewLabResultValueLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NewLabResultValueLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewLabResultValueLabel).perform();
NewLabResultValueLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseButton(Properties properties){
CloseButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CloseButton).click(CloseButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CloseButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CloseButton(String attributeName, String expectedValue){
if(CloseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CloseButton(WebDriver driver, Properties properties){
if (getElement_CloseButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LabResults.PAGE, "CloseButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CloseButton(driver, properties)==null) return null;
}
CloseButton.isDisplayed();
return CloseButton;
}

public WebElement verifyEnabled_CloseButton(Properties properties) throws Exception {
try{
CloseButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CloseButton.isEnabled()) {
throw new Exception("CloseButton is not Enabled");
}
return CloseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CloseButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LabResults.PAGE, "CloseButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "LabResults [NewButton]";
if (verifyPresent_NewButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [NewLabResultsLabel]";
if (verifyPresent_NewLabResultsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [ReportingLabNameLabel]";
if (verifyPresent_ReportingLabNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [UniqueExternalIDTextBox]";
if (verifyPresent_UniqueExternalIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [TestNameTextBox]";
if (verifyPresent_TestNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [IPHISCaseIdTextBox]";
if (verifyPresent_IPHISCaseIdTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [LabOrderIDTextBox]";
if (verifyPresent_LabOrderIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [TestCodeLabel]";
if (verifyPresent_TestCodeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [TestFacilityNameTextBox]";
if (verifyPresent_TestFacilityNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [ResultedTestCodeLabel]";
if (verifyPresent_ResultedTestCodeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [InterpretationValueLabel]";
if (verifyPresent_InterpretationValueLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [ObservationCodeLabel]";
if (verifyPresent_ObservationCodeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [ObservationValueTextBox]";
if (verifyPresent_ObservationValueTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [ObservationResultStatusLabel]";
if (verifyPresent_ObservationResultStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [SpecimenSourceTypeTextBox]";
if (verifyPresent_SpecimenSourceTypeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [CollectionDateTextBox]";
if (verifyPresent_CollectionDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [CollectionDateTimeTextBox]";
if (verifyPresent_CollectionDateTimeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [SpecimenSourceTextTextBox]";
if (verifyPresent_SpecimenSourceTextTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [SpecimenReceivedDateTextBox]";
if (verifyPresent_SpecimenReceivedDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [SpecimenReceivedDateTimeTextBox]";
if (verifyPresent_SpecimenReceivedDateTimeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [ReportedDateTextBox]";
if (verifyPresent_ReportedDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [ReportedDateTimeTextBox]";
if (verifyPresent_ReportedDateTimeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [TestRequestResultStatusLabel]";
if (verifyPresent_TestRequestResultStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [BodySiteTextBox]";
if (verifyPresent_BodySiteTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [SourceSystemfieldLabel]";
if (verifyPresent_SourceSystemfieldLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [PlacerRequisitionIdTextBox]";
if (verifyPresent_PlacerRequisitionIdTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [RequisitionDateTextBox]";
if (verifyPresent_RequisitionDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [RequisitionDateTimeTextBox]";
if (verifyPresent_RequisitionDateTimeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [OrderingPracGivenNameTextBox]";
if (verifyPresent_OrderingPracGivenNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [OrderingPracSecondNameTextBox]";
if (verifyPresent_OrderingPracSecondNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [OrderingPracFamilyNameTextBox]";
if (verifyPresent_OrderingPracFamilyNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [OrderingProviderCityTextBox]";
if (verifyPresent_OrderingProviderCityTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [OrderingPracAddressTextBox]";
if (verifyPresent_OrderingPracAddressTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [OrderingProviderProvinceTextBox]";
if (verifyPresent_OrderingProviderProvinceTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [OrderingProviderNumberTextBox]";
if (verifyPresent_OrderingProviderNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [OrderingProviderPostCodeTextBox]";
if (verifyPresent_OrderingProviderPostCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [SaveAndNewButton]";
if (verifyPresent_SaveAndNewButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [NewLabResultValueLabel]";
if (verifyPresent_NewLabResultValueLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LabResults [CloseButton]";
if (verifyPresent_CloseButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
