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

public class INVFrcstPrdDemandPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INVFrcstPrdDemandPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INVFrcstPrdDemandPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INVFrcstPrdDemandPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ApplyBaselineAdjustmentandConstraintFactorsforDropDown")
private WebElement ApplyBaselineAdjustmentandConstraintFactorsforDropDown;

@SearchWith (inPage = INVFrcstPrdDemandPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StartPeriodLabel")
private WebElement StartPeriodLabel;

@SearchWith (inPage = INVFrcstPrdDemandPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EndPeriodLabel")
private WebElement EndPeriodLabel;

@SearchWith (inPage = INVFrcstPrdDemandPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPCodeLabel")
private WebElement HPCodeLabel;

@SearchWith (inPage = INVFrcstPrdDemandPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CICodeLabel")
private WebElement CICodeLabel;

@SearchWith (inPage = INVFrcstPrdDemandPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductAlternateIDLabel")
private WebElement ProductAlternateIDLabel;

@SearchWith (inPage = INVFrcstPrdDemandPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CINameLabel")
private WebElement CINameLabel;

@SearchWith (inPage = INVFrcstPrdDemandPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CalculateButton")
private WebElement CalculateButton;

@SearchWith (inPage = INVFrcstPrdDemandPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BaselineAdjustmentA1TextBox")
private WebElement BaselineAdjustmentA1TextBox;

@SearchWith (inPage = INVFrcstPrdDemandPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ApplyFactorstoallProductsinthegroupButton")
private WebElement ApplyFactorstoallProductsinthegroupButton;

@SearchWith (inPage = INVFrcstPrdDemandPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = INVFrcstPrdDemandPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DisplayPreviousButton")
private WebElement DisplayPreviousButton;

@SearchWith (inPage = INVFrcstPrdDemandPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DisplayNextButton")
private WebElement DisplayNextButton;

@SearchWith (inPage = INVFrcstPrdDemandPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

@SearchWith (inPage = INVFrcstPrdDemandPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PrintButton")
private WebElement PrintButton;

public void click_PageTitleLabel(Properties properties){
PageTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).click(PageTitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PageTitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PageTitleLabel(){
return PageTitleLabel.getText();
}

public void assertText_PageTitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, PageTitleLabel.getText());
}

public boolean verifyText_PageTitleLabel(String expectedValue){
if(PageTitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PageTitleLabel(String attributeName, String expectedValue){
if(PageTitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PageTitleLabel(WebDriver driver, Properties properties){
if (getElement_PageTitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVFrcstPrdDemandPg.PAGE, "PageTitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PageTitleLabel(driver, properties)==null) return null;
}
PageTitleLabel.isDisplayed();
return PageTitleLabel;
}

public WebElement verifyEnabled_PageTitleLabel(Properties properties) throws Exception {
try{
PageTitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PageTitleLabel.isEnabled()) {
throw new Exception("PageTitleLabel is not Enabled");
}
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PageTitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVFrcstPrdDemandPg.PAGE, "PageTitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PageTitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).perform();
PageTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyBaselineAdjustmentandConstraintFactorsforDropDown(String attributeName, String expectedValue){
if(ApplyBaselineAdjustmentandConstraintFactorsforDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyBaselineAdjustmentandConstraintFactorsforDropDown(WebDriver driver, Properties properties){
if (getElement_ApplyBaselineAdjustmentandConstraintFactorsforDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVFrcstPrdDemandPg.PAGE, "ApplyBaselineAdjustmentandConstraintFactorsforDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ApplyBaselineAdjustmentandConstraintFactorsforDropDown(driver, properties)==null) return null;
}
ApplyBaselineAdjustmentandConstraintFactorsforDropDown.isDisplayed();
return ApplyBaselineAdjustmentandConstraintFactorsforDropDown;
}

public WebElement verifyEnabled_ApplyBaselineAdjustmentandConstraintFactorsforDropDown(Properties properties) throws Exception {
try{
ApplyBaselineAdjustmentandConstraintFactorsforDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ApplyBaselineAdjustmentandConstraintFactorsforDropDown.isEnabled()) {
throw new Exception("ApplyBaselineAdjustmentandConstraintFactorsforDropDown is not Enabled");
}
return ApplyBaselineAdjustmentandConstraintFactorsforDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApplyBaselineAdjustmentandConstraintFactorsforDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVFrcstPrdDemandPg.PAGE, "ApplyBaselineAdjustmentandConstraintFactorsforDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ApplyBaselineAdjustmentandConstraintFactorsforDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ApplyBaselineAdjustmentandConstraintFactorsforDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ApplyBaselineAdjustmentandConstraintFactorsforDropDown(String inputdata, Properties properties){
new Select (ApplyBaselineAdjustmentandConstraintFactorsforDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ApplyBaselineAdjustmentandConstraintFactorsforDropDown(){
return new Select (ApplyBaselineAdjustmentandConstraintFactorsforDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ApplyBaselineAdjustmentandConstraintFactorsforDropDown(){
return new Select (ApplyBaselineAdjustmentandConstraintFactorsforDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_StartPeriodLabel(Properties properties){
StartPeriodLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StartPeriodLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StartPeriodLabel).click(StartPeriodLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StartPeriodLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StartPeriodLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StartPeriodLabel(){
return StartPeriodLabel.getText();
}

public void assertText_StartPeriodLabel(String expectedValue){
Assert.assertEquals(expectedValue, StartPeriodLabel.getText());
}

public boolean verifyText_StartPeriodLabel(String expectedValue){
if(StartPeriodLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StartPeriodLabel(String attributeName, String expectedValue){
if(StartPeriodLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StartPeriodLabel(WebDriver driver, Properties properties){
if (getElement_StartPeriodLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVFrcstPrdDemandPg.PAGE, "StartPeriodLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StartPeriodLabel(driver, properties)==null) return null;
}
StartPeriodLabel.isDisplayed();
return StartPeriodLabel;
}

public WebElement verifyEnabled_StartPeriodLabel(Properties properties) throws Exception {
try{
StartPeriodLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StartPeriodLabel.isEnabled()) {
throw new Exception("StartPeriodLabel is not Enabled");
}
return StartPeriodLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StartPeriodLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVFrcstPrdDemandPg.PAGE, "StartPeriodLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StartPeriodLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StartPeriodLabel).perform();
StartPeriodLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EndPeriodLabel(Properties properties){
EndPeriodLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EndPeriodLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EndPeriodLabel).click(EndPeriodLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EndPeriodLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EndPeriodLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EndPeriodLabel(){
return EndPeriodLabel.getText();
}

public void assertText_EndPeriodLabel(String expectedValue){
Assert.assertEquals(expectedValue, EndPeriodLabel.getText());
}

public boolean verifyText_EndPeriodLabel(String expectedValue){
if(EndPeriodLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EndPeriodLabel(String attributeName, String expectedValue){
if(EndPeriodLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EndPeriodLabel(WebDriver driver, Properties properties){
if (getElement_EndPeriodLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVFrcstPrdDemandPg.PAGE, "EndPeriodLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EndPeriodLabel(driver, properties)==null) return null;
}
EndPeriodLabel.isDisplayed();
return EndPeriodLabel;
}

public WebElement verifyEnabled_EndPeriodLabel(Properties properties) throws Exception {
try{
EndPeriodLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EndPeriodLabel.isEnabled()) {
throw new Exception("EndPeriodLabel is not Enabled");
}
return EndPeriodLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EndPeriodLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVFrcstPrdDemandPg.PAGE, "EndPeriodLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EndPeriodLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EndPeriodLabel).perform();
EndPeriodLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPCodeLabel(Properties properties){
HPCodeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPCodeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPCodeLabel).click(HPCodeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPCodeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HPCodeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HPCodeLabel(){
return HPCodeLabel.getText();
}

public void assertText_HPCodeLabel(String expectedValue){
Assert.assertEquals(expectedValue, HPCodeLabel.getText());
}

public boolean verifyText_HPCodeLabel(String expectedValue){
if(HPCodeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPCodeLabel(String attributeName, String expectedValue){
if(HPCodeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPCodeLabel(WebDriver driver, Properties properties){
if (getElement_HPCodeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVFrcstPrdDemandPg.PAGE, "HPCodeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPCodeLabel(driver, properties)==null) return null;
}
HPCodeLabel.isDisplayed();
return HPCodeLabel;
}

public WebElement verifyEnabled_HPCodeLabel(Properties properties) throws Exception {
try{
HPCodeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPCodeLabel.isEnabled()) {
throw new Exception("HPCodeLabel is not Enabled");
}
return HPCodeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPCodeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVFrcstPrdDemandPg.PAGE, "HPCodeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPCodeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPCodeLabel).perform();
HPCodeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CICodeLabel(Properties properties){
CICodeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CICodeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeLabel).click(CICodeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CICodeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CICodeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CICodeLabel(){
return CICodeLabel.getText();
}

public void assertText_CICodeLabel(String expectedValue){
Assert.assertEquals(expectedValue, CICodeLabel.getText());
}

public boolean verifyText_CICodeLabel(String expectedValue){
if(CICodeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CICodeLabel(String attributeName, String expectedValue){
if(CICodeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CICodeLabel(WebDriver driver, Properties properties){
if (getElement_CICodeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVFrcstPrdDemandPg.PAGE, "CICodeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CICodeLabel(driver, properties)==null) return null;
}
CICodeLabel.isDisplayed();
return CICodeLabel;
}

public WebElement verifyEnabled_CICodeLabel(Properties properties) throws Exception {
try{
CICodeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CICodeLabel.isEnabled()) {
throw new Exception("CICodeLabel is not Enabled");
}
return CICodeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CICodeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVFrcstPrdDemandPg.PAGE, "CICodeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CICodeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeLabel).perform();
CICodeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductAlternateIDLabel(Properties properties){
ProductAlternateIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductAlternateIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductAlternateIDLabel).click(ProductAlternateIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductAlternateIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductAlternateIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProductAlternateIDLabel(){
return ProductAlternateIDLabel.getText();
}

public void assertText_ProductAlternateIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, ProductAlternateIDLabel.getText());
}

public boolean verifyText_ProductAlternateIDLabel(String expectedValue){
if(ProductAlternateIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductAlternateIDLabel(String attributeName, String expectedValue){
if(ProductAlternateIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductAlternateIDLabel(WebDriver driver, Properties properties){
if (getElement_ProductAlternateIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVFrcstPrdDemandPg.PAGE, "ProductAlternateIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductAlternateIDLabel(driver, properties)==null) return null;
}
ProductAlternateIDLabel.isDisplayed();
return ProductAlternateIDLabel;
}

public WebElement verifyEnabled_ProductAlternateIDLabel(Properties properties) throws Exception {
try{
ProductAlternateIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductAlternateIDLabel.isEnabled()) {
throw new Exception("ProductAlternateIDLabel is not Enabled");
}
return ProductAlternateIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductAlternateIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVFrcstPrdDemandPg.PAGE, "ProductAlternateIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProductAlternateIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductAlternateIDLabel).perform();
ProductAlternateIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CINameLabel(Properties properties){
CINameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CINameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CINameLabel).click(CINameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CINameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CINameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CINameLabel(){
return CINameLabel.getText();
}

public void assertText_CINameLabel(String expectedValue){
Assert.assertEquals(expectedValue, CINameLabel.getText());
}

public boolean verifyText_CINameLabel(String expectedValue){
if(CINameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CINameLabel(String attributeName, String expectedValue){
if(CINameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CINameLabel(WebDriver driver, Properties properties){
if (getElement_CINameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVFrcstPrdDemandPg.PAGE, "CINameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CINameLabel(driver, properties)==null) return null;
}
CINameLabel.isDisplayed();
return CINameLabel;
}

public WebElement verifyEnabled_CINameLabel(Properties properties) throws Exception {
try{
CINameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CINameLabel.isEnabled()) {
throw new Exception("CINameLabel is not Enabled");
}
return CINameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CINameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVFrcstPrdDemandPg.PAGE, "CINameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CINameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CINameLabel).perform();
CINameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CalculateButton(Properties properties){
CalculateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CalculateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CalculateButton).click(CalculateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CalculateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CalculateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CalculateButton(String attributeName, String expectedValue){
if(CalculateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CalculateButton(WebDriver driver, Properties properties){
if (getElement_CalculateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVFrcstPrdDemandPg.PAGE, "CalculateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CalculateButton(driver, properties)==null) return null;
}
CalculateButton.isDisplayed();
return CalculateButton;
}

public WebElement verifyEnabled_CalculateButton(Properties properties) throws Exception {
try{
CalculateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CalculateButton.isEnabled()) {
throw new Exception("CalculateButton is not Enabled");
}
return CalculateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CalculateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVFrcstPrdDemandPg.PAGE, "CalculateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_BaselineAdjustmentA1TextBox(String expectedValue, long millis) throws Exception {
BaselineAdjustmentA1TextBox.clear();
if(expectedValue.trim().length()>0){
BaselineAdjustmentA1TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_BaselineAdjustmentA1TextBox(Properties properties){
BaselineAdjustmentA1TextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BaselineAdjustmentA1TextBox(Properties properties){
BaselineAdjustmentA1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_BaselineAdjustmentA1TextBox(){
return BaselineAdjustmentA1TextBox.getAttribute("value");
}

public void assertText_BaselineAdjustmentA1TextBox(String expectedValue){
Assert.assertEquals(expectedValue, BaselineAdjustmentA1TextBox.getText());
}

public boolean verifyText_BaselineAdjustmentA1TextBox(String expectedValue){
if(BaselineAdjustmentA1TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_BaselineAdjustmentA1TextBox(String attributeName, String expectedValue){
if(BaselineAdjustmentA1TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BaselineAdjustmentA1TextBox(WebDriver driver, Properties properties){
if (getElement_BaselineAdjustmentA1TextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVFrcstPrdDemandPg.PAGE, "BaselineAdjustmentA1TextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BaselineAdjustmentA1TextBox(driver, properties)==null) return null;
}
BaselineAdjustmentA1TextBox.isDisplayed();
return BaselineAdjustmentA1TextBox;
}

public WebElement verifyEnabled_BaselineAdjustmentA1TextBox(Properties properties) throws Exception {
try{
BaselineAdjustmentA1TextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BaselineAdjustmentA1TextBox.isEnabled()) {
throw new Exception("BaselineAdjustmentA1TextBox is not Enabled");
}
return BaselineAdjustmentA1TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BaselineAdjustmentA1TextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVFrcstPrdDemandPg.PAGE, "BaselineAdjustmentA1TextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_BaselineAdjustmentA1TextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BaselineAdjustmentA1TextBox).perform();
BaselineAdjustmentA1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyFactorstoallProductsinthegroupButton(Properties properties){
ApplyFactorstoallProductsinthegroupButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyFactorstoallProductsinthegroupButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ApplyFactorstoallProductsinthegroupButton).click(ApplyFactorstoallProductsinthegroupButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyFactorstoallProductsinthegroupButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplyFactorstoallProductsinthegroupButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyFactorstoallProductsinthegroupButton(String attributeName, String expectedValue){
if(ApplyFactorstoallProductsinthegroupButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyFactorstoallProductsinthegroupButton(WebDriver driver, Properties properties){
if (getElement_ApplyFactorstoallProductsinthegroupButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVFrcstPrdDemandPg.PAGE, "ApplyFactorstoallProductsinthegroupButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ApplyFactorstoallProductsinthegroupButton(driver, properties)==null) return null;
}
ApplyFactorstoallProductsinthegroupButton.isDisplayed();
return ApplyFactorstoallProductsinthegroupButton;
}

public WebElement verifyEnabled_ApplyFactorstoallProductsinthegroupButton(Properties properties) throws Exception {
try{
ApplyFactorstoallProductsinthegroupButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ApplyFactorstoallProductsinthegroupButton.isEnabled()) {
throw new Exception("ApplyFactorstoallProductsinthegroupButton is not Enabled");
}
return ApplyFactorstoallProductsinthegroupButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApplyFactorstoallProductsinthegroupButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVFrcstPrdDemandPg.PAGE, "ApplyFactorstoallProductsinthegroupButton");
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
ObjectRepository.updateRepository(INVFrcstPrdDemandPg.PAGE, "SaveButton");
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
return waitForObject(driver, properties, INVFrcstPrdDemandPg.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DisplayPreviousButton(Properties properties){
DisplayPreviousButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DisplayPreviousButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DisplayPreviousButton).click(DisplayPreviousButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DisplayPreviousButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DisplayPreviousButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DisplayPreviousButton(String attributeName, String expectedValue){
if(DisplayPreviousButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DisplayPreviousButton(WebDriver driver, Properties properties){
if (getElement_DisplayPreviousButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVFrcstPrdDemandPg.PAGE, "DisplayPreviousButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DisplayPreviousButton(driver, properties)==null) return null;
}
DisplayPreviousButton.isDisplayed();
return DisplayPreviousButton;
}

public WebElement verifyEnabled_DisplayPreviousButton(Properties properties) throws Exception {
try{
DisplayPreviousButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DisplayPreviousButton.isEnabled()) {
throw new Exception("DisplayPreviousButton is not Enabled");
}
return DisplayPreviousButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DisplayPreviousButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVFrcstPrdDemandPg.PAGE, "DisplayPreviousButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DisplayNextButton(Properties properties){
DisplayNextButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DisplayNextButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DisplayNextButton).click(DisplayNextButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DisplayNextButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DisplayNextButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DisplayNextButton(String attributeName, String expectedValue){
if(DisplayNextButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DisplayNextButton(WebDriver driver, Properties properties){
if (getElement_DisplayNextButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVFrcstPrdDemandPg.PAGE, "DisplayNextButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DisplayNextButton(driver, properties)==null) return null;
}
DisplayNextButton.isDisplayed();
return DisplayNextButton;
}

public WebElement verifyEnabled_DisplayNextButton(Properties properties) throws Exception {
try{
DisplayNextButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DisplayNextButton.isEnabled()) {
throw new Exception("DisplayNextButton is not Enabled");
}
return DisplayNextButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DisplayNextButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVFrcstPrdDemandPg.PAGE, "DisplayNextButton");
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
ObjectRepository.updateRepository(INVFrcstPrdDemandPg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INVFrcstPrdDemandPg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PrintButton(Properties properties){
PrintButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PrintButton).click(PrintButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintButton(String attributeName, String expectedValue){
if(PrintButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintButton(WebDriver driver, Properties properties){
if (getElement_PrintButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVFrcstPrdDemandPg.PAGE, "PrintButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PrintButton(driver, properties)==null) return null;
}
PrintButton.isDisplayed();
return PrintButton;
}

public WebElement verifyEnabled_PrintButton(Properties properties) throws Exception {
try{
PrintButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PrintButton.isEnabled()) {
throw new Exception("PrintButton is not Enabled");
}
return PrintButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVFrcstPrdDemandPg.PAGE, "PrintButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INVFrcstPrdDemandPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVFrcstPrdDemandPg [ApplyBaselineAdjustmentandConstraintFactorsforDropDown]";
if (verifyPresent_ApplyBaselineAdjustmentandConstraintFactorsforDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVFrcstPrdDemandPg [StartPeriodLabel]";
if (verifyPresent_StartPeriodLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVFrcstPrdDemandPg [EndPeriodLabel]";
if (verifyPresent_EndPeriodLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVFrcstPrdDemandPg [HPCodeLabel]";
if (verifyPresent_HPCodeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVFrcstPrdDemandPg [CICodeLabel]";
if (verifyPresent_CICodeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVFrcstPrdDemandPg [ProductAlternateIDLabel]";
if (verifyPresent_ProductAlternateIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVFrcstPrdDemandPg [CINameLabel]";
if (verifyPresent_CINameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVFrcstPrdDemandPg [CalculateButton]";
if (verifyPresent_CalculateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVFrcstPrdDemandPg [BaselineAdjustmentA1TextBox]";
if (verifyPresent_BaselineAdjustmentA1TextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVFrcstPrdDemandPg [ApplyFactorstoallProductsinthegroupButton]";
if (verifyPresent_ApplyFactorstoallProductsinthegroupButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVFrcstPrdDemandPg [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVFrcstPrdDemandPg [DisplayPreviousButton]";
if (verifyPresent_DisplayPreviousButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVFrcstPrdDemandPg [DisplayNextButton]";
if (verifyPresent_DisplayNextButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVFrcstPrdDemandPg [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVFrcstPrdDemandPg [PrintButton]";
if (verifyPresent_PrintButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
