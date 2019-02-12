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

public class IMM_Cohort extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.IMM_Cohort";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = IMM_Cohort.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CohortLabel")
private WebElement CohortLabel;
private String defaultvalue_CohortLabel = "Search Cohort";
public String defaultvalue_CohortLabel (){
return defaultvalue_CohortLabel;
}


@SearchWith (inPage = IMM_Cohort.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CohortIdTextBox")
private WebElement CohortIdTextBox;

@SearchWith (inPage = IMM_Cohort.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = IMM_Cohort.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TotalLabel")
private WebElement TotalLabel;
private String defaultvalue_TotalLabel = "Total: 1";
public String defaultvalue_TotalLabel (){
return defaultvalue_TotalLabel;
}


public void click_CohortLabel(Properties properties){
CohortLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CohortLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CohortLabel).click(CohortLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CohortLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CohortLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CohortLabel(){
return CohortLabel.getText();
}

public void assertText_CohortLabel(String expectedValue){
Assert.assertEquals(expectedValue, CohortLabel.getText());
}

public boolean verifyText_CohortLabel(String expectedValue){
if(CohortLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CohortLabel(String attributeName, String expectedValue){
if(CohortLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CohortLabel(WebDriver driver, Properties properties){
if (getElement_CohortLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Cohort.PAGE, "CohortLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CohortLabel(driver, properties)==null) return null;
}
CohortLabel.isDisplayed();
return CohortLabel;
}

public WebElement verifyEnabled_CohortLabel(Properties properties) throws Exception {
try{
CohortLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CohortLabel.isEnabled()) {
throw new Exception("CohortLabel is not Enabled");
}
return CohortLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CohortLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Cohort.PAGE, "CohortLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CohortLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CohortLabel).perform();
CohortLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CohortIdTextBox(String expectedValue, long millis) throws Exception {
CohortIdTextBox.clear();
if(expectedValue.trim().length()>0){
CohortIdTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CohortIdTextBox(Properties properties){
CohortIdTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CohortIdTextBox(Properties properties){
CohortIdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CohortIdTextBox(){
return CohortIdTextBox.getAttribute("value");
}

public void assertText_CohortIdTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CohortIdTextBox.getText());
}

public boolean verifyText_CohortIdTextBox(String expectedValue){
if(CohortIdTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CohortIdTextBox(String attributeName, String expectedValue){
if(CohortIdTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CohortIdTextBox(WebDriver driver, Properties properties){
if (getElement_CohortIdTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Cohort.PAGE, "CohortIdTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CohortIdTextBox(driver, properties)==null) return null;
}
CohortIdTextBox.isDisplayed();
return CohortIdTextBox;
}

public WebElement verifyEnabled_CohortIdTextBox(Properties properties) throws Exception {
try{
CohortIdTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CohortIdTextBox.isEnabled()) {
throw new Exception("CohortIdTextBox is not Enabled");
}
return CohortIdTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CohortIdTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Cohort.PAGE, "CohortIdTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CohortIdTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CohortIdTextBox).perform();
CohortIdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton(Properties properties){
SearchButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchButton).click(SearchButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchButton(String attributeName, String expectedValue){
if(SearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchButton(WebDriver driver, Properties properties){
if (getElement_SearchButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Cohort.PAGE, "SearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchButton(driver, properties)==null) return null;
}
SearchButton.isDisplayed();
return SearchButton;
}

public WebElement verifyEnabled_SearchButton(Properties properties) throws Exception {
try{
SearchButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchButton.isEnabled()) {
throw new Exception("SearchButton is not Enabled");
}
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Cohort.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_TotalLabel(Properties properties){
TotalLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TotalLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TotalLabel).click(TotalLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TotalLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TotalLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TotalLabel(){
return TotalLabel.getText();
}

public void assertText_TotalLabel(String expectedValue){
Assert.assertEquals(expectedValue, TotalLabel.getText());
}

public boolean verifyText_TotalLabel(String expectedValue){
if(TotalLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TotalLabel(String attributeName, String expectedValue){
if(TotalLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TotalLabel(WebDriver driver, Properties properties){
if (getElement_TotalLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Cohort.PAGE, "TotalLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TotalLabel(driver, properties)==null) return null;
}
TotalLabel.isDisplayed();
return TotalLabel;
}

public WebElement verifyEnabled_TotalLabel(Properties properties) throws Exception {
try{
TotalLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TotalLabel.isEnabled()) {
throw new Exception("TotalLabel is not Enabled");
}
return TotalLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TotalLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Cohort.PAGE, "TotalLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TotalLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TotalLabel).perform();
TotalLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "IMM_Cohort [CohortLabel]";
if (verifyPresent_CohortLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Cohort [CohortIdTextBox]";
if (verifyPresent_CohortIdTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Cohort [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Cohort [TotalLabel]";
if (verifyPresent_TotalLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
