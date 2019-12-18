package pageObjects.ICON;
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

public class TermsOfUsePage extends  pageObjects.BasePage {

public static final String PAGE = "ICON.TermsOfUsePage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_icon.json";

@SearchWith (inPage = TermsOfUsePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AcceptUsePolicyButton")
private WebElement AcceptUsePolicyButton;

@SearchWith (inPage = TermsOfUsePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeclineUsePolicyButton")
private WebElement DeclineUsePolicyButton;

@SearchWith (inPage = TermsOfUsePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReadTermsOfUseLink")
private WebElement ReadTermsOfUseLink;

@SearchWith (inPage = TermsOfUsePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AUPHeaderWebElement")
private WebElement AUPHeaderWebElement;

public void click_AcceptUsePolicyButton(Properties properties){
AcceptUsePolicyButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AcceptUsePolicyButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AcceptUsePolicyButton).click(AcceptUsePolicyButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AcceptUsePolicyButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AcceptUsePolicyButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AcceptUsePolicyButton(String attributeName, String expectedValue){
if(AcceptUsePolicyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AcceptUsePolicyButton(WebDriver driver, Properties properties){
if (getElement_AcceptUsePolicyButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(TermsOfUsePage.PAGE, "AcceptUsePolicyButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AcceptUsePolicyButton(driver, properties)==null) return null;
}
AcceptUsePolicyButton.isDisplayed();
return AcceptUsePolicyButton;
}

public WebElement verifyEnabled_AcceptUsePolicyButton(Properties properties) throws Exception {
try{
AcceptUsePolicyButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AcceptUsePolicyButton.isEnabled()) {
throw new Exception("AcceptUsePolicyButton is not Enabled");
}
return AcceptUsePolicyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AcceptUsePolicyButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, TermsOfUsePage.PAGE, "AcceptUsePolicyButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeclineUsePolicyButton(Properties properties){
DeclineUsePolicyButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeclineUsePolicyButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeclineUsePolicyButton).click(DeclineUsePolicyButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeclineUsePolicyButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeclineUsePolicyButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeclineUsePolicyButton(String attributeName, String expectedValue){
if(DeclineUsePolicyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeclineUsePolicyButton(WebDriver driver, Properties properties){
if (getElement_DeclineUsePolicyButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(TermsOfUsePage.PAGE, "DeclineUsePolicyButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeclineUsePolicyButton(driver, properties)==null) return null;
}
DeclineUsePolicyButton.isDisplayed();
return DeclineUsePolicyButton;
}

public WebElement verifyEnabled_DeclineUsePolicyButton(Properties properties) throws Exception {
try{
DeclineUsePolicyButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeclineUsePolicyButton.isEnabled()) {
throw new Exception("DeclineUsePolicyButton is not Enabled");
}
return DeclineUsePolicyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeclineUsePolicyButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, TermsOfUsePage.PAGE, "DeclineUsePolicyButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReadTermsOfUseLink(Properties properties){
ReadTermsOfUseLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReadTermsOfUseLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReadTermsOfUseLink).click(ReadTermsOfUseLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReadTermsOfUseLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReadTermsOfUseLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReadTermsOfUseLink(){
return ReadTermsOfUseLink.getText();
}

public void assertText_ReadTermsOfUseLink(String expectedValue){
Assert.assertEquals(expectedValue, ReadTermsOfUseLink.getText());
}

public boolean verifyText_ReadTermsOfUseLink(String expectedValue){
if(ReadTermsOfUseLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReadTermsOfUseLink(String attributeName, String expectedValue){
if(ReadTermsOfUseLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReadTermsOfUseLink(WebDriver driver, Properties properties){
if (getElement_ReadTermsOfUseLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(TermsOfUsePage.PAGE, "ReadTermsOfUseLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReadTermsOfUseLink(driver, properties)==null) return null;
}
ReadTermsOfUseLink.isDisplayed();
return ReadTermsOfUseLink;
}

public WebElement verifyEnabled_ReadTermsOfUseLink(Properties properties) throws Exception {
try{
ReadTermsOfUseLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReadTermsOfUseLink.isEnabled()) {
throw new Exception("ReadTermsOfUseLink is not Enabled");
}
return ReadTermsOfUseLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReadTermsOfUseLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, TermsOfUsePage.PAGE, "ReadTermsOfUseLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReadTermsOfUseLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReadTermsOfUseLink).perform();
ReadTermsOfUseLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AUPHeaderWebElement(Properties properties){
AUPHeaderWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AUPHeaderWebElement(){
return AUPHeaderWebElement.getText();
}

public void assertText_AUPHeaderWebElement(String expectedValue){
Assert.assertEquals(expectedValue, AUPHeaderWebElement.getText());
}

public boolean verifyText_AUPHeaderWebElement(String expectedValue){
if(AUPHeaderWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AUPHeaderWebElement(String attributeName, String expectedValue){
if(AUPHeaderWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AUPHeaderWebElement(WebDriver driver, Properties properties){
if (getElement_AUPHeaderWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(TermsOfUsePage.PAGE, "AUPHeaderWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AUPHeaderWebElement(driver, properties)==null) return null;
}
AUPHeaderWebElement.isDisplayed();
return AUPHeaderWebElement;
}

public WebElement verifyEnabled_AUPHeaderWebElement(Properties properties) throws Exception {
try{
AUPHeaderWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AUPHeaderWebElement.isEnabled()) {
throw new Exception("AUPHeaderWebElement is not Enabled");
}
return AUPHeaderWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AUPHeaderWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, TermsOfUsePage.PAGE, "AUPHeaderWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "TermsOfUsePage [AcceptUsePolicyButton]";
if (verifyPresent_AcceptUsePolicyButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "TermsOfUsePage [DeclineUsePolicyButton]";
if (verifyPresent_DeclineUsePolicyButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "TermsOfUsePage [ReadTermsOfUseLink]";
if (verifyPresent_ReadTermsOfUseLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "TermsOfUsePage [AUPHeaderWebElement]";
if (verifyPresent_AUPHeaderWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
