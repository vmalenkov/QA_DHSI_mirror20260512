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

public class ChooseService extends  pageObjects.BasePage {

public static final String PAGE = "CPP.ChooseService";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CPP.json";

@SearchWith (inPage = ChooseService.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TitleLabel")
private WebElement TitleLabel;
private String defaultvalue_TitleLabel = "Choose a service";
public String defaultvalue_TitleLabel (){
return defaultvalue_TitleLabel;
}


@SearchWith (inPage = ChooseService.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProofLabel")
private WebElement ProofLabel;
private String defaultvalue_ProofLabel = "Proof of vaccination";
public String defaultvalue_ProofLabel (){
return defaultvalue_ProofLabel;
}


@SearchWith (inPage = ChooseService.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProofButton")
private WebElement ProofButton;

@SearchWith (inPage = ChooseService.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BookLabel")
private WebElement BookLabel;
private String defaultvalue_BookLabel = "Vaccine appointment booking";
public String defaultvalue_BookLabel (){
return defaultvalue_BookLabel;
}


@SearchWith (inPage = ChooseService.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BookButton")
private WebElement BookButton;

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
ObjectRepository.updateRepository(ChooseService.PAGE, "TitleLabel");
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
return waitForObject(driver, properties, ChooseService.PAGE, "TitleLabel");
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

public void click_ProofLabel(Properties properties){
ProofLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProofLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProofLabel).click(ProofLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProofLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProofLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProofLabel(){
return ProofLabel.getText();
}

public void assertText_ProofLabel(String expectedValue){
Assert.assertEquals(expectedValue, ProofLabel.getText());
}

public boolean verifyText_ProofLabel(String expectedValue){
if(ProofLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProofLabel(String attributeName, String expectedValue){
if(ProofLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProofLabel(WebDriver driver, Properties properties){
if (getElement_ProofLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ChooseService.PAGE, "ProofLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProofLabel(driver, properties)==null) return null;
}
ProofLabel.isDisplayed();
return ProofLabel;
}

public WebElement verifyEnabled_ProofLabel(Properties properties) throws Exception {
try{
ProofLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProofLabel.isEnabled()) {
throw new Exception("ProofLabel is not Enabled");
}
return ProofLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProofLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ChooseService.PAGE, "ProofLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProofLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProofLabel).perform();
ProofLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProofButton(Properties properties){
ProofButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProofButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProofButton).click(ProofButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProofButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProofButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProofButton(String attributeName, String expectedValue){
if(ProofButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProofButton(WebDriver driver, Properties properties){
if (getElement_ProofButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ChooseService.PAGE, "ProofButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProofButton(driver, properties)==null) return null;
}
ProofButton.isDisplayed();
return ProofButton;
}

public WebElement verifyEnabled_ProofButton(Properties properties) throws Exception {
try{
ProofButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProofButton.isEnabled()) {
throw new Exception("ProofButton is not Enabled");
}
return ProofButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProofButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ChooseService.PAGE, "ProofButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_BookLabel(Properties properties){
BookLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BookLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BookLabel).click(BookLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BookLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BookLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_BookLabel(){
return BookLabel.getText();
}

public void assertText_BookLabel(String expectedValue){
Assert.assertEquals(expectedValue, BookLabel.getText());
}

public boolean verifyText_BookLabel(String expectedValue){
if(BookLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_BookLabel(String attributeName, String expectedValue){
if(BookLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BookLabel(WebDriver driver, Properties properties){
if (getElement_BookLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ChooseService.PAGE, "BookLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BookLabel(driver, properties)==null) return null;
}
BookLabel.isDisplayed();
return BookLabel;
}

public WebElement verifyEnabled_BookLabel(Properties properties) throws Exception {
try{
BookLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BookLabel.isEnabled()) {
throw new Exception("BookLabel is not Enabled");
}
return BookLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BookLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ChooseService.PAGE, "BookLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_BookLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BookLabel).perform();
BookLabel.click();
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
ObjectRepository.updateRepository(ChooseService.PAGE, "BookButton");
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
return waitForObject(driver, properties, ChooseService.PAGE, "BookButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ChooseService [TitleLabel]";
if (verifyPresent_TitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ChooseService [ProofLabel]";
if (verifyPresent_ProofLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ChooseService [ProofButton]";
if (verifyPresent_ProofButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ChooseService [BookLabel]";
if (verifyPresent_BookLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ChooseService [BookButton]";
if (verifyPresent_BookButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
