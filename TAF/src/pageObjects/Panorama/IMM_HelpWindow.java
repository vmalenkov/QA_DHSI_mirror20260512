package pageObjects.Panorama;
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

public class IMM_HelpWindow extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.IMM_HelpWindow";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = IMM_HelpWindow.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LogoWebElement")
private WebElement LogoWebElement;

@SearchWith (inPage = IMM_HelpWindow.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IMMOnlineHelpLink")
private WebElement IMMOnlineHelpLink;
private String defaultvalue_IMMOnlineHelpLink = "Immunization Online Help";
public String defaultvalue_IMMOnlineHelpLink (){
return defaultvalue_IMMOnlineHelpLink;
}


@SearchWith (inPage = IMM_HelpWindow.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IMMKnowledgeBaseLink")
private WebElement IMMKnowledgeBaseLink;
private String defaultvalue_IMMKnowledgeBaseLink = "Immunization Knowledge Base";
public String defaultvalue_IMMKnowledgeBaseLink (){
return defaultvalue_IMMKnowledgeBaseLink;
}


@SearchWith (inPage = IMM_HelpWindow.PAGE, locatorsFile = ObjectRepositoryJSON, name = "INVOnlineHelpLink")
private WebElement INVOnlineHelpLink;
private String defaultvalue_INVOnlineHelpLink = "Inventory Online Help";
public String defaultvalue_INVOnlineHelpLink (){
return defaultvalue_INVOnlineHelpLink;
}


@SearchWith (inPage = IMM_HelpWindow.PAGE, locatorsFile = ObjectRepositoryJSON, name = "INVKnowledgeBaseLink")
private WebElement INVKnowledgeBaseLink;
private String defaultvalue_INVKnowledgeBaseLink = "Inventory Knowledge Base";
public String defaultvalue_INVKnowledgeBaseLink (){
return defaultvalue_INVKnowledgeBaseLink;
}


@SearchWith (inPage = IMM_HelpWindow.PAGE, locatorsFile = ObjectRepositoryJSON, name = "INVOGPMSSOnlineHelpLink")
private WebElement INVOGPMSSOnlineHelpLink;
private String defaultvalue_INVOGPMSSOnlineHelpLink = "OGPMSS Online Help";
public String defaultvalue_INVOGPMSSOnlineHelpLink (){
return defaultvalue_INVOGPMSSOnlineHelpLink;
}


@SearchWith (inPage = IMM_HelpWindow.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContactUsLink")
private WebElement ContactUsLink;
private String defaultvalue_ContactUsLink = "Contact Us";
public String defaultvalue_ContactUsLink (){
return defaultvalue_ContactUsLink;
}


public void click_LogoWebElement(){
LogoWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_LogoWebElement(){
return LogoWebElement.getText();
}

public void assertText_LogoWebElement(String expectedValue){
Assert.assertEquals(expectedValue, LogoWebElement.getText());
}

public boolean verifyText_LogoWebElement(String expectedValue){
if(LogoWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LogoWebElement(String attributeName, String expectedValue){
if(LogoWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LogoWebElement(){
if (getElement_LogoWebElement() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "LogoWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_LogoWebElement()==null) return null;
}
LogoWebElement.isDisplayed();
return LogoWebElement;
}

public WebElement verifyEnabled_LogoWebElement() throws Exception {
try{
LogoWebElement.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LogoWebElement.isEnabled()) {
throw new Exception("LogoWebElement is not Enabled");
}
return LogoWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LogoWebElement(){
try{
return waitForObject(this.PAGE, "LogoWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_IMMOnlineHelpLink(){
IMMOnlineHelpLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_IMMOnlineHelpLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(IMMOnlineHelpLink).click(IMMOnlineHelpLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_IMMOnlineHelpLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", IMMOnlineHelpLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_IMMOnlineHelpLink(){
return IMMOnlineHelpLink.getText();
}

public void assertText_IMMOnlineHelpLink(String expectedValue){
Assert.assertEquals(expectedValue, IMMOnlineHelpLink.getText());
}

public boolean verifyText_IMMOnlineHelpLink(String expectedValue){
if(IMMOnlineHelpLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_IMMOnlineHelpLink(String attributeName, String expectedValue){
if(IMMOnlineHelpLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IMMOnlineHelpLink(){
if (getElement_IMMOnlineHelpLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "IMMOnlineHelpLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_IMMOnlineHelpLink()==null) return null;
}
IMMOnlineHelpLink.isDisplayed();
return IMMOnlineHelpLink;
}

public WebElement verifyEnabled_IMMOnlineHelpLink() throws Exception {
try{
IMMOnlineHelpLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!IMMOnlineHelpLink.isEnabled()) {
throw new Exception("IMMOnlineHelpLink is not Enabled");
}
return IMMOnlineHelpLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IMMOnlineHelpLink(){
try{
return waitForObject(this.PAGE, "IMMOnlineHelpLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_IMMOnlineHelpLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(IMMOnlineHelpLink).perform();
IMMOnlineHelpLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_IMMKnowledgeBaseLink(){
IMMKnowledgeBaseLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_IMMKnowledgeBaseLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(IMMKnowledgeBaseLink).click(IMMKnowledgeBaseLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_IMMKnowledgeBaseLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", IMMKnowledgeBaseLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_IMMKnowledgeBaseLink(){
return IMMKnowledgeBaseLink.getText();
}

public void assertText_IMMKnowledgeBaseLink(String expectedValue){
Assert.assertEquals(expectedValue, IMMKnowledgeBaseLink.getText());
}

public boolean verifyText_IMMKnowledgeBaseLink(String expectedValue){
if(IMMKnowledgeBaseLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_IMMKnowledgeBaseLink(String attributeName, String expectedValue){
if(IMMKnowledgeBaseLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IMMKnowledgeBaseLink(){
if (getElement_IMMKnowledgeBaseLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "IMMKnowledgeBaseLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_IMMKnowledgeBaseLink()==null) return null;
}
IMMKnowledgeBaseLink.isDisplayed();
return IMMKnowledgeBaseLink;
}

public WebElement verifyEnabled_IMMKnowledgeBaseLink() throws Exception {
try{
IMMKnowledgeBaseLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!IMMKnowledgeBaseLink.isEnabled()) {
throw new Exception("IMMKnowledgeBaseLink is not Enabled");
}
return IMMKnowledgeBaseLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IMMKnowledgeBaseLink(){
try{
return waitForObject(this.PAGE, "IMMKnowledgeBaseLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_IMMKnowledgeBaseLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(IMMKnowledgeBaseLink).perform();
IMMKnowledgeBaseLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_INVOnlineHelpLink(){
INVOnlineHelpLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_INVOnlineHelpLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(INVOnlineHelpLink).click(INVOnlineHelpLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_INVOnlineHelpLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", INVOnlineHelpLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_INVOnlineHelpLink(){
return INVOnlineHelpLink.getText();
}

public void assertText_INVOnlineHelpLink(String expectedValue){
Assert.assertEquals(expectedValue, INVOnlineHelpLink.getText());
}

public boolean verifyText_INVOnlineHelpLink(String expectedValue){
if(INVOnlineHelpLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_INVOnlineHelpLink(String attributeName, String expectedValue){
if(INVOnlineHelpLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_INVOnlineHelpLink(){
if (getElement_INVOnlineHelpLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "INVOnlineHelpLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_INVOnlineHelpLink()==null) return null;
}
INVOnlineHelpLink.isDisplayed();
return INVOnlineHelpLink;
}

public WebElement verifyEnabled_INVOnlineHelpLink() throws Exception {
try{
INVOnlineHelpLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!INVOnlineHelpLink.isEnabled()) {
throw new Exception("INVOnlineHelpLink is not Enabled");
}
return INVOnlineHelpLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_INVOnlineHelpLink(){
try{
return waitForObject(this.PAGE, "INVOnlineHelpLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_INVOnlineHelpLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(INVOnlineHelpLink).perform();
INVOnlineHelpLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_INVKnowledgeBaseLink(){
INVKnowledgeBaseLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_INVKnowledgeBaseLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(INVKnowledgeBaseLink).click(INVKnowledgeBaseLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_INVKnowledgeBaseLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", INVKnowledgeBaseLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_INVKnowledgeBaseLink(){
return INVKnowledgeBaseLink.getText();
}

public void assertText_INVKnowledgeBaseLink(String expectedValue){
Assert.assertEquals(expectedValue, INVKnowledgeBaseLink.getText());
}

public boolean verifyText_INVKnowledgeBaseLink(String expectedValue){
if(INVKnowledgeBaseLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_INVKnowledgeBaseLink(String attributeName, String expectedValue){
if(INVKnowledgeBaseLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_INVKnowledgeBaseLink(){
if (getElement_INVKnowledgeBaseLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "INVKnowledgeBaseLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_INVKnowledgeBaseLink()==null) return null;
}
INVKnowledgeBaseLink.isDisplayed();
return INVKnowledgeBaseLink;
}

public WebElement verifyEnabled_INVKnowledgeBaseLink() throws Exception {
try{
INVKnowledgeBaseLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!INVKnowledgeBaseLink.isEnabled()) {
throw new Exception("INVKnowledgeBaseLink is not Enabled");
}
return INVKnowledgeBaseLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_INVKnowledgeBaseLink(){
try{
return waitForObject(this.PAGE, "INVKnowledgeBaseLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_INVKnowledgeBaseLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(INVKnowledgeBaseLink).perform();
INVKnowledgeBaseLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_INVOGPMSSOnlineHelpLink(){
INVOGPMSSOnlineHelpLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_INVOGPMSSOnlineHelpLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(INVOGPMSSOnlineHelpLink).click(INVOGPMSSOnlineHelpLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_INVOGPMSSOnlineHelpLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", INVOGPMSSOnlineHelpLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_INVOGPMSSOnlineHelpLink(){
return INVOGPMSSOnlineHelpLink.getText();
}

public void assertText_INVOGPMSSOnlineHelpLink(String expectedValue){
Assert.assertEquals(expectedValue, INVOGPMSSOnlineHelpLink.getText());
}

public boolean verifyText_INVOGPMSSOnlineHelpLink(String expectedValue){
if(INVOGPMSSOnlineHelpLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_INVOGPMSSOnlineHelpLink(String attributeName, String expectedValue){
if(INVOGPMSSOnlineHelpLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_INVOGPMSSOnlineHelpLink(){
if (getElement_INVOGPMSSOnlineHelpLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "INVOGPMSSOnlineHelpLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_INVOGPMSSOnlineHelpLink()==null) return null;
}
INVOGPMSSOnlineHelpLink.isDisplayed();
return INVOGPMSSOnlineHelpLink;
}

public WebElement verifyEnabled_INVOGPMSSOnlineHelpLink() throws Exception {
try{
INVOGPMSSOnlineHelpLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!INVOGPMSSOnlineHelpLink.isEnabled()) {
throw new Exception("INVOGPMSSOnlineHelpLink is not Enabled");
}
return INVOGPMSSOnlineHelpLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_INVOGPMSSOnlineHelpLink(){
try{
return waitForObject(this.PAGE, "INVOGPMSSOnlineHelpLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_INVOGPMSSOnlineHelpLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(INVOGPMSSOnlineHelpLink).perform();
INVOGPMSSOnlineHelpLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsLink(){
ContactUsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsLink).click(ContactUsLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContactUsLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ContactUsLink(){
return ContactUsLink.getText();
}

public void assertText_ContactUsLink(String expectedValue){
Assert.assertEquals(expectedValue, ContactUsLink.getText());
}

public boolean verifyText_ContactUsLink(String expectedValue){
if(ContactUsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactUsLink(String attributeName, String expectedValue){
if(ContactUsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactUsLink(){
if (getElement_ContactUsLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ContactUsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ContactUsLink()==null) return null;
}
ContactUsLink.isDisplayed();
return ContactUsLink;
}

public WebElement verifyEnabled_ContactUsLink() throws Exception {
try{
ContactUsLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ContactUsLink.isEnabled()) {
throw new Exception("ContactUsLink is not Enabled");
}
return ContactUsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContactUsLink(){
try{
return waitForObject(this.PAGE, "ContactUsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactUsLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsLink).perform();
ContactUsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "IMM_HelpWindow [LogoWebElement]";
if (verifyPresent_LogoWebElement() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_HelpWindow [IMMOnlineHelpLink]";
if (verifyPresent_IMMOnlineHelpLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_HelpWindow [IMMKnowledgeBaseLink]";
if (verifyPresent_IMMKnowledgeBaseLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_HelpWindow [INVOnlineHelpLink]";
if (verifyPresent_INVOnlineHelpLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_HelpWindow [INVKnowledgeBaseLink]";
if (verifyPresent_INVKnowledgeBaseLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_HelpWindow [INVOGPMSSOnlineHelpLink]";
if (verifyPresent_INVOGPMSSOnlineHelpLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_HelpWindow [ContactUsLink]";
if (verifyPresent_ContactUsLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
