package pageObjects.Panorama;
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

public class INV_CIDetailsPage extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_CIDetailsPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_CIDetailsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Level1TitleLabel")
private WebElement Level1TitleLabel;

@SearchWith (inPage = INV_CIDetailsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Level1DataLabel")
private WebElement Level1DataLabel;

@SearchWith (inPage = INV_CIDetailsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Level2TitleLabel")
private WebElement Level2TitleLabel;

@SearchWith (inPage = INV_CIDetailsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Level2DataLabel")
private WebElement Level2DataLabel;

@SearchWith (inPage = INV_CIDetailsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Level3TitleLabel")
private WebElement Level3TitleLabel;

@SearchWith (inPage = INV_CIDetailsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Level3DataLabel")
private WebElement Level3DataLabel;

@SearchWith (inPage = INV_CIDetailsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Level4TitleLabel")
private WebElement Level4TitleLabel;

@SearchWith (inPage = INV_CIDetailsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Level4DataLabel")
private WebElement Level4DataLabel;

@SearchWith (inPage = INV_CIDetailsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Level5TitleLabel")
private WebElement Level5TitleLabel;

@SearchWith (inPage = INV_CIDetailsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Level5DataLabel")
private WebElement Level5DataLabel;

@SearchWith (inPage = INV_CIDetailsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Level6TitleLabel")
private WebElement Level6TitleLabel;

@SearchWith (inPage = INV_CIDetailsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Level6DataLabel")
private WebElement Level6DataLabel;

@SearchWith (inPage = INV_CIDetailsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AttachDocumentButton")
private WebElement AttachDocumentButton;

@SearchWith (inPage = INV_CIDetailsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeleteButton")
private WebElement DeleteButton;

@SearchWith (inPage = INV_CIDetailsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = INV_CIDetailsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

public void click_Level1TitleLabel(Properties properties){
Level1TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level1TitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level1TitleLabel).click(Level1TitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level1TitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level1TitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Level1TitleLabel(){
return Level1TitleLabel.getText();
}

public void assertText_Level1TitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level1TitleLabel.getText());
}

public boolean verifyText_Level1TitleLabel(String expectedValue){
if(Level1TitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level1TitleLabel(String attributeName, String expectedValue){
if(Level1TitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level1TitleLabel(WebDriver driver, Properties properties){
if (getElement_Level1TitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CIDetailsPage.PAGE, "Level1TitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Level1TitleLabel(driver, properties)==null) return null;
}
Level1TitleLabel.isDisplayed();
return Level1TitleLabel;
}

public WebElement verifyEnabled_Level1TitleLabel(Properties properties) throws Exception {
try{
Level1TitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Level1TitleLabel.isEnabled()) {
throw new Exception("Level1TitleLabel is not Enabled");
}
return Level1TitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Level1TitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CIDetailsPage.PAGE, "Level1TitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level1TitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level1TitleLabel).perform();
Level1TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level1DataLabel(Properties properties){
Level1DataLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level1DataLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level1DataLabel).click(Level1DataLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level1DataLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level1DataLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Level1DataLabel(){
return Level1DataLabel.getText();
}

public void assertText_Level1DataLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level1DataLabel.getText());
}

public boolean verifyText_Level1DataLabel(String expectedValue){
if(Level1DataLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level1DataLabel(String attributeName, String expectedValue){
if(Level1DataLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level1DataLabel(WebDriver driver, Properties properties){
if (getElement_Level1DataLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CIDetailsPage.PAGE, "Level1DataLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Level1DataLabel(driver, properties)==null) return null;
}
Level1DataLabel.isDisplayed();
return Level1DataLabel;
}

public WebElement verifyEnabled_Level1DataLabel(Properties properties) throws Exception {
try{
Level1DataLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Level1DataLabel.isEnabled()) {
throw new Exception("Level1DataLabel is not Enabled");
}
return Level1DataLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Level1DataLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CIDetailsPage.PAGE, "Level1DataLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level1DataLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level1DataLabel).perform();
Level1DataLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level2TitleLabel(Properties properties){
Level2TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level2TitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level2TitleLabel).click(Level2TitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level2TitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level2TitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Level2TitleLabel(){
return Level2TitleLabel.getText();
}

public void assertText_Level2TitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level2TitleLabel.getText());
}

public boolean verifyText_Level2TitleLabel(String expectedValue){
if(Level2TitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level2TitleLabel(String attributeName, String expectedValue){
if(Level2TitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level2TitleLabel(WebDriver driver, Properties properties){
if (getElement_Level2TitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CIDetailsPage.PAGE, "Level2TitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Level2TitleLabel(driver, properties)==null) return null;
}
Level2TitleLabel.isDisplayed();
return Level2TitleLabel;
}

public WebElement verifyEnabled_Level2TitleLabel(Properties properties) throws Exception {
try{
Level2TitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Level2TitleLabel.isEnabled()) {
throw new Exception("Level2TitleLabel is not Enabled");
}
return Level2TitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Level2TitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CIDetailsPage.PAGE, "Level2TitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level2TitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level2TitleLabel).perform();
Level2TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level2DataLabel(Properties properties){
Level2DataLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level2DataLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level2DataLabel).click(Level2DataLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level2DataLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level2DataLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Level2DataLabel(){
return Level2DataLabel.getText();
}

public void assertText_Level2DataLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level2DataLabel.getText());
}

public boolean verifyText_Level2DataLabel(String expectedValue){
if(Level2DataLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level2DataLabel(String attributeName, String expectedValue){
if(Level2DataLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level2DataLabel(WebDriver driver, Properties properties){
if (getElement_Level2DataLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CIDetailsPage.PAGE, "Level2DataLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Level2DataLabel(driver, properties)==null) return null;
}
Level2DataLabel.isDisplayed();
return Level2DataLabel;
}

public WebElement verifyEnabled_Level2DataLabel(Properties properties) throws Exception {
try{
Level2DataLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Level2DataLabel.isEnabled()) {
throw new Exception("Level2DataLabel is not Enabled");
}
return Level2DataLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Level2DataLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CIDetailsPage.PAGE, "Level2DataLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level2DataLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level2DataLabel).perform();
Level2DataLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level3TitleLabel(Properties properties){
Level3TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level3TitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level3TitleLabel).click(Level3TitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level3TitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level3TitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Level3TitleLabel(){
return Level3TitleLabel.getText();
}

public void assertText_Level3TitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level3TitleLabel.getText());
}

public boolean verifyText_Level3TitleLabel(String expectedValue){
if(Level3TitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level3TitleLabel(String attributeName, String expectedValue){
if(Level3TitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level3TitleLabel(WebDriver driver, Properties properties){
if (getElement_Level3TitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CIDetailsPage.PAGE, "Level3TitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Level3TitleLabel(driver, properties)==null) return null;
}
Level3TitleLabel.isDisplayed();
return Level3TitleLabel;
}

public WebElement verifyEnabled_Level3TitleLabel(Properties properties) throws Exception {
try{
Level3TitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Level3TitleLabel.isEnabled()) {
throw new Exception("Level3TitleLabel is not Enabled");
}
return Level3TitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Level3TitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CIDetailsPage.PAGE, "Level3TitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level3TitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level3TitleLabel).perform();
Level3TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level3DataLabel(Properties properties){
Level3DataLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level3DataLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level3DataLabel).click(Level3DataLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level3DataLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level3DataLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Level3DataLabel(){
return Level3DataLabel.getText();
}

public void assertText_Level3DataLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level3DataLabel.getText());
}

public boolean verifyText_Level3DataLabel(String expectedValue){
if(Level3DataLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level3DataLabel(String attributeName, String expectedValue){
if(Level3DataLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level3DataLabel(WebDriver driver, Properties properties){
if (getElement_Level3DataLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CIDetailsPage.PAGE, "Level3DataLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Level3DataLabel(driver, properties)==null) return null;
}
Level3DataLabel.isDisplayed();
return Level3DataLabel;
}

public WebElement verifyEnabled_Level3DataLabel(Properties properties) throws Exception {
try{
Level3DataLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Level3DataLabel.isEnabled()) {
throw new Exception("Level3DataLabel is not Enabled");
}
return Level3DataLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Level3DataLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CIDetailsPage.PAGE, "Level3DataLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level3DataLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level3DataLabel).perform();
Level3DataLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level4TitleLabel(Properties properties){
Level4TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level4TitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level4TitleLabel).click(Level4TitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level4TitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level4TitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Level4TitleLabel(){
return Level4TitleLabel.getText();
}

public void assertText_Level4TitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level4TitleLabel.getText());
}

public boolean verifyText_Level4TitleLabel(String expectedValue){
if(Level4TitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level4TitleLabel(String attributeName, String expectedValue){
if(Level4TitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level4TitleLabel(WebDriver driver, Properties properties){
if (getElement_Level4TitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CIDetailsPage.PAGE, "Level4TitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Level4TitleLabel(driver, properties)==null) return null;
}
Level4TitleLabel.isDisplayed();
return Level4TitleLabel;
}

public WebElement verifyEnabled_Level4TitleLabel(Properties properties) throws Exception {
try{
Level4TitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Level4TitleLabel.isEnabled()) {
throw new Exception("Level4TitleLabel is not Enabled");
}
return Level4TitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Level4TitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CIDetailsPage.PAGE, "Level4TitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level4TitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level4TitleLabel).perform();
Level4TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level4DataLabel(Properties properties){
Level4DataLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level4DataLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level4DataLabel).click(Level4DataLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level4DataLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level4DataLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Level4DataLabel(){
return Level4DataLabel.getText();
}

public void assertText_Level4DataLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level4DataLabel.getText());
}

public boolean verifyText_Level4DataLabel(String expectedValue){
if(Level4DataLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level4DataLabel(String attributeName, String expectedValue){
if(Level4DataLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level4DataLabel(WebDriver driver, Properties properties){
if (getElement_Level4DataLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CIDetailsPage.PAGE, "Level4DataLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Level4DataLabel(driver, properties)==null) return null;
}
Level4DataLabel.isDisplayed();
return Level4DataLabel;
}

public WebElement verifyEnabled_Level4DataLabel(Properties properties) throws Exception {
try{
Level4DataLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Level4DataLabel.isEnabled()) {
throw new Exception("Level4DataLabel is not Enabled");
}
return Level4DataLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Level4DataLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CIDetailsPage.PAGE, "Level4DataLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level4DataLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level4DataLabel).perform();
Level4DataLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level5TitleLabel(Properties properties){
Level5TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level5TitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level5TitleLabel).click(Level5TitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level5TitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level5TitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Level5TitleLabel(){
return Level5TitleLabel.getText();
}

public void assertText_Level5TitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level5TitleLabel.getText());
}

public boolean verifyText_Level5TitleLabel(String expectedValue){
if(Level5TitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level5TitleLabel(String attributeName, String expectedValue){
if(Level5TitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level5TitleLabel(WebDriver driver, Properties properties){
if (getElement_Level5TitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CIDetailsPage.PAGE, "Level5TitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Level5TitleLabel(driver, properties)==null) return null;
}
Level5TitleLabel.isDisplayed();
return Level5TitleLabel;
}

public WebElement verifyEnabled_Level5TitleLabel(Properties properties) throws Exception {
try{
Level5TitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Level5TitleLabel.isEnabled()) {
throw new Exception("Level5TitleLabel is not Enabled");
}
return Level5TitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Level5TitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CIDetailsPage.PAGE, "Level5TitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level5TitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level5TitleLabel).perform();
Level5TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level5DataLabel(Properties properties){
Level5DataLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level5DataLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level5DataLabel).click(Level5DataLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level5DataLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level5DataLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Level5DataLabel(){
return Level5DataLabel.getText();
}

public void assertText_Level5DataLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level5DataLabel.getText());
}

public boolean verifyText_Level5DataLabel(String expectedValue){
if(Level5DataLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level5DataLabel(String attributeName, String expectedValue){
if(Level5DataLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level5DataLabel(WebDriver driver, Properties properties){
if (getElement_Level5DataLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CIDetailsPage.PAGE, "Level5DataLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Level5DataLabel(driver, properties)==null) return null;
}
Level5DataLabel.isDisplayed();
return Level5DataLabel;
}

public WebElement verifyEnabled_Level5DataLabel(Properties properties) throws Exception {
try{
Level5DataLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Level5DataLabel.isEnabled()) {
throw new Exception("Level5DataLabel is not Enabled");
}
return Level5DataLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Level5DataLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CIDetailsPage.PAGE, "Level5DataLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level5DataLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level5DataLabel).perform();
Level5DataLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level6TitleLabel(Properties properties){
Level6TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level6TitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level6TitleLabel).click(Level6TitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level6TitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level6TitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Level6TitleLabel(){
return Level6TitleLabel.getText();
}

public void assertText_Level6TitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level6TitleLabel.getText());
}

public boolean verifyText_Level6TitleLabel(String expectedValue){
if(Level6TitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level6TitleLabel(String attributeName, String expectedValue){
if(Level6TitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level6TitleLabel(WebDriver driver, Properties properties){
if (getElement_Level6TitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CIDetailsPage.PAGE, "Level6TitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Level6TitleLabel(driver, properties)==null) return null;
}
Level6TitleLabel.isDisplayed();
return Level6TitleLabel;
}

public WebElement verifyEnabled_Level6TitleLabel(Properties properties) throws Exception {
try{
Level6TitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Level6TitleLabel.isEnabled()) {
throw new Exception("Level6TitleLabel is not Enabled");
}
return Level6TitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Level6TitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CIDetailsPage.PAGE, "Level6TitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level6TitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level6TitleLabel).perform();
Level6TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level6DataLabel(Properties properties){
Level6DataLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level6DataLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level6DataLabel).click(Level6DataLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Level6DataLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level6DataLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Level6DataLabel(){
return Level6DataLabel.getText();
}

public void assertText_Level6DataLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level6DataLabel.getText());
}

public boolean verifyText_Level6DataLabel(String expectedValue){
if(Level6DataLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level6DataLabel(String attributeName, String expectedValue){
if(Level6DataLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level6DataLabel(WebDriver driver, Properties properties){
if (getElement_Level6DataLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CIDetailsPage.PAGE, "Level6DataLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Level6DataLabel(driver, properties)==null) return null;
}
Level6DataLabel.isDisplayed();
return Level6DataLabel;
}

public WebElement verifyEnabled_Level6DataLabel(Properties properties) throws Exception {
try{
Level6DataLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Level6DataLabel.isEnabled()) {
throw new Exception("Level6DataLabel is not Enabled");
}
return Level6DataLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Level6DataLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CIDetailsPage.PAGE, "Level6DataLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level6DataLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Level6DataLabel).perform();
Level6DataLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AttachDocumentButton(Properties properties){
AttachDocumentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AttachDocumentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AttachDocumentButton).click(AttachDocumentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AttachDocumentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AttachDocumentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AttachDocumentButton(String attributeName, String expectedValue){
if(AttachDocumentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AttachDocumentButton(WebDriver driver, Properties properties){
if (getElement_AttachDocumentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CIDetailsPage.PAGE, "AttachDocumentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AttachDocumentButton(driver, properties)==null) return null;
}
AttachDocumentButton.isDisplayed();
return AttachDocumentButton;
}

public WebElement verifyEnabled_AttachDocumentButton(Properties properties) throws Exception {
try{
AttachDocumentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AttachDocumentButton.isEnabled()) {
throw new Exception("AttachDocumentButton is not Enabled");
}
return AttachDocumentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AttachDocumentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CIDetailsPage.PAGE, "AttachDocumentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeleteButton(Properties properties){
DeleteButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeleteButton).click(DeleteButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeleteButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeleteButton(String attributeName, String expectedValue){
if(DeleteButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeleteButton(WebDriver driver, Properties properties){
if (getElement_DeleteButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CIDetailsPage.PAGE, "DeleteButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeleteButton(driver, properties)==null) return null;
}
DeleteButton.isDisplayed();
return DeleteButton;
}

public WebElement verifyEnabled_DeleteButton(Properties properties) throws Exception {
try{
DeleteButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeleteButton.isEnabled()) {
throw new Exception("DeleteButton is not Enabled");
}
return DeleteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeleteButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CIDetailsPage.PAGE, "DeleteButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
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
ObjectRepository.updateRepository(INV_CIDetailsPage.PAGE, "SaveButton");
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
return waitForObject(driver, properties, INV_CIDetailsPage.PAGE, "SaveButton");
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
ObjectRepository.updateRepository(INV_CIDetailsPage.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_CIDetailsPage.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_CIDetailsPage [Level1TitleLabel]";
if (verifyPresent_Level1TitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CIDetailsPage [Level1DataLabel]";
if (verifyPresent_Level1DataLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CIDetailsPage [Level2TitleLabel]";
if (verifyPresent_Level2TitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CIDetailsPage [Level2DataLabel]";
if (verifyPresent_Level2DataLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CIDetailsPage [Level3TitleLabel]";
if (verifyPresent_Level3TitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CIDetailsPage [Level3DataLabel]";
if (verifyPresent_Level3DataLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CIDetailsPage [Level4TitleLabel]";
if (verifyPresent_Level4TitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CIDetailsPage [Level4DataLabel]";
if (verifyPresent_Level4DataLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CIDetailsPage [Level5TitleLabel]";
if (verifyPresent_Level5TitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CIDetailsPage [Level5DataLabel]";
if (verifyPresent_Level5DataLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CIDetailsPage [Level6TitleLabel]";
if (verifyPresent_Level6TitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CIDetailsPage [Level6DataLabel]";
if (verifyPresent_Level6DataLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CIDetailsPage [AttachDocumentButton]";
if (verifyPresent_AttachDocumentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CIDetailsPage [DeleteButton]";
if (verifyPresent_DeleteButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CIDetailsPage [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CIDetailsPage [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
