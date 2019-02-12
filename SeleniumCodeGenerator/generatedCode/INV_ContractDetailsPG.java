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

public class INV_ContractDetailsPG extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_ContractDetailsPG";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SupplierCodeDropDown")
private WebElement SupplierCodeDropDown;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContractTypeDropDown")
private WebElement ContractTypeDropDown;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StatusLabel")
private WebElement StatusLabel;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EffectiveFromYTextBox")
private WebElement EffectiveFromYTextBox;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EffectiveFromMTextBox")
private WebElement EffectiveFromMTextBox;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EffectiveFromDTextBox")
private WebElement EffectiveFromDTextBox;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EffectiveToYTextBox")
private WebElement EffectiveToYTextBox;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EffectiveToMTextBox")
private WebElement EffectiveToMTextBox;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EffectiveToDTextBox")
private WebElement EffectiveToDTextBox;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProcurementLeadTimeTextBox")
private WebElement ProcurementLeadTimeTextBox;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProcurementLeadTimeUOMDropDown")
private WebElement ProcurementLeadTimeUOMDropDown;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RemoveFromContractButton")
private WebElement RemoveFromContractButton;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPsTableWebElement")
private WebElement HPsTableWebElement;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddHPsButton")
private WebElement AddHPsButton;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelProductButton")
private WebElement CancelProductButton;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddProductButton")
private WebElement AddProductButton;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductsTableWebElement")
private WebElement ProductsTableWebElement;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AmendContractButton")
private WebElement AmendContractButton;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewHistoryButton")
private WebElement ViewHistoryButton;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SuspendContractButton")
private WebElement SuspendContractButton;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LandContractButton")
private WebElement LandContractButton;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddAttachmentsButton")
private WebElement AddAttachmentsButton;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateCopyButton")
private WebElement CreateCopyButton;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveContractButton")
private WebElement SaveContractButton;

@SearchWith (inPage = INV_ContractDetailsPG.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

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
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "PageTitleLabel");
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

public boolean verifyAttribute_SupplierCodeDropDown(String attributeName, String expectedValue){
if(SupplierCodeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SupplierCodeDropDown(WebDriver driver, Properties properties){
if (getElement_SupplierCodeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "SupplierCodeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SupplierCodeDropDown(driver, properties)==null) return null;
}
SupplierCodeDropDown.isDisplayed();
return SupplierCodeDropDown;
}

public WebElement verifyEnabled_SupplierCodeDropDown(Properties properties) throws Exception {
try{
SupplierCodeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SupplierCodeDropDown.isEnabled()) {
throw new Exception("SupplierCodeDropDown is not Enabled");
}
return SupplierCodeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SupplierCodeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "SupplierCodeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SupplierCodeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (SupplierCodeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_SupplierCodeDropDown(String inputdata, Properties properties){
new Select (SupplierCodeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SupplierCodeDropDown(){
return new Select (SupplierCodeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SupplierCodeDropDown(){
return new Select (SupplierCodeDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_ContractTypeDropDown(String attributeName, String expectedValue){
if(ContractTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContractTypeDropDown(WebDriver driver, Properties properties){
if (getElement_ContractTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "ContractTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContractTypeDropDown(driver, properties)==null) return null;
}
ContractTypeDropDown.isDisplayed();
return ContractTypeDropDown;
}

public WebElement verifyEnabled_ContractTypeDropDown(Properties properties) throws Exception {
try{
ContractTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContractTypeDropDown.isEnabled()) {
throw new Exception("ContractTypeDropDown is not Enabled");
}
return ContractTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContractTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "ContractTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ContractTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ContractTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ContractTypeDropDown(String inputdata, Properties properties){
new Select (ContractTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ContractTypeDropDown(){
return new Select (ContractTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ContractTypeDropDown(){
return new Select (ContractTypeDropDown).getFirstSelectedOption().getAttribute("value");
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
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "StatusLabel");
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
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "StatusLabel");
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

public void fill_EffectiveFromYTextBox(String expectedValue, long millis) throws Exception {
EffectiveFromYTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveFromYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveFromYTextBox(Properties properties){
EffectiveFromYTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveFromYTextBox(Properties properties){
EffectiveFromYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveFromYTextBox(){
return EffectiveFromYTextBox.getAttribute("value");
}

public void assertText_EffectiveFromYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveFromYTextBox.getText());
}

public boolean verifyText_EffectiveFromYTextBox(String expectedValue){
if(EffectiveFromYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveFromYTextBox(String attributeName, String expectedValue){
if(EffectiveFromYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveFromYTextBox(WebDriver driver, Properties properties){
if (getElement_EffectiveFromYTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "EffectiveFromYTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EffectiveFromYTextBox(driver, properties)==null) return null;
}
EffectiveFromYTextBox.isDisplayed();
return EffectiveFromYTextBox;
}

public WebElement verifyEnabled_EffectiveFromYTextBox(Properties properties) throws Exception {
try{
EffectiveFromYTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EffectiveFromYTextBox.isEnabled()) {
throw new Exception("EffectiveFromYTextBox is not Enabled");
}
return EffectiveFromYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EffectiveFromYTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "EffectiveFromYTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveFromYTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveFromYTextBox).perform();
EffectiveFromYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveFromMTextBox(String expectedValue, long millis) throws Exception {
EffectiveFromMTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveFromMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveFromMTextBox(Properties properties){
EffectiveFromMTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveFromMTextBox(Properties properties){
EffectiveFromMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveFromMTextBox(){
return EffectiveFromMTextBox.getAttribute("value");
}

public void assertText_EffectiveFromMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveFromMTextBox.getText());
}

public boolean verifyText_EffectiveFromMTextBox(String expectedValue){
if(EffectiveFromMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveFromMTextBox(String attributeName, String expectedValue){
if(EffectiveFromMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveFromMTextBox(WebDriver driver, Properties properties){
if (getElement_EffectiveFromMTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "EffectiveFromMTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EffectiveFromMTextBox(driver, properties)==null) return null;
}
EffectiveFromMTextBox.isDisplayed();
return EffectiveFromMTextBox;
}

public WebElement verifyEnabled_EffectiveFromMTextBox(Properties properties) throws Exception {
try{
EffectiveFromMTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EffectiveFromMTextBox.isEnabled()) {
throw new Exception("EffectiveFromMTextBox is not Enabled");
}
return EffectiveFromMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EffectiveFromMTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "EffectiveFromMTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveFromMTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveFromMTextBox).perform();
EffectiveFromMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveFromDTextBox(String expectedValue, long millis) throws Exception {
EffectiveFromDTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveFromDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveFromDTextBox(Properties properties){
EffectiveFromDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveFromDTextBox(Properties properties){
EffectiveFromDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveFromDTextBox(){
return EffectiveFromDTextBox.getAttribute("value");
}

public void assertText_EffectiveFromDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveFromDTextBox.getText());
}

public boolean verifyText_EffectiveFromDTextBox(String expectedValue){
if(EffectiveFromDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveFromDTextBox(String attributeName, String expectedValue){
if(EffectiveFromDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveFromDTextBox(WebDriver driver, Properties properties){
if (getElement_EffectiveFromDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "EffectiveFromDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EffectiveFromDTextBox(driver, properties)==null) return null;
}
EffectiveFromDTextBox.isDisplayed();
return EffectiveFromDTextBox;
}

public WebElement verifyEnabled_EffectiveFromDTextBox(Properties properties) throws Exception {
try{
EffectiveFromDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EffectiveFromDTextBox.isEnabled()) {
throw new Exception("EffectiveFromDTextBox is not Enabled");
}
return EffectiveFromDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EffectiveFromDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "EffectiveFromDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveFromDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveFromDTextBox).perform();
EffectiveFromDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveToYTextBox(String expectedValue, long millis) throws Exception {
EffectiveToYTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveToYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveToYTextBox(Properties properties){
EffectiveToYTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveToYTextBox(Properties properties){
EffectiveToYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveToYTextBox(){
return EffectiveToYTextBox.getAttribute("value");
}

public void assertText_EffectiveToYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveToYTextBox.getText());
}

public boolean verifyText_EffectiveToYTextBox(String expectedValue){
if(EffectiveToYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveToYTextBox(String attributeName, String expectedValue){
if(EffectiveToYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveToYTextBox(WebDriver driver, Properties properties){
if (getElement_EffectiveToYTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "EffectiveToYTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EffectiveToYTextBox(driver, properties)==null) return null;
}
EffectiveToYTextBox.isDisplayed();
return EffectiveToYTextBox;
}

public WebElement verifyEnabled_EffectiveToYTextBox(Properties properties) throws Exception {
try{
EffectiveToYTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EffectiveToYTextBox.isEnabled()) {
throw new Exception("EffectiveToYTextBox is not Enabled");
}
return EffectiveToYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EffectiveToYTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "EffectiveToYTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveToYTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveToYTextBox).perform();
EffectiveToYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveToMTextBox(String expectedValue, long millis) throws Exception {
EffectiveToMTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveToMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveToMTextBox(Properties properties){
EffectiveToMTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveToMTextBox(Properties properties){
EffectiveToMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveToMTextBox(){
return EffectiveToMTextBox.getAttribute("value");
}

public void assertText_EffectiveToMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveToMTextBox.getText());
}

public boolean verifyText_EffectiveToMTextBox(String expectedValue){
if(EffectiveToMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveToMTextBox(String attributeName, String expectedValue){
if(EffectiveToMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveToMTextBox(WebDriver driver, Properties properties){
if (getElement_EffectiveToMTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "EffectiveToMTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EffectiveToMTextBox(driver, properties)==null) return null;
}
EffectiveToMTextBox.isDisplayed();
return EffectiveToMTextBox;
}

public WebElement verifyEnabled_EffectiveToMTextBox(Properties properties) throws Exception {
try{
EffectiveToMTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EffectiveToMTextBox.isEnabled()) {
throw new Exception("EffectiveToMTextBox is not Enabled");
}
return EffectiveToMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EffectiveToMTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "EffectiveToMTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveToMTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveToMTextBox).perform();
EffectiveToMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveToDTextBox(String expectedValue, long millis) throws Exception {
EffectiveToDTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveToDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveToDTextBox(Properties properties){
EffectiveToDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveToDTextBox(Properties properties){
EffectiveToDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveToDTextBox(){
return EffectiveToDTextBox.getAttribute("value");
}

public void assertText_EffectiveToDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveToDTextBox.getText());
}

public boolean verifyText_EffectiveToDTextBox(String expectedValue){
if(EffectiveToDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveToDTextBox(String attributeName, String expectedValue){
if(EffectiveToDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveToDTextBox(WebDriver driver, Properties properties){
if (getElement_EffectiveToDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "EffectiveToDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EffectiveToDTextBox(driver, properties)==null) return null;
}
EffectiveToDTextBox.isDisplayed();
return EffectiveToDTextBox;
}

public WebElement verifyEnabled_EffectiveToDTextBox(Properties properties) throws Exception {
try{
EffectiveToDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EffectiveToDTextBox.isEnabled()) {
throw new Exception("EffectiveToDTextBox is not Enabled");
}
return EffectiveToDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EffectiveToDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "EffectiveToDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveToDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveToDTextBox).perform();
EffectiveToDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ProcurementLeadTimeTextBox(String expectedValue, long millis) throws Exception {
ProcurementLeadTimeTextBox.clear();
if(expectedValue.trim().length()>0){
ProcurementLeadTimeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProcurementLeadTimeTextBox(Properties properties){
ProcurementLeadTimeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProcurementLeadTimeTextBox(Properties properties){
ProcurementLeadTimeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProcurementLeadTimeTextBox(){
return ProcurementLeadTimeTextBox.getAttribute("value");
}

public void assertText_ProcurementLeadTimeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProcurementLeadTimeTextBox.getText());
}

public boolean verifyText_ProcurementLeadTimeTextBox(String expectedValue){
if(ProcurementLeadTimeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProcurementLeadTimeTextBox(String attributeName, String expectedValue){
if(ProcurementLeadTimeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProcurementLeadTimeTextBox(WebDriver driver, Properties properties){
if (getElement_ProcurementLeadTimeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "ProcurementLeadTimeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProcurementLeadTimeTextBox(driver, properties)==null) return null;
}
ProcurementLeadTimeTextBox.isDisplayed();
return ProcurementLeadTimeTextBox;
}

public WebElement verifyEnabled_ProcurementLeadTimeTextBox(Properties properties) throws Exception {
try{
ProcurementLeadTimeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProcurementLeadTimeTextBox.isEnabled()) {
throw new Exception("ProcurementLeadTimeTextBox is not Enabled");
}
return ProcurementLeadTimeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProcurementLeadTimeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "ProcurementLeadTimeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProcurementLeadTimeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProcurementLeadTimeTextBox).perform();
ProcurementLeadTimeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProcurementLeadTimeUOMDropDown(String attributeName, String expectedValue){
if(ProcurementLeadTimeUOMDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProcurementLeadTimeUOMDropDown(WebDriver driver, Properties properties){
if (getElement_ProcurementLeadTimeUOMDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "ProcurementLeadTimeUOMDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProcurementLeadTimeUOMDropDown(driver, properties)==null) return null;
}
ProcurementLeadTimeUOMDropDown.isDisplayed();
return ProcurementLeadTimeUOMDropDown;
}

public WebElement verifyEnabled_ProcurementLeadTimeUOMDropDown(Properties properties) throws Exception {
try{
ProcurementLeadTimeUOMDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProcurementLeadTimeUOMDropDown.isEnabled()) {
throw new Exception("ProcurementLeadTimeUOMDropDown is not Enabled");
}
return ProcurementLeadTimeUOMDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProcurementLeadTimeUOMDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "ProcurementLeadTimeUOMDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ProcurementLeadTimeUOMDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ProcurementLeadTimeUOMDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ProcurementLeadTimeUOMDropDown(String inputdata, Properties properties){
new Select (ProcurementLeadTimeUOMDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ProcurementLeadTimeUOMDropDown(){
return new Select (ProcurementLeadTimeUOMDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ProcurementLeadTimeUOMDropDown(){
return new Select (ProcurementLeadTimeUOMDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_RemoveFromContractButton(Properties properties){
RemoveFromContractButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RemoveFromContractButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RemoveFromContractButton).click(RemoveFromContractButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RemoveFromContractButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RemoveFromContractButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RemoveFromContractButton(String attributeName, String expectedValue){
if(RemoveFromContractButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RemoveFromContractButton(WebDriver driver, Properties properties){
if (getElement_RemoveFromContractButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "RemoveFromContractButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RemoveFromContractButton(driver, properties)==null) return null;
}
RemoveFromContractButton.isDisplayed();
return RemoveFromContractButton;
}

public WebElement verifyEnabled_RemoveFromContractButton(Properties properties) throws Exception {
try{
RemoveFromContractButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RemoveFromContractButton.isEnabled()) {
throw new Exception("RemoveFromContractButton is not Enabled");
}
return RemoveFromContractButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RemoveFromContractButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "RemoveFromContractButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HPsTableWebElement(Properties properties){
HPsTableWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HPsTableWebElement(){
return HPsTableWebElement.getText();
}

public void assertText_HPsTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, HPsTableWebElement.getText());
}

public boolean verifyText_HPsTableWebElement(String expectedValue){
if(HPsTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPsTableWebElement(String attributeName, String expectedValue){
if(HPsTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPsTableWebElement(WebDriver driver, Properties properties){
if (getElement_HPsTableWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "HPsTableWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPsTableWebElement(driver, properties)==null) return null;
}
HPsTableWebElement.isDisplayed();
return HPsTableWebElement;
}

public WebElement verifyEnabled_HPsTableWebElement(Properties properties) throws Exception {
try{
HPsTableWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPsTableWebElement.isEnabled()) {
throw new Exception("HPsTableWebElement is not Enabled");
}
return HPsTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPsTableWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "HPsTableWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddHPsButton(Properties properties){
AddHPsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddHPsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddHPsButton).click(AddHPsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddHPsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddHPsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddHPsButton(String attributeName, String expectedValue){
if(AddHPsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddHPsButton(WebDriver driver, Properties properties){
if (getElement_AddHPsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "AddHPsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddHPsButton(driver, properties)==null) return null;
}
AddHPsButton.isDisplayed();
return AddHPsButton;
}

public WebElement verifyEnabled_AddHPsButton(Properties properties) throws Exception {
try{
AddHPsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddHPsButton.isEnabled()) {
throw new Exception("AddHPsButton is not Enabled");
}
return AddHPsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddHPsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "AddHPsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelProductButton(Properties properties){
CancelProductButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelProductButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelProductButton).click(CancelProductButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelProductButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelProductButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelProductButton(String attributeName, String expectedValue){
if(CancelProductButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelProductButton(WebDriver driver, Properties properties){
if (getElement_CancelProductButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "CancelProductButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelProductButton(driver, properties)==null) return null;
}
CancelProductButton.isDisplayed();
return CancelProductButton;
}

public WebElement verifyEnabled_CancelProductButton(Properties properties) throws Exception {
try{
CancelProductButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelProductButton.isEnabled()) {
throw new Exception("CancelProductButton is not Enabled");
}
return CancelProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelProductButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "CancelProductButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddProductButton(Properties properties){
AddProductButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddProductButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddProductButton).click(AddProductButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddProductButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddProductButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddProductButton(String attributeName, String expectedValue){
if(AddProductButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddProductButton(WebDriver driver, Properties properties){
if (getElement_AddProductButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "AddProductButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddProductButton(driver, properties)==null) return null;
}
AddProductButton.isDisplayed();
return AddProductButton;
}

public WebElement verifyEnabled_AddProductButton(Properties properties) throws Exception {
try{
AddProductButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddProductButton.isEnabled()) {
throw new Exception("AddProductButton is not Enabled");
}
return AddProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddProductButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "AddProductButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductsTableWebElement(Properties properties){
ProductsTableWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProductsTableWebElement(){
return ProductsTableWebElement.getText();
}

public void assertText_ProductsTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ProductsTableWebElement.getText());
}

public boolean verifyText_ProductsTableWebElement(String expectedValue){
if(ProductsTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductsTableWebElement(String attributeName, String expectedValue){
if(ProductsTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductsTableWebElement(WebDriver driver, Properties properties){
if (getElement_ProductsTableWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "ProductsTableWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductsTableWebElement(driver, properties)==null) return null;
}
ProductsTableWebElement.isDisplayed();
return ProductsTableWebElement;
}

public WebElement verifyEnabled_ProductsTableWebElement(Properties properties) throws Exception {
try{
ProductsTableWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductsTableWebElement.isEnabled()) {
throw new Exception("ProductsTableWebElement is not Enabled");
}
return ProductsTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductsTableWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "ProductsTableWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AmendContractButton(Properties properties){
AmendContractButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AmendContractButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AmendContractButton).click(AmendContractButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AmendContractButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AmendContractButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AmendContractButton(String attributeName, String expectedValue){
if(AmendContractButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AmendContractButton(WebDriver driver, Properties properties){
if (getElement_AmendContractButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "AmendContractButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AmendContractButton(driver, properties)==null) return null;
}
AmendContractButton.isDisplayed();
return AmendContractButton;
}

public WebElement verifyEnabled_AmendContractButton(Properties properties) throws Exception {
try{
AmendContractButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AmendContractButton.isEnabled()) {
throw new Exception("AmendContractButton is not Enabled");
}
return AmendContractButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AmendContractButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "AmendContractButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ViewHistoryButton(Properties properties){
ViewHistoryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewHistoryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ViewHistoryButton).click(ViewHistoryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewHistoryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewHistoryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewHistoryButton(String attributeName, String expectedValue){
if(ViewHistoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewHistoryButton(WebDriver driver, Properties properties){
if (getElement_ViewHistoryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "ViewHistoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ViewHistoryButton(driver, properties)==null) return null;
}
ViewHistoryButton.isDisplayed();
return ViewHistoryButton;
}

public WebElement verifyEnabled_ViewHistoryButton(Properties properties) throws Exception {
try{
ViewHistoryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ViewHistoryButton.isEnabled()) {
throw new Exception("ViewHistoryButton is not Enabled");
}
return ViewHistoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ViewHistoryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "ViewHistoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SuspendContractButton(Properties properties){
SuspendContractButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SuspendContractButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SuspendContractButton).click(SuspendContractButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SuspendContractButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SuspendContractButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SuspendContractButton(String attributeName, String expectedValue){
if(SuspendContractButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SuspendContractButton(WebDriver driver, Properties properties){
if (getElement_SuspendContractButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "SuspendContractButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SuspendContractButton(driver, properties)==null) return null;
}
SuspendContractButton.isDisplayed();
return SuspendContractButton;
}

public WebElement verifyEnabled_SuspendContractButton(Properties properties) throws Exception {
try{
SuspendContractButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SuspendContractButton.isEnabled()) {
throw new Exception("SuspendContractButton is not Enabled");
}
return SuspendContractButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SuspendContractButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "SuspendContractButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_LandContractButton(Properties properties){
LandContractButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LandContractButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LandContractButton).click(LandContractButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LandContractButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LandContractButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LandContractButton(String attributeName, String expectedValue){
if(LandContractButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LandContractButton(WebDriver driver, Properties properties){
if (getElement_LandContractButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "LandContractButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LandContractButton(driver, properties)==null) return null;
}
LandContractButton.isDisplayed();
return LandContractButton;
}

public WebElement verifyEnabled_LandContractButton(Properties properties) throws Exception {
try{
LandContractButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LandContractButton.isEnabled()) {
throw new Exception("LandContractButton is not Enabled");
}
return LandContractButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LandContractButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "LandContractButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddAttachmentsButton(Properties properties){
AddAttachmentsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAttachmentsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddAttachmentsButton).click(AddAttachmentsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAttachmentsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddAttachmentsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddAttachmentsButton(String attributeName, String expectedValue){
if(AddAttachmentsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddAttachmentsButton(WebDriver driver, Properties properties){
if (getElement_AddAttachmentsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "AddAttachmentsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddAttachmentsButton(driver, properties)==null) return null;
}
AddAttachmentsButton.isDisplayed();
return AddAttachmentsButton;
}

public WebElement verifyEnabled_AddAttachmentsButton(Properties properties) throws Exception {
try{
AddAttachmentsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddAttachmentsButton.isEnabled()) {
throw new Exception("AddAttachmentsButton is not Enabled");
}
return AddAttachmentsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddAttachmentsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "AddAttachmentsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateCopyButton(Properties properties){
CreateCopyButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateCopyButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateCopyButton).click(CreateCopyButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateCopyButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateCopyButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateCopyButton(String attributeName, String expectedValue){
if(CreateCopyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateCopyButton(WebDriver driver, Properties properties){
if (getElement_CreateCopyButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "CreateCopyButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateCopyButton(driver, properties)==null) return null;
}
CreateCopyButton.isDisplayed();
return CreateCopyButton;
}

public WebElement verifyEnabled_CreateCopyButton(Properties properties) throws Exception {
try{
CreateCopyButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateCopyButton.isEnabled()) {
throw new Exception("CreateCopyButton is not Enabled");
}
return CreateCopyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateCopyButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "CreateCopyButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveContractButton(Properties properties){
SaveContractButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveContractButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveContractButton).click(SaveContractButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveContractButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveContractButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveContractButton(String attributeName, String expectedValue){
if(SaveContractButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveContractButton(WebDriver driver, Properties properties){
if (getElement_SaveContractButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "SaveContractButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveContractButton(driver, properties)==null) return null;
}
SaveContractButton.isDisplayed();
return SaveContractButton;
}

public WebElement verifyEnabled_SaveContractButton(Properties properties) throws Exception {
try{
SaveContractButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveContractButton.isEnabled()) {
throw new Exception("SaveContractButton is not Enabled");
}
return SaveContractButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveContractButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "SaveContractButton");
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
ObjectRepository.updateRepository(INV_ContractDetailsPG.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_ContractDetailsPG.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_ContractDetailsPG [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [SupplierCodeDropDown]";
if (verifyPresent_SupplierCodeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [ContractTypeDropDown]";
if (verifyPresent_ContractTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [StatusLabel]";
if (verifyPresent_StatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [EffectiveFromYTextBox]";
if (verifyPresent_EffectiveFromYTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [EffectiveFromMTextBox]";
if (verifyPresent_EffectiveFromMTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [EffectiveFromDTextBox]";
if (verifyPresent_EffectiveFromDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [EffectiveToYTextBox]";
if (verifyPresent_EffectiveToYTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [EffectiveToMTextBox]";
if (verifyPresent_EffectiveToMTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [EffectiveToDTextBox]";
if (verifyPresent_EffectiveToDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [ProcurementLeadTimeTextBox]";
if (verifyPresent_ProcurementLeadTimeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [ProcurementLeadTimeUOMDropDown]";
if (verifyPresent_ProcurementLeadTimeUOMDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [RemoveFromContractButton]";
if (verifyPresent_RemoveFromContractButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [AddHPsButton]";
if (verifyPresent_AddHPsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [CancelProductButton]";
if (verifyPresent_CancelProductButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [AddProductButton]";
if (verifyPresent_AddProductButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [AmendContractButton]";
if (verifyPresent_AmendContractButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [ViewHistoryButton]";
if (verifyPresent_ViewHistoryButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [SuspendContractButton]";
if (verifyPresent_SuspendContractButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [LandContractButton]";
if (verifyPresent_LandContractButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [AddAttachmentsButton]";
if (verifyPresent_AddAttachmentsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [CreateCopyButton]";
if (verifyPresent_CreateCopyButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [SaveContractButton]";
if (verifyPresent_SaveContractButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractDetailsPG [CancelButton]";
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
