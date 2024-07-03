package pageObjects.eHealthPortal;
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

public class eHealthPortalPage extends  pageObjects.BasePage {

public static final String PAGE = "eHealthPortal.eHealthPortalPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TitleLink")
private WebElement TitleLink;
private String defaultvalue_TitleLink = "PPE Environment";
public String defaultvalue_TitleLink (){
return defaultvalue_TitleLink;
}


@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LoginButton")
private WebElement LoginButton;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LoginTextBox")
private WebElement LoginTextBox;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PasswordTextBox")
private WebElement PasswordTextBox;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PanoramaLoginButton")
private WebElement PanoramaLoginButton;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ApplicationMenuLink")
private WebElement ApplicationMenuLink;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationsLink")
private WebElement ImmunizationsLink;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationsGDCLink")
private WebElement ImmunizationsGDCLink;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventoryLink")
private WebElement InventoryLink;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PanoramaImmunizationPPELink")
private WebElement PanoramaImmunizationPPELink;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PanoramaInventoryPPELink")
private WebElement PanoramaInventoryPPELink;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgreeButton")
private WebElement AgreeButton;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SignInButton")
private WebElement SignInButton;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OneIdButton")
private WebElement OneIdButton;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LoginIdTextBox")
private WebElement LoginIdTextBox;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PasswordIdTextBox")
private WebElement PasswordIdTextBox;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LoginIdButton")
private WebElement LoginIdButton;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SecurityQuestionsTextBox")
private WebElement SecurityQuestionsTextBox;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContinueButton")
private WebElement ContinueButton;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PanoramaImmunizationPPEClLink")
private WebElement PanoramaImmunizationPPEClLink;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PanoramaInventoryPPEClLink")
private WebElement PanoramaInventoryPPEClLink;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PanoramaAUPButton")
private WebElement PanoramaAUPButton;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContinueTermsButton")
private WebElement ContinueTermsButton;

public void click_TitleLink(Properties properties){
TitleLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TitleLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TitleLink).click(TitleLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TitleLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TitleLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_TitleLink(WebDriver driver, Properties properties){
if (getElement_TitleLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "TitleLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TitleLink(driver, properties)==null) return null;
}
TitleLink.isDisplayed();
return TitleLink;
}

public WebElement verifyEnabled_TitleLink(Properties properties) throws Exception {
try{
TitleLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TitleLink.isEnabled()) {
throw new Exception("TitleLink is not Enabled");
}
return TitleLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TitleLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "TitleLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TitleLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TitleLink).perform();
TitleLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LoginButton(Properties properties){
LoginButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LoginButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LoginButton).click(LoginButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LoginButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LoginButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LoginButton(String attributeName, String expectedValue){
if(LoginButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LoginButton(WebDriver driver, Properties properties){
if (getElement_LoginButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "LoginButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LoginButton(driver, properties)==null) return null;
}
LoginButton.isDisplayed();
return LoginButton;
}

public WebElement verifyEnabled_LoginButton(Properties properties) throws Exception {
try{
LoginButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LoginButton.isEnabled()) {
throw new Exception("LoginButton is not Enabled");
}
return LoginButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LoginButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "LoginButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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

public  void clear_LoginTextBox(Properties properties){
LoginTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LoginTextBox(Properties properties){
LoginTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_LoginTextBox(WebDriver driver, Properties properties){
if (getElement_LoginTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "LoginTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LoginTextBox(driver, properties)==null) return null;
}
LoginTextBox.isDisplayed();
return LoginTextBox;
}

public WebElement verifyEnabled_LoginTextBox(Properties properties) throws Exception {
try{
LoginTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LoginTextBox.isEnabled()) {
throw new Exception("LoginTextBox is not Enabled");
}
return LoginTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LoginTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "LoginTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LoginTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LoginTextBox).perform();
LoginTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PasswordTextBox(String expectedValue, long millis) throws Exception {
PasswordTextBox.clear();
if(expectedValue.trim().length()>0){
PasswordTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PasswordTextBox(Properties properties){
PasswordTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PasswordTextBox(Properties properties){
PasswordTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PasswordTextBox(WebDriver driver, Properties properties){
if (getElement_PasswordTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "PasswordTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PasswordTextBox(driver, properties)==null) return null;
}
PasswordTextBox.isDisplayed();
return PasswordTextBox;
}

public WebElement verifyEnabled_PasswordTextBox(Properties properties) throws Exception {
try{
PasswordTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PasswordTextBox.isEnabled()) {
throw new Exception("PasswordTextBox is not Enabled");
}
return PasswordTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PasswordTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "PasswordTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PasswordTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PasswordTextBox).perform();
PasswordTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaLoginButton(Properties properties){
PanoramaLoginButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaLoginButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaLoginButton).click(PanoramaLoginButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaLoginButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaLoginButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PanoramaLoginButton(String attributeName, String expectedValue){
if(PanoramaLoginButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PanoramaLoginButton(WebDriver driver, Properties properties){
if (getElement_PanoramaLoginButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "PanoramaLoginButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PanoramaLoginButton(driver, properties)==null) return null;
}
PanoramaLoginButton.isDisplayed();
return PanoramaLoginButton;
}

public WebElement verifyEnabled_PanoramaLoginButton(Properties properties) throws Exception {
try{
PanoramaLoginButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PanoramaLoginButton.isEnabled()) {
throw new Exception("PanoramaLoginButton is not Enabled");
}
return PanoramaLoginButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PanoramaLoginButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "PanoramaLoginButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ApplicationMenuLink(Properties properties){
ApplicationMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplicationMenuLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ApplicationMenuLink).click(ApplicationMenuLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplicationMenuLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplicationMenuLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ApplicationMenuLink(WebDriver driver, Properties properties){
if (getElement_ApplicationMenuLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "ApplicationMenuLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ApplicationMenuLink(driver, properties)==null) return null;
}
ApplicationMenuLink.isDisplayed();
return ApplicationMenuLink;
}

public WebElement verifyEnabled_ApplicationMenuLink(Properties properties) throws Exception {
try{
ApplicationMenuLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ApplicationMenuLink.isEnabled()) {
throw new Exception("ApplicationMenuLink is not Enabled");
}
return ApplicationMenuLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApplicationMenuLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "ApplicationMenuLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ApplicationMenuLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ApplicationMenuLink).perform();
ApplicationMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationsLink(Properties properties){
ImmunizationsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationsLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationsLink).click(ImmunizationsLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationsLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationsLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationsLink(){
return ImmunizationsLink.getText();
}

public void assertText_ImmunizationsLink(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationsLink.getText());
}

public boolean verifyText_ImmunizationsLink(String expectedValue){
if(ImmunizationsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationsLink(String attributeName, String expectedValue){
if(ImmunizationsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationsLink(WebDriver driver, Properties properties){
if (getElement_ImmunizationsLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "ImmunizationsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizationsLink(driver, properties)==null) return null;
}
ImmunizationsLink.isDisplayed();
return ImmunizationsLink;
}

public WebElement verifyEnabled_ImmunizationsLink(Properties properties) throws Exception {
try{
ImmunizationsLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizationsLink.isEnabled()) {
throw new Exception("ImmunizationsLink is not Enabled");
}
return ImmunizationsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationsLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "ImmunizationsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationsLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationsLink).perform();
ImmunizationsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationsGDCLink(Properties properties){
ImmunizationsGDCLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationsGDCLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationsGDCLink).click(ImmunizationsGDCLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationsGDCLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationsGDCLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationsGDCLink(){
return ImmunizationsGDCLink.getText();
}

public void assertText_ImmunizationsGDCLink(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationsGDCLink.getText());
}

public boolean verifyText_ImmunizationsGDCLink(String expectedValue){
if(ImmunizationsGDCLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationsGDCLink(String attributeName, String expectedValue){
if(ImmunizationsGDCLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationsGDCLink(WebDriver driver, Properties properties){
if (getElement_ImmunizationsGDCLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "ImmunizationsGDCLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizationsGDCLink(driver, properties)==null) return null;
}
ImmunizationsGDCLink.isDisplayed();
return ImmunizationsGDCLink;
}

public WebElement verifyEnabled_ImmunizationsGDCLink(Properties properties) throws Exception {
try{
ImmunizationsGDCLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizationsGDCLink.isEnabled()) {
throw new Exception("ImmunizationsGDCLink is not Enabled");
}
return ImmunizationsGDCLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationsGDCLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "ImmunizationsGDCLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationsGDCLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationsGDCLink).perform();
ImmunizationsGDCLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryLink(Properties properties){
InventoryLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryLink).click(InventoryLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventoryLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InventoryLink(){
return InventoryLink.getText();
}

public void assertText_InventoryLink(String expectedValue){
Assert.assertEquals(expectedValue, InventoryLink.getText());
}

public boolean verifyText_InventoryLink(String expectedValue){
if(InventoryLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InventoryLink(String attributeName, String expectedValue){
if(InventoryLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventoryLink(WebDriver driver, Properties properties){
if (getElement_InventoryLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "InventoryLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InventoryLink(driver, properties)==null) return null;
}
InventoryLink.isDisplayed();
return InventoryLink;
}

public WebElement verifyEnabled_InventoryLink(Properties properties) throws Exception {
try{
InventoryLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InventoryLink.isEnabled()) {
throw new Exception("InventoryLink is not Enabled");
}
return InventoryLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventoryLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "InventoryLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InventoryLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryLink).perform();
InventoryLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaImmunizationPPELink(Properties properties){
PanoramaImmunizationPPELink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaImmunizationPPELink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaImmunizationPPELink).click(PanoramaImmunizationPPELink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaImmunizationPPELink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaImmunizationPPELink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PanoramaImmunizationPPELink(){
return PanoramaImmunizationPPELink.getText();
}

public void assertText_PanoramaImmunizationPPELink(String expectedValue){
Assert.assertEquals(expectedValue, PanoramaImmunizationPPELink.getText());
}

public boolean verifyText_PanoramaImmunizationPPELink(String expectedValue){
if(PanoramaImmunizationPPELink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PanoramaImmunizationPPELink(String attributeName, String expectedValue){
if(PanoramaImmunizationPPELink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PanoramaImmunizationPPELink(WebDriver driver, Properties properties){
if (getElement_PanoramaImmunizationPPELink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "PanoramaImmunizationPPELink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PanoramaImmunizationPPELink(driver, properties)==null) return null;
}
PanoramaImmunizationPPELink.isDisplayed();
return PanoramaImmunizationPPELink;
}

public WebElement verifyEnabled_PanoramaImmunizationPPELink(Properties properties) throws Exception {
try{
PanoramaImmunizationPPELink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PanoramaImmunizationPPELink.isEnabled()) {
throw new Exception("PanoramaImmunizationPPELink is not Enabled");
}
return PanoramaImmunizationPPELink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PanoramaImmunizationPPELink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "PanoramaImmunizationPPELink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PanoramaImmunizationPPELink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaImmunizationPPELink).perform();
PanoramaImmunizationPPELink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaInventoryPPELink(Properties properties){
PanoramaInventoryPPELink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaInventoryPPELink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaInventoryPPELink).click(PanoramaInventoryPPELink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaInventoryPPELink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaInventoryPPELink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PanoramaInventoryPPELink(){
return PanoramaInventoryPPELink.getText();
}

public void assertText_PanoramaInventoryPPELink(String expectedValue){
Assert.assertEquals(expectedValue, PanoramaInventoryPPELink.getText());
}

public boolean verifyText_PanoramaInventoryPPELink(String expectedValue){
if(PanoramaInventoryPPELink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PanoramaInventoryPPELink(String attributeName, String expectedValue){
if(PanoramaInventoryPPELink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PanoramaInventoryPPELink(WebDriver driver, Properties properties){
if (getElement_PanoramaInventoryPPELink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "PanoramaInventoryPPELink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PanoramaInventoryPPELink(driver, properties)==null) return null;
}
PanoramaInventoryPPELink.isDisplayed();
return PanoramaInventoryPPELink;
}

public WebElement verifyEnabled_PanoramaInventoryPPELink(Properties properties) throws Exception {
try{
PanoramaInventoryPPELink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PanoramaInventoryPPELink.isEnabled()) {
throw new Exception("PanoramaInventoryPPELink is not Enabled");
}
return PanoramaInventoryPPELink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PanoramaInventoryPPELink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "PanoramaInventoryPPELink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PanoramaInventoryPPELink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaInventoryPPELink).perform();
PanoramaInventoryPPELink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgreeButton(Properties properties){
AgreeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgreeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgreeButton).click(AgreeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgreeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AgreeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AgreeButton(String attributeName, String expectedValue){
if(AgreeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgreeButton(WebDriver driver, Properties properties){
if (getElement_AgreeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "AgreeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AgreeButton(driver, properties)==null) return null;
}
AgreeButton.isDisplayed();
return AgreeButton;
}

public WebElement verifyEnabled_AgreeButton(Properties properties) throws Exception {
try{
AgreeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AgreeButton.isEnabled()) {
throw new Exception("AgreeButton is not Enabled");
}
return AgreeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgreeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "AgreeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SignInButton(Properties properties){
SignInButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SignInButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SignInButton).click(SignInButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SignInButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SignInButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SignInButton(String attributeName, String expectedValue){
if(SignInButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SignInButton(WebDriver driver, Properties properties){
if (getElement_SignInButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "SignInButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SignInButton(driver, properties)==null) return null;
}
SignInButton.isDisplayed();
return SignInButton;
}

public WebElement verifyEnabled_SignInButton(Properties properties) throws Exception {
try{
SignInButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SignInButton.isEnabled()) {
throw new Exception("SignInButton is not Enabled");
}
return SignInButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SignInButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "SignInButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_OneIdButton(Properties properties){
OneIdButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OneIdButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OneIdButton).click(OneIdButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OneIdButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OneIdButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_OneIdButton(String attributeName, String expectedValue){
if(OneIdButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OneIdButton(WebDriver driver, Properties properties){
if (getElement_OneIdButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "OneIdButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OneIdButton(driver, properties)==null) return null;
}
OneIdButton.isDisplayed();
return OneIdButton;
}

public WebElement verifyEnabled_OneIdButton(Properties properties) throws Exception {
try{
OneIdButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OneIdButton.isEnabled()) {
throw new Exception("OneIdButton is not Enabled");
}
return OneIdButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OneIdButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "OneIdButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_LoginIdTextBox(String expectedValue, long millis) throws Exception {
LoginIdTextBox.clear();
if(expectedValue.trim().length()>0){
LoginIdTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LoginIdTextBox(Properties properties){
LoginIdTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LoginIdTextBox(Properties properties){
LoginIdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LoginIdTextBox(){
return LoginIdTextBox.getAttribute("value");
}

public void assertText_LoginIdTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LoginIdTextBox.getText());
}

public boolean verifyText_LoginIdTextBox(String expectedValue){
if(LoginIdTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LoginIdTextBox(String attributeName, String expectedValue){
if(LoginIdTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LoginIdTextBox(WebDriver driver, Properties properties){
if (getElement_LoginIdTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "LoginIdTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LoginIdTextBox(driver, properties)==null) return null;
}
LoginIdTextBox.isDisplayed();
return LoginIdTextBox;
}

public WebElement verifyEnabled_LoginIdTextBox(Properties properties) throws Exception {
try{
LoginIdTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LoginIdTextBox.isEnabled()) {
throw new Exception("LoginIdTextBox is not Enabled");
}
return LoginIdTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LoginIdTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "LoginIdTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LoginIdTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LoginIdTextBox).perform();
LoginIdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PasswordIdTextBox(String expectedValue, long millis) throws Exception {
PasswordIdTextBox.clear();
if(expectedValue.trim().length()>0){
PasswordIdTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PasswordIdTextBox(Properties properties){
PasswordIdTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PasswordIdTextBox(Properties properties){
PasswordIdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PasswordIdTextBox(){
return PasswordIdTextBox.getAttribute("value");
}

public void assertText_PasswordIdTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PasswordIdTextBox.getText());
}

public boolean verifyText_PasswordIdTextBox(String expectedValue){
if(PasswordIdTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PasswordIdTextBox(String attributeName, String expectedValue){
if(PasswordIdTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PasswordIdTextBox(WebDriver driver, Properties properties){
if (getElement_PasswordIdTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "PasswordIdTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PasswordIdTextBox(driver, properties)==null) return null;
}
PasswordIdTextBox.isDisplayed();
return PasswordIdTextBox;
}

public WebElement verifyEnabled_PasswordIdTextBox(Properties properties) throws Exception {
try{
PasswordIdTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PasswordIdTextBox.isEnabled()) {
throw new Exception("PasswordIdTextBox is not Enabled");
}
return PasswordIdTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PasswordIdTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "PasswordIdTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PasswordIdTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PasswordIdTextBox).perform();
PasswordIdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LoginIdButton(Properties properties){
LoginIdButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LoginIdButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LoginIdButton).click(LoginIdButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LoginIdButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LoginIdButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LoginIdButton(String attributeName, String expectedValue){
if(LoginIdButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LoginIdButton(WebDriver driver, Properties properties){
if (getElement_LoginIdButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "LoginIdButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LoginIdButton(driver, properties)==null) return null;
}
LoginIdButton.isDisplayed();
return LoginIdButton;
}

public WebElement verifyEnabled_LoginIdButton(Properties properties) throws Exception {
try{
LoginIdButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LoginIdButton.isEnabled()) {
throw new Exception("LoginIdButton is not Enabled");
}
return LoginIdButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LoginIdButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "LoginIdButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_SecurityQuestionsTextBox(String expectedValue, long millis) throws Exception {
SecurityQuestionsTextBox.clear();
if(expectedValue.trim().length()>0){
SecurityQuestionsTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SecurityQuestionsTextBox(Properties properties){
SecurityQuestionsTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SecurityQuestionsTextBox(Properties properties){
SecurityQuestionsTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SecurityQuestionsTextBox(){
return SecurityQuestionsTextBox.getAttribute("value");
}

public void assertText_SecurityQuestionsTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SecurityQuestionsTextBox.getText());
}

public boolean verifyText_SecurityQuestionsTextBox(String expectedValue){
if(SecurityQuestionsTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SecurityQuestionsTextBox(String attributeName, String expectedValue){
if(SecurityQuestionsTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SecurityQuestionsTextBox(WebDriver driver, Properties properties){
if (getElement_SecurityQuestionsTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "SecurityQuestionsTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SecurityQuestionsTextBox(driver, properties)==null) return null;
}
SecurityQuestionsTextBox.isDisplayed();
return SecurityQuestionsTextBox;
}

public WebElement verifyEnabled_SecurityQuestionsTextBox(Properties properties) throws Exception {
try{
SecurityQuestionsTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SecurityQuestionsTextBox.isEnabled()) {
throw new Exception("SecurityQuestionsTextBox is not Enabled");
}
return SecurityQuestionsTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SecurityQuestionsTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "SecurityQuestionsTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SecurityQuestionsTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SecurityQuestionsTextBox).perform();
SecurityQuestionsTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "ContinueButton");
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
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "ContinueButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PanoramaImmunizationPPEClLink(Properties properties){
PanoramaImmunizationPPEClLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaImmunizationPPEClLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaImmunizationPPEClLink).click(PanoramaImmunizationPPEClLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaImmunizationPPEClLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaImmunizationPPEClLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PanoramaImmunizationPPEClLink(){
return PanoramaImmunizationPPEClLink.getText();
}

public void assertText_PanoramaImmunizationPPEClLink(String expectedValue){
Assert.assertEquals(expectedValue, PanoramaImmunizationPPEClLink.getText());
}

public boolean verifyText_PanoramaImmunizationPPEClLink(String expectedValue){
if(PanoramaImmunizationPPEClLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PanoramaImmunizationPPEClLink(String attributeName, String expectedValue){
if(PanoramaImmunizationPPEClLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PanoramaImmunizationPPEClLink(WebDriver driver, Properties properties){
if (getElement_PanoramaImmunizationPPEClLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "PanoramaImmunizationPPEClLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PanoramaImmunizationPPEClLink(driver, properties)==null) return null;
}
PanoramaImmunizationPPEClLink.isDisplayed();
return PanoramaImmunizationPPEClLink;
}

public WebElement verifyEnabled_PanoramaImmunizationPPEClLink(Properties properties) throws Exception {
try{
PanoramaImmunizationPPEClLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PanoramaImmunizationPPEClLink.isEnabled()) {
throw new Exception("PanoramaImmunizationPPEClLink is not Enabled");
}
return PanoramaImmunizationPPEClLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PanoramaImmunizationPPEClLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "PanoramaImmunizationPPEClLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PanoramaImmunizationPPEClLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaImmunizationPPEClLink).perform();
PanoramaImmunizationPPEClLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaInventoryPPEClLink(Properties properties){
PanoramaInventoryPPEClLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaInventoryPPEClLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaInventoryPPEClLink).click(PanoramaInventoryPPEClLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaInventoryPPEClLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaInventoryPPEClLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PanoramaInventoryPPEClLink(){
return PanoramaInventoryPPEClLink.getText();
}

public void assertText_PanoramaInventoryPPEClLink(String expectedValue){
Assert.assertEquals(expectedValue, PanoramaInventoryPPEClLink.getText());
}

public boolean verifyText_PanoramaInventoryPPEClLink(String expectedValue){
if(PanoramaInventoryPPEClLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PanoramaInventoryPPEClLink(String attributeName, String expectedValue){
if(PanoramaInventoryPPEClLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PanoramaInventoryPPEClLink(WebDriver driver, Properties properties){
if (getElement_PanoramaInventoryPPEClLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "PanoramaInventoryPPEClLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PanoramaInventoryPPEClLink(driver, properties)==null) return null;
}
PanoramaInventoryPPEClLink.isDisplayed();
return PanoramaInventoryPPEClLink;
}

public WebElement verifyEnabled_PanoramaInventoryPPEClLink(Properties properties) throws Exception {
try{
PanoramaInventoryPPEClLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PanoramaInventoryPPEClLink.isEnabled()) {
throw new Exception("PanoramaInventoryPPEClLink is not Enabled");
}
return PanoramaInventoryPPEClLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PanoramaInventoryPPEClLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "PanoramaInventoryPPEClLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PanoramaInventoryPPEClLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaInventoryPPEClLink).perform();
PanoramaInventoryPPEClLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaAUPButton(Properties properties){
PanoramaAUPButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaAUPButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaAUPButton).click(PanoramaAUPButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaAUPButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaAUPButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PanoramaAUPButton(String attributeName, String expectedValue){
if(PanoramaAUPButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PanoramaAUPButton(WebDriver driver, Properties properties){
if (getElement_PanoramaAUPButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "PanoramaAUPButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PanoramaAUPButton(driver, properties)==null) return null;
}
PanoramaAUPButton.isDisplayed();
return PanoramaAUPButton;
}

public WebElement verifyEnabled_PanoramaAUPButton(Properties properties) throws Exception {
try{
PanoramaAUPButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PanoramaAUPButton.isEnabled()) {
throw new Exception("PanoramaAUPButton is not Enabled");
}
return PanoramaAUPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PanoramaAUPButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "PanoramaAUPButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ContinueTermsButton(Properties properties){
ContinueTermsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueTermsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContinueTermsButton).click(ContinueTermsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueTermsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContinueTermsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ContinueTermsButton(String attributeName, String expectedValue){
if(ContinueTermsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContinueTermsButton(WebDriver driver, Properties properties){
if (getElement_ContinueTermsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(eHealthPortalPage.PAGE, "ContinueTermsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContinueTermsButton(driver, properties)==null) return null;
}
ContinueTermsButton.isDisplayed();
return ContinueTermsButton;
}

public WebElement verifyEnabled_ContinueTermsButton(Properties properties) throws Exception {
try{
ContinueTermsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContinueTermsButton.isEnabled()) {
throw new Exception("ContinueTermsButton is not Enabled");
}
return ContinueTermsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContinueTermsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, eHealthPortalPage.PAGE, "ContinueTermsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "eHealthPortalPage [TitleLink]";
if (verifyPresent_TitleLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [LoginButton]";
if (verifyPresent_LoginButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [LoginTextBox]";
if (verifyPresent_LoginTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [PasswordTextBox]";
if (verifyPresent_PasswordTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [PanoramaLoginButton]";
if (verifyPresent_PanoramaLoginButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [ApplicationMenuLink]";
if (verifyPresent_ApplicationMenuLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [ImmunizationsLink]";
if (verifyPresent_ImmunizationsLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [ImmunizationsGDCLink]";
if (verifyPresent_ImmunizationsGDCLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [InventoryLink]";
if (verifyPresent_InventoryLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [PanoramaImmunizationPPELink]";
if (verifyPresent_PanoramaImmunizationPPELink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [PanoramaInventoryPPELink]";
if (verifyPresent_PanoramaInventoryPPELink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [AgreeButton]";
if (verifyPresent_AgreeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [SignInButton]";
if (verifyPresent_SignInButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [OneIdButton]";
if (verifyPresent_OneIdButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [LoginIdTextBox]";
if (verifyPresent_LoginIdTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [PasswordIdTextBox]";
if (verifyPresent_PasswordIdTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [LoginIdButton]";
if (verifyPresent_LoginIdButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [SecurityQuestionsTextBox]";
if (verifyPresent_SecurityQuestionsTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [ContinueButton]";
if (verifyPresent_ContinueButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [PanoramaImmunizationPPEClLink]";
if (verifyPresent_PanoramaImmunizationPPEClLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [PanoramaInventoryPPEClLink]";
if (verifyPresent_PanoramaInventoryPPEClLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [PanoramaAUPButton]";
if (verifyPresent_PanoramaAUPButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [ContinueTermsButton]";
if (verifyPresent_ContinueTermsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
