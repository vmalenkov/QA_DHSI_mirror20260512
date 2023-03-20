package pageObjects.Covax;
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

public class VE extends  pageObjects.BasePage {

public static final String PAGE = "Covax.VE";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_Covax.json";

@SearchWith (inPage = VE.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VETabLabel")
private WebElement VETabLabel;

@SearchWith (inPage = VE.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewButton")
private WebElement NewButton;

@SearchWith (inPage = VE.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VENameTextBox")
private WebElement VENameTextBox;

@SearchWith (inPage = VE.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StatusLabel")
private WebElement StatusLabel;

@SearchWith (inPage = VE.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StatusActiveLabel")
private WebElement StatusActiveLabel;

@SearchWith (inPage = VE.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VETypeLabel")
private WebElement VETypeLabel;

@SearchWith (inPage = VE.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VETypeLTHCLabel")
private WebElement VETypeLTHCLabel;

@SearchWith (inPage = VE.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AOTextBox")
private WebElement AOTextBox;

@SearchWith (inPage = VE.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StartDateTextBox")
private WebElement StartDateTextBox;

@SearchWith (inPage = VE.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PHUTextBox")
private WebElement PHUTextBox;
private String defaultvalue_PHUTextBox = "";
public String defaultvalue_PHUTextBox (){
return defaultvalue_PHUTextBox;
}


@SearchWith (inPage = VE.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = VE.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VETitleLabel")
private WebElement VETitleLabel;

public void click_VETabLabel(Properties properties){
VETabLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VETabLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VETabLabel).click(VETabLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VETabLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", VETabLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VETabLabel(){
return VETabLabel.getText();
}

public void assertText_VETabLabel(String expectedValue){
Assert.assertEquals(expectedValue, VETabLabel.getText());
}

public boolean verifyText_VETabLabel(String expectedValue){
if(VETabLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VETabLabel(String attributeName, String expectedValue){
if(VETabLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VETabLabel(WebDriver driver, Properties properties){
if (getElement_VETabLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VE.PAGE, "VETabLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VETabLabel(driver, properties)==null) return null;
}
VETabLabel.isDisplayed();
return VETabLabel;
}

public WebElement verifyEnabled_VETabLabel(Properties properties) throws Exception {
try{
VETabLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VETabLabel.isEnabled()) {
throw new Exception("VETabLabel is not Enabled");
}
return VETabLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VETabLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VE.PAGE, "VETabLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VETabLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VETabLabel).perform();
VETabLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewButton(Properties properties){
NewButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewButton).click(NewButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NewButton(String attributeName, String expectedValue){
if(NewButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewButton(WebDriver driver, Properties properties){
if (getElement_NewButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VE.PAGE, "NewButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewButton(driver, properties)==null) return null;
}
NewButton.isDisplayed();
return NewButton;
}

public WebElement verifyEnabled_NewButton(Properties properties) throws Exception {
try{
NewButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewButton.isEnabled()) {
throw new Exception("NewButton is not Enabled");
}
return NewButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VE.PAGE, "NewButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_VENameTextBox(String expectedValue, long millis) throws Exception {
VENameTextBox.clear();
if(expectedValue.trim().length()>0){
VENameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_VENameTextBox(Properties properties){
VENameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VENameTextBox(Properties properties){
VENameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VENameTextBox(){
return VENameTextBox.getAttribute("value");
}

public void assertText_VENameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, VENameTextBox.getText());
}

public boolean verifyText_VENameTextBox(String expectedValue){
if(VENameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VENameTextBox(String attributeName, String expectedValue){
if(VENameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VENameTextBox(WebDriver driver, Properties properties){
if (getElement_VENameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VE.PAGE, "VENameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VENameTextBox(driver, properties)==null) return null;
}
VENameTextBox.isDisplayed();
return VENameTextBox;
}

public WebElement verifyEnabled_VENameTextBox(Properties properties) throws Exception {
try{
VENameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VENameTextBox.isEnabled()) {
throw new Exception("VENameTextBox is not Enabled");
}
return VENameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VENameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VE.PAGE, "VENameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VENameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VENameTextBox).perform();
VENameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StatusLabel(Properties properties){
StatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StatusLabel).click(StatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StatusLabel(){
return StatusLabel.getText();
}

public void assertText_StatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, StatusLabel.getText());
}

public boolean verifyText_StatusLabel(String expectedValue){
if(StatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StatusLabel(String attributeName, String expectedValue){
if(StatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StatusLabel(WebDriver driver, Properties properties){
if (getElement_StatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VE.PAGE, "StatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StatusLabel(driver, properties)==null) return null;
}
StatusLabel.isDisplayed();
return StatusLabel;
}

public WebElement verifyEnabled_StatusLabel(Properties properties) throws Exception {
try{
StatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StatusLabel.isEnabled()) {
throw new Exception("StatusLabel is not Enabled");
}
return StatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VE.PAGE, "StatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StatusLabel).perform();
StatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StatusActiveLabel(Properties properties){
StatusActiveLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StatusActiveLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StatusActiveLabel).click(StatusActiveLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StatusActiveLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StatusActiveLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StatusActiveLabel(){
return StatusActiveLabel.getText();
}

public void assertText_StatusActiveLabel(String expectedValue){
Assert.assertEquals(expectedValue, StatusActiveLabel.getText());
}

public boolean verifyText_StatusActiveLabel(String expectedValue){
if(StatusActiveLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StatusActiveLabel(String attributeName, String expectedValue){
if(StatusActiveLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StatusActiveLabel(WebDriver driver, Properties properties){
if (getElement_StatusActiveLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VE.PAGE, "StatusActiveLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StatusActiveLabel(driver, properties)==null) return null;
}
StatusActiveLabel.isDisplayed();
return StatusActiveLabel;
}

public WebElement verifyEnabled_StatusActiveLabel(Properties properties) throws Exception {
try{
StatusActiveLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StatusActiveLabel.isEnabled()) {
throw new Exception("StatusActiveLabel is not Enabled");
}
return StatusActiveLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StatusActiveLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VE.PAGE, "StatusActiveLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StatusActiveLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StatusActiveLabel).perform();
StatusActiveLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VETypeLabel(Properties properties){
VETypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VETypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VETypeLabel).click(VETypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VETypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", VETypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VETypeLabel(){
return VETypeLabel.getText();
}

public void assertText_VETypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, VETypeLabel.getText());
}

public boolean verifyText_VETypeLabel(String expectedValue){
if(VETypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VETypeLabel(String attributeName, String expectedValue){
if(VETypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VETypeLabel(WebDriver driver, Properties properties){
if (getElement_VETypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VE.PAGE, "VETypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VETypeLabel(driver, properties)==null) return null;
}
VETypeLabel.isDisplayed();
return VETypeLabel;
}

public WebElement verifyEnabled_VETypeLabel(Properties properties) throws Exception {
try{
VETypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VETypeLabel.isEnabled()) {
throw new Exception("VETypeLabel is not Enabled");
}
return VETypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VETypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VE.PAGE, "VETypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VETypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VETypeLabel).perform();
VETypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VETypeLTHCLabel(Properties properties){
VETypeLTHCLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VETypeLTHCLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VETypeLTHCLabel).click(VETypeLTHCLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VETypeLTHCLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", VETypeLTHCLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VETypeLTHCLabel(){
return VETypeLTHCLabel.getText();
}

public void assertText_VETypeLTHCLabel(String expectedValue){
Assert.assertEquals(expectedValue, VETypeLTHCLabel.getText());
}

public boolean verifyText_VETypeLTHCLabel(String expectedValue){
if(VETypeLTHCLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VETypeLTHCLabel(String attributeName, String expectedValue){
if(VETypeLTHCLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VETypeLTHCLabel(WebDriver driver, Properties properties){
if (getElement_VETypeLTHCLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VE.PAGE, "VETypeLTHCLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VETypeLTHCLabel(driver, properties)==null) return null;
}
VETypeLTHCLabel.isDisplayed();
return VETypeLTHCLabel;
}

public WebElement verifyEnabled_VETypeLTHCLabel(Properties properties) throws Exception {
try{
VETypeLTHCLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VETypeLTHCLabel.isEnabled()) {
throw new Exception("VETypeLTHCLabel is not Enabled");
}
return VETypeLTHCLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VETypeLTHCLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VE.PAGE, "VETypeLTHCLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VETypeLTHCLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VETypeLTHCLabel).perform();
VETypeLTHCLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AOTextBox(String expectedValue, long millis) throws Exception {
AOTextBox.clear();
if(expectedValue.trim().length()>0){
AOTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AOTextBox(Properties properties){
AOTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AOTextBox(Properties properties){
AOTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AOTextBox(){
return AOTextBox.getAttribute("value");
}

public void assertText_AOTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AOTextBox.getText());
}

public boolean verifyText_AOTextBox(String expectedValue){
if(AOTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AOTextBox(String attributeName, String expectedValue){
if(AOTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AOTextBox(WebDriver driver, Properties properties){
if (getElement_AOTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VE.PAGE, "AOTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AOTextBox(driver, properties)==null) return null;
}
AOTextBox.isDisplayed();
return AOTextBox;
}

public WebElement verifyEnabled_AOTextBox(Properties properties) throws Exception {
try{
AOTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AOTextBox.isEnabled()) {
throw new Exception("AOTextBox is not Enabled");
}
return AOTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AOTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VE.PAGE, "AOTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AOTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AOTextBox).perform();
AOTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_StartDateTextBox(String expectedValue, long millis) throws Exception {
StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StartDateTextBox(Properties properties){
StartDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StartDateTextBox(Properties properties){
StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StartDateTextBox(){
return StartDateTextBox.getAttribute("value");
}

public void assertText_StartDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, StartDateTextBox.getText());
}

public boolean verifyText_StartDateTextBox(String expectedValue){
if(StartDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StartDateTextBox(String attributeName, String expectedValue){
if(StartDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StartDateTextBox(WebDriver driver, Properties properties){
if (getElement_StartDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VE.PAGE, "StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StartDateTextBox(driver, properties)==null) return null;
}
StartDateTextBox.isDisplayed();
return StartDateTextBox;
}

public WebElement verifyEnabled_StartDateTextBox(Properties properties) throws Exception {
try{
StartDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StartDateTextBox.isEnabled()) {
throw new Exception("StartDateTextBox is not Enabled");
}
return StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StartDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VE.PAGE, "StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StartDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StartDateTextBox).perform();
StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PHUTextBox(String expectedValue, long millis) throws Exception {
PHUTextBox.clear();
if(expectedValue.trim().length()>0){
PHUTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PHUTextBox(Properties properties){
PHUTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PHUTextBox(Properties properties){
PHUTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PHUTextBox(){
return PHUTextBox.getAttribute("value");
}

public void assertText_PHUTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PHUTextBox.getText());
}

public boolean verifyText_PHUTextBox(String expectedValue){
if(PHUTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PHUTextBox(String attributeName, String expectedValue){
if(PHUTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PHUTextBox(WebDriver driver, Properties properties){
if (getElement_PHUTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VE.PAGE, "PHUTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PHUTextBox(driver, properties)==null) return null;
}
PHUTextBox.isDisplayed();
return PHUTextBox;
}

public WebElement verifyEnabled_PHUTextBox(Properties properties) throws Exception {
try{
PHUTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PHUTextBox.isEnabled()) {
throw new Exception("PHUTextBox is not Enabled");
}
return PHUTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PHUTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VE.PAGE, "PHUTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PHUTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PHUTextBox).perform();
PHUTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton(Properties properties){
SaveButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveButton).click(SaveButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveButton(String attributeName, String expectedValue){
if(SaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveButton(WebDriver driver, Properties properties){
if (getElement_SaveButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VE.PAGE, "SaveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveButton(driver, properties)==null) return null;
}
SaveButton.isDisplayed();
return SaveButton;
}

public WebElement verifyEnabled_SaveButton(Properties properties) throws Exception {
try{
SaveButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveButton.isEnabled()) {
throw new Exception("SaveButton is not Enabled");
}
return SaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VE.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_VETitleLabel(Properties properties){
VETitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VETitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VETitleLabel).click(VETitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VETitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", VETitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VETitleLabel(){
return VETitleLabel.getText();
}

public void assertText_VETitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, VETitleLabel.getText());
}

public boolean verifyText_VETitleLabel(String expectedValue){
if(VETitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VETitleLabel(String attributeName, String expectedValue){
if(VETitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VETitleLabel(WebDriver driver, Properties properties){
if (getElement_VETitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VE.PAGE, "VETitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VETitleLabel(driver, properties)==null) return null;
}
VETitleLabel.isDisplayed();
return VETitleLabel;
}

public WebElement verifyEnabled_VETitleLabel(Properties properties) throws Exception {
try{
VETitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VETitleLabel.isEnabled()) {
throw new Exception("VETitleLabel is not Enabled");
}
return VETitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VETitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VE.PAGE, "VETitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VETitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VETitleLabel).perform();
VETitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "VE [VETabLabel]";
if (verifyPresent_VETabLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VE [NewButton]";
if (verifyPresent_NewButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VE [VENameTextBox]";
if (verifyPresent_VENameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VE [StatusLabel]";
if (verifyPresent_StatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VE [StatusActiveLabel]";
if (verifyPresent_StatusActiveLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VE [VETypeLabel]";
if (verifyPresent_VETypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VE [VETypeLTHCLabel]";
if (verifyPresent_VETypeLTHCLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VE [AOTextBox]";
if (verifyPresent_AOTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VE [StartDateTextBox]";
if (verifyPresent_StartDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VE [PHUTextBox]";
if (verifyPresent_PHUTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VE [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VE [VETitleLabel]";
if (verifyPresent_VETitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
