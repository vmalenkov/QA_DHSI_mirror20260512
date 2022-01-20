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

public class Homepage extends  pageObjects.BasePage {

public static final String PAGE = "CPP.Homepage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CPP.json";

@SearchWith (inPage = Homepage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TitleLabel")
private WebElement TitleLabel;
private String defaultvalue_TitleLabel = "COVID-19 vaccination portal";
public String defaultvalue_TitleLabel (){
return defaultvalue_TitleLabel;
}


@SearchWith (inPage = Homepage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TermsOfUseLabel")
private WebElement TermsOfUseLabel;

@SearchWith (inPage = Homepage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BookButton")
private WebElement BookButton;

@SearchWith (inPage = Homepage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "QITLabel")
private WebElement QITLabel;
private String defaultvalue_QITLabel = "You are now in line for COVID-19 vaccination services";
public String defaultvalue_QITLabel (){
return defaultvalue_QITLabel;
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
ObjectRepository.updateRepository(Homepage.PAGE, "TitleLabel");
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
return waitForObject(driver, properties, Homepage.PAGE, "TitleLabel");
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

public void click_TermsOfUseLabel(Properties properties){
TermsOfUseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TermsOfUseLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TermsOfUseLabel).click(TermsOfUseLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TermsOfUseLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TermsOfUseLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TermsOfUseLabel(){
return TermsOfUseLabel.getText();
}

public void assertText_TermsOfUseLabel(String expectedValue){
Assert.assertEquals(expectedValue, TermsOfUseLabel.getText());
}

public boolean verifyText_TermsOfUseLabel(String expectedValue){
if(TermsOfUseLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TermsOfUseLabel(String attributeName, String expectedValue){
if(TermsOfUseLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TermsOfUseLabel(WebDriver driver, Properties properties){
if (getElement_TermsOfUseLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Homepage.PAGE, "TermsOfUseLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TermsOfUseLabel(driver, properties)==null) return null;
}
TermsOfUseLabel.isDisplayed();
return TermsOfUseLabel;
}

public WebElement verifyEnabled_TermsOfUseLabel(Properties properties) throws Exception {
try{
TermsOfUseLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TermsOfUseLabel.isEnabled()) {
throw new Exception("TermsOfUseLabel is not Enabled");
}
return TermsOfUseLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TermsOfUseLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Homepage.PAGE, "TermsOfUseLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TermsOfUseLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TermsOfUseLabel).perform();
TermsOfUseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BookButton(Properties properties){
BookButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BookButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BookButton).click(BookButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BookButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BookButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BookButton(String attributeName, String expectedValue){
if(BookButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BookButton(WebDriver driver, Properties properties){
if (getElement_BookButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Homepage.PAGE, "BookButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BookButton(driver, properties)==null) return null;
}
BookButton.isDisplayed();
return BookButton;
}

public WebElement verifyEnabled_BookButton(Properties properties) throws Exception {
try{
BookButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BookButton.isEnabled()) {
throw new Exception("BookButton is not Enabled");
}
return BookButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BookButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Homepage.PAGE, "BookButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_QITLabel(Properties properties){
QITLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QITLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(QITLabel).click(QITLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QITLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QITLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_QITLabel(){
return QITLabel.getText();
}

public void assertText_QITLabel(String expectedValue){
Assert.assertEquals(expectedValue, QITLabel.getText());
}

public boolean verifyText_QITLabel(String expectedValue){
if(QITLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_QITLabel(String attributeName, String expectedValue){
if(QITLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QITLabel(WebDriver driver, Properties properties){
if (getElement_QITLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Homepage.PAGE, "QITLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_QITLabel(driver, properties)==null) return null;
}
QITLabel.isDisplayed();
return QITLabel;
}

public WebElement verifyEnabled_QITLabel(Properties properties) throws Exception {
try{
QITLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!QITLabel.isEnabled()) {
throw new Exception("QITLabel is not Enabled");
}
return QITLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QITLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Homepage.PAGE, "QITLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QITLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(QITLabel).perform();
QITLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "Homepage [TitleLabel]";
if (verifyPresent_TitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Homepage [TermsOfUseLabel]";
if (verifyPresent_TermsOfUseLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Homepage [BookButton]";
if (verifyPresent_BookButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Homepage [QITLabel]";
if (verifyPresent_QITLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
