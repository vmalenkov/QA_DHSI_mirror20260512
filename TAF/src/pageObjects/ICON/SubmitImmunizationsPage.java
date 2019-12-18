package pageObjects.ICON;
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

public class SubmitImmunizationsPage extends  pageObjects.BasePage {

public static final String PAGE = "ICON.SubmitImmunizationsPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_icon.json";

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReceivedLetterNoRadioButton")
private WebElement ReceivedLetterNoRadioButton;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReceivedLetterYesRadioButton")
private WebElement ReceivedLetterYesRadioButton;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OntarioImmsYesRadioButton")
private WebElement OntarioImmsYesRadioButton;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OntarioImmsNoRadioButton")
private WebElement OntarioImmsNoRadioButton;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OntarioImmsUnsureRadioButton")
private WebElement OntarioImmsUnsureRadioButton;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GroupedByDateYellowCardRadioButton")
private WebElement GroupedByDateYellowCardRadioButton;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GroupedByImmunizationRadioButton")
private WebElement GroupedByImmunizationRadioButton;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddDateImmButton")
private WebElement AddDateImmButton;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationDateTextBox")
private WebElement ImmunizationDateTextBox;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IsDateApproximateCheckBox")
private WebElement IsDateApproximateCheckBox;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IsDateApproximateButton")
private WebElement IsDateApproximateButton;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationTextBox")
private WebElement ImmunizationTextBox;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationSaveButton")
private WebElement ImmunizationSaveButton;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationDateInputErrorLabel")
private WebElement ImmunizationDateInputErrorLabel;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationInputErrorLabel")
private WebElement ImmunizationInputErrorLabel;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationInputModalDialogWebElement")
private WebElement ImmunizationInputModalDialogWebElement;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationsDropDown")
private WebElement ImmunizationsDropDown;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DatePickerButton")
private WebElement DatePickerButton;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DatePickerTodayButton")
private WebElement DatePickerTodayButton;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveAndProceedToDocumentsButton")
private WebElement SaveAndProceedToDocumentsButton;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DatePickerWebElement")
private WebElement DatePickerWebElement;

@SearchWith (inPage = SubmitImmunizationsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BackToPatientButton")
private WebElement BackToPatientButton;
private String defaultvalue_BackToPatientButton = "";
public String defaultvalue_BackToPatientButton (){
return defaultvalue_BackToPatientButton;
}


public boolean verifyAttribute_ReceivedLetterNoRadioButton(String attributeName, String expectedValue){
if(ReceivedLetterNoRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReceivedLetterNoRadioButton(WebDriver driver, Properties properties){
if (getElement_ReceivedLetterNoRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "ReceivedLetterNoRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReceivedLetterNoRadioButton(driver, properties)==null) return null;
}
ReceivedLetterNoRadioButton.isDisplayed();
return ReceivedLetterNoRadioButton;
}

public WebElement verifyEnabled_ReceivedLetterNoRadioButton(Properties properties) throws Exception {
try{
ReceivedLetterNoRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReceivedLetterNoRadioButton.isEnabled()) {
throw new Exception("ReceivedLetterNoRadioButton is not Enabled");
}
return ReceivedLetterNoRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReceivedLetterNoRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "ReceivedLetterNoRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReceivedLetterNoRadioButton(Properties properties){
if(!ReceivedLetterNoRadioButton.isSelected()){
ReceivedLetterNoRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ReceivedLetterNoRadioButton(){
return ReceivedLetterNoRadioButton.isSelected();
}

public boolean verifyAttribute_ReceivedLetterYesRadioButton(String attributeName, String expectedValue){
if(ReceivedLetterYesRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReceivedLetterYesRadioButton(WebDriver driver, Properties properties){
if (getElement_ReceivedLetterYesRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "ReceivedLetterYesRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReceivedLetterYesRadioButton(driver, properties)==null) return null;
}
ReceivedLetterYesRadioButton.isDisplayed();
return ReceivedLetterYesRadioButton;
}

public WebElement verifyEnabled_ReceivedLetterYesRadioButton(Properties properties) throws Exception {
try{
ReceivedLetterYesRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReceivedLetterYesRadioButton.isEnabled()) {
throw new Exception("ReceivedLetterYesRadioButton is not Enabled");
}
return ReceivedLetterYesRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReceivedLetterYesRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "ReceivedLetterYesRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReceivedLetterYesRadioButton(Properties properties){
if(!ReceivedLetterYesRadioButton.isSelected()){
ReceivedLetterYesRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ReceivedLetterYesRadioButton(){
return ReceivedLetterYesRadioButton.isSelected();
}

public boolean verifyAttribute_OntarioImmsYesRadioButton(String attributeName, String expectedValue){
if(OntarioImmsYesRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OntarioImmsYesRadioButton(WebDriver driver, Properties properties){
if (getElement_OntarioImmsYesRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "OntarioImmsYesRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OntarioImmsYesRadioButton(driver, properties)==null) return null;
}
OntarioImmsYesRadioButton.isDisplayed();
return OntarioImmsYesRadioButton;
}

public WebElement verifyEnabled_OntarioImmsYesRadioButton(Properties properties) throws Exception {
try{
OntarioImmsYesRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OntarioImmsYesRadioButton.isEnabled()) {
throw new Exception("OntarioImmsYesRadioButton is not Enabled");
}
return OntarioImmsYesRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OntarioImmsYesRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "OntarioImmsYesRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OntarioImmsYesRadioButton(Properties properties){
if(!OntarioImmsYesRadioButton.isSelected()){
OntarioImmsYesRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_OntarioImmsYesRadioButton(){
return OntarioImmsYesRadioButton.isSelected();
}

public boolean verifyAttribute_OntarioImmsNoRadioButton(String attributeName, String expectedValue){
if(OntarioImmsNoRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OntarioImmsNoRadioButton(WebDriver driver, Properties properties){
if (getElement_OntarioImmsNoRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "OntarioImmsNoRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OntarioImmsNoRadioButton(driver, properties)==null) return null;
}
OntarioImmsNoRadioButton.isDisplayed();
return OntarioImmsNoRadioButton;
}

public WebElement verifyEnabled_OntarioImmsNoRadioButton(Properties properties) throws Exception {
try{
OntarioImmsNoRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OntarioImmsNoRadioButton.isEnabled()) {
throw new Exception("OntarioImmsNoRadioButton is not Enabled");
}
return OntarioImmsNoRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OntarioImmsNoRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "OntarioImmsNoRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OntarioImmsNoRadioButton(Properties properties){
if(!OntarioImmsNoRadioButton.isSelected()){
OntarioImmsNoRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_OntarioImmsNoRadioButton(){
return OntarioImmsNoRadioButton.isSelected();
}

public boolean verifyAttribute_OntarioImmsUnsureRadioButton(String attributeName, String expectedValue){
if(OntarioImmsUnsureRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OntarioImmsUnsureRadioButton(WebDriver driver, Properties properties){
if (getElement_OntarioImmsUnsureRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "OntarioImmsUnsureRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OntarioImmsUnsureRadioButton(driver, properties)==null) return null;
}
OntarioImmsUnsureRadioButton.isDisplayed();
return OntarioImmsUnsureRadioButton;
}

public WebElement verifyEnabled_OntarioImmsUnsureRadioButton(Properties properties) throws Exception {
try{
OntarioImmsUnsureRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OntarioImmsUnsureRadioButton.isEnabled()) {
throw new Exception("OntarioImmsUnsureRadioButton is not Enabled");
}
return OntarioImmsUnsureRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OntarioImmsUnsureRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "OntarioImmsUnsureRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OntarioImmsUnsureRadioButton(Properties properties){
if(!OntarioImmsUnsureRadioButton.isSelected()){
OntarioImmsUnsureRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_OntarioImmsUnsureRadioButton(){
return OntarioImmsUnsureRadioButton.isSelected();
}

public boolean verifyAttribute_GroupedByDateYellowCardRadioButton(String attributeName, String expectedValue){
if(GroupedByDateYellowCardRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GroupedByDateYellowCardRadioButton(WebDriver driver, Properties properties){
if (getElement_GroupedByDateYellowCardRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "GroupedByDateYellowCardRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GroupedByDateYellowCardRadioButton(driver, properties)==null) return null;
}
GroupedByDateYellowCardRadioButton.isDisplayed();
return GroupedByDateYellowCardRadioButton;
}

public WebElement verifyEnabled_GroupedByDateYellowCardRadioButton(Properties properties) throws Exception {
try{
GroupedByDateYellowCardRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GroupedByDateYellowCardRadioButton.isEnabled()) {
throw new Exception("GroupedByDateYellowCardRadioButton is not Enabled");
}
return GroupedByDateYellowCardRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GroupedByDateYellowCardRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "GroupedByDateYellowCardRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GroupedByDateYellowCardRadioButton(Properties properties){
if(!GroupedByDateYellowCardRadioButton.isSelected()){
GroupedByDateYellowCardRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_GroupedByDateYellowCardRadioButton(){
return GroupedByDateYellowCardRadioButton.isSelected();
}

public boolean verifyAttribute_GroupedByImmunizationRadioButton(String attributeName, String expectedValue){
if(GroupedByImmunizationRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GroupedByImmunizationRadioButton(WebDriver driver, Properties properties){
if (getElement_GroupedByImmunizationRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "GroupedByImmunizationRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GroupedByImmunizationRadioButton(driver, properties)==null) return null;
}
GroupedByImmunizationRadioButton.isDisplayed();
return GroupedByImmunizationRadioButton;
}

public WebElement verifyEnabled_GroupedByImmunizationRadioButton(Properties properties) throws Exception {
try{
GroupedByImmunizationRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GroupedByImmunizationRadioButton.isEnabled()) {
throw new Exception("GroupedByImmunizationRadioButton is not Enabled");
}
return GroupedByImmunizationRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GroupedByImmunizationRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "GroupedByImmunizationRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GroupedByImmunizationRadioButton(Properties properties){
if(!GroupedByImmunizationRadioButton.isSelected()){
GroupedByImmunizationRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_GroupedByImmunizationRadioButton(){
return GroupedByImmunizationRadioButton.isSelected();
}

public void click_AddDateImmButton(Properties properties){
AddDateImmButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDateImmButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddDateImmButton).click(AddDateImmButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDateImmButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddDateImmButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddDateImmButton(String attributeName, String expectedValue){
if(AddDateImmButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDateImmButton(WebDriver driver, Properties properties){
if (getElement_AddDateImmButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "AddDateImmButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddDateImmButton(driver, properties)==null) return null;
}
AddDateImmButton.isDisplayed();
return AddDateImmButton;
}

public WebElement verifyEnabled_AddDateImmButton(Properties properties) throws Exception {
try{
AddDateImmButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddDateImmButton.isEnabled()) {
throw new Exception("AddDateImmButton is not Enabled");
}
return AddDateImmButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDateImmButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "AddDateImmButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_ImmunizationDateTextBox(String expectedValue, long millis) throws Exception {
ImmunizationDateTextBox.clear();
if(expectedValue.trim().length()>0){
ImmunizationDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ImmunizationDateTextBox(Properties properties){
ImmunizationDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationDateTextBox(Properties properties){
ImmunizationDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationDateTextBox(){
return ImmunizationDateTextBox.getAttribute("value");
}

public void assertText_ImmunizationDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationDateTextBox.getText());
}

public boolean verifyText_ImmunizationDateTextBox(String expectedValue){
if(ImmunizationDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationDateTextBox(String attributeName, String expectedValue){
if(ImmunizationDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationDateTextBox(WebDriver driver, Properties properties){
if (getElement_ImmunizationDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "ImmunizationDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizationDateTextBox(driver, properties)==null) return null;
}
ImmunizationDateTextBox.isDisplayed();
return ImmunizationDateTextBox;
}

public WebElement verifyEnabled_ImmunizationDateTextBox(Properties properties) throws Exception {
try{
ImmunizationDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizationDateTextBox.isEnabled()) {
throw new Exception("ImmunizationDateTextBox is not Enabled");
}
return ImmunizationDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "ImmunizationDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationDateTextBox).perform();
ImmunizationDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_IsDateApproximateCheckBox(String attributeName, String expectedValue){
if(IsDateApproximateCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IsDateApproximateCheckBox(WebDriver driver, Properties properties){
if (getElement_IsDateApproximateCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "IsDateApproximateCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_IsDateApproximateCheckBox(driver, properties)==null) return null;
}
IsDateApproximateCheckBox.isDisplayed();
return IsDateApproximateCheckBox;
}

public WebElement verifyEnabled_IsDateApproximateCheckBox(Properties properties) throws Exception {
try{
IsDateApproximateCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!IsDateApproximateCheckBox.isEnabled()) {
throw new Exception("IsDateApproximateCheckBox is not Enabled");
}
return IsDateApproximateCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IsDateApproximateCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "IsDateApproximateCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_IsDateApproximateCheckBox(Properties properties){
if(!IsDateApproximateCheckBox.isSelected()){
IsDateApproximateCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_IsDateApproximateCheckBox(Properties properties){
if(IsDateApproximateCheckBox.isSelected()){
IsDateApproximateCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_IsDateApproximateCheckBox(){
return IsDateApproximateCheckBox.isSelected();
}

public void click_IsDateApproximateButton(Properties properties){
IsDateApproximateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IsDateApproximateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(IsDateApproximateButton).click(IsDateApproximateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IsDateApproximateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", IsDateApproximateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_IsDateApproximateButton(String attributeName, String expectedValue){
if(IsDateApproximateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IsDateApproximateButton(WebDriver driver, Properties properties){
if (getElement_IsDateApproximateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "IsDateApproximateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_IsDateApproximateButton(driver, properties)==null) return null;
}
IsDateApproximateButton.isDisplayed();
return IsDateApproximateButton;
}

public WebElement verifyEnabled_IsDateApproximateButton(Properties properties) throws Exception {
try{
IsDateApproximateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!IsDateApproximateButton.isEnabled()) {
throw new Exception("IsDateApproximateButton is not Enabled");
}
return IsDateApproximateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IsDateApproximateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "IsDateApproximateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_ImmunizationTextBox(String expectedValue, long millis) throws Exception {
ImmunizationTextBox.clear();
if(expectedValue.trim().length()>0){
ImmunizationTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ImmunizationTextBox(Properties properties){
ImmunizationTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationTextBox(Properties properties){
ImmunizationTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationTextBox(){
return ImmunizationTextBox.getAttribute("value");
}

public void assertText_ImmunizationTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationTextBox.getText());
}

public boolean verifyText_ImmunizationTextBox(String expectedValue){
if(ImmunizationTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationTextBox(String attributeName, String expectedValue){
if(ImmunizationTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationTextBox(WebDriver driver, Properties properties){
if (getElement_ImmunizationTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "ImmunizationTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizationTextBox(driver, properties)==null) return null;
}
ImmunizationTextBox.isDisplayed();
return ImmunizationTextBox;
}

public WebElement verifyEnabled_ImmunizationTextBox(Properties properties) throws Exception {
try{
ImmunizationTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizationTextBox.isEnabled()) {
throw new Exception("ImmunizationTextBox is not Enabled");
}
return ImmunizationTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "ImmunizationTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationTextBox).perform();
ImmunizationTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationSaveButton(Properties properties){
ImmunizationSaveButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationSaveButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationSaveButton).click(ImmunizationSaveButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationSaveButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationSaveButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ImmunizationSaveButton(String attributeName, String expectedValue){
if(ImmunizationSaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationSaveButton(WebDriver driver, Properties properties){
if (getElement_ImmunizationSaveButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "ImmunizationSaveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizationSaveButton(driver, properties)==null) return null;
}
ImmunizationSaveButton.isDisplayed();
return ImmunizationSaveButton;
}

public WebElement verifyEnabled_ImmunizationSaveButton(Properties properties) throws Exception {
try{
ImmunizationSaveButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizationSaveButton.isEnabled()) {
throw new Exception("ImmunizationSaveButton is not Enabled");
}
return ImmunizationSaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationSaveButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "ImmunizationSaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ImmunizationDateInputErrorLabel(Properties properties){
ImmunizationDateInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationDateInputErrorLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationDateInputErrorLabel).click(ImmunizationDateInputErrorLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationDateInputErrorLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationDateInputErrorLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationDateInputErrorLabel(){
return ImmunizationDateInputErrorLabel.getText();
}

public void assertText_ImmunizationDateInputErrorLabel(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationDateInputErrorLabel.getText());
}

public boolean verifyText_ImmunizationDateInputErrorLabel(String expectedValue){
if(ImmunizationDateInputErrorLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationDateInputErrorLabel(String attributeName, String expectedValue){
if(ImmunizationDateInputErrorLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationDateInputErrorLabel(WebDriver driver, Properties properties){
if (getElement_ImmunizationDateInputErrorLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "ImmunizationDateInputErrorLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizationDateInputErrorLabel(driver, properties)==null) return null;
}
ImmunizationDateInputErrorLabel.isDisplayed();
return ImmunizationDateInputErrorLabel;
}

public WebElement verifyEnabled_ImmunizationDateInputErrorLabel(Properties properties) throws Exception {
try{
ImmunizationDateInputErrorLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizationDateInputErrorLabel.isEnabled()) {
throw new Exception("ImmunizationDateInputErrorLabel is not Enabled");
}
return ImmunizationDateInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationDateInputErrorLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "ImmunizationDateInputErrorLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationDateInputErrorLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationDateInputErrorLabel).perform();
ImmunizationDateInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationInputErrorLabel(Properties properties){
ImmunizationInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationInputErrorLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationInputErrorLabel).click(ImmunizationInputErrorLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationInputErrorLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationInputErrorLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationInputErrorLabel(){
return ImmunizationInputErrorLabel.getText();
}

public void assertText_ImmunizationInputErrorLabel(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationInputErrorLabel.getText());
}

public boolean verifyText_ImmunizationInputErrorLabel(String expectedValue){
if(ImmunizationInputErrorLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationInputErrorLabel(String attributeName, String expectedValue){
if(ImmunizationInputErrorLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationInputErrorLabel(WebDriver driver, Properties properties){
if (getElement_ImmunizationInputErrorLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "ImmunizationInputErrorLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizationInputErrorLabel(driver, properties)==null) return null;
}
ImmunizationInputErrorLabel.isDisplayed();
return ImmunizationInputErrorLabel;
}

public WebElement verifyEnabled_ImmunizationInputErrorLabel(Properties properties) throws Exception {
try{
ImmunizationInputErrorLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizationInputErrorLabel.isEnabled()) {
throw new Exception("ImmunizationInputErrorLabel is not Enabled");
}
return ImmunizationInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationInputErrorLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "ImmunizationInputErrorLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationInputErrorLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationInputErrorLabel).perform();
ImmunizationInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationInputModalDialogWebElement(Properties properties){
ImmunizationInputModalDialogWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationInputModalDialogWebElement(){
return ImmunizationInputModalDialogWebElement.getText();
}

public void assertText_ImmunizationInputModalDialogWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationInputModalDialogWebElement.getText());
}

public boolean verifyText_ImmunizationInputModalDialogWebElement(String expectedValue){
if(ImmunizationInputModalDialogWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationInputModalDialogWebElement(String attributeName, String expectedValue){
if(ImmunizationInputModalDialogWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationInputModalDialogWebElement(WebDriver driver, Properties properties){
if (getElement_ImmunizationInputModalDialogWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "ImmunizationInputModalDialogWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizationInputModalDialogWebElement(driver, properties)==null) return null;
}
ImmunizationInputModalDialogWebElement.isDisplayed();
return ImmunizationInputModalDialogWebElement;
}

public WebElement verifyEnabled_ImmunizationInputModalDialogWebElement(Properties properties) throws Exception {
try{
ImmunizationInputModalDialogWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizationInputModalDialogWebElement.isEnabled()) {
throw new Exception("ImmunizationInputModalDialogWebElement is not Enabled");
}
return ImmunizationInputModalDialogWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationInputModalDialogWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "ImmunizationInputModalDialogWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_ImmunizationsDropDown(String attributeName, String expectedValue){
if(ImmunizationsDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationsDropDown(WebDriver driver, Properties properties){
if (getElement_ImmunizationsDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "ImmunizationsDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizationsDropDown(driver, properties)==null) return null;
}
ImmunizationsDropDown.isDisplayed();
return ImmunizationsDropDown;
}

public WebElement verifyEnabled_ImmunizationsDropDown(Properties properties) throws Exception {
try{
ImmunizationsDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizationsDropDown.isEnabled()) {
throw new Exception("ImmunizationsDropDown is not Enabled");
}
return ImmunizationsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationsDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "ImmunizationsDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ImmunizationsDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ImmunizationsDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ImmunizationsDropDown(String inputdata, Properties properties){
new Select (ImmunizationsDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ImmunizationsDropDown(){
return new Select (ImmunizationsDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ImmunizationsDropDown(){
return new Select (ImmunizationsDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_DatePickerButton(Properties properties){
DatePickerButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DatePickerButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DatePickerButton).click(DatePickerButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DatePickerButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DatePickerButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DatePickerButton(String attributeName, String expectedValue){
if(DatePickerButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DatePickerButton(WebDriver driver, Properties properties){
if (getElement_DatePickerButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "DatePickerButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DatePickerButton(driver, properties)==null) return null;
}
DatePickerButton.isDisplayed();
return DatePickerButton;
}

public WebElement verifyEnabled_DatePickerButton(Properties properties) throws Exception {
try{
DatePickerButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DatePickerButton.isEnabled()) {
throw new Exception("DatePickerButton is not Enabled");
}
return DatePickerButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DatePickerButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "DatePickerButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DatePickerTodayButton(Properties properties){
DatePickerTodayButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DatePickerTodayButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DatePickerTodayButton).click(DatePickerTodayButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DatePickerTodayButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DatePickerTodayButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DatePickerTodayButton(String attributeName, String expectedValue){
if(DatePickerTodayButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DatePickerTodayButton(WebDriver driver, Properties properties){
if (getElement_DatePickerTodayButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "DatePickerTodayButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DatePickerTodayButton(driver, properties)==null) return null;
}
DatePickerTodayButton.isDisplayed();
return DatePickerTodayButton;
}

public WebElement verifyEnabled_DatePickerTodayButton(Properties properties) throws Exception {
try{
DatePickerTodayButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DatePickerTodayButton.isEnabled()) {
throw new Exception("DatePickerTodayButton is not Enabled");
}
return DatePickerTodayButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DatePickerTodayButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "DatePickerTodayButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveAndProceedToDocumentsButton(Properties properties){
SaveAndProceedToDocumentsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToDocumentsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAndProceedToDocumentsButton).click(SaveAndProceedToDocumentsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToDocumentsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAndProceedToDocumentsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAndProceedToDocumentsButton(String attributeName, String expectedValue){
if(SaveAndProceedToDocumentsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAndProceedToDocumentsButton(WebDriver driver, Properties properties){
if (getElement_SaveAndProceedToDocumentsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "SaveAndProceedToDocumentsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveAndProceedToDocumentsButton(driver, properties)==null) return null;
}
SaveAndProceedToDocumentsButton.isDisplayed();
return SaveAndProceedToDocumentsButton;
}

public WebElement verifyEnabled_SaveAndProceedToDocumentsButton(Properties properties) throws Exception {
try{
SaveAndProceedToDocumentsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveAndProceedToDocumentsButton.isEnabled()) {
throw new Exception("SaveAndProceedToDocumentsButton is not Enabled");
}
return SaveAndProceedToDocumentsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveAndProceedToDocumentsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "SaveAndProceedToDocumentsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DatePickerWebElement(Properties properties){
DatePickerWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DatePickerWebElement(){
return DatePickerWebElement.getText();
}

public void assertText_DatePickerWebElement(String expectedValue){
Assert.assertEquals(expectedValue, DatePickerWebElement.getText());
}

public boolean verifyText_DatePickerWebElement(String expectedValue){
if(DatePickerWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DatePickerWebElement(String attributeName, String expectedValue){
if(DatePickerWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DatePickerWebElement(WebDriver driver, Properties properties){
if (getElement_DatePickerWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "DatePickerWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DatePickerWebElement(driver, properties)==null) return null;
}
DatePickerWebElement.isDisplayed();
return DatePickerWebElement;
}

public WebElement verifyEnabled_DatePickerWebElement(Properties properties) throws Exception {
try{
DatePickerWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DatePickerWebElement.isEnabled()) {
throw new Exception("DatePickerWebElement is not Enabled");
}
return DatePickerWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DatePickerWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "DatePickerWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_BackToPatientButton(Properties properties){
BackToPatientButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToPatientButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BackToPatientButton).click(BackToPatientButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToPatientButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BackToPatientButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BackToPatientButton(String attributeName, String expectedValue){
if(BackToPatientButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BackToPatientButton(WebDriver driver, Properties properties){
if (getElement_BackToPatientButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitImmunizationsPage.PAGE, "BackToPatientButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BackToPatientButton(driver, properties)==null) return null;
}
BackToPatientButton.isDisplayed();
return BackToPatientButton;
}

public WebElement verifyEnabled_BackToPatientButton(Properties properties) throws Exception {
try{
BackToPatientButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BackToPatientButton.isEnabled()) {
throw new Exception("BackToPatientButton is not Enabled");
}
return BackToPatientButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BackToPatientButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitImmunizationsPage.PAGE, "BackToPatientButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "SubmitImmunizationsPage [ReceivedLetterNoRadioButton]";
if (verifyPresent_ReceivedLetterNoRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [ReceivedLetterYesRadioButton]";
if (verifyPresent_ReceivedLetterYesRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [OntarioImmsYesRadioButton]";
if (verifyPresent_OntarioImmsYesRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [OntarioImmsNoRadioButton]";
if (verifyPresent_OntarioImmsNoRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [OntarioImmsUnsureRadioButton]";
if (verifyPresent_OntarioImmsUnsureRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [GroupedByDateYellowCardRadioButton]";
if (verifyPresent_GroupedByDateYellowCardRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [GroupedByImmunizationRadioButton]";
if (verifyPresent_GroupedByImmunizationRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [AddDateImmButton]";
if (verifyPresent_AddDateImmButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [ImmunizationDateTextBox]";
if (verifyPresent_ImmunizationDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [IsDateApproximateCheckBox]";
if (verifyPresent_IsDateApproximateCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [IsDateApproximateButton]";
if (verifyPresent_IsDateApproximateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [ImmunizationTextBox]";
if (verifyPresent_ImmunizationTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [ImmunizationSaveButton]";
if (verifyPresent_ImmunizationSaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [ImmunizationDateInputErrorLabel]";
if (verifyPresent_ImmunizationDateInputErrorLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [ImmunizationInputErrorLabel]";
if (verifyPresent_ImmunizationInputErrorLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [ImmunizationInputModalDialogWebElement]";
if (verifyPresent_ImmunizationInputModalDialogWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [ImmunizationsDropDown]";
if (verifyPresent_ImmunizationsDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [DatePickerButton]";
if (verifyPresent_DatePickerButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [DatePickerTodayButton]";
if (verifyPresent_DatePickerTodayButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [SaveAndProceedToDocumentsButton]";
if (verifyPresent_SaveAndProceedToDocumentsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [DatePickerWebElement]";
if (verifyPresent_DatePickerWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitImmunizationsPage [BackToPatientButton]";
if (verifyPresent_BackToPatientButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
