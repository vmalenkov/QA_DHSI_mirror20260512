package pageObjects.REACT;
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

public class IPSummary extends  pageObjects.BasePage {

public static final String PAGE = "REACT.IPSummary";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_REACTIMM.json";

@SearchWith (inPage = IPSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmSummaryPanelWebElement")
private WebElement ImmSummaryPanelWebElement;

@SearchWith (inPage = IPSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmSummaryPanelCellLabel")
private WebElement ImmSummaryPanelCellLabel;

@SearchWith (inPage = IPSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ExpandImmRowButton")
private WebElement ExpandImmRowButton;

@SearchWith (inPage = IPSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CollapseImmRowButton")
private WebElement CollapseImmRowButton;

@SearchWith (inPage = IPSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeleteImmButton")
private WebElement DeleteImmButton;

@SearchWith (inPage = IPSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeleteImmEnabledButton")
private WebElement DeleteImmEnabledButton;

@SearchWith (inPage = IPSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmRecordDeleteDialogWebElement")
private WebElement ImmRecordDeleteDialogWebElement;

@SearchWith (inPage = IPSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DialogDeleteButton")
private WebElement DialogDeleteButton;

@SearchWith (inPage = IPSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DialogCancelButton")
private WebElement DialogCancelButton;

public void click_ImmSummaryPanelWebElement(Properties properties){
ImmSummaryPanelWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmSummaryPanelWebElement(){
return ImmSummaryPanelWebElement.getText();
}

public void assertText_ImmSummaryPanelWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ImmSummaryPanelWebElement.getText());
}

public boolean verifyText_ImmSummaryPanelWebElement(String expectedValue){
if(ImmSummaryPanelWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmSummaryPanelWebElement(String attributeName, String expectedValue){
if(ImmSummaryPanelWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmSummaryPanelWebElement(WebDriver driver, Properties properties){
if (getElement_ImmSummaryPanelWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IPSummary.PAGE, "ImmSummaryPanelWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmSummaryPanelWebElement(driver, properties)==null) return null;
}
ImmSummaryPanelWebElement.isDisplayed();
return ImmSummaryPanelWebElement;
}

public WebElement verifyEnabled_ImmSummaryPanelWebElement(Properties properties) throws Exception {
try{
ImmSummaryPanelWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmSummaryPanelWebElement.isEnabled()) {
throw new Exception("ImmSummaryPanelWebElement is not Enabled");
}
return ImmSummaryPanelWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmSummaryPanelWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IPSummary.PAGE, "ImmSummaryPanelWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ImmSummaryPanelCellLabel(Properties properties){
ImmSummaryPanelCellLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmSummaryPanelCellLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmSummaryPanelCellLabel).click(ImmSummaryPanelCellLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmSummaryPanelCellLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmSummaryPanelCellLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmSummaryPanelCellLabel(){
return ImmSummaryPanelCellLabel.getText();
}

public void assertText_ImmSummaryPanelCellLabel(String expectedValue){
Assert.assertEquals(expectedValue, ImmSummaryPanelCellLabel.getText());
}

public boolean verifyText_ImmSummaryPanelCellLabel(String expectedValue){
if(ImmSummaryPanelCellLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmSummaryPanelCellLabel(String attributeName, String expectedValue){
if(ImmSummaryPanelCellLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmSummaryPanelCellLabel(WebDriver driver, Properties properties){
if (getElement_ImmSummaryPanelCellLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IPSummary.PAGE, "ImmSummaryPanelCellLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmSummaryPanelCellLabel(driver, properties)==null) return null;
}
ImmSummaryPanelCellLabel.isDisplayed();
return ImmSummaryPanelCellLabel;
}

public WebElement verifyEnabled_ImmSummaryPanelCellLabel(Properties properties) throws Exception {
try{
ImmSummaryPanelCellLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmSummaryPanelCellLabel.isEnabled()) {
throw new Exception("ImmSummaryPanelCellLabel is not Enabled");
}
return ImmSummaryPanelCellLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmSummaryPanelCellLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IPSummary.PAGE, "ImmSummaryPanelCellLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmSummaryPanelCellLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmSummaryPanelCellLabel).perform();
ImmSummaryPanelCellLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExpandImmRowButton(Properties properties){
ExpandImmRowButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExpandImmRowButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExpandImmRowButton).click(ExpandImmRowButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExpandImmRowButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ExpandImmRowButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ExpandImmRowButton(String attributeName, String expectedValue){
if(ExpandImmRowButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExpandImmRowButton(WebDriver driver, Properties properties){
if (getElement_ExpandImmRowButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IPSummary.PAGE, "ExpandImmRowButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ExpandImmRowButton(driver, properties)==null) return null;
}
ExpandImmRowButton.isDisplayed();
return ExpandImmRowButton;
}

public WebElement verifyEnabled_ExpandImmRowButton(Properties properties) throws Exception {
try{
ExpandImmRowButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ExpandImmRowButton.isEnabled()) {
throw new Exception("ExpandImmRowButton is not Enabled");
}
return ExpandImmRowButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExpandImmRowButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IPSummary.PAGE, "ExpandImmRowButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CollapseImmRowButton(Properties properties){
CollapseImmRowButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CollapseImmRowButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CollapseImmRowButton).click(CollapseImmRowButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CollapseImmRowButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CollapseImmRowButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CollapseImmRowButton(String attributeName, String expectedValue){
if(CollapseImmRowButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CollapseImmRowButton(WebDriver driver, Properties properties){
if (getElement_CollapseImmRowButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IPSummary.PAGE, "CollapseImmRowButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CollapseImmRowButton(driver, properties)==null) return null;
}
CollapseImmRowButton.isDisplayed();
return CollapseImmRowButton;
}

public WebElement verifyEnabled_CollapseImmRowButton(Properties properties) throws Exception {
try{
CollapseImmRowButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CollapseImmRowButton.isEnabled()) {
throw new Exception("CollapseImmRowButton is not Enabled");
}
return CollapseImmRowButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CollapseImmRowButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IPSummary.PAGE, "CollapseImmRowButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeleteImmButton(Properties properties){
DeleteImmButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteImmButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeleteImmButton).click(DeleteImmButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteImmButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeleteImmButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeleteImmButton(String attributeName, String expectedValue){
if(DeleteImmButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeleteImmButton(WebDriver driver, Properties properties){
if (getElement_DeleteImmButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IPSummary.PAGE, "DeleteImmButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeleteImmButton(driver, properties)==null) return null;
}
DeleteImmButton.isDisplayed();
return DeleteImmButton;
}

public WebElement verifyEnabled_DeleteImmButton(Properties properties) throws Exception {
try{
DeleteImmButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeleteImmButton.isEnabled()) {
throw new Exception("DeleteImmButton is not Enabled");
}
return DeleteImmButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeleteImmButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IPSummary.PAGE, "DeleteImmButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeleteImmEnabledButton(Properties properties){
DeleteImmEnabledButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteImmEnabledButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeleteImmEnabledButton).click(DeleteImmEnabledButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteImmEnabledButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeleteImmEnabledButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeleteImmEnabledButton(String attributeName, String expectedValue){
if(DeleteImmEnabledButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeleteImmEnabledButton(WebDriver driver, Properties properties){
if (getElement_DeleteImmEnabledButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IPSummary.PAGE, "DeleteImmEnabledButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeleteImmEnabledButton(driver, properties)==null) return null;
}
DeleteImmEnabledButton.isDisplayed();
return DeleteImmEnabledButton;
}

public WebElement verifyEnabled_DeleteImmEnabledButton(Properties properties) throws Exception {
try{
DeleteImmEnabledButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeleteImmEnabledButton.isEnabled()) {
throw new Exception("DeleteImmEnabledButton is not Enabled");
}
return DeleteImmEnabledButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeleteImmEnabledButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IPSummary.PAGE, "DeleteImmEnabledButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ImmRecordDeleteDialogWebElement(Properties properties){
ImmRecordDeleteDialogWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmRecordDeleteDialogWebElement(){
return ImmRecordDeleteDialogWebElement.getText();
}

public void assertText_ImmRecordDeleteDialogWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ImmRecordDeleteDialogWebElement.getText());
}

public boolean verifyText_ImmRecordDeleteDialogWebElement(String expectedValue){
if(ImmRecordDeleteDialogWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmRecordDeleteDialogWebElement(String attributeName, String expectedValue){
if(ImmRecordDeleteDialogWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmRecordDeleteDialogWebElement(WebDriver driver, Properties properties){
if (getElement_ImmRecordDeleteDialogWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IPSummary.PAGE, "ImmRecordDeleteDialogWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmRecordDeleteDialogWebElement(driver, properties)==null) return null;
}
ImmRecordDeleteDialogWebElement.isDisplayed();
return ImmRecordDeleteDialogWebElement;
}

public WebElement verifyEnabled_ImmRecordDeleteDialogWebElement(Properties properties) throws Exception {
try{
ImmRecordDeleteDialogWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmRecordDeleteDialogWebElement.isEnabled()) {
throw new Exception("ImmRecordDeleteDialogWebElement is not Enabled");
}
return ImmRecordDeleteDialogWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmRecordDeleteDialogWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IPSummary.PAGE, "ImmRecordDeleteDialogWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DialogDeleteButton(Properties properties){
DialogDeleteButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DialogDeleteButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DialogDeleteButton).click(DialogDeleteButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DialogDeleteButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DialogDeleteButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DialogDeleteButton(String attributeName, String expectedValue){
if(DialogDeleteButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DialogDeleteButton(WebDriver driver, Properties properties){
if (getElement_DialogDeleteButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IPSummary.PAGE, "DialogDeleteButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DialogDeleteButton(driver, properties)==null) return null;
}
DialogDeleteButton.isDisplayed();
return DialogDeleteButton;
}

public WebElement verifyEnabled_DialogDeleteButton(Properties properties) throws Exception {
try{
DialogDeleteButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DialogDeleteButton.isEnabled()) {
throw new Exception("DialogDeleteButton is not Enabled");
}
return DialogDeleteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DialogDeleteButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IPSummary.PAGE, "DialogDeleteButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DialogCancelButton(Properties properties){
DialogCancelButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DialogCancelButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DialogCancelButton).click(DialogCancelButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DialogCancelButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DialogCancelButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DialogCancelButton(String attributeName, String expectedValue){
if(DialogCancelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DialogCancelButton(WebDriver driver, Properties properties){
if (getElement_DialogCancelButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IPSummary.PAGE, "DialogCancelButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DialogCancelButton(driver, properties)==null) return null;
}
DialogCancelButton.isDisplayed();
return DialogCancelButton;
}

public WebElement verifyEnabled_DialogCancelButton(Properties properties) throws Exception {
try{
DialogCancelButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DialogCancelButton.isEnabled()) {
throw new Exception("DialogCancelButton is not Enabled");
}
return DialogCancelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DialogCancelButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IPSummary.PAGE, "DialogCancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "IPSummary [ImmSummaryPanelWebElement]";
if (verifyPresent_ImmSummaryPanelWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IPSummary [ImmSummaryPanelCellLabel]";
if (verifyPresent_ImmSummaryPanelCellLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IPSummary [ExpandImmRowButton]";
if (verifyPresent_ExpandImmRowButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
