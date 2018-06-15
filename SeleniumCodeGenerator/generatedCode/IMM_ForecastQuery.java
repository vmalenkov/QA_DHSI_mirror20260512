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

public void click_ForecastQueryLabel(){
ForecastQueryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ForecastQueryLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ForecastQueryLabel).click(ForecastQueryLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ForecastQueryLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ForecastQueryLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ForecastQueryLabel(){
if (getElement_ForecastQueryLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ForecastQueryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ForecastQueryLabel()==null) return null;
}
ForecastQueryLabel.isDisplayed();
return ForecastQueryLabel;
}

public WebElement verifyEnabled_ForecastQueryLabel() throws Exception {
try{
ForecastQueryLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ForecastQueryLabel.isEnabled()) {
throw new Exception("ForecastQueryLabel is not Enabled");
}
return ForecastQueryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ForecastQueryLabel(){
try{
return waitForObject(this.PAGE, "ForecastQueryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ForecastQueryLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ForecastQueryLabel).perform();
ForecastQueryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DateTextBox(String expectedValue, long millis) throws Exception {
DateTextBox.clear();
if(expectedValue.trim().length()>0){
DateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateTextBox(){
DateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DateTextBox(){
DateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DateTextBox(){
if (getElement_DateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DateTextBox()==null) return null;
}
DateTextBox.isDisplayed();
return DateTextBox;
}

public WebElement verifyEnabled_DateTextBox() throws Exception {
try{
DateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DateTextBox.isEnabled()) {
throw new Exception("DateTextBox is not Enabled");
}
return DateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateTextBox(){
try{
return waitForObject(this.PAGE, "DateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DateTextBox).perform();
DateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_HealthRegionTextBox(String expectedValue, long millis) throws Exception {
HealthRegionTextBox.clear();
if(expectedValue.trim().length()>0){
HealthRegionTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HealthRegionTextBox(){
HealthRegionTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HealthRegionTextBox(){
HealthRegionTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_HealthRegionTextBox(){
if (getElement_HealthRegionTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HealthRegionTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HealthRegionTextBox()==null) return null;
}
HealthRegionTextBox.isDisplayed();
return HealthRegionTextBox;
}

public WebElement verifyEnabled_HealthRegionTextBox() throws Exception {
try{
HealthRegionTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HealthRegionTextBox.isEnabled()) {
throw new Exception("HealthRegionTextBox is not Enabled");
}
return HealthRegionTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HealthRegionTextBox(){
try{
return waitForObject(this.PAGE, "HealthRegionTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HealthRegionTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HealthRegionTextBox).perform();
HealthRegionTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HealthRegionLabel(){
HealthRegionLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HealthRegionLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HealthRegionLabel).click(HealthRegionLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HealthRegionLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HealthRegionLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_HealthRegionLabel(){
if (getElement_HealthRegionLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HealthRegionLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HealthRegionLabel()==null) return null;
}
HealthRegionLabel.isDisplayed();
return HealthRegionLabel;
}

public WebElement verifyEnabled_HealthRegionLabel() throws Exception {
try{
HealthRegionLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HealthRegionLabel.isEnabled()) {
throw new Exception("HealthRegionLabel is not Enabled");
}
return HealthRegionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HealthRegionLabel(){
try{
return waitForObject(this.PAGE, "HealthRegionLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HealthRegionLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HealthRegionLabel).perform();
HealthRegionLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DOBFromTextBox(String expectedValue, long millis) throws Exception {
DOBFromTextBox.clear();
if(expectedValue.trim().length()>0){
DOBFromTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DOBFromTextBox(){
DOBFromTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DOBFromTextBox(){
DOBFromTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DOBFromTextBox(){
if (getElement_DOBFromTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DOBFromTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DOBFromTextBox()==null) return null;
}
DOBFromTextBox.isDisplayed();
return DOBFromTextBox;
}

public WebElement verifyEnabled_DOBFromTextBox() throws Exception {
try{
DOBFromTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DOBFromTextBox.isEnabled()) {
throw new Exception("DOBFromTextBox is not Enabled");
}
return DOBFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DOBFromTextBox(){
try{
return waitForObject(this.PAGE, "DOBFromTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBFromTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DOBFromTextBox).perform();
DOBFromTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DOBToTextBox(String expectedValue, long millis) throws Exception {
DOBToTextBox.clear();
if(expectedValue.trim().length()>0){
DOBToTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DOBToTextBox(){
DOBToTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DOBToTextBox(){
DOBToTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DOBToTextBox(){
if (getElement_DOBToTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DOBToTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DOBToTextBox()==null) return null;
}
DOBToTextBox.isDisplayed();
return DOBToTextBox;
}

public WebElement verifyEnabled_DOBToTextBox() throws Exception {
try{
DOBToTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DOBToTextBox.isEnabled()) {
throw new Exception("DOBToTextBox is not Enabled");
}
return DOBToTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DOBToTextBox(){
try{
return waitForObject(this.PAGE, "DOBToTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBToTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DOBToTextBox).perform();
DOBToTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ByDiseaseRadioButton(String attributeName, String expectedValue){
if(ByDiseaseRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ByDiseaseRadioButton(){
if (getElement_ByDiseaseRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ByDiseaseRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ByDiseaseRadioButton()==null) return null;
}
ByDiseaseRadioButton.isDisplayed();
return ByDiseaseRadioButton;
}

public WebElement verifyEnabled_ByDiseaseRadioButton() throws Exception {
try{
ByDiseaseRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ByDiseaseRadioButton.isEnabled()) {
throw new Exception("ByDiseaseRadioButton is not Enabled");
}
return ByDiseaseRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ByDiseaseRadioButton(){
try{
return waitForObject(this.PAGE, "ByDiseaseRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ByDiseaseRadioButton(){
if(!ByDiseaseRadioButton.isSelected()){
ByDiseaseRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ByDiseaseRadioButton(){
return ByDiseaseRadioButton.isSelected();
}

public void click_ISPALabel(){
ISPALabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ISPALabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ISPALabel).click(ISPALabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ISPALabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ISPALabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ISPALabel(){
if (getElement_ISPALabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ISPALabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ISPALabel()==null) return null;
}
ISPALabel.isDisplayed();
return ISPALabel;
}

public WebElement verifyEnabled_ISPALabel() throws Exception {
try{
ISPALabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ISPALabel.isEnabled()) {
throw new Exception("ISPALabel is not Enabled");
}
return ISPALabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ISPALabel(){
try{
return waitForObject(this.PAGE, "ISPALabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ISPALabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ISPALabel).perform();
ISPALabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAllButton(){
AddAllButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAllButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddAllButton).click(AddAllButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAllButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddAllButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddAllButton(String attributeName, String expectedValue){
if(AddAllButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddAllButton(){
if (getElement_AddAllButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AddAllButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AddAllButton()==null) return null;
}
AddAllButton.isDisplayed();
return AddAllButton;
}

public WebElement verifyEnabled_AddAllButton() throws Exception {
try{
AddAllButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AddAllButton.isEnabled()) {
throw new Exception("AddAllButton is not Enabled");
}
return AddAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddAllButton(){
try{
return waitForObject(this.PAGE, "AddAllButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_GenerateClientListButton(){
GenerateClientListButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateClientListButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(GenerateClientListButton).click(GenerateClientListButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateClientListButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenerateClientListButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenerateClientListButton(String attributeName, String expectedValue){
if(GenerateClientListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenerateClientListButton(){
if (getElement_GenerateClientListButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "GenerateClientListButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_GenerateClientListButton()==null) return null;
}
GenerateClientListButton.isDisplayed();
return GenerateClientListButton;
}

public WebElement verifyEnabled_GenerateClientListButton() throws Exception {
try{
GenerateClientListButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!GenerateClientListButton.isEnabled()) {
throw new Exception("GenerateClientListButton is not Enabled");
}
return GenerateClientListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenerateClientListButton(){
try{
return waitForObject(this.PAGE, "GenerateClientListButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_TotalLabel(){
TotalLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TotalLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(TotalLabel).click(TotalLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TotalLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TotalLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_TotalLabel(){
if (getElement_TotalLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "TotalLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_TotalLabel()==null) return null;
}
TotalLabel.isDisplayed();
return TotalLabel;
}

public WebElement verifyEnabled_TotalLabel() throws Exception {
try{
TotalLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!TotalLabel.isEnabled()) {
throw new Exception("TotalLabel is not Enabled");
}
return TotalLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TotalLabel(){
try{
return waitForObject(this.PAGE, "TotalLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TotalLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(TotalLabel).perform();
TotalLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveQueryClientListButton(){
SaveQueryClientListButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveQueryClientListButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveQueryClientListButton).click(SaveQueryClientListButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveQueryClientListButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveQueryClientListButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveQueryClientListButton(String attributeName, String expectedValue){
if(SaveQueryClientListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveQueryClientListButton(){
if (getElement_SaveQueryClientListButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SaveQueryClientListButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SaveQueryClientListButton()==null) return null;
}
SaveQueryClientListButton.isDisplayed();
return SaveQueryClientListButton;
}

public WebElement verifyEnabled_SaveQueryClientListButton() throws Exception {
try{
SaveQueryClientListButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SaveQueryClientListButton.isEnabled()) {
throw new Exception("SaveQueryClientListButton is not Enabled");
}
return SaveQueryClientListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveQueryClientListButton(){
try{
return waitForObject(this.PAGE, "SaveQueryClientListButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveQueryClientListLabel(){
SaveQueryClientListLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveQueryClientListLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveQueryClientListLabel).click(SaveQueryClientListLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveQueryClientListLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveQueryClientListLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SaveQueryClientListLabel(){
if (getElement_SaveQueryClientListLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SaveQueryClientListLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SaveQueryClientListLabel()==null) return null;
}
SaveQueryClientListLabel.isDisplayed();
return SaveQueryClientListLabel;
}

public WebElement verifyEnabled_SaveQueryClientListLabel() throws Exception {
try{
SaveQueryClientListLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SaveQueryClientListLabel.isEnabled()) {
throw new Exception("SaveQueryClientListLabel is not Enabled");
}
return SaveQueryClientListLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveQueryClientListLabel(){
try{
return waitForObject(this.PAGE, "SaveQueryClientListLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SaveQueryClientListLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveQueryClientListLabel).perform();
SaveQueryClientListLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_QueryNameTextBox(String expectedValue, long millis) throws Exception {
QueryNameTextBox.clear();
if(expectedValue.trim().length()>0){
QueryNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_QueryNameTextBox(){
QueryNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryNameTextBox(){
QueryNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_QueryNameTextBox(){
if (getElement_QueryNameTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "QueryNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_QueryNameTextBox()==null) return null;
}
QueryNameTextBox.isDisplayed();
return QueryNameTextBox;
}

public WebElement verifyEnabled_QueryNameTextBox() throws Exception {
try{
QueryNameTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!QueryNameTextBox.isEnabled()) {
throw new Exception("QueryNameTextBox is not Enabled");
}
return QueryNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QueryNameTextBox(){
try{
return waitForObject(this.PAGE, "QueryNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QueryNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QueryNameTextBox).perform();
QueryNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryTypeButton(){
QueryTypeButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryTypeButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QueryTypeButton).click(QueryTypeButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryTypeButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QueryTypeButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_QueryTypeButton(String attributeName, String expectedValue){
if(QueryTypeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QueryTypeButton(){
if (getElement_QueryTypeButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "QueryTypeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_QueryTypeButton()==null) return null;
}
QueryTypeButton.isDisplayed();
return QueryTypeButton;
}

public WebElement verifyEnabled_QueryTypeButton() throws Exception {
try{
QueryTypeButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!QueryTypeButton.isEnabled()) {
throw new Exception("QueryTypeButton is not Enabled");
}
return QueryTypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QueryTypeButton(){
try{
return waitForObject(this.PAGE, "QueryTypeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_QueryTypeLabel(){
QueryTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QueryTypeLabel).click(QueryTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QueryTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_QueryTypeLabel(){
if (getElement_QueryTypeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "QueryTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_QueryTypeLabel()==null) return null;
}
QueryTypeLabel.isDisplayed();
return QueryTypeLabel;
}

public WebElement verifyEnabled_QueryTypeLabel() throws Exception {
try{
QueryTypeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!QueryTypeLabel.isEnabled()) {
throw new Exception("QueryTypeLabel is not Enabled");
}
return QueryTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QueryTypeLabel(){
try{
return waitForObject(this.PAGE, "QueryTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QueryTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QueryTypeLabel).perform();
QueryTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_InactivationDateTextBox(String expectedValue, long millis) throws Exception {
InactivationDateTextBox.clear();
if(expectedValue.trim().length()>0){
InactivationDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_InactivationDateTextBox(){
InactivationDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InactivationDateTextBox(){
InactivationDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_InactivationDateTextBox(){
if (getElement_InactivationDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "InactivationDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_InactivationDateTextBox()==null) return null;
}
InactivationDateTextBox.isDisplayed();
return InactivationDateTextBox;
}

public WebElement verifyEnabled_InactivationDateTextBox() throws Exception {
try{
InactivationDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!InactivationDateTextBox.isEnabled()) {
throw new Exception("InactivationDateTextBox is not Enabled");
}
return InactivationDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InactivationDateTextBox(){
try{
return waitForObject(this.PAGE, "InactivationDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InactivationDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(InactivationDateTextBox).perform();
InactivationDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ClientListNameTextBox(String expectedValue, long millis) throws Exception {
ClientListNameTextBox.clear();
if(expectedValue.trim().length()>0){
ClientListNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClientListNameTextBox(){
ClientListNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientListNameTextBox(){
ClientListNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ClientListNameTextBox(){
if (getElement_ClientListNameTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientListNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientListNameTextBox()==null) return null;
}
ClientListNameTextBox.isDisplayed();
return ClientListNameTextBox;
}

public WebElement verifyEnabled_ClientListNameTextBox() throws Exception {
try{
ClientListNameTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientListNameTextBox.isEnabled()) {
throw new Exception("ClientListNameTextBox is not Enabled");
}
return ClientListNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientListNameTextBox(){
try{
return waitForObject(this.PAGE, "ClientListNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientListNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientListNameTextBox).perform();
ClientListNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton(){
SaveButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveButton).click(SaveButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveButton(String attributeName, String expectedValue){
if(SaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveButton(){
if (getElement_SaveButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SaveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SaveButton()==null) return null;
}
SaveButton.isDisplayed();
return SaveButton;
}

public WebElement verifyEnabled_SaveButton() throws Exception {
try{
SaveButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SaveButton.isEnabled()) {
throw new Exception("SaveButton is not Enabled");
}
return SaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveButton(){
try{
return waitForObject(this.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ListSavedLabel(){
ListSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ListSavedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ListSavedLabel).click(ListSavedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ListSavedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ListSavedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ListSavedLabel(){
if (getElement_ListSavedLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ListSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ListSavedLabel()==null) return null;
}
ListSavedLabel.isDisplayed();
return ListSavedLabel;
}

public WebElement verifyEnabled_ListSavedLabel() throws Exception {
try{
ListSavedLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ListSavedLabel.isEnabled()) {
throw new Exception("ListSavedLabel is not Enabled");
}
return ListSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ListSavedLabel(){
try{
return waitForObject(this.PAGE, "ListSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ListSavedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ListSavedLabel).perform();
ListSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryIDLabel(){
QueryIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryIDLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QueryIDLabel).click(QueryIDLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryIDLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QueryIDLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_QueryIDLabel(){
if (getElement_QueryIDLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "QueryIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_QueryIDLabel()==null) return null;
}
QueryIDLabel.isDisplayed();
return QueryIDLabel;
}

public WebElement verifyEnabled_QueryIDLabel() throws Exception {
try{
QueryIDLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!QueryIDLabel.isEnabled()) {
throw new Exception("QueryIDLabel is not Enabled");
}
return QueryIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QueryIDLabel(){
try{
return waitForObject(this.PAGE, "QueryIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QueryIDLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QueryIDLabel).perform();
QueryIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchForecastQueryLabel(){
SearchForecastQueryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchForecastQueryLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchForecastQueryLabel).click(SearchForecastQueryLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchForecastQueryLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchForecastQueryLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SearchForecastQueryLabel(){
if (getElement_SearchForecastQueryLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SearchForecastQueryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SearchForecastQueryLabel()==null) return null;
}
SearchForecastQueryLabel.isDisplayed();
return SearchForecastQueryLabel;
}

public WebElement verifyEnabled_SearchForecastQueryLabel() throws Exception {
try{
SearchForecastQueryLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SearchForecastQueryLabel.isEnabled()) {
throw new Exception("SearchForecastQueryLabel is not Enabled");
}
return SearchForecastQueryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchForecastQueryLabel(){
try{
return waitForObject(this.PAGE, "SearchForecastQueryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchForecastQueryLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchForecastQueryLabel).perform();
SearchForecastQueryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_QueryIDTextBox(String expectedValue, long millis) throws Exception {
QueryIDTextBox.clear();
if(expectedValue.trim().length()>0){
QueryIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_QueryIDTextBox(){
QueryIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryIDTextBox(){
QueryIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_QueryIDTextBox(){
if (getElement_QueryIDTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "QueryIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_QueryIDTextBox()==null) return null;
}
QueryIDTextBox.isDisplayed();
return QueryIDTextBox;
}

public WebElement verifyEnabled_QueryIDTextBox() throws Exception {
try{
QueryIDTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!QueryIDTextBox.isEnabled()) {
throw new Exception("QueryIDTextBox is not Enabled");
}
return QueryIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QueryIDTextBox(){
try{
return waitForObject(this.PAGE, "QueryIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QueryIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QueryIDTextBox).perform();
QueryIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton(){
SearchButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchButton).click(SearchButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchButton(String attributeName, String expectedValue){
if(SearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchButton(){
if (getElement_SearchButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SearchButton()==null) return null;
}
SearchButton.isDisplayed();
return SearchButton;
}

public WebElement verifyEnabled_SearchButton() throws Exception {
try{
SearchButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SearchButton.isEnabled()) {
throw new Exception("SearchButton is not Enabled");
}
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchButton(){
try{
return waitForObject(this.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_Total1Label(){
Total1Label.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Total1Label_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Total1Label).click(Total1Label).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Total1Label_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Total1Label);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_Total1Label(){
if (getElement_Total1Label() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "Total1Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_Total1Label()==null) return null;
}
Total1Label.isDisplayed();
return Total1Label;
}

public WebElement verifyEnabled_Total1Label() throws Exception {
try{
Total1Label.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!Total1Label.isEnabled()) {
throw new Exception("Total1Label is not Enabled");
}
return Total1Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Total1Label(){
try{
return waitForObject(this.PAGE, "Total1Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Total1Label(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Total1Label).perform();
Total1Label.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ExpandButton(){
ExpandButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ExpandButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ExpandButton).click(ExpandButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ExpandButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ExpandButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ExpandButton(String attributeName, String expectedValue){
if(ExpandButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExpandButton(){
if (getElement_ExpandButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ExpandButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ExpandButton()==null) return null;
}
ExpandButton.isDisplayed();
return ExpandButton;
}

public WebElement verifyEnabled_ExpandButton() throws Exception {
try{
ExpandButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ExpandButton.isEnabled()) {
throw new Exception("ExpandButton is not Enabled");
}
return ExpandButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExpandButton(){
try{
return waitForObject(this.PAGE, "ExpandButton");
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

public WebElement verifyPresent_SelectListRadioButton(){
if (getElement_SelectListRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SelectListRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SelectListRadioButton()==null) return null;
}
SelectListRadioButton.isDisplayed();
return SelectListRadioButton;
}

public WebElement verifyEnabled_SelectListRadioButton() throws Exception {
try{
SelectListRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SelectListRadioButton.isEnabled()) {
throw new Exception("SelectListRadioButton is not Enabled");
}
return SelectListRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectListRadioButton(){
try{
return waitForObject(this.PAGE, "SelectListRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectListRadioButton(){
if(!SelectListRadioButton.isSelected()){
SelectListRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectListRadioButton(){
return SelectListRadioButton.isSelected();
}

public void click_UpdateClientListButton(){
UpdateClientListButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateClientListButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateClientListButton).click(UpdateClientListButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateClientListButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateClientListButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateClientListButton(String attributeName, String expectedValue){
if(UpdateClientListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateClientListButton(){
if (getElement_UpdateClientListButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "UpdateClientListButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_UpdateClientListButton()==null) return null;
}
UpdateClientListButton.isDisplayed();
return UpdateClientListButton;
}

public WebElement verifyEnabled_UpdateClientListButton() throws Exception {
try{
UpdateClientListButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!UpdateClientListButton.isEnabled()) {
throw new Exception("UpdateClientListButton is not Enabled");
}
return UpdateClientListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateClientListButton(){
try{
return waitForObject(this.PAGE, "UpdateClientListButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClientListIDLink(){
ClientListIDLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientListIDLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientListIDLink).click(ClientListIDLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientListIDLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientListIDLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ClientListIDLink(){
if (getElement_ClientListIDLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientListIDLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientListIDLink()==null) return null;
}
ClientListIDLink.isDisplayed();
return ClientListIDLink;
}

public WebElement verifyEnabled_ClientListIDLink() throws Exception {
try{
ClientListIDLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientListIDLink.isEnabled()) {
throw new Exception("ClientListIDLink is not Enabled");
}
return ClientListIDLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientListIDLink(){
try{
return waitForObject(this.PAGE, "ClientListIDLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientListIDLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientListIDLink).perform();
ClientListIDLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnFromClientListButton(){
ReturnFromClientListButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnFromClientListButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnFromClientListButton).click(ReturnFromClientListButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnFromClientListButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnFromClientListButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnFromClientListButton(String attributeName, String expectedValue){
if(ReturnFromClientListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnFromClientListButton(){
if (getElement_ReturnFromClientListButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReturnFromClientListButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReturnFromClientListButton()==null) return null;
}
ReturnFromClientListButton.isDisplayed();
return ReturnFromClientListButton;
}

public WebElement verifyEnabled_ReturnFromClientListButton() throws Exception {
try{
ReturnFromClientListButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReturnFromClientListButton.isEnabled()) {
throw new Exception("ReturnFromClientListButton is not Enabled");
}
return ReturnFromClientListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnFromClientListButton(){
try{
return waitForObject(this.PAGE, "ReturnFromClientListButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_GenerateDocumentButton(){
GenerateDocumentButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateDocumentButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(GenerateDocumentButton).click(GenerateDocumentButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateDocumentButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenerateDocumentButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenerateDocumentButton(String attributeName, String expectedValue){
if(GenerateDocumentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenerateDocumentButton(){
if (getElement_GenerateDocumentButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "GenerateDocumentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_GenerateDocumentButton()==null) return null;
}
GenerateDocumentButton.isDisplayed();
return GenerateDocumentButton;
}

public WebElement verifyEnabled_GenerateDocumentButton() throws Exception {
try{
GenerateDocumentButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!GenerateDocumentButton.isEnabled()) {
throw new Exception("GenerateDocumentButton is not Enabled");
}
return GenerateDocumentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenerateDocumentButton(){
try{
return waitForObject(this.PAGE, "GenerateDocumentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CommTemplatesLabel(){
CommTemplatesLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CommTemplatesLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CommTemplatesLabel).click(CommTemplatesLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CommTemplatesLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CommTemplatesLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_CommTemplatesLabel(){
if (getElement_CommTemplatesLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CommTemplatesLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CommTemplatesLabel()==null) return null;
}
CommTemplatesLabel.isDisplayed();
return CommTemplatesLabel;
}

public WebElement verifyEnabled_CommTemplatesLabel() throws Exception {
try{
CommTemplatesLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CommTemplatesLabel.isEnabled()) {
throw new Exception("CommTemplatesLabel is not Enabled");
}
return CommTemplatesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CommTemplatesLabel(){
try{
return waitForObject(this.PAGE, "CommTemplatesLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CommTemplatesLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CommTemplatesLabel).perform();
CommTemplatesLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EncounterGroupButton(){
EncounterGroupButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EncounterGroupButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EncounterGroupButton).click(EncounterGroupButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EncounterGroupButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EncounterGroupButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EncounterGroupButton(String attributeName, String expectedValue){
if(EncounterGroupButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EncounterGroupButton(){
if (getElement_EncounterGroupButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "EncounterGroupButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_EncounterGroupButton()==null) return null;
}
EncounterGroupButton.isDisplayed();
return EncounterGroupButton;
}

public WebElement verifyEnabled_EncounterGroupButton() throws Exception {
try{
EncounterGroupButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!EncounterGroupButton.isEnabled()) {
throw new Exception("EncounterGroupButton is not Enabled");
}
return EncounterGroupButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EncounterGroupButton(){
try{
return waitForObject(this.PAGE, "EncounterGroupButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ImmunizationLabel(){
ImmunizationLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationLabel).click(ImmunizationLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ImmunizationLabel(){
if (getElement_ImmunizationLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ImmunizationLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ImmunizationLabel()==null) return null;
}
ImmunizationLabel.isDisplayed();
return ImmunizationLabel;
}

public WebElement verifyEnabled_ImmunizationLabel() throws Exception {
try{
ImmunizationLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ImmunizationLabel.isEnabled()) {
throw new Exception("ImmunizationLabel is not Enabled");
}
return ImmunizationLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationLabel(){
try{
return waitForObject(this.PAGE, "ImmunizationLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationLabel).perform();
ImmunizationLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CategoryButton(){
CategoryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CategoryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CategoryButton).click(CategoryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CategoryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CategoryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CategoryButton(String attributeName, String expectedValue){
if(CategoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CategoryButton(){
if (getElement_CategoryButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CategoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CategoryButton()==null) return null;
}
CategoryButton.isDisplayed();
return CategoryButton;
}

public WebElement verifyEnabled_CategoryButton() throws Exception {
try{
CategoryButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CategoryButton.isEnabled()) {
throw new Exception("CategoryButton is not Enabled");
}
return CategoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CategoryButton(){
try{
return waitForObject(this.PAGE, "CategoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CategoryLabel(){
CategoryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CategoryLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CategoryLabel).click(CategoryLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CategoryLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CategoryLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_CategoryLabel(){
if (getElement_CategoryLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CategoryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CategoryLabel()==null) return null;
}
CategoryLabel.isDisplayed();
return CategoryLabel;
}

public WebElement verifyEnabled_CategoryLabel() throws Exception {
try{
CategoryLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CategoryLabel.isEnabled()) {
throw new Exception("CategoryLabel is not Enabled");
}
return CategoryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CategoryLabel(){
try{
return waitForObject(this.PAGE, "CategoryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CategoryLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CategoryLabel).perform();
CategoryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TemplatesButton(){
TemplatesButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TemplatesButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(TemplatesButton).click(TemplatesButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TemplatesButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TemplatesButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_TemplatesButton(String attributeName, String expectedValue){
if(TemplatesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TemplatesButton(){
if (getElement_TemplatesButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "TemplatesButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_TemplatesButton()==null) return null;
}
TemplatesButton.isDisplayed();
return TemplatesButton;
}

public WebElement verifyEnabled_TemplatesButton() throws Exception {
try{
TemplatesButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!TemplatesButton.isEnabled()) {
throw new Exception("TemplatesButton is not Enabled");
}
return TemplatesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TemplatesButton(){
try{
return waitForObject(this.PAGE, "TemplatesButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_TemplatesLabel(){
TemplatesLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TemplatesLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(TemplatesLabel).click(TemplatesLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TemplatesLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TemplatesLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_TemplatesLabel(){
if (getElement_TemplatesLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "TemplatesLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_TemplatesLabel()==null) return null;
}
TemplatesLabel.isDisplayed();
return TemplatesLabel;
}

public WebElement verifyEnabled_TemplatesLabel() throws Exception {
try{
TemplatesLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!TemplatesLabel.isEnabled()) {
throw new Exception("TemplatesLabel is not Enabled");
}
return TemplatesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TemplatesLabel(){
try{
return waitForObject(this.PAGE, "TemplatesLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TemplatesLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(TemplatesLabel).perform();
TemplatesLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ClientListIDTextBox(String expectedValue, long millis) throws Exception {
ClientListIDTextBox.clear();
if(expectedValue.trim().length()>0){
ClientListIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClientListIDTextBox(){
ClientListIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientListIDTextBox(){
ClientListIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ClientListIDTextBox(){
if (getElement_ClientListIDTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientListIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientListIDTextBox()==null) return null;
}
ClientListIDTextBox.isDisplayed();
return ClientListIDTextBox;
}

public WebElement verifyEnabled_ClientListIDTextBox() throws Exception {
try{
ClientListIDTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientListIDTextBox.isEnabled()) {
throw new Exception("ClientListIDTextBox is not Enabled");
}
return ClientListIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientListIDTextBox(){
try{
return waitForObject(this.PAGE, "ClientListIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientListIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientListIDTextBox).perform();
ClientListIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_HeaderFooterTextBox(String expectedValue, long millis) throws Exception {
HeaderFooterTextBox.clear();
if(expectedValue.trim().length()>0){
HeaderFooterTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HeaderFooterTextBox(){
HeaderFooterTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HeaderFooterTextBox(){
HeaderFooterTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_HeaderFooterTextBox(){
if (getElement_HeaderFooterTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HeaderFooterTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HeaderFooterTextBox()==null) return null;
}
HeaderFooterTextBox.isDisplayed();
return HeaderFooterTextBox;
}

public WebElement verifyEnabled_HeaderFooterTextBox() throws Exception {
try{
HeaderFooterTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HeaderFooterTextBox.isEnabled()) {
throw new Exception("HeaderFooterTextBox is not Enabled");
}
return HeaderFooterTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HeaderFooterTextBox(){
try{
return waitForObject(this.PAGE, "HeaderFooterTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HeaderFooterTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderFooterTextBox).perform();
HeaderFooterTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_AddressTextBox(String expectedValue, long millis) throws Exception {
AddressTextBox.clear();
if(expectedValue.trim().length()>0){
AddressTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddressTextBox(){
AddressTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddressTextBox(){
AddressTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_AddressTextBox(){
if (getElement_AddressTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AddressTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AddressTextBox()==null) return null;
}
AddressTextBox.isDisplayed();
return AddressTextBox;
}

public WebElement verifyEnabled_AddressTextBox() throws Exception {
try{
AddressTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AddressTextBox.isEnabled()) {
throw new Exception("AddressTextBox is not Enabled");
}
return AddressTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressTextBox(){
try{
return waitForObject(this.PAGE, "AddressTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddressTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddressTextBox).perform();
AddressTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_InvalidStatusTextBox(String expectedValue, long millis) throws Exception {
InvalidStatusTextBox.clear();
if(expectedValue.trim().length()>0){
InvalidStatusTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_InvalidStatusTextBox(){
InvalidStatusTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InvalidStatusTextBox(){
InvalidStatusTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_InvalidStatusTextBox(){
if (getElement_InvalidStatusTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "InvalidStatusTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_InvalidStatusTextBox()==null) return null;
}
InvalidStatusTextBox.isDisplayed();
return InvalidStatusTextBox;
}

public WebElement verifyEnabled_InvalidStatusTextBox() throws Exception {
try{
InvalidStatusTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!InvalidStatusTextBox.isEnabled()) {
throw new Exception("InvalidStatusTextBox is not Enabled");
}
return InvalidStatusTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InvalidStatusTextBox(){
try{
return waitForObject(this.PAGE, "InvalidStatusTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InvalidStatusTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(InvalidStatusTextBox).perform();
InvalidStatusTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ConsentBoxTextBox(String expectedValue, long millis) throws Exception {
ConsentBoxTextBox.clear();
if(expectedValue.trim().length()>0){
ConsentBoxTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ConsentBoxTextBox(){
ConsentBoxTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConsentBoxTextBox(){
ConsentBoxTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ConsentBoxTextBox(){
if (getElement_ConsentBoxTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ConsentBoxTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ConsentBoxTextBox()==null) return null;
}
ConsentBoxTextBox.isDisplayed();
return ConsentBoxTextBox;
}

public WebElement verifyEnabled_ConsentBoxTextBox() throws Exception {
try{
ConsentBoxTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ConsentBoxTextBox.isEnabled()) {
throw new Exception("ConsentBoxTextBox is not Enabled");
}
return ConsentBoxTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConsentBoxTextBox(){
try{
return waitForObject(this.PAGE, "ConsentBoxTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ConsentBoxTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ConsentBoxTextBox).perform();
ConsentBoxTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_SuspensionDateTextBox(String expectedValue, long millis) throws Exception {
SuspensionDateTextBox.clear();
if(expectedValue.trim().length()>0){
SuspensionDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SuspensionDateTextBox(){
SuspensionDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SuspensionDateTextBox(){
SuspensionDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SuspensionDateTextBox(){
if (getElement_SuspensionDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SuspensionDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SuspensionDateTextBox()==null) return null;
}
SuspensionDateTextBox.isDisplayed();
return SuspensionDateTextBox;
}

public WebElement verifyEnabled_SuspensionDateTextBox() throws Exception {
try{
SuspensionDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SuspensionDateTextBox.isEnabled()) {
throw new Exception("SuspensionDateTextBox is not Enabled");
}
return SuspensionDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SuspensionDateTextBox(){
try{
return waitForObject(this.PAGE, "SuspensionDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SuspensionDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SuspensionDateTextBox).perform();
SuspensionDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_IncludeOIIDTextBox(String expectedValue, long millis) throws Exception {
IncludeOIIDTextBox.clear();
if(expectedValue.trim().length()>0){
IncludeOIIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_IncludeOIIDTextBox(){
IncludeOIIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_IncludeOIIDTextBox(){
IncludeOIIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_IncludeOIIDTextBox(){
if (getElement_IncludeOIIDTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "IncludeOIIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_IncludeOIIDTextBox()==null) return null;
}
IncludeOIIDTextBox.isDisplayed();
return IncludeOIIDTextBox;
}

public WebElement verifyEnabled_IncludeOIIDTextBox() throws Exception {
try{
IncludeOIIDTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!IncludeOIIDTextBox.isEnabled()) {
throw new Exception("IncludeOIIDTextBox is not Enabled");
}
return IncludeOIIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IncludeOIIDTextBox(){
try{
return waitForObject(this.PAGE, "IncludeOIIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_IncludeOIIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(IncludeOIIDTextBox).perform();
IncludeOIIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ReturnDateTextBox(String expectedValue, long millis) throws Exception {
ReturnDateTextBox.clear();
if(expectedValue.trim().length()>0){
ReturnDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReturnDateTextBox(){
ReturnDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnDateTextBox(){
ReturnDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ReturnDateTextBox(){
if (getElement_ReturnDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReturnDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReturnDateTextBox()==null) return null;
}
ReturnDateTextBox.isDisplayed();
return ReturnDateTextBox;
}

public WebElement verifyEnabled_ReturnDateTextBox() throws Exception {
try{
ReturnDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReturnDateTextBox.isEnabled()) {
throw new Exception("ReturnDateTextBox is not Enabled");
}
return ReturnDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnDateTextBox(){
try{
return waitForObject(this.PAGE, "ReturnDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReturnDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnDateTextBox).perform();
ReturnDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PreviewReportButton(){
PreviewReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PreviewReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PreviewReportButton).click(PreviewReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PreviewReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PreviewReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PreviewReportButton(String attributeName, String expectedValue){
if(PreviewReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreviewReportButton(){
if (getElement_PreviewReportButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PreviewReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PreviewReportButton()==null) return null;
}
PreviewReportButton.isDisplayed();
return PreviewReportButton;
}

public WebElement verifyEnabled_PreviewReportButton() throws Exception {
try{
PreviewReportButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PreviewReportButton.isEnabled()) {
throw new Exception("PreviewReportButton is not Enabled");
}
return PreviewReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreviewReportButton(){
try{
return waitForObject(this.PAGE, "PreviewReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveSendReportButton(){
SaveSendReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveSendReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveSendReportButton).click(SaveSendReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveSendReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveSendReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveSendReportButton(String attributeName, String expectedValue){
if(SaveSendReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveSendReportButton(){
if (getElement_SaveSendReportButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SaveSendReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SaveSendReportButton()==null) return null;
}
SaveSendReportButton.isDisplayed();
return SaveSendReportButton;
}

public WebElement verifyEnabled_SaveSendReportButton() throws Exception {
try{
SaveSendReportButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SaveSendReportButton.isEnabled()) {
throw new Exception("SaveSendReportButton is not Enabled");
}
return SaveSendReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveSendReportButton(){
try{
return waitForObject(this.PAGE, "SaveSendReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CloseCTWindowButton(){
CloseCTWindowButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseCTWindowButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CloseCTWindowButton).click(CloseCTWindowButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseCTWindowButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CloseCTWindowButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CloseCTWindowButton(String attributeName, String expectedValue){
if(CloseCTWindowButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CloseCTWindowButton(){
if (getElement_CloseCTWindowButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CloseCTWindowButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CloseCTWindowButton()==null) return null;
}
CloseCTWindowButton.isDisplayed();
return CloseCTWindowButton;
}

public WebElement verifyEnabled_CloseCTWindowButton() throws Exception {
try{
CloseCTWindowButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CloseCTWindowButton.isEnabled()) {
throw new Exception("CloseCTWindowButton is not Enabled");
}
return CloseCTWindowButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CloseCTWindowButton(){
try{
return waitForObject(this.PAGE, "CloseCTWindowButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "IMM_ForecastQuery [ForecastQueryLabel]";
if (verifyPresent_ForecastQueryLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [DateTextBox]";
if (verifyPresent_DateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [HealthRegionTextBox]";
if (verifyPresent_HealthRegionTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [HealthRegionLabel]";
if (verifyPresent_HealthRegionLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [DOBFromTextBox]";
if (verifyPresent_DOBFromTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [DOBToTextBox]";
if (verifyPresent_DOBToTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ByDiseaseRadioButton]";
if (verifyPresent_ByDiseaseRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ISPALabel]";
if (verifyPresent_ISPALabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [AddAllButton]";
if (verifyPresent_AddAllButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [GenerateClientListButton]";
if (verifyPresent_GenerateClientListButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [TotalLabel]";
if (verifyPresent_TotalLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [SaveQueryClientListButton]";
if (verifyPresent_SaveQueryClientListButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [SaveQueryClientListLabel]";
if (verifyPresent_SaveQueryClientListLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [QueryNameTextBox]";
if (verifyPresent_QueryNameTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [QueryTypeButton]";
if (verifyPresent_QueryTypeButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [QueryTypeLabel]";
if (verifyPresent_QueryTypeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [InactivationDateTextBox]";
if (verifyPresent_InactivationDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ClientListNameTextBox]";
if (verifyPresent_ClientListNameTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [SaveButton]";
if (verifyPresent_SaveButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ListSavedLabel]";
if (verifyPresent_ListSavedLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [QueryIDLabel]";
if (verifyPresent_QueryIDLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [SearchForecastQueryLabel]";
if (verifyPresent_SearchForecastQueryLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [QueryIDTextBox]";
if (verifyPresent_QueryIDTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [SearchButton]";
if (verifyPresent_SearchButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [Total1Label]";
if (verifyPresent_Total1Label() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ExpandButton]";
if (verifyPresent_ExpandButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [SelectListRadioButton]";
if (verifyPresent_SelectListRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [UpdateClientListButton]";
if (verifyPresent_UpdateClientListButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ClientListIDLink]";
if (verifyPresent_ClientListIDLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ReturnFromClientListButton]";
if (verifyPresent_ReturnFromClientListButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [GenerateDocumentButton]";
if (verifyPresent_GenerateDocumentButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [CommTemplatesLabel]";
if (verifyPresent_CommTemplatesLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [EncounterGroupButton]";
if (verifyPresent_EncounterGroupButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ImmunizationLabel]";
if (verifyPresent_ImmunizationLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [CategoryButton]";
if (verifyPresent_CategoryButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [CategoryLabel]";
if (verifyPresent_CategoryLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [TemplatesButton]";
if (verifyPresent_TemplatesButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [TemplatesLabel]";
if (verifyPresent_TemplatesLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ClientListIDTextBox]";
if (verifyPresent_ClientListIDTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [HeaderFooterTextBox]";
if (verifyPresent_HeaderFooterTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [AddressTextBox]";
if (verifyPresent_AddressTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [InvalidStatusTextBox]";
if (verifyPresent_InvalidStatusTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ConsentBoxTextBox]";
if (verifyPresent_ConsentBoxTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [SuspensionDateTextBox]";
if (verifyPresent_SuspensionDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [IncludeOIIDTextBox]";
if (verifyPresent_IncludeOIIDTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [ReturnDateTextBox]";
if (verifyPresent_ReturnDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [PreviewReportButton]";
if (verifyPresent_PreviewReportButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [SaveSendReportButton]";
if (verifyPresent_SaveSendReportButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ForecastQuery [CloseCTWindowButton]";
if (verifyPresent_CloseCTWindowButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
