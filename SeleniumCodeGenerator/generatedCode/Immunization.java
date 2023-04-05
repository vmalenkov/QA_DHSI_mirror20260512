package pageObjects.Covax;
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

public class Immunization extends  pageObjects.BasePage {

public static final String PAGE = "Covax.Immunization";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_Covax.json";

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewImmsButton")
private WebElement NewImmsButton;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewImmunizationLabel")
private WebElement NewImmunizationLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "POSLabel")
private WebElement POSLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NoVELabel")
private WebElement NoVELabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HistoricalLabel")
private WebElement HistoricalLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VETextBox")
private WebElement VETextBox;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VENameLabel")
private WebElement VENameLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NextButton")
private WebElement NextButton;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectVaccineLabel")
private WebElement SelectVaccineLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConsentCheckBox")
private WebElement ConsentCheckBox;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConsentOnBehalfCheckBox")
private WebElement ConsentOnBehalfCheckBox;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreAssessmentCompletedCheckBox")
private WebElement PreAssessmentCompletedCheckBox;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DiluentLabel")
private WebElement DiluentLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectDiluentLabel")
private WebElement SelectDiluentLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SiteLabel")
private WebElement SiteLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LeftDeltoidLabel")
private WebElement LeftDeltoidLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RightDeltoidLabel")
private WebElement RightDeltoidLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LeftArmLabel")
private WebElement LeftArmLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RightArmLabel")
private WebElement RightArmLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DosageAdminLabel")
private WebElement DosageAdminLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DosageAdminOptionLabel")
private WebElement DosageAdminOptionLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateTextBox")
private WebElement DateTextBox;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdminByTextBox")
private WebElement AdminByTextBox;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReasonLabel")
private WebElement ReasonLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgeEligibleLabel")
private WebElement AgeEligibleLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FinishButton")
private WebElement FinishButton;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TotalDALabel")
private WebElement TotalDALabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewImmHistLabel")
private WebElement NewImmHistLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgentTextBox")
private WebElement AgentTextBox;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductTextBox")
private WebElement ProductTextBox;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductLotNameTextBox")
private WebElement ProductLotNameTextBox;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VaccineSearchResultsLabel")
private WebElement VaccineSearchResultsLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstRadioLabel")
private WebElement FirstRadioLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VaccineInfoValidatedCheckBox")
private WebElement VaccineInfoValidatedCheckBox;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SourceLabel")
private WebElement SourceLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SourceClientLabel")
private WebElement SourceClientLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubtypeLabel")
private WebElement SubtypeLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubtypeOtherLabel")
private WebElement SubtypeOtherLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RouteLabel")
private WebElement RouteLabel;
private String defaultvalue_RouteLabel = "";
public String defaultvalue_RouteLabel (){
return defaultvalue_RouteLabel;
}


@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CountryLabel")
private WebElement CountryLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContryOptionLabel")
private WebElement ContryOptionLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProofUploadedCheckBox")
private WebElement ProofUploadedCheckBox;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SuccessfullyRecordedDoseLabel")
private WebElement SuccessfullyRecordedDoseLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateHistoricalTextBox")
private WebElement DateHistoricalTextBox;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ManualProductLabel")
private WebElement ManualProductLabel;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgentManualTextBox")
private WebElement AgentManualTextBox;

@SearchWith (inPage = Immunization.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgentManualOptionLabel")
private WebElement AgentManualOptionLabel;

public void click_NewImmsButton(Properties properties){
NewImmsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewImmsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewImmsButton).click(NewImmsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewImmsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewImmsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NewImmsButton(String attributeName, String expectedValue){
if(NewImmsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewImmsButton(WebDriver driver, Properties properties){
if (getElement_NewImmsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "NewImmsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewImmsButton(driver, properties)==null) return null;
}
NewImmsButton.isDisplayed();
return NewImmsButton;
}

public WebElement verifyEnabled_NewImmsButton(Properties properties) throws Exception {
try{
NewImmsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewImmsButton.isEnabled()) {
throw new Exception("NewImmsButton is not Enabled");
}
return NewImmsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewImmsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "NewImmsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NewImmunizationLabel(Properties properties){
NewImmunizationLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewImmunizationLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewImmunizationLabel).click(NewImmunizationLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewImmunizationLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewImmunizationLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NewImmunizationLabel(){
return NewImmunizationLabel.getText();
}

public void assertText_NewImmunizationLabel(String expectedValue){
Assert.assertEquals(expectedValue, NewImmunizationLabel.getText());
}

public boolean verifyText_NewImmunizationLabel(String expectedValue){
if(NewImmunizationLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NewImmunizationLabel(String attributeName, String expectedValue){
if(NewImmunizationLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewImmunizationLabel(WebDriver driver, Properties properties){
if (getElement_NewImmunizationLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "NewImmunizationLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewImmunizationLabel(driver, properties)==null) return null;
}
NewImmunizationLabel.isDisplayed();
return NewImmunizationLabel;
}

public WebElement verifyEnabled_NewImmunizationLabel(Properties properties) throws Exception {
try{
NewImmunizationLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewImmunizationLabel.isEnabled()) {
throw new Exception("NewImmunizationLabel is not Enabled");
}
return NewImmunizationLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewImmunizationLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "NewImmunizationLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NewImmunizationLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewImmunizationLabel).perform();
NewImmunizationLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_POSLabel(Properties properties){
POSLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_POSLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(POSLabel).click(POSLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_POSLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", POSLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_POSLabel(){
return POSLabel.getText();
}

public void assertText_POSLabel(String expectedValue){
Assert.assertEquals(expectedValue, POSLabel.getText());
}

public boolean verifyText_POSLabel(String expectedValue){
if(POSLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_POSLabel(String attributeName, String expectedValue){
if(POSLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_POSLabel(WebDriver driver, Properties properties){
if (getElement_POSLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "POSLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_POSLabel(driver, properties)==null) return null;
}
POSLabel.isDisplayed();
return POSLabel;
}

public WebElement verifyEnabled_POSLabel(Properties properties) throws Exception {
try{
POSLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!POSLabel.isEnabled()) {
throw new Exception("POSLabel is not Enabled");
}
return POSLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_POSLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "POSLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_POSLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(POSLabel).perform();
POSLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoVELabel(Properties properties){
NoVELabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoVELabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NoVELabel).click(NoVELabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoVELabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NoVELabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NoVELabel(){
return NoVELabel.getText();
}

public void assertText_NoVELabel(String expectedValue){
Assert.assertEquals(expectedValue, NoVELabel.getText());
}

public boolean verifyText_NoVELabel(String expectedValue){
if(NoVELabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NoVELabel(String attributeName, String expectedValue){
if(NoVELabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NoVELabel(WebDriver driver, Properties properties){
if (getElement_NoVELabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "NoVELabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NoVELabel(driver, properties)==null) return null;
}
NoVELabel.isDisplayed();
return NoVELabel;
}

public WebElement verifyEnabled_NoVELabel(Properties properties) throws Exception {
try{
NoVELabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NoVELabel.isEnabled()) {
throw new Exception("NoVELabel is not Enabled");
}
return NoVELabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NoVELabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "NoVELabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NoVELabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NoVELabel).perform();
NoVELabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HistoricalLabel(Properties properties){
HistoricalLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HistoricalLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HistoricalLabel).click(HistoricalLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HistoricalLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HistoricalLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HistoricalLabel(){
return HistoricalLabel.getText();
}

public void assertText_HistoricalLabel(String expectedValue){
Assert.assertEquals(expectedValue, HistoricalLabel.getText());
}

public boolean verifyText_HistoricalLabel(String expectedValue){
if(HistoricalLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HistoricalLabel(String attributeName, String expectedValue){
if(HistoricalLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HistoricalLabel(WebDriver driver, Properties properties){
if (getElement_HistoricalLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "HistoricalLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HistoricalLabel(driver, properties)==null) return null;
}
HistoricalLabel.isDisplayed();
return HistoricalLabel;
}

public WebElement verifyEnabled_HistoricalLabel(Properties properties) throws Exception {
try{
HistoricalLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HistoricalLabel.isEnabled()) {
throw new Exception("HistoricalLabel is not Enabled");
}
return HistoricalLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HistoricalLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "HistoricalLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HistoricalLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HistoricalLabel).perform();
HistoricalLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_VETextBox(String expectedValue, long millis) throws Exception {
VETextBox.clear();
if(expectedValue.trim().length()>0){
VETextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_VETextBox(Properties properties){
VETextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VETextBox(Properties properties){
VETextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VETextBox(){
return VETextBox.getAttribute("value");
}

public void assertText_VETextBox(String expectedValue){
Assert.assertEquals(expectedValue, VETextBox.getText());
}

public boolean verifyText_VETextBox(String expectedValue){
if(VETextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VETextBox(String attributeName, String expectedValue){
if(VETextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VETextBox(WebDriver driver, Properties properties){
if (getElement_VETextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "VETextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VETextBox(driver, properties)==null) return null;
}
VETextBox.isDisplayed();
return VETextBox;
}

public WebElement verifyEnabled_VETextBox(Properties properties) throws Exception {
try{
VETextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VETextBox.isEnabled()) {
throw new Exception("VETextBox is not Enabled");
}
return VETextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VETextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "VETextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VETextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VETextBox).perform();
VETextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VENameLabel(Properties properties){
VENameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VENameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VENameLabel).click(VENameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VENameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", VENameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VENameLabel(){
return VENameLabel.getText();
}

public void assertText_VENameLabel(String expectedValue){
Assert.assertEquals(expectedValue, VENameLabel.getText());
}

public boolean verifyText_VENameLabel(String expectedValue){
if(VENameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VENameLabel(String attributeName, String expectedValue){
if(VENameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VENameLabel(WebDriver driver, Properties properties){
if (getElement_VENameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "VENameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VENameLabel(driver, properties)==null) return null;
}
VENameLabel.isDisplayed();
return VENameLabel;
}

public WebElement verifyEnabled_VENameLabel(Properties properties) throws Exception {
try{
VENameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VENameLabel.isEnabled()) {
throw new Exception("VENameLabel is not Enabled");
}
return VENameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VENameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "VENameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VENameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VENameLabel).perform();
VENameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton(Properties properties){
NextButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NextButton).click(NextButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NextButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NextButton(String attributeName, String expectedValue){
if(NextButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NextButton(WebDriver driver, Properties properties){
if (getElement_NextButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "NextButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NextButton(driver, properties)==null) return null;
}
NextButton.isDisplayed();
return NextButton;
}

public WebElement verifyEnabled_NextButton(Properties properties) throws Exception {
try{
NextButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NextButton.isEnabled()) {
throw new Exception("NextButton is not Enabled");
}
return NextButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NextButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "NextButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SelectVaccineLabel(Properties properties){
SelectVaccineLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectVaccineLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SelectVaccineLabel).click(SelectVaccineLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectVaccineLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SelectVaccineLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SelectVaccineLabel(){
return SelectVaccineLabel.getText();
}

public void assertText_SelectVaccineLabel(String expectedValue){
Assert.assertEquals(expectedValue, SelectVaccineLabel.getText());
}

public boolean verifyText_SelectVaccineLabel(String expectedValue){
if(SelectVaccineLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SelectVaccineLabel(String attributeName, String expectedValue){
if(SelectVaccineLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectVaccineLabel(WebDriver driver, Properties properties){
if (getElement_SelectVaccineLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "SelectVaccineLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectVaccineLabel(driver, properties)==null) return null;
}
SelectVaccineLabel.isDisplayed();
return SelectVaccineLabel;
}

public WebElement verifyEnabled_SelectVaccineLabel(Properties properties) throws Exception {
try{
SelectVaccineLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectVaccineLabel.isEnabled()) {
throw new Exception("SelectVaccineLabel is not Enabled");
}
return SelectVaccineLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectVaccineLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "SelectVaccineLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SelectVaccineLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SelectVaccineLabel).perform();
SelectVaccineLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ConsentCheckBox(String attributeName, String expectedValue){
if(ConsentCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConsentCheckBox(WebDriver driver, Properties properties){
if (getElement_ConsentCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "ConsentCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ConsentCheckBox(driver, properties)==null) return null;
}
ConsentCheckBox.isDisplayed();
return ConsentCheckBox;
}

public WebElement verifyEnabled_ConsentCheckBox(Properties properties) throws Exception {
try{
ConsentCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ConsentCheckBox.isEnabled()) {
throw new Exception("ConsentCheckBox is not Enabled");
}
return ConsentCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConsentCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "ConsentCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ConsentCheckBox(Properties properties){
if(!ConsentCheckBox.isSelected()){
ConsentCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_ConsentCheckBox(Properties properties){
if(ConsentCheckBox.isSelected()){
ConsentCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ConsentCheckBox(){
return ConsentCheckBox.isSelected();
}

public boolean verifyAttribute_ConsentOnBehalfCheckBox(String attributeName, String expectedValue){
if(ConsentOnBehalfCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConsentOnBehalfCheckBox(WebDriver driver, Properties properties){
if (getElement_ConsentOnBehalfCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "ConsentOnBehalfCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ConsentOnBehalfCheckBox(driver, properties)==null) return null;
}
ConsentOnBehalfCheckBox.isDisplayed();
return ConsentOnBehalfCheckBox;
}

public WebElement verifyEnabled_ConsentOnBehalfCheckBox(Properties properties) throws Exception {
try{
ConsentOnBehalfCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ConsentOnBehalfCheckBox.isEnabled()) {
throw new Exception("ConsentOnBehalfCheckBox is not Enabled");
}
return ConsentOnBehalfCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConsentOnBehalfCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "ConsentOnBehalfCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ConsentOnBehalfCheckBox(Properties properties){
if(!ConsentOnBehalfCheckBox.isSelected()){
ConsentOnBehalfCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_ConsentOnBehalfCheckBox(Properties properties){
if(ConsentOnBehalfCheckBox.isSelected()){
ConsentOnBehalfCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ConsentOnBehalfCheckBox(){
return ConsentOnBehalfCheckBox.isSelected();
}

public boolean verifyAttribute_PreAssessmentCompletedCheckBox(String attributeName, String expectedValue){
if(PreAssessmentCompletedCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreAssessmentCompletedCheckBox(WebDriver driver, Properties properties){
if (getElement_PreAssessmentCompletedCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "PreAssessmentCompletedCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PreAssessmentCompletedCheckBox(driver, properties)==null) return null;
}
PreAssessmentCompletedCheckBox.isDisplayed();
return PreAssessmentCompletedCheckBox;
}

public WebElement verifyEnabled_PreAssessmentCompletedCheckBox(Properties properties) throws Exception {
try{
PreAssessmentCompletedCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PreAssessmentCompletedCheckBox.isEnabled()) {
throw new Exception("PreAssessmentCompletedCheckBox is not Enabled");
}
return PreAssessmentCompletedCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreAssessmentCompletedCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "PreAssessmentCompletedCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PreAssessmentCompletedCheckBox(Properties properties){
if(!PreAssessmentCompletedCheckBox.isSelected()){
PreAssessmentCompletedCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_PreAssessmentCompletedCheckBox(Properties properties){
if(PreAssessmentCompletedCheckBox.isSelected()){
PreAssessmentCompletedCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_PreAssessmentCompletedCheckBox(){
return PreAssessmentCompletedCheckBox.isSelected();
}

public void click_DiluentLabel(Properties properties){
DiluentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DiluentLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DiluentLabel).click(DiluentLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DiluentLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DiluentLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DiluentLabel(){
return DiluentLabel.getText();
}

public void assertText_DiluentLabel(String expectedValue){
Assert.assertEquals(expectedValue, DiluentLabel.getText());
}

public boolean verifyText_DiluentLabel(String expectedValue){
if(DiluentLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DiluentLabel(String attributeName, String expectedValue){
if(DiluentLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DiluentLabel(WebDriver driver, Properties properties){
if (getElement_DiluentLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "DiluentLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DiluentLabel(driver, properties)==null) return null;
}
DiluentLabel.isDisplayed();
return DiluentLabel;
}

public WebElement verifyEnabled_DiluentLabel(Properties properties) throws Exception {
try{
DiluentLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DiluentLabel.isEnabled()) {
throw new Exception("DiluentLabel is not Enabled");
}
return DiluentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DiluentLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "DiluentLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DiluentLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DiluentLabel).perform();
DiluentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectDiluentLabel(Properties properties){
SelectDiluentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectDiluentLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SelectDiluentLabel).click(SelectDiluentLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectDiluentLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SelectDiluentLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SelectDiluentLabel(){
return SelectDiluentLabel.getText();
}

public void assertText_SelectDiluentLabel(String expectedValue){
Assert.assertEquals(expectedValue, SelectDiluentLabel.getText());
}

public boolean verifyText_SelectDiluentLabel(String expectedValue){
if(SelectDiluentLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SelectDiluentLabel(String attributeName, String expectedValue){
if(SelectDiluentLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectDiluentLabel(WebDriver driver, Properties properties){
if (getElement_SelectDiluentLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "SelectDiluentLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectDiluentLabel(driver, properties)==null) return null;
}
SelectDiluentLabel.isDisplayed();
return SelectDiluentLabel;
}

public WebElement verifyEnabled_SelectDiluentLabel(Properties properties) throws Exception {
try{
SelectDiluentLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectDiluentLabel.isEnabled()) {
throw new Exception("SelectDiluentLabel is not Enabled");
}
return SelectDiluentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectDiluentLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "SelectDiluentLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SelectDiluentLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SelectDiluentLabel).perform();
SelectDiluentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SiteLabel(Properties properties){
SiteLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SiteLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SiteLabel).click(SiteLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SiteLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SiteLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SiteLabel(){
return SiteLabel.getText();
}

public void assertText_SiteLabel(String expectedValue){
Assert.assertEquals(expectedValue, SiteLabel.getText());
}

public boolean verifyText_SiteLabel(String expectedValue){
if(SiteLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SiteLabel(String attributeName, String expectedValue){
if(SiteLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SiteLabel(WebDriver driver, Properties properties){
if (getElement_SiteLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "SiteLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SiteLabel(driver, properties)==null) return null;
}
SiteLabel.isDisplayed();
return SiteLabel;
}

public WebElement verifyEnabled_SiteLabel(Properties properties) throws Exception {
try{
SiteLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SiteLabel.isEnabled()) {
throw new Exception("SiteLabel is not Enabled");
}
return SiteLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SiteLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "SiteLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SiteLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SiteLabel).perform();
SiteLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LeftDeltoidLabel(Properties properties){
LeftDeltoidLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LeftDeltoidLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LeftDeltoidLabel).click(LeftDeltoidLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LeftDeltoidLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LeftDeltoidLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LeftDeltoidLabel(){
return LeftDeltoidLabel.getText();
}

public void assertText_LeftDeltoidLabel(String expectedValue){
Assert.assertEquals(expectedValue, LeftDeltoidLabel.getText());
}

public boolean verifyText_LeftDeltoidLabel(String expectedValue){
if(LeftDeltoidLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LeftDeltoidLabel(String attributeName, String expectedValue){
if(LeftDeltoidLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LeftDeltoidLabel(WebDriver driver, Properties properties){
if (getElement_LeftDeltoidLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "LeftDeltoidLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LeftDeltoidLabel(driver, properties)==null) return null;
}
LeftDeltoidLabel.isDisplayed();
return LeftDeltoidLabel;
}

public WebElement verifyEnabled_LeftDeltoidLabel(Properties properties) throws Exception {
try{
LeftDeltoidLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LeftDeltoidLabel.isEnabled()) {
throw new Exception("LeftDeltoidLabel is not Enabled");
}
return LeftDeltoidLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LeftDeltoidLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "LeftDeltoidLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LeftDeltoidLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LeftDeltoidLabel).perform();
LeftDeltoidLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RightDeltoidLabel(Properties properties){
RightDeltoidLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RightDeltoidLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RightDeltoidLabel).click(RightDeltoidLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RightDeltoidLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RightDeltoidLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RightDeltoidLabel(){
return RightDeltoidLabel.getText();
}

public void assertText_RightDeltoidLabel(String expectedValue){
Assert.assertEquals(expectedValue, RightDeltoidLabel.getText());
}

public boolean verifyText_RightDeltoidLabel(String expectedValue){
if(RightDeltoidLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RightDeltoidLabel(String attributeName, String expectedValue){
if(RightDeltoidLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RightDeltoidLabel(WebDriver driver, Properties properties){
if (getElement_RightDeltoidLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "RightDeltoidLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RightDeltoidLabel(driver, properties)==null) return null;
}
RightDeltoidLabel.isDisplayed();
return RightDeltoidLabel;
}

public WebElement verifyEnabled_RightDeltoidLabel(Properties properties) throws Exception {
try{
RightDeltoidLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RightDeltoidLabel.isEnabled()) {
throw new Exception("RightDeltoidLabel is not Enabled");
}
return RightDeltoidLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RightDeltoidLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "RightDeltoidLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RightDeltoidLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RightDeltoidLabel).perform();
RightDeltoidLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LeftArmLabel(Properties properties){
LeftArmLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LeftArmLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LeftArmLabel).click(LeftArmLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LeftArmLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LeftArmLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LeftArmLabel(){
return LeftArmLabel.getText();
}

public void assertText_LeftArmLabel(String expectedValue){
Assert.assertEquals(expectedValue, LeftArmLabel.getText());
}

public boolean verifyText_LeftArmLabel(String expectedValue){
if(LeftArmLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LeftArmLabel(String attributeName, String expectedValue){
if(LeftArmLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LeftArmLabel(WebDriver driver, Properties properties){
if (getElement_LeftArmLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "LeftArmLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LeftArmLabel(driver, properties)==null) return null;
}
LeftArmLabel.isDisplayed();
return LeftArmLabel;
}

public WebElement verifyEnabled_LeftArmLabel(Properties properties) throws Exception {
try{
LeftArmLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LeftArmLabel.isEnabled()) {
throw new Exception("LeftArmLabel is not Enabled");
}
return LeftArmLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LeftArmLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "LeftArmLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LeftArmLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LeftArmLabel).perform();
LeftArmLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RightArmLabel(Properties properties){
RightArmLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RightArmLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RightArmLabel).click(RightArmLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RightArmLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RightArmLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RightArmLabel(){
return RightArmLabel.getText();
}

public void assertText_RightArmLabel(String expectedValue){
Assert.assertEquals(expectedValue, RightArmLabel.getText());
}

public boolean verifyText_RightArmLabel(String expectedValue){
if(RightArmLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RightArmLabel(String attributeName, String expectedValue){
if(RightArmLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RightArmLabel(WebDriver driver, Properties properties){
if (getElement_RightArmLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "RightArmLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RightArmLabel(driver, properties)==null) return null;
}
RightArmLabel.isDisplayed();
return RightArmLabel;
}

public WebElement verifyEnabled_RightArmLabel(Properties properties) throws Exception {
try{
RightArmLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RightArmLabel.isEnabled()) {
throw new Exception("RightArmLabel is not Enabled");
}
return RightArmLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RightArmLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "RightArmLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RightArmLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RightArmLabel).perform();
RightArmLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DosageAdminLabel(Properties properties){
DosageAdminLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DosageAdminLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DosageAdminLabel).click(DosageAdminLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DosageAdminLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DosageAdminLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DosageAdminLabel(){
return DosageAdminLabel.getText();
}

public void assertText_DosageAdminLabel(String expectedValue){
Assert.assertEquals(expectedValue, DosageAdminLabel.getText());
}

public boolean verifyText_DosageAdminLabel(String expectedValue){
if(DosageAdminLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DosageAdminLabel(String attributeName, String expectedValue){
if(DosageAdminLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DosageAdminLabel(WebDriver driver, Properties properties){
if (getElement_DosageAdminLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "DosageAdminLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DosageAdminLabel(driver, properties)==null) return null;
}
DosageAdminLabel.isDisplayed();
return DosageAdminLabel;
}

public WebElement verifyEnabled_DosageAdminLabel(Properties properties) throws Exception {
try{
DosageAdminLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DosageAdminLabel.isEnabled()) {
throw new Exception("DosageAdminLabel is not Enabled");
}
return DosageAdminLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DosageAdminLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "DosageAdminLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DosageAdminLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DosageAdminLabel).perform();
DosageAdminLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DosageAdminOptionLabel(Properties properties){
DosageAdminOptionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DosageAdminOptionLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DosageAdminOptionLabel).click(DosageAdminOptionLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DosageAdminOptionLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DosageAdminOptionLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DosageAdminOptionLabel(){
return DosageAdminOptionLabel.getText();
}

public void assertText_DosageAdminOptionLabel(String expectedValue){
Assert.assertEquals(expectedValue, DosageAdminOptionLabel.getText());
}

public boolean verifyText_DosageAdminOptionLabel(String expectedValue){
if(DosageAdminOptionLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DosageAdminOptionLabel(String attributeName, String expectedValue){
if(DosageAdminOptionLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DosageAdminOptionLabel(WebDriver driver, Properties properties){
if (getElement_DosageAdminOptionLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "DosageAdminOptionLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DosageAdminOptionLabel(driver, properties)==null) return null;
}
DosageAdminOptionLabel.isDisplayed();
return DosageAdminOptionLabel;
}

public WebElement verifyEnabled_DosageAdminOptionLabel(Properties properties) throws Exception {
try{
DosageAdminOptionLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DosageAdminOptionLabel.isEnabled()) {
throw new Exception("DosageAdminOptionLabel is not Enabled");
}
return DosageAdminOptionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DosageAdminOptionLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "DosageAdminOptionLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DosageAdminOptionLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DosageAdminOptionLabel).perform();
DosageAdminOptionLabel.click();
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
ObjectRepository.updateRepository(Immunization.PAGE, "DateTextBox");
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
return waitForObject(driver, properties, Immunization.PAGE, "DateTextBox");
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

public void fill_AdminByTextBox(String expectedValue, long millis) throws Exception {
AdminByTextBox.clear();
if(expectedValue.trim().length()>0){
AdminByTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AdminByTextBox(Properties properties){
AdminByTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdminByTextBox(Properties properties){
AdminByTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdminByTextBox(){
return AdminByTextBox.getAttribute("value");
}

public void assertText_AdminByTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AdminByTextBox.getText());
}

public boolean verifyText_AdminByTextBox(String expectedValue){
if(AdminByTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdminByTextBox(String attributeName, String expectedValue){
if(AdminByTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdminByTextBox(WebDriver driver, Properties properties){
if (getElement_AdminByTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "AdminByTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdminByTextBox(driver, properties)==null) return null;
}
AdminByTextBox.isDisplayed();
return AdminByTextBox;
}

public WebElement verifyEnabled_AdminByTextBox(Properties properties) throws Exception {
try{
AdminByTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdminByTextBox.isEnabled()) {
throw new Exception("AdminByTextBox is not Enabled");
}
return AdminByTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdminByTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "AdminByTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdminByTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdminByTextBox).perform();
AdminByTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonLabel(Properties properties){
ReasonLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReasonLabel).click(ReasonLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReasonLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReasonLabel(){
return ReasonLabel.getText();
}

public void assertText_ReasonLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReasonLabel.getText());
}

public boolean verifyText_ReasonLabel(String expectedValue){
if(ReasonLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReasonLabel(String attributeName, String expectedValue){
if(ReasonLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReasonLabel(WebDriver driver, Properties properties){
if (getElement_ReasonLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "ReasonLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReasonLabel(driver, properties)==null) return null;
}
ReasonLabel.isDisplayed();
return ReasonLabel;
}

public WebElement verifyEnabled_ReasonLabel(Properties properties) throws Exception {
try{
ReasonLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReasonLabel.isEnabled()) {
throw new Exception("ReasonLabel is not Enabled");
}
return ReasonLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReasonLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "ReasonLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReasonLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReasonLabel).perform();
ReasonLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgeEligibleLabel(Properties properties){
AgeEligibleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgeEligibleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgeEligibleLabel).click(AgeEligibleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgeEligibleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AgeEligibleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AgeEligibleLabel(){
return AgeEligibleLabel.getText();
}

public void assertText_AgeEligibleLabel(String expectedValue){
Assert.assertEquals(expectedValue, AgeEligibleLabel.getText());
}

public boolean verifyText_AgeEligibleLabel(String expectedValue){
if(AgeEligibleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AgeEligibleLabel(String attributeName, String expectedValue){
if(AgeEligibleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgeEligibleLabel(WebDriver driver, Properties properties){
if (getElement_AgeEligibleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "AgeEligibleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AgeEligibleLabel(driver, properties)==null) return null;
}
AgeEligibleLabel.isDisplayed();
return AgeEligibleLabel;
}

public WebElement verifyEnabled_AgeEligibleLabel(Properties properties) throws Exception {
try{
AgeEligibleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AgeEligibleLabel.isEnabled()) {
throw new Exception("AgeEligibleLabel is not Enabled");
}
return AgeEligibleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgeEligibleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "AgeEligibleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AgeEligibleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgeEligibleLabel).perform();
AgeEligibleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FinishButton(Properties properties){
FinishButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FinishButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FinishButton).click(FinishButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FinishButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FinishButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FinishButton(String attributeName, String expectedValue){
if(FinishButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FinishButton(WebDriver driver, Properties properties){
if (getElement_FinishButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "FinishButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FinishButton(driver, properties)==null) return null;
}
FinishButton.isDisplayed();
return FinishButton;
}

public WebElement verifyEnabled_FinishButton(Properties properties) throws Exception {
try{
FinishButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FinishButton.isEnabled()) {
throw new Exception("FinishButton is not Enabled");
}
return FinishButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FinishButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "FinishButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_TotalDALabel(Properties properties){
TotalDALabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TotalDALabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TotalDALabel).click(TotalDALabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TotalDALabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TotalDALabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TotalDALabel(){
return TotalDALabel.getText();
}

public void assertText_TotalDALabel(String expectedValue){
Assert.assertEquals(expectedValue, TotalDALabel.getText());
}

public boolean verifyText_TotalDALabel(String expectedValue){
if(TotalDALabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TotalDALabel(String attributeName, String expectedValue){
if(TotalDALabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TotalDALabel(WebDriver driver, Properties properties){
if (getElement_TotalDALabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "TotalDALabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TotalDALabel(driver, properties)==null) return null;
}
TotalDALabel.isDisplayed();
return TotalDALabel;
}

public WebElement verifyEnabled_TotalDALabel(Properties properties) throws Exception {
try{
TotalDALabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TotalDALabel.isEnabled()) {
throw new Exception("TotalDALabel is not Enabled");
}
return TotalDALabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TotalDALabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "TotalDALabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TotalDALabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TotalDALabel).perform();
TotalDALabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewImmHistLabel(Properties properties){
NewImmHistLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewImmHistLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewImmHistLabel).click(NewImmHistLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewImmHistLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewImmHistLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NewImmHistLabel(){
return NewImmHistLabel.getText();
}

public void assertText_NewImmHistLabel(String expectedValue){
Assert.assertEquals(expectedValue, NewImmHistLabel.getText());
}

public boolean verifyText_NewImmHistLabel(String expectedValue){
if(NewImmHistLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NewImmHistLabel(String attributeName, String expectedValue){
if(NewImmHistLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewImmHistLabel(WebDriver driver, Properties properties){
if (getElement_NewImmHistLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "NewImmHistLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewImmHistLabel(driver, properties)==null) return null;
}
NewImmHistLabel.isDisplayed();
return NewImmHistLabel;
}

public WebElement verifyEnabled_NewImmHistLabel(Properties properties) throws Exception {
try{
NewImmHistLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewImmHistLabel.isEnabled()) {
throw new Exception("NewImmHistLabel is not Enabled");
}
return NewImmHistLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewImmHistLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "NewImmHistLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NewImmHistLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewImmHistLabel).perform();
NewImmHistLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AgentTextBox(String expectedValue, long millis) throws Exception {
AgentTextBox.clear();
if(expectedValue.trim().length()>0){
AgentTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AgentTextBox(Properties properties){
AgentTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentTextBox(Properties properties){
AgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AgentTextBox(){
return AgentTextBox.getAttribute("value");
}

public void assertText_AgentTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AgentTextBox.getText());
}

public boolean verifyText_AgentTextBox(String expectedValue){
if(AgentTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AgentTextBox(String attributeName, String expectedValue){
if(AgentTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgentTextBox(WebDriver driver, Properties properties){
if (getElement_AgentTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "AgentTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AgentTextBox(driver, properties)==null) return null;
}
AgentTextBox.isDisplayed();
return AgentTextBox;
}

public WebElement verifyEnabled_AgentTextBox(Properties properties) throws Exception {
try{
AgentTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AgentTextBox.isEnabled()) {
throw new Exception("AgentTextBox is not Enabled");
}
return AgentTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgentTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "AgentTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AgentTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentTextBox).perform();
AgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ProductTextBox(String expectedValue, long millis) throws Exception {
ProductTextBox.clear();
if(expectedValue.trim().length()>0){
ProductTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProductTextBox(Properties properties){
ProductTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductTextBox(Properties properties){
ProductTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProductTextBox(){
return ProductTextBox.getAttribute("value");
}

public void assertText_ProductTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProductTextBox.getText());
}

public boolean verifyText_ProductTextBox(String expectedValue){
if(ProductTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductTextBox(String attributeName, String expectedValue){
if(ProductTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductTextBox(WebDriver driver, Properties properties){
if (getElement_ProductTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "ProductTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductTextBox(driver, properties)==null) return null;
}
ProductTextBox.isDisplayed();
return ProductTextBox;
}

public WebElement verifyEnabled_ProductTextBox(Properties properties) throws Exception {
try{
ProductTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductTextBox.isEnabled()) {
throw new Exception("ProductTextBox is not Enabled");
}
return ProductTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "ProductTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProductTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductTextBox).perform();
ProductTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ProductLotNameTextBox(String expectedValue, long millis) throws Exception {
ProductLotNameTextBox.clear();
if(expectedValue.trim().length()>0){
ProductLotNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProductLotNameTextBox(Properties properties){
ProductLotNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductLotNameTextBox(Properties properties){
ProductLotNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProductLotNameTextBox(){
return ProductLotNameTextBox.getAttribute("value");
}

public void assertText_ProductLotNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProductLotNameTextBox.getText());
}

public boolean verifyText_ProductLotNameTextBox(String expectedValue){
if(ProductLotNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductLotNameTextBox(String attributeName, String expectedValue){
if(ProductLotNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductLotNameTextBox(WebDriver driver, Properties properties){
if (getElement_ProductLotNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "ProductLotNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductLotNameTextBox(driver, properties)==null) return null;
}
ProductLotNameTextBox.isDisplayed();
return ProductLotNameTextBox;
}

public WebElement verifyEnabled_ProductLotNameTextBox(Properties properties) throws Exception {
try{
ProductLotNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductLotNameTextBox.isEnabled()) {
throw new Exception("ProductLotNameTextBox is not Enabled");
}
return ProductLotNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductLotNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "ProductLotNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProductLotNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductLotNameTextBox).perform();
ProductLotNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VaccineSearchResultsLabel(Properties properties){
VaccineSearchResultsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VaccineSearchResultsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VaccineSearchResultsLabel).click(VaccineSearchResultsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VaccineSearchResultsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", VaccineSearchResultsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VaccineSearchResultsLabel(){
return VaccineSearchResultsLabel.getText();
}

public void assertText_VaccineSearchResultsLabel(String expectedValue){
Assert.assertEquals(expectedValue, VaccineSearchResultsLabel.getText());
}

public boolean verifyText_VaccineSearchResultsLabel(String expectedValue){
if(VaccineSearchResultsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VaccineSearchResultsLabel(String attributeName, String expectedValue){
if(VaccineSearchResultsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VaccineSearchResultsLabel(WebDriver driver, Properties properties){
if (getElement_VaccineSearchResultsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "VaccineSearchResultsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VaccineSearchResultsLabel(driver, properties)==null) return null;
}
VaccineSearchResultsLabel.isDisplayed();
return VaccineSearchResultsLabel;
}

public WebElement verifyEnabled_VaccineSearchResultsLabel(Properties properties) throws Exception {
try{
VaccineSearchResultsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VaccineSearchResultsLabel.isEnabled()) {
throw new Exception("VaccineSearchResultsLabel is not Enabled");
}
return VaccineSearchResultsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VaccineSearchResultsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "VaccineSearchResultsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VaccineSearchResultsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VaccineSearchResultsLabel).perform();
VaccineSearchResultsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstRadioLabel(Properties properties){
FirstRadioLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstRadioLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstRadioLabel).click(FirstRadioLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstRadioLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FirstRadioLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FirstRadioLabel(){
return FirstRadioLabel.getText();
}

public void assertText_FirstRadioLabel(String expectedValue){
Assert.assertEquals(expectedValue, FirstRadioLabel.getText());
}

public boolean verifyText_FirstRadioLabel(String expectedValue){
if(FirstRadioLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FirstRadioLabel(String attributeName, String expectedValue){
if(FirstRadioLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstRadioLabel(WebDriver driver, Properties properties){
if (getElement_FirstRadioLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "FirstRadioLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FirstRadioLabel(driver, properties)==null) return null;
}
FirstRadioLabel.isDisplayed();
return FirstRadioLabel;
}

public WebElement verifyEnabled_FirstRadioLabel(Properties properties) throws Exception {
try{
FirstRadioLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FirstRadioLabel.isEnabled()) {
throw new Exception("FirstRadioLabel is not Enabled");
}
return FirstRadioLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstRadioLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "FirstRadioLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstRadioLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstRadioLabel).perform();
FirstRadioLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_VaccineInfoValidatedCheckBox(String attributeName, String expectedValue){
if(VaccineInfoValidatedCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VaccineInfoValidatedCheckBox(WebDriver driver, Properties properties){
if (getElement_VaccineInfoValidatedCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "VaccineInfoValidatedCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VaccineInfoValidatedCheckBox(driver, properties)==null) return null;
}
VaccineInfoValidatedCheckBox.isDisplayed();
return VaccineInfoValidatedCheckBox;
}

public WebElement verifyEnabled_VaccineInfoValidatedCheckBox(Properties properties) throws Exception {
try{
VaccineInfoValidatedCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VaccineInfoValidatedCheckBox.isEnabled()) {
throw new Exception("VaccineInfoValidatedCheckBox is not Enabled");
}
return VaccineInfoValidatedCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VaccineInfoValidatedCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "VaccineInfoValidatedCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_VaccineInfoValidatedCheckBox(Properties properties){
if(!VaccineInfoValidatedCheckBox.isSelected()){
VaccineInfoValidatedCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_VaccineInfoValidatedCheckBox(Properties properties){
if(VaccineInfoValidatedCheckBox.isSelected()){
VaccineInfoValidatedCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_VaccineInfoValidatedCheckBox(){
return VaccineInfoValidatedCheckBox.isSelected();
}

public void click_SourceLabel(Properties properties){
SourceLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SourceLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SourceLabel).click(SourceLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SourceLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SourceLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SourceLabel(){
return SourceLabel.getText();
}

public void assertText_SourceLabel(String expectedValue){
Assert.assertEquals(expectedValue, SourceLabel.getText());
}

public boolean verifyText_SourceLabel(String expectedValue){
if(SourceLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SourceLabel(String attributeName, String expectedValue){
if(SourceLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SourceLabel(WebDriver driver, Properties properties){
if (getElement_SourceLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "SourceLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SourceLabel(driver, properties)==null) return null;
}
SourceLabel.isDisplayed();
return SourceLabel;
}

public WebElement verifyEnabled_SourceLabel(Properties properties) throws Exception {
try{
SourceLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SourceLabel.isEnabled()) {
throw new Exception("SourceLabel is not Enabled");
}
return SourceLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SourceLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "SourceLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SourceLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SourceLabel).perform();
SourceLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SourceClientLabel(Properties properties){
SourceClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SourceClientLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SourceClientLabel).click(SourceClientLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SourceClientLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SourceClientLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SourceClientLabel(){
return SourceClientLabel.getText();
}

public void assertText_SourceClientLabel(String expectedValue){
Assert.assertEquals(expectedValue, SourceClientLabel.getText());
}

public boolean verifyText_SourceClientLabel(String expectedValue){
if(SourceClientLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SourceClientLabel(String attributeName, String expectedValue){
if(SourceClientLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SourceClientLabel(WebDriver driver, Properties properties){
if (getElement_SourceClientLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "SourceClientLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SourceClientLabel(driver, properties)==null) return null;
}
SourceClientLabel.isDisplayed();
return SourceClientLabel;
}

public WebElement verifyEnabled_SourceClientLabel(Properties properties) throws Exception {
try{
SourceClientLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SourceClientLabel.isEnabled()) {
throw new Exception("SourceClientLabel is not Enabled");
}
return SourceClientLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SourceClientLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "SourceClientLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SourceClientLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SourceClientLabel).perform();
SourceClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubtypeLabel(Properties properties){
SubtypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubtypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubtypeLabel).click(SubtypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubtypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubtypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SubtypeLabel(){
return SubtypeLabel.getText();
}

public void assertText_SubtypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, SubtypeLabel.getText());
}

public boolean verifyText_SubtypeLabel(String expectedValue){
if(SubtypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SubtypeLabel(String attributeName, String expectedValue){
if(SubtypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubtypeLabel(WebDriver driver, Properties properties){
if (getElement_SubtypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "SubtypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubtypeLabel(driver, properties)==null) return null;
}
SubtypeLabel.isDisplayed();
return SubtypeLabel;
}

public WebElement verifyEnabled_SubtypeLabel(Properties properties) throws Exception {
try{
SubtypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubtypeLabel.isEnabled()) {
throw new Exception("SubtypeLabel is not Enabled");
}
return SubtypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubtypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "SubtypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SubtypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubtypeLabel).perform();
SubtypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubtypeOtherLabel(Properties properties){
SubtypeOtherLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubtypeOtherLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubtypeOtherLabel).click(SubtypeOtherLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubtypeOtherLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubtypeOtherLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SubtypeOtherLabel(){
return SubtypeOtherLabel.getText();
}

public void assertText_SubtypeOtherLabel(String expectedValue){
Assert.assertEquals(expectedValue, SubtypeOtherLabel.getText());
}

public boolean verifyText_SubtypeOtherLabel(String expectedValue){
if(SubtypeOtherLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SubtypeOtherLabel(String attributeName, String expectedValue){
if(SubtypeOtherLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubtypeOtherLabel(WebDriver driver, Properties properties){
if (getElement_SubtypeOtherLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "SubtypeOtherLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubtypeOtherLabel(driver, properties)==null) return null;
}
SubtypeOtherLabel.isDisplayed();
return SubtypeOtherLabel;
}

public WebElement verifyEnabled_SubtypeOtherLabel(Properties properties) throws Exception {
try{
SubtypeOtherLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubtypeOtherLabel.isEnabled()) {
throw new Exception("SubtypeOtherLabel is not Enabled");
}
return SubtypeOtherLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubtypeOtherLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "SubtypeOtherLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SubtypeOtherLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubtypeOtherLabel).perform();
SubtypeOtherLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RouteLabel(Properties properties){
RouteLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RouteLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RouteLabel).click(RouteLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RouteLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RouteLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RouteLabel(){
return RouteLabel.getText();
}

public void assertText_RouteLabel(String expectedValue){
Assert.assertEquals(expectedValue, RouteLabel.getText());
}

public boolean verifyText_RouteLabel(String expectedValue){
if(RouteLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RouteLabel(String attributeName, String expectedValue){
if(RouteLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RouteLabel(WebDriver driver, Properties properties){
if (getElement_RouteLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "RouteLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RouteLabel(driver, properties)==null) return null;
}
RouteLabel.isDisplayed();
return RouteLabel;
}

public WebElement verifyEnabled_RouteLabel(Properties properties) throws Exception {
try{
RouteLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RouteLabel.isEnabled()) {
throw new Exception("RouteLabel is not Enabled");
}
return RouteLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RouteLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "RouteLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RouteLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RouteLabel).perform();
RouteLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CountryLabel(Properties properties){
CountryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CountryLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CountryLabel).click(CountryLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CountryLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CountryLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CountryLabel(){
return CountryLabel.getText();
}

public void assertText_CountryLabel(String expectedValue){
Assert.assertEquals(expectedValue, CountryLabel.getText());
}

public boolean verifyText_CountryLabel(String expectedValue){
if(CountryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CountryLabel(String attributeName, String expectedValue){
if(CountryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CountryLabel(WebDriver driver, Properties properties){
if (getElement_CountryLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "CountryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CountryLabel(driver, properties)==null) return null;
}
CountryLabel.isDisplayed();
return CountryLabel;
}

public WebElement verifyEnabled_CountryLabel(Properties properties) throws Exception {
try{
CountryLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CountryLabel.isEnabled()) {
throw new Exception("CountryLabel is not Enabled");
}
return CountryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CountryLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "CountryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CountryLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CountryLabel).perform();
CountryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContryOptionLabel(Properties properties){
ContryOptionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContryOptionLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContryOptionLabel).click(ContryOptionLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContryOptionLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContryOptionLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ContryOptionLabel(){
return ContryOptionLabel.getText();
}

public void assertText_ContryOptionLabel(String expectedValue){
Assert.assertEquals(expectedValue, ContryOptionLabel.getText());
}

public boolean verifyText_ContryOptionLabel(String expectedValue){
if(ContryOptionLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContryOptionLabel(String attributeName, String expectedValue){
if(ContryOptionLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContryOptionLabel(WebDriver driver, Properties properties){
if (getElement_ContryOptionLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "ContryOptionLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContryOptionLabel(driver, properties)==null) return null;
}
ContryOptionLabel.isDisplayed();
return ContryOptionLabel;
}

public WebElement verifyEnabled_ContryOptionLabel(Properties properties) throws Exception {
try{
ContryOptionLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContryOptionLabel.isEnabled()) {
throw new Exception("ContryOptionLabel is not Enabled");
}
return ContryOptionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContryOptionLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "ContryOptionLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContryOptionLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContryOptionLabel).perform();
ContryOptionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProofUploadedCheckBox(String attributeName, String expectedValue){
if(ProofUploadedCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProofUploadedCheckBox(WebDriver driver, Properties properties){
if (getElement_ProofUploadedCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "ProofUploadedCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProofUploadedCheckBox(driver, properties)==null) return null;
}
ProofUploadedCheckBox.isDisplayed();
return ProofUploadedCheckBox;
}

public WebElement verifyEnabled_ProofUploadedCheckBox(Properties properties) throws Exception {
try{
ProofUploadedCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProofUploadedCheckBox.isEnabled()) {
throw new Exception("ProofUploadedCheckBox is not Enabled");
}
return ProofUploadedCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProofUploadedCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "ProofUploadedCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ProofUploadedCheckBox(Properties properties){
if(!ProofUploadedCheckBox.isSelected()){
ProofUploadedCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_ProofUploadedCheckBox(Properties properties){
if(ProofUploadedCheckBox.isSelected()){
ProofUploadedCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ProofUploadedCheckBox(){
return ProofUploadedCheckBox.isSelected();
}

public void click_SuccessfullyRecordedDoseLabel(Properties properties){
SuccessfullyRecordedDoseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SuccessfullyRecordedDoseLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SuccessfullyRecordedDoseLabel).click(SuccessfullyRecordedDoseLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SuccessfullyRecordedDoseLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SuccessfullyRecordedDoseLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SuccessfullyRecordedDoseLabel(){
return SuccessfullyRecordedDoseLabel.getText();
}

public void assertText_SuccessfullyRecordedDoseLabel(String expectedValue){
Assert.assertEquals(expectedValue, SuccessfullyRecordedDoseLabel.getText());
}

public boolean verifyText_SuccessfullyRecordedDoseLabel(String expectedValue){
if(SuccessfullyRecordedDoseLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SuccessfullyRecordedDoseLabel(String attributeName, String expectedValue){
if(SuccessfullyRecordedDoseLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SuccessfullyRecordedDoseLabel(WebDriver driver, Properties properties){
if (getElement_SuccessfullyRecordedDoseLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "SuccessfullyRecordedDoseLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SuccessfullyRecordedDoseLabel(driver, properties)==null) return null;
}
SuccessfullyRecordedDoseLabel.isDisplayed();
return SuccessfullyRecordedDoseLabel;
}

public WebElement verifyEnabled_SuccessfullyRecordedDoseLabel(Properties properties) throws Exception {
try{
SuccessfullyRecordedDoseLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SuccessfullyRecordedDoseLabel.isEnabled()) {
throw new Exception("SuccessfullyRecordedDoseLabel is not Enabled");
}
return SuccessfullyRecordedDoseLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SuccessfullyRecordedDoseLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "SuccessfullyRecordedDoseLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SuccessfullyRecordedDoseLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SuccessfullyRecordedDoseLabel).perform();
SuccessfullyRecordedDoseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DateHistoricalTextBox(String expectedValue, long millis) throws Exception {
DateHistoricalTextBox.clear();
if(expectedValue.trim().length()>0){
DateHistoricalTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateHistoricalTextBox(Properties properties){
DateHistoricalTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateHistoricalTextBox(Properties properties){
DateHistoricalTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateHistoricalTextBox(){
return DateHistoricalTextBox.getAttribute("value");
}

public void assertText_DateHistoricalTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateHistoricalTextBox.getText());
}

public boolean verifyText_DateHistoricalTextBox(String expectedValue){
if(DateHistoricalTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateHistoricalTextBox(String attributeName, String expectedValue){
if(DateHistoricalTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateHistoricalTextBox(WebDriver driver, Properties properties){
if (getElement_DateHistoricalTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "DateHistoricalTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateHistoricalTextBox(driver, properties)==null) return null;
}
DateHistoricalTextBox.isDisplayed();
return DateHistoricalTextBox;
}

public WebElement verifyEnabled_DateHistoricalTextBox(Properties properties) throws Exception {
try{
DateHistoricalTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateHistoricalTextBox.isEnabled()) {
throw new Exception("DateHistoricalTextBox is not Enabled");
}
return DateHistoricalTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateHistoricalTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "DateHistoricalTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateHistoricalTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateHistoricalTextBox).perform();
DateHistoricalTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManualProductLabel(Properties properties){
ManualProductLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManualProductLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ManualProductLabel).click(ManualProductLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManualProductLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ManualProductLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ManualProductLabel(){
return ManualProductLabel.getText();
}

public void assertText_ManualProductLabel(String expectedValue){
Assert.assertEquals(expectedValue, ManualProductLabel.getText());
}

public boolean verifyText_ManualProductLabel(String expectedValue){
if(ManualProductLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ManualProductLabel(String attributeName, String expectedValue){
if(ManualProductLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManualProductLabel(WebDriver driver, Properties properties){
if (getElement_ManualProductLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "ManualProductLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ManualProductLabel(driver, properties)==null) return null;
}
ManualProductLabel.isDisplayed();
return ManualProductLabel;
}

public WebElement verifyEnabled_ManualProductLabel(Properties properties) throws Exception {
try{
ManualProductLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ManualProductLabel.isEnabled()) {
throw new Exception("ManualProductLabel is not Enabled");
}
return ManualProductLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManualProductLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "ManualProductLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ManualProductLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ManualProductLabel).perform();
ManualProductLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AgentManualTextBox(String expectedValue, long millis) throws Exception {
AgentManualTextBox.clear();
if(expectedValue.trim().length()>0){
AgentManualTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AgentManualTextBox(Properties properties){
AgentManualTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentManualTextBox(Properties properties){
AgentManualTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AgentManualTextBox(){
return AgentManualTextBox.getAttribute("value");
}

public void assertText_AgentManualTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AgentManualTextBox.getText());
}

public boolean verifyText_AgentManualTextBox(String expectedValue){
if(AgentManualTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AgentManualTextBox(String attributeName, String expectedValue){
if(AgentManualTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgentManualTextBox(WebDriver driver, Properties properties){
if (getElement_AgentManualTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "AgentManualTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AgentManualTextBox(driver, properties)==null) return null;
}
AgentManualTextBox.isDisplayed();
return AgentManualTextBox;
}

public WebElement verifyEnabled_AgentManualTextBox(Properties properties) throws Exception {
try{
AgentManualTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AgentManualTextBox.isEnabled()) {
throw new Exception("AgentManualTextBox is not Enabled");
}
return AgentManualTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgentManualTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "AgentManualTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AgentManualTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentManualTextBox).perform();
AgentManualTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentManualOptionLabel(Properties properties){
AgentManualOptionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentManualOptionLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentManualOptionLabel).click(AgentManualOptionLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentManualOptionLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AgentManualOptionLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AgentManualOptionLabel(){
return AgentManualOptionLabel.getText();
}

public void assertText_AgentManualOptionLabel(String expectedValue){
Assert.assertEquals(expectedValue, AgentManualOptionLabel.getText());
}

public boolean verifyText_AgentManualOptionLabel(String expectedValue){
if(AgentManualOptionLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AgentManualOptionLabel(String attributeName, String expectedValue){
if(AgentManualOptionLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgentManualOptionLabel(WebDriver driver, Properties properties){
if (getElement_AgentManualOptionLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Immunization.PAGE, "AgentManualOptionLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AgentManualOptionLabel(driver, properties)==null) return null;
}
AgentManualOptionLabel.isDisplayed();
return AgentManualOptionLabel;
}

public WebElement verifyEnabled_AgentManualOptionLabel(Properties properties) throws Exception {
try{
AgentManualOptionLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AgentManualOptionLabel.isEnabled()) {
throw new Exception("AgentManualOptionLabel is not Enabled");
}
return AgentManualOptionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgentManualOptionLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Immunization.PAGE, "AgentManualOptionLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AgentManualOptionLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentManualOptionLabel).perform();
AgentManualOptionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "Immunization [NewImmsButton]";
if (verifyPresent_NewImmsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [NewImmunizationLabel]";
if (verifyPresent_NewImmunizationLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [POSLabel]";
if (verifyPresent_POSLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [NoVELabel]";
if (verifyPresent_NoVELabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [HistoricalLabel]";
if (verifyPresent_HistoricalLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [VETextBox]";
if (verifyPresent_VETextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [VENameLabel]";
if (verifyPresent_VENameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [NextButton]";
if (verifyPresent_NextButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [SelectVaccineLabel]";
if (verifyPresent_SelectVaccineLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [ConsentCheckBox]";
if (verifyPresent_ConsentCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [ConsentOnBehalfCheckBox]";
if (verifyPresent_ConsentOnBehalfCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [PreAssessmentCompletedCheckBox]";
if (verifyPresent_PreAssessmentCompletedCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [DiluentLabel]";
if (verifyPresent_DiluentLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [SelectDiluentLabel]";
if (verifyPresent_SelectDiluentLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [SiteLabel]";
if (verifyPresent_SiteLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [LeftDeltoidLabel]";
if (verifyPresent_LeftDeltoidLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [RightDeltoidLabel]";
if (verifyPresent_RightDeltoidLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [LeftArmLabel]";
if (verifyPresent_LeftArmLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [RightArmLabel]";
if (verifyPresent_RightArmLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [DosageAdminLabel]";
if (verifyPresent_DosageAdminLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [DosageAdminOptionLabel]";
if (verifyPresent_DosageAdminOptionLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [DateTextBox]";
if (verifyPresent_DateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [AdminByTextBox]";
if (verifyPresent_AdminByTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [ReasonLabel]";
if (verifyPresent_ReasonLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [AgeEligibleLabel]";
if (verifyPresent_AgeEligibleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [FinishButton]";
if (verifyPresent_FinishButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [TotalDALabel]";
if (verifyPresent_TotalDALabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [NewImmHistLabel]";
if (verifyPresent_NewImmHistLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [AgentTextBox]";
if (verifyPresent_AgentTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [ProductTextBox]";
if (verifyPresent_ProductTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [ProductLotNameTextBox]";
if (verifyPresent_ProductLotNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [VaccineSearchResultsLabel]";
if (verifyPresent_VaccineSearchResultsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [FirstRadioLabel]";
if (verifyPresent_FirstRadioLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [VaccineInfoValidatedCheckBox]";
if (verifyPresent_VaccineInfoValidatedCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [SourceLabel]";
if (verifyPresent_SourceLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [SourceClientLabel]";
if (verifyPresent_SourceClientLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [SubtypeLabel]";
if (verifyPresent_SubtypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [SubtypeOtherLabel]";
if (verifyPresent_SubtypeOtherLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [RouteLabel]";
if (verifyPresent_RouteLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [CountryLabel]";
if (verifyPresent_CountryLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [ContryOptionLabel]";
if (verifyPresent_ContryOptionLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [ProofUploadedCheckBox]";
if (verifyPresent_ProofUploadedCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [SuccessfullyRecordedDoseLabel]";
if (verifyPresent_SuccessfullyRecordedDoseLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [DateHistoricalTextBox]";
if (verifyPresent_DateHistoricalTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [ManualProductLabel]";
if (verifyPresent_ManualProductLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [AgentManualTextBox]";
if (verifyPresent_AgentManualTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Immunization [AgentManualOptionLabel]";
if (verifyPresent_AgentManualOptionLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
