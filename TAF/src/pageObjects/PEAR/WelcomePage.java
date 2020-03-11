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

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TeamcontentLink")
private WebElement TeamcontentLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PEARLink")
private WebElement PEARLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IMMUNIZATIONLink")
private WebElement IMMUNIZATIONLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StandardReportsIMMLink")
private WebElement StandardReportsIMMLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PR2005Link")
private WebElement PR2005Link;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PR2001Link")
private WebElement PR2001Link;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PR2014Link")
private WebElement PR2014Link;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PR2011Link")
private WebElement PR2011Link;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StandardReportsIMMLabel")
private WebElement StandardReportsIMMLabel;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IMMUNIZATIONLabel")
private WebElement IMMUNIZATIONLabel;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PEARLabel")
private WebElement PEARLabel;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreviousLink")
private WebElement PreviousLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TeamcontentSubMenuLink")
private WebElement TeamcontentSubMenuLink;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "modalWaitPageWebElement")
private WebElement modalWaitPageWebElement;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreviousReportButton")
private WebElement PreviousReportButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportFrameWebElement")
private WebElement ReportFrameWebElement;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RunAsButton")
private WebElement RunAsButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetPromptButton")
private WebElement ResetPromptButton;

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

public void click_TeamcontentLink(Properties properties){
TeamcontentLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TeamcontentLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TeamcontentLink).click(TeamcontentLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TeamcontentLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TeamcontentLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TeamcontentLink(){
return TeamcontentLink.getText();
}

public void assertText_TeamcontentLink(String expectedValue){
Assert.assertEquals(expectedValue, TeamcontentLink.getText());
}

public boolean verifyText_TeamcontentLink(String expectedValue){
if(TeamcontentLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TeamcontentLink(String attributeName, String expectedValue){
if(TeamcontentLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TeamcontentLink(WebDriver driver, Properties properties){
if (getElement_TeamcontentLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "TeamcontentLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TeamcontentLink(driver, properties)==null) return null;
}
TeamcontentLink.isDisplayed();
return TeamcontentLink;
}

public WebElement verifyEnabled_TeamcontentLink(Properties properties) throws Exception {
try{
TeamcontentLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TeamcontentLink.isEnabled()) {
throw new Exception("TeamcontentLink is not Enabled");
}
return TeamcontentLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TeamcontentLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "TeamcontentLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TeamcontentLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TeamcontentLink).perform();
TeamcontentLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PEARLink(Properties properties){
PEARLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PEARLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PEARLink).click(PEARLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PEARLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PEARLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PEARLink(){
return PEARLink.getText();
}

public void assertText_PEARLink(String expectedValue){
Assert.assertEquals(expectedValue, PEARLink.getText());
}

public boolean verifyText_PEARLink(String expectedValue){
if(PEARLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PEARLink(String attributeName, String expectedValue){
if(PEARLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PEARLink(WebDriver driver, Properties properties){
if (getElement_PEARLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "PEARLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PEARLink(driver, properties)==null) return null;
}
PEARLink.isDisplayed();
return PEARLink;
}

public WebElement verifyEnabled_PEARLink(Properties properties) throws Exception {
try{
PEARLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PEARLink.isEnabled()) {
throw new Exception("PEARLink is not Enabled");
}
return PEARLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PEARLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "PEARLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PEARLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PEARLink).perform();
PEARLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IMMUNIZATIONLink(Properties properties){
IMMUNIZATIONLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IMMUNIZATIONLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(IMMUNIZATIONLink).click(IMMUNIZATIONLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IMMUNIZATIONLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", IMMUNIZATIONLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_IMMUNIZATIONLink(){
return IMMUNIZATIONLink.getText();
}

public void assertText_IMMUNIZATIONLink(String expectedValue){
Assert.assertEquals(expectedValue, IMMUNIZATIONLink.getText());
}

public boolean verifyText_IMMUNIZATIONLink(String expectedValue){
if(IMMUNIZATIONLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_IMMUNIZATIONLink(String attributeName, String expectedValue){
if(IMMUNIZATIONLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IMMUNIZATIONLink(WebDriver driver, Properties properties){
if (getElement_IMMUNIZATIONLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "IMMUNIZATIONLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_IMMUNIZATIONLink(driver, properties)==null) return null;
}
IMMUNIZATIONLink.isDisplayed();
return IMMUNIZATIONLink;
}

public WebElement verifyEnabled_IMMUNIZATIONLink(Properties properties) throws Exception {
try{
IMMUNIZATIONLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!IMMUNIZATIONLink.isEnabled()) {
throw new Exception("IMMUNIZATIONLink is not Enabled");
}
return IMMUNIZATIONLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IMMUNIZATIONLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "IMMUNIZATIONLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_IMMUNIZATIONLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(IMMUNIZATIONLink).perform();
IMMUNIZATIONLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StandardReportsIMMLink(Properties properties){
StandardReportsIMMLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StandardReportsIMMLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StandardReportsIMMLink).click(StandardReportsIMMLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StandardReportsIMMLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StandardReportsIMMLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StandardReportsIMMLink(){
return StandardReportsIMMLink.getText();
}

public void assertText_StandardReportsIMMLink(String expectedValue){
Assert.assertEquals(expectedValue, StandardReportsIMMLink.getText());
}

public boolean verifyText_StandardReportsIMMLink(String expectedValue){
if(StandardReportsIMMLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StandardReportsIMMLink(String attributeName, String expectedValue){
if(StandardReportsIMMLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StandardReportsIMMLink(WebDriver driver, Properties properties){
if (getElement_StandardReportsIMMLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "StandardReportsIMMLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StandardReportsIMMLink(driver, properties)==null) return null;
}
StandardReportsIMMLink.isDisplayed();
return StandardReportsIMMLink;
}

public WebElement verifyEnabled_StandardReportsIMMLink(Properties properties) throws Exception {
try{
StandardReportsIMMLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StandardReportsIMMLink.isEnabled()) {
throw new Exception("StandardReportsIMMLink is not Enabled");
}
return StandardReportsIMMLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StandardReportsIMMLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "StandardReportsIMMLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StandardReportsIMMLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StandardReportsIMMLink).perform();
StandardReportsIMMLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PR2005Link(Properties properties){
PR2005Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PR2005Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PR2005Link).click(PR2005Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PR2005Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PR2005Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PR2005Link(){
return PR2005Link.getText();
}

public void assertText_PR2005Link(String expectedValue){
Assert.assertEquals(expectedValue, PR2005Link.getText());
}

public boolean verifyText_PR2005Link(String expectedValue){
if(PR2005Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PR2005Link(String attributeName, String expectedValue){
if(PR2005Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PR2005Link(WebDriver driver, Properties properties){
if (getElement_PR2005Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "PR2005Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PR2005Link(driver, properties)==null) return null;
}
PR2005Link.isDisplayed();
return PR2005Link;
}

public WebElement verifyEnabled_PR2005Link(Properties properties) throws Exception {
try{
PR2005Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PR2005Link.isEnabled()) {
throw new Exception("PR2005Link is not Enabled");
}
return PR2005Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PR2005Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "PR2005Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PR2005Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PR2005Link).perform();
PR2005Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PR2001Link(Properties properties){
PR2001Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PR2001Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PR2001Link).click(PR2001Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PR2001Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PR2001Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PR2001Link(){
return PR2001Link.getText();
}

public void assertText_PR2001Link(String expectedValue){
Assert.assertEquals(expectedValue, PR2001Link.getText());
}

public boolean verifyText_PR2001Link(String expectedValue){
if(PR2001Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PR2001Link(String attributeName, String expectedValue){
if(PR2001Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PR2001Link(WebDriver driver, Properties properties){
if (getElement_PR2001Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "PR2001Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PR2001Link(driver, properties)==null) return null;
}
PR2001Link.isDisplayed();
return PR2001Link;
}

public WebElement verifyEnabled_PR2001Link(Properties properties) throws Exception {
try{
PR2001Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PR2001Link.isEnabled()) {
throw new Exception("PR2001Link is not Enabled");
}
return PR2001Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PR2001Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "PR2001Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PR2001Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PR2001Link).perform();
PR2001Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PR2014Link(Properties properties){
PR2014Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PR2014Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PR2014Link).click(PR2014Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PR2014Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PR2014Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PR2014Link(){
return PR2014Link.getText();
}

public void assertText_PR2014Link(String expectedValue){
Assert.assertEquals(expectedValue, PR2014Link.getText());
}

public boolean verifyText_PR2014Link(String expectedValue){
if(PR2014Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PR2014Link(String attributeName, String expectedValue){
if(PR2014Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PR2014Link(WebDriver driver, Properties properties){
if (getElement_PR2014Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "PR2014Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PR2014Link(driver, properties)==null) return null;
}
PR2014Link.isDisplayed();
return PR2014Link;
}

public WebElement verifyEnabled_PR2014Link(Properties properties) throws Exception {
try{
PR2014Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PR2014Link.isEnabled()) {
throw new Exception("PR2014Link is not Enabled");
}
return PR2014Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PR2014Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "PR2014Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PR2014Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PR2014Link).perform();
PR2014Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PR2011Link(Properties properties){
PR2011Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PR2011Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PR2011Link).click(PR2011Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PR2011Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PR2011Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PR2011Link(){
return PR2011Link.getText();
}

public void assertText_PR2011Link(String expectedValue){
Assert.assertEquals(expectedValue, PR2011Link.getText());
}

public boolean verifyText_PR2011Link(String expectedValue){
if(PR2011Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PR2011Link(String attributeName, String expectedValue){
if(PR2011Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PR2011Link(WebDriver driver, Properties properties){
if (getElement_PR2011Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "PR2011Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PR2011Link(driver, properties)==null) return null;
}
PR2011Link.isDisplayed();
return PR2011Link;
}

public WebElement verifyEnabled_PR2011Link(Properties properties) throws Exception {
try{
PR2011Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PR2011Link.isEnabled()) {
throw new Exception("PR2011Link is not Enabled");
}
return PR2011Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PR2011Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "PR2011Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PR2011Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PR2011Link).perform();
PR2011Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StandardReportsIMMLabel(Properties properties){
StandardReportsIMMLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StandardReportsIMMLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StandardReportsIMMLabel).click(StandardReportsIMMLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StandardReportsIMMLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StandardReportsIMMLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StandardReportsIMMLabel(){
return StandardReportsIMMLabel.getText();
}

public void assertText_StandardReportsIMMLabel(String expectedValue){
Assert.assertEquals(expectedValue, StandardReportsIMMLabel.getText());
}

public boolean verifyText_StandardReportsIMMLabel(String expectedValue){
if(StandardReportsIMMLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StandardReportsIMMLabel(String attributeName, String expectedValue){
if(StandardReportsIMMLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StandardReportsIMMLabel(WebDriver driver, Properties properties){
if (getElement_StandardReportsIMMLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "StandardReportsIMMLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StandardReportsIMMLabel(driver, properties)==null) return null;
}
StandardReportsIMMLabel.isDisplayed();
return StandardReportsIMMLabel;
}

public WebElement verifyEnabled_StandardReportsIMMLabel(Properties properties) throws Exception {
try{
StandardReportsIMMLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StandardReportsIMMLabel.isEnabled()) {
throw new Exception("StandardReportsIMMLabel is not Enabled");
}
return StandardReportsIMMLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StandardReportsIMMLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "StandardReportsIMMLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StandardReportsIMMLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StandardReportsIMMLabel).perform();
StandardReportsIMMLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IMMUNIZATIONLabel(Properties properties){
IMMUNIZATIONLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IMMUNIZATIONLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(IMMUNIZATIONLabel).click(IMMUNIZATIONLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IMMUNIZATIONLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", IMMUNIZATIONLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_IMMUNIZATIONLabel(){
return IMMUNIZATIONLabel.getText();
}

public void assertText_IMMUNIZATIONLabel(String expectedValue){
Assert.assertEquals(expectedValue, IMMUNIZATIONLabel.getText());
}

public boolean verifyText_IMMUNIZATIONLabel(String expectedValue){
if(IMMUNIZATIONLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_IMMUNIZATIONLabel(String attributeName, String expectedValue){
if(IMMUNIZATIONLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IMMUNIZATIONLabel(WebDriver driver, Properties properties){
if (getElement_IMMUNIZATIONLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "IMMUNIZATIONLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_IMMUNIZATIONLabel(driver, properties)==null) return null;
}
IMMUNIZATIONLabel.isDisplayed();
return IMMUNIZATIONLabel;
}

public WebElement verifyEnabled_IMMUNIZATIONLabel(Properties properties) throws Exception {
try{
IMMUNIZATIONLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!IMMUNIZATIONLabel.isEnabled()) {
throw new Exception("IMMUNIZATIONLabel is not Enabled");
}
return IMMUNIZATIONLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IMMUNIZATIONLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "IMMUNIZATIONLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_IMMUNIZATIONLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(IMMUNIZATIONLabel).perform();
IMMUNIZATIONLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PEARLabel(Properties properties){
PEARLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PEARLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PEARLabel).click(PEARLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PEARLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PEARLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PEARLabel(){
return PEARLabel.getText();
}

public void assertText_PEARLabel(String expectedValue){
Assert.assertEquals(expectedValue, PEARLabel.getText());
}

public boolean verifyText_PEARLabel(String expectedValue){
if(PEARLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PEARLabel(String attributeName, String expectedValue){
if(PEARLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PEARLabel(WebDriver driver, Properties properties){
if (getElement_PEARLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "PEARLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PEARLabel(driver, properties)==null) return null;
}
PEARLabel.isDisplayed();
return PEARLabel;
}

public WebElement verifyEnabled_PEARLabel(Properties properties) throws Exception {
try{
PEARLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PEARLabel.isEnabled()) {
throw new Exception("PEARLabel is not Enabled");
}
return PEARLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PEARLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "PEARLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PEARLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PEARLabel).perform();
PEARLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PreviousLink(Properties properties){
PreviousLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PreviousLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PreviousLink).click(PreviousLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PreviousLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PreviousLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PreviousLink(){
return PreviousLink.getText();
}

public void assertText_PreviousLink(String expectedValue){
Assert.assertEquals(expectedValue, PreviousLink.getText());
}

public boolean verifyText_PreviousLink(String expectedValue){
if(PreviousLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PreviousLink(String attributeName, String expectedValue){
if(PreviousLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreviousLink(WebDriver driver, Properties properties){
if (getElement_PreviousLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "PreviousLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PreviousLink(driver, properties)==null) return null;
}
PreviousLink.isDisplayed();
return PreviousLink;
}

public WebElement verifyEnabled_PreviousLink(Properties properties) throws Exception {
try{
PreviousLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PreviousLink.isEnabled()) {
throw new Exception("PreviousLink is not Enabled");
}
return PreviousLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreviousLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "PreviousLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PreviousLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PreviousLink).perform();
PreviousLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TeamcontentSubMenuLink(Properties properties){
TeamcontentSubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TeamcontentSubMenuLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TeamcontentSubMenuLink).click(TeamcontentSubMenuLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TeamcontentSubMenuLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TeamcontentSubMenuLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TeamcontentSubMenuLink(){
return TeamcontentSubMenuLink.getText();
}

public void assertText_TeamcontentSubMenuLink(String expectedValue){
Assert.assertEquals(expectedValue, TeamcontentSubMenuLink.getText());
}

public boolean verifyText_TeamcontentSubMenuLink(String expectedValue){
if(TeamcontentSubMenuLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TeamcontentSubMenuLink(String attributeName, String expectedValue){
if(TeamcontentSubMenuLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TeamcontentSubMenuLink(WebDriver driver, Properties properties){
if (getElement_TeamcontentSubMenuLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "TeamcontentSubMenuLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TeamcontentSubMenuLink(driver, properties)==null) return null;
}
TeamcontentSubMenuLink.isDisplayed();
return TeamcontentSubMenuLink;
}

public WebElement verifyEnabled_TeamcontentSubMenuLink(Properties properties) throws Exception {
try{
TeamcontentSubMenuLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TeamcontentSubMenuLink.isEnabled()) {
throw new Exception("TeamcontentSubMenuLink is not Enabled");
}
return TeamcontentSubMenuLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TeamcontentSubMenuLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "TeamcontentSubMenuLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TeamcontentSubMenuLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TeamcontentSubMenuLink).perform();
TeamcontentSubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_modalWaitPageWebElement(Properties properties){
modalWaitPageWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_modalWaitPageWebElement(){
return modalWaitPageWebElement.getText();
}

public void assertText_modalWaitPageWebElement(String expectedValue){
Assert.assertEquals(expectedValue, modalWaitPageWebElement.getText());
}

public boolean verifyText_modalWaitPageWebElement(String expectedValue){
if(modalWaitPageWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_modalWaitPageWebElement(String attributeName, String expectedValue){
if(modalWaitPageWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_modalWaitPageWebElement(WebDriver driver, Properties properties){
if (getElement_modalWaitPageWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "modalWaitPageWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_modalWaitPageWebElement(driver, properties)==null) return null;
}
modalWaitPageWebElement.isDisplayed();
return modalWaitPageWebElement;
}

public WebElement verifyEnabled_modalWaitPageWebElement(Properties properties) throws Exception {
try{
modalWaitPageWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!modalWaitPageWebElement.isEnabled()) {
throw new Exception("modalWaitPageWebElement is not Enabled");
}
return modalWaitPageWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_modalWaitPageWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "modalWaitPageWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PreviousReportButton(Properties properties){
PreviousReportButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PreviousReportButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PreviousReportButton).click(PreviousReportButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PreviousReportButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PreviousReportButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PreviousReportButton(String attributeName, String expectedValue){
if(PreviousReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreviousReportButton(WebDriver driver, Properties properties){
if (getElement_PreviousReportButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "PreviousReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PreviousReportButton(driver, properties)==null) return null;
}
PreviousReportButton.isDisplayed();
return PreviousReportButton;
}

public WebElement verifyEnabled_PreviousReportButton(Properties properties) throws Exception {
try{
PreviousReportButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PreviousReportButton.isEnabled()) {
throw new Exception("PreviousReportButton is not Enabled");
}
return PreviousReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreviousReportButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "PreviousReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReportFrameWebElement(Properties properties){
ReportFrameWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReportFrameWebElement(){
return ReportFrameWebElement.getText();
}

public void assertText_ReportFrameWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ReportFrameWebElement.getText());
}

public boolean verifyText_ReportFrameWebElement(String expectedValue){
if(ReportFrameWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReportFrameWebElement(String attributeName, String expectedValue){
if(ReportFrameWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportFrameWebElement(WebDriver driver, Properties properties){
if (getElement_ReportFrameWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "ReportFrameWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReportFrameWebElement(driver, properties)==null) return null;
}
ReportFrameWebElement.isDisplayed();
return ReportFrameWebElement;
}

public WebElement verifyEnabled_ReportFrameWebElement(Properties properties) throws Exception {
try{
ReportFrameWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReportFrameWebElement.isEnabled()) {
throw new Exception("ReportFrameWebElement is not Enabled");
}
return ReportFrameWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportFrameWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "ReportFrameWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RunAsButton(Properties properties){
RunAsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RunAsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RunAsButton).click(RunAsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RunAsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RunAsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RunAsButton(String attributeName, String expectedValue){
if(RunAsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RunAsButton(WebDriver driver, Properties properties){
if (getElement_RunAsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "RunAsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RunAsButton(driver, properties)==null) return null;
}
RunAsButton.isDisplayed();
return RunAsButton;
}

public WebElement verifyEnabled_RunAsButton(Properties properties) throws Exception {
try{
RunAsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RunAsButton.isEnabled()) {
throw new Exception("RunAsButton is not Enabled");
}
return RunAsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RunAsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "RunAsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ResetPromptButton(Properties properties){
ResetPromptButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetPromptButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ResetPromptButton).click(ResetPromptButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetPromptButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetPromptButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetPromptButton(String attributeName, String expectedValue){
if(ResetPromptButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetPromptButton(WebDriver driver, Properties properties){
if (getElement_ResetPromptButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WelcomePage.PAGE, "ResetPromptButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ResetPromptButton(driver, properties)==null) return null;
}
ResetPromptButton.isDisplayed();
return ResetPromptButton;
}

public WebElement verifyEnabled_ResetPromptButton(Properties properties) throws Exception {
try{
ResetPromptButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ResetPromptButton.isEnabled()) {
throw new Exception("ResetPromptButton is not Enabled");
}
return ResetPromptButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetPromptButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WelcomePage.PAGE, "ResetPromptButton");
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
