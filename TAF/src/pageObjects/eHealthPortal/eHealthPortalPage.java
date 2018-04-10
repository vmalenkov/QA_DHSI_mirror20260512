package pageObjects.eHealthPortal;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import selenium_custom.support.pagefactory.FileBasedElementLocatorFactory;
import selenium_custom.support.pagefactory.SearchWith;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.PageFactory;
import utility.Properties;
import utility.ObjectRepository;

public class eHealthPortalPage extends  pageObjects.BasePage {

public static final String PAGE = "eHealthPortal.eHealthPortalPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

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

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PanoramaImmunizationLink")
private WebElement PanoramaImmunizationLink;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PanoramaLink")
private WebElement PanoramaLink;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PanoramaMenuLink")
private WebElement PanoramaMenuLink;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ApplicationMenuLink")
private WebElement ApplicationMenuLink;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PanoramaMenu31Link")
private WebElement PanoramaMenu31Link;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PanoramaImmunization31Link")
private WebElement PanoramaImmunization31Link;

@SearchWith (inPage = eHealthPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PanoramaInventory31Link")
private WebElement PanoramaInventory31Link;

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
if (getElement_TitleLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "TitleLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_TitleLink()==null) return null;
}
TitleLink.isDisplayed();
return TitleLink;
}

public WebElement verifyEnabled_TitleLink() throws Exception {
try{
TitleLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!TitleLink.isEnabled()) {
throw new Exception("TitleLink is not Enabled");
}
return TitleLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TitleLink(){
try{
return waitForObject(this.PAGE, "TitleLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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
if (getElement_LoginButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "LoginButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_LoginButton()==null) return null;
}
LoginButton.isDisplayed();
return LoginButton;
}

public WebElement verifyEnabled_LoginButton() throws Exception {
try{
LoginButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LoginButton.isEnabled()) {
throw new Exception("LoginButton is not Enabled");
}
return LoginButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LoginButton(){
try{
return waitForObject(this.PAGE, "LoginButton");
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
if (getElement_LoginTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "LoginTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_LoginTextBox()==null) return null;
}
LoginTextBox.isDisplayed();
return LoginTextBox;
}

public WebElement verifyEnabled_LoginTextBox() throws Exception {
try{
LoginTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LoginTextBox.isEnabled()) {
throw new Exception("LoginTextBox is not Enabled");
}
return LoginTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LoginTextBox(){
try{
return waitForObject(this.PAGE, "LoginTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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
if (getElement_PasswordTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PasswordTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PasswordTextBox()==null) return null;
}
PasswordTextBox.isDisplayed();
return PasswordTextBox;
}

public WebElement verifyEnabled_PasswordTextBox() throws Exception {
try{
PasswordTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PasswordTextBox.isEnabled()) {
throw new Exception("PasswordTextBox is not Enabled");
}
return PasswordTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PasswordTextBox(){
try{
return waitForObject(this.PAGE, "PasswordTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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
if (getElement_PanoramaLoginButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PanoramaLoginButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PanoramaLoginButton()==null) return null;
}
PanoramaLoginButton.isDisplayed();
return PanoramaLoginButton;
}

public WebElement verifyEnabled_PanoramaLoginButton() throws Exception {
try{
PanoramaLoginButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PanoramaLoginButton.isEnabled()) {
throw new Exception("PanoramaLoginButton is not Enabled");
}
return PanoramaLoginButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PanoramaLoginButton(){
try{
return waitForObject(this.PAGE, "PanoramaLoginButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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
if (getElement_PanoramaImmunizationLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PanoramaImmunizationLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PanoramaImmunizationLink()==null) return null;
}
PanoramaImmunizationLink.isDisplayed();
return PanoramaImmunizationLink;
}

public WebElement verifyEnabled_PanoramaImmunizationLink() throws Exception {
try{
PanoramaImmunizationLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PanoramaImmunizationLink.isEnabled()) {
throw new Exception("PanoramaImmunizationLink is not Enabled");
}
return PanoramaImmunizationLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PanoramaImmunizationLink(){
try{
return waitForObject(this.PAGE, "PanoramaImmunizationLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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
if (getElement_PanoramaLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PanoramaLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PanoramaLink()==null) return null;
}
PanoramaLink.isDisplayed();
return PanoramaLink;
}

public WebElement verifyEnabled_PanoramaLink() throws Exception {
try{
PanoramaLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PanoramaLink.isEnabled()) {
throw new Exception("PanoramaLink is not Enabled");
}
return PanoramaLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PanoramaLink(){
try{
return waitForObject(this.PAGE, "PanoramaLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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
if (getElement_PanoramaMenuLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PanoramaMenuLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PanoramaMenuLink()==null) return null;
}
PanoramaMenuLink.isDisplayed();
return PanoramaMenuLink;
}

public WebElement verifyEnabled_PanoramaMenuLink() throws Exception {
try{
PanoramaMenuLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PanoramaMenuLink.isEnabled()) {
throw new Exception("PanoramaMenuLink is not Enabled");
}
return PanoramaMenuLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PanoramaMenuLink(){
try{
return waitForObject(this.PAGE, "PanoramaMenuLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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
if (getElement_ApplicationMenuLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ApplicationMenuLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ApplicationMenuLink()==null) return null;
}
ApplicationMenuLink.isDisplayed();
return ApplicationMenuLink;
}

public WebElement verifyEnabled_ApplicationMenuLink() throws Exception {
try{
ApplicationMenuLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ApplicationMenuLink.isEnabled()) {
throw new Exception("ApplicationMenuLink is not Enabled");
}
return ApplicationMenuLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApplicationMenuLink(){
try{
return waitForObject(this.PAGE, "ApplicationMenuLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ApplicationMenuLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ApplicationMenuLink).perform();
ApplicationMenuLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaMenu31Link(){
PanoramaMenu31Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaMenu31Link_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaMenu31Link).click(PanoramaMenu31Link).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaMenu31Link_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaMenu31Link);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PanoramaMenu31Link(){
return PanoramaMenu31Link.getText();
}

public void assertText_PanoramaMenu31Link(String expectedValue){
Assert.assertEquals(expectedValue, PanoramaMenu31Link.getText());
}

public boolean verifyText_PanoramaMenu31Link(String expectedValue){
if(PanoramaMenu31Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PanoramaMenu31Link(String attributeName, String expectedValue){
if(PanoramaMenu31Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PanoramaMenu31Link(){
if (getElement_PanoramaMenu31Link() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PanoramaMenu31Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PanoramaMenu31Link()==null) return null;
}
PanoramaMenu31Link.isDisplayed();
return PanoramaMenu31Link;
}

public WebElement verifyEnabled_PanoramaMenu31Link() throws Exception {
try{
PanoramaMenu31Link.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PanoramaMenu31Link.isEnabled()) {
throw new Exception("PanoramaMenu31Link is not Enabled");
}
return PanoramaMenu31Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PanoramaMenu31Link(){
try{
return waitForObject(this.PAGE, "PanoramaMenu31Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PanoramaMenu31Link(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaMenu31Link).perform();
PanoramaMenu31Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaImmunization31Link(){
PanoramaImmunization31Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaImmunization31Link_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaImmunization31Link).click(PanoramaImmunization31Link).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaImmunization31Link_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaImmunization31Link);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PanoramaImmunization31Link(){
return PanoramaImmunization31Link.getText();
}

public void assertText_PanoramaImmunization31Link(String expectedValue){
Assert.assertEquals(expectedValue, PanoramaImmunization31Link.getText());
}

public boolean verifyText_PanoramaImmunization31Link(String expectedValue){
if(PanoramaImmunization31Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PanoramaImmunization31Link(String attributeName, String expectedValue){
if(PanoramaImmunization31Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PanoramaImmunization31Link(){
if (getElement_PanoramaImmunization31Link() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PanoramaImmunization31Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PanoramaImmunization31Link()==null) return null;
}
PanoramaImmunization31Link.isDisplayed();
return PanoramaImmunization31Link;
}

public WebElement verifyEnabled_PanoramaImmunization31Link() throws Exception {
try{
PanoramaImmunization31Link.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PanoramaImmunization31Link.isEnabled()) {
throw new Exception("PanoramaImmunization31Link is not Enabled");
}
return PanoramaImmunization31Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PanoramaImmunization31Link(){
try{
return waitForObject(this.PAGE, "PanoramaImmunization31Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PanoramaImmunization31Link(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaImmunization31Link).perform();
PanoramaImmunization31Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaInventory31Link(){
PanoramaInventory31Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaInventory31Link_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaInventory31Link).click(PanoramaInventory31Link).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaInventory31Link_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaInventory31Link);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PanoramaInventory31Link(){
return PanoramaInventory31Link.getText();
}

public void assertText_PanoramaInventory31Link(String expectedValue){
Assert.assertEquals(expectedValue, PanoramaInventory31Link.getText());
}

public boolean verifyText_PanoramaInventory31Link(String expectedValue){
if(PanoramaInventory31Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PanoramaInventory31Link(String attributeName, String expectedValue){
if(PanoramaInventory31Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PanoramaInventory31Link(){
if (getElement_PanoramaInventory31Link() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PanoramaInventory31Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PanoramaInventory31Link()==null) return null;
}
PanoramaInventory31Link.isDisplayed();
return PanoramaInventory31Link;
}

public WebElement verifyEnabled_PanoramaInventory31Link() throws Exception {
try{
PanoramaInventory31Link.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PanoramaInventory31Link.isEnabled()) {
throw new Exception("PanoramaInventory31Link is not Enabled");
}
return PanoramaInventory31Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PanoramaInventory31Link(){
try{
return waitForObject(this.PAGE, "PanoramaInventory31Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PanoramaInventory31Link(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaInventory31Link).perform();
PanoramaInventory31Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "eHealthPortalPage [TitleLink]";
if (verifyPresent_TitleLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [LoginButton]";
if (verifyPresent_LoginButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [LoginTextBox]";
if (verifyPresent_LoginTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [PasswordTextBox]";
if (verifyPresent_PasswordTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [PanoramaLoginButton]";
if (verifyPresent_PanoramaLoginButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [PanoramaImmunizationLink]";
if (verifyPresent_PanoramaImmunizationLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [PanoramaLink]";
if (verifyPresent_PanoramaLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [PanoramaMenuLink]";
if (verifyPresent_PanoramaMenuLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [ApplicationMenuLink]";
if (verifyPresent_ApplicationMenuLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [PanoramaMenu31Link]";
if (verifyPresent_PanoramaMenu31Link() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [PanoramaImmunization31Link]";
if (verifyPresent_PanoramaImmunization31Link() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "eHealthPortalPage [PanoramaInventory31Link]";
if (verifyPresent_PanoramaInventory31Link() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
