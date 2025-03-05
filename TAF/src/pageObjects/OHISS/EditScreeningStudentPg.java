package pageObjects.OHISS;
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

public class EditScreeningStudentPg extends  pageObjects.BasePage {

public static final String PAGE = "OHISS.EditScreeningStudentPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_OHISS.json";

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastNameTextBox")
private WebElement LastNameTextBox;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstNameTextBox")
private WebElement FirstNameTextBox;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenderDropDown")
private WebElement GenderDropDown;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DOBTextBox")
private WebElement DOBTextBox;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OHCNTextBox")
private WebElement OHCNTextBox;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OHCNVersionTextBox")
private WebElement OHCNVersionTextBox;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LanguageDropDown")
private WebElement LanguageDropDown;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OriginDropDown")
private WebElement OriginDropDown;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningTypeDropDown")
private WebElement ScreeningTypeDropDown;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NoteTextBox")
private WebElement NoteTextBox;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UnitTextBox")
private WebElement UnitTextBox;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetNumberTextBox")
private WebElement StreetNumberTextBox;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetNameTextBox")
private WebElement StreetNameTextBox;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetTypeDropDown")
private WebElement StreetTypeDropDown;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetDirectionDropDown")
private WebElement StreetDirectionDropDown;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CityTextBox")
private WebElement CityTextBox;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PostalCodeTextBox")
private WebElement PostalCodeTextBox;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HomePhoneTextBox")
private WebElement HomePhoneTextBox;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "WorkPhoneTextBox")
private WebElement WorkPhoneTextBox;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GuardianRelationshipDropDown")
private WebElement GuardianRelationshipDropDown;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SalutationDropDown")
private WebElement SalutationDropDown;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GuardianLastNameTextBox")
private WebElement GuardianLastNameTextBox;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GuardianFirstNameTextBox")
private WebElement GuardianFirstNameTextBox;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityAttendanceHistoryRowWebElement")
private WebElement FacilityAttendanceHistoryRowWebElement;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TransferSchoolButton")
private WebElement TransferSchoolButton;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningResultNoResultsLabel")
private WebElement ScreeningResultNoResultsLabel;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningResultScreeningDateLink")
private WebElement ScreeningResultScreeningDateLink;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddDentalScreeningResultButton")
private WebElement AddDentalScreeningResultButton;

@SearchWith (inPage = EditScreeningStudentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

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
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "LastNameTextBox");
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
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "LastNameTextBox");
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
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "FirstNameTextBox");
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
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "FirstNameTextBox");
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
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "GenderDropDown");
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
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "GenderDropDown");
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
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "DOBTextBox");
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
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "DOBTextBox");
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

public void fill_OHCNTextBox(String expectedValue, long millis) throws Exception {
OHCNTextBox.clear();
if(expectedValue.trim().length()>0){
OHCNTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OHCNTextBox(Properties properties){
OHCNTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OHCNTextBox(Properties properties){
OHCNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OHCNTextBox(){
return OHCNTextBox.getAttribute("value");
}

public void assertText_OHCNTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OHCNTextBox.getText());
}

public boolean verifyText_OHCNTextBox(String expectedValue){
if(OHCNTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OHCNTextBox(String attributeName, String expectedValue){
if(OHCNTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OHCNTextBox(WebDriver driver, Properties properties){
if (getElement_OHCNTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "OHCNTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OHCNTextBox(driver, properties)==null) return null;
}
OHCNTextBox.isDisplayed();
return OHCNTextBox;
}

public WebElement verifyEnabled_OHCNTextBox(Properties properties) throws Exception {
try{
OHCNTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OHCNTextBox.isEnabled()) {
throw new Exception("OHCNTextBox is not Enabled");
}
return OHCNTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OHCNTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "OHCNTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OHCNTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OHCNTextBox).perform();
OHCNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_OHCNVersionTextBox(String expectedValue, long millis) throws Exception {
OHCNVersionTextBox.clear();
if(expectedValue.trim().length()>0){
OHCNVersionTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OHCNVersionTextBox(Properties properties){
OHCNVersionTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OHCNVersionTextBox(Properties properties){
OHCNVersionTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OHCNVersionTextBox(){
return OHCNVersionTextBox.getAttribute("value");
}

public void assertText_OHCNVersionTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OHCNVersionTextBox.getText());
}

public boolean verifyText_OHCNVersionTextBox(String expectedValue){
if(OHCNVersionTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OHCNVersionTextBox(String attributeName, String expectedValue){
if(OHCNVersionTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OHCNVersionTextBox(WebDriver driver, Properties properties){
if (getElement_OHCNVersionTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "OHCNVersionTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OHCNVersionTextBox(driver, properties)==null) return null;
}
OHCNVersionTextBox.isDisplayed();
return OHCNVersionTextBox;
}

public WebElement verifyEnabled_OHCNVersionTextBox(Properties properties) throws Exception {
try{
OHCNVersionTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OHCNVersionTextBox.isEnabled()) {
throw new Exception("OHCNVersionTextBox is not Enabled");
}
return OHCNVersionTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OHCNVersionTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "OHCNVersionTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OHCNVersionTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OHCNVersionTextBox).perform();
OHCNVersionTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LanguageDropDown(String attributeName, String expectedValue){
if(LanguageDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LanguageDropDown(WebDriver driver, Properties properties){
if (getElement_LanguageDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "LanguageDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LanguageDropDown(driver, properties)==null) return null;
}
LanguageDropDown.isDisplayed();
return LanguageDropDown;
}

public WebElement verifyEnabled_LanguageDropDown(Properties properties) throws Exception {
try{
LanguageDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LanguageDropDown.isEnabled()) {
throw new Exception("LanguageDropDown is not Enabled");
}
return LanguageDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LanguageDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "LanguageDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_LanguageDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (LanguageDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_LanguageDropDown(String inputdata, Properties properties){
new Select (LanguageDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_LanguageDropDown(){
return new Select (LanguageDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_LanguageDropDown(){
return new Select (LanguageDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_OriginDropDown(String attributeName, String expectedValue){
if(OriginDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OriginDropDown(WebDriver driver, Properties properties){
if (getElement_OriginDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "OriginDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OriginDropDown(driver, properties)==null) return null;
}
OriginDropDown.isDisplayed();
return OriginDropDown;
}

public WebElement verifyEnabled_OriginDropDown(Properties properties) throws Exception {
try{
OriginDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OriginDropDown.isEnabled()) {
throw new Exception("OriginDropDown is not Enabled");
}
return OriginDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OriginDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "OriginDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OriginDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (OriginDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_OriginDropDown(String inputdata, Properties properties){
new Select (OriginDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_OriginDropDown(){
return new Select (OriginDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_OriginDropDown(){
return new Select (OriginDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_ScreeningTypeDropDown(String attributeName, String expectedValue){
if(ScreeningTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreeningTypeDropDown(WebDriver driver, Properties properties){
if (getElement_ScreeningTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "ScreeningTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScreeningTypeDropDown(driver, properties)==null) return null;
}
ScreeningTypeDropDown.isDisplayed();
return ScreeningTypeDropDown;
}

public WebElement verifyEnabled_ScreeningTypeDropDown(Properties properties) throws Exception {
try{
ScreeningTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScreeningTypeDropDown.isEnabled()) {
throw new Exception("ScreeningTypeDropDown is not Enabled");
}
return ScreeningTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreeningTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "ScreeningTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ScreeningTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ScreeningTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ScreeningTypeDropDown(String inputdata, Properties properties){
new Select (ScreeningTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ScreeningTypeDropDown(){
return new Select (ScreeningTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ScreeningTypeDropDown(){
return new Select (ScreeningTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_NoteTextBox(String expectedValue, long millis) throws Exception {
NoteTextBox.clear();
if(expectedValue.trim().length()>0){
NoteTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_NoteTextBox(Properties properties){
NoteTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoteTextBox(Properties properties){
NoteTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NoteTextBox(){
return NoteTextBox.getAttribute("value");
}

public void assertText_NoteTextBox(String expectedValue){
Assert.assertEquals(expectedValue, NoteTextBox.getText());
}

public boolean verifyText_NoteTextBox(String expectedValue){
if(NoteTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NoteTextBox(String attributeName, String expectedValue){
if(NoteTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NoteTextBox(WebDriver driver, Properties properties){
if (getElement_NoteTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "NoteTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NoteTextBox(driver, properties)==null) return null;
}
NoteTextBox.isDisplayed();
return NoteTextBox;
}

public WebElement verifyEnabled_NoteTextBox(Properties properties) throws Exception {
try{
NoteTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NoteTextBox.isEnabled()) {
throw new Exception("NoteTextBox is not Enabled");
}
return NoteTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NoteTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "NoteTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NoteTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NoteTextBox).perform();
NoteTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_UnitTextBox(String expectedValue, long millis) throws Exception {
UnitTextBox.clear();
if(expectedValue.trim().length()>0){
UnitTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_UnitTextBox(Properties properties){
UnitTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UnitTextBox(Properties properties){
UnitTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_UnitTextBox(){
return UnitTextBox.getAttribute("value");
}

public void assertText_UnitTextBox(String expectedValue){
Assert.assertEquals(expectedValue, UnitTextBox.getText());
}

public boolean verifyText_UnitTextBox(String expectedValue){
if(UnitTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UnitTextBox(String attributeName, String expectedValue){
if(UnitTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UnitTextBox(WebDriver driver, Properties properties){
if (getElement_UnitTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "UnitTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UnitTextBox(driver, properties)==null) return null;
}
UnitTextBox.isDisplayed();
return UnitTextBox;
}

public WebElement verifyEnabled_UnitTextBox(Properties properties) throws Exception {
try{
UnitTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UnitTextBox.isEnabled()) {
throw new Exception("UnitTextBox is not Enabled");
}
return UnitTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UnitTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "UnitTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UnitTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UnitTextBox).perform();
UnitTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_StreetNumberTextBox(String expectedValue, long millis) throws Exception {
StreetNumberTextBox.clear();
if(expectedValue.trim().length()>0){
StreetNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetNumberTextBox(Properties properties){
StreetNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetNumberTextBox(Properties properties){
StreetNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StreetNumberTextBox(){
return StreetNumberTextBox.getAttribute("value");
}

public void assertText_StreetNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, StreetNumberTextBox.getText());
}

public boolean verifyText_StreetNumberTextBox(String expectedValue){
if(StreetNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StreetNumberTextBox(String attributeName, String expectedValue){
if(StreetNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetNumberTextBox(WebDriver driver, Properties properties){
if (getElement_StreetNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "StreetNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetNumberTextBox(driver, properties)==null) return null;
}
StreetNumberTextBox.isDisplayed();
return StreetNumberTextBox;
}

public WebElement verifyEnabled_StreetNumberTextBox(Properties properties) throws Exception {
try{
StreetNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetNumberTextBox.isEnabled()) {
throw new Exception("StreetNumberTextBox is not Enabled");
}
return StreetNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "StreetNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StreetNumberTextBox).perform();
StreetNumberTextBox.click();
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
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "StreetNameTextBox");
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
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "StreetNameTextBox");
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
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "StreetTypeDropDown");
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
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "StreetTypeDropDown");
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

public boolean verifyAttribute_StreetDirectionDropDown(String attributeName, String expectedValue){
if(StreetDirectionDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetDirectionDropDown(WebDriver driver, Properties properties){
if (getElement_StreetDirectionDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "StreetDirectionDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetDirectionDropDown(driver, properties)==null) return null;
}
StreetDirectionDropDown.isDisplayed();
return StreetDirectionDropDown;
}

public WebElement verifyEnabled_StreetDirectionDropDown(Properties properties) throws Exception {
try{
StreetDirectionDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetDirectionDropDown.isEnabled()) {
throw new Exception("StreetDirectionDropDown is not Enabled");
}
return StreetDirectionDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetDirectionDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "StreetDirectionDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_StreetDirectionDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (StreetDirectionDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_StreetDirectionDropDown(String inputdata, Properties properties){
new Select (StreetDirectionDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_StreetDirectionDropDown(){
return new Select (StreetDirectionDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_StreetDirectionDropDown(){
return new Select (StreetDirectionDropDown).getFirstSelectedOption().getAttribute("value");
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
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "CityTextBox");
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
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "CityTextBox");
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
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "PostalCodeTextBox");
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
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "PostalCodeTextBox");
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

public void fill_HomePhoneTextBox(String expectedValue, long millis) throws Exception {
HomePhoneTextBox.clear();
if(expectedValue.trim().length()>0){
HomePhoneTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HomePhoneTextBox(Properties properties){
HomePhoneTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HomePhoneTextBox(Properties properties){
HomePhoneTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HomePhoneTextBox(){
return HomePhoneTextBox.getAttribute("value");
}

public void assertText_HomePhoneTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HomePhoneTextBox.getText());
}

public boolean verifyText_HomePhoneTextBox(String expectedValue){
if(HomePhoneTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HomePhoneTextBox(String attributeName, String expectedValue){
if(HomePhoneTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HomePhoneTextBox(WebDriver driver, Properties properties){
if (getElement_HomePhoneTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "HomePhoneTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HomePhoneTextBox(driver, properties)==null) return null;
}
HomePhoneTextBox.isDisplayed();
return HomePhoneTextBox;
}

public WebElement verifyEnabled_HomePhoneTextBox(Properties properties) throws Exception {
try{
HomePhoneTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HomePhoneTextBox.isEnabled()) {
throw new Exception("HomePhoneTextBox is not Enabled");
}
return HomePhoneTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HomePhoneTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "HomePhoneTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HomePhoneTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HomePhoneTextBox).perform();
HomePhoneTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_WorkPhoneTextBox(String expectedValue, long millis) throws Exception {
WorkPhoneTextBox.clear();
if(expectedValue.trim().length()>0){
WorkPhoneTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_WorkPhoneTextBox(Properties properties){
WorkPhoneTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WorkPhoneTextBox(Properties properties){
WorkPhoneTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_WorkPhoneTextBox(){
return WorkPhoneTextBox.getAttribute("value");
}

public void assertText_WorkPhoneTextBox(String expectedValue){
Assert.assertEquals(expectedValue, WorkPhoneTextBox.getText());
}

public boolean verifyText_WorkPhoneTextBox(String expectedValue){
if(WorkPhoneTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_WorkPhoneTextBox(String attributeName, String expectedValue){
if(WorkPhoneTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WorkPhoneTextBox(WebDriver driver, Properties properties){
if (getElement_WorkPhoneTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "WorkPhoneTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_WorkPhoneTextBox(driver, properties)==null) return null;
}
WorkPhoneTextBox.isDisplayed();
return WorkPhoneTextBox;
}

public WebElement verifyEnabled_WorkPhoneTextBox(Properties properties) throws Exception {
try{
WorkPhoneTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!WorkPhoneTextBox.isEnabled()) {
throw new Exception("WorkPhoneTextBox is not Enabled");
}
return WorkPhoneTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WorkPhoneTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "WorkPhoneTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_WorkPhoneTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WorkPhoneTextBox).perform();
WorkPhoneTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GuardianRelationshipDropDown(String attributeName, String expectedValue){
if(GuardianRelationshipDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GuardianRelationshipDropDown(WebDriver driver, Properties properties){
if (getElement_GuardianRelationshipDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "GuardianRelationshipDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GuardianRelationshipDropDown(driver, properties)==null) return null;
}
GuardianRelationshipDropDown.isDisplayed();
return GuardianRelationshipDropDown;
}

public WebElement verifyEnabled_GuardianRelationshipDropDown(Properties properties) throws Exception {
try{
GuardianRelationshipDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GuardianRelationshipDropDown.isEnabled()) {
throw new Exception("GuardianRelationshipDropDown is not Enabled");
}
return GuardianRelationshipDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GuardianRelationshipDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "GuardianRelationshipDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GuardianRelationshipDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (GuardianRelationshipDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_GuardianRelationshipDropDown(String inputdata, Properties properties){
new Select (GuardianRelationshipDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_GuardianRelationshipDropDown(){
return new Select (GuardianRelationshipDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_GuardianRelationshipDropDown(){
return new Select (GuardianRelationshipDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_SalutationDropDown(String attributeName, String expectedValue){
if(SalutationDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SalutationDropDown(WebDriver driver, Properties properties){
if (getElement_SalutationDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "SalutationDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SalutationDropDown(driver, properties)==null) return null;
}
SalutationDropDown.isDisplayed();
return SalutationDropDown;
}

public WebElement verifyEnabled_SalutationDropDown(Properties properties) throws Exception {
try{
SalutationDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SalutationDropDown.isEnabled()) {
throw new Exception("SalutationDropDown is not Enabled");
}
return SalutationDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SalutationDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "SalutationDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SalutationDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (SalutationDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_SalutationDropDown(String inputdata, Properties properties){
new Select (SalutationDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SalutationDropDown(){
return new Select (SalutationDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SalutationDropDown(){
return new Select (SalutationDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_GuardianLastNameTextBox(String expectedValue, long millis) throws Exception {
GuardianLastNameTextBox.clear();
if(expectedValue.trim().length()>0){
GuardianLastNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_GuardianLastNameTextBox(Properties properties){
GuardianLastNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GuardianLastNameTextBox(Properties properties){
GuardianLastNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_GuardianLastNameTextBox(){
return GuardianLastNameTextBox.getAttribute("value");
}

public void assertText_GuardianLastNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, GuardianLastNameTextBox.getText());
}

public boolean verifyText_GuardianLastNameTextBox(String expectedValue){
if(GuardianLastNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GuardianLastNameTextBox(String attributeName, String expectedValue){
if(GuardianLastNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GuardianLastNameTextBox(WebDriver driver, Properties properties){
if (getElement_GuardianLastNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "GuardianLastNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GuardianLastNameTextBox(driver, properties)==null) return null;
}
GuardianLastNameTextBox.isDisplayed();
return GuardianLastNameTextBox;
}

public WebElement verifyEnabled_GuardianLastNameTextBox(Properties properties) throws Exception {
try{
GuardianLastNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GuardianLastNameTextBox.isEnabled()) {
throw new Exception("GuardianLastNameTextBox is not Enabled");
}
return GuardianLastNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GuardianLastNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "GuardianLastNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GuardianLastNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GuardianLastNameTextBox).perform();
GuardianLastNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_GuardianFirstNameTextBox(String expectedValue, long millis) throws Exception {
GuardianFirstNameTextBox.clear();
if(expectedValue.trim().length()>0){
GuardianFirstNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_GuardianFirstNameTextBox(Properties properties){
GuardianFirstNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GuardianFirstNameTextBox(Properties properties){
GuardianFirstNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_GuardianFirstNameTextBox(){
return GuardianFirstNameTextBox.getAttribute("value");
}

public void assertText_GuardianFirstNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, GuardianFirstNameTextBox.getText());
}

public boolean verifyText_GuardianFirstNameTextBox(String expectedValue){
if(GuardianFirstNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GuardianFirstNameTextBox(String attributeName, String expectedValue){
if(GuardianFirstNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GuardianFirstNameTextBox(WebDriver driver, Properties properties){
if (getElement_GuardianFirstNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "GuardianFirstNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GuardianFirstNameTextBox(driver, properties)==null) return null;
}
GuardianFirstNameTextBox.isDisplayed();
return GuardianFirstNameTextBox;
}

public WebElement verifyEnabled_GuardianFirstNameTextBox(Properties properties) throws Exception {
try{
GuardianFirstNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GuardianFirstNameTextBox.isEnabled()) {
throw new Exception("GuardianFirstNameTextBox is not Enabled");
}
return GuardianFirstNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GuardianFirstNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "GuardianFirstNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GuardianFirstNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GuardianFirstNameTextBox).perform();
GuardianFirstNameTextBox.click();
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
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "SaveButton");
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
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FacilityAttendanceHistoryRowWebElement(Properties properties){
FacilityAttendanceHistoryRowWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FacilityAttendanceHistoryRowWebElement(){
return FacilityAttendanceHistoryRowWebElement.getText();
}

public void assertText_FacilityAttendanceHistoryRowWebElement(String expectedValue){
Assert.assertEquals(expectedValue, FacilityAttendanceHistoryRowWebElement.getText());
}

public boolean verifyText_FacilityAttendanceHistoryRowWebElement(String expectedValue){
if(FacilityAttendanceHistoryRowWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FacilityAttendanceHistoryRowWebElement(String attributeName, String expectedValue){
if(FacilityAttendanceHistoryRowWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FacilityAttendanceHistoryRowWebElement(WebDriver driver, Properties properties){
if (getElement_FacilityAttendanceHistoryRowWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "FacilityAttendanceHistoryRowWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FacilityAttendanceHistoryRowWebElement(driver, properties)==null) return null;
}
FacilityAttendanceHistoryRowWebElement.isDisplayed();
return FacilityAttendanceHistoryRowWebElement;
}

public WebElement verifyEnabled_FacilityAttendanceHistoryRowWebElement(Properties properties) throws Exception {
try{
FacilityAttendanceHistoryRowWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FacilityAttendanceHistoryRowWebElement.isEnabled()) {
throw new Exception("FacilityAttendanceHistoryRowWebElement is not Enabled");
}
return FacilityAttendanceHistoryRowWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FacilityAttendanceHistoryRowWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "FacilityAttendanceHistoryRowWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_TransferSchoolButton(Properties properties){
TransferSchoolButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TransferSchoolButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TransferSchoolButton).click(TransferSchoolButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TransferSchoolButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TransferSchoolButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_TransferSchoolButton(String attributeName, String expectedValue){
if(TransferSchoolButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TransferSchoolButton(WebDriver driver, Properties properties){
if (getElement_TransferSchoolButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "TransferSchoolButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TransferSchoolButton(driver, properties)==null) return null;
}
TransferSchoolButton.isDisplayed();
return TransferSchoolButton;
}

public WebElement verifyEnabled_TransferSchoolButton(Properties properties) throws Exception {
try{
TransferSchoolButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TransferSchoolButton.isEnabled()) {
throw new Exception("TransferSchoolButton is not Enabled");
}
return TransferSchoolButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TransferSchoolButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "TransferSchoolButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ScreeningResultNoResultsLabel(Properties properties){
ScreeningResultNoResultsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningResultNoResultsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningResultNoResultsLabel).click(ScreeningResultNoResultsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningResultNoResultsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScreeningResultNoResultsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ScreeningResultNoResultsLabel(){
return ScreeningResultNoResultsLabel.getText();
}

public void assertText_ScreeningResultNoResultsLabel(String expectedValue){
Assert.assertEquals(expectedValue, ScreeningResultNoResultsLabel.getText());
}

public boolean verifyText_ScreeningResultNoResultsLabel(String expectedValue){
if(ScreeningResultNoResultsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ScreeningResultNoResultsLabel(String attributeName, String expectedValue){
if(ScreeningResultNoResultsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreeningResultNoResultsLabel(WebDriver driver, Properties properties){
if (getElement_ScreeningResultNoResultsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "ScreeningResultNoResultsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScreeningResultNoResultsLabel(driver, properties)==null) return null;
}
ScreeningResultNoResultsLabel.isDisplayed();
return ScreeningResultNoResultsLabel;
}

public WebElement verifyEnabled_ScreeningResultNoResultsLabel(Properties properties) throws Exception {
try{
ScreeningResultNoResultsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScreeningResultNoResultsLabel.isEnabled()) {
throw new Exception("ScreeningResultNoResultsLabel is not Enabled");
}
return ScreeningResultNoResultsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreeningResultNoResultsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "ScreeningResultNoResultsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ScreeningResultNoResultsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningResultNoResultsLabel).perform();
ScreeningResultNoResultsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningResultScreeningDateLink(Properties properties){
ScreeningResultScreeningDateLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningResultScreeningDateLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningResultScreeningDateLink).click(ScreeningResultScreeningDateLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningResultScreeningDateLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScreeningResultScreeningDateLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ScreeningResultScreeningDateLink(){
return ScreeningResultScreeningDateLink.getText();
}

public void assertText_ScreeningResultScreeningDateLink(String expectedValue){
Assert.assertEquals(expectedValue, ScreeningResultScreeningDateLink.getText());
}

public boolean verifyText_ScreeningResultScreeningDateLink(String expectedValue){
if(ScreeningResultScreeningDateLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ScreeningResultScreeningDateLink(String attributeName, String expectedValue){
if(ScreeningResultScreeningDateLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreeningResultScreeningDateLink(WebDriver driver, Properties properties){
if (getElement_ScreeningResultScreeningDateLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "ScreeningResultScreeningDateLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScreeningResultScreeningDateLink(driver, properties)==null) return null;
}
ScreeningResultScreeningDateLink.isDisplayed();
return ScreeningResultScreeningDateLink;
}

public WebElement verifyEnabled_ScreeningResultScreeningDateLink(Properties properties) throws Exception {
try{
ScreeningResultScreeningDateLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScreeningResultScreeningDateLink.isEnabled()) {
throw new Exception("ScreeningResultScreeningDateLink is not Enabled");
}
return ScreeningResultScreeningDateLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreeningResultScreeningDateLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "ScreeningResultScreeningDateLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ScreeningResultScreeningDateLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningResultScreeningDateLink).perform();
ScreeningResultScreeningDateLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDentalScreeningResultButton(Properties properties){
AddDentalScreeningResultButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDentalScreeningResultButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddDentalScreeningResultButton).click(AddDentalScreeningResultButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDentalScreeningResultButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddDentalScreeningResultButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddDentalScreeningResultButton(String attributeName, String expectedValue){
if(AddDentalScreeningResultButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDentalScreeningResultButton(WebDriver driver, Properties properties){
if (getElement_AddDentalScreeningResultButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "AddDentalScreeningResultButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddDentalScreeningResultButton(driver, properties)==null) return null;
}
AddDentalScreeningResultButton.isDisplayed();
return AddDentalScreeningResultButton;
}

public WebElement verifyEnabled_AddDentalScreeningResultButton(Properties properties) throws Exception {
try{
AddDentalScreeningResultButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddDentalScreeningResultButton.isEnabled()) {
throw new Exception("AddDentalScreeningResultButton is not Enabled");
}
return AddDentalScreeningResultButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDentalScreeningResultButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "AddDentalScreeningResultButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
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
ObjectRepository.updateRepository(EditScreeningStudentPg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, EditScreeningStudentPg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "EditScreeningStudentPg [LastNameTextBox]";
if (verifyPresent_LastNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [FirstNameTextBox]";
if (verifyPresent_FirstNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [GenderDropDown]";
if (verifyPresent_GenderDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [DOBTextBox]";
if (verifyPresent_DOBTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [OHCNTextBox]";
if (verifyPresent_OHCNTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [OHCNVersionTextBox]";
if (verifyPresent_OHCNVersionTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [LanguageDropDown]";
if (verifyPresent_LanguageDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [OriginDropDown]";
if (verifyPresent_OriginDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [ScreeningTypeDropDown]";
if (verifyPresent_ScreeningTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [NoteTextBox]";
if (verifyPresent_NoteTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [UnitTextBox]";
if (verifyPresent_UnitTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [StreetNumberTextBox]";
if (verifyPresent_StreetNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [StreetNameTextBox]";
if (verifyPresent_StreetNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [StreetTypeDropDown]";
if (verifyPresent_StreetTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [StreetDirectionDropDown]";
if (verifyPresent_StreetDirectionDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [CityTextBox]";
if (verifyPresent_CityTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [PostalCodeTextBox]";
if (verifyPresent_PostalCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [HomePhoneTextBox]";
if (verifyPresent_HomePhoneTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [WorkPhoneTextBox]";
if (verifyPresent_WorkPhoneTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [GuardianRelationshipDropDown]";
if (verifyPresent_GuardianRelationshipDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [SalutationDropDown]";
if (verifyPresent_SalutationDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [GuardianLastNameTextBox]";
if (verifyPresent_GuardianLastNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [GuardianFirstNameTextBox]";
if (verifyPresent_GuardianFirstNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [FacilityAttendanceHistoryRowWebElement]";
if (verifyPresent_FacilityAttendanceHistoryRowWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [TransferSchoolButton]";
if (verifyPresent_TransferSchoolButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [AddDentalScreeningResultButton]";
if (verifyPresent_AddDentalScreeningResultButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningStudentPg [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
