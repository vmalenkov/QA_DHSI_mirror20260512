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

public class ProductLots extends  pageObjects.BasePage {

public static final String PAGE = "Covax.ProductLots";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_Covax.json";

@SearchWith (inPage = ProductLots.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductLotsTabLabel")
private WebElement ProductLotsTabLabel;

@SearchWith (inPage = ProductLots.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewButton")
private WebElement NewButton;

@SearchWith (inPage = ProductLots.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewProductLotLabel")
private WebElement NewProductLotLabel;

@SearchWith (inPage = ProductLots.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNameTextBox")
private WebElement LotNameTextBox;

@SearchWith (inPage = ProductLots.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StatusLabel")
private WebElement StatusLabel;

@SearchWith (inPage = ProductLots.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StatusActiveLabel")
private WebElement StatusActiveLabel;

@SearchWith (inPage = ProductLots.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductTextBox")
private WebElement ProductTextBox;

@SearchWith (inPage = ProductLots.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ExpirationDateTextBox")
private WebElement ExpirationDateTextBox;

@SearchWith (inPage = ProductLots.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNumberTextBox")
private WebElement LotNumberTextBox;

@SearchWith (inPage = ProductLots.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = ProductLots.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveNewButton")
private WebElement SaveNewButton;

@SearchWith (inPage = ProductLots.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

@SearchWith (inPage = ProductLots.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotTitleLabel")
private WebElement LotTitleLabel;

public void click_ProductLotsTabLabel(Properties properties){
ProductLotsTabLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductLotsTabLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductLotsTabLabel).click(ProductLotsTabLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductLotsTabLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductLotsTabLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProductLotsTabLabel(){
return ProductLotsTabLabel.getText();
}

public void assertText_ProductLotsTabLabel(String expectedValue){
Assert.assertEquals(expectedValue, ProductLotsTabLabel.getText());
}

public boolean verifyText_ProductLotsTabLabel(String expectedValue){
if(ProductLotsTabLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductLotsTabLabel(String attributeName, String expectedValue){
if(ProductLotsTabLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductLotsTabLabel(WebDriver driver, Properties properties){
if (getElement_ProductLotsTabLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ProductLots.PAGE, "ProductLotsTabLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductLotsTabLabel(driver, properties)==null) return null;
}
ProductLotsTabLabel.isDisplayed();
return ProductLotsTabLabel;
}

public WebElement verifyEnabled_ProductLotsTabLabel(Properties properties) throws Exception {
try{
ProductLotsTabLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductLotsTabLabel.isEnabled()) {
throw new Exception("ProductLotsTabLabel is not Enabled");
}
return ProductLotsTabLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductLotsTabLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ProductLots.PAGE, "ProductLotsTabLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProductLotsTabLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductLotsTabLabel).perform();
ProductLotsTabLabel.click();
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
ObjectRepository.updateRepository(ProductLots.PAGE, "NewButton");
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
return waitForObject(driver, properties, ProductLots.PAGE, "NewButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NewProductLotLabel(Properties properties){
NewProductLotLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewProductLotLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewProductLotLabel).click(NewProductLotLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewProductLotLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewProductLotLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NewProductLotLabel(){
return NewProductLotLabel.getText();
}

public void assertText_NewProductLotLabel(String expectedValue){
Assert.assertEquals(expectedValue, NewProductLotLabel.getText());
}

public boolean verifyText_NewProductLotLabel(String expectedValue){
if(NewProductLotLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NewProductLotLabel(String attributeName, String expectedValue){
if(NewProductLotLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewProductLotLabel(WebDriver driver, Properties properties){
if (getElement_NewProductLotLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ProductLots.PAGE, "NewProductLotLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewProductLotLabel(driver, properties)==null) return null;
}
NewProductLotLabel.isDisplayed();
return NewProductLotLabel;
}

public WebElement verifyEnabled_NewProductLotLabel(Properties properties) throws Exception {
try{
NewProductLotLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewProductLotLabel.isEnabled()) {
throw new Exception("NewProductLotLabel is not Enabled");
}
return NewProductLotLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewProductLotLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ProductLots.PAGE, "NewProductLotLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NewProductLotLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewProductLotLabel).perform();
NewProductLotLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_LotNameTextBox(String expectedValue, long millis) throws Exception {
LotNameTextBox.clear();
if(expectedValue.trim().length()>0){
LotNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LotNameTextBox(Properties properties){
LotNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNameTextBox(Properties properties){
LotNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LotNameTextBox(){
return LotNameTextBox.getAttribute("value");
}

public void assertText_LotNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LotNameTextBox.getText());
}

public boolean verifyText_LotNameTextBox(String expectedValue){
if(LotNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LotNameTextBox(String attributeName, String expectedValue){
if(LotNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotNameTextBox(WebDriver driver, Properties properties){
if (getElement_LotNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ProductLots.PAGE, "LotNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LotNameTextBox(driver, properties)==null) return null;
}
LotNameTextBox.isDisplayed();
return LotNameTextBox;
}

public WebElement verifyEnabled_LotNameTextBox(Properties properties) throws Exception {
try{
LotNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LotNameTextBox.isEnabled()) {
throw new Exception("LotNameTextBox is not Enabled");
}
return LotNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ProductLots.PAGE, "LotNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LotNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LotNameTextBox).perform();
LotNameTextBox.click();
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
ObjectRepository.updateRepository(ProductLots.PAGE, "StatusLabel");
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
return waitForObject(driver, properties, ProductLots.PAGE, "StatusLabel");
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
ObjectRepository.updateRepository(ProductLots.PAGE, "StatusActiveLabel");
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
return waitForObject(driver, properties, ProductLots.PAGE, "StatusActiveLabel");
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

public void fill_ProductTextBox(String expectedValue, long millis) throws Exception {
ProductTextBox.clear();
if(expectedValue.trim().length()>0){
ProductTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProductTextBox(Properties properties){
ProductTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductTextBox(Properties properties){
ProductTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProductTextBox(){
return ProductTextBox.getAttribute("value");
}

public void assertText_ProductTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProductTextBox.getText());
}

public boolean verifyText_ProductTextBox(String expectedValue){
if(ProductTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductTextBox(String attributeName, String expectedValue){
if(ProductTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductTextBox(WebDriver driver, Properties properties){
if (getElement_ProductTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ProductLots.PAGE, "ProductTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductTextBox(driver, properties)==null) return null;
}
ProductTextBox.isDisplayed();
return ProductTextBox;
}

public WebElement verifyEnabled_ProductTextBox(Properties properties) throws Exception {
try{
ProductTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductTextBox.isEnabled()) {
throw new Exception("ProductTextBox is not Enabled");
}
return ProductTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ProductLots.PAGE, "ProductTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProductTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductTextBox).perform();
ProductTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ExpirationDateTextBox(String expectedValue, long millis) throws Exception {
ExpirationDateTextBox.clear();
if(expectedValue.trim().length()>0){
ExpirationDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ExpirationDateTextBox(Properties properties){
ExpirationDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExpirationDateTextBox(Properties properties){
ExpirationDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ExpirationDateTextBox(){
return ExpirationDateTextBox.getAttribute("value");
}

public void assertText_ExpirationDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ExpirationDateTextBox.getText());
}

public boolean verifyText_ExpirationDateTextBox(String expectedValue){
if(ExpirationDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ExpirationDateTextBox(String attributeName, String expectedValue){
if(ExpirationDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExpirationDateTextBox(WebDriver driver, Properties properties){
if (getElement_ExpirationDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ProductLots.PAGE, "ExpirationDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ExpirationDateTextBox(driver, properties)==null) return null;
}
ExpirationDateTextBox.isDisplayed();
return ExpirationDateTextBox;
}

public WebElement verifyEnabled_ExpirationDateTextBox(Properties properties) throws Exception {
try{
ExpirationDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ExpirationDateTextBox.isEnabled()) {
throw new Exception("ExpirationDateTextBox is not Enabled");
}
return ExpirationDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExpirationDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ProductLots.PAGE, "ExpirationDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ExpirationDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExpirationDateTextBox).perform();
ExpirationDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_LotNumberTextBox(String expectedValue, long millis) throws Exception {
LotNumberTextBox.clear();
if(expectedValue.trim().length()>0){
LotNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LotNumberTextBox(Properties properties){
LotNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberTextBox(Properties properties){
LotNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LotNumberTextBox(){
return LotNumberTextBox.getAttribute("value");
}

public void assertText_LotNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LotNumberTextBox.getText());
}

public boolean verifyText_LotNumberTextBox(String expectedValue){
if(LotNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LotNumberTextBox(String attributeName, String expectedValue){
if(LotNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotNumberTextBox(WebDriver driver, Properties properties){
if (getElement_LotNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ProductLots.PAGE, "LotNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LotNumberTextBox(driver, properties)==null) return null;
}
LotNumberTextBox.isDisplayed();
return LotNumberTextBox;
}

public WebElement verifyEnabled_LotNumberTextBox(Properties properties) throws Exception {
try{
LotNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LotNumberTextBox.isEnabled()) {
throw new Exception("LotNumberTextBox is not Enabled");
}
return LotNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ProductLots.PAGE, "LotNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LotNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberTextBox).perform();
LotNumberTextBox.click();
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
ObjectRepository.updateRepository(ProductLots.PAGE, "SaveButton");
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
return waitForObject(driver, properties, ProductLots.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveNewButton(Properties properties){
SaveNewButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveNewButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveNewButton).click(SaveNewButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveNewButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveNewButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveNewButton(String attributeName, String expectedValue){
if(SaveNewButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveNewButton(WebDriver driver, Properties properties){
if (getElement_SaveNewButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ProductLots.PAGE, "SaveNewButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveNewButton(driver, properties)==null) return null;
}
SaveNewButton.isDisplayed();
return SaveNewButton;
}

public WebElement verifyEnabled_SaveNewButton(Properties properties) throws Exception {
try{
SaveNewButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveNewButton.isEnabled()) {
throw new Exception("SaveNewButton is not Enabled");
}
return SaveNewButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveNewButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ProductLots.PAGE, "SaveNewButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelButton(Properties properties){
CancelButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelButton).click(CancelButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelButton(String attributeName, String expectedValue){
if(CancelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelButton(WebDriver driver, Properties properties){
if (getElement_CancelButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ProductLots.PAGE, "CancelButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelButton(driver, properties)==null) return null;
}
CancelButton.isDisplayed();
return CancelButton;
}

public WebElement verifyEnabled_CancelButton(Properties properties) throws Exception {
try{
CancelButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelButton.isEnabled()) {
throw new Exception("CancelButton is not Enabled");
}
return CancelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ProductLots.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_LotTitleLabel(Properties properties){
LotTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotTitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LotTitleLabel).click(LotTitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotTitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LotTitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LotTitleLabel(){
return LotTitleLabel.getText();
}

public void assertText_LotTitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, LotTitleLabel.getText());
}

public boolean verifyText_LotTitleLabel(String expectedValue){
if(LotTitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LotTitleLabel(String attributeName, String expectedValue){
if(LotTitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotTitleLabel(WebDriver driver, Properties properties){
if (getElement_LotTitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ProductLots.PAGE, "LotTitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LotTitleLabel(driver, properties)==null) return null;
}
LotTitleLabel.isDisplayed();
return LotTitleLabel;
}

public WebElement verifyEnabled_LotTitleLabel(Properties properties) throws Exception {
try{
LotTitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LotTitleLabel.isEnabled()) {
throw new Exception("LotTitleLabel is not Enabled");
}
return LotTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotTitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ProductLots.PAGE, "LotTitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LotTitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LotTitleLabel).perform();
LotTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ProductLots [ProductLotsTabLabel]";
if (verifyPresent_ProductLotsTabLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ProductLots [NewButton]";
if (verifyPresent_NewButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ProductLots [NewProductLotLabel]";
if (verifyPresent_NewProductLotLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ProductLots [LotNameTextBox]";
if (verifyPresent_LotNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ProductLots [StatusLabel]";
if (verifyPresent_StatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ProductLots [StatusActiveLabel]";
if (verifyPresent_StatusActiveLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ProductLots [ProductTextBox]";
if (verifyPresent_ProductTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ProductLots [ExpirationDateTextBox]";
if (verifyPresent_ExpirationDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ProductLots [LotNumberTextBox]";
if (verifyPresent_LotNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ProductLots [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ProductLots [SaveNewButton]";
if (verifyPresent_SaveNewButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ProductLots [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ProductLots [LotTitleLabel]";
if (verifyPresent_LotTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
