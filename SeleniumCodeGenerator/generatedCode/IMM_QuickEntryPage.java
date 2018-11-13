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

public void click_QuickEntryButton(){
QuickEntryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QuickEntryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QuickEntryButton).click(QuickEntryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QuickEntryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QuickEntryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_QuickEntryButton(String attributeName, String expectedValue){
if(QuickEntryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QuickEntryButton(){
if (getElement_QuickEntryButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "QuickEntryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_QuickEntryButton()==null) return null;
}
QuickEntryButton.isDisplayed();
return QuickEntryButton;
}

public WebElement verifyEnabled_QuickEntryButton() throws Exception {
try{
QuickEntryButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!QuickEntryButton.isEnabled()) {
throw new Exception("QuickEntryButton is not Enabled");
}
return QuickEntryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QuickEntryButton(){
try{
return waitForObject(this.PAGE, "QuickEntryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_QuickEntryLabel(){
QuickEntryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QuickEntryLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QuickEntryLabel).click(QuickEntryLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QuickEntryLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QuickEntryLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_QuickEntryLabel(){
if (getElement_QuickEntryLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "QuickEntryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_QuickEntryLabel()==null) return null;
}
QuickEntryLabel.isDisplayed();
return QuickEntryLabel;
}

public WebElement verifyEnabled_QuickEntryLabel() throws Exception {
try{
QuickEntryLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!QuickEntryLabel.isEnabled()) {
throw new Exception("QuickEntryLabel is not Enabled");
}
return QuickEntryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QuickEntryLabel(){
try{
return waitForObject(this.PAGE, "QuickEntryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QuickEntryLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QuickEntryLabel).perform();
QuickEntryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_LastNameTextBox(String expectedValue, long millis) throws Exception {
LastNameTextBox.clear();
if(expectedValue.trim().length()>0){
LastNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LastNameTextBox(){
LastNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastNameTextBox(){
LastNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_LastNameTextBox(){
if (getElement_LastNameTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "LastNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_LastNameTextBox()==null) return null;
}
LastNameTextBox.isDisplayed();
return LastNameTextBox;
}

public WebElement verifyEnabled_LastNameTextBox() throws Exception {
try{
LastNameTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LastNameTextBox.isEnabled()) {
throw new Exception("LastNameTextBox is not Enabled");
}
return LastNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastNameTextBox(){
try{
return waitForObject(this.PAGE, "LastNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LastNameTextBox).perform();
LastNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_FirstNameTextBox(String expectedValue, long millis) throws Exception {
FirstNameTextBox.clear();
if(expectedValue.trim().length()>0){
FirstNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_FirstNameTextBox(){
FirstNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameTextBox(){
FirstNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_FirstNameTextBox(){
if (getElement_FirstNameTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "FirstNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_FirstNameTextBox()==null) return null;
}
FirstNameTextBox.isDisplayed();
return FirstNameTextBox;
}

public WebElement verifyEnabled_FirstNameTextBox() throws Exception {
try{
FirstNameTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!FirstNameTextBox.isEnabled()) {
throw new Exception("FirstNameTextBox is not Enabled");
}
return FirstNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstNameTextBox(){
try{
return waitForObject(this.PAGE, "FirstNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameTextBox).perform();
FirstNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DOBTextBox(String expectedValue, long millis) throws Exception {
DOBTextBox.clear();
if(expectedValue.trim().length()>0){
DOBTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DOBTextBox(){
DOBTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DOBTextBox(){
DOBTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DOBTextBox(){
if (getElement_DOBTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DOBTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DOBTextBox()==null) return null;
}
DOBTextBox.isDisplayed();
return DOBTextBox;
}

public WebElement verifyEnabled_DOBTextBox() throws Exception {
try{
DOBTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DOBTextBox.isEnabled()) {
throw new Exception("DOBTextBox is not Enabled");
}
return DOBTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DOBTextBox(){
try{
return waitForObject(this.PAGE, "DOBTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DOBTextBox).perform();
DOBTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenderDropDown(String attributeName, String expectedValue){
if(GenderDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenderDropDown(){
if (getElement_GenderDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "GenderDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_GenderDropDown()==null) return null;
}
GenderDropDown.isDisplayed();
return GenderDropDown;
}

public WebElement verifyEnabled_GenderDropDown() throws Exception {
try{
GenderDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!GenderDropDown.isEnabled()) {
throw new Exception("GenderDropDown is not Enabled");
}
return GenderDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenderDropDown(){
try{
return waitForObject(this.PAGE, "GenderDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GenderDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (GenderDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_GenderDropDown(String inputdata){
new Select (GenderDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public  void clear_PhoneTextBox(){
PhoneTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PhoneTextBox(){
PhoneTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PhoneTextBox(){
if (getElement_PhoneTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PhoneTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PhoneTextBox()==null) return null;
}
PhoneTextBox.isDisplayed();
return PhoneTextBox;
}

public WebElement verifyEnabled_PhoneTextBox() throws Exception {
try{
PhoneTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PhoneTextBox.isEnabled()) {
throw new Exception("PhoneTextBox is not Enabled");
}
return PhoneTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PhoneTextBox(){
try{
return waitForObject(this.PAGE, "PhoneTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PhoneTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PhoneTextBox).perform();
PhoneTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PhoneUsageDropDown(String attributeName, String expectedValue){
if(PhoneUsageDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PhoneUsageDropDown(){
if (getElement_PhoneUsageDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PhoneUsageDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PhoneUsageDropDown()==null) return null;
}
PhoneUsageDropDown.isDisplayed();
return PhoneUsageDropDown;
}

public WebElement verifyEnabled_PhoneUsageDropDown() throws Exception {
try{
PhoneUsageDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PhoneUsageDropDown.isEnabled()) {
throw new Exception("PhoneUsageDropDown is not Enabled");
}
return PhoneUsageDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PhoneUsageDropDown(){
try{
return waitForObject(this.PAGE, "PhoneUsageDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PhoneUsageDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (PhoneUsageDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_PhoneUsageDropDown(String inputdata){
new Select (PhoneUsageDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_AddressTypeDropDown(){
if (getElement_AddressTypeDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AddressTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AddressTypeDropDown()==null) return null;
}
AddressTypeDropDown.isDisplayed();
return AddressTypeDropDown;
}

public WebElement verifyEnabled_AddressTypeDropDown() throws Exception {
try{
AddressTypeDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AddressTypeDropDown.isEnabled()) {
throw new Exception("AddressTypeDropDown is not Enabled");
}
return AddressTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressTypeDropDown(){
try{
return waitForObject(this.PAGE, "AddressTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AddressTypeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (AddressTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_AddressTypeDropDown(String inputdata){
new Select (AddressTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_AddressTypeDropDown(){
return new Select (AddressTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_AddressTypeDropDown(){
return new Select (AddressTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_AddressTypeButton(){
AddressTypeButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypeButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddressTypeButton).click(AddressTypeButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypeButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddressTypeButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddressTypeButton(String attributeName, String expectedValue){
if(AddressTypeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTypeButton(){
if (getElement_AddressTypeButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AddressTypeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AddressTypeButton()==null) return null;
}
AddressTypeButton.isDisplayed();
return AddressTypeButton;
}

public WebElement verifyEnabled_AddressTypeButton() throws Exception {
try{
AddressTypeButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AddressTypeButton.isEnabled()) {
throw new Exception("AddressTypeButton is not Enabled");
}
return AddressTypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressTypeButton(){
try{
return waitForObject(this.PAGE, "AddressTypeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HomeLabel(){
HomeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HomeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HomeLabel).click(HomeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HomeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HomeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_HomeLabel(){
if (getElement_HomeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HomeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HomeLabel()==null) return null;
}
HomeLabel.isDisplayed();
return HomeLabel;
}

public WebElement verifyEnabled_HomeLabel() throws Exception {
try{
HomeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HomeLabel.isEnabled()) {
throw new Exception("HomeLabel is not Enabled");
}
return HomeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HomeLabel(){
try{
return waitForObject(this.PAGE, "HomeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HomeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HomeLabel).perform();
HomeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_StreetNoTextBox(String expectedValue, long millis) throws Exception {
StreetNoTextBox.clear();
if(expectedValue.trim().length()>0){
StreetNoTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetNoTextBox(){
StreetNoTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StreetNoTextBox(){
StreetNoTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_StreetNoTextBox(){
if (getElement_StreetNoTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "StreetNoTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_StreetNoTextBox()==null) return null;
}
StreetNoTextBox.isDisplayed();
return StreetNoTextBox;
}

public WebElement verifyEnabled_StreetNoTextBox() throws Exception {
try{
StreetNoTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!StreetNoTextBox.isEnabled()) {
throw new Exception("StreetNoTextBox is not Enabled");
}
return StreetNoTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetNoTextBox(){
try{
return waitForObject(this.PAGE, "StreetNoTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetNoTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StreetNoTextBox).perform();
StreetNoTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_StreetNameTextBox(String expectedValue, long millis) throws Exception {
StreetNameTextBox.clear();
if(expectedValue.trim().length()>0){
StreetNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetNameTextBox(){
StreetNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StreetNameTextBox(){
StreetNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_StreetNameTextBox(){
if (getElement_StreetNameTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "StreetNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_StreetNameTextBox()==null) return null;
}
StreetNameTextBox.isDisplayed();
return StreetNameTextBox;
}

public WebElement verifyEnabled_StreetNameTextBox() throws Exception {
try{
StreetNameTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!StreetNameTextBox.isEnabled()) {
throw new Exception("StreetNameTextBox is not Enabled");
}
return StreetNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetNameTextBox(){
try{
return waitForObject(this.PAGE, "StreetNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StreetNameTextBox).perform();
StreetNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_StreetTypeDropDown(String attributeName, String expectedValue){
if(StreetTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetTypeDropDown(){
if (getElement_StreetTypeDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "StreetTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_StreetTypeDropDown()==null) return null;
}
StreetTypeDropDown.isDisplayed();
return StreetTypeDropDown;
}

public WebElement verifyEnabled_StreetTypeDropDown() throws Exception {
try{
StreetTypeDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!StreetTypeDropDown.isEnabled()) {
throw new Exception("StreetTypeDropDown is not Enabled");
}
return StreetTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetTypeDropDown(){
try{
return waitForObject(this.PAGE, "StreetTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_StreetTypeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (StreetTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_StreetTypeDropDown(String inputdata){
new Select (StreetTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_StreetTypeDropDown(){
return new Select (StreetTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_StreetTypeDropDown(){
return new Select (StreetTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_StreetTypeButton(){
StreetTypeButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StreetTypeButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StreetTypeButton).click(StreetTypeButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StreetTypeButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StreetTypeButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_StreetTypeButton(String attributeName, String expectedValue){
if(StreetTypeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetTypeButton(){
if (getElement_StreetTypeButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "StreetTypeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_StreetTypeButton()==null) return null;
}
StreetTypeButton.isDisplayed();
return StreetTypeButton;
}

public WebElement verifyEnabled_StreetTypeButton() throws Exception {
try{
StreetTypeButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!StreetTypeButton.isEnabled()) {
throw new Exception("StreetTypeButton is not Enabled");
}
return StreetTypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetTypeButton(){
try{
return waitForObject(this.PAGE, "StreetTypeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AvenueLabel(){
AvenueLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AvenueLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AvenueLabel).click(AvenueLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AvenueLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AvenueLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_AvenueLabel(){
if (getElement_AvenueLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AvenueLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AvenueLabel()==null) return null;
}
AvenueLabel.isDisplayed();
return AvenueLabel;
}

public WebElement verifyEnabled_AvenueLabel() throws Exception {
try{
AvenueLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AvenueLabel.isEnabled()) {
throw new Exception("AvenueLabel is not Enabled");
}
return AvenueLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AvenueLabel(){
try{
return waitForObject(this.PAGE, "AvenueLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AvenueLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AvenueLabel).perform();
AvenueLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProvinceButton(){
ProvinceButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProvinceButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProvinceButton).click(ProvinceButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProvinceButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProvinceButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProvinceButton(String attributeName, String expectedValue){
if(ProvinceButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProvinceButton(){
if (getElement_ProvinceButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProvinceButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProvinceButton()==null) return null;
}
ProvinceButton.isDisplayed();
return ProvinceButton;
}

public WebElement verifyEnabled_ProvinceButton() throws Exception {
try{
ProvinceButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProvinceButton.isEnabled()) {
throw new Exception("ProvinceButton is not Enabled");
}
return ProvinceButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProvinceButton(){
try{
return waitForObject(this.PAGE, "ProvinceButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProvinceLabel(){
ProvinceLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProvinceLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProvinceLabel).click(ProvinceLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProvinceLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProvinceLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ProvinceLabel(){
if (getElement_ProvinceLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProvinceLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProvinceLabel()==null) return null;
}
ProvinceLabel.isDisplayed();
return ProvinceLabel;
}

public WebElement verifyEnabled_ProvinceLabel() throws Exception {
try{
ProvinceLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProvinceLabel.isEnabled()) {
throw new Exception("ProvinceLabel is not Enabled");
}
return ProvinceLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProvinceLabel(){
try{
return waitForObject(this.PAGE, "ProvinceLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProvinceLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProvinceLabel).perform();
ProvinceLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_CityTextBox(String expectedValue, long millis) throws Exception {
CityTextBox.clear();
if(expectedValue.trim().length()>0){
CityTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CityTextBox(){
CityTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CityTextBox(){
CityTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_CityTextBox(){
if (getElement_CityTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CityTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CityTextBox()==null) return null;
}
CityTextBox.isDisplayed();
return CityTextBox;
}

public WebElement verifyEnabled_CityTextBox() throws Exception {
try{
CityTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CityTextBox.isEnabled()) {
throw new Exception("CityTextBox is not Enabled");
}
return CityTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CityTextBox(){
try{
return waitForObject(this.PAGE, "CityTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CityTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CityTextBox).perform();
CityTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_PostalCodeTextBox(String expectedValue, long millis) throws Exception {
PostalCodeTextBox.clear();
if(expectedValue.trim().length()>0){
PostalCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PostalCodeTextBox(){
PostalCodeTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PostalCodeTextBox(){
PostalCodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PostalCodeTextBox(){
if (getElement_PostalCodeTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PostalCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PostalCodeTextBox()==null) return null;
}
PostalCodeTextBox.isDisplayed();
return PostalCodeTextBox;
}

public WebElement verifyEnabled_PostalCodeTextBox() throws Exception {
try{
PostalCodeTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PostalCodeTextBox.isEnabled()) {
throw new Exception("PostalCodeTextBox is not Enabled");
}
return PostalCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PostalCodeTextBox(){
try{
return waitForObject(this.PAGE, "PostalCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PostalCodeTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PostalCodeTextBox).perform();
PostalCodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_SchoolTextBox(String expectedValue, long millis) throws Exception {
SchoolTextBox.clear();
if(expectedValue.trim().length()>0){
SchoolTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SchoolTextBox(){
SchoolTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SchoolTextBox(){
SchoolTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SchoolTextBox(){
if (getElement_SchoolTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SchoolTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SchoolTextBox()==null) return null;
}
SchoolTextBox.isDisplayed();
return SchoolTextBox;
}

public WebElement verifyEnabled_SchoolTextBox() throws Exception {
try{
SchoolTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SchoolTextBox.isEnabled()) {
throw new Exception("SchoolTextBox is not Enabled");
}
return SchoolTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SchoolTextBox(){
try{
return waitForObject(this.PAGE, "SchoolTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SchoolTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SchoolTextBox).perform();
SchoolTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SchoolYearDropDown(String attributeName, String expectedValue){
if(SchoolYearDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SchoolYearDropDown(){
if (getElement_SchoolYearDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SchoolYearDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SchoolYearDropDown()==null) return null;
}
SchoolYearDropDown.isDisplayed();
return SchoolYearDropDown;
}

public WebElement verifyEnabled_SchoolYearDropDown() throws Exception {
try{
SchoolYearDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SchoolYearDropDown.isEnabled()) {
throw new Exception("SchoolYearDropDown is not Enabled");
}
return SchoolYearDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SchoolYearDropDown(){
try{
return waitForObject(this.PAGE, "SchoolYearDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SchoolYearDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (SchoolYearDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_SchoolYearDropDown(String inputdata){
new Select (SchoolYearDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_GradeDropDown(){
if (getElement_GradeDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "GradeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_GradeDropDown()==null) return null;
}
GradeDropDown.isDisplayed();
return GradeDropDown;
}

public WebElement verifyEnabled_GradeDropDown() throws Exception {
try{
GradeDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!GradeDropDown.isEnabled()) {
throw new Exception("GradeDropDown is not Enabled");
}
return GradeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GradeDropDown(){
try{
return waitForObject(this.PAGE, "GradeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GradeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (GradeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_GradeDropDown(String inputdata){
new Select (GradeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_GradeDropDown(){
return new Select (GradeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_GradeDropDown(){
return new Select (GradeDropDown).getFirstSelectedOption().getAttribute("value");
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

public void click_ClientSavedLabel(){
ClientSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientSavedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSavedLabel).click(ClientSavedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientSavedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientSavedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ClientSavedLabel(){
if (getElement_ClientSavedLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientSavedLabel()==null) return null;
}
ClientSavedLabel.isDisplayed();
return ClientSavedLabel;
}

public WebElement verifyEnabled_ClientSavedLabel() throws Exception {
try{
ClientSavedLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientSavedLabel.isEnabled()) {
throw new Exception("ClientSavedLabel is not Enabled");
}
return ClientSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSavedLabel(){
try{
return waitForObject(this.PAGE, "ClientSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientSavedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSavedLabel).perform();
ClientSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CityLabel(){
CityLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CityLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CityLabel).click(CityLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CityLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CityLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_CityLabel(){
if (getElement_CityLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CityLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CityLabel()==null) return null;
}
CityLabel.isDisplayed();
return CityLabel;
}

public WebElement verifyEnabled_CityLabel() throws Exception {
try{
CityLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CityLabel.isEnabled()) {
throw new Exception("CityLabel is not Enabled");
}
return CityLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CityLabel(){
try{
return waitForObject(this.PAGE, "CityLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CityLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CityLabel).perform();
CityLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HelpButton(){
HelpButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HelpButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HelpButton).click(HelpButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HelpButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HelpButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HelpButton(String attributeName, String expectedValue){
if(HelpButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HelpButton(){
if (getElement_HelpButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HelpButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HelpButton()==null) return null;
}
HelpButton.isDisplayed();
return HelpButton;
}

public WebElement verifyEnabled_HelpButton() throws Exception {
try{
HelpButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HelpButton.isEnabled()) {
throw new Exception("HelpButton is not Enabled");
}
return HelpButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HelpButton(){
try{
return waitForObject(this.PAGE, "HelpButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ContactUsLink(){
ContactUsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsLink).click(ContactUsLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContactUsLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ContactUsLink(){
if (getElement_ContactUsLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ContactUsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ContactUsLink()==null) return null;
}
ContactUsLink.isDisplayed();
return ContactUsLink;
}

public WebElement verifyEnabled_ContactUsLink() throws Exception {
try{
ContactUsLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ContactUsLink.isEnabled()) {
throw new Exception("ContactUsLink is not Enabled");
}
return ContactUsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContactUsLink(){
try{
return waitForObject(this.PAGE, "ContactUsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactUsLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsLink).perform();
ContactUsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmDuplicateLabel(){
ConfirmDuplicateLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmDuplicateLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmDuplicateLabel).click(ConfirmDuplicateLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmDuplicateLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConfirmDuplicateLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ConfirmDuplicateLabel(){
if (getElement_ConfirmDuplicateLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ConfirmDuplicateLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ConfirmDuplicateLabel()==null) return null;
}
ConfirmDuplicateLabel.isDisplayed();
return ConfirmDuplicateLabel;
}

public WebElement verifyEnabled_ConfirmDuplicateLabel() throws Exception {
try{
ConfirmDuplicateLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ConfirmDuplicateLabel.isEnabled()) {
throw new Exception("ConfirmDuplicateLabel is not Enabled");
}
return ConfirmDuplicateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConfirmDuplicateLabel(){
try{
return waitForObject(this.PAGE, "ConfirmDuplicateLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ConfirmDuplicateLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmDuplicateLabel).perform();
ConfirmDuplicateLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmDuplicateButton(){
ConfirmDuplicateButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmDuplicateButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmDuplicateButton).click(ConfirmDuplicateButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmDuplicateButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConfirmDuplicateButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ConfirmDuplicateButton(String attributeName, String expectedValue){
if(ConfirmDuplicateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConfirmDuplicateButton(){
if (getElement_ConfirmDuplicateButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ConfirmDuplicateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ConfirmDuplicateButton()==null) return null;
}
ConfirmDuplicateButton.isDisplayed();
return ConfirmDuplicateButton;
}

public WebElement verifyEnabled_ConfirmDuplicateButton() throws Exception {
try{
ConfirmDuplicateButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ConfirmDuplicateButton.isEnabled()) {
throw new Exception("ConfirmDuplicateButton is not Enabled");
}
return ConfirmDuplicateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConfirmDuplicateButton(){
try{
return waitForObject(this.PAGE, "ConfirmDuplicateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClientSetInContextLabel(){
ClientSetInContextLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientSetInContextLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSetInContextLabel).click(ClientSetInContextLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientSetInContextLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientSetInContextLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ClientSetInContextLabel(){
if (getElement_ClientSetInContextLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientSetInContextLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientSetInContextLabel()==null) return null;
}
ClientSetInContextLabel.isDisplayed();
return ClientSetInContextLabel;
}

public WebElement verifyEnabled_ClientSetInContextLabel() throws Exception {
try{
ClientSetInContextLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientSetInContextLabel.isEnabled()) {
throw new Exception("ClientSetInContextLabel is not Enabled");
}
return ClientSetInContextLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSetInContextLabel(){
try{
return waitForObject(this.PAGE, "ClientSetInContextLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientSetInContextLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSetInContextLabel).perform();
ClientSetInContextLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "IMM_QuickEntryPage [QuickEntryButton]";
if (verifyPresent_QuickEntryButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [QuickEntryLabel]";
if (verifyPresent_QuickEntryLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [LastNameTextBox]";
if (verifyPresent_LastNameTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [FirstNameTextBox]";
if (verifyPresent_FirstNameTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [DOBTextBox]";
if (verifyPresent_DOBTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [GenderDropDown]";
if (verifyPresent_GenderDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [PhoneTextBox]";
if (verifyPresent_PhoneTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [PhoneUsageDropDown]";
if (verifyPresent_PhoneUsageDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [AddressTypeDropDown]";
if (verifyPresent_AddressTypeDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [AddressTypeButton]";
if (verifyPresent_AddressTypeButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [HomeLabel]";
if (verifyPresent_HomeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [StreetNoTextBox]";
if (verifyPresent_StreetNoTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [StreetNameTextBox]";
if (verifyPresent_StreetNameTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [StreetTypeDropDown]";
if (verifyPresent_StreetTypeDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [StreetTypeButton]";
if (verifyPresent_StreetTypeButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [AvenueLabel]";
if (verifyPresent_AvenueLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [ProvinceButton]";
if (verifyPresent_ProvinceButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [ProvinceLabel]";
if (verifyPresent_ProvinceLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [CityTextBox]";
if (verifyPresent_CityTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [PostalCodeTextBox]";
if (verifyPresent_PostalCodeTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [SchoolTextBox]";
if (verifyPresent_SchoolTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [SchoolYearDropDown]";
if (verifyPresent_SchoolYearDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [GradeDropDown]";
if (verifyPresent_GradeDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [SaveButton]";
if (verifyPresent_SaveButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [ClientSavedLabel]";
if (verifyPresent_ClientSavedLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [CityLabel]";
if (verifyPresent_CityLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [HelpButton]";
if (verifyPresent_HelpButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [ContactUsLink]";
if (verifyPresent_ContactUsLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [ConfirmDuplicateLabel]";
if (verifyPresent_ConfirmDuplicateLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [ConfirmDuplicateButton]";
if (verifyPresent_ConfirmDuplicateButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_QuickEntryPage [ClientSetInContextLabel]";
if (verifyPresent_ClientSetInContextLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
