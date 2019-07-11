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

public class IMM_ForecastQuery extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.IMM_ForecastQuery";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ForecastQueryLabel")
private WebElement ForecastQueryLabel;
private String defaultvalue_ForecastQueryLabel = "Create Forecast Query";
public String defaultvalue_ForecastQueryLabel (){
return defaultvalue_ForecastQueryLabel;
}


@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateTextBox")
private WebElement DateTextBox;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HealthRegionTextBox")
private WebElement HealthRegionTextBox;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HealthRegionLabel")
private WebElement HealthRegionLabel;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DOBFromTextBox")
private WebElement DOBFromTextBox;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DOBToTextBox")
private WebElement DOBToTextBox;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ByDiseaseRadioButton")
private WebElement ByDiseaseRadioButton;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ISPALabel")
private WebElement ISPALabel;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddAllButton")
private WebElement AddAllButton;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenerateClientListButton")
private WebElement GenerateClientListButton;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TotalLabel")
private WebElement TotalLabel;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveQueryClientListButton")
private WebElement SaveQueryClientListButton;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveQueryClientListLabel")
private WebElement SaveQueryClientListLabel;
private String defaultvalue_SaveQueryClientListLabel = "Save Query and Client List";
public String defaultvalue_SaveQueryClientListLabel (){
return defaultvalue_SaveQueryClientListLabel;
}


@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "QueryNameTextBox")
private WebElement QueryNameTextBox;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "QueryTypeButton")
private WebElement QueryTypeButton;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "QueryTypeLabel")
private WebElement QueryTypeLabel;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InactivationDateTextBox")
private WebElement InactivationDateTextBox;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientListNameTextBox")
private WebElement ClientListNameTextBox;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ListSavedLabel")
private WebElement ListSavedLabel;
private String defaultvalue_ListSavedLabel = "Client List was successfully saved.";
public String defaultvalue_ListSavedLabel (){
return defaultvalue_ListSavedLabel;
}


@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "QueryIDLabel")
private WebElement QueryIDLabel;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchForecastQueryLabel")
private WebElement SearchForecastQueryLabel;
private String defaultvalue_SearchForecastQueryLabel = "Search Forecast Query";
public String defaultvalue_SearchForecastQueryLabel (){
return defaultvalue_SearchForecastQueryLabel;
}


@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "QueryIDTextBox")
private WebElement QueryIDTextBox;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Total1Label")
private WebElement Total1Label;
private String defaultvalue_Total1Label = "Total: 1";
public String defaultvalue_Total1Label (){
return defaultvalue_Total1Label;
}


@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ExpandButton")
private WebElement ExpandButton;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectListRadioButton")
private WebElement SelectListRadioButton;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UpdateClientListButton")
private WebElement UpdateClientListButton;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientListIDLink")
private WebElement ClientListIDLink;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnFromClientListButton")
private WebElement ReturnFromClientListButton;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenerateDocumentButton")
private WebElement GenerateDocumentButton;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CommTemplatesLabel")
private WebElement CommTemplatesLabel;
private String defaultvalue_CommTemplatesLabel = "Communication Templates";
public String defaultvalue_CommTemplatesLabel (){
return defaultvalue_CommTemplatesLabel;
}


@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EncounterGroupButton")
private WebElement EncounterGroupButton;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationLabel")
private WebElement ImmunizationLabel;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CategoryButton")
private WebElement CategoryButton;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CategoryLabel")
private WebElement CategoryLabel;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TemplatesButton")
private WebElement TemplatesButton;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TemplatesLabel")
private WebElement TemplatesLabel;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientListIDTextBox")
private WebElement ClientListIDTextBox;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HeaderFooterTextBox")
private WebElement HeaderFooterTextBox;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddressTextBox")
private WebElement AddressTextBox;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InvalidStatusTextBox")
private WebElement InvalidStatusTextBox;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConsentBoxTextBox")
private WebElement ConsentBoxTextBox;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SuspensionDateTextBox")
private WebElement SuspensionDateTextBox;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IncludeOIIDTextBox")
private WebElement IncludeOIIDTextBox;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnDateTextBox")
private WebElement ReturnDateTextBox;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreviewReportButton")
private WebElement PreviewReportButton;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveSendReportButton")
private WebElement SaveSendReportButton;

@SearchWith (inPage = IMM_ForecastQuery.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CloseCTWindowButton")
private WebElement CloseCTWindowButton;

public void click_ForecastQueryLabel(Properties properties){
ForecastQueryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ForecastQueryLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ForecastQueryLabel).click(ForecastQueryLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ForecastQueryLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ForecastQueryLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ForecastQueryLabel(){
return ForecastQueryLabel.getText();
}

public void assertText_ForecastQueryLabel(String expectedValue){
Assert.assertEquals(expectedValue, ForecastQueryLabel.getText());
}

public boolean verifyText_ForecastQueryLabel(String expectedValue){
if(ForecastQueryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ForecastQueryLabel(String attributeName, String expectedValue){
if(ForecastQueryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ForecastQueryLabel(WebDriver driver, Properties properties){
if (getElement_ForecastQueryLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "ForecastQueryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ForecastQueryLabel(driver, properties)==null) return null;
}
ForecastQueryLabel.isDisplayed();
return ForecastQueryLabel;
}

public WebElement verifyEnabled_ForecastQueryLabel(Properties properties) throws Exception {
try{
ForecastQueryLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ForecastQueryLabel.isEnabled()) {
throw new Exception("ForecastQueryLabel is not Enabled");
}
return ForecastQueryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ForecastQueryLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "ForecastQueryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ForecastQueryLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ForecastQueryLabel).perform();
ForecastQueryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DateTextBox(String expectedValue, long millis) throws Exception {
DateTextBox.clear();
if(expectedValue.trim().length()>0){
DateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateTextBox(Properties properties){
DateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateTextBox(Properties properties){
DateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateTextBox(){
return DateTextBox.getAttribute("value");
}

public void assertText_DateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateTextBox.getText());
}

public boolean verifyText_DateTextBox(String expectedValue){
if(DateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateTextBox(String attributeName, String expectedValue){
if(DateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateTextBox(WebDriver driver, Properties properties){
if (getElement_DateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "DateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateTextBox(driver, properties)==null) return null;
}
DateTextBox.isDisplayed();
return DateTextBox;
}

public WebElement verifyEnabled_DateTextBox(Properties properties) throws Exception {
try{
DateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateTextBox.isEnabled()) {
throw new Exception("DateTextBox is not Enabled");
}
return DateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "DateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateTextBox).perform();
DateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_HealthRegionTextBox(String expectedValue, long millis) throws Exception {
HealthRegionTextBox.clear();
if(expectedValue.trim().length()>0){
HealthRegionTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HealthRegionTextBox(Properties properties){
HealthRegionTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HealthRegionTextBox(Properties properties){
HealthRegionTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HealthRegionTextBox(){
return HealthRegionTextBox.getAttribute("value");
}

public void assertText_HealthRegionTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HealthRegionTextBox.getText());
}

public boolean verifyText_HealthRegionTextBox(String expectedValue){
if(HealthRegionTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HealthRegionTextBox(String attributeName, String expectedValue){
if(HealthRegionTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HealthRegionTextBox(WebDriver driver, Properties properties){
if (getElement_HealthRegionTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "HealthRegionTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HealthRegionTextBox(driver, properties)==null) return null;
}
HealthRegionTextBox.isDisplayed();
return HealthRegionTextBox;
}

public WebElement verifyEnabled_HealthRegionTextBox(Properties properties) throws Exception {
try{
HealthRegionTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HealthRegionTextBox.isEnabled()) {
throw new Exception("HealthRegionTextBox is not Enabled");
}
return HealthRegionTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HealthRegionTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "HealthRegionTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HealthRegionTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HealthRegionTextBox).perform();
HealthRegionTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HealthRegionLabel(Properties properties){
HealthRegionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HealthRegionLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HealthRegionLabel).click(HealthRegionLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HealthRegionLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HealthRegionLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HealthRegionLabel(){
return HealthRegionLabel.getText();
}

public void assertText_HealthRegionLabel(String expectedValue){
Assert.assertEquals(expectedValue, HealthRegionLabel.getText());
}

public boolean verifyText_HealthRegionLabel(String expectedValue){
if(HealthRegionLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HealthRegionLabel(String attributeName, String expectedValue){
if(HealthRegionLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HealthRegionLabel(WebDriver driver, Properties properties){
if (getElement_HealthRegionLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "HealthRegionLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HealthRegionLabel(driver, properties)==null) return null;
}
HealthRegionLabel.isDisplayed();
return HealthRegionLabel;
}

public WebElement verifyEnabled_HealthRegionLabel(Properties properties) throws Exception {
try{
HealthRegionLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HealthRegionLabel.isEnabled()) {
throw new Exception("HealthRegionLabel is not Enabled");
}
return HealthRegionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HealthRegionLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "HealthRegionLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HealthRegionLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HealthRegionLabel).perform();
HealthRegionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DOBFromTextBox(String expectedValue, long millis) throws Exception {
DOBFromTextBox.clear();
if(expectedValue.trim().length()>0){
DOBFromTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DOBFromTextBox(Properties properties){
DOBFromTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBFromTextBox(Properties properties){
DOBFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DOBFromTextBox(){
return DOBFromTextBox.getAttribute("value");
}

public void assertText_DOBFromTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DOBFromTextBox.getText());
}

public boolean verifyText_DOBFromTextBox(String expectedValue){
if(DOBFromTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DOBFromTextBox(String attributeName, String expectedValue){
if(DOBFromTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DOBFromTextBox(WebDriver driver, Properties properties){
if (getElement_DOBFromTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "DOBFromTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DOBFromTextBox(driver, properties)==null) return null;
}
DOBFromTextBox.isDisplayed();
return DOBFromTextBox;
}

public WebElement verifyEnabled_DOBFromTextBox(Properties properties) throws Exception {
try{
DOBFromTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DOBFromTextBox.isEnabled()) {
throw new Exception("DOBFromTextBox is not Enabled");
}
return DOBFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DOBFromTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "DOBFromTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBFromTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DOBFromTextBox).perform();
DOBFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DOBToTextBox(String expectedValue, long millis) throws Exception {
DOBToTextBox.clear();
if(expectedValue.trim().length()>0){
DOBToTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DOBToTextBox(Properties properties){
DOBToTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBToTextBox(Properties properties){
DOBToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DOBToTextBox(){
return DOBToTextBox.getAttribute("value");
}

public void assertText_DOBToTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DOBToTextBox.getText());
}

public boolean verifyText_DOBToTextBox(String expectedValue){
if(DOBToTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DOBToTextBox(String attributeName, String expectedValue){
if(DOBToTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DOBToTextBox(WebDriver driver, Properties properties){
if (getElement_DOBToTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "DOBToTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DOBToTextBox(driver, properties)==null) return null;
}
DOBToTextBox.isDisplayed();
return DOBToTextBox;
}

public WebElement verifyEnabled_DOBToTextBox(Properties properties) throws Exception {
try{
DOBToTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DOBToTextBox.isEnabled()) {
throw new Exception("DOBToTextBox is not Enabled");
}
return DOBToTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DOBToTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "DOBToTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBToTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DOBToTextBox).perform();
DOBToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ByDiseaseRadioButton(String attributeName, String expectedValue){
if(ByDiseaseRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ByDiseaseRadioButton(WebDriver driver, Properties properties){
if (getElement_ByDiseaseRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "ByDiseaseRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ByDiseaseRadioButton(driver, properties)==null) return null;
}
ByDiseaseRadioButton.isDisplayed();
return ByDiseaseRadioButton;
}

public WebElement verifyEnabled_ByDiseaseRadioButton(Properties properties) throws Exception {
try{
ByDiseaseRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ByDiseaseRadioButton.isEnabled()) {
throw new Exception("ByDiseaseRadioButton is not Enabled");
}
return ByDiseaseRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ByDiseaseRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "ByDiseaseRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ByDiseaseRadioButton(Properties properties){
if(!ByDiseaseRadioButton.isSelected()){
ByDiseaseRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ByDiseaseRadioButton(){
return ByDiseaseRadioButton.isSelected();
}

public void click_ISPALabel(Properties properties){
ISPALabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ISPALabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ISPALabel).click(ISPALabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ISPALabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ISPALabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ISPALabel(){
return ISPALabel.getText();
}

public void assertText_ISPALabel(String expectedValue){
Assert.assertEquals(expectedValue, ISPALabel.getText());
}

public boolean verifyText_ISPALabel(String expectedValue){
if(ISPALabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ISPALabel(String attributeName, String expectedValue){
if(ISPALabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ISPALabel(WebDriver driver, Properties properties){
if (getElement_ISPALabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "ISPALabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ISPALabel(driver, properties)==null) return null;
}
ISPALabel.isDisplayed();
return ISPALabel;
}

public WebElement verifyEnabled_ISPALabel(Properties properties) throws Exception {
try{
ISPALabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ISPALabel.isEnabled()) {
throw new Exception("ISPALabel is not Enabled");
}
return ISPALabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ISPALabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "ISPALabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ISPALabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ISPALabel).perform();
ISPALabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAllButton(Properties properties){
AddAllButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAllButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddAllButton).click(AddAllButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAllButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddAllButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddAllButton(String attributeName, String expectedValue){
if(AddAllButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddAllButton(WebDriver driver, Properties properties){
if (getElement_AddAllButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "AddAllButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddAllButton(driver, properties)==null) return null;
}
AddAllButton.isDisplayed();
return AddAllButton;
}

public WebElement verifyEnabled_AddAllButton(Properties properties) throws Exception {
try{
AddAllButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddAllButton.isEnabled()) {
throw new Exception("AddAllButton is not Enabled");
}
return AddAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddAllButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "AddAllButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_GenerateClientListButton(Properties properties){
GenerateClientListButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenerateClientListButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenerateClientListButton).click(GenerateClientListButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenerateClientListButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenerateClientListButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenerateClientListButton(String attributeName, String expectedValue){
if(GenerateClientListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenerateClientListButton(WebDriver driver, Properties properties){
if (getElement_GenerateClientListButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "GenerateClientListButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenerateClientListButton(driver, properties)==null) return null;
}
GenerateClientListButton.isDisplayed();
return GenerateClientListButton;
}

public WebElement verifyEnabled_GenerateClientListButton(Properties properties) throws Exception {
try{
GenerateClientListButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenerateClientListButton.isEnabled()) {
throw new Exception("GenerateClientListButton is not Enabled");
}
return GenerateClientListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenerateClientListButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "GenerateClientListButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_TotalLabel(Properties properties){
TotalLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TotalLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TotalLabel).click(TotalLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TotalLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TotalLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TotalLabel(){
return TotalLabel.getText();
}

public void assertText_TotalLabel(String expectedValue){
Assert.assertEquals(expectedValue, TotalLabel.getText());
}

public boolean verifyText_TotalLabel(String expectedValue){
if(TotalLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TotalLabel(String attributeName, String expectedValue){
if(TotalLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TotalLabel(WebDriver driver, Properties properties){
if (getElement_TotalLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "TotalLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TotalLabel(driver, properties)==null) return null;
}
TotalLabel.isDisplayed();
return TotalLabel;
}

public WebElement verifyEnabled_TotalLabel(Properties properties) throws Exception {
try{
TotalLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TotalLabel.isEnabled()) {
throw new Exception("TotalLabel is not Enabled");
}
return TotalLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TotalLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "TotalLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TotalLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TotalLabel).perform();
TotalLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveQueryClientListButton(Properties properties){
SaveQueryClientListButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveQueryClientListButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveQueryClientListButton).click(SaveQueryClientListButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveQueryClientListButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveQueryClientListButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveQueryClientListButton(String attributeName, String expectedValue){
if(SaveQueryClientListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveQueryClientListButton(WebDriver driver, Properties properties){
if (getElement_SaveQueryClientListButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "SaveQueryClientListButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveQueryClientListButton(driver, properties)==null) return null;
}
SaveQueryClientListButton.isDisplayed();
return SaveQueryClientListButton;
}

public WebElement verifyEnabled_SaveQueryClientListButton(Properties properties) throws Exception {
try{
SaveQueryClientListButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveQueryClientListButton.isEnabled()) {
throw new Exception("SaveQueryClientListButton is not Enabled");
}
return SaveQueryClientListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveQueryClientListButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "SaveQueryClientListButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveQueryClientListLabel(Properties properties){
SaveQueryClientListLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveQueryClientListLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveQueryClientListLabel).click(SaveQueryClientListLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveQueryClientListLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveQueryClientListLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SaveQueryClientListLabel(){
return SaveQueryClientListLabel.getText();
}

public void assertText_SaveQueryClientListLabel(String expectedValue){
Assert.assertEquals(expectedValue, SaveQueryClientListLabel.getText());
}

public boolean verifyText_SaveQueryClientListLabel(String expectedValue){
if(SaveQueryClientListLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SaveQueryClientListLabel(String attributeName, String expectedValue){
if(SaveQueryClientListLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveQueryClientListLabel(WebDriver driver, Properties properties){
if (getElement_SaveQueryClientListLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "SaveQueryClientListLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveQueryClientListLabel(driver, properties)==null) return null;
}
SaveQueryClientListLabel.isDisplayed();
return SaveQueryClientListLabel;
}

public WebElement verifyEnabled_SaveQueryClientListLabel(Properties properties) throws Exception {
try{
SaveQueryClientListLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveQueryClientListLabel.isEnabled()) {
throw new Exception("SaveQueryClientListLabel is not Enabled");
}
return SaveQueryClientListLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveQueryClientListLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "SaveQueryClientListLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SaveQueryClientListLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveQueryClientListLabel).perform();
SaveQueryClientListLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_QueryNameTextBox(String expectedValue, long millis) throws Exception {
QueryNameTextBox.clear();
if(expectedValue.trim().length()>0){
QueryNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_QueryNameTextBox(Properties properties){
QueryNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QueryNameTextBox(Properties properties){
QueryNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_QueryNameTextBox(){
return QueryNameTextBox.getAttribute("value");
}

public void assertText_QueryNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, QueryNameTextBox.getText());
}

public boolean verifyText_QueryNameTextBox(String expectedValue){
if(QueryNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_QueryNameTextBox(String attributeName, String expectedValue){
if(QueryNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QueryNameTextBox(WebDriver driver, Properties properties){
if (getElement_QueryNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "QueryNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_QueryNameTextBox(driver, properties)==null) return null;
}
QueryNameTextBox.isDisplayed();
return QueryNameTextBox;
}

public WebElement verifyEnabled_QueryNameTextBox(Properties properties) throws Exception {
try{
QueryNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!QueryNameTextBox.isEnabled()) {
throw new Exception("QueryNameTextBox is not Enabled");
}
return QueryNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QueryNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "QueryNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QueryNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(QueryNameTextBox).perform();
QueryNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QueryTypeButton(Properties properties){
QueryTypeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QueryTypeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(QueryTypeButton).click(QueryTypeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QueryTypeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QueryTypeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_QueryTypeButton(String attributeName, String expectedValue){
if(QueryTypeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QueryTypeButton(WebDriver driver, Properties properties){
if (getElement_QueryTypeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "QueryTypeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_QueryTypeButton(driver, properties)==null) return null;
}
QueryTypeButton.isDisplayed();
return QueryTypeButton;
}

public WebElement verifyEnabled_QueryTypeButton(Properties properties) throws Exception {
try{
QueryTypeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!QueryTypeButton.isEnabled()) {
throw new Exception("QueryTypeButton is not Enabled");
}
return QueryTypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QueryTypeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "QueryTypeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_QueryTypeLabel(Properties properties){
QueryTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QueryTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(QueryTypeLabel).click(QueryTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QueryTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QueryTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_QueryTypeLabel(){
return QueryTypeLabel.getText();
}

public void assertText_QueryTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, QueryTypeLabel.getText());
}

public boolean verifyText_QueryTypeLabel(String expectedValue){
if(QueryTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_QueryTypeLabel(String attributeName, String expectedValue){
if(QueryTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QueryTypeLabel(WebDriver driver, Properties properties){
if (getElement_QueryTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "QueryTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_QueryTypeLabel(driver, properties)==null) return null;
}
QueryTypeLabel.isDisplayed();
return QueryTypeLabel;
}

public WebElement verifyEnabled_QueryTypeLabel(Properties properties) throws Exception {
try{
QueryTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!QueryTypeLabel.isEnabled()) {
throw new Exception("QueryTypeLabel is not Enabled");
}
return QueryTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QueryTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "QueryTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QueryTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(QueryTypeLabel).perform();
QueryTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_InactivationDateTextBox(String expectedValue, long millis) throws Exception {
InactivationDateTextBox.clear();
if(expectedValue.trim().length()>0){
InactivationDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_InactivationDateTextBox(Properties properties){
InactivationDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InactivationDateTextBox(Properties properties){
InactivationDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InactivationDateTextBox(){
return InactivationDateTextBox.getAttribute("value");
}

public void assertText_InactivationDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, InactivationDateTextBox.getText());
}

public boolean verifyText_InactivationDateTextBox(String expectedValue){
if(InactivationDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InactivationDateTextBox(String attributeName, String expectedValue){
if(InactivationDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InactivationDateTextBox(WebDriver driver, Properties properties){
if (getElement_InactivationDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "InactivationDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InactivationDateTextBox(driver, properties)==null) return null;
}
InactivationDateTextBox.isDisplayed();
return InactivationDateTextBox;
}

public WebElement verifyEnabled_InactivationDateTextBox(Properties properties) throws Exception {
try{
InactivationDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InactivationDateTextBox.isEnabled()) {
throw new Exception("InactivationDateTextBox is not Enabled");
}
return InactivationDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InactivationDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "InactivationDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InactivationDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InactivationDateTextBox).perform();
InactivationDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ClientListNameTextBox(String expectedValue, long millis) throws Exception {
ClientListNameTextBox.clear();
if(expectedValue.trim().length()>0){
ClientListNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClientListNameTextBox(Properties properties){
ClientListNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientListNameTextBox(Properties properties){
ClientListNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientListNameTextBox(){
return ClientListNameTextBox.getAttribute("value");
}

public void assertText_ClientListNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ClientListNameTextBox.getText());
}

public boolean verifyText_ClientListNameTextBox(String expectedValue){
if(ClientListNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientListNameTextBox(String attributeName, String expectedValue){
if(ClientListNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientListNameTextBox(WebDriver driver, Properties properties){
if (getElement_ClientListNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "ClientListNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientListNameTextBox(driver, properties)==null) return null;
}
ClientListNameTextBox.isDisplayed();
return ClientListNameTextBox;
}

public WebElement verifyEnabled_ClientListNameTextBox(Properties properties) throws Exception {
try{
ClientListNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientListNameTextBox.isEnabled()) {
throw new Exception("ClientListNameTextBox is not Enabled");
}
return ClientListNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientListNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "ClientListNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientListNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientListNameTextBox).perform();
ClientListNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "SaveButton");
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
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ListSavedLabel(Properties properties){
ListSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ListSavedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ListSavedLabel).click(ListSavedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ListSavedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ListSavedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ListSavedLabel(){
return ListSavedLabel.getText();
}

public void assertText_ListSavedLabel(String expectedValue){
Assert.assertEquals(expectedValue, ListSavedLabel.getText());
}

public boolean verifyText_ListSavedLabel(String expectedValue){
if(ListSavedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ListSavedLabel(String attributeName, String expectedValue){
if(ListSavedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ListSavedLabel(WebDriver driver, Properties properties){
if (getElement_ListSavedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "ListSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ListSavedLabel(driver, properties)==null) return null;
}
ListSavedLabel.isDisplayed();
return ListSavedLabel;
}

public WebElement verifyEnabled_ListSavedLabel(Properties properties) throws Exception {
try{
ListSavedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ListSavedLabel.isEnabled()) {
throw new Exception("ListSavedLabel is not Enabled");
}
return ListSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ListSavedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "ListSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ListSavedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ListSavedLabel).perform();
ListSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QueryIDLabel(Properties properties){
QueryIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QueryIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(QueryIDLabel).click(QueryIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QueryIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QueryIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_QueryIDLabel(){
return QueryIDLabel.getText();
}

public void assertText_QueryIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, QueryIDLabel.getText());
}

public boolean verifyText_QueryIDLabel(String expectedValue){
if(QueryIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_QueryIDLabel(String attributeName, String expectedValue){
if(QueryIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QueryIDLabel(WebDriver driver, Properties properties){
if (getElement_QueryIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "QueryIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_QueryIDLabel(driver, properties)==null) return null;
}
QueryIDLabel.isDisplayed();
return QueryIDLabel;
}

public WebElement verifyEnabled_QueryIDLabel(Properties properties) throws Exception {
try{
QueryIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!QueryIDLabel.isEnabled()) {
throw new Exception("QueryIDLabel is not Enabled");
}
return QueryIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QueryIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "QueryIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QueryIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(QueryIDLabel).perform();
QueryIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchForecastQueryLabel(Properties properties){
SearchForecastQueryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchForecastQueryLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchForecastQueryLabel).click(SearchForecastQueryLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchForecastQueryLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchForecastQueryLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchForecastQueryLabel(){
return SearchForecastQueryLabel.getText();
}

public void assertText_SearchForecastQueryLabel(String expectedValue){
Assert.assertEquals(expectedValue, SearchForecastQueryLabel.getText());
}

public boolean verifyText_SearchForecastQueryLabel(String expectedValue){
if(SearchForecastQueryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchForecastQueryLabel(String attributeName, String expectedValue){
if(SearchForecastQueryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchForecastQueryLabel(WebDriver driver, Properties properties){
if (getElement_SearchForecastQueryLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "SearchForecastQueryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchForecastQueryLabel(driver, properties)==null) return null;
}
SearchForecastQueryLabel.isDisplayed();
return SearchForecastQueryLabel;
}

public WebElement verifyEnabled_SearchForecastQueryLabel(Properties properties) throws Exception {
try{
SearchForecastQueryLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchForecastQueryLabel.isEnabled()) {
throw new Exception("SearchForecastQueryLabel is not Enabled");
}
return SearchForecastQueryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchForecastQueryLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "SearchForecastQueryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchForecastQueryLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchForecastQueryLabel).perform();
SearchForecastQueryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_QueryIDTextBox(String expectedValue, long millis) throws Exception {
QueryIDTextBox.clear();
if(expectedValue.trim().length()>0){
QueryIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_QueryIDTextBox(Properties properties){
QueryIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QueryIDTextBox(Properties properties){
QueryIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_QueryIDTextBox(){
return QueryIDTextBox.getAttribute("value");
}

public void assertText_QueryIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, QueryIDTextBox.getText());
}

public boolean verifyText_QueryIDTextBox(String expectedValue){
if(QueryIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_QueryIDTextBox(String attributeName, String expectedValue){
if(QueryIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QueryIDTextBox(WebDriver driver, Properties properties){
if (getElement_QueryIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "QueryIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_QueryIDTextBox(driver, properties)==null) return null;
}
QueryIDTextBox.isDisplayed();
return QueryIDTextBox;
}

public WebElement verifyEnabled_QueryIDTextBox(Properties properties) throws Exception {
try{
QueryIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!QueryIDTextBox.isEnabled()) {
throw new Exception("QueryIDTextBox is not Enabled");
}
return QueryIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QueryIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "QueryIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QueryIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(QueryIDTextBox).perform();
QueryIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton(Properties properties){
SearchButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchButton).click(SearchButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchButton(String attributeName, String expectedValue){
if(SearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchButton(WebDriver driver, Properties properties){
if (getElement_SearchButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "SearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchButton(driver, properties)==null) return null;
}
SearchButton.isDisplayed();
return SearchButton;
}

public WebElement verifyEnabled_SearchButton(Properties properties) throws Exception {
try{
SearchButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchButton.isEnabled()) {
throw new Exception("SearchButton is not Enabled");
}
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_Total1Label(Properties properties){
Total1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Total1Label_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Total1Label).click(Total1Label).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Total1Label_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Total1Label);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Total1Label(){
return Total1Label.getText();
}

public void assertText_Total1Label(String expectedValue){
Assert.assertEquals(expectedValue, Total1Label.getText());
}

public boolean verifyText_Total1Label(String expectedValue){
if(Total1Label.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Total1Label(String attributeName, String expectedValue){
if(Total1Label.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Total1Label(WebDriver driver, Properties properties){
if (getElement_Total1Label(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "Total1Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Total1Label(driver, properties)==null) return null;
}
Total1Label.isDisplayed();
return Total1Label;
}

public WebElement verifyEnabled_Total1Label(Properties properties) throws Exception {
try{
Total1Label.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Total1Label.isEnabled()) {
throw new Exception("Total1Label is not Enabled");
}
return Total1Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Total1Label(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "Total1Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Total1Label(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Total1Label).perform();
Total1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExpandButton(Properties properties){
ExpandButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExpandButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExpandButton).click(ExpandButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExpandButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ExpandButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ExpandButton(String attributeName, String expectedValue){
if(ExpandButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExpandButton(WebDriver driver, Properties properties){
if (getElement_ExpandButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "ExpandButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ExpandButton(driver, properties)==null) return null;
}
ExpandButton.isDisplayed();
return ExpandButton;
}

public WebElement verifyEnabled_ExpandButton(Properties properties) throws Exception {
try{
ExpandButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ExpandButton.isEnabled()) {
throw new Exception("ExpandButton is not Enabled");
}
return ExpandButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExpandButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "ExpandButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SelectListRadioButton(String attributeName, String expectedValue){
if(SelectListRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectListRadioButton(WebDriver driver, Properties properties){
if (getElement_SelectListRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "SelectListRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectListRadioButton(driver, properties)==null) return null;
}
SelectListRadioButton.isDisplayed();
return SelectListRadioButton;
}

public WebElement verifyEnabled_SelectListRadioButton(Properties properties) throws Exception {
try{
SelectListRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectListRadioButton.isEnabled()) {
throw new Exception("SelectListRadioButton is not Enabled");
}
return SelectListRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectListRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "SelectListRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectListRadioButton(Properties properties){
if(!SelectListRadioButton.isSelected()){
SelectListRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectListRadioButton(){
return SelectListRadioButton.isSelected();
}

public void click_UpdateClientListButton(Properties properties){
UpdateClientListButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateClientListButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateClientListButton).click(UpdateClientListButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateClientListButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateClientListButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateClientListButton(String attributeName, String expectedValue){
if(UpdateClientListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateClientListButton(WebDriver driver, Properties properties){
if (getElement_UpdateClientListButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "UpdateClientListButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UpdateClientListButton(driver, properties)==null) return null;
}
UpdateClientListButton.isDisplayed();
return UpdateClientListButton;
}

public WebElement verifyEnabled_UpdateClientListButton(Properties properties) throws Exception {
try{
UpdateClientListButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UpdateClientListButton.isEnabled()) {
throw new Exception("UpdateClientListButton is not Enabled");
}
return UpdateClientListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateClientListButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "UpdateClientListButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClientListIDLink(Properties properties){
ClientListIDLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientListIDLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientListIDLink).click(ClientListIDLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientListIDLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientListIDLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientListIDLink(){
return ClientListIDLink.getText();
}

public void assertText_ClientListIDLink(String expectedValue){
Assert.assertEquals(expectedValue, ClientListIDLink.getText());
}

public boolean verifyText_ClientListIDLink(String expectedValue){
if(ClientListIDLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientListIDLink(String attributeName, String expectedValue){
if(ClientListIDLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientListIDLink(WebDriver driver, Properties properties){
if (getElement_ClientListIDLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "ClientListIDLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientListIDLink(driver, properties)==null) return null;
}
ClientListIDLink.isDisplayed();
return ClientListIDLink;
}

public WebElement verifyEnabled_ClientListIDLink(Properties properties) throws Exception {
try{
ClientListIDLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientListIDLink.isEnabled()) {
throw new Exception("ClientListIDLink is not Enabled");
}
return ClientListIDLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientListIDLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "ClientListIDLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientListIDLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientListIDLink).perform();
ClientListIDLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnFromClientListButton(Properties properties){
ReturnFromClientListButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnFromClientListButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnFromClientListButton).click(ReturnFromClientListButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnFromClientListButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnFromClientListButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnFromClientListButton(String attributeName, String expectedValue){
if(ReturnFromClientListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnFromClientListButton(WebDriver driver, Properties properties){
if (getElement_ReturnFromClientListButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "ReturnFromClientListButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReturnFromClientListButton(driver, properties)==null) return null;
}
ReturnFromClientListButton.isDisplayed();
return ReturnFromClientListButton;
}

public WebElement verifyEnabled_ReturnFromClientListButton(Properties properties) throws Exception {
try{
ReturnFromClientListButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReturnFromClientListButton.isEnabled()) {
throw new Exception("ReturnFromClientListButton is not Enabled");
}
return ReturnFromClientListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnFromClientListButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "ReturnFromClientListButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_GenerateDocumentButton(Properties properties){
GenerateDocumentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenerateDocumentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenerateDocumentButton).click(GenerateDocumentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenerateDocumentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenerateDocumentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenerateDocumentButton(String attributeName, String expectedValue){
if(GenerateDocumentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenerateDocumentButton(WebDriver driver, Properties properties){
if (getElement_GenerateDocumentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "GenerateDocumentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenerateDocumentButton(driver, properties)==null) return null;
}
GenerateDocumentButton.isDisplayed();
return GenerateDocumentButton;
}

public WebElement verifyEnabled_GenerateDocumentButton(Properties properties) throws Exception {
try{
GenerateDocumentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenerateDocumentButton.isEnabled()) {
throw new Exception("GenerateDocumentButton is not Enabled");
}
return GenerateDocumentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenerateDocumentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "GenerateDocumentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CommTemplatesLabel(Properties properties){
CommTemplatesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CommTemplatesLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CommTemplatesLabel).click(CommTemplatesLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CommTemplatesLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CommTemplatesLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CommTemplatesLabel(){
return CommTemplatesLabel.getText();
}

public void assertText_CommTemplatesLabel(String expectedValue){
Assert.assertEquals(expectedValue, CommTemplatesLabel.getText());
}

public boolean verifyText_CommTemplatesLabel(String expectedValue){
if(CommTemplatesLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CommTemplatesLabel(String attributeName, String expectedValue){
if(CommTemplatesLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CommTemplatesLabel(WebDriver driver, Properties properties){
if (getElement_CommTemplatesLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "CommTemplatesLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CommTemplatesLabel(driver, properties)==null) return null;
}
CommTemplatesLabel.isDisplayed();
return CommTemplatesLabel;
}

public WebElement verifyEnabled_CommTemplatesLabel(Properties properties) throws Exception {
try{
CommTemplatesLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CommTemplatesLabel.isEnabled()) {
throw new Exception("CommTemplatesLabel is not Enabled");
}
return CommTemplatesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CommTemplatesLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "CommTemplatesLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CommTemplatesLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CommTemplatesLabel).perform();
CommTemplatesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EncounterGroupButton(Properties properties){
EncounterGroupButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EncounterGroupButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EncounterGroupButton).click(EncounterGroupButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EncounterGroupButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EncounterGroupButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EncounterGroupButton(String attributeName, String expectedValue){
if(EncounterGroupButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EncounterGroupButton(WebDriver driver, Properties properties){
if (getElement_EncounterGroupButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "EncounterGroupButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EncounterGroupButton(driver, properties)==null) return null;
}
EncounterGroupButton.isDisplayed();
return EncounterGroupButton;
}

public WebElement verifyEnabled_EncounterGroupButton(Properties properties) throws Exception {
try{
EncounterGroupButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EncounterGroupButton.isEnabled()) {
throw new Exception("EncounterGroupButton is not Enabled");
}
return EncounterGroupButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EncounterGroupButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "EncounterGroupButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ImmunizationLabel(Properties properties){
ImmunizationLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationLabel).click(ImmunizationLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationLabel(){
return ImmunizationLabel.getText();
}

public void assertText_ImmunizationLabel(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationLabel.getText());
}

public boolean verifyText_ImmunizationLabel(String expectedValue){
if(ImmunizationLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationLabel(String attributeName, String expectedValue){
if(ImmunizationLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationLabel(WebDriver driver, Properties properties){
if (getElement_ImmunizationLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "ImmunizationLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizationLabel(driver, properties)==null) return null;
}
ImmunizationLabel.isDisplayed();
return ImmunizationLabel;
}

public WebElement verifyEnabled_ImmunizationLabel(Properties properties) throws Exception {
try{
ImmunizationLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizationLabel.isEnabled()) {
throw new Exception("ImmunizationLabel is not Enabled");
}
return ImmunizationLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "ImmunizationLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationLabel).perform();
ImmunizationLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CategoryButton(Properties properties){
CategoryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CategoryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CategoryButton).click(CategoryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CategoryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CategoryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CategoryButton(String attributeName, String expectedValue){
if(CategoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CategoryButton(WebDriver driver, Properties properties){
if (getElement_CategoryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "CategoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CategoryButton(driver, properties)==null) return null;
}
CategoryButton.isDisplayed();
return CategoryButton;
}

public WebElement verifyEnabled_CategoryButton(Properties properties) throws Exception {
try{
CategoryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CategoryButton.isEnabled()) {
throw new Exception("CategoryButton is not Enabled");
}
return CategoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CategoryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "CategoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CategoryLabel(Properties properties){
CategoryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CategoryLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CategoryLabel).click(CategoryLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CategoryLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CategoryLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CategoryLabel(){
return CategoryLabel.getText();
}

public void assertText_CategoryLabel(String expectedValue){
Assert.assertEquals(expectedValue, CategoryLabel.getText());
}

public boolean verifyText_CategoryLabel(String expectedValue){
if(CategoryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CategoryLabel(String attributeName, String expectedValue){
if(CategoryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CategoryLabel(WebDriver driver, Properties properties){
if (getElement_CategoryLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "CategoryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CategoryLabel(driver, properties)==null) return null;
}
CategoryLabel.isDisplayed();
return CategoryLabel;
}

public WebElement verifyEnabled_CategoryLabel(Properties properties) throws Exception {
try{
CategoryLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CategoryLabel.isEnabled()) {
throw new Exception("CategoryLabel is not Enabled");
}
return CategoryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CategoryLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "CategoryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CategoryLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CategoryLabel).perform();
CategoryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TemplatesButton(Properties properties){
TemplatesButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TemplatesButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TemplatesButton).click(TemplatesButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TemplatesButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TemplatesButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_TemplatesButton(String attributeName, String expectedValue){
if(TemplatesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TemplatesButton(WebDriver driver, Properties properties){
if (getElement_TemplatesButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "TemplatesButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TemplatesButton(driver, properties)==null) return null;
}
TemplatesButton.isDisplayed();
return TemplatesButton;
}

public WebElement verifyEnabled_TemplatesButton(Properties properties) throws Exception {
try{
TemplatesButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TemplatesButton.isEnabled()) {
throw new Exception("TemplatesButton is not Enabled");
}
return TemplatesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TemplatesButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "TemplatesButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_TemplatesLabel(Properties properties){
TemplatesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TemplatesLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TemplatesLabel).click(TemplatesLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TemplatesLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TemplatesLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TemplatesLabel(){
return TemplatesLabel.getText();
}

public void assertText_TemplatesLabel(String expectedValue){
Assert.assertEquals(expectedValue, TemplatesLabel.getText());
}

public boolean verifyText_TemplatesLabel(String expectedValue){
if(TemplatesLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TemplatesLabel(String attributeName, String expectedValue){
if(TemplatesLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TemplatesLabel(WebDriver driver, Properties properties){
if (getElement_TemplatesLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "TemplatesLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TemplatesLabel(driver, properties)==null) return null;
}
TemplatesLabel.isDisplayed();
return TemplatesLabel;
}

public WebElement verifyEnabled_TemplatesLabel(Properties properties) throws Exception {
try{
TemplatesLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TemplatesLabel.isEnabled()) {
throw new Exception("TemplatesLabel is not Enabled");
}
return TemplatesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TemplatesLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "TemplatesLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TemplatesLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TemplatesLabel).perform();
TemplatesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ClientListIDTextBox(String expectedValue, long millis) throws Exception {
ClientListIDTextBox.clear();
if(expectedValue.trim().length()>0){
ClientListIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClientListIDTextBox(Properties properties){
ClientListIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientListIDTextBox(Properties properties){
ClientListIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientListIDTextBox(){
return ClientListIDTextBox.getAttribute("value");
}

public void assertText_ClientListIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ClientListIDTextBox.getText());
}

public boolean verifyText_ClientListIDTextBox(String expectedValue){
if(ClientListIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientListIDTextBox(String attributeName, String expectedValue){
if(ClientListIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientListIDTextBox(WebDriver driver, Properties properties){
if (getElement_ClientListIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "ClientListIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientListIDTextBox(driver, properties)==null) return null;
}
ClientListIDTextBox.isDisplayed();
return ClientListIDTextBox;
}

public WebElement verifyEnabled_ClientListIDTextBox(Properties properties) throws Exception {
try{
ClientListIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientListIDTextBox.isEnabled()) {
throw new Exception("ClientListIDTextBox is not Enabled");
}
return ClientListIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientListIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "ClientListIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientListIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientListIDTextBox).perform();
ClientListIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_HeaderFooterTextBox(String expectedValue, long millis) throws Exception {
HeaderFooterTextBox.clear();
if(expectedValue.trim().length()>0){
HeaderFooterTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HeaderFooterTextBox(Properties properties){
HeaderFooterTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HeaderFooterTextBox(Properties properties){
HeaderFooterTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HeaderFooterTextBox(){
return HeaderFooterTextBox.getAttribute("value");
}

public void assertText_HeaderFooterTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HeaderFooterTextBox.getText());
}

public boolean verifyText_HeaderFooterTextBox(String expectedValue){
if(HeaderFooterTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HeaderFooterTextBox(String attributeName, String expectedValue){
if(HeaderFooterTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HeaderFooterTextBox(WebDriver driver, Properties properties){
if (getElement_HeaderFooterTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "HeaderFooterTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HeaderFooterTextBox(driver, properties)==null) return null;
}
HeaderFooterTextBox.isDisplayed();
return HeaderFooterTextBox;
}

public WebElement verifyEnabled_HeaderFooterTextBox(Properties properties) throws Exception {
try{
HeaderFooterTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HeaderFooterTextBox.isEnabled()) {
throw new Exception("HeaderFooterTextBox is not Enabled");
}
return HeaderFooterTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HeaderFooterTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "HeaderFooterTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HeaderFooterTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderFooterTextBox).perform();
HeaderFooterTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AddressTextBox(String expectedValue, long millis) throws Exception {
AddressTextBox.clear();
if(expectedValue.trim().length()>0){
AddressTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddressTextBox(Properties properties){
AddressTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressTextBox(Properties properties){
AddressTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddressTextBox(){
return AddressTextBox.getAttribute("value");
}

public void assertText_AddressTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddressTextBox.getText());
}

public boolean verifyText_AddressTextBox(String expectedValue){
if(AddressTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddressTextBox(String attributeName, String expectedValue){
if(AddressTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTextBox(WebDriver driver, Properties properties){
if (getElement_AddressTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "AddressTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddressTextBox(driver, properties)==null) return null;
}
AddressTextBox.isDisplayed();
return AddressTextBox;
}

public WebElement verifyEnabled_AddressTextBox(Properties properties) throws Exception {
try{
AddressTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddressTextBox.isEnabled()) {
throw new Exception("AddressTextBox is not Enabled");
}
return AddressTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "AddressTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddressTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddressTextBox).perform();
AddressTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_InvalidStatusTextBox(String expectedValue, long millis) throws Exception {
InvalidStatusTextBox.clear();
if(expectedValue.trim().length()>0){
InvalidStatusTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_InvalidStatusTextBox(Properties properties){
InvalidStatusTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvalidStatusTextBox(Properties properties){
InvalidStatusTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InvalidStatusTextBox(){
return InvalidStatusTextBox.getAttribute("value");
}

public void assertText_InvalidStatusTextBox(String expectedValue){
Assert.assertEquals(expectedValue, InvalidStatusTextBox.getText());
}

public boolean verifyText_InvalidStatusTextBox(String expectedValue){
if(InvalidStatusTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InvalidStatusTextBox(String attributeName, String expectedValue){
if(InvalidStatusTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InvalidStatusTextBox(WebDriver driver, Properties properties){
if (getElement_InvalidStatusTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "InvalidStatusTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InvalidStatusTextBox(driver, properties)==null) return null;
}
InvalidStatusTextBox.isDisplayed();
return InvalidStatusTextBox;
}

public WebElement verifyEnabled_InvalidStatusTextBox(Properties properties) throws Exception {
try{
InvalidStatusTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InvalidStatusTextBox.isEnabled()) {
throw new Exception("InvalidStatusTextBox is not Enabled");
}
return InvalidStatusTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InvalidStatusTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "InvalidStatusTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InvalidStatusTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvalidStatusTextBox).perform();
InvalidStatusTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ConsentBoxTextBox(String expectedValue, long millis) throws Exception {
ConsentBoxTextBox.clear();
if(expectedValue.trim().length()>0){
ConsentBoxTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ConsentBoxTextBox(Properties properties){
ConsentBoxTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConsentBoxTextBox(Properties properties){
ConsentBoxTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ConsentBoxTextBox(){
return ConsentBoxTextBox.getAttribute("value");
}

public void assertText_ConsentBoxTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ConsentBoxTextBox.getText());
}

public boolean verifyText_ConsentBoxTextBox(String expectedValue){
if(ConsentBoxTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ConsentBoxTextBox(String attributeName, String expectedValue){
if(ConsentBoxTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConsentBoxTextBox(WebDriver driver, Properties properties){
if (getElement_ConsentBoxTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "ConsentBoxTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ConsentBoxTextBox(driver, properties)==null) return null;
}
ConsentBoxTextBox.isDisplayed();
return ConsentBoxTextBox;
}

public WebElement verifyEnabled_ConsentBoxTextBox(Properties properties) throws Exception {
try{
ConsentBoxTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ConsentBoxTextBox.isEnabled()) {
throw new Exception("ConsentBoxTextBox is not Enabled");
}
return ConsentBoxTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConsentBoxTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "ConsentBoxTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ConsentBoxTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConsentBoxTextBox).perform();
ConsentBoxTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SuspensionDateTextBox(String expectedValue, long millis) throws Exception {
SuspensionDateTextBox.clear();
if(expectedValue.trim().length()>0){
SuspensionDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SuspensionDateTextBox(Properties properties){
SuspensionDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SuspensionDateTextBox(Properties properties){
SuspensionDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SuspensionDateTextBox(){
return SuspensionDateTextBox.getAttribute("value");
}

public void assertText_SuspensionDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SuspensionDateTextBox.getText());
}

public boolean verifyText_SuspensionDateTextBox(String expectedValue){
if(SuspensionDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SuspensionDateTextBox(String attributeName, String expectedValue){
if(SuspensionDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SuspensionDateTextBox(WebDriver driver, Properties properties){
if (getElement_SuspensionDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "SuspensionDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SuspensionDateTextBox(driver, properties)==null) return null;
}
SuspensionDateTextBox.isDisplayed();
return SuspensionDateTextBox;
}

public WebElement verifyEnabled_SuspensionDateTextBox(Properties properties) throws Exception {
try{
SuspensionDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SuspensionDateTextBox.isEnabled()) {
throw new Exception("SuspensionDateTextBox is not Enabled");
}
return SuspensionDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SuspensionDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "SuspensionDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SuspensionDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SuspensionDateTextBox).perform();
SuspensionDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_IncludeOIIDTextBox(String expectedValue, long millis) throws Exception {
IncludeOIIDTextBox.clear();
if(expectedValue.trim().length()>0){
IncludeOIIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_IncludeOIIDTextBox(Properties properties){
IncludeOIIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IncludeOIIDTextBox(Properties properties){
IncludeOIIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_IncludeOIIDTextBox(){
return IncludeOIIDTextBox.getAttribute("value");
}

public void assertText_IncludeOIIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, IncludeOIIDTextBox.getText());
}

public boolean verifyText_IncludeOIIDTextBox(String expectedValue){
if(IncludeOIIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_IncludeOIIDTextBox(String attributeName, String expectedValue){
if(IncludeOIIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IncludeOIIDTextBox(WebDriver driver, Properties properties){
if (getElement_IncludeOIIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "IncludeOIIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_IncludeOIIDTextBox(driver, properties)==null) return null;
}
IncludeOIIDTextBox.isDisplayed();
return IncludeOIIDTextBox;
}

public WebElement verifyEnabled_IncludeOIIDTextBox(Properties properties) throws Exception {
try{
IncludeOIIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!IncludeOIIDTextBox.isEnabled()) {
throw new Exception("IncludeOIIDTextBox is not Enabled");
}
return IncludeOIIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IncludeOIIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "IncludeOIIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_IncludeOIIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(IncludeOIIDTextBox).perform();
IncludeOIIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ReturnDateTextBox(String expectedValue, long millis) throws Exception {
ReturnDateTextBox.clear();
if(expectedValue.trim().length()>0){
ReturnDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReturnDateTextBox(Properties properties){
ReturnDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnDateTextBox(Properties properties){
ReturnDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReturnDateTextBox(){
return ReturnDateTextBox.getAttribute("value");
}

public void assertText_ReturnDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReturnDateTextBox.getText());
}

public boolean verifyText_ReturnDateTextBox(String expectedValue){
if(ReturnDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReturnDateTextBox(String attributeName, String expectedValue){
if(ReturnDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnDateTextBox(WebDriver driver, Properties properties){
if (getElement_ReturnDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "ReturnDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReturnDateTextBox(driver, properties)==null) return null;
}
ReturnDateTextBox.isDisplayed();
return ReturnDateTextBox;
}

public WebElement verifyEnabled_ReturnDateTextBox(Properties properties) throws Exception {
try{
ReturnDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReturnDateTextBox.isEnabled()) {
throw new Exception("ReturnDateTextBox is not Enabled");
}
return ReturnDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "ReturnDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReturnDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnDateTextBox).perform();
ReturnDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PreviewReportButton(Properties properties){
PreviewReportButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PreviewReportButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PreviewReportButton).click(PreviewReportButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PreviewReportButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PreviewReportButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PreviewReportButton(String attributeName, String expectedValue){
if(PreviewReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreviewReportButton(WebDriver driver, Properties properties){
if (getElement_PreviewReportButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "PreviewReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PreviewReportButton(driver, properties)==null) return null;
}
PreviewReportButton.isDisplayed();
return PreviewReportButton;
}

public WebElement verifyEnabled_PreviewReportButton(Properties properties) throws Exception {
try{
PreviewReportButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PreviewReportButton.isEnabled()) {
throw new Exception("PreviewReportButton is not Enabled");
}
return PreviewReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreviewReportButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "PreviewReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveSendReportButton(Properties properties){
SaveSendReportButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveSendReportButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveSendReportButton).click(SaveSendReportButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveSendReportButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveSendReportButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveSendReportButton(String attributeName, String expectedValue){
if(SaveSendReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveSendReportButton(WebDriver driver, Properties properties){
if (getElement_SaveSendReportButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "SaveSendReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveSendReportButton(driver, properties)==null) return null;
}
SaveSendReportButton.isDisplayed();
return SaveSendReportButton;
}

public WebElement verifyEnabled_SaveSendReportButton(Properties properties) throws Exception {
try{
SaveSendReportButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveSendReportButton.isEnabled()) {
throw new Exception("SaveSendReportButton is not Enabled");
}
return SaveSendReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveSendReportButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "SaveSendReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CloseCTWindowButton(Properties properties){
CloseCTWindowButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseCTWindowButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CloseCTWindowButton).click(CloseCTWindowButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseCTWindowButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CloseCTWindowButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CloseCTWindowButton(String attributeName, String expectedValue){
if(CloseCTWindowButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CloseCTWindowButton(WebDriver driver, Properties properties){
if (getElement_CloseCTWindowButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ForecastQuery.PAGE, "CloseCTWindowButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CloseCTWindowButton(driver, properties)==null) return null;
}
CloseCTWindowButton.isDisplayed();
return CloseCTWindowButton;
}

public WebElement verifyEnabled_CloseCTWindowButton(Properties properties) throws Exception {
try{
CloseCTWindowButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CloseCTWindowButton.isEnabled()) {
throw new Exception("CloseCTWindowButton is not Enabled");
}
return CloseCTWindowButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CloseCTWindowButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ForecastQuery.PAGE, "CloseCTWindowButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "IMM_ForecastQuery [ForecastQueryLabel]";
if (verifyPresent_ForecastQueryLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [DateTextBox]";
if (verifyPresent_DateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [HealthRegionTextBox]";
if (verifyPresent_HealthRegionTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [HealthRegionLabel]";
if (verifyPresent_HealthRegionLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [DOBFromTextBox]";
if (verifyPresent_DOBFromTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [DOBToTextBox]";
if (verifyPresent_DOBToTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ByDiseaseRadioButton]";
if (verifyPresent_ByDiseaseRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ISPALabel]";
if (verifyPresent_ISPALabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [AddAllButton]";
if (verifyPresent_AddAllButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [GenerateClientListButton]";
if (verifyPresent_GenerateClientListButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [TotalLabel]";
if (verifyPresent_TotalLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [SaveQueryClientListButton]";
if (verifyPresent_SaveQueryClientListButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [SaveQueryClientListLabel]";
if (verifyPresent_SaveQueryClientListLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [QueryNameTextBox]";
if (verifyPresent_QueryNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [QueryTypeButton]";
if (verifyPresent_QueryTypeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [QueryTypeLabel]";
if (verifyPresent_QueryTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [InactivationDateTextBox]";
if (verifyPresent_InactivationDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ClientListNameTextBox]";
if (verifyPresent_ClientListNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ListSavedLabel]";
if (verifyPresent_ListSavedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [QueryIDLabel]";
if (verifyPresent_QueryIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [SearchForecastQueryLabel]";
if (verifyPresent_SearchForecastQueryLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [QueryIDTextBox]";
if (verifyPresent_QueryIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [Total1Label]";
if (verifyPresent_Total1Label(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ExpandButton]";
if (verifyPresent_ExpandButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [SelectListRadioButton]";
if (verifyPresent_SelectListRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [UpdateClientListButton]";
if (verifyPresent_UpdateClientListButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ClientListIDLink]";
if (verifyPresent_ClientListIDLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ReturnFromClientListButton]";
if (verifyPresent_ReturnFromClientListButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [GenerateDocumentButton]";
if (verifyPresent_GenerateDocumentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [CommTemplatesLabel]";
if (verifyPresent_CommTemplatesLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [EncounterGroupButton]";
if (verifyPresent_EncounterGroupButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ImmunizationLabel]";
if (verifyPresent_ImmunizationLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [CategoryButton]";
if (verifyPresent_CategoryButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [CategoryLabel]";
if (verifyPresent_CategoryLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [TemplatesButton]";
if (verifyPresent_TemplatesButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [TemplatesLabel]";
if (verifyPresent_TemplatesLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ClientListIDTextBox]";
if (verifyPresent_ClientListIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [HeaderFooterTextBox]";
if (verifyPresent_HeaderFooterTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [AddressTextBox]";
if (verifyPresent_AddressTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [InvalidStatusTextBox]";
if (verifyPresent_InvalidStatusTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ConsentBoxTextBox]";
if (verifyPresent_ConsentBoxTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [SuspensionDateTextBox]";
if (verifyPresent_SuspensionDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [IncludeOIIDTextBox]";
if (verifyPresent_IncludeOIIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ReturnDateTextBox]";
if (verifyPresent_ReturnDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [PreviewReportButton]";
if (verifyPresent_PreviewReportButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [SaveSendReportButton]";
if (verifyPresent_SaveSendReportButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [CloseCTWindowButton]";
if (verifyPresent_CloseCTWindowButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
