package pageObjects.OIA;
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

public static final String PAGE = "OIA.WelcomePage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HeaderTitleLabel")
private WebElement HeaderTitleLabel;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NOVAButton")
private WebElement NOVAButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IFISButton")
private WebElement IFISButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SupportButton")
private WebElement SupportButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequisitionButton")
private WebElement RequisitionButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductButton")
private WebElement ProductButton;

@SearchWith (inPage = WelcomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BackToPanoramaButton")
private WebElement BackToPanoramaButton;

public void click_HeaderTitleLabel(){
HeaderTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HeaderTitleLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderTitleLabel).click(HeaderTitleLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HeaderTitleLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HeaderTitleLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HeaderTitleLabel(){
return HeaderTitleLabel.getText();
}

public void assertText_HeaderTitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, HeaderTitleLabel.getText());
}

public boolean verifyText_HeaderTitleLabel(String expectedValue){
if(HeaderTitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HeaderTitleLabel(String attributeName, String expectedValue){
if(HeaderTitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HeaderTitleLabel(){
if (getElement_HeaderTitleLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HeaderTitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HeaderTitleLabel()==null) return null;
}
HeaderTitleLabel.isDisplayed();
return HeaderTitleLabel;
}

public WebElement verifyEnabled_HeaderTitleLabel() throws Exception {
try{
HeaderTitleLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HeaderTitleLabel.isEnabled()) {
throw new Exception("HeaderTitleLabel is not Enabled");
}
return HeaderTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HeaderTitleLabel(){
try{
return waitForObject(this.PAGE, "HeaderTitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HeaderTitleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderTitleLabel).perform();
HeaderTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NOVAButton(){
NOVAButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NOVAButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NOVAButton).click(NOVAButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NOVAButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NOVAButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NOVAButton(String attributeName, String expectedValue){
if(NOVAButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NOVAButton(){
if (getElement_NOVAButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "NOVAButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_NOVAButton()==null) return null;
}
NOVAButton.isDisplayed();
return NOVAButton;
}

public WebElement verifyEnabled_NOVAButton() throws Exception {
try{
NOVAButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!NOVAButton.isEnabled()) {
throw new Exception("NOVAButton is not Enabled");
}
return NOVAButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NOVAButton(){
try{
return waitForObject(this.PAGE, "NOVAButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_IFISButton(){
IFISButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_IFISButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(IFISButton).click(IFISButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_IFISButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", IFISButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_IFISButton(String attributeName, String expectedValue){
if(IFISButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IFISButton(){
if (getElement_IFISButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "IFISButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_IFISButton()==null) return null;
}
IFISButton.isDisplayed();
return IFISButton;
}

public WebElement verifyEnabled_IFISButton() throws Exception {
try{
IFISButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!IFISButton.isEnabled()) {
throw new Exception("IFISButton is not Enabled");
}
return IFISButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IFISButton(){
try{
return waitForObject(this.PAGE, "IFISButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SupportButton(){
SupportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SupportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SupportButton).click(SupportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SupportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SupportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SupportButton(String attributeName, String expectedValue){
if(SupportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SupportButton(){
if (getElement_SupportButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SupportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SupportButton()==null) return null;
}
SupportButton.isDisplayed();
return SupportButton;
}

public WebElement verifyEnabled_SupportButton() throws Exception {
try{
SupportButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SupportButton.isEnabled()) {
throw new Exception("SupportButton is not Enabled");
}
return SupportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SupportButton(){
try{
return waitForObject(this.PAGE, "SupportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RequisitionButton(){
RequisitionButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionButton).click(RequisitionButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RequisitionButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RequisitionButton(String attributeName, String expectedValue){
if(RequisitionButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequisitionButton(){
if (getElement_RequisitionButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RequisitionButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RequisitionButton()==null) return null;
}
RequisitionButton.isDisplayed();
return RequisitionButton;
}

public WebElement verifyEnabled_RequisitionButton() throws Exception {
try{
RequisitionButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RequisitionButton.isEnabled()) {
throw new Exception("RequisitionButton is not Enabled");
}
return RequisitionButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequisitionButton(){
try{
return waitForObject(this.PAGE, "RequisitionButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductButton(){
ProductButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductButton).click(ProductButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductButton(String attributeName, String expectedValue){
if(ProductButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductButton(){
if (getElement_ProductButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProductButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProductButton()==null) return null;
}
ProductButton.isDisplayed();
return ProductButton;
}

public WebElement verifyEnabled_ProductButton() throws Exception {
try{
ProductButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProductButton.isEnabled()) {
throw new Exception("ProductButton is not Enabled");
}
return ProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductButton(){
try{
return waitForObject(this.PAGE, "ProductButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_BackToPanoramaButton(){
BackToPanoramaButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_BackToPanoramaButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(BackToPanoramaButton).click(BackToPanoramaButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_BackToPanoramaButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BackToPanoramaButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BackToPanoramaButton(String attributeName, String expectedValue){
if(BackToPanoramaButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BackToPanoramaButton(){
if (getElement_BackToPanoramaButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "BackToPanoramaButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_BackToPanoramaButton()==null) return null;
}
BackToPanoramaButton.isDisplayed();
return BackToPanoramaButton;
}

public WebElement verifyEnabled_BackToPanoramaButton() throws Exception {
try{
BackToPanoramaButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!BackToPanoramaButton.isEnabled()) {
throw new Exception("BackToPanoramaButton is not Enabled");
}
return BackToPanoramaButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BackToPanoramaButton(){
try{
return waitForObject(this.PAGE, "BackToPanoramaButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "WelcomePage [HeaderTitleLabel]";
if (verifyPresent_HeaderTitleLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [NOVAButton]";
if (verifyPresent_NOVAButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [IFISButton]";
if (verifyPresent_IFISButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [SupportButton]";
if (verifyPresent_SupportButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [RequisitionButton]";
if (verifyPresent_RequisitionButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [ProductButton]";
if (verifyPresent_ProductButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WelcomePage [BackToPanoramaButton]";
if (verifyPresent_BackToPanoramaButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
