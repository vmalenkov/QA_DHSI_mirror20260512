package pageObjects.CPP;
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

public class Booster extends  pageObjects.BasePage {

public static final String PAGE = "CPP.Booster";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CPP.json";

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TitleLabel")
private WebElement TitleLabel;
private String defaultvalue_TitleLabel = "COVID-19 vaccine next dose";
public String defaultvalue_TitleLabel (){
return defaultvalue_TitleLabel;
}


@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunocompromisedLabel")
private WebElement ImmunocompromisedLabel;

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunocompromisedYesLabel")
private WebElement ImmunocompromisedYesLabel;

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunocompromisedNoLabel")
private WebElement ImmunocompromisedNoLabel;

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BookAppointmentButton")
private WebElement BookAppointmentButton;

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BackToMenuButton")
private WebElement BackToMenuButton;

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotEligibleForBoosterLabel")
private WebElement NotEligibleForBoosterLabel;
private String defaultvalue_NotEligibleForBoosterLabel = "You are currently not eligible to receive a booster dose";
public String defaultvalue_NotEligibleForBoosterLabel (){
return defaultvalue_NotEligibleForBoosterLabel;
}


@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ThreeMonthsLabel")
private WebElement ThreeMonthsLabel;

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SixMonthsLabel")
private WebElement SixMonthsLabel;

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TwoDosesLabel")
private WebElement TwoDosesLabel;
private String defaultvalue_TwoDosesLabel = "Our records indicate you have received two doses of COVID-19 vaccine.";
public String defaultvalue_TwoDosesLabel (){
return defaultvalue_TwoDosesLabel;
}


@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EligibleForBoosterLabel")
private WebElement EligibleForBoosterLabel;
private String defaultvalue_EligibleForBoosterLabel = "Our records indicate you are eligible for a COVID-19 booster vaccine.";
public String defaultvalue_EligibleForBoosterLabel (){
return defaultvalue_EligibleForBoosterLabel;
}


@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BookingNextDoseLabel")
private WebElement BookingNextDoseLabel;

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NextDoseYesLabel")
private WebElement NextDoseYesLabel;

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NextDoseNoLabel")
private WebElement NextDoseNoLabel;

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InfantEligibilityGroupLabel")
private WebElement InfantEligibilityGroupLabel;

public void click_TitleLabel(Properties properties){
TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TitleLabel).click(TitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TitleLabel(){
return TitleLabel.getText();
}

public void assertText_TitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, TitleLabel.getText());
}

public boolean verifyText_TitleLabel(String expectedValue){
if(TitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TitleLabel(String attributeName, String expectedValue){
if(TitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TitleLabel(WebDriver driver, Properties properties){
if (getElement_TitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "TitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TitleLabel(driver, properties)==null) return null;
}
TitleLabel.isDisplayed();
return TitleLabel;
}

public WebElement verifyEnabled_TitleLabel(Properties properties) throws Exception {
try{
TitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TitleLabel.isEnabled()) {
throw new Exception("TitleLabel is not Enabled");
}
return TitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "TitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TitleLabel).perform();
TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunocompromisedLabel(Properties properties){
ImmunocompromisedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunocompromisedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunocompromisedLabel).click(ImmunocompromisedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunocompromisedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunocompromisedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunocompromisedLabel(){
return ImmunocompromisedLabel.getText();
}

public void assertText_ImmunocompromisedLabel(String expectedValue){
Assert.assertEquals(expectedValue, ImmunocompromisedLabel.getText());
}

public boolean verifyText_ImmunocompromisedLabel(String expectedValue){
if(ImmunocompromisedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunocompromisedLabel(String attributeName, String expectedValue){
if(ImmunocompromisedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunocompromisedLabel(WebDriver driver, Properties properties){
if (getElement_ImmunocompromisedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "ImmunocompromisedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunocompromisedLabel(driver, properties)==null) return null;
}
ImmunocompromisedLabel.isDisplayed();
return ImmunocompromisedLabel;
}

public WebElement verifyEnabled_ImmunocompromisedLabel(Properties properties) throws Exception {
try{
ImmunocompromisedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunocompromisedLabel.isEnabled()) {
throw new Exception("ImmunocompromisedLabel is not Enabled");
}
return ImmunocompromisedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunocompromisedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "ImmunocompromisedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunocompromisedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunocompromisedLabel).perform();
ImmunocompromisedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunocompromisedYesLabel(Properties properties){
ImmunocompromisedYesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunocompromisedYesLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunocompromisedYesLabel).click(ImmunocompromisedYesLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunocompromisedYesLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunocompromisedYesLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunocompromisedYesLabel(){
return ImmunocompromisedYesLabel.getText();
}

public void assertText_ImmunocompromisedYesLabel(String expectedValue){
Assert.assertEquals(expectedValue, ImmunocompromisedYesLabel.getText());
}

public boolean verifyText_ImmunocompromisedYesLabel(String expectedValue){
if(ImmunocompromisedYesLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunocompromisedYesLabel(String attributeName, String expectedValue){
if(ImmunocompromisedYesLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunocompromisedYesLabel(WebDriver driver, Properties properties){
if (getElement_ImmunocompromisedYesLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "ImmunocompromisedYesLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunocompromisedYesLabel(driver, properties)==null) return null;
}
ImmunocompromisedYesLabel.isDisplayed();
return ImmunocompromisedYesLabel;
}

public WebElement verifyEnabled_ImmunocompromisedYesLabel(Properties properties) throws Exception {
try{
ImmunocompromisedYesLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunocompromisedYesLabel.isEnabled()) {
throw new Exception("ImmunocompromisedYesLabel is not Enabled");
}
return ImmunocompromisedYesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunocompromisedYesLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "ImmunocompromisedYesLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunocompromisedYesLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunocompromisedYesLabel).perform();
ImmunocompromisedYesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunocompromisedNoLabel(Properties properties){
ImmunocompromisedNoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunocompromisedNoLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunocompromisedNoLabel).click(ImmunocompromisedNoLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunocompromisedNoLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunocompromisedNoLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunocompromisedNoLabel(){
return ImmunocompromisedNoLabel.getText();
}

public void assertText_ImmunocompromisedNoLabel(String expectedValue){
Assert.assertEquals(expectedValue, ImmunocompromisedNoLabel.getText());
}

public boolean verifyText_ImmunocompromisedNoLabel(String expectedValue){
if(ImmunocompromisedNoLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunocompromisedNoLabel(String attributeName, String expectedValue){
if(ImmunocompromisedNoLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunocompromisedNoLabel(WebDriver driver, Properties properties){
if (getElement_ImmunocompromisedNoLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "ImmunocompromisedNoLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunocompromisedNoLabel(driver, properties)==null) return null;
}
ImmunocompromisedNoLabel.isDisplayed();
return ImmunocompromisedNoLabel;
}

public WebElement verifyEnabled_ImmunocompromisedNoLabel(Properties properties) throws Exception {
try{
ImmunocompromisedNoLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunocompromisedNoLabel.isEnabled()) {
throw new Exception("ImmunocompromisedNoLabel is not Enabled");
}
return ImmunocompromisedNoLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunocompromisedNoLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "ImmunocompromisedNoLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunocompromisedNoLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunocompromisedNoLabel).perform();
ImmunocompromisedNoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BookAppointmentButton(Properties properties){
BookAppointmentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BookAppointmentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BookAppointmentButton).click(BookAppointmentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BookAppointmentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BookAppointmentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BookAppointmentButton(String attributeName, String expectedValue){
if(BookAppointmentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BookAppointmentButton(WebDriver driver, Properties properties){
if (getElement_BookAppointmentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "BookAppointmentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BookAppointmentButton(driver, properties)==null) return null;
}
BookAppointmentButton.isDisplayed();
return BookAppointmentButton;
}

public WebElement verifyEnabled_BookAppointmentButton(Properties properties) throws Exception {
try{
BookAppointmentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BookAppointmentButton.isEnabled()) {
throw new Exception("BookAppointmentButton is not Enabled");
}
return BookAppointmentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BookAppointmentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "BookAppointmentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_BackToMenuButton(Properties properties){
BackToMenuButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToMenuButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BackToMenuButton).click(BackToMenuButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToMenuButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BackToMenuButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BackToMenuButton(String attributeName, String expectedValue){
if(BackToMenuButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BackToMenuButton(WebDriver driver, Properties properties){
if (getElement_BackToMenuButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "BackToMenuButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BackToMenuButton(driver, properties)==null) return null;
}
BackToMenuButton.isDisplayed();
return BackToMenuButton;
}

public WebElement verifyEnabled_BackToMenuButton(Properties properties) throws Exception {
try{
BackToMenuButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BackToMenuButton.isEnabled()) {
throw new Exception("BackToMenuButton is not Enabled");
}
return BackToMenuButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BackToMenuButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "BackToMenuButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NotEligibleForBoosterLabel(Properties properties){
NotEligibleForBoosterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NotEligibleForBoosterLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NotEligibleForBoosterLabel).click(NotEligibleForBoosterLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NotEligibleForBoosterLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NotEligibleForBoosterLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NotEligibleForBoosterLabel(){
return NotEligibleForBoosterLabel.getText();
}

public void assertText_NotEligibleForBoosterLabel(String expectedValue){
Assert.assertEquals(expectedValue, NotEligibleForBoosterLabel.getText());
}

public boolean verifyText_NotEligibleForBoosterLabel(String expectedValue){
if(NotEligibleForBoosterLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NotEligibleForBoosterLabel(String attributeName, String expectedValue){
if(NotEligibleForBoosterLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NotEligibleForBoosterLabel(WebDriver driver, Properties properties){
if (getElement_NotEligibleForBoosterLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "NotEligibleForBoosterLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NotEligibleForBoosterLabel(driver, properties)==null) return null;
}
NotEligibleForBoosterLabel.isDisplayed();
return NotEligibleForBoosterLabel;
}

public WebElement verifyEnabled_NotEligibleForBoosterLabel(Properties properties) throws Exception {
try{
NotEligibleForBoosterLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NotEligibleForBoosterLabel.isEnabled()) {
throw new Exception("NotEligibleForBoosterLabel is not Enabled");
}
return NotEligibleForBoosterLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NotEligibleForBoosterLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "NotEligibleForBoosterLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NotEligibleForBoosterLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NotEligibleForBoosterLabel).perform();
NotEligibleForBoosterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ThreeMonthsLabel(Properties properties){
ThreeMonthsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ThreeMonthsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ThreeMonthsLabel).click(ThreeMonthsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ThreeMonthsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ThreeMonthsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ThreeMonthsLabel(){
return ThreeMonthsLabel.getText();
}

public void assertText_ThreeMonthsLabel(String expectedValue){
Assert.assertEquals(expectedValue, ThreeMonthsLabel.getText());
}

public boolean verifyText_ThreeMonthsLabel(String expectedValue){
if(ThreeMonthsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ThreeMonthsLabel(String attributeName, String expectedValue){
if(ThreeMonthsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ThreeMonthsLabel(WebDriver driver, Properties properties){
if (getElement_ThreeMonthsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "ThreeMonthsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ThreeMonthsLabel(driver, properties)==null) return null;
}
ThreeMonthsLabel.isDisplayed();
return ThreeMonthsLabel;
}

public WebElement verifyEnabled_ThreeMonthsLabel(Properties properties) throws Exception {
try{
ThreeMonthsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ThreeMonthsLabel.isEnabled()) {
throw new Exception("ThreeMonthsLabel is not Enabled");
}
return ThreeMonthsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ThreeMonthsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "ThreeMonthsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ThreeMonthsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ThreeMonthsLabel).perform();
ThreeMonthsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SixMonthsLabel(Properties properties){
SixMonthsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SixMonthsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SixMonthsLabel).click(SixMonthsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SixMonthsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SixMonthsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SixMonthsLabel(){
return SixMonthsLabel.getText();
}

public void assertText_SixMonthsLabel(String expectedValue){
Assert.assertEquals(expectedValue, SixMonthsLabel.getText());
}

public boolean verifyText_SixMonthsLabel(String expectedValue){
if(SixMonthsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SixMonthsLabel(String attributeName, String expectedValue){
if(SixMonthsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SixMonthsLabel(WebDriver driver, Properties properties){
if (getElement_SixMonthsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "SixMonthsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SixMonthsLabel(driver, properties)==null) return null;
}
SixMonthsLabel.isDisplayed();
return SixMonthsLabel;
}

public WebElement verifyEnabled_SixMonthsLabel(Properties properties) throws Exception {
try{
SixMonthsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SixMonthsLabel.isEnabled()) {
throw new Exception("SixMonthsLabel is not Enabled");
}
return SixMonthsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SixMonthsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "SixMonthsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SixMonthsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SixMonthsLabel).perform();
SixMonthsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TwoDosesLabel(Properties properties){
TwoDosesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TwoDosesLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TwoDosesLabel).click(TwoDosesLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TwoDosesLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TwoDosesLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TwoDosesLabel(){
return TwoDosesLabel.getText();
}

public void assertText_TwoDosesLabel(String expectedValue){
Assert.assertEquals(expectedValue, TwoDosesLabel.getText());
}

public boolean verifyText_TwoDosesLabel(String expectedValue){
if(TwoDosesLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TwoDosesLabel(String attributeName, String expectedValue){
if(TwoDosesLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TwoDosesLabel(WebDriver driver, Properties properties){
if (getElement_TwoDosesLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "TwoDosesLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TwoDosesLabel(driver, properties)==null) return null;
}
TwoDosesLabel.isDisplayed();
return TwoDosesLabel;
}

public WebElement verifyEnabled_TwoDosesLabel(Properties properties) throws Exception {
try{
TwoDosesLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TwoDosesLabel.isEnabled()) {
throw new Exception("TwoDosesLabel is not Enabled");
}
return TwoDosesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TwoDosesLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "TwoDosesLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TwoDosesLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TwoDosesLabel).perform();
TwoDosesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EligibleForBoosterLabel(Properties properties){
EligibleForBoosterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EligibleForBoosterLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EligibleForBoosterLabel).click(EligibleForBoosterLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EligibleForBoosterLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EligibleForBoosterLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EligibleForBoosterLabel(){
return EligibleForBoosterLabel.getText();
}

public void assertText_EligibleForBoosterLabel(String expectedValue){
Assert.assertEquals(expectedValue, EligibleForBoosterLabel.getText());
}

public boolean verifyText_EligibleForBoosterLabel(String expectedValue){
if(EligibleForBoosterLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EligibleForBoosterLabel(String attributeName, String expectedValue){
if(EligibleForBoosterLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EligibleForBoosterLabel(WebDriver driver, Properties properties){
if (getElement_EligibleForBoosterLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "EligibleForBoosterLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EligibleForBoosterLabel(driver, properties)==null) return null;
}
EligibleForBoosterLabel.isDisplayed();
return EligibleForBoosterLabel;
}

public WebElement verifyEnabled_EligibleForBoosterLabel(Properties properties) throws Exception {
try{
EligibleForBoosterLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EligibleForBoosterLabel.isEnabled()) {
throw new Exception("EligibleForBoosterLabel is not Enabled");
}
return EligibleForBoosterLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EligibleForBoosterLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "EligibleForBoosterLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EligibleForBoosterLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EligibleForBoosterLabel).perform();
EligibleForBoosterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BookingNextDoseLabel(Properties properties){
BookingNextDoseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BookingNextDoseLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BookingNextDoseLabel).click(BookingNextDoseLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BookingNextDoseLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BookingNextDoseLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_BookingNextDoseLabel(){
return BookingNextDoseLabel.getText();
}

public void assertText_BookingNextDoseLabel(String expectedValue){
Assert.assertEquals(expectedValue, BookingNextDoseLabel.getText());
}

public boolean verifyText_BookingNextDoseLabel(String expectedValue){
if(BookingNextDoseLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_BookingNextDoseLabel(String attributeName, String expectedValue){
if(BookingNextDoseLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BookingNextDoseLabel(WebDriver driver, Properties properties){
if (getElement_BookingNextDoseLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "BookingNextDoseLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BookingNextDoseLabel(driver, properties)==null) return null;
}
BookingNextDoseLabel.isDisplayed();
return BookingNextDoseLabel;
}

public WebElement verifyEnabled_BookingNextDoseLabel(Properties properties) throws Exception {
try{
BookingNextDoseLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BookingNextDoseLabel.isEnabled()) {
throw new Exception("BookingNextDoseLabel is not Enabled");
}
return BookingNextDoseLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BookingNextDoseLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "BookingNextDoseLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_BookingNextDoseLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BookingNextDoseLabel).perform();
BookingNextDoseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextDoseYesLabel(Properties properties){
NextDoseYesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextDoseYesLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NextDoseYesLabel).click(NextDoseYesLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextDoseYesLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NextDoseYesLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NextDoseYesLabel(){
return NextDoseYesLabel.getText();
}

public void assertText_NextDoseYesLabel(String expectedValue){
Assert.assertEquals(expectedValue, NextDoseYesLabel.getText());
}

public boolean verifyText_NextDoseYesLabel(String expectedValue){
if(NextDoseYesLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NextDoseYesLabel(String attributeName, String expectedValue){
if(NextDoseYesLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NextDoseYesLabel(WebDriver driver, Properties properties){
if (getElement_NextDoseYesLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "NextDoseYesLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NextDoseYesLabel(driver, properties)==null) return null;
}
NextDoseYesLabel.isDisplayed();
return NextDoseYesLabel;
}

public WebElement verifyEnabled_NextDoseYesLabel(Properties properties) throws Exception {
try{
NextDoseYesLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NextDoseYesLabel.isEnabled()) {
throw new Exception("NextDoseYesLabel is not Enabled");
}
return NextDoseYesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NextDoseYesLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "NextDoseYesLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NextDoseYesLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NextDoseYesLabel).perform();
NextDoseYesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextDoseNoLabel(Properties properties){
NextDoseNoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextDoseNoLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NextDoseNoLabel).click(NextDoseNoLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextDoseNoLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NextDoseNoLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NextDoseNoLabel(){
return NextDoseNoLabel.getText();
}

public void assertText_NextDoseNoLabel(String expectedValue){
Assert.assertEquals(expectedValue, NextDoseNoLabel.getText());
}

public boolean verifyText_NextDoseNoLabel(String expectedValue){
if(NextDoseNoLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NextDoseNoLabel(String attributeName, String expectedValue){
if(NextDoseNoLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NextDoseNoLabel(WebDriver driver, Properties properties){
if (getElement_NextDoseNoLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "NextDoseNoLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NextDoseNoLabel(driver, properties)==null) return null;
}
NextDoseNoLabel.isDisplayed();
return NextDoseNoLabel;
}

public WebElement verifyEnabled_NextDoseNoLabel(Properties properties) throws Exception {
try{
NextDoseNoLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NextDoseNoLabel.isEnabled()) {
throw new Exception("NextDoseNoLabel is not Enabled");
}
return NextDoseNoLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NextDoseNoLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "NextDoseNoLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NextDoseNoLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NextDoseNoLabel).perform();
NextDoseNoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InfantEligibilityGroupLabel(Properties properties){
InfantEligibilityGroupLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InfantEligibilityGroupLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InfantEligibilityGroupLabel).click(InfantEligibilityGroupLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InfantEligibilityGroupLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InfantEligibilityGroupLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InfantEligibilityGroupLabel(){
return InfantEligibilityGroupLabel.getText();
}

public void assertText_InfantEligibilityGroupLabel(String expectedValue){
Assert.assertEquals(expectedValue, InfantEligibilityGroupLabel.getText());
}

public boolean verifyText_InfantEligibilityGroupLabel(String expectedValue){
if(InfantEligibilityGroupLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InfantEligibilityGroupLabel(String attributeName, String expectedValue){
if(InfantEligibilityGroupLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InfantEligibilityGroupLabel(WebDriver driver, Properties properties){
if (getElement_InfantEligibilityGroupLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "InfantEligibilityGroupLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InfantEligibilityGroupLabel(driver, properties)==null) return null;
}
InfantEligibilityGroupLabel.isDisplayed();
return InfantEligibilityGroupLabel;
}

public WebElement verifyEnabled_InfantEligibilityGroupLabel(Properties properties) throws Exception {
try{
InfantEligibilityGroupLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InfantEligibilityGroupLabel.isEnabled()) {
throw new Exception("InfantEligibilityGroupLabel is not Enabled");
}
return InfantEligibilityGroupLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InfantEligibilityGroupLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "InfantEligibilityGroupLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InfantEligibilityGroupLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InfantEligibilityGroupLabel).perform();
InfantEligibilityGroupLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "Booster [TitleLabel]";
if (verifyPresent_TitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [ImmunocompromisedLabel]";
if (verifyPresent_ImmunocompromisedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [ImmunocompromisedYesLabel]";
if (verifyPresent_ImmunocompromisedYesLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [ImmunocompromisedNoLabel]";
if (verifyPresent_ImmunocompromisedNoLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [BookAppointmentButton]";
if (verifyPresent_BookAppointmentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [BackToMenuButton]";
if (verifyPresent_BackToMenuButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [NotEligibleForBoosterLabel]";
if (verifyPresent_NotEligibleForBoosterLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [ThreeMonthsLabel]";
if (verifyPresent_ThreeMonthsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [SixMonthsLabel]";
if (verifyPresent_SixMonthsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [TwoDosesLabel]";
if (verifyPresent_TwoDosesLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [EligibleForBoosterLabel]";
if (verifyPresent_EligibleForBoosterLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [BookingNextDoseLabel]";
if (verifyPresent_BookingNextDoseLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [NextDoseYesLabel]";
if (verifyPresent_NextDoseYesLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [NextDoseNoLabel]";
if (verifyPresent_NextDoseNoLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [InfantEligibilityGroupLabel]";
if (verifyPresent_InfantEligibilityGroupLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
