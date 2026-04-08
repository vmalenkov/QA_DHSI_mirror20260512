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

public class DuplicateClient extends  pageObjects.BasePage {

public static final String PAGE = "REACT.DuplicateClient";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_REACTIMM.json";

@SearchWith (inPage = DuplicateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DuplicateClientLabel")
private WebElement DuplicateClientLabel;

@SearchWith (inPage = DuplicateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectRadioButton")
private WebElement SelectRadioButton;

@SearchWith (inPage = DuplicateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientIDLabel")
private WebElement ClientIDLabel;

@SearchWith (inPage = DuplicateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientNameLabel")
private WebElement ClientNameLabel;

@SearchWith (inPage = DuplicateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DOBLabel")
private WebElement DOBLabel;

@SearchWith (inPage = DuplicateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenderLabel")
private WebElement GenderLabel;

@SearchWith (inPage = DuplicateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HCNLabel")
private WebElement HCNLabel;

@SearchWith (inPage = DuplicateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdditionalIDLabel")
private WebElement AdditionalIDLabel;

@SearchWith (inPage = DuplicateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

@SearchWith (inPage = DuplicateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConfirmButton")
private WebElement ConfirmButton;

@SearchWith (inPage = DuplicateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContinueWithSelectedClientButton")
private WebElement ContinueWithSelectedClientButton;

@SearchWith (inPage = DuplicateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CloseButton")
private WebElement CloseButton;

public void click_DuplicateClientLabel(Properties properties){
DuplicateClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DuplicateClientLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DuplicateClientLabel).click(DuplicateClientLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DuplicateClientLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DuplicateClientLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DuplicateClientLabel(){
return DuplicateClientLabel.getText();
}

public void assertText_DuplicateClientLabel(String expectedValue){
Assert.assertEquals(expectedValue, DuplicateClientLabel.getText());
}

public boolean verifyText_DuplicateClientLabel(String expectedValue){
if(DuplicateClientLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DuplicateClientLabel(String attributeName, String expectedValue){
if(DuplicateClientLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DuplicateClientLabel(WebDriver driver, Properties properties){
if (getElement_DuplicateClientLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(DuplicateClient.PAGE, "DuplicateClientLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DuplicateClientLabel(driver, properties)==null) return null;
}
DuplicateClientLabel.isDisplayed();
return DuplicateClientLabel;
}

public WebElement verifyEnabled_DuplicateClientLabel(Properties properties) throws Exception {
try{
DuplicateClientLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DuplicateClientLabel.isEnabled()) {
throw new Exception("DuplicateClientLabel is not Enabled");
}
return DuplicateClientLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DuplicateClientLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, DuplicateClient.PAGE, "DuplicateClientLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DuplicateClientLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DuplicateClientLabel).perform();
DuplicateClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectRadioButton(String attributeName, String expectedValue){
if(SelectRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectRadioButton(WebDriver driver, Properties properties){
if (getElement_SelectRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(DuplicateClient.PAGE, "SelectRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectRadioButton(driver, properties)==null) return null;
}
SelectRadioButton.isDisplayed();
return SelectRadioButton;
}

public WebElement verifyEnabled_SelectRadioButton(Properties properties) throws Exception {
try{
SelectRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectRadioButton.isEnabled()) {
throw new Exception("SelectRadioButton is not Enabled");
}
return SelectRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, DuplicateClient.PAGE, "SelectRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectRadioButton(Properties properties){
if(!SelectRadioButton.isSelected()){
SelectRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectRadioButton(){
return SelectRadioButton.isSelected();
}

public void click_ClientIDLabel(Properties properties){
ClientIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientIDLabel).click(ClientIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientIDLabel(){
return ClientIDLabel.getText();
}

public void assertText_ClientIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientIDLabel.getText());
}

public boolean verifyText_ClientIDLabel(String expectedValue){
if(ClientIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientIDLabel(String attributeName, String expectedValue){
if(ClientIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientIDLabel(WebDriver driver, Properties properties){
if (getElement_ClientIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(DuplicateClient.PAGE, "ClientIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientIDLabel(driver, properties)==null) return null;
}
ClientIDLabel.isDisplayed();
return ClientIDLabel;
}

public WebElement verifyEnabled_ClientIDLabel(Properties properties) throws Exception {
try{
ClientIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientIDLabel.isEnabled()) {
throw new Exception("ClientIDLabel is not Enabled");
}
return ClientIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, DuplicateClient.PAGE, "ClientIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientIDLabel).perform();
ClientIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientNameLabel(Properties properties){
ClientNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientNameLabel).click(ClientNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientNameLabel(){
return ClientNameLabel.getText();
}

public void assertText_ClientNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientNameLabel.getText());
}

public boolean verifyText_ClientNameLabel(String expectedValue){
if(ClientNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientNameLabel(String attributeName, String expectedValue){
if(ClientNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientNameLabel(WebDriver driver, Properties properties){
if (getElement_ClientNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(DuplicateClient.PAGE, "ClientNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientNameLabel(driver, properties)==null) return null;
}
ClientNameLabel.isDisplayed();
return ClientNameLabel;
}

public WebElement verifyEnabled_ClientNameLabel(Properties properties) throws Exception {
try{
ClientNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientNameLabel.isEnabled()) {
throw new Exception("ClientNameLabel is not Enabled");
}
return ClientNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, DuplicateClient.PAGE, "ClientNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientNameLabel).perform();
ClientNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBLabel(Properties properties){
DOBLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DOBLabel).click(DOBLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DOBLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DOBLabel(){
return DOBLabel.getText();
}

public void assertText_DOBLabel(String expectedValue){
Assert.assertEquals(expectedValue, DOBLabel.getText());
}

public boolean verifyText_DOBLabel(String expectedValue){
if(DOBLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DOBLabel(String attributeName, String expectedValue){
if(DOBLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DOBLabel(WebDriver driver, Properties properties){
if (getElement_DOBLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(DuplicateClient.PAGE, "DOBLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DOBLabel(driver, properties)==null) return null;
}
DOBLabel.isDisplayed();
return DOBLabel;
}

public WebElement verifyEnabled_DOBLabel(Properties properties) throws Exception {
try{
DOBLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DOBLabel.isEnabled()) {
throw new Exception("DOBLabel is not Enabled");
}
return DOBLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DOBLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, DuplicateClient.PAGE, "DOBLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DOBLabel).perform();
DOBLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderLabel(Properties properties){
GenderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenderLabel).click(GenderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_GenderLabel(){
return GenderLabel.getText();
}

public void assertText_GenderLabel(String expectedValue){
Assert.assertEquals(expectedValue, GenderLabel.getText());
}

public boolean verifyText_GenderLabel(String expectedValue){
if(GenderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GenderLabel(String attributeName, String expectedValue){
if(GenderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenderLabel(WebDriver driver, Properties properties){
if (getElement_GenderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(DuplicateClient.PAGE, "GenderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenderLabel(driver, properties)==null) return null;
}
GenderLabel.isDisplayed();
return GenderLabel;
}

public WebElement verifyEnabled_GenderLabel(Properties properties) throws Exception {
try{
GenderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenderLabel.isEnabled()) {
throw new Exception("GenderLabel is not Enabled");
}
return GenderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, DuplicateClient.PAGE, "GenderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GenderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenderLabel).perform();
GenderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HCNLabel(Properties properties){
HCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HCNLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HCNLabel).click(HCNLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HCNLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HCNLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HCNLabel(){
return HCNLabel.getText();
}

public void assertText_HCNLabel(String expectedValue){
Assert.assertEquals(expectedValue, HCNLabel.getText());
}

public boolean verifyText_HCNLabel(String expectedValue){
if(HCNLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HCNLabel(String attributeName, String expectedValue){
if(HCNLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HCNLabel(WebDriver driver, Properties properties){
if (getElement_HCNLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(DuplicateClient.PAGE, "HCNLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HCNLabel(driver, properties)==null) return null;
}
HCNLabel.isDisplayed();
return HCNLabel;
}

public WebElement verifyEnabled_HCNLabel(Properties properties) throws Exception {
try{
HCNLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HCNLabel.isEnabled()) {
throw new Exception("HCNLabel is not Enabled");
}
return HCNLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HCNLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, DuplicateClient.PAGE, "HCNLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HCNLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HCNLabel).perform();
HCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdditionalIDLabel(Properties properties){
AdditionalIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdditionalIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdditionalIDLabel).click(AdditionalIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdditionalIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AdditionalIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdditionalIDLabel(){
return AdditionalIDLabel.getText();
}

public void assertText_AdditionalIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, AdditionalIDLabel.getText());
}

public boolean verifyText_AdditionalIDLabel(String expectedValue){
if(AdditionalIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdditionalIDLabel(String attributeName, String expectedValue){
if(AdditionalIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdditionalIDLabel(WebDriver driver, Properties properties){
if (getElement_AdditionalIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(DuplicateClient.PAGE, "AdditionalIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdditionalIDLabel(driver, properties)==null) return null;
}
AdditionalIDLabel.isDisplayed();
return AdditionalIDLabel;
}

public WebElement verifyEnabled_AdditionalIDLabel(Properties properties) throws Exception {
try{
AdditionalIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdditionalIDLabel.isEnabled()) {
throw new Exception("AdditionalIDLabel is not Enabled");
}
return AdditionalIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdditionalIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, DuplicateClient.PAGE, "AdditionalIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdditionalIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdditionalIDLabel).perform();
AdditionalIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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
ObjectRepository.updateRepository(DuplicateClient.PAGE, "CancelButton");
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
return waitForObject(driver, properties, DuplicateClient.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ConfirmButton(Properties properties){
ConfirmButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmButton).click(ConfirmButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConfirmButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ConfirmButton(String attributeName, String expectedValue){
if(ConfirmButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConfirmButton(WebDriver driver, Properties properties){
if (getElement_ConfirmButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(DuplicateClient.PAGE, "ConfirmButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ConfirmButton(driver, properties)==null) return null;
}
ConfirmButton.isDisplayed();
return ConfirmButton;
}

public WebElement verifyEnabled_ConfirmButton(Properties properties) throws Exception {
try{
ConfirmButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ConfirmButton.isEnabled()) {
throw new Exception("ConfirmButton is not Enabled");
}
return ConfirmButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConfirmButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, DuplicateClient.PAGE, "ConfirmButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ContinueWithSelectedClientButton(Properties properties){
ContinueWithSelectedClientButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueWithSelectedClientButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContinueWithSelectedClientButton).click(ContinueWithSelectedClientButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueWithSelectedClientButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContinueWithSelectedClientButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ContinueWithSelectedClientButton(String attributeName, String expectedValue){
if(ContinueWithSelectedClientButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContinueWithSelectedClientButton(WebDriver driver, Properties properties){
if (getElement_ContinueWithSelectedClientButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(DuplicateClient.PAGE, "ContinueWithSelectedClientButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContinueWithSelectedClientButton(driver, properties)==null) return null;
}
ContinueWithSelectedClientButton.isDisplayed();
return ContinueWithSelectedClientButton;
}

public WebElement verifyEnabled_ContinueWithSelectedClientButton(Properties properties) throws Exception {
try{
ContinueWithSelectedClientButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContinueWithSelectedClientButton.isEnabled()) {
throw new Exception("ContinueWithSelectedClientButton is not Enabled");
}
return ContinueWithSelectedClientButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContinueWithSelectedClientButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, DuplicateClient.PAGE, "ContinueWithSelectedClientButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CloseButton(Properties properties){
CloseButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CloseButton).click(CloseButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CloseButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CloseButton(String attributeName, String expectedValue){
if(CloseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CloseButton(WebDriver driver, Properties properties){
if (getElement_CloseButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(DuplicateClient.PAGE, "CloseButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CloseButton(driver, properties)==null) return null;
}
CloseButton.isDisplayed();
return CloseButton;
}

public WebElement verifyEnabled_CloseButton(Properties properties) throws Exception {
try{
CloseButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CloseButton.isEnabled()) {
throw new Exception("CloseButton is not Enabled");
}
return CloseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CloseButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, DuplicateClient.PAGE, "CloseButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "DuplicateClient [DuplicateClientLabel]";
if (verifyPresent_DuplicateClientLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "DuplicateClient [SelectRadioButton]";
if (verifyPresent_SelectRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "DuplicateClient [ClientIDLabel]";
if (verifyPresent_ClientIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "DuplicateClient [ClientNameLabel]";
if (verifyPresent_ClientNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "DuplicateClient [DOBLabel]";
if (verifyPresent_DOBLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "DuplicateClient [GenderLabel]";
if (verifyPresent_GenderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "DuplicateClient [HCNLabel]";
if (verifyPresent_HCNLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "DuplicateClient [AdditionalIDLabel]";
if (verifyPresent_AdditionalIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "DuplicateClient [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "DuplicateClient [ConfirmButton]";
if (verifyPresent_ConfirmButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "DuplicateClient [ContinueWithSelectedClientButton]";
if (verifyPresent_ContinueWithSelectedClientButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "DuplicateClient [CloseButton]";
if (verifyPresent_CloseButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
