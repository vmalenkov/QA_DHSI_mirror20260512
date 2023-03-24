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
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
