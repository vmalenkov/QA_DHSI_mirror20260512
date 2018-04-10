package pageObjects.Panorama;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import utility.Properties;
public class HelpWindow extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='wrapper']/img")
private WebElement LogoWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='wrapper']/a[1]")
private WebElement IMMOnlineHelpLink;
private String defaultvalue_IMMOnlineHelpLink = "Immunization Online Help";
public String defaultvalue_IMMOnlineHelpLink (){
return defaultvalue_IMMOnlineHelpLink;
}


@FindBy(how=How.XPATH, using=".//*[@id='wrapper']/a[2]")
private WebElement IMMKnowledgeBaseLink;
private String defaultvalue_IMMKnowledgeBaseLink = "Immunization Knowledge Base";
public String defaultvalue_IMMKnowledgeBaseLink (){
return defaultvalue_IMMKnowledgeBaseLink;
}


@FindBy(how=How.XPATH, using=".//*[@id='wrapper']/a[3]")
private WebElement INVOnlineHelpLink;
private String defaultvalue_INVOnlineHelpLink = "Inventory Online Help";
public String defaultvalue_INVOnlineHelpLink (){
return defaultvalue_INVOnlineHelpLink;
}


@FindBy(how=How.XPATH, using=".//*[@id='wrapper']/a[4]")
private WebElement INVKnowledgeBaseLink;
private String defaultvalue_INVKnowledgeBaseLink = "Inventory Knowledge Base";
public String defaultvalue_INVKnowledgeBaseLink (){
return defaultvalue_INVKnowledgeBaseLink;
}


@FindBy(how=How.XPATH, using=".//*[@id='wrapper']/a[5]")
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
try{
LogoWebElement.isDisplayed();
return LogoWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
IMMOnlineHelpLink.isDisplayed();
return IMMOnlineHelpLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
IMMKnowledgeBaseLink.isDisplayed();
return IMMKnowledgeBaseLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
INVOnlineHelpLink.isDisplayed();
return INVOnlineHelpLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
INVKnowledgeBaseLink.isDisplayed();
return INVKnowledgeBaseLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_INVKnowledgeBaseLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(INVKnowledgeBaseLink).perform();
INVKnowledgeBaseLink.click();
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
try{
ContactUsLink.isDisplayed();
return ContactUsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactUsLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsLink).perform();
ContactUsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
