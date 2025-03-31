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

public class ScreeningResultDetailsPg extends  pageObjects.BasePage {

public static final String PAGE = "OHISS.ScreeningResultDetailsPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_OHISS.json";

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastNameLabel")
private WebElement LastNameLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstNameLabel")
private WebElement FirstNameLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenderLabel")
private WebElement GenderLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DOBLabel")
private WebElement DOBLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OHCNLabel")
private WebElement OHCNLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OHCNVersionLabel")
private WebElement OHCNVersionLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PanoramaIdLabel")
private WebElement PanoramaIdLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityBoardLabel")
private WebElement FacilityBoardLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityNameLabel")
private WebElement FacilityNameLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClassroomLabel")
private WebElement ClassroomLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningTypeDropDown")
private WebElement ScreeningTypeDropDown;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreenedByLabel")
private WebElement ScreenedByLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningDateLabel")
private WebElement ScreeningDateLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RecipientStatusLabel")
private WebElement RecipientStatusLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClinicalFindingsLabel")
private WebElement ClinicalFindingsLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NCRLabel")
private WebElement NCRLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CUCLabel")
private WebElement CUCLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NonUrgentLabel")
private WebElement NonUrgentLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PATFLabel")
private WebElement PATFLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PFSLabel")
private WebElement PFSLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScalingLabel")
private WebElement ScalingLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DecayNumberLabel")
private WebElement DecayNumberLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MissingNumberLabel")
private WebElement MissingNumberLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FilledNumberLabel")
private WebElement FilledNumberLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GNGLabel")
private WebElement GNGLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FluorosisLabel")
private WebElement FluorosisLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NoteLabel")
private WebElement NoteLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientSearchButton")
private WebElement ClientSearchButton;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditLink")
private WebElement EditLink;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PnfSendDateTextBox")
private WebElement PnfSendDateTextBox;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CaseTypeCUCLabel")
private WebElement CaseTypeCUCLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ActionLabel")
private WebElement ActionLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConvertButton")
private WebElement ConvertButton;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RECIPIENT_BEEN_CONVERTEDLabel")
private WebElement RECIPIENT_BEEN_CONVERTEDLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RESULT_BEEN_CONVERTEDLabel")
private WebElement RESULT_BEEN_CONVERTEDLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientIdLabel")
private WebElement ClientIdLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientPanoramaIdLabel")
private WebElement ClientPanoramaIdLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientLastNameLabel")
private WebElement ClientLastNameLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientFirstNameLabel")
private WebElement ClientFirstNameLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientPreferredNameLabel")
private WebElement ClientPreferredNameLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientGenderLabel")
private WebElement ClientGenderLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientDateOfBirthLabel")
private WebElement ClientDateOfBirthLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientGuardianLastNameLabel")
private WebElement ClientGuardianLastNameLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientGuardianFirstNameLabel")
private WebElement ClientGuardianFirstNameLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientGuardianRelationshipLabel")
private WebElement ClientGuardianRelationshipLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CaseIdLabel")
private WebElement CaseIdLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CaseTypeLabel")
private WebElement CaseTypeLabel;

@SearchWith (inPage = ScreeningResultDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CaseStatusLabel")
private WebElement CaseStatusLabel;

public void click_LastNameLabel(Properties properties){
LastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastNameLabel).click(LastNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LastNameLabel(){
return LastNameLabel.getText();
}

public void assertText_LastNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, LastNameLabel.getText());
}

public boolean verifyText_LastNameLabel(String expectedValue){
if(LastNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LastNameLabel(String attributeName, String expectedValue){
if(LastNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastNameLabel(WebDriver driver, Properties properties){
if (getElement_LastNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "LastNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LastNameLabel(driver, properties)==null) return null;
}
LastNameLabel.isDisplayed();
return LastNameLabel;
}

public WebElement verifyEnabled_LastNameLabel(Properties properties) throws Exception {
try{
LastNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LastNameLabel.isEnabled()) {
throw new Exception("LastNameLabel is not Enabled");
}
return LastNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "LastNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastNameLabel).perform();
LastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameLabel(Properties properties){
FirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameLabel).click(FirstNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FirstNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FirstNameLabel(){
return FirstNameLabel.getText();
}

public void assertText_FirstNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, FirstNameLabel.getText());
}

public boolean verifyText_FirstNameLabel(String expectedValue){
if(FirstNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FirstNameLabel(String attributeName, String expectedValue){
if(FirstNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstNameLabel(WebDriver driver, Properties properties){
if (getElement_FirstNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "FirstNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FirstNameLabel(driver, properties)==null) return null;
}
FirstNameLabel.isDisplayed();
return FirstNameLabel;
}

public WebElement verifyEnabled_FirstNameLabel(Properties properties) throws Exception {
try{
FirstNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FirstNameLabel.isEnabled()) {
throw new Exception("FirstNameLabel is not Enabled");
}
return FirstNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "FirstNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameLabel).perform();
FirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderLabel(Properties properties){
GenderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenderLabel).click(GenderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_GenderLabel(){
return GenderLabel.getText();
}

public void assertText_GenderLabel(String expectedValue){
Assert.assertEquals(expectedValue, GenderLabel.getText());
}

public boolean verifyText_GenderLabel(String expectedValue){
if(GenderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GenderLabel(String attributeName, String expectedValue){
if(GenderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenderLabel(WebDriver driver, Properties properties){
if (getElement_GenderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "GenderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenderLabel(driver, properties)==null) return null;
}
GenderLabel.isDisplayed();
return GenderLabel;
}

public WebElement verifyEnabled_GenderLabel(Properties properties) throws Exception {
try{
GenderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenderLabel.isEnabled()) {
throw new Exception("GenderLabel is not Enabled");
}
return GenderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "GenderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GenderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenderLabel).perform();
GenderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBLabel(Properties properties){
DOBLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DOBLabel).click(DOBLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DOBLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DOBLabel(){
return DOBLabel.getText();
}

public void assertText_DOBLabel(String expectedValue){
Assert.assertEquals(expectedValue, DOBLabel.getText());
}

public boolean verifyText_DOBLabel(String expectedValue){
if(DOBLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DOBLabel(String attributeName, String expectedValue){
if(DOBLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DOBLabel(WebDriver driver, Properties properties){
if (getElement_DOBLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "DOBLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DOBLabel(driver, properties)==null) return null;
}
DOBLabel.isDisplayed();
return DOBLabel;
}

public WebElement verifyEnabled_DOBLabel(Properties properties) throws Exception {
try{
DOBLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DOBLabel.isEnabled()) {
throw new Exception("DOBLabel is not Enabled");
}
return DOBLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DOBLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "DOBLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DOBLabel).perform();
DOBLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OHCNLabel(Properties properties){
OHCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OHCNLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OHCNLabel).click(OHCNLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OHCNLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OHCNLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OHCNLabel(){
return OHCNLabel.getText();
}

public void assertText_OHCNLabel(String expectedValue){
Assert.assertEquals(expectedValue, OHCNLabel.getText());
}

public boolean verifyText_OHCNLabel(String expectedValue){
if(OHCNLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OHCNLabel(String attributeName, String expectedValue){
if(OHCNLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OHCNLabel(WebDriver driver, Properties properties){
if (getElement_OHCNLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "OHCNLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OHCNLabel(driver, properties)==null) return null;
}
OHCNLabel.isDisplayed();
return OHCNLabel;
}

public WebElement verifyEnabled_OHCNLabel(Properties properties) throws Exception {
try{
OHCNLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OHCNLabel.isEnabled()) {
throw new Exception("OHCNLabel is not Enabled");
}
return OHCNLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OHCNLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "OHCNLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OHCNLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OHCNLabel).perform();
OHCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OHCNVersionLabel(Properties properties){
OHCNVersionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OHCNVersionLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OHCNVersionLabel).click(OHCNVersionLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OHCNVersionLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OHCNVersionLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OHCNVersionLabel(){
return OHCNVersionLabel.getText();
}

public void assertText_OHCNVersionLabel(String expectedValue){
Assert.assertEquals(expectedValue, OHCNVersionLabel.getText());
}

public boolean verifyText_OHCNVersionLabel(String expectedValue){
if(OHCNVersionLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OHCNVersionLabel(String attributeName, String expectedValue){
if(OHCNVersionLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OHCNVersionLabel(WebDriver driver, Properties properties){
if (getElement_OHCNVersionLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "OHCNVersionLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OHCNVersionLabel(driver, properties)==null) return null;
}
OHCNVersionLabel.isDisplayed();
return OHCNVersionLabel;
}

public WebElement verifyEnabled_OHCNVersionLabel(Properties properties) throws Exception {
try{
OHCNVersionLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OHCNVersionLabel.isEnabled()) {
throw new Exception("OHCNVersionLabel is not Enabled");
}
return OHCNVersionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OHCNVersionLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "OHCNVersionLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OHCNVersionLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OHCNVersionLabel).perform();
OHCNVersionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaIdLabel(Properties properties){
PanoramaIdLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaIdLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaIdLabel).click(PanoramaIdLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaIdLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaIdLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PanoramaIdLabel(){
return PanoramaIdLabel.getText();
}

public void assertText_PanoramaIdLabel(String expectedValue){
Assert.assertEquals(expectedValue, PanoramaIdLabel.getText());
}

public boolean verifyText_PanoramaIdLabel(String expectedValue){
if(PanoramaIdLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PanoramaIdLabel(String attributeName, String expectedValue){
if(PanoramaIdLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PanoramaIdLabel(WebDriver driver, Properties properties){
if (getElement_PanoramaIdLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "PanoramaIdLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PanoramaIdLabel(driver, properties)==null) return null;
}
PanoramaIdLabel.isDisplayed();
return PanoramaIdLabel;
}

public WebElement verifyEnabled_PanoramaIdLabel(Properties properties) throws Exception {
try{
PanoramaIdLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PanoramaIdLabel.isEnabled()) {
throw new Exception("PanoramaIdLabel is not Enabled");
}
return PanoramaIdLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PanoramaIdLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "PanoramaIdLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PanoramaIdLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaIdLabel).perform();
PanoramaIdLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityBoardLabel(Properties properties){
FacilityBoardLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityBoardLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityBoardLabel).click(FacilityBoardLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityBoardLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FacilityBoardLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FacilityBoardLabel(){
return FacilityBoardLabel.getText();
}

public void assertText_FacilityBoardLabel(String expectedValue){
Assert.assertEquals(expectedValue, FacilityBoardLabel.getText());
}

public boolean verifyText_FacilityBoardLabel(String expectedValue){
if(FacilityBoardLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FacilityBoardLabel(String attributeName, String expectedValue){
if(FacilityBoardLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FacilityBoardLabel(WebDriver driver, Properties properties){
if (getElement_FacilityBoardLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "FacilityBoardLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FacilityBoardLabel(driver, properties)==null) return null;
}
FacilityBoardLabel.isDisplayed();
return FacilityBoardLabel;
}

public WebElement verifyEnabled_FacilityBoardLabel(Properties properties) throws Exception {
try{
FacilityBoardLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FacilityBoardLabel.isEnabled()) {
throw new Exception("FacilityBoardLabel is not Enabled");
}
return FacilityBoardLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FacilityBoardLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "FacilityBoardLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FacilityBoardLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityBoardLabel).perform();
FacilityBoardLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityNameLabel(Properties properties){
FacilityNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityNameLabel).click(FacilityNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FacilityNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FacilityNameLabel(){
return FacilityNameLabel.getText();
}

public void assertText_FacilityNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, FacilityNameLabel.getText());
}

public boolean verifyText_FacilityNameLabel(String expectedValue){
if(FacilityNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FacilityNameLabel(String attributeName, String expectedValue){
if(FacilityNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FacilityNameLabel(WebDriver driver, Properties properties){
if (getElement_FacilityNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "FacilityNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FacilityNameLabel(driver, properties)==null) return null;
}
FacilityNameLabel.isDisplayed();
return FacilityNameLabel;
}

public WebElement verifyEnabled_FacilityNameLabel(Properties properties) throws Exception {
try{
FacilityNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FacilityNameLabel.isEnabled()) {
throw new Exception("FacilityNameLabel is not Enabled");
}
return FacilityNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FacilityNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "FacilityNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FacilityNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityNameLabel).perform();
FacilityNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClassroomLabel(Properties properties){
ClassroomLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClassroomLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClassroomLabel).click(ClassroomLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClassroomLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClassroomLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClassroomLabel(){
return ClassroomLabel.getText();
}

public void assertText_ClassroomLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClassroomLabel.getText());
}

public boolean verifyText_ClassroomLabel(String expectedValue){
if(ClassroomLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClassroomLabel(String attributeName, String expectedValue){
if(ClassroomLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClassroomLabel(WebDriver driver, Properties properties){
if (getElement_ClassroomLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "ClassroomLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClassroomLabel(driver, properties)==null) return null;
}
ClassroomLabel.isDisplayed();
return ClassroomLabel;
}

public WebElement verifyEnabled_ClassroomLabel(Properties properties) throws Exception {
try{
ClassroomLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClassroomLabel.isEnabled()) {
throw new Exception("ClassroomLabel is not Enabled");
}
return ClassroomLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClassroomLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "ClassroomLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClassroomLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClassroomLabel).perform();
ClassroomLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "ScreeningTypeDropDown");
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
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "ScreeningTypeDropDown");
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

public void click_ScreenedByLabel(Properties properties){
ScreenedByLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreenedByLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreenedByLabel).click(ScreenedByLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreenedByLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScreenedByLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ScreenedByLabel(){
return ScreenedByLabel.getText();
}

public void assertText_ScreenedByLabel(String expectedValue){
Assert.assertEquals(expectedValue, ScreenedByLabel.getText());
}

public boolean verifyText_ScreenedByLabel(String expectedValue){
if(ScreenedByLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ScreenedByLabel(String attributeName, String expectedValue){
if(ScreenedByLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreenedByLabel(WebDriver driver, Properties properties){
if (getElement_ScreenedByLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "ScreenedByLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScreenedByLabel(driver, properties)==null) return null;
}
ScreenedByLabel.isDisplayed();
return ScreenedByLabel;
}

public WebElement verifyEnabled_ScreenedByLabel(Properties properties) throws Exception {
try{
ScreenedByLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScreenedByLabel.isEnabled()) {
throw new Exception("ScreenedByLabel is not Enabled");
}
return ScreenedByLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreenedByLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "ScreenedByLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ScreenedByLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreenedByLabel).perform();
ScreenedByLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningDateLabel(Properties properties){
ScreeningDateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningDateLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningDateLabel).click(ScreeningDateLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningDateLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScreeningDateLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ScreeningDateLabel(){
return ScreeningDateLabel.getText();
}

public void assertText_ScreeningDateLabel(String expectedValue){
Assert.assertEquals(expectedValue, ScreeningDateLabel.getText());
}

public boolean verifyText_ScreeningDateLabel(String expectedValue){
if(ScreeningDateLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ScreeningDateLabel(String attributeName, String expectedValue){
if(ScreeningDateLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreeningDateLabel(WebDriver driver, Properties properties){
if (getElement_ScreeningDateLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "ScreeningDateLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScreeningDateLabel(driver, properties)==null) return null;
}
ScreeningDateLabel.isDisplayed();
return ScreeningDateLabel;
}

public WebElement verifyEnabled_ScreeningDateLabel(Properties properties) throws Exception {
try{
ScreeningDateLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScreeningDateLabel.isEnabled()) {
throw new Exception("ScreeningDateLabel is not Enabled");
}
return ScreeningDateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreeningDateLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "ScreeningDateLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ScreeningDateLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningDateLabel).perform();
ScreeningDateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecipientStatusLabel(Properties properties){
RecipientStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecipientStatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RecipientStatusLabel).click(RecipientStatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecipientStatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RecipientStatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RecipientStatusLabel(){
return RecipientStatusLabel.getText();
}

public void assertText_RecipientStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, RecipientStatusLabel.getText());
}

public boolean verifyText_RecipientStatusLabel(String expectedValue){
if(RecipientStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RecipientStatusLabel(String attributeName, String expectedValue){
if(RecipientStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RecipientStatusLabel(WebDriver driver, Properties properties){
if (getElement_RecipientStatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "RecipientStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RecipientStatusLabel(driver, properties)==null) return null;
}
RecipientStatusLabel.isDisplayed();
return RecipientStatusLabel;
}

public WebElement verifyEnabled_RecipientStatusLabel(Properties properties) throws Exception {
try{
RecipientStatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RecipientStatusLabel.isEnabled()) {
throw new Exception("RecipientStatusLabel is not Enabled");
}
return RecipientStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RecipientStatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "RecipientStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RecipientStatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RecipientStatusLabel).perform();
RecipientStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClinicalFindingsLabel(Properties properties){
ClinicalFindingsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClinicalFindingsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClinicalFindingsLabel).click(ClinicalFindingsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClinicalFindingsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClinicalFindingsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClinicalFindingsLabel(){
return ClinicalFindingsLabel.getText();
}

public void assertText_ClinicalFindingsLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClinicalFindingsLabel.getText());
}

public boolean verifyText_ClinicalFindingsLabel(String expectedValue){
if(ClinicalFindingsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClinicalFindingsLabel(String attributeName, String expectedValue){
if(ClinicalFindingsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClinicalFindingsLabel(WebDriver driver, Properties properties){
if (getElement_ClinicalFindingsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "ClinicalFindingsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClinicalFindingsLabel(driver, properties)==null) return null;
}
ClinicalFindingsLabel.isDisplayed();
return ClinicalFindingsLabel;
}

public WebElement verifyEnabled_ClinicalFindingsLabel(Properties properties) throws Exception {
try{
ClinicalFindingsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClinicalFindingsLabel.isEnabled()) {
throw new Exception("ClinicalFindingsLabel is not Enabled");
}
return ClinicalFindingsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClinicalFindingsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "ClinicalFindingsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClinicalFindingsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClinicalFindingsLabel).perform();
ClinicalFindingsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NCRLabel(Properties properties){
NCRLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NCRLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NCRLabel).click(NCRLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NCRLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NCRLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NCRLabel(){
return NCRLabel.getText();
}

public void assertText_NCRLabel(String expectedValue){
Assert.assertEquals(expectedValue, NCRLabel.getText());
}

public boolean verifyText_NCRLabel(String expectedValue){
if(NCRLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NCRLabel(String attributeName, String expectedValue){
if(NCRLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NCRLabel(WebDriver driver, Properties properties){
if (getElement_NCRLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "NCRLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NCRLabel(driver, properties)==null) return null;
}
NCRLabel.isDisplayed();
return NCRLabel;
}

public WebElement verifyEnabled_NCRLabel(Properties properties) throws Exception {
try{
NCRLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NCRLabel.isEnabled()) {
throw new Exception("NCRLabel is not Enabled");
}
return NCRLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NCRLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "NCRLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NCRLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NCRLabel).perform();
NCRLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CUCLabel(Properties properties){
CUCLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CUCLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CUCLabel).click(CUCLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CUCLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CUCLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CUCLabel(){
return CUCLabel.getText();
}

public void assertText_CUCLabel(String expectedValue){
Assert.assertEquals(expectedValue, CUCLabel.getText());
}

public boolean verifyText_CUCLabel(String expectedValue){
if(CUCLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CUCLabel(String attributeName, String expectedValue){
if(CUCLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CUCLabel(WebDriver driver, Properties properties){
if (getElement_CUCLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "CUCLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CUCLabel(driver, properties)==null) return null;
}
CUCLabel.isDisplayed();
return CUCLabel;
}

public WebElement verifyEnabled_CUCLabel(Properties properties) throws Exception {
try{
CUCLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CUCLabel.isEnabled()) {
throw new Exception("CUCLabel is not Enabled");
}
return CUCLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CUCLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "CUCLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CUCLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CUCLabel).perform();
CUCLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NonUrgentLabel(Properties properties){
NonUrgentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NonUrgentLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NonUrgentLabel).click(NonUrgentLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NonUrgentLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NonUrgentLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NonUrgentLabel(){
return NonUrgentLabel.getText();
}

public void assertText_NonUrgentLabel(String expectedValue){
Assert.assertEquals(expectedValue, NonUrgentLabel.getText());
}

public boolean verifyText_NonUrgentLabel(String expectedValue){
if(NonUrgentLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NonUrgentLabel(String attributeName, String expectedValue){
if(NonUrgentLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NonUrgentLabel(WebDriver driver, Properties properties){
if (getElement_NonUrgentLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "NonUrgentLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NonUrgentLabel(driver, properties)==null) return null;
}
NonUrgentLabel.isDisplayed();
return NonUrgentLabel;
}

public WebElement verifyEnabled_NonUrgentLabel(Properties properties) throws Exception {
try{
NonUrgentLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NonUrgentLabel.isEnabled()) {
throw new Exception("NonUrgentLabel is not Enabled");
}
return NonUrgentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NonUrgentLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "NonUrgentLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NonUrgentLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NonUrgentLabel).perform();
NonUrgentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PATFLabel(Properties properties){
PATFLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PATFLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PATFLabel).click(PATFLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PATFLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PATFLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PATFLabel(){
return PATFLabel.getText();
}

public void assertText_PATFLabel(String expectedValue){
Assert.assertEquals(expectedValue, PATFLabel.getText());
}

public boolean verifyText_PATFLabel(String expectedValue){
if(PATFLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PATFLabel(String attributeName, String expectedValue){
if(PATFLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PATFLabel(WebDriver driver, Properties properties){
if (getElement_PATFLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "PATFLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PATFLabel(driver, properties)==null) return null;
}
PATFLabel.isDisplayed();
return PATFLabel;
}

public WebElement verifyEnabled_PATFLabel(Properties properties) throws Exception {
try{
PATFLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PATFLabel.isEnabled()) {
throw new Exception("PATFLabel is not Enabled");
}
return PATFLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PATFLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "PATFLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PATFLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PATFLabel).perform();
PATFLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PFSLabel(Properties properties){
PFSLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PFSLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PFSLabel).click(PFSLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PFSLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PFSLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PFSLabel(){
return PFSLabel.getText();
}

public void assertText_PFSLabel(String expectedValue){
Assert.assertEquals(expectedValue, PFSLabel.getText());
}

public boolean verifyText_PFSLabel(String expectedValue){
if(PFSLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PFSLabel(String attributeName, String expectedValue){
if(PFSLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PFSLabel(WebDriver driver, Properties properties){
if (getElement_PFSLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "PFSLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PFSLabel(driver, properties)==null) return null;
}
PFSLabel.isDisplayed();
return PFSLabel;
}

public WebElement verifyEnabled_PFSLabel(Properties properties) throws Exception {
try{
PFSLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PFSLabel.isEnabled()) {
throw new Exception("PFSLabel is not Enabled");
}
return PFSLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PFSLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "PFSLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PFSLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PFSLabel).perform();
PFSLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScalingLabel(Properties properties){
ScalingLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScalingLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScalingLabel).click(ScalingLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScalingLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScalingLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ScalingLabel(){
return ScalingLabel.getText();
}

public void assertText_ScalingLabel(String expectedValue){
Assert.assertEquals(expectedValue, ScalingLabel.getText());
}

public boolean verifyText_ScalingLabel(String expectedValue){
if(ScalingLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ScalingLabel(String attributeName, String expectedValue){
if(ScalingLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScalingLabel(WebDriver driver, Properties properties){
if (getElement_ScalingLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "ScalingLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScalingLabel(driver, properties)==null) return null;
}
ScalingLabel.isDisplayed();
return ScalingLabel;
}

public WebElement verifyEnabled_ScalingLabel(Properties properties) throws Exception {
try{
ScalingLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScalingLabel.isEnabled()) {
throw new Exception("ScalingLabel is not Enabled");
}
return ScalingLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScalingLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "ScalingLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ScalingLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScalingLabel).perform();
ScalingLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DecayNumberLabel(Properties properties){
DecayNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DecayNumberLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DecayNumberLabel).click(DecayNumberLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DecayNumberLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DecayNumberLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DecayNumberLabel(){
return DecayNumberLabel.getText();
}

public void assertText_DecayNumberLabel(String expectedValue){
Assert.assertEquals(expectedValue, DecayNumberLabel.getText());
}

public boolean verifyText_DecayNumberLabel(String expectedValue){
if(DecayNumberLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DecayNumberLabel(String attributeName, String expectedValue){
if(DecayNumberLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DecayNumberLabel(WebDriver driver, Properties properties){
if (getElement_DecayNumberLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "DecayNumberLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DecayNumberLabel(driver, properties)==null) return null;
}
DecayNumberLabel.isDisplayed();
return DecayNumberLabel;
}

public WebElement verifyEnabled_DecayNumberLabel(Properties properties) throws Exception {
try{
DecayNumberLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DecayNumberLabel.isEnabled()) {
throw new Exception("DecayNumberLabel is not Enabled");
}
return DecayNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DecayNumberLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "DecayNumberLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DecayNumberLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DecayNumberLabel).perform();
DecayNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MissingNumberLabel(Properties properties){
MissingNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MissingNumberLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MissingNumberLabel).click(MissingNumberLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MissingNumberLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MissingNumberLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MissingNumberLabel(){
return MissingNumberLabel.getText();
}

public void assertText_MissingNumberLabel(String expectedValue){
Assert.assertEquals(expectedValue, MissingNumberLabel.getText());
}

public boolean verifyText_MissingNumberLabel(String expectedValue){
if(MissingNumberLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MissingNumberLabel(String attributeName, String expectedValue){
if(MissingNumberLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MissingNumberLabel(WebDriver driver, Properties properties){
if (getElement_MissingNumberLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "MissingNumberLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MissingNumberLabel(driver, properties)==null) return null;
}
MissingNumberLabel.isDisplayed();
return MissingNumberLabel;
}

public WebElement verifyEnabled_MissingNumberLabel(Properties properties) throws Exception {
try{
MissingNumberLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MissingNumberLabel.isEnabled()) {
throw new Exception("MissingNumberLabel is not Enabled");
}
return MissingNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MissingNumberLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "MissingNumberLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MissingNumberLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MissingNumberLabel).perform();
MissingNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FilledNumberLabel(Properties properties){
FilledNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FilledNumberLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FilledNumberLabel).click(FilledNumberLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FilledNumberLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FilledNumberLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FilledNumberLabel(){
return FilledNumberLabel.getText();
}

public void assertText_FilledNumberLabel(String expectedValue){
Assert.assertEquals(expectedValue, FilledNumberLabel.getText());
}

public boolean verifyText_FilledNumberLabel(String expectedValue){
if(FilledNumberLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FilledNumberLabel(String attributeName, String expectedValue){
if(FilledNumberLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FilledNumberLabel(WebDriver driver, Properties properties){
if (getElement_FilledNumberLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "FilledNumberLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FilledNumberLabel(driver, properties)==null) return null;
}
FilledNumberLabel.isDisplayed();
return FilledNumberLabel;
}

public WebElement verifyEnabled_FilledNumberLabel(Properties properties) throws Exception {
try{
FilledNumberLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FilledNumberLabel.isEnabled()) {
throw new Exception("FilledNumberLabel is not Enabled");
}
return FilledNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FilledNumberLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "FilledNumberLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FilledNumberLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FilledNumberLabel).perform();
FilledNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GNGLabel(Properties properties){
GNGLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GNGLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GNGLabel).click(GNGLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GNGLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GNGLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_GNGLabel(){
return GNGLabel.getText();
}

public void assertText_GNGLabel(String expectedValue){
Assert.assertEquals(expectedValue, GNGLabel.getText());
}

public boolean verifyText_GNGLabel(String expectedValue){
if(GNGLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GNGLabel(String attributeName, String expectedValue){
if(GNGLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GNGLabel(WebDriver driver, Properties properties){
if (getElement_GNGLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "GNGLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GNGLabel(driver, properties)==null) return null;
}
GNGLabel.isDisplayed();
return GNGLabel;
}

public WebElement verifyEnabled_GNGLabel(Properties properties) throws Exception {
try{
GNGLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GNGLabel.isEnabled()) {
throw new Exception("GNGLabel is not Enabled");
}
return GNGLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GNGLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "GNGLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GNGLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GNGLabel).perform();
GNGLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FluorosisLabel(Properties properties){
FluorosisLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FluorosisLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FluorosisLabel).click(FluorosisLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FluorosisLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FluorosisLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FluorosisLabel(){
return FluorosisLabel.getText();
}

public void assertText_FluorosisLabel(String expectedValue){
Assert.assertEquals(expectedValue, FluorosisLabel.getText());
}

public boolean verifyText_FluorosisLabel(String expectedValue){
if(FluorosisLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FluorosisLabel(String attributeName, String expectedValue){
if(FluorosisLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FluorosisLabel(WebDriver driver, Properties properties){
if (getElement_FluorosisLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "FluorosisLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FluorosisLabel(driver, properties)==null) return null;
}
FluorosisLabel.isDisplayed();
return FluorosisLabel;
}

public WebElement verifyEnabled_FluorosisLabel(Properties properties) throws Exception {
try{
FluorosisLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FluorosisLabel.isEnabled()) {
throw new Exception("FluorosisLabel is not Enabled");
}
return FluorosisLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FluorosisLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "FluorosisLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FluorosisLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FluorosisLabel).perform();
FluorosisLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoteLabel(Properties properties){
NoteLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoteLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NoteLabel).click(NoteLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoteLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NoteLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NoteLabel(){
return NoteLabel.getText();
}

public void assertText_NoteLabel(String expectedValue){
Assert.assertEquals(expectedValue, NoteLabel.getText());
}

public boolean verifyText_NoteLabel(String expectedValue){
if(NoteLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NoteLabel(String attributeName, String expectedValue){
if(NoteLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NoteLabel(WebDriver driver, Properties properties){
if (getElement_NoteLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "NoteLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NoteLabel(driver, properties)==null) return null;
}
NoteLabel.isDisplayed();
return NoteLabel;
}

public WebElement verifyEnabled_NoteLabel(Properties properties) throws Exception {
try{
NoteLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NoteLabel.isEnabled()) {
throw new Exception("NoteLabel is not Enabled");
}
return NoteLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NoteLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "NoteLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NoteLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NoteLabel).perform();
NoteLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSearchButton(Properties properties){
ClientSearchButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSearchButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSearchButton).click(ClientSearchButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSearchButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientSearchButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClientSearchButton(String attributeName, String expectedValue){
if(ClientSearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSearchButton(WebDriver driver, Properties properties){
if (getElement_ClientSearchButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "ClientSearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientSearchButton(driver, properties)==null) return null;
}
ClientSearchButton.isDisplayed();
return ClientSearchButton;
}

public WebElement verifyEnabled_ClientSearchButton(Properties properties) throws Exception {
try{
ClientSearchButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientSearchButton.isEnabled()) {
throw new Exception("ClientSearchButton is not Enabled");
}
return ClientSearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSearchButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "ClientSearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_EditLink(Properties properties){
EditLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditLink).click(EditLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EditLink(){
return EditLink.getText();
}

public void assertText_EditLink(String expectedValue){
Assert.assertEquals(expectedValue, EditLink.getText());
}

public boolean verifyText_EditLink(String expectedValue){
if(EditLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EditLink(String attributeName, String expectedValue){
if(EditLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditLink(WebDriver driver, Properties properties){
if (getElement_EditLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "EditLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditLink(driver, properties)==null) return null;
}
EditLink.isDisplayed();
return EditLink;
}

public WebElement verifyEnabled_EditLink(Properties properties) throws Exception {
try{
EditLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditLink.isEnabled()) {
throw new Exception("EditLink is not Enabled");
}
return EditLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "EditLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EditLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditLink).perform();
EditLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PnfSendDateTextBox(String expectedValue, long millis) throws Exception {
PnfSendDateTextBox.clear();
if(expectedValue.trim().length()>0){
PnfSendDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PnfSendDateTextBox(Properties properties){
PnfSendDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PnfSendDateTextBox(Properties properties){
PnfSendDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PnfSendDateTextBox(){
return PnfSendDateTextBox.getAttribute("value");
}

public void assertText_PnfSendDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PnfSendDateTextBox.getText());
}

public boolean verifyText_PnfSendDateTextBox(String expectedValue){
if(PnfSendDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PnfSendDateTextBox(String attributeName, String expectedValue){
if(PnfSendDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PnfSendDateTextBox(WebDriver driver, Properties properties){
if (getElement_PnfSendDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "PnfSendDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PnfSendDateTextBox(driver, properties)==null) return null;
}
PnfSendDateTextBox.isDisplayed();
return PnfSendDateTextBox;
}

public WebElement verifyEnabled_PnfSendDateTextBox(Properties properties) throws Exception {
try{
PnfSendDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PnfSendDateTextBox.isEnabled()) {
throw new Exception("PnfSendDateTextBox is not Enabled");
}
return PnfSendDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PnfSendDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "PnfSendDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PnfSendDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PnfSendDateTextBox).perform();
PnfSendDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CaseTypeCUCLabel(Properties properties){
CaseTypeCUCLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CaseTypeCUCLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CaseTypeCUCLabel).click(CaseTypeCUCLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CaseTypeCUCLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CaseTypeCUCLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CaseTypeCUCLabel(){
return CaseTypeCUCLabel.getText();
}

public void assertText_CaseTypeCUCLabel(String expectedValue){
Assert.assertEquals(expectedValue, CaseTypeCUCLabel.getText());
}

public boolean verifyText_CaseTypeCUCLabel(String expectedValue){
if(CaseTypeCUCLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CaseTypeCUCLabel(String attributeName, String expectedValue){
if(CaseTypeCUCLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CaseTypeCUCLabel(WebDriver driver, Properties properties){
if (getElement_CaseTypeCUCLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "CaseTypeCUCLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CaseTypeCUCLabel(driver, properties)==null) return null;
}
CaseTypeCUCLabel.isDisplayed();
return CaseTypeCUCLabel;
}

public WebElement verifyEnabled_CaseTypeCUCLabel(Properties properties) throws Exception {
try{
CaseTypeCUCLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CaseTypeCUCLabel.isEnabled()) {
throw new Exception("CaseTypeCUCLabel is not Enabled");
}
return CaseTypeCUCLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CaseTypeCUCLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "CaseTypeCUCLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CaseTypeCUCLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CaseTypeCUCLabel).perform();
CaseTypeCUCLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ActionLabel(Properties properties){
ActionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ActionLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ActionLabel).click(ActionLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ActionLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ActionLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ActionLabel(){
return ActionLabel.getText();
}

public void assertText_ActionLabel(String expectedValue){
Assert.assertEquals(expectedValue, ActionLabel.getText());
}

public boolean verifyText_ActionLabel(String expectedValue){
if(ActionLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ActionLabel(String attributeName, String expectedValue){
if(ActionLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ActionLabel(WebDriver driver, Properties properties){
if (getElement_ActionLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "ActionLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ActionLabel(driver, properties)==null) return null;
}
ActionLabel.isDisplayed();
return ActionLabel;
}

public WebElement verifyEnabled_ActionLabel(Properties properties) throws Exception {
try{
ActionLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ActionLabel.isEnabled()) {
throw new Exception("ActionLabel is not Enabled");
}
return ActionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ActionLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "ActionLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ActionLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ActionLabel).perform();
ActionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConvertButton(Properties properties){
ConvertButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConvertButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConvertButton).click(ConvertButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConvertButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConvertButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ConvertButton(String attributeName, String expectedValue){
if(ConvertButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConvertButton(WebDriver driver, Properties properties){
if (getElement_ConvertButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "ConvertButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ConvertButton(driver, properties)==null) return null;
}
ConvertButton.isDisplayed();
return ConvertButton;
}

public WebElement verifyEnabled_ConvertButton(Properties properties) throws Exception {
try{
ConvertButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ConvertButton.isEnabled()) {
throw new Exception("ConvertButton is not Enabled");
}
return ConvertButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConvertButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "ConvertButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RECIPIENT_BEEN_CONVERTEDLabel(Properties properties){
RECIPIENT_BEEN_CONVERTEDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RECIPIENT_BEEN_CONVERTEDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RECIPIENT_BEEN_CONVERTEDLabel).click(RECIPIENT_BEEN_CONVERTEDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RECIPIENT_BEEN_CONVERTEDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RECIPIENT_BEEN_CONVERTEDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RECIPIENT_BEEN_CONVERTEDLabel(){
return RECIPIENT_BEEN_CONVERTEDLabel.getText();
}

public void assertText_RECIPIENT_BEEN_CONVERTEDLabel(String expectedValue){
Assert.assertEquals(expectedValue, RECIPIENT_BEEN_CONVERTEDLabel.getText());
}

public boolean verifyText_RECIPIENT_BEEN_CONVERTEDLabel(String expectedValue){
if(RECIPIENT_BEEN_CONVERTEDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RECIPIENT_BEEN_CONVERTEDLabel(String attributeName, String expectedValue){
if(RECIPIENT_BEEN_CONVERTEDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RECIPIENT_BEEN_CONVERTEDLabel(WebDriver driver, Properties properties){
if (getElement_RECIPIENT_BEEN_CONVERTEDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "RECIPIENT_BEEN_CONVERTEDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RECIPIENT_BEEN_CONVERTEDLabel(driver, properties)==null) return null;
}
RECIPIENT_BEEN_CONVERTEDLabel.isDisplayed();
return RECIPIENT_BEEN_CONVERTEDLabel;
}

public WebElement verifyEnabled_RECIPIENT_BEEN_CONVERTEDLabel(Properties properties) throws Exception {
try{
RECIPIENT_BEEN_CONVERTEDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RECIPIENT_BEEN_CONVERTEDLabel.isEnabled()) {
throw new Exception("RECIPIENT_BEEN_CONVERTEDLabel is not Enabled");
}
return RECIPIENT_BEEN_CONVERTEDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RECIPIENT_BEEN_CONVERTEDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "RECIPIENT_BEEN_CONVERTEDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RECIPIENT_BEEN_CONVERTEDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RECIPIENT_BEEN_CONVERTEDLabel).perform();
RECIPIENT_BEEN_CONVERTEDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RESULT_BEEN_CONVERTEDLabel(Properties properties){
RESULT_BEEN_CONVERTEDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RESULT_BEEN_CONVERTEDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RESULT_BEEN_CONVERTEDLabel).click(RESULT_BEEN_CONVERTEDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RESULT_BEEN_CONVERTEDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RESULT_BEEN_CONVERTEDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RESULT_BEEN_CONVERTEDLabel(){
return RESULT_BEEN_CONVERTEDLabel.getText();
}

public void assertText_RESULT_BEEN_CONVERTEDLabel(String expectedValue){
Assert.assertEquals(expectedValue, RESULT_BEEN_CONVERTEDLabel.getText());
}

public boolean verifyText_RESULT_BEEN_CONVERTEDLabel(String expectedValue){
if(RESULT_BEEN_CONVERTEDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RESULT_BEEN_CONVERTEDLabel(String attributeName, String expectedValue){
if(RESULT_BEEN_CONVERTEDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RESULT_BEEN_CONVERTEDLabel(WebDriver driver, Properties properties){
if (getElement_RESULT_BEEN_CONVERTEDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "RESULT_BEEN_CONVERTEDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RESULT_BEEN_CONVERTEDLabel(driver, properties)==null) return null;
}
RESULT_BEEN_CONVERTEDLabel.isDisplayed();
return RESULT_BEEN_CONVERTEDLabel;
}

public WebElement verifyEnabled_RESULT_BEEN_CONVERTEDLabel(Properties properties) throws Exception {
try{
RESULT_BEEN_CONVERTEDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RESULT_BEEN_CONVERTEDLabel.isEnabled()) {
throw new Exception("RESULT_BEEN_CONVERTEDLabel is not Enabled");
}
return RESULT_BEEN_CONVERTEDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RESULT_BEEN_CONVERTEDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "RESULT_BEEN_CONVERTEDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RESULT_BEEN_CONVERTEDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RESULT_BEEN_CONVERTEDLabel).perform();
RESULT_BEEN_CONVERTEDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientIdLabel(Properties properties){
ClientIdLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientIdLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientIdLabel).click(ClientIdLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientIdLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientIdLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientIdLabel(){
return ClientIdLabel.getText();
}

public void assertText_ClientIdLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientIdLabel.getText());
}

public boolean verifyText_ClientIdLabel(String expectedValue){
if(ClientIdLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientIdLabel(String attributeName, String expectedValue){
if(ClientIdLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientIdLabel(WebDriver driver, Properties properties){
if (getElement_ClientIdLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "ClientIdLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientIdLabel(driver, properties)==null) return null;
}
ClientIdLabel.isDisplayed();
return ClientIdLabel;
}

public WebElement verifyEnabled_ClientIdLabel(Properties properties) throws Exception {
try{
ClientIdLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientIdLabel.isEnabled()) {
throw new Exception("ClientIdLabel is not Enabled");
}
return ClientIdLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientIdLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "ClientIdLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientIdLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientIdLabel).perform();
ClientIdLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientPanoramaIdLabel(Properties properties){
ClientPanoramaIdLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientPanoramaIdLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientPanoramaIdLabel).click(ClientPanoramaIdLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientPanoramaIdLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientPanoramaIdLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientPanoramaIdLabel(){
return ClientPanoramaIdLabel.getText();
}

public void assertText_ClientPanoramaIdLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientPanoramaIdLabel.getText());
}

public boolean verifyText_ClientPanoramaIdLabel(String expectedValue){
if(ClientPanoramaIdLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientPanoramaIdLabel(String attributeName, String expectedValue){
if(ClientPanoramaIdLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientPanoramaIdLabel(WebDriver driver, Properties properties){
if (getElement_ClientPanoramaIdLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "ClientPanoramaIdLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientPanoramaIdLabel(driver, properties)==null) return null;
}
ClientPanoramaIdLabel.isDisplayed();
return ClientPanoramaIdLabel;
}

public WebElement verifyEnabled_ClientPanoramaIdLabel(Properties properties) throws Exception {
try{
ClientPanoramaIdLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientPanoramaIdLabel.isEnabled()) {
throw new Exception("ClientPanoramaIdLabel is not Enabled");
}
return ClientPanoramaIdLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientPanoramaIdLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "ClientPanoramaIdLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientPanoramaIdLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientPanoramaIdLabel).perform();
ClientPanoramaIdLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientLastNameLabel(Properties properties){
ClientLastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientLastNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientLastNameLabel).click(ClientLastNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientLastNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientLastNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientLastNameLabel(){
return ClientLastNameLabel.getText();
}

public void assertText_ClientLastNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientLastNameLabel.getText());
}

public boolean verifyText_ClientLastNameLabel(String expectedValue){
if(ClientLastNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientLastNameLabel(String attributeName, String expectedValue){
if(ClientLastNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientLastNameLabel(WebDriver driver, Properties properties){
if (getElement_ClientLastNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "ClientLastNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientLastNameLabel(driver, properties)==null) return null;
}
ClientLastNameLabel.isDisplayed();
return ClientLastNameLabel;
}

public WebElement verifyEnabled_ClientLastNameLabel(Properties properties) throws Exception {
try{
ClientLastNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientLastNameLabel.isEnabled()) {
throw new Exception("ClientLastNameLabel is not Enabled");
}
return ClientLastNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientLastNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "ClientLastNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientLastNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientLastNameLabel).perform();
ClientLastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientFirstNameLabel(Properties properties){
ClientFirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientFirstNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientFirstNameLabel).click(ClientFirstNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientFirstNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientFirstNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientFirstNameLabel(){
return ClientFirstNameLabel.getText();
}

public void assertText_ClientFirstNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientFirstNameLabel.getText());
}

public boolean verifyText_ClientFirstNameLabel(String expectedValue){
if(ClientFirstNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientFirstNameLabel(String attributeName, String expectedValue){
if(ClientFirstNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientFirstNameLabel(WebDriver driver, Properties properties){
if (getElement_ClientFirstNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "ClientFirstNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientFirstNameLabel(driver, properties)==null) return null;
}
ClientFirstNameLabel.isDisplayed();
return ClientFirstNameLabel;
}

public WebElement verifyEnabled_ClientFirstNameLabel(Properties properties) throws Exception {
try{
ClientFirstNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientFirstNameLabel.isEnabled()) {
throw new Exception("ClientFirstNameLabel is not Enabled");
}
return ClientFirstNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientFirstNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "ClientFirstNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientFirstNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientFirstNameLabel).perform();
ClientFirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientPreferredNameLabel(Properties properties){
ClientPreferredNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientPreferredNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientPreferredNameLabel).click(ClientPreferredNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientPreferredNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientPreferredNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientPreferredNameLabel(){
return ClientPreferredNameLabel.getText();
}

public void assertText_ClientPreferredNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientPreferredNameLabel.getText());
}

public boolean verifyText_ClientPreferredNameLabel(String expectedValue){
if(ClientPreferredNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientPreferredNameLabel(String attributeName, String expectedValue){
if(ClientPreferredNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientPreferredNameLabel(WebDriver driver, Properties properties){
if (getElement_ClientPreferredNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "ClientPreferredNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientPreferredNameLabel(driver, properties)==null) return null;
}
ClientPreferredNameLabel.isDisplayed();
return ClientPreferredNameLabel;
}

public WebElement verifyEnabled_ClientPreferredNameLabel(Properties properties) throws Exception {
try{
ClientPreferredNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientPreferredNameLabel.isEnabled()) {
throw new Exception("ClientPreferredNameLabel is not Enabled");
}
return ClientPreferredNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientPreferredNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "ClientPreferredNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientPreferredNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientPreferredNameLabel).perform();
ClientPreferredNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientGenderLabel(Properties properties){
ClientGenderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientGenderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientGenderLabel).click(ClientGenderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientGenderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientGenderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientGenderLabel(){
return ClientGenderLabel.getText();
}

public void assertText_ClientGenderLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientGenderLabel.getText());
}

public boolean verifyText_ClientGenderLabel(String expectedValue){
if(ClientGenderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientGenderLabel(String attributeName, String expectedValue){
if(ClientGenderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientGenderLabel(WebDriver driver, Properties properties){
if (getElement_ClientGenderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "ClientGenderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientGenderLabel(driver, properties)==null) return null;
}
ClientGenderLabel.isDisplayed();
return ClientGenderLabel;
}

public WebElement verifyEnabled_ClientGenderLabel(Properties properties) throws Exception {
try{
ClientGenderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientGenderLabel.isEnabled()) {
throw new Exception("ClientGenderLabel is not Enabled");
}
return ClientGenderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientGenderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "ClientGenderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientGenderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientGenderLabel).perform();
ClientGenderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientDateOfBirthLabel(Properties properties){
ClientDateOfBirthLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientDateOfBirthLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientDateOfBirthLabel).click(ClientDateOfBirthLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientDateOfBirthLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientDateOfBirthLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientDateOfBirthLabel(){
return ClientDateOfBirthLabel.getText();
}

public void assertText_ClientDateOfBirthLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientDateOfBirthLabel.getText());
}

public boolean verifyText_ClientDateOfBirthLabel(String expectedValue){
if(ClientDateOfBirthLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientDateOfBirthLabel(String attributeName, String expectedValue){
if(ClientDateOfBirthLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientDateOfBirthLabel(WebDriver driver, Properties properties){
if (getElement_ClientDateOfBirthLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "ClientDateOfBirthLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientDateOfBirthLabel(driver, properties)==null) return null;
}
ClientDateOfBirthLabel.isDisplayed();
return ClientDateOfBirthLabel;
}

public WebElement verifyEnabled_ClientDateOfBirthLabel(Properties properties) throws Exception {
try{
ClientDateOfBirthLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientDateOfBirthLabel.isEnabled()) {
throw new Exception("ClientDateOfBirthLabel is not Enabled");
}
return ClientDateOfBirthLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientDateOfBirthLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "ClientDateOfBirthLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientDateOfBirthLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientDateOfBirthLabel).perform();
ClientDateOfBirthLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientGuardianLastNameLabel(Properties properties){
ClientGuardianLastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientGuardianLastNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientGuardianLastNameLabel).click(ClientGuardianLastNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientGuardianLastNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientGuardianLastNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientGuardianLastNameLabel(){
return ClientGuardianLastNameLabel.getText();
}

public void assertText_ClientGuardianLastNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientGuardianLastNameLabel.getText());
}

public boolean verifyText_ClientGuardianLastNameLabel(String expectedValue){
if(ClientGuardianLastNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientGuardianLastNameLabel(String attributeName, String expectedValue){
if(ClientGuardianLastNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientGuardianLastNameLabel(WebDriver driver, Properties properties){
if (getElement_ClientGuardianLastNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "ClientGuardianLastNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientGuardianLastNameLabel(driver, properties)==null) return null;
}
ClientGuardianLastNameLabel.isDisplayed();
return ClientGuardianLastNameLabel;
}

public WebElement verifyEnabled_ClientGuardianLastNameLabel(Properties properties) throws Exception {
try{
ClientGuardianLastNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientGuardianLastNameLabel.isEnabled()) {
throw new Exception("ClientGuardianLastNameLabel is not Enabled");
}
return ClientGuardianLastNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientGuardianLastNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "ClientGuardianLastNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientGuardianLastNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientGuardianLastNameLabel).perform();
ClientGuardianLastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientGuardianFirstNameLabel(Properties properties){
ClientGuardianFirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientGuardianFirstNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientGuardianFirstNameLabel).click(ClientGuardianFirstNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientGuardianFirstNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientGuardianFirstNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientGuardianFirstNameLabel(){
return ClientGuardianFirstNameLabel.getText();
}

public void assertText_ClientGuardianFirstNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientGuardianFirstNameLabel.getText());
}

public boolean verifyText_ClientGuardianFirstNameLabel(String expectedValue){
if(ClientGuardianFirstNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientGuardianFirstNameLabel(String attributeName, String expectedValue){
if(ClientGuardianFirstNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientGuardianFirstNameLabel(WebDriver driver, Properties properties){
if (getElement_ClientGuardianFirstNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "ClientGuardianFirstNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientGuardianFirstNameLabel(driver, properties)==null) return null;
}
ClientGuardianFirstNameLabel.isDisplayed();
return ClientGuardianFirstNameLabel;
}

public WebElement verifyEnabled_ClientGuardianFirstNameLabel(Properties properties) throws Exception {
try{
ClientGuardianFirstNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientGuardianFirstNameLabel.isEnabled()) {
throw new Exception("ClientGuardianFirstNameLabel is not Enabled");
}
return ClientGuardianFirstNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientGuardianFirstNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "ClientGuardianFirstNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientGuardianFirstNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientGuardianFirstNameLabel).perform();
ClientGuardianFirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientGuardianRelationshipLabel(Properties properties){
ClientGuardianRelationshipLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientGuardianRelationshipLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientGuardianRelationshipLabel).click(ClientGuardianRelationshipLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientGuardianRelationshipLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientGuardianRelationshipLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientGuardianRelationshipLabel(){
return ClientGuardianRelationshipLabel.getText();
}

public void assertText_ClientGuardianRelationshipLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientGuardianRelationshipLabel.getText());
}

public boolean verifyText_ClientGuardianRelationshipLabel(String expectedValue){
if(ClientGuardianRelationshipLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientGuardianRelationshipLabel(String attributeName, String expectedValue){
if(ClientGuardianRelationshipLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientGuardianRelationshipLabel(WebDriver driver, Properties properties){
if (getElement_ClientGuardianRelationshipLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "ClientGuardianRelationshipLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientGuardianRelationshipLabel(driver, properties)==null) return null;
}
ClientGuardianRelationshipLabel.isDisplayed();
return ClientGuardianRelationshipLabel;
}

public WebElement verifyEnabled_ClientGuardianRelationshipLabel(Properties properties) throws Exception {
try{
ClientGuardianRelationshipLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientGuardianRelationshipLabel.isEnabled()) {
throw new Exception("ClientGuardianRelationshipLabel is not Enabled");
}
return ClientGuardianRelationshipLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientGuardianRelationshipLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "ClientGuardianRelationshipLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientGuardianRelationshipLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientGuardianRelationshipLabel).perform();
ClientGuardianRelationshipLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CaseIdLabel(Properties properties){
CaseIdLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CaseIdLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CaseIdLabel).click(CaseIdLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CaseIdLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CaseIdLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CaseIdLabel(){
return CaseIdLabel.getText();
}

public void assertText_CaseIdLabel(String expectedValue){
Assert.assertEquals(expectedValue, CaseIdLabel.getText());
}

public boolean verifyText_CaseIdLabel(String expectedValue){
if(CaseIdLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CaseIdLabel(String attributeName, String expectedValue){
if(CaseIdLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CaseIdLabel(WebDriver driver, Properties properties){
if (getElement_CaseIdLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "CaseIdLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CaseIdLabel(driver, properties)==null) return null;
}
CaseIdLabel.isDisplayed();
return CaseIdLabel;
}

public WebElement verifyEnabled_CaseIdLabel(Properties properties) throws Exception {
try{
CaseIdLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CaseIdLabel.isEnabled()) {
throw new Exception("CaseIdLabel is not Enabled");
}
return CaseIdLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CaseIdLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "CaseIdLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CaseIdLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CaseIdLabel).perform();
CaseIdLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CaseTypeLabel(Properties properties){
CaseTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CaseTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CaseTypeLabel).click(CaseTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CaseTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CaseTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CaseTypeLabel(){
return CaseTypeLabel.getText();
}

public void assertText_CaseTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, CaseTypeLabel.getText());
}

public boolean verifyText_CaseTypeLabel(String expectedValue){
if(CaseTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CaseTypeLabel(String attributeName, String expectedValue){
if(CaseTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CaseTypeLabel(WebDriver driver, Properties properties){
if (getElement_CaseTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "CaseTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CaseTypeLabel(driver, properties)==null) return null;
}
CaseTypeLabel.isDisplayed();
return CaseTypeLabel;
}

public WebElement verifyEnabled_CaseTypeLabel(Properties properties) throws Exception {
try{
CaseTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CaseTypeLabel.isEnabled()) {
throw new Exception("CaseTypeLabel is not Enabled");
}
return CaseTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CaseTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "CaseTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CaseTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CaseTypeLabel).perform();
CaseTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CaseStatusLabel(Properties properties){
CaseStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CaseStatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CaseStatusLabel).click(CaseStatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CaseStatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CaseStatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CaseStatusLabel(){
return CaseStatusLabel.getText();
}

public void assertText_CaseStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, CaseStatusLabel.getText());
}

public boolean verifyText_CaseStatusLabel(String expectedValue){
if(CaseStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CaseStatusLabel(String attributeName, String expectedValue){
if(CaseStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CaseStatusLabel(WebDriver driver, Properties properties){
if (getElement_CaseStatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningResultDetailsPg.PAGE, "CaseStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CaseStatusLabel(driver, properties)==null) return null;
}
CaseStatusLabel.isDisplayed();
return CaseStatusLabel;
}

public WebElement verifyEnabled_CaseStatusLabel(Properties properties) throws Exception {
try{
CaseStatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CaseStatusLabel.isEnabled()) {
throw new Exception("CaseStatusLabel is not Enabled");
}
return CaseStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CaseStatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningResultDetailsPg.PAGE, "CaseStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CaseStatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CaseStatusLabel).perform();
CaseStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ScreeningResultDetailsPg [LastNameLabel]";
if (verifyPresent_LastNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [FirstNameLabel]";
if (verifyPresent_FirstNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [GenderLabel]";
if (verifyPresent_GenderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [DOBLabel]";
if (verifyPresent_DOBLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [OHCNLabel]";
if (verifyPresent_OHCNLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [OHCNVersionLabel]";
if (verifyPresent_OHCNVersionLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [PanoramaIdLabel]";
if (verifyPresent_PanoramaIdLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [FacilityBoardLabel]";
if (verifyPresent_FacilityBoardLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [FacilityNameLabel]";
if (verifyPresent_FacilityNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [ClassroomLabel]";
if (verifyPresent_ClassroomLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [ScreeningTypeDropDown]";
if (verifyPresent_ScreeningTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [ScreenedByLabel]";
if (verifyPresent_ScreenedByLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [ScreeningDateLabel]";
if (verifyPresent_ScreeningDateLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [RecipientStatusLabel]";
if (verifyPresent_RecipientStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [ClinicalFindingsLabel]";
if (verifyPresent_ClinicalFindingsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [NCRLabel]";
if (verifyPresent_NCRLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [CUCLabel]";
if (verifyPresent_CUCLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [NonUrgentLabel]";
if (verifyPresent_NonUrgentLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [PATFLabel]";
if (verifyPresent_PATFLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [PFSLabel]";
if (verifyPresent_PFSLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [ScalingLabel]";
if (verifyPresent_ScalingLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [DecayNumberLabel]";
if (verifyPresent_DecayNumberLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [MissingNumberLabel]";
if (verifyPresent_MissingNumberLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [FilledNumberLabel]";
if (verifyPresent_FilledNumberLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [GNGLabel]";
if (verifyPresent_GNGLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [FluorosisLabel]";
if (verifyPresent_FluorosisLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [NoteLabel]";
if (verifyPresent_NoteLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningResultDetailsPg [EditLink]";
if (verifyPresent_EditLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
