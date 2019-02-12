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

public class IMM_QuickEntryPage extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.IMM_QuickEntryPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "QuickEntryButton")
private WebElement QuickEntryButton;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "QuickEntryLabel")
private WebElement QuickEntryLabel;
private String defaultvalue_QuickEntryLabel = "Client Quick Entry";
public String defaultvalue_QuickEntryLabel (){
return defaultvalue_QuickEntryLabel;
}


@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastNameTextBox")
private WebElement LastNameTextBox;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstNameTextBox")
private WebElement FirstNameTextBox;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DOBTextBox")
private WebElement DOBTextBox;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenderDropDown")
private WebElement GenderDropDown;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PhoneTextBox")
private WebElement PhoneTextBox;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PhoneUsageDropDown")
private WebElement PhoneUsageDropDown;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddressTypeDropDown")
private WebElement AddressTypeDropDown;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddressTypeButton")
private WebElement AddressTypeButton;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HomeLabel")
private WebElement HomeLabel;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetNoTextBox")
private WebElement StreetNoTextBox;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetNameTextBox")
private WebElement StreetNameTextBox;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetTypeDropDown")
private WebElement StreetTypeDropDown;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetTypeButton")
private WebElement StreetTypeButton;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AvenueLabel")
private WebElement AvenueLabel;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProvinceButton")
private WebElement ProvinceButton;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProvinceLabel")
private WebElement ProvinceLabel;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CityTextBox")
private WebElement CityTextBox;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PostalCodeTextBox")
private WebElement PostalCodeTextBox;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SchoolTextBox")
private WebElement SchoolTextBox;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SchoolYearDropDown")
private WebElement SchoolYearDropDown;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GradeDropDown")
private WebElement GradeDropDown;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientSavedLabel")
private WebElement ClientSavedLabel;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CityLabel")
private WebElement CityLabel;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HelpButton")
private WebElement HelpButton;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContactUsLink")
private WebElement ContactUsLink;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConfirmDuplicateLabel")
private WebElement ConfirmDuplicateLabel;
private String defaultvalue_ConfirmDuplicateLabel = "Confirm Create/Update Client";
public String defaultvalue_ConfirmDuplicateLabel (){
return defaultvalue_ConfirmDuplicateLabel;
}


@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConfirmDuplicateButton")
private WebElement ConfirmDuplicateButton;

@SearchWith (inPage = IMM_QuickEntryPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientSetInContextLabel")
private WebElement ClientSetInContextLabel;

public void click_QuickEntryButton(Properties properties){
QuickEntryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QuickEntryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(QuickEntryButton).click(QuickEntryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QuickEntryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QuickEntryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_QuickEntryButton(String attributeName, String expectedValue){
if(QuickEntryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QuickEntryButton(WebDriver driver, Properties properties){
if (getElement_QuickEntryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "QuickEntryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_QuickEntryButton(driver, properties)==null) return null;
}
QuickEntryButton.isDisplayed();
return QuickEntryButton;
}

public WebElement verifyEnabled_QuickEntryButton(Properties properties) throws Exception {
try{
QuickEntryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!QuickEntryButton.isEnabled()) {
throw new Exception("QuickEntryButton is not Enabled");
}
return QuickEntryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QuickEntryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "QuickEntryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_QuickEntryLabel(Properties properties){
QuickEntryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QuickEntryLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(QuickEntryLabel).click(QuickEntryLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QuickEntryLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QuickEntryLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_QuickEntryLabel(){
return QuickEntryLabel.getText();
}

public void assertText_QuickEntryLabel(String expectedValue){
Assert.assertEquals(expectedValue, QuickEntryLabel.getText());
}

public boolean verifyText_QuickEntryLabel(String expectedValue){
if(QuickEntryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_QuickEntryLabel(String attributeName, String expectedValue){
if(QuickEntryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QuickEntryLabel(WebDriver driver, Properties properties){
if (getElement_QuickEntryLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "QuickEntryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_QuickEntryLabel(driver, properties)==null) return null;
}
QuickEntryLabel.isDisplayed();
return QuickEntryLabel;
}

public WebElement verifyEnabled_QuickEntryLabel(Properties properties) throws Exception {
try{
QuickEntryLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!QuickEntryLabel.isEnabled()) {
throw new Exception("QuickEntryLabel is not Enabled");
}
return QuickEntryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QuickEntryLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "QuickEntryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QuickEntryLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(QuickEntryLabel).perform();
QuickEntryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_LastNameTextBox(String expectedValue, long millis) throws Exception {
LastNameTextBox.clear();
if(expectedValue.trim().length()>0){
LastNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LastNameTextBox(Properties properties){
LastNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastNameTextBox(Properties properties){
LastNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LastNameTextBox(){
return LastNameTextBox.getAttribute("value");
}

public void assertText_LastNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LastNameTextBox.getText());
}

public boolean verifyText_LastNameTextBox(String expectedValue){
if(LastNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LastNameTextBox(String attributeName, String expectedValue){
if(LastNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastNameTextBox(WebDriver driver, Properties properties){
if (getElement_LastNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "LastNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LastNameTextBox(driver, properties)==null) return null;
}
LastNameTextBox.isDisplayed();
return LastNameTextBox;
}

public WebElement verifyEnabled_LastNameTextBox(Properties properties) throws Exception {
try{
LastNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LastNameTextBox.isEnabled()) {
throw new Exception("LastNameTextBox is not Enabled");
}
return LastNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "LastNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastNameTextBox).perform();
LastNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_FirstNameTextBox(String expectedValue, long millis) throws Exception {
FirstNameTextBox.clear();
if(expectedValue.trim().length()>0){
FirstNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_FirstNameTextBox(Properties properties){
FirstNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameTextBox(Properties properties){
FirstNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FirstNameTextBox(){
return FirstNameTextBox.getAttribute("value");
}

public void assertText_FirstNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, FirstNameTextBox.getText());
}

public boolean verifyText_FirstNameTextBox(String expectedValue){
if(FirstNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FirstNameTextBox(String attributeName, String expectedValue){
if(FirstNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstNameTextBox(WebDriver driver, Properties properties){
if (getElement_FirstNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "FirstNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FirstNameTextBox(driver, properties)==null) return null;
}
FirstNameTextBox.isDisplayed();
return FirstNameTextBox;
}

public WebElement verifyEnabled_FirstNameTextBox(Properties properties) throws Exception {
try{
FirstNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FirstNameTextBox.isEnabled()) {
throw new Exception("FirstNameTextBox is not Enabled");
}
return FirstNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "FirstNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameTextBox).perform();
FirstNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DOBTextBox(String expectedValue, long millis) throws Exception {
DOBTextBox.clear();
if(expectedValue.trim().length()>0){
DOBTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DOBTextBox(Properties properties){
DOBTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBTextBox(Properties properties){
DOBTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DOBTextBox(){
return DOBTextBox.getAttribute("value");
}

public void assertText_DOBTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DOBTextBox.getText());
}

public boolean verifyText_DOBTextBox(String expectedValue){
if(DOBTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DOBTextBox(String attributeName, String expectedValue){
if(DOBTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DOBTextBox(WebDriver driver, Properties properties){
if (getElement_DOBTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "DOBTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DOBTextBox(driver, properties)==null) return null;
}
DOBTextBox.isDisplayed();
return DOBTextBox;
}

public WebElement verifyEnabled_DOBTextBox(Properties properties) throws Exception {
try{
DOBTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DOBTextBox.isEnabled()) {
throw new Exception("DOBTextBox is not Enabled");
}
return DOBTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DOBTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "DOBTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DOBTextBox).perform();
DOBTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenderDropDown(String attributeName, String expectedValue){
if(GenderDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenderDropDown(WebDriver driver, Properties properties){
if (getElement_GenderDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "GenderDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenderDropDown(driver, properties)==null) return null;
}
GenderDropDown.isDisplayed();
return GenderDropDown;
}

public WebElement verifyEnabled_GenderDropDown(Properties properties) throws Exception {
try{
GenderDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenderDropDown.isEnabled()) {
throw new Exception("GenderDropDown is not Enabled");
}
return GenderDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenderDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "GenderDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GenderDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (GenderDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_GenderDropDown(String inputdata, Properties properties){
new Select (GenderDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_GenderDropDown(){
return new Select (GenderDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_GenderDropDown(){
return new Select (GenderDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_PhoneTextBox(String expectedValue, long millis) throws Exception {
PhoneTextBox.clear();
if(expectedValue.trim().length()>0){
PhoneTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PhoneTextBox(Properties properties){
PhoneTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PhoneTextBox(Properties properties){
PhoneTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PhoneTextBox(){
return PhoneTextBox.getAttribute("value");
}

public void assertText_PhoneTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PhoneTextBox.getText());
}

public boolean verifyText_PhoneTextBox(String expectedValue){
if(PhoneTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PhoneTextBox(String attributeName, String expectedValue){
if(PhoneTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PhoneTextBox(WebDriver driver, Properties properties){
if (getElement_PhoneTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "PhoneTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PhoneTextBox(driver, properties)==null) return null;
}
PhoneTextBox.isDisplayed();
return PhoneTextBox;
}

public WebElement verifyEnabled_PhoneTextBox(Properties properties) throws Exception {
try{
PhoneTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PhoneTextBox.isEnabled()) {
throw new Exception("PhoneTextBox is not Enabled");
}
return PhoneTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PhoneTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "PhoneTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PhoneTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PhoneTextBox).perform();
PhoneTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PhoneUsageDropDown(String attributeName, String expectedValue){
if(PhoneUsageDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PhoneUsageDropDown(WebDriver driver, Properties properties){
if (getElement_PhoneUsageDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "PhoneUsageDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PhoneUsageDropDown(driver, properties)==null) return null;
}
PhoneUsageDropDown.isDisplayed();
return PhoneUsageDropDown;
}

public WebElement verifyEnabled_PhoneUsageDropDown(Properties properties) throws Exception {
try{
PhoneUsageDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PhoneUsageDropDown.isEnabled()) {
throw new Exception("PhoneUsageDropDown is not Enabled");
}
return PhoneUsageDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PhoneUsageDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "PhoneUsageDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PhoneUsageDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (PhoneUsageDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_PhoneUsageDropDown(String inputdata, Properties properties){
new Select (PhoneUsageDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PhoneUsageDropDown(){
return new Select (PhoneUsageDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PhoneUsageDropDown(){
return new Select (PhoneUsageDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_AddressTypeDropDown(String attributeName, String expectedValue){
if(AddressTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTypeDropDown(WebDriver driver, Properties properties){
if (getElement_AddressTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "AddressTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddressTypeDropDown(driver, properties)==null) return null;
}
AddressTypeDropDown.isDisplayed();
return AddressTypeDropDown;
}

public WebElement verifyEnabled_AddressTypeDropDown(Properties properties) throws Exception {
try{
AddressTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddressTypeDropDown.isEnabled()) {
throw new Exception("AddressTypeDropDown is not Enabled");
}
return AddressTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "AddressTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AddressTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (AddressTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_AddressTypeDropDown(String inputdata, Properties properties){
new Select (AddressTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_AddressTypeDropDown(){
return new Select (AddressTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_AddressTypeDropDown(){
return new Select (AddressTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_AddressTypeButton(Properties properties){
AddressTypeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddressTypeButton).click(AddressTypeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddressTypeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddressTypeButton(String attributeName, String expectedValue){
if(AddressTypeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTypeButton(WebDriver driver, Properties properties){
if (getElement_AddressTypeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "AddressTypeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddressTypeButton(driver, properties)==null) return null;
}
AddressTypeButton.isDisplayed();
return AddressTypeButton;
}

public WebElement verifyEnabled_AddressTypeButton(Properties properties) throws Exception {
try{
AddressTypeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddressTypeButton.isEnabled()) {
throw new Exception("AddressTypeButton is not Enabled");
}
return AddressTypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressTypeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "AddressTypeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HomeLabel(Properties properties){
HomeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HomeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HomeLabel).click(HomeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HomeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HomeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HomeLabel(){
return HomeLabel.getText();
}

public void assertText_HomeLabel(String expectedValue){
Assert.assertEquals(expectedValue, HomeLabel.getText());
}

public boolean verifyText_HomeLabel(String expectedValue){
if(HomeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HomeLabel(String attributeName, String expectedValue){
if(HomeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HomeLabel(WebDriver driver, Properties properties){
if (getElement_HomeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "HomeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HomeLabel(driver, properties)==null) return null;
}
HomeLabel.isDisplayed();
return HomeLabel;
}

public WebElement verifyEnabled_HomeLabel(Properties properties) throws Exception {
try{
HomeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HomeLabel.isEnabled()) {
throw new Exception("HomeLabel is not Enabled");
}
return HomeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HomeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "HomeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HomeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HomeLabel).perform();
HomeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_StreetNoTextBox(String expectedValue, long millis) throws Exception {
StreetNoTextBox.clear();
if(expectedValue.trim().length()>0){
StreetNoTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetNoTextBox(Properties properties){
StreetNoTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetNoTextBox(Properties properties){
StreetNoTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StreetNoTextBox(){
return StreetNoTextBox.getAttribute("value");
}

public void assertText_StreetNoTextBox(String expectedValue){
Assert.assertEquals(expectedValue, StreetNoTextBox.getText());
}

public boolean verifyText_StreetNoTextBox(String expectedValue){
if(StreetNoTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StreetNoTextBox(String attributeName, String expectedValue){
if(StreetNoTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetNoTextBox(WebDriver driver, Properties properties){
if (getElement_StreetNoTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "StreetNoTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetNoTextBox(driver, properties)==null) return null;
}
StreetNoTextBox.isDisplayed();
return StreetNoTextBox;
}

public WebElement verifyEnabled_StreetNoTextBox(Properties properties) throws Exception {
try{
StreetNoTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetNoTextBox.isEnabled()) {
throw new Exception("StreetNoTextBox is not Enabled");
}
return StreetNoTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetNoTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "StreetNoTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetNoTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StreetNoTextBox).perform();
StreetNoTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_StreetNameTextBox(String expectedValue, long millis) throws Exception {
StreetNameTextBox.clear();
if(expectedValue.trim().length()>0){
StreetNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetNameTextBox(Properties properties){
StreetNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetNameTextBox(Properties properties){
StreetNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StreetNameTextBox(){
return StreetNameTextBox.getAttribute("value");
}

public void assertText_StreetNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, StreetNameTextBox.getText());
}

public boolean verifyText_StreetNameTextBox(String expectedValue){
if(StreetNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StreetNameTextBox(String attributeName, String expectedValue){
if(StreetNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetNameTextBox(WebDriver driver, Properties properties){
if (getElement_StreetNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "StreetNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetNameTextBox(driver, properties)==null) return null;
}
StreetNameTextBox.isDisplayed();
return StreetNameTextBox;
}

public WebElement verifyEnabled_StreetNameTextBox(Properties properties) throws Exception {
try{
StreetNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetNameTextBox.isEnabled()) {
throw new Exception("StreetNameTextBox is not Enabled");
}
return StreetNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "StreetNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StreetNameTextBox).perform();
StreetNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_StreetTypeDropDown(String attributeName, String expectedValue){
if(StreetTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetTypeDropDown(WebDriver driver, Properties properties){
if (getElement_StreetTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "StreetTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetTypeDropDown(driver, properties)==null) return null;
}
StreetTypeDropDown.isDisplayed();
return StreetTypeDropDown;
}

public WebElement verifyEnabled_StreetTypeDropDown(Properties properties) throws Exception {
try{
StreetTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetTypeDropDown.isEnabled()) {
throw new Exception("StreetTypeDropDown is not Enabled");
}
return StreetTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "StreetTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_StreetTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (StreetTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_StreetTypeDropDown(String inputdata, Properties properties){
new Select (StreetTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_StreetTypeDropDown(){
return new Select (StreetTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_StreetTypeDropDown(){
return new Select (StreetTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_StreetTypeButton(Properties properties){
StreetTypeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetTypeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StreetTypeButton).click(StreetTypeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetTypeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StreetTypeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_StreetTypeButton(String attributeName, String expectedValue){
if(StreetTypeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetTypeButton(WebDriver driver, Properties properties){
if (getElement_StreetTypeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "StreetTypeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetTypeButton(driver, properties)==null) return null;
}
StreetTypeButton.isDisplayed();
return StreetTypeButton;
}

public WebElement verifyEnabled_StreetTypeButton(Properties properties) throws Exception {
try{
StreetTypeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetTypeButton.isEnabled()) {
throw new Exception("StreetTypeButton is not Enabled");
}
return StreetTypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetTypeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "StreetTypeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AvenueLabel(Properties properties){
AvenueLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AvenueLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AvenueLabel).click(AvenueLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AvenueLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AvenueLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AvenueLabel(){
return AvenueLabel.getText();
}

public void assertText_AvenueLabel(String expectedValue){
Assert.assertEquals(expectedValue, AvenueLabel.getText());
}

public boolean verifyText_AvenueLabel(String expectedValue){
if(AvenueLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AvenueLabel(String attributeName, String expectedValue){
if(AvenueLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AvenueLabel(WebDriver driver, Properties properties){
if (getElement_AvenueLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "AvenueLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AvenueLabel(driver, properties)==null) return null;
}
AvenueLabel.isDisplayed();
return AvenueLabel;
}

public WebElement verifyEnabled_AvenueLabel(Properties properties) throws Exception {
try{
AvenueLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AvenueLabel.isEnabled()) {
throw new Exception("AvenueLabel is not Enabled");
}
return AvenueLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AvenueLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "AvenueLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AvenueLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AvenueLabel).perform();
AvenueLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProvinceButton(Properties properties){
ProvinceButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProvinceButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProvinceButton).click(ProvinceButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProvinceButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProvinceButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProvinceButton(String attributeName, String expectedValue){
if(ProvinceButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProvinceButton(WebDriver driver, Properties properties){
if (getElement_ProvinceButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "ProvinceButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProvinceButton(driver, properties)==null) return null;
}
ProvinceButton.isDisplayed();
return ProvinceButton;
}

public WebElement verifyEnabled_ProvinceButton(Properties properties) throws Exception {
try{
ProvinceButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProvinceButton.isEnabled()) {
throw new Exception("ProvinceButton is not Enabled");
}
return ProvinceButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProvinceButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "ProvinceButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProvinceLabel(Properties properties){
ProvinceLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProvinceLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProvinceLabel).click(ProvinceLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProvinceLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProvinceLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProvinceLabel(){
return ProvinceLabel.getText();
}

public void assertText_ProvinceLabel(String expectedValue){
Assert.assertEquals(expectedValue, ProvinceLabel.getText());
}

public boolean verifyText_ProvinceLabel(String expectedValue){
if(ProvinceLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProvinceLabel(String attributeName, String expectedValue){
if(ProvinceLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProvinceLabel(WebDriver driver, Properties properties){
if (getElement_ProvinceLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "ProvinceLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProvinceLabel(driver, properties)==null) return null;
}
ProvinceLabel.isDisplayed();
return ProvinceLabel;
}

public WebElement verifyEnabled_ProvinceLabel(Properties properties) throws Exception {
try{
ProvinceLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProvinceLabel.isEnabled()) {
throw new Exception("ProvinceLabel is not Enabled");
}
return ProvinceLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProvinceLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "ProvinceLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProvinceLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProvinceLabel).perform();
ProvinceLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CityTextBox(String expectedValue, long millis) throws Exception {
CityTextBox.clear();
if(expectedValue.trim().length()>0){
CityTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CityTextBox(Properties properties){
CityTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CityTextBox(Properties properties){
CityTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CityTextBox(){
return CityTextBox.getAttribute("value");
}

public void assertText_CityTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CityTextBox.getText());
}

public boolean verifyText_CityTextBox(String expectedValue){
if(CityTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CityTextBox(String attributeName, String expectedValue){
if(CityTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CityTextBox(WebDriver driver, Properties properties){
if (getElement_CityTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "CityTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CityTextBox(driver, properties)==null) return null;
}
CityTextBox.isDisplayed();
return CityTextBox;
}

public WebElement verifyEnabled_CityTextBox(Properties properties) throws Exception {
try{
CityTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CityTextBox.isEnabled()) {
throw new Exception("CityTextBox is not Enabled");
}
return CityTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CityTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "CityTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CityTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CityTextBox).perform();
CityTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PostalCodeTextBox(String expectedValue, long millis) throws Exception {
PostalCodeTextBox.clear();
if(expectedValue.trim().length()>0){
PostalCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PostalCodeTextBox(Properties properties){
PostalCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PostalCodeTextBox(Properties properties){
PostalCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PostalCodeTextBox(){
return PostalCodeTextBox.getAttribute("value");
}

public void assertText_PostalCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PostalCodeTextBox.getText());
}

public boolean verifyText_PostalCodeTextBox(String expectedValue){
if(PostalCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PostalCodeTextBox(String attributeName, String expectedValue){
if(PostalCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PostalCodeTextBox(WebDriver driver, Properties properties){
if (getElement_PostalCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "PostalCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PostalCodeTextBox(driver, properties)==null) return null;
}
PostalCodeTextBox.isDisplayed();
return PostalCodeTextBox;
}

public WebElement verifyEnabled_PostalCodeTextBox(Properties properties) throws Exception {
try{
PostalCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PostalCodeTextBox.isEnabled()) {
throw new Exception("PostalCodeTextBox is not Enabled");
}
return PostalCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PostalCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "PostalCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PostalCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PostalCodeTextBox).perform();
PostalCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SchoolTextBox(String expectedValue, long millis) throws Exception {
SchoolTextBox.clear();
if(expectedValue.trim().length()>0){
SchoolTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SchoolTextBox(Properties properties){
SchoolTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SchoolTextBox(Properties properties){
SchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SchoolTextBox(){
return SchoolTextBox.getAttribute("value");
}

public void assertText_SchoolTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SchoolTextBox.getText());
}

public boolean verifyText_SchoolTextBox(String expectedValue){
if(SchoolTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SchoolTextBox(String attributeName, String expectedValue){
if(SchoolTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SchoolTextBox(WebDriver driver, Properties properties){
if (getElement_SchoolTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "SchoolTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SchoolTextBox(driver, properties)==null) return null;
}
SchoolTextBox.isDisplayed();
return SchoolTextBox;
}

public WebElement verifyEnabled_SchoolTextBox(Properties properties) throws Exception {
try{
SchoolTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SchoolTextBox.isEnabled()) {
throw new Exception("SchoolTextBox is not Enabled");
}
return SchoolTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SchoolTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "SchoolTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SchoolTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SchoolTextBox).perform();
SchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SchoolYearDropDown(String attributeName, String expectedValue){
if(SchoolYearDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SchoolYearDropDown(WebDriver driver, Properties properties){
if (getElement_SchoolYearDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "SchoolYearDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SchoolYearDropDown(driver, properties)==null) return null;
}
SchoolYearDropDown.isDisplayed();
return SchoolYearDropDown;
}

public WebElement verifyEnabled_SchoolYearDropDown(Properties properties) throws Exception {
try{
SchoolYearDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SchoolYearDropDown.isEnabled()) {
throw new Exception("SchoolYearDropDown is not Enabled");
}
return SchoolYearDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SchoolYearDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "SchoolYearDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SchoolYearDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (SchoolYearDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_SchoolYearDropDown(String inputdata, Properties properties){
new Select (SchoolYearDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SchoolYearDropDown(){
return new Select (SchoolYearDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SchoolYearDropDown(){
return new Select (SchoolYearDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_GradeDropDown(String attributeName, String expectedValue){
if(GradeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GradeDropDown(WebDriver driver, Properties properties){
if (getElement_GradeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "GradeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GradeDropDown(driver, properties)==null) return null;
}
GradeDropDown.isDisplayed();
return GradeDropDown;
}

public WebElement verifyEnabled_GradeDropDown(Properties properties) throws Exception {
try{
GradeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GradeDropDown.isEnabled()) {
throw new Exception("GradeDropDown is not Enabled");
}
return GradeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GradeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "GradeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GradeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (GradeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_GradeDropDown(String inputdata, Properties properties){
new Select (GradeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_GradeDropDown(){
return new Select (GradeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_GradeDropDown(){
return new Select (GradeDropDown).getFirstSelectedOption().getAttribute("value");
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
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "SaveButton");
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
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClientSavedLabel(Properties properties){
ClientSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSavedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSavedLabel).click(ClientSavedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSavedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientSavedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientSavedLabel(){
return ClientSavedLabel.getText();
}

public void assertText_ClientSavedLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientSavedLabel.getText());
}

public boolean verifyText_ClientSavedLabel(String expectedValue){
if(ClientSavedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientSavedLabel(String attributeName, String expectedValue){
if(ClientSavedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSavedLabel(WebDriver driver, Properties properties){
if (getElement_ClientSavedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "ClientSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientSavedLabel(driver, properties)==null) return null;
}
ClientSavedLabel.isDisplayed();
return ClientSavedLabel;
}

public WebElement verifyEnabled_ClientSavedLabel(Properties properties) throws Exception {
try{
ClientSavedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientSavedLabel.isEnabled()) {
throw new Exception("ClientSavedLabel is not Enabled");
}
return ClientSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSavedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "ClientSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientSavedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSavedLabel).perform();
ClientSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CityLabel(Properties properties){
CityLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CityLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CityLabel).click(CityLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CityLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CityLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CityLabel(){
return CityLabel.getText();
}

public void assertText_CityLabel(String expectedValue){
Assert.assertEquals(expectedValue, CityLabel.getText());
}

public boolean verifyText_CityLabel(String expectedValue){
if(CityLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CityLabel(String attributeName, String expectedValue){
if(CityLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CityLabel(WebDriver driver, Properties properties){
if (getElement_CityLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "CityLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CityLabel(driver, properties)==null) return null;
}
CityLabel.isDisplayed();
return CityLabel;
}

public WebElement verifyEnabled_CityLabel(Properties properties) throws Exception {
try{
CityLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CityLabel.isEnabled()) {
throw new Exception("CityLabel is not Enabled");
}
return CityLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CityLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "CityLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CityLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CityLabel).perform();
CityLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HelpButton(Properties properties){
HelpButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HelpButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HelpButton).click(HelpButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HelpButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HelpButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HelpButton(String attributeName, String expectedValue){
if(HelpButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HelpButton(WebDriver driver, Properties properties){
if (getElement_HelpButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "HelpButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HelpButton(driver, properties)==null) return null;
}
HelpButton.isDisplayed();
return HelpButton;
}

public WebElement verifyEnabled_HelpButton(Properties properties) throws Exception {
try{
HelpButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HelpButton.isEnabled()) {
throw new Exception("HelpButton is not Enabled");
}
return HelpButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HelpButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "HelpButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ContactUsLink(Properties properties){
ContactUsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsLink).click(ContactUsLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContactUsLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ContactUsLink(){
return ContactUsLink.getText();
}

public void assertText_ContactUsLink(String expectedValue){
Assert.assertEquals(expectedValue, ContactUsLink.getText());
}

public boolean verifyText_ContactUsLink(String expectedValue){
if(ContactUsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactUsLink(String attributeName, String expectedValue){
if(ContactUsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactUsLink(WebDriver driver, Properties properties){
if (getElement_ContactUsLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "ContactUsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContactUsLink(driver, properties)==null) return null;
}
ContactUsLink.isDisplayed();
return ContactUsLink;
}

public WebElement verifyEnabled_ContactUsLink(Properties properties) throws Exception {
try{
ContactUsLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContactUsLink.isEnabled()) {
throw new Exception("ContactUsLink is not Enabled");
}
return ContactUsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContactUsLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "ContactUsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactUsLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsLink).perform();
ContactUsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmDuplicateLabel(Properties properties){
ConfirmDuplicateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmDuplicateLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmDuplicateLabel).click(ConfirmDuplicateLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmDuplicateLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConfirmDuplicateLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ConfirmDuplicateLabel(){
return ConfirmDuplicateLabel.getText();
}

public void assertText_ConfirmDuplicateLabel(String expectedValue){
Assert.assertEquals(expectedValue, ConfirmDuplicateLabel.getText());
}

public boolean verifyText_ConfirmDuplicateLabel(String expectedValue){
if(ConfirmDuplicateLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ConfirmDuplicateLabel(String attributeName, String expectedValue){
if(ConfirmDuplicateLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConfirmDuplicateLabel(WebDriver driver, Properties properties){
if (getElement_ConfirmDuplicateLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "ConfirmDuplicateLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ConfirmDuplicateLabel(driver, properties)==null) return null;
}
ConfirmDuplicateLabel.isDisplayed();
return ConfirmDuplicateLabel;
}

public WebElement verifyEnabled_ConfirmDuplicateLabel(Properties properties) throws Exception {
try{
ConfirmDuplicateLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ConfirmDuplicateLabel.isEnabled()) {
throw new Exception("ConfirmDuplicateLabel is not Enabled");
}
return ConfirmDuplicateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConfirmDuplicateLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "ConfirmDuplicateLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ConfirmDuplicateLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmDuplicateLabel).perform();
ConfirmDuplicateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmDuplicateButton(Properties properties){
ConfirmDuplicateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmDuplicateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmDuplicateButton).click(ConfirmDuplicateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmDuplicateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConfirmDuplicateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ConfirmDuplicateButton(String attributeName, String expectedValue){
if(ConfirmDuplicateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConfirmDuplicateButton(WebDriver driver, Properties properties){
if (getElement_ConfirmDuplicateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "ConfirmDuplicateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ConfirmDuplicateButton(driver, properties)==null) return null;
}
ConfirmDuplicateButton.isDisplayed();
return ConfirmDuplicateButton;
}

public WebElement verifyEnabled_ConfirmDuplicateButton(Properties properties) throws Exception {
try{
ConfirmDuplicateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ConfirmDuplicateButton.isEnabled()) {
throw new Exception("ConfirmDuplicateButton is not Enabled");
}
return ConfirmDuplicateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConfirmDuplicateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "ConfirmDuplicateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClientSetInContextLabel(Properties properties){
ClientSetInContextLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSetInContextLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSetInContextLabel).click(ClientSetInContextLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSetInContextLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientSetInContextLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientSetInContextLabel(){
return ClientSetInContextLabel.getText();
}

public void assertText_ClientSetInContextLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientSetInContextLabel.getText());
}

public boolean verifyText_ClientSetInContextLabel(String expectedValue){
if(ClientSetInContextLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientSetInContextLabel(String attributeName, String expectedValue){
if(ClientSetInContextLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSetInContextLabel(WebDriver driver, Properties properties){
if (getElement_ClientSetInContextLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_QuickEntryPage.PAGE, "ClientSetInContextLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientSetInContextLabel(driver, properties)==null) return null;
}
ClientSetInContextLabel.isDisplayed();
return ClientSetInContextLabel;
}

public WebElement verifyEnabled_ClientSetInContextLabel(Properties properties) throws Exception {
try{
ClientSetInContextLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientSetInContextLabel.isEnabled()) {
throw new Exception("ClientSetInContextLabel is not Enabled");
}
return ClientSetInContextLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSetInContextLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_QuickEntryPage.PAGE, "ClientSetInContextLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientSetInContextLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSetInContextLabel).perform();
ClientSetInContextLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "IMM_QuickEntryPage [QuickEntryButton]";
if (verifyPresent_QuickEntryButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [QuickEntryLabel]";
if (verifyPresent_QuickEntryLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [LastNameTextBox]";
if (verifyPresent_LastNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [FirstNameTextBox]";
if (verifyPresent_FirstNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [DOBTextBox]";
if (verifyPresent_DOBTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [GenderDropDown]";
if (verifyPresent_GenderDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [PhoneTextBox]";
if (verifyPresent_PhoneTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [PhoneUsageDropDown]";
if (verifyPresent_PhoneUsageDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [AddressTypeDropDown]";
if (verifyPresent_AddressTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [AddressTypeButton]";
if (verifyPresent_AddressTypeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [HomeLabel]";
if (verifyPresent_HomeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [StreetNoTextBox]";
if (verifyPresent_StreetNoTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [StreetNameTextBox]";
if (verifyPresent_StreetNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [StreetTypeDropDown]";
if (verifyPresent_StreetTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [StreetTypeButton]";
if (verifyPresent_StreetTypeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [AvenueLabel]";
if (verifyPresent_AvenueLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [ProvinceButton]";
if (verifyPresent_ProvinceButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [ProvinceLabel]";
if (verifyPresent_ProvinceLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [CityTextBox]";
if (verifyPresent_CityTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [PostalCodeTextBox]";
if (verifyPresent_PostalCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [SchoolTextBox]";
if (verifyPresent_SchoolTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [SchoolYearDropDown]";
if (verifyPresent_SchoolYearDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [GradeDropDown]";
if (verifyPresent_GradeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [ClientSavedLabel]";
if (verifyPresent_ClientSavedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [CityLabel]";
if (verifyPresent_CityLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [HelpButton]";
if (verifyPresent_HelpButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [ContactUsLink]";
if (verifyPresent_ContactUsLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [ConfirmDuplicateLabel]";
if (verifyPresent_ConfirmDuplicateLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [ConfirmDuplicateButton]";
if (verifyPresent_ConfirmDuplicateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [ClientSetInContextLabel]";
if (verifyPresent_ClientSetInContextLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
