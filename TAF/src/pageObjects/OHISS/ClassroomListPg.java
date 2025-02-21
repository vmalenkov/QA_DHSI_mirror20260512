package pageObjects.OHISS;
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

public class ClassroomListPg extends  pageObjects.BasePage {

public static final String PAGE = "OHISS.ClassroomListPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_OHISS.json";

@SearchWith (inPage = ClassroomListPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityNumberLabel")
private WebElement FacilityNumberLabel;

@SearchWith (inPage = ClassroomListPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityNameLabel")
private WebElement FacilityNameLabel;

@SearchWith (inPage = ClassroomListPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityTypeLabel")
private WebElement FacilityTypeLabel;

@SearchWith (inPage = ClassroomListPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityBoardLabel")
private WebElement FacilityBoardLabel;

@SearchWith (inPage = ClassroomListPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OfficeAddressLabel")
private WebElement OfficeAddressLabel;

@SearchWith (inPage = ClassroomListPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClassroomListClassLink")
private WebElement ClassroomListClassLink;

@SearchWith (inPage = ClassroomListPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeleteClassroomButton")
private WebElement DeleteClassroomButton;

@SearchWith (inPage = ClassroomListPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewClassroomButton")
private WebElement NewClassroomButton;

@SearchWith (inPage = ClassroomListPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GoBackButton")
private WebElement GoBackButton;

public void click_FacilityNumberLabel(Properties properties){
FacilityNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityNumberLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityNumberLabel).click(FacilityNumberLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityNumberLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FacilityNumberLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FacilityNumberLabel(){
return FacilityNumberLabel.getText();
}

public void assertText_FacilityNumberLabel(String expectedValue){
Assert.assertEquals(expectedValue, FacilityNumberLabel.getText());
}

public boolean verifyText_FacilityNumberLabel(String expectedValue){
if(FacilityNumberLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FacilityNumberLabel(String attributeName, String expectedValue){
if(FacilityNumberLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FacilityNumberLabel(WebDriver driver, Properties properties){
if (getElement_FacilityNumberLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassroomListPg.PAGE, "FacilityNumberLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FacilityNumberLabel(driver, properties)==null) return null;
}
FacilityNumberLabel.isDisplayed();
return FacilityNumberLabel;
}

public WebElement verifyEnabled_FacilityNumberLabel(Properties properties) throws Exception {
try{
FacilityNumberLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FacilityNumberLabel.isEnabled()) {
throw new Exception("FacilityNumberLabel is not Enabled");
}
return FacilityNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FacilityNumberLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassroomListPg.PAGE, "FacilityNumberLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FacilityNumberLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityNumberLabel).perform();
FacilityNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityNameLabel(Properties properties){
FacilityNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityNameLabel).click(FacilityNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FacilityNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FacilityNameLabel(){
return FacilityNameLabel.getText();
}

public void assertText_FacilityNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, FacilityNameLabel.getText());
}

public boolean verifyText_FacilityNameLabel(String expectedValue){
if(FacilityNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FacilityNameLabel(String attributeName, String expectedValue){
if(FacilityNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FacilityNameLabel(WebDriver driver, Properties properties){
if (getElement_FacilityNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassroomListPg.PAGE, "FacilityNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FacilityNameLabel(driver, properties)==null) return null;
}
FacilityNameLabel.isDisplayed();
return FacilityNameLabel;
}

public WebElement verifyEnabled_FacilityNameLabel(Properties properties) throws Exception {
try{
FacilityNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FacilityNameLabel.isEnabled()) {
throw new Exception("FacilityNameLabel is not Enabled");
}
return FacilityNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FacilityNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassroomListPg.PAGE, "FacilityNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FacilityNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityNameLabel).perform();
FacilityNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityTypeLabel(Properties properties){
FacilityTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityTypeLabel).click(FacilityTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FacilityTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FacilityTypeLabel(){
return FacilityTypeLabel.getText();
}

public void assertText_FacilityTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, FacilityTypeLabel.getText());
}

public boolean verifyText_FacilityTypeLabel(String expectedValue){
if(FacilityTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FacilityTypeLabel(String attributeName, String expectedValue){
if(FacilityTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FacilityTypeLabel(WebDriver driver, Properties properties){
if (getElement_FacilityTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassroomListPg.PAGE, "FacilityTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FacilityTypeLabel(driver, properties)==null) return null;
}
FacilityTypeLabel.isDisplayed();
return FacilityTypeLabel;
}

public WebElement verifyEnabled_FacilityTypeLabel(Properties properties) throws Exception {
try{
FacilityTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FacilityTypeLabel.isEnabled()) {
throw new Exception("FacilityTypeLabel is not Enabled");
}
return FacilityTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FacilityTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassroomListPg.PAGE, "FacilityTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FacilityTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityTypeLabel).perform();
FacilityTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityBoardLabel(Properties properties){
FacilityBoardLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityBoardLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityBoardLabel).click(FacilityBoardLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityBoardLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FacilityBoardLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FacilityBoardLabel(){
return FacilityBoardLabel.getText();
}

public void assertText_FacilityBoardLabel(String expectedValue){
Assert.assertEquals(expectedValue, FacilityBoardLabel.getText());
}

public boolean verifyText_FacilityBoardLabel(String expectedValue){
if(FacilityBoardLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FacilityBoardLabel(String attributeName, String expectedValue){
if(FacilityBoardLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FacilityBoardLabel(WebDriver driver, Properties properties){
if (getElement_FacilityBoardLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassroomListPg.PAGE, "FacilityBoardLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FacilityBoardLabel(driver, properties)==null) return null;
}
FacilityBoardLabel.isDisplayed();
return FacilityBoardLabel;
}

public WebElement verifyEnabled_FacilityBoardLabel(Properties properties) throws Exception {
try{
FacilityBoardLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FacilityBoardLabel.isEnabled()) {
throw new Exception("FacilityBoardLabel is not Enabled");
}
return FacilityBoardLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FacilityBoardLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassroomListPg.PAGE, "FacilityBoardLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FacilityBoardLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityBoardLabel).perform();
FacilityBoardLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OfficeAddressLabel(Properties properties){
OfficeAddressLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OfficeAddressLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OfficeAddressLabel).click(OfficeAddressLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OfficeAddressLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OfficeAddressLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OfficeAddressLabel(){
return OfficeAddressLabel.getText();
}

public void assertText_OfficeAddressLabel(String expectedValue){
Assert.assertEquals(expectedValue, OfficeAddressLabel.getText());
}

public boolean verifyText_OfficeAddressLabel(String expectedValue){
if(OfficeAddressLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OfficeAddressLabel(String attributeName, String expectedValue){
if(OfficeAddressLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OfficeAddressLabel(WebDriver driver, Properties properties){
if (getElement_OfficeAddressLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassroomListPg.PAGE, "OfficeAddressLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OfficeAddressLabel(driver, properties)==null) return null;
}
OfficeAddressLabel.isDisplayed();
return OfficeAddressLabel;
}

public WebElement verifyEnabled_OfficeAddressLabel(Properties properties) throws Exception {
try{
OfficeAddressLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OfficeAddressLabel.isEnabled()) {
throw new Exception("OfficeAddressLabel is not Enabled");
}
return OfficeAddressLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OfficeAddressLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassroomListPg.PAGE, "OfficeAddressLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OfficeAddressLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OfficeAddressLabel).perform();
OfficeAddressLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClassroomListClassLink(Properties properties){
ClassroomListClassLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClassroomListClassLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClassroomListClassLink).click(ClassroomListClassLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClassroomListClassLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClassroomListClassLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClassroomListClassLink(){
return ClassroomListClassLink.getText();
}

public void assertText_ClassroomListClassLink(String expectedValue){
Assert.assertEquals(expectedValue, ClassroomListClassLink.getText());
}

public boolean verifyText_ClassroomListClassLink(String expectedValue){
if(ClassroomListClassLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClassroomListClassLink(String attributeName, String expectedValue){
if(ClassroomListClassLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClassroomListClassLink(WebDriver driver, Properties properties){
if (getElement_ClassroomListClassLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassroomListPg.PAGE, "ClassroomListClassLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClassroomListClassLink(driver, properties)==null) return null;
}
ClassroomListClassLink.isDisplayed();
return ClassroomListClassLink;
}

public WebElement verifyEnabled_ClassroomListClassLink(Properties properties) throws Exception {
try{
ClassroomListClassLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClassroomListClassLink.isEnabled()) {
throw new Exception("ClassroomListClassLink is not Enabled");
}
return ClassroomListClassLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClassroomListClassLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassroomListPg.PAGE, "ClassroomListClassLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClassroomListClassLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClassroomListClassLink).perform();
ClassroomListClassLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteClassroomButton(Properties properties){
DeleteClassroomButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteClassroomButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeleteClassroomButton).click(DeleteClassroomButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteClassroomButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeleteClassroomButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeleteClassroomButton(String attributeName, String expectedValue){
if(DeleteClassroomButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeleteClassroomButton(WebDriver driver, Properties properties){
if (getElement_DeleteClassroomButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassroomListPg.PAGE, "DeleteClassroomButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeleteClassroomButton(driver, properties)==null) return null;
}
DeleteClassroomButton.isDisplayed();
return DeleteClassroomButton;
}

public WebElement verifyEnabled_DeleteClassroomButton(Properties properties) throws Exception {
try{
DeleteClassroomButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeleteClassroomButton.isEnabled()) {
throw new Exception("DeleteClassroomButton is not Enabled");
}
return DeleteClassroomButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeleteClassroomButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassroomListPg.PAGE, "DeleteClassroomButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NewClassroomButton(Properties properties){
NewClassroomButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewClassroomButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewClassroomButton).click(NewClassroomButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewClassroomButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewClassroomButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NewClassroomButton(String attributeName, String expectedValue){
if(NewClassroomButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewClassroomButton(WebDriver driver, Properties properties){
if (getElement_NewClassroomButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassroomListPg.PAGE, "NewClassroomButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewClassroomButton(driver, properties)==null) return null;
}
NewClassroomButton.isDisplayed();
return NewClassroomButton;
}

public WebElement verifyEnabled_NewClassroomButton(Properties properties) throws Exception {
try{
NewClassroomButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewClassroomButton.isEnabled()) {
throw new Exception("NewClassroomButton is not Enabled");
}
return NewClassroomButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewClassroomButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassroomListPg.PAGE, "NewClassroomButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_GoBackButton(Properties properties){
GoBackButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GoBackButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GoBackButton).click(GoBackButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GoBackButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GoBackButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GoBackButton(String attributeName, String expectedValue){
if(GoBackButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GoBackButton(WebDriver driver, Properties properties){
if (getElement_GoBackButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassroomListPg.PAGE, "GoBackButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GoBackButton(driver, properties)==null) return null;
}
GoBackButton.isDisplayed();
return GoBackButton;
}

public WebElement verifyEnabled_GoBackButton(Properties properties) throws Exception {
try{
GoBackButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GoBackButton.isEnabled()) {
throw new Exception("GoBackButton is not Enabled");
}
return GoBackButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GoBackButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassroomListPg.PAGE, "GoBackButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ClassroomListPg [FacilityNumberLabel]";
if (verifyPresent_FacilityNumberLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClassroomListPg [FacilityNameLabel]";
if (verifyPresent_FacilityNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClassroomListPg [FacilityTypeLabel]";
if (verifyPresent_FacilityTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClassroomListPg [FacilityBoardLabel]";
if (verifyPresent_FacilityBoardLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClassroomListPg [OfficeAddressLabel]";
if (verifyPresent_OfficeAddressLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClassroomListPg [ClassroomListClassLink]";
if (verifyPresent_ClassroomListClassLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClassroomListPg [DeleteClassroomButton]";
if (verifyPresent_DeleteClassroomButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClassroomListPg [NewClassroomButton]";
if (verifyPresent_NewClassroomButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClassroomListPg [GoBackButton]";
if (verifyPresent_GoBackButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
