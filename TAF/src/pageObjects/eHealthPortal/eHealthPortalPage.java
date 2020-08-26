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
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
