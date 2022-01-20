package pageObjects.VAB;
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

public class Home extends  pageObjects.BasePage {

public static final String PAGE = "VAB.Home";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CPP.json";

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectLanguageButton")
private WebElement SelectLanguageButton;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EnglishLabel")
private WebElement EnglishLabel;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FrenchLabel")
private WebElement FrenchLabel;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgreeAndBookButton")
private WebElement AgreeAndBookButton;

public void click_SelectLanguageButton(Properties properties){
SelectLanguageButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectLanguageButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SelectLanguageButton).click(SelectLanguageButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectLanguageButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SelectLanguageButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectLanguageButton(String attributeName, String expectedValue){
if(SelectLanguageButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectLanguageButton(WebDriver driver, Properties properties){
if (getElement_SelectLanguageButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "SelectLanguageButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectLanguageButton(driver, properties)==null) return null;
}
SelectLanguageButton.isDisplayed();
return SelectLanguageButton;
}

public WebElement verifyEnabled_SelectLanguageButton(Properties properties) throws Exception {
try{
SelectLanguageButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectLanguageButton.isEnabled()) {
throw new Exception("SelectLanguageButton is not Enabled");
}
return SelectLanguageButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectLanguageButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "SelectLanguageButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_EnglishLabel(Properties properties){
EnglishLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EnglishLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EnglishLabel).click(EnglishLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EnglishLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EnglishLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EnglishLabel(){
return EnglishLabel.getText();
}

public void assertText_EnglishLabel(String expectedValue){
Assert.assertEquals(expectedValue, EnglishLabel.getText());
}

public boolean verifyText_EnglishLabel(String expectedValue){
if(EnglishLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EnglishLabel(String attributeName, String expectedValue){
if(EnglishLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EnglishLabel(WebDriver driver, Properties properties){
if (getElement_EnglishLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "EnglishLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EnglishLabel(driver, properties)==null) return null;
}
EnglishLabel.isDisplayed();
return EnglishLabel;
}

public WebElement verifyEnabled_EnglishLabel(Properties properties) throws Exception {
try{
EnglishLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EnglishLabel.isEnabled()) {
throw new Exception("EnglishLabel is not Enabled");
}
return EnglishLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EnglishLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "EnglishLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EnglishLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EnglishLabel).perform();
EnglishLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FrenchLabel(Properties properties){
FrenchLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FrenchLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FrenchLabel).click(FrenchLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FrenchLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FrenchLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FrenchLabel(){
return FrenchLabel.getText();
}

public void assertText_FrenchLabel(String expectedValue){
Assert.assertEquals(expectedValue, FrenchLabel.getText());
}

public boolean verifyText_FrenchLabel(String expectedValue){
if(FrenchLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FrenchLabel(String attributeName, String expectedValue){
if(FrenchLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FrenchLabel(WebDriver driver, Properties properties){
if (getElement_FrenchLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "FrenchLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FrenchLabel(driver, properties)==null) return null;
}
FrenchLabel.isDisplayed();
return FrenchLabel;
}

public WebElement verifyEnabled_FrenchLabel(Properties properties) throws Exception {
try{
FrenchLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FrenchLabel.isEnabled()) {
throw new Exception("FrenchLabel is not Enabled");
}
return FrenchLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FrenchLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "FrenchLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FrenchLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FrenchLabel).perform();
FrenchLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgreeAndBookButton(Properties properties){
AgreeAndBookButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgreeAndBookButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgreeAndBookButton).click(AgreeAndBookButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgreeAndBookButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AgreeAndBookButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AgreeAndBookButton(String attributeName, String expectedValue){
if(AgreeAndBookButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgreeAndBookButton(WebDriver driver, Properties properties){
if (getElement_AgreeAndBookButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "AgreeAndBookButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AgreeAndBookButton(driver, properties)==null) return null;
}
AgreeAndBookButton.isDisplayed();
return AgreeAndBookButton;
}

public WebElement verifyEnabled_AgreeAndBookButton(Properties properties) throws Exception {
try{
AgreeAndBookButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AgreeAndBookButton.isEnabled()) {
throw new Exception("AgreeAndBookButton is not Enabled");
}
return AgreeAndBookButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgreeAndBookButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "AgreeAndBookButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "Home [SelectLanguageButton]";
if (verifyPresent_SelectLanguageButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [EnglishLabel]";
if (verifyPresent_EnglishLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [FrenchLabel]";
if (verifyPresent_FrenchLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [AgreeAndBookButton]";
if (verifyPresent_AgreeAndBookButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
