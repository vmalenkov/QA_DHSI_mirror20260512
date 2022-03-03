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

public class VABSelectLocation extends  pageObjects.BasePage {

public static final String PAGE = "CPP.VABSelectLocation";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CPP.json";

@SearchWith (inPage = VABSelectLocation.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectAndViewButton")
private WebElement SelectAndViewButton;

@SearchWith (inPage = VABSelectLocation.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContinueButton")
private WebElement ContinueButton;

@SearchWith (inPage = VABSelectLocation.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CalendarWebElement")
private WebElement CalendarWebElement;

@SearchWith (inPage = VABSelectLocation.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TimeButton")
private WebElement TimeButton;

@SearchWith (inPage = VABSelectLocation.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstAvailableDateWebElement")
private WebElement FirstAvailableDateWebElement;

@SearchWith (inPage = VABSelectLocation.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MoveToNextMonthLabel")
private WebElement MoveToNextMonthLabel;

public void click_SelectAndViewButton(Properties properties){
SelectAndViewButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectAndViewButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SelectAndViewButton).click(SelectAndViewButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectAndViewButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SelectAndViewButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectAndViewButton(String attributeName, String expectedValue){
if(SelectAndViewButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectAndViewButton(WebDriver driver, Properties properties){
if (getElement_SelectAndViewButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABSelectLocation.PAGE, "SelectAndViewButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectAndViewButton(driver, properties)==null) return null;
}
SelectAndViewButton.isDisplayed();
return SelectAndViewButton;
}

public WebElement verifyEnabled_SelectAndViewButton(Properties properties) throws Exception {
try{
SelectAndViewButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectAndViewButton.isEnabled()) {
throw new Exception("SelectAndViewButton is not Enabled");
}
return SelectAndViewButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectAndViewButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABSelectLocation.PAGE, "SelectAndViewButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ContinueButton(Properties properties){
ContinueButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContinueButton).click(ContinueButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContinueButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ContinueButton(String attributeName, String expectedValue){
if(ContinueButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContinueButton(WebDriver driver, Properties properties){
if (getElement_ContinueButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABSelectLocation.PAGE, "ContinueButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContinueButton(driver, properties)==null) return null;
}
ContinueButton.isDisplayed();
return ContinueButton;
}

public WebElement verifyEnabled_ContinueButton(Properties properties) throws Exception {
try{
ContinueButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContinueButton.isEnabled()) {
throw new Exception("ContinueButton is not Enabled");
}
return ContinueButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContinueButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABSelectLocation.PAGE, "ContinueButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CalendarWebElement(Properties properties){
CalendarWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CalendarWebElement(){
return CalendarWebElement.getText();
}

public void assertText_CalendarWebElement(String expectedValue){
Assert.assertEquals(expectedValue, CalendarWebElement.getText());
}

public boolean verifyText_CalendarWebElement(String expectedValue){
if(CalendarWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CalendarWebElement(String attributeName, String expectedValue){
if(CalendarWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CalendarWebElement(WebDriver driver, Properties properties){
if (getElement_CalendarWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABSelectLocation.PAGE, "CalendarWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CalendarWebElement(driver, properties)==null) return null;
}
CalendarWebElement.isDisplayed();
return CalendarWebElement;
}

public WebElement verifyEnabled_CalendarWebElement(Properties properties) throws Exception {
try{
CalendarWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CalendarWebElement.isEnabled()) {
throw new Exception("CalendarWebElement is not Enabled");
}
return CalendarWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CalendarWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABSelectLocation.PAGE, "CalendarWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_TimeButton(Properties properties){
TimeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TimeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TimeButton).click(TimeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TimeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TimeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_TimeButton(String attributeName, String expectedValue){
if(TimeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TimeButton(WebDriver driver, Properties properties){
if (getElement_TimeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABSelectLocation.PAGE, "TimeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TimeButton(driver, properties)==null) return null;
}
TimeButton.isDisplayed();
return TimeButton;
}

public WebElement verifyEnabled_TimeButton(Properties properties) throws Exception {
try{
TimeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TimeButton.isEnabled()) {
throw new Exception("TimeButton is not Enabled");
}
return TimeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TimeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABSelectLocation.PAGE, "TimeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FirstAvailableDateWebElement(Properties properties){
FirstAvailableDateWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FirstAvailableDateWebElement(){
return FirstAvailableDateWebElement.getText();
}

public void assertText_FirstAvailableDateWebElement(String expectedValue){
Assert.assertEquals(expectedValue, FirstAvailableDateWebElement.getText());
}

public boolean verifyText_FirstAvailableDateWebElement(String expectedValue){
if(FirstAvailableDateWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FirstAvailableDateWebElement(String attributeName, String expectedValue){
if(FirstAvailableDateWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstAvailableDateWebElement(WebDriver driver, Properties properties){
if (getElement_FirstAvailableDateWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABSelectLocation.PAGE, "FirstAvailableDateWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FirstAvailableDateWebElement(driver, properties)==null) return null;
}
FirstAvailableDateWebElement.isDisplayed();
return FirstAvailableDateWebElement;
}

public WebElement verifyEnabled_FirstAvailableDateWebElement(Properties properties) throws Exception {
try{
FirstAvailableDateWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FirstAvailableDateWebElement.isEnabled()) {
throw new Exception("FirstAvailableDateWebElement is not Enabled");
}
return FirstAvailableDateWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstAvailableDateWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABSelectLocation.PAGE, "FirstAvailableDateWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_MoveToNextMonthLabel(Properties properties){
MoveToNextMonthLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MoveToNextMonthLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MoveToNextMonthLabel).click(MoveToNextMonthLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MoveToNextMonthLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MoveToNextMonthLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MoveToNextMonthLabel(){
return MoveToNextMonthLabel.getText();
}

public void assertText_MoveToNextMonthLabel(String expectedValue){
Assert.assertEquals(expectedValue, MoveToNextMonthLabel.getText());
}

public boolean verifyText_MoveToNextMonthLabel(String expectedValue){
if(MoveToNextMonthLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MoveToNextMonthLabel(String attributeName, String expectedValue){
if(MoveToNextMonthLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MoveToNextMonthLabel(WebDriver driver, Properties properties){
if (getElement_MoveToNextMonthLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABSelectLocation.PAGE, "MoveToNextMonthLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MoveToNextMonthLabel(driver, properties)==null) return null;
}
MoveToNextMonthLabel.isDisplayed();
return MoveToNextMonthLabel;
}

public WebElement verifyEnabled_MoveToNextMonthLabel(Properties properties) throws Exception {
try{
MoveToNextMonthLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MoveToNextMonthLabel.isEnabled()) {
throw new Exception("MoveToNextMonthLabel is not Enabled");
}
return MoveToNextMonthLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MoveToNextMonthLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABSelectLocation.PAGE, "MoveToNextMonthLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MoveToNextMonthLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MoveToNextMonthLabel).perform();
MoveToNextMonthLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "VABSelectLocation [SelectAndViewButton]";
if (verifyPresent_SelectAndViewButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABSelectLocation [ContinueButton]";
if (verifyPresent_ContinueButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABSelectLocation [CalendarWebElement]";
if (verifyPresent_CalendarWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABSelectLocation [TimeButton]";
if (verifyPresent_TimeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABSelectLocation [FirstAvailableDateWebElement]";
if (verifyPresent_FirstAvailableDateWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABSelectLocation [MoveToNextMonthLabel]";
if (verifyPresent_MoveToNextMonthLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
