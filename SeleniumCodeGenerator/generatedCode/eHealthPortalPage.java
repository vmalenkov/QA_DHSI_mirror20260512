package pageObjects.eHealthPortal;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import utility.Properties;
public class eHealthPortalPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='content']/h1/font")
private WebElement TitleLink;
private String defaultvalue_TitleLink = "This is PPE - PreProduction Environment";
public String defaultvalue_TitleLink (){
return defaultvalue_TitleLink;
}


@FindBy(how=How.XPATH, using=".//*[@id='aLogin']")
private WebElement LoginButton;

@FindBy(how=How.XPATH, using=".//*[@id='login']")
private WebElement LoginTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='password']")
private WebElement PasswordTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='btnLogin']")
private WebElement PanoramaLoginButton;

@FindBy(how=How.XPATH, using=".//*[@id='pt-portlet-content-5723']/a")
private WebElement PanoramaImmunizationLink;

@FindBy(how=How.XPATH, using=".//a[contains(text(), 'Panorama')]")
private WebElement PanoramaLink;

@FindBy(how=How.XPATH, using=".//*[@id='navtab01']/ul/li[1]/a/span")
private WebElement PanoramaMenuLink;

@FindBy(how=How.XPATH, using=".//*[@id='navtab01']/a/span")
private WebElement ApplicationMenuLink;

public void click_TitleLink(){
TitleLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TitleLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(TitleLink).click(TitleLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TitleLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TitleLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_TitleLink(){
return TitleLink.getText();
}

public void assertText_TitleLink(String expectedValue){
Assert.assertEquals(expectedValue, TitleLink.getText());
}

public boolean verifyText_TitleLink(String expectedValue){
if(TitleLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TitleLink(String attributeName, String expectedValue){
if(TitleLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TitleLink(){
try{
TitleLink.isDisplayed();
return TitleLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TitleLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(TitleLink).perform();
TitleLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LoginButton(){
LoginButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LoginButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LoginButton).click(LoginButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LoginButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LoginButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LoginButton(String attributeName, String expectedValue){
if(LoginButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LoginButton(){
try{
LoginButton.isDisplayed();
return LoginButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_LoginTextBox(String expectedValue, long millis) throws Exception {
LoginTextBox.clear();
if(expectedValue.trim().length()>0){
LoginTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LoginTextBox(){
LoginTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LoginTextBox(){
LoginTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_LoginTextBox(){
return LoginTextBox.getAttribute("value");
}

public void assertText_LoginTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LoginTextBox.getText());
}

public boolean verifyText_LoginTextBox(String expectedValue){
if(LoginTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LoginTextBox(String attributeName, String expectedValue){
if(LoginTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LoginTextBox(){
try{
LoginTextBox.isDisplayed();
return LoginTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LoginTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LoginTextBox).perform();
LoginTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_PasswordTextBox(String expectedValue, long millis) throws Exception {
PasswordTextBox.clear();
if(expectedValue.trim().length()>0){
PasswordTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PasswordTextBox(){
PasswordTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PasswordTextBox(){
PasswordTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PasswordTextBox(){
return PasswordTextBox.getAttribute("value");
}

public void assertText_PasswordTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PasswordTextBox.getText());
}

public boolean verifyText_PasswordTextBox(String expectedValue){
if(PasswordTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PasswordTextBox(String attributeName, String expectedValue){
if(PasswordTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PasswordTextBox(){
try{
PasswordTextBox.isDisplayed();
return PasswordTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PasswordTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PasswordTextBox).perform();
PasswordTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaLoginButton(){
PanoramaLoginButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaLoginButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaLoginButton).click(PanoramaLoginButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaLoginButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaLoginButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PanoramaLoginButton(String attributeName, String expectedValue){
if(PanoramaLoginButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PanoramaLoginButton(){
try{
PanoramaLoginButton.isDisplayed();
return PanoramaLoginButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PanoramaImmunizationLink(){
PanoramaImmunizationLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaImmunizationLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaImmunizationLink).click(PanoramaImmunizationLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaImmunizationLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaImmunizationLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PanoramaImmunizationLink(){
return PanoramaImmunizationLink.getText();
}

public void assertText_PanoramaImmunizationLink(String expectedValue){
Assert.assertEquals(expectedValue, PanoramaImmunizationLink.getText());
}

public boolean verifyText_PanoramaImmunizationLink(String expectedValue){
if(PanoramaImmunizationLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PanoramaImmunizationLink(String attributeName, String expectedValue){
if(PanoramaImmunizationLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PanoramaImmunizationLink(){
try{
PanoramaImmunizationLink.isDisplayed();
return PanoramaImmunizationLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PanoramaImmunizationLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaImmunizationLink).perform();
PanoramaImmunizationLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaLink(){
PanoramaLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaLink).click(PanoramaLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PanoramaLink(){
return PanoramaLink.getText();
}

public void assertText_PanoramaLink(String expectedValue){
Assert.assertEquals(expectedValue, PanoramaLink.getText());
}

public boolean verifyText_PanoramaLink(String expectedValue){
if(PanoramaLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PanoramaLink(String attributeName, String expectedValue){
if(PanoramaLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PanoramaLink(){
try{
PanoramaLink.isDisplayed();
return PanoramaLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PanoramaLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaLink).perform();
PanoramaLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaMenuLink(){
PanoramaMenuLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaMenuLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaMenuLink).click(PanoramaMenuLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaMenuLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaMenuLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PanoramaMenuLink(){
return PanoramaMenuLink.getText();
}

public void assertText_PanoramaMenuLink(String expectedValue){
Assert.assertEquals(expectedValue, PanoramaMenuLink.getText());
}

public boolean verifyText_PanoramaMenuLink(String expectedValue){
if(PanoramaMenuLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PanoramaMenuLink(String attributeName, String expectedValue){
if(PanoramaMenuLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PanoramaMenuLink(){
try{
PanoramaMenuLink.isDisplayed();
return PanoramaMenuLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PanoramaMenuLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaMenuLink).perform();
PanoramaMenuLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplicationMenuLink(){
ApplicationMenuLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplicationMenuLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ApplicationMenuLink).click(ApplicationMenuLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplicationMenuLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplicationMenuLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ApplicationMenuLink(){
return ApplicationMenuLink.getText();
}

public void assertText_ApplicationMenuLink(String expectedValue){
Assert.assertEquals(expectedValue, ApplicationMenuLink.getText());
}

public boolean verifyText_ApplicationMenuLink(String expectedValue){
if(ApplicationMenuLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ApplicationMenuLink(String attributeName, String expectedValue){
if(ApplicationMenuLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplicationMenuLink(){
try{
ApplicationMenuLink.isDisplayed();
return ApplicationMenuLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ApplicationMenuLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ApplicationMenuLink).perform();
ApplicationMenuLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
