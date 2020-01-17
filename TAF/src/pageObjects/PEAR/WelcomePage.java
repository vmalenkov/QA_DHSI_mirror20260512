package pageObjects.PEAR;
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

public class WelcomePage extends  pageObjects.BasePage {

public static final String PAGE = "PEAR.WelcomePage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_pear.json";

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TitleLabel")
private WebElement TitleLabel;
private String defaultvalue_TitleLabel = "Welcome to IBM Cognos Analytics";
public String defaultvalue_TitleLabel (){
return defaultvalue_TitleLabel;
}


@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HomeButton")
private WebElement HomeButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TeamcontentButton")
private WebElement TeamcontentButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PEARButton")
private WebElement PEARButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IMMUNIZATIONButton")
private WebElement IMMUNIZATIONButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StandardReportsIMMButton")
private WebElement StandardReportsIMMButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PR2005Button")
private WebElement PR2005Button;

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
ObjectRepository.updateRepository(WelcomePage.PAGE, "TitleLabel");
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
return waitForObject(driver, properties, WelcomePage.PAGE, "TitleLabel");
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

public void click_HomeButton(Properties properties){
HomeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HomeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HomeButton).click(HomeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HomeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HomeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HomeButton(String attributeName, String expectedValue){
if(HomeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HomeButton(WebDriver driver, Properties properties){
if (getElement_HomeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "HomeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HomeButton(driver, properties)==null) return null;
}
HomeButton.isDisplayed();
return HomeButton;
}

public WebElement verifyEnabled_HomeButton(Properties properties) throws Exception {
try{
HomeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HomeButton.isEnabled()) {
throw new Exception("HomeButton is not Enabled");
}
return HomeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HomeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "HomeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_TeamcontentButton(Properties properties){
TeamcontentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TeamcontentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TeamcontentButton).click(TeamcontentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TeamcontentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TeamcontentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_TeamcontentButton(String attributeName, String expectedValue){
if(TeamcontentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TeamcontentButton(WebDriver driver, Properties properties){
if (getElement_TeamcontentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "TeamcontentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TeamcontentButton(driver, properties)==null) return null;
}
TeamcontentButton.isDisplayed();
return TeamcontentButton;
}

public WebElement verifyEnabled_TeamcontentButton(Properties properties) throws Exception {
try{
TeamcontentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TeamcontentButton.isEnabled()) {
throw new Exception("TeamcontentButton is not Enabled");
}
return TeamcontentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TeamcontentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "TeamcontentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PEARButton(Properties properties){
PEARButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PEARButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PEARButton).click(PEARButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PEARButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PEARButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PEARButton(String attributeName, String expectedValue){
if(PEARButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PEARButton(WebDriver driver, Properties properties){
if (getElement_PEARButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "PEARButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PEARButton(driver, properties)==null) return null;
}
PEARButton.isDisplayed();
return PEARButton;
}

public WebElement verifyEnabled_PEARButton(Properties properties) throws Exception {
try{
PEARButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PEARButton.isEnabled()) {
throw new Exception("PEARButton is not Enabled");
}
return PEARButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PEARButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "PEARButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_IMMUNIZATIONButton(Properties properties){
IMMUNIZATIONButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IMMUNIZATIONButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(IMMUNIZATIONButton).click(IMMUNIZATIONButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IMMUNIZATIONButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", IMMUNIZATIONButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_IMMUNIZATIONButton(String attributeName, String expectedValue){
if(IMMUNIZATIONButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IMMUNIZATIONButton(WebDriver driver, Properties properties){
if (getElement_IMMUNIZATIONButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "IMMUNIZATIONButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_IMMUNIZATIONButton(driver, properties)==null) return null;
}
IMMUNIZATIONButton.isDisplayed();
return IMMUNIZATIONButton;
}

public WebElement verifyEnabled_IMMUNIZATIONButton(Properties properties) throws Exception {
try{
IMMUNIZATIONButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!IMMUNIZATIONButton.isEnabled()) {
throw new Exception("IMMUNIZATIONButton is not Enabled");
}
return IMMUNIZATIONButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IMMUNIZATIONButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "IMMUNIZATIONButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_StandardReportsIMMButton(Properties properties){
StandardReportsIMMButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StandardReportsIMMButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StandardReportsIMMButton).click(StandardReportsIMMButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StandardReportsIMMButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StandardReportsIMMButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_StandardReportsIMMButton(String attributeName, String expectedValue){
if(StandardReportsIMMButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StandardReportsIMMButton(WebDriver driver, Properties properties){
if (getElement_StandardReportsIMMButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "StandardReportsIMMButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StandardReportsIMMButton(driver, properties)==null) return null;
}
StandardReportsIMMButton.isDisplayed();
return StandardReportsIMMButton;
}

public WebElement verifyEnabled_StandardReportsIMMButton(Properties properties) throws Exception {
try{
StandardReportsIMMButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StandardReportsIMMButton.isEnabled()) {
throw new Exception("StandardReportsIMMButton is not Enabled");
}
return StandardReportsIMMButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StandardReportsIMMButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "StandardReportsIMMButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PR2005Button(Properties properties){
PR2005Button.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PR2005Button_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PR2005Button).click(PR2005Button).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PR2005Button_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PR2005Button);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PR2005Button(String attributeName, String expectedValue){
if(PR2005Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PR2005Button(WebDriver driver, Properties properties){
if (getElement_PR2005Button(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "PR2005Button");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PR2005Button(driver, properties)==null) return null;
}
PR2005Button.isDisplayed();
return PR2005Button;
}

public WebElement verifyEnabled_PR2005Button(Properties properties) throws Exception {
try{
PR2005Button.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PR2005Button.isEnabled()) {
throw new Exception("PR2005Button is not Enabled");
}
return PR2005Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PR2005Button(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "PR2005Button");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "WelcomePage [TitleLabel]";
if (verifyPresent_TitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [HomeButton]";
if (verifyPresent_HomeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
