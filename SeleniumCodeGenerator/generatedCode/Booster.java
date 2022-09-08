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
private String defaultvalue_TitleLabel = "COVID-19 vaccine booster dose";
public String defaultvalue_TitleLabel (){
return defaultvalue_TitleLabel;
}


@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BookingBoosterYesLabel")
private WebElement BookingBoosterYesLabel;

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BookingBoosterNoLabel")
private WebElement BookingBoosterNoLabel;

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HealthCareLabel")
private WebElement HealthCareLabel;

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EighteenPlusLabel")
private WebElement EighteenPlusLabel;

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TwelevePlusLabel")
private WebElement TwelevePlusLabel;

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunocompromisedLabel")
private WebElement ImmunocompromisedLabel;

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunocompromisedYesLabel")
private WebElement ImmunocompromisedYesLabel;

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunocompromisedNoLabel")
private WebElement ImmunocompromisedNoLabel;

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SixtyPlusLabel")
private WebElement SixtyPlusLabel;

@SearchWith (inPage = Booster.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AnotherGroupLabel")
private WebElement AnotherGroupLabel;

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

public void click_BookingBoosterYesLabel(Properties properties){
BookingBoosterYesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BookingBoosterYesLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BookingBoosterYesLabel).click(BookingBoosterYesLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BookingBoosterYesLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BookingBoosterYesLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_BookingBoosterYesLabel(){
return BookingBoosterYesLabel.getText();
}

public void assertText_BookingBoosterYesLabel(String expectedValue){
Assert.assertEquals(expectedValue, BookingBoosterYesLabel.getText());
}

public boolean verifyText_BookingBoosterYesLabel(String expectedValue){
if(BookingBoosterYesLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_BookingBoosterYesLabel(String attributeName, String expectedValue){
if(BookingBoosterYesLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BookingBoosterYesLabel(WebDriver driver, Properties properties){
if (getElement_BookingBoosterYesLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "BookingBoosterYesLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BookingBoosterYesLabel(driver, properties)==null) return null;
}
BookingBoosterYesLabel.isDisplayed();
return BookingBoosterYesLabel;
}

public WebElement verifyEnabled_BookingBoosterYesLabel(Properties properties) throws Exception {
try{
BookingBoosterYesLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BookingBoosterYesLabel.isEnabled()) {
throw new Exception("BookingBoosterYesLabel is not Enabled");
}
return BookingBoosterYesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BookingBoosterYesLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "BookingBoosterYesLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_BookingBoosterYesLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BookingBoosterYesLabel).perform();
BookingBoosterYesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BookingBoosterNoLabel(Properties properties){
BookingBoosterNoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BookingBoosterNoLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BookingBoosterNoLabel).click(BookingBoosterNoLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BookingBoosterNoLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BookingBoosterNoLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_BookingBoosterNoLabel(){
return BookingBoosterNoLabel.getText();
}

public void assertText_BookingBoosterNoLabel(String expectedValue){
Assert.assertEquals(expectedValue, BookingBoosterNoLabel.getText());
}

public boolean verifyText_BookingBoosterNoLabel(String expectedValue){
if(BookingBoosterNoLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_BookingBoosterNoLabel(String attributeName, String expectedValue){
if(BookingBoosterNoLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BookingBoosterNoLabel(WebDriver driver, Properties properties){
if (getElement_BookingBoosterNoLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "BookingBoosterNoLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BookingBoosterNoLabel(driver, properties)==null) return null;
}
BookingBoosterNoLabel.isDisplayed();
return BookingBoosterNoLabel;
}

public WebElement verifyEnabled_BookingBoosterNoLabel(Properties properties) throws Exception {
try{
BookingBoosterNoLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BookingBoosterNoLabel.isEnabled()) {
throw new Exception("BookingBoosterNoLabel is not Enabled");
}
return BookingBoosterNoLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BookingBoosterNoLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "BookingBoosterNoLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_BookingBoosterNoLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BookingBoosterNoLabel).perform();
BookingBoosterNoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HealthCareLabel(Properties properties){
HealthCareLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HealthCareLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HealthCareLabel).click(HealthCareLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HealthCareLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HealthCareLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HealthCareLabel(){
return HealthCareLabel.getText();
}

public void assertText_HealthCareLabel(String expectedValue){
Assert.assertEquals(expectedValue, HealthCareLabel.getText());
}

public boolean verifyText_HealthCareLabel(String expectedValue){
if(HealthCareLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HealthCareLabel(String attributeName, String expectedValue){
if(HealthCareLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HealthCareLabel(WebDriver driver, Properties properties){
if (getElement_HealthCareLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "HealthCareLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HealthCareLabel(driver, properties)==null) return null;
}
HealthCareLabel.isDisplayed();
return HealthCareLabel;
}

public WebElement verifyEnabled_HealthCareLabel(Properties properties) throws Exception {
try{
HealthCareLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HealthCareLabel.isEnabled()) {
throw new Exception("HealthCareLabel is not Enabled");
}
return HealthCareLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HealthCareLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "HealthCareLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HealthCareLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HealthCareLabel).perform();
HealthCareLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EighteenPlusLabel(Properties properties){
EighteenPlusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EighteenPlusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EighteenPlusLabel).click(EighteenPlusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EighteenPlusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EighteenPlusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EighteenPlusLabel(){
return EighteenPlusLabel.getText();
}

public void assertText_EighteenPlusLabel(String expectedValue){
Assert.assertEquals(expectedValue, EighteenPlusLabel.getText());
}

public boolean verifyText_EighteenPlusLabel(String expectedValue){
if(EighteenPlusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EighteenPlusLabel(String attributeName, String expectedValue){
if(EighteenPlusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EighteenPlusLabel(WebDriver driver, Properties properties){
if (getElement_EighteenPlusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "EighteenPlusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EighteenPlusLabel(driver, properties)==null) return null;
}
EighteenPlusLabel.isDisplayed();
return EighteenPlusLabel;
}

public WebElement verifyEnabled_EighteenPlusLabel(Properties properties) throws Exception {
try{
EighteenPlusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EighteenPlusLabel.isEnabled()) {
throw new Exception("EighteenPlusLabel is not Enabled");
}
return EighteenPlusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EighteenPlusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "EighteenPlusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EighteenPlusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EighteenPlusLabel).perform();
EighteenPlusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TwelevePlusLabel(Properties properties){
TwelevePlusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TwelevePlusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TwelevePlusLabel).click(TwelevePlusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TwelevePlusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TwelevePlusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TwelevePlusLabel(){
return TwelevePlusLabel.getText();
}

public void assertText_TwelevePlusLabel(String expectedValue){
Assert.assertEquals(expectedValue, TwelevePlusLabel.getText());
}

public boolean verifyText_TwelevePlusLabel(String expectedValue){
if(TwelevePlusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TwelevePlusLabel(String attributeName, String expectedValue){
if(TwelevePlusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TwelevePlusLabel(WebDriver driver, Properties properties){
if (getElement_TwelevePlusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "TwelevePlusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TwelevePlusLabel(driver, properties)==null) return null;
}
TwelevePlusLabel.isDisplayed();
return TwelevePlusLabel;
}

public WebElement verifyEnabled_TwelevePlusLabel(Properties properties) throws Exception {
try{
TwelevePlusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TwelevePlusLabel.isEnabled()) {
throw new Exception("TwelevePlusLabel is not Enabled");
}
return TwelevePlusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TwelevePlusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "TwelevePlusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TwelevePlusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TwelevePlusLabel).perform();
TwelevePlusLabel.click();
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

public void click_SixtyPlusLabel(Properties properties){
SixtyPlusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SixtyPlusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SixtyPlusLabel).click(SixtyPlusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SixtyPlusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SixtyPlusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SixtyPlusLabel(){
return SixtyPlusLabel.getText();
}

public void assertText_SixtyPlusLabel(String expectedValue){
Assert.assertEquals(expectedValue, SixtyPlusLabel.getText());
}

public boolean verifyText_SixtyPlusLabel(String expectedValue){
if(SixtyPlusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SixtyPlusLabel(String attributeName, String expectedValue){
if(SixtyPlusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SixtyPlusLabel(WebDriver driver, Properties properties){
if (getElement_SixtyPlusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "SixtyPlusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SixtyPlusLabel(driver, properties)==null) return null;
}
SixtyPlusLabel.isDisplayed();
return SixtyPlusLabel;
}

public WebElement verifyEnabled_SixtyPlusLabel(Properties properties) throws Exception {
try{
SixtyPlusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SixtyPlusLabel.isEnabled()) {
throw new Exception("SixtyPlusLabel is not Enabled");
}
return SixtyPlusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SixtyPlusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "SixtyPlusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SixtyPlusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SixtyPlusLabel).perform();
SixtyPlusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AnotherGroupLabel(Properties properties){
AnotherGroupLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AnotherGroupLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AnotherGroupLabel).click(AnotherGroupLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AnotherGroupLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AnotherGroupLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AnotherGroupLabel(){
return AnotherGroupLabel.getText();
}

public void assertText_AnotherGroupLabel(String expectedValue){
Assert.assertEquals(expectedValue, AnotherGroupLabel.getText());
}

public boolean verifyText_AnotherGroupLabel(String expectedValue){
if(AnotherGroupLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AnotherGroupLabel(String attributeName, String expectedValue){
if(AnotherGroupLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AnotherGroupLabel(WebDriver driver, Properties properties){
if (getElement_AnotherGroupLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Booster.PAGE, "AnotherGroupLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AnotherGroupLabel(driver, properties)==null) return null;
}
AnotherGroupLabel.isDisplayed();
return AnotherGroupLabel;
}

public WebElement verifyEnabled_AnotherGroupLabel(Properties properties) throws Exception {
try{
AnotherGroupLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AnotherGroupLabel.isEnabled()) {
throw new Exception("AnotherGroupLabel is not Enabled");
}
return AnotherGroupLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AnotherGroupLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Booster.PAGE, "AnotherGroupLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AnotherGroupLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AnotherGroupLabel).perform();
AnotherGroupLabel.click();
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
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "Booster [TitleLabel]";
if (verifyPresent_TitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [BookingBoosterYesLabel]";
if (verifyPresent_BookingBoosterYesLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [BookingBoosterNoLabel]";
if (verifyPresent_BookingBoosterNoLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [HealthCareLabel]";
if (verifyPresent_HealthCareLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [EighteenPlusLabel]";
if (verifyPresent_EighteenPlusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [TwelevePlusLabel]";
if (verifyPresent_TwelevePlusLabel(driver, properties) == null) {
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
action = "Booster [SixtyPlusLabel]";
if (verifyPresent_SixtyPlusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Booster [AnotherGroupLabel]";
if (verifyPresent_AnotherGroupLabel(driver, properties) == null) {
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
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
