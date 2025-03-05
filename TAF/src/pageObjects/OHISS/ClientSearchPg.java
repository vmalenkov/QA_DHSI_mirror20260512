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

public class ClientSearchPg extends  pageObjects.BasePage {

public static final String PAGE = "OHISS.ClientSearchPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_OHISS.json";

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientSearchTypeHSORadioButton")
private WebElement ClientSearchTypeHSORadioButton;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientSearchTypeOSDCPRadioButton")
private WebElement ClientSearchTypeOSDCPRadioButton;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientSearchTypeLastNameTextBox")
private WebElement ClientSearchTypeLastNameTextBox;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientSearchTypeOSDCPIDTextBox")
private WebElement ClientSearchTypeOSDCPIDTextBox;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientSearchTypeFirstNameTextBox")
private WebElement ClientSearchTypeFirstNameTextBox;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientSearchTypeDateOfBirthTextBox")
private WebElement ClientSearchTypeDateOfBirthTextBox;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientSearchTypeResultSummaryRadioButton")
private WebElement ClientSearchTypeResultSummaryRadioButton;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientSearchTypeResultDetailsRadioButton")
private WebElement ClientSearchTypeResultDetailsRadioButton;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetButton")
private WebElement ResetButton;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GoBackButton")
private WebElement GoBackButton;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningRecipientMatchNameLabel")
private WebElement ScreeningRecipientMatchNameLabel;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningRecipientMatchOHCNLabel")
private WebElement ScreeningRecipientMatchOHCNLabel;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningRecipientMatchDOBLabel")
private WebElement ScreeningRecipientMatchDOBLabel;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningRecipientMatchSexLabel")
private WebElement ScreeningRecipientMatchSexLabel;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningRecipientMatchGuardianNameLabel")
private WebElement ScreeningRecipientMatchGuardianNameLabel;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningRecipientMatchAddressLabel")
private WebElement ScreeningRecipientMatchAddressLabel;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningRecipientMatchHomePhoneLabel")
private WebElement ScreeningRecipientMatchHomePhoneLabel;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningRecipientMatchWorkPhoneLabel")
private WebElement ScreeningRecipientMatchWorkPhoneLabel;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NoClientMatchButton")
private WebElement NoClientMatchButton;

@SearchWith (inPage = ClientSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NoClientFoundLabel")
private WebElement NoClientFoundLabel;

public boolean verifyAttribute_ClientSearchTypeHSORadioButton(String attributeName, String expectedValue){
if(ClientSearchTypeHSORadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSearchTypeHSORadioButton(WebDriver driver, Properties properties){
if (getElement_ClientSearchTypeHSORadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "ClientSearchTypeHSORadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientSearchTypeHSORadioButton(driver, properties)==null) return null;
}
ClientSearchTypeHSORadioButton.isDisplayed();
return ClientSearchTypeHSORadioButton;
}

public WebElement verifyEnabled_ClientSearchTypeHSORadioButton(Properties properties) throws Exception {
try{
ClientSearchTypeHSORadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientSearchTypeHSORadioButton.isEnabled()) {
throw new Exception("ClientSearchTypeHSORadioButton is not Enabled");
}
return ClientSearchTypeHSORadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSearchTypeHSORadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearchPg.PAGE, "ClientSearchTypeHSORadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ClientSearchTypeHSORadioButton(Properties properties){
if(!ClientSearchTypeHSORadioButton.isSelected()){
ClientSearchTypeHSORadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ClientSearchTypeHSORadioButton(){
return ClientSearchTypeHSORadioButton.isSelected();
}

public boolean verifyAttribute_ClientSearchTypeOSDCPRadioButton(String attributeName, String expectedValue){
if(ClientSearchTypeOSDCPRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSearchTypeOSDCPRadioButton(WebDriver driver, Properties properties){
if (getElement_ClientSearchTypeOSDCPRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "ClientSearchTypeOSDCPRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientSearchTypeOSDCPRadioButton(driver, properties)==null) return null;
}
ClientSearchTypeOSDCPRadioButton.isDisplayed();
return ClientSearchTypeOSDCPRadioButton;
}

public WebElement verifyEnabled_ClientSearchTypeOSDCPRadioButton(Properties properties) throws Exception {
try{
ClientSearchTypeOSDCPRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientSearchTypeOSDCPRadioButton.isEnabled()) {
throw new Exception("ClientSearchTypeOSDCPRadioButton is not Enabled");
}
return ClientSearchTypeOSDCPRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSearchTypeOSDCPRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearchPg.PAGE, "ClientSearchTypeOSDCPRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ClientSearchTypeOSDCPRadioButton(Properties properties){
if(!ClientSearchTypeOSDCPRadioButton.isSelected()){
ClientSearchTypeOSDCPRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ClientSearchTypeOSDCPRadioButton(){
return ClientSearchTypeOSDCPRadioButton.isSelected();
}

public void fill_ClientSearchTypeLastNameTextBox(String expectedValue, long millis) throws Exception {
ClientSearchTypeLastNameTextBox.clear();
if(expectedValue.trim().length()>0){
ClientSearchTypeLastNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClientSearchTypeLastNameTextBox(Properties properties){
ClientSearchTypeLastNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSearchTypeLastNameTextBox(Properties properties){
ClientSearchTypeLastNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientSearchTypeLastNameTextBox(){
return ClientSearchTypeLastNameTextBox.getAttribute("value");
}

public void assertText_ClientSearchTypeLastNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ClientSearchTypeLastNameTextBox.getText());
}

public boolean verifyText_ClientSearchTypeLastNameTextBox(String expectedValue){
if(ClientSearchTypeLastNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientSearchTypeLastNameTextBox(String attributeName, String expectedValue){
if(ClientSearchTypeLastNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSearchTypeLastNameTextBox(WebDriver driver, Properties properties){
if (getElement_ClientSearchTypeLastNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "ClientSearchTypeLastNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientSearchTypeLastNameTextBox(driver, properties)==null) return null;
}
ClientSearchTypeLastNameTextBox.isDisplayed();
return ClientSearchTypeLastNameTextBox;
}

public WebElement verifyEnabled_ClientSearchTypeLastNameTextBox(Properties properties) throws Exception {
try{
ClientSearchTypeLastNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientSearchTypeLastNameTextBox.isEnabled()) {
throw new Exception("ClientSearchTypeLastNameTextBox is not Enabled");
}
return ClientSearchTypeLastNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSearchTypeLastNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearchPg.PAGE, "ClientSearchTypeLastNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientSearchTypeLastNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSearchTypeLastNameTextBox).perform();
ClientSearchTypeLastNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ClientSearchTypeOSDCPIDTextBox(String expectedValue, long millis) throws Exception {
ClientSearchTypeOSDCPIDTextBox.clear();
if(expectedValue.trim().length()>0){
ClientSearchTypeOSDCPIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClientSearchTypeOSDCPIDTextBox(Properties properties){
ClientSearchTypeOSDCPIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSearchTypeOSDCPIDTextBox(Properties properties){
ClientSearchTypeOSDCPIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientSearchTypeOSDCPIDTextBox(){
return ClientSearchTypeOSDCPIDTextBox.getAttribute("value");
}

public void assertText_ClientSearchTypeOSDCPIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ClientSearchTypeOSDCPIDTextBox.getText());
}

public boolean verifyText_ClientSearchTypeOSDCPIDTextBox(String expectedValue){
if(ClientSearchTypeOSDCPIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientSearchTypeOSDCPIDTextBox(String attributeName, String expectedValue){
if(ClientSearchTypeOSDCPIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSearchTypeOSDCPIDTextBox(WebDriver driver, Properties properties){
if (getElement_ClientSearchTypeOSDCPIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "ClientSearchTypeOSDCPIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientSearchTypeOSDCPIDTextBox(driver, properties)==null) return null;
}
ClientSearchTypeOSDCPIDTextBox.isDisplayed();
return ClientSearchTypeOSDCPIDTextBox;
}

public WebElement verifyEnabled_ClientSearchTypeOSDCPIDTextBox(Properties properties) throws Exception {
try{
ClientSearchTypeOSDCPIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientSearchTypeOSDCPIDTextBox.isEnabled()) {
throw new Exception("ClientSearchTypeOSDCPIDTextBox is not Enabled");
}
return ClientSearchTypeOSDCPIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSearchTypeOSDCPIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearchPg.PAGE, "ClientSearchTypeOSDCPIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientSearchTypeOSDCPIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSearchTypeOSDCPIDTextBox).perform();
ClientSearchTypeOSDCPIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ClientSearchTypeFirstNameTextBox(String expectedValue, long millis) throws Exception {
ClientSearchTypeFirstNameTextBox.clear();
if(expectedValue.trim().length()>0){
ClientSearchTypeFirstNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClientSearchTypeFirstNameTextBox(Properties properties){
ClientSearchTypeFirstNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSearchTypeFirstNameTextBox(Properties properties){
ClientSearchTypeFirstNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientSearchTypeFirstNameTextBox(){
return ClientSearchTypeFirstNameTextBox.getAttribute("value");
}

public void assertText_ClientSearchTypeFirstNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ClientSearchTypeFirstNameTextBox.getText());
}

public boolean verifyText_ClientSearchTypeFirstNameTextBox(String expectedValue){
if(ClientSearchTypeFirstNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientSearchTypeFirstNameTextBox(String attributeName, String expectedValue){
if(ClientSearchTypeFirstNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSearchTypeFirstNameTextBox(WebDriver driver, Properties properties){
if (getElement_ClientSearchTypeFirstNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "ClientSearchTypeFirstNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientSearchTypeFirstNameTextBox(driver, properties)==null) return null;
}
ClientSearchTypeFirstNameTextBox.isDisplayed();
return ClientSearchTypeFirstNameTextBox;
}

public WebElement verifyEnabled_ClientSearchTypeFirstNameTextBox(Properties properties) throws Exception {
try{
ClientSearchTypeFirstNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientSearchTypeFirstNameTextBox.isEnabled()) {
throw new Exception("ClientSearchTypeFirstNameTextBox is not Enabled");
}
return ClientSearchTypeFirstNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSearchTypeFirstNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearchPg.PAGE, "ClientSearchTypeFirstNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientSearchTypeFirstNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSearchTypeFirstNameTextBox).perform();
ClientSearchTypeFirstNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ClientSearchTypeDateOfBirthTextBox(String expectedValue, long millis) throws Exception {
ClientSearchTypeDateOfBirthTextBox.clear();
if(expectedValue.trim().length()>0){
ClientSearchTypeDateOfBirthTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClientSearchTypeDateOfBirthTextBox(Properties properties){
ClientSearchTypeDateOfBirthTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSearchTypeDateOfBirthTextBox(Properties properties){
ClientSearchTypeDateOfBirthTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientSearchTypeDateOfBirthTextBox(){
return ClientSearchTypeDateOfBirthTextBox.getAttribute("value");
}

public void assertText_ClientSearchTypeDateOfBirthTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ClientSearchTypeDateOfBirthTextBox.getText());
}

public boolean verifyText_ClientSearchTypeDateOfBirthTextBox(String expectedValue){
if(ClientSearchTypeDateOfBirthTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientSearchTypeDateOfBirthTextBox(String attributeName, String expectedValue){
if(ClientSearchTypeDateOfBirthTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSearchTypeDateOfBirthTextBox(WebDriver driver, Properties properties){
if (getElement_ClientSearchTypeDateOfBirthTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "ClientSearchTypeDateOfBirthTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientSearchTypeDateOfBirthTextBox(driver, properties)==null) return null;
}
ClientSearchTypeDateOfBirthTextBox.isDisplayed();
return ClientSearchTypeDateOfBirthTextBox;
}

public WebElement verifyEnabled_ClientSearchTypeDateOfBirthTextBox(Properties properties) throws Exception {
try{
ClientSearchTypeDateOfBirthTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientSearchTypeDateOfBirthTextBox.isEnabled()) {
throw new Exception("ClientSearchTypeDateOfBirthTextBox is not Enabled");
}
return ClientSearchTypeDateOfBirthTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSearchTypeDateOfBirthTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearchPg.PAGE, "ClientSearchTypeDateOfBirthTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientSearchTypeDateOfBirthTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSearchTypeDateOfBirthTextBox).perform();
ClientSearchTypeDateOfBirthTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClientSearchTypeResultSummaryRadioButton(String attributeName, String expectedValue){
if(ClientSearchTypeResultSummaryRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSearchTypeResultSummaryRadioButton(WebDriver driver, Properties properties){
if (getElement_ClientSearchTypeResultSummaryRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "ClientSearchTypeResultSummaryRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientSearchTypeResultSummaryRadioButton(driver, properties)==null) return null;
}
ClientSearchTypeResultSummaryRadioButton.isDisplayed();
return ClientSearchTypeResultSummaryRadioButton;
}

public WebElement verifyEnabled_ClientSearchTypeResultSummaryRadioButton(Properties properties) throws Exception {
try{
ClientSearchTypeResultSummaryRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientSearchTypeResultSummaryRadioButton.isEnabled()) {
throw new Exception("ClientSearchTypeResultSummaryRadioButton is not Enabled");
}
return ClientSearchTypeResultSummaryRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSearchTypeResultSummaryRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearchPg.PAGE, "ClientSearchTypeResultSummaryRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ClientSearchTypeResultSummaryRadioButton(Properties properties){
if(!ClientSearchTypeResultSummaryRadioButton.isSelected()){
ClientSearchTypeResultSummaryRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ClientSearchTypeResultSummaryRadioButton(){
return ClientSearchTypeResultSummaryRadioButton.isSelected();
}

public boolean verifyAttribute_ClientSearchTypeResultDetailsRadioButton(String attributeName, String expectedValue){
if(ClientSearchTypeResultDetailsRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSearchTypeResultDetailsRadioButton(WebDriver driver, Properties properties){
if (getElement_ClientSearchTypeResultDetailsRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "ClientSearchTypeResultDetailsRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientSearchTypeResultDetailsRadioButton(driver, properties)==null) return null;
}
ClientSearchTypeResultDetailsRadioButton.isDisplayed();
return ClientSearchTypeResultDetailsRadioButton;
}

public WebElement verifyEnabled_ClientSearchTypeResultDetailsRadioButton(Properties properties) throws Exception {
try{
ClientSearchTypeResultDetailsRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientSearchTypeResultDetailsRadioButton.isEnabled()) {
throw new Exception("ClientSearchTypeResultDetailsRadioButton is not Enabled");
}
return ClientSearchTypeResultDetailsRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSearchTypeResultDetailsRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearchPg.PAGE, "ClientSearchTypeResultDetailsRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ClientSearchTypeResultDetailsRadioButton(Properties properties){
if(!ClientSearchTypeResultDetailsRadioButton.isSelected()){
ClientSearchTypeResultDetailsRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ClientSearchTypeResultDetailsRadioButton(){
return ClientSearchTypeResultDetailsRadioButton.isSelected();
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
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "SearchButton");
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
return waitForObject(driver, properties, ClientSearchPg.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ResetButton(Properties properties){
ResetButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ResetButton).click(ResetButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetButton(String attributeName, String expectedValue){
if(ResetButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetButton(WebDriver driver, Properties properties){
if (getElement_ResetButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "ResetButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ResetButton(driver, properties)==null) return null;
}
ResetButton.isDisplayed();
return ResetButton;
}

public WebElement verifyEnabled_ResetButton(Properties properties) throws Exception {
try{
ResetButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ResetButton.isEnabled()) {
throw new Exception("ResetButton is not Enabled");
}
return ResetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearchPg.PAGE, "ResetButton");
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
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "GoBackButton");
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
return waitForObject(driver, properties, ClientSearchPg.PAGE, "GoBackButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ScreeningRecipientMatchNameLabel(Properties properties){
ScreeningRecipientMatchNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningRecipientMatchNameLabel).click(ScreeningRecipientMatchNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScreeningRecipientMatchNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ScreeningRecipientMatchNameLabel(){
return ScreeningRecipientMatchNameLabel.getText();
}

public void assertText_ScreeningRecipientMatchNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, ScreeningRecipientMatchNameLabel.getText());
}

public boolean verifyText_ScreeningRecipientMatchNameLabel(String expectedValue){
if(ScreeningRecipientMatchNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ScreeningRecipientMatchNameLabel(String attributeName, String expectedValue){
if(ScreeningRecipientMatchNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreeningRecipientMatchNameLabel(WebDriver driver, Properties properties){
if (getElement_ScreeningRecipientMatchNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "ScreeningRecipientMatchNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScreeningRecipientMatchNameLabel(driver, properties)==null) return null;
}
ScreeningRecipientMatchNameLabel.isDisplayed();
return ScreeningRecipientMatchNameLabel;
}

public WebElement verifyEnabled_ScreeningRecipientMatchNameLabel(Properties properties) throws Exception {
try{
ScreeningRecipientMatchNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScreeningRecipientMatchNameLabel.isEnabled()) {
throw new Exception("ScreeningRecipientMatchNameLabel is not Enabled");
}
return ScreeningRecipientMatchNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreeningRecipientMatchNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearchPg.PAGE, "ScreeningRecipientMatchNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ScreeningRecipientMatchNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningRecipientMatchNameLabel).perform();
ScreeningRecipientMatchNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchOHCNLabel(Properties properties){
ScreeningRecipientMatchOHCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchOHCNLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningRecipientMatchOHCNLabel).click(ScreeningRecipientMatchOHCNLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchOHCNLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScreeningRecipientMatchOHCNLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ScreeningRecipientMatchOHCNLabel(){
return ScreeningRecipientMatchOHCNLabel.getText();
}

public void assertText_ScreeningRecipientMatchOHCNLabel(String expectedValue){
Assert.assertEquals(expectedValue, ScreeningRecipientMatchOHCNLabel.getText());
}

public boolean verifyText_ScreeningRecipientMatchOHCNLabel(String expectedValue){
if(ScreeningRecipientMatchOHCNLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ScreeningRecipientMatchOHCNLabel(String attributeName, String expectedValue){
if(ScreeningRecipientMatchOHCNLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreeningRecipientMatchOHCNLabel(WebDriver driver, Properties properties){
if (getElement_ScreeningRecipientMatchOHCNLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "ScreeningRecipientMatchOHCNLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScreeningRecipientMatchOHCNLabel(driver, properties)==null) return null;
}
ScreeningRecipientMatchOHCNLabel.isDisplayed();
return ScreeningRecipientMatchOHCNLabel;
}

public WebElement verifyEnabled_ScreeningRecipientMatchOHCNLabel(Properties properties) throws Exception {
try{
ScreeningRecipientMatchOHCNLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScreeningRecipientMatchOHCNLabel.isEnabled()) {
throw new Exception("ScreeningRecipientMatchOHCNLabel is not Enabled");
}
return ScreeningRecipientMatchOHCNLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreeningRecipientMatchOHCNLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearchPg.PAGE, "ScreeningRecipientMatchOHCNLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ScreeningRecipientMatchOHCNLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningRecipientMatchOHCNLabel).perform();
ScreeningRecipientMatchOHCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchDOBLabel(Properties properties){
ScreeningRecipientMatchDOBLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchDOBLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningRecipientMatchDOBLabel).click(ScreeningRecipientMatchDOBLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchDOBLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScreeningRecipientMatchDOBLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ScreeningRecipientMatchDOBLabel(){
return ScreeningRecipientMatchDOBLabel.getText();
}

public void assertText_ScreeningRecipientMatchDOBLabel(String expectedValue){
Assert.assertEquals(expectedValue, ScreeningRecipientMatchDOBLabel.getText());
}

public boolean verifyText_ScreeningRecipientMatchDOBLabel(String expectedValue){
if(ScreeningRecipientMatchDOBLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ScreeningRecipientMatchDOBLabel(String attributeName, String expectedValue){
if(ScreeningRecipientMatchDOBLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreeningRecipientMatchDOBLabel(WebDriver driver, Properties properties){
if (getElement_ScreeningRecipientMatchDOBLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "ScreeningRecipientMatchDOBLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScreeningRecipientMatchDOBLabel(driver, properties)==null) return null;
}
ScreeningRecipientMatchDOBLabel.isDisplayed();
return ScreeningRecipientMatchDOBLabel;
}

public WebElement verifyEnabled_ScreeningRecipientMatchDOBLabel(Properties properties) throws Exception {
try{
ScreeningRecipientMatchDOBLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScreeningRecipientMatchDOBLabel.isEnabled()) {
throw new Exception("ScreeningRecipientMatchDOBLabel is not Enabled");
}
return ScreeningRecipientMatchDOBLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreeningRecipientMatchDOBLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearchPg.PAGE, "ScreeningRecipientMatchDOBLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ScreeningRecipientMatchDOBLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningRecipientMatchDOBLabel).perform();
ScreeningRecipientMatchDOBLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchSexLabel(Properties properties){
ScreeningRecipientMatchSexLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchSexLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningRecipientMatchSexLabel).click(ScreeningRecipientMatchSexLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchSexLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScreeningRecipientMatchSexLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ScreeningRecipientMatchSexLabel(){
return ScreeningRecipientMatchSexLabel.getText();
}

public void assertText_ScreeningRecipientMatchSexLabel(String expectedValue){
Assert.assertEquals(expectedValue, ScreeningRecipientMatchSexLabel.getText());
}

public boolean verifyText_ScreeningRecipientMatchSexLabel(String expectedValue){
if(ScreeningRecipientMatchSexLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ScreeningRecipientMatchSexLabel(String attributeName, String expectedValue){
if(ScreeningRecipientMatchSexLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreeningRecipientMatchSexLabel(WebDriver driver, Properties properties){
if (getElement_ScreeningRecipientMatchSexLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "ScreeningRecipientMatchSexLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScreeningRecipientMatchSexLabel(driver, properties)==null) return null;
}
ScreeningRecipientMatchSexLabel.isDisplayed();
return ScreeningRecipientMatchSexLabel;
}

public WebElement verifyEnabled_ScreeningRecipientMatchSexLabel(Properties properties) throws Exception {
try{
ScreeningRecipientMatchSexLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScreeningRecipientMatchSexLabel.isEnabled()) {
throw new Exception("ScreeningRecipientMatchSexLabel is not Enabled");
}
return ScreeningRecipientMatchSexLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreeningRecipientMatchSexLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearchPg.PAGE, "ScreeningRecipientMatchSexLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ScreeningRecipientMatchSexLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningRecipientMatchSexLabel).perform();
ScreeningRecipientMatchSexLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchGuardianNameLabel(Properties properties){
ScreeningRecipientMatchGuardianNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchGuardianNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningRecipientMatchGuardianNameLabel).click(ScreeningRecipientMatchGuardianNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchGuardianNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScreeningRecipientMatchGuardianNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ScreeningRecipientMatchGuardianNameLabel(){
return ScreeningRecipientMatchGuardianNameLabel.getText();
}

public void assertText_ScreeningRecipientMatchGuardianNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, ScreeningRecipientMatchGuardianNameLabel.getText());
}

public boolean verifyText_ScreeningRecipientMatchGuardianNameLabel(String expectedValue){
if(ScreeningRecipientMatchGuardianNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ScreeningRecipientMatchGuardianNameLabel(String attributeName, String expectedValue){
if(ScreeningRecipientMatchGuardianNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreeningRecipientMatchGuardianNameLabel(WebDriver driver, Properties properties){
if (getElement_ScreeningRecipientMatchGuardianNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "ScreeningRecipientMatchGuardianNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScreeningRecipientMatchGuardianNameLabel(driver, properties)==null) return null;
}
ScreeningRecipientMatchGuardianNameLabel.isDisplayed();
return ScreeningRecipientMatchGuardianNameLabel;
}

public WebElement verifyEnabled_ScreeningRecipientMatchGuardianNameLabel(Properties properties) throws Exception {
try{
ScreeningRecipientMatchGuardianNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScreeningRecipientMatchGuardianNameLabel.isEnabled()) {
throw new Exception("ScreeningRecipientMatchGuardianNameLabel is not Enabled");
}
return ScreeningRecipientMatchGuardianNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreeningRecipientMatchGuardianNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearchPg.PAGE, "ScreeningRecipientMatchGuardianNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ScreeningRecipientMatchGuardianNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningRecipientMatchGuardianNameLabel).perform();
ScreeningRecipientMatchGuardianNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchAddressLabel(Properties properties){
ScreeningRecipientMatchAddressLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchAddressLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningRecipientMatchAddressLabel).click(ScreeningRecipientMatchAddressLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchAddressLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScreeningRecipientMatchAddressLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ScreeningRecipientMatchAddressLabel(){
return ScreeningRecipientMatchAddressLabel.getText();
}

public void assertText_ScreeningRecipientMatchAddressLabel(String expectedValue){
Assert.assertEquals(expectedValue, ScreeningRecipientMatchAddressLabel.getText());
}

public boolean verifyText_ScreeningRecipientMatchAddressLabel(String expectedValue){
if(ScreeningRecipientMatchAddressLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ScreeningRecipientMatchAddressLabel(String attributeName, String expectedValue){
if(ScreeningRecipientMatchAddressLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreeningRecipientMatchAddressLabel(WebDriver driver, Properties properties){
if (getElement_ScreeningRecipientMatchAddressLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "ScreeningRecipientMatchAddressLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScreeningRecipientMatchAddressLabel(driver, properties)==null) return null;
}
ScreeningRecipientMatchAddressLabel.isDisplayed();
return ScreeningRecipientMatchAddressLabel;
}

public WebElement verifyEnabled_ScreeningRecipientMatchAddressLabel(Properties properties) throws Exception {
try{
ScreeningRecipientMatchAddressLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScreeningRecipientMatchAddressLabel.isEnabled()) {
throw new Exception("ScreeningRecipientMatchAddressLabel is not Enabled");
}
return ScreeningRecipientMatchAddressLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreeningRecipientMatchAddressLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearchPg.PAGE, "ScreeningRecipientMatchAddressLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ScreeningRecipientMatchAddressLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningRecipientMatchAddressLabel).perform();
ScreeningRecipientMatchAddressLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchHomePhoneLabel(Properties properties){
ScreeningRecipientMatchHomePhoneLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchHomePhoneLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningRecipientMatchHomePhoneLabel).click(ScreeningRecipientMatchHomePhoneLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchHomePhoneLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScreeningRecipientMatchHomePhoneLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ScreeningRecipientMatchHomePhoneLabel(){
return ScreeningRecipientMatchHomePhoneLabel.getText();
}

public void assertText_ScreeningRecipientMatchHomePhoneLabel(String expectedValue){
Assert.assertEquals(expectedValue, ScreeningRecipientMatchHomePhoneLabel.getText());
}

public boolean verifyText_ScreeningRecipientMatchHomePhoneLabel(String expectedValue){
if(ScreeningRecipientMatchHomePhoneLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ScreeningRecipientMatchHomePhoneLabel(String attributeName, String expectedValue){
if(ScreeningRecipientMatchHomePhoneLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreeningRecipientMatchHomePhoneLabel(WebDriver driver, Properties properties){
if (getElement_ScreeningRecipientMatchHomePhoneLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "ScreeningRecipientMatchHomePhoneLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScreeningRecipientMatchHomePhoneLabel(driver, properties)==null) return null;
}
ScreeningRecipientMatchHomePhoneLabel.isDisplayed();
return ScreeningRecipientMatchHomePhoneLabel;
}

public WebElement verifyEnabled_ScreeningRecipientMatchHomePhoneLabel(Properties properties) throws Exception {
try{
ScreeningRecipientMatchHomePhoneLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScreeningRecipientMatchHomePhoneLabel.isEnabled()) {
throw new Exception("ScreeningRecipientMatchHomePhoneLabel is not Enabled");
}
return ScreeningRecipientMatchHomePhoneLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreeningRecipientMatchHomePhoneLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearchPg.PAGE, "ScreeningRecipientMatchHomePhoneLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ScreeningRecipientMatchHomePhoneLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningRecipientMatchHomePhoneLabel).perform();
ScreeningRecipientMatchHomePhoneLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchWorkPhoneLabel(Properties properties){
ScreeningRecipientMatchWorkPhoneLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchWorkPhoneLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningRecipientMatchWorkPhoneLabel).click(ScreeningRecipientMatchWorkPhoneLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningRecipientMatchWorkPhoneLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScreeningRecipientMatchWorkPhoneLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ScreeningRecipientMatchWorkPhoneLabel(){
return ScreeningRecipientMatchWorkPhoneLabel.getText();
}

public void assertText_ScreeningRecipientMatchWorkPhoneLabel(String expectedValue){
Assert.assertEquals(expectedValue, ScreeningRecipientMatchWorkPhoneLabel.getText());
}

public boolean verifyText_ScreeningRecipientMatchWorkPhoneLabel(String expectedValue){
if(ScreeningRecipientMatchWorkPhoneLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ScreeningRecipientMatchWorkPhoneLabel(String attributeName, String expectedValue){
if(ScreeningRecipientMatchWorkPhoneLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreeningRecipientMatchWorkPhoneLabel(WebDriver driver, Properties properties){
if (getElement_ScreeningRecipientMatchWorkPhoneLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "ScreeningRecipientMatchWorkPhoneLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScreeningRecipientMatchWorkPhoneLabel(driver, properties)==null) return null;
}
ScreeningRecipientMatchWorkPhoneLabel.isDisplayed();
return ScreeningRecipientMatchWorkPhoneLabel;
}

public WebElement verifyEnabled_ScreeningRecipientMatchWorkPhoneLabel(Properties properties) throws Exception {
try{
ScreeningRecipientMatchWorkPhoneLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScreeningRecipientMatchWorkPhoneLabel.isEnabled()) {
throw new Exception("ScreeningRecipientMatchWorkPhoneLabel is not Enabled");
}
return ScreeningRecipientMatchWorkPhoneLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreeningRecipientMatchWorkPhoneLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearchPg.PAGE, "ScreeningRecipientMatchWorkPhoneLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ScreeningRecipientMatchWorkPhoneLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningRecipientMatchWorkPhoneLabel).perform();
ScreeningRecipientMatchWorkPhoneLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoClientMatchButton(Properties properties){
NoClientMatchButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoClientMatchButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NoClientMatchButton).click(NoClientMatchButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoClientMatchButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NoClientMatchButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NoClientMatchButton(String attributeName, String expectedValue){
if(NoClientMatchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NoClientMatchButton(WebDriver driver, Properties properties){
if (getElement_NoClientMatchButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "NoClientMatchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NoClientMatchButton(driver, properties)==null) return null;
}
NoClientMatchButton.isDisplayed();
return NoClientMatchButton;
}

public WebElement verifyEnabled_NoClientMatchButton(Properties properties) throws Exception {
try{
NoClientMatchButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NoClientMatchButton.isEnabled()) {
throw new Exception("NoClientMatchButton is not Enabled");
}
return NoClientMatchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NoClientMatchButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearchPg.PAGE, "NoClientMatchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NoClientFoundLabel(Properties properties){
NoClientFoundLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoClientFoundLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NoClientFoundLabel).click(NoClientFoundLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoClientFoundLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NoClientFoundLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NoClientFoundLabel(){
return NoClientFoundLabel.getText();
}

public void assertText_NoClientFoundLabel(String expectedValue){
Assert.assertEquals(expectedValue, NoClientFoundLabel.getText());
}

public boolean verifyText_NoClientFoundLabel(String expectedValue){
if(NoClientFoundLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NoClientFoundLabel(String attributeName, String expectedValue){
if(NoClientFoundLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NoClientFoundLabel(WebDriver driver, Properties properties){
if (getElement_NoClientFoundLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearchPg.PAGE, "NoClientFoundLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NoClientFoundLabel(driver, properties)==null) return null;
}
NoClientFoundLabel.isDisplayed();
return NoClientFoundLabel;
}

public WebElement verifyEnabled_NoClientFoundLabel(Properties properties) throws Exception {
try{
NoClientFoundLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NoClientFoundLabel.isEnabled()) {
throw new Exception("NoClientFoundLabel is not Enabled");
}
return NoClientFoundLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NoClientFoundLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearchPg.PAGE, "NoClientFoundLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NoClientFoundLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NoClientFoundLabel).perform();
NoClientFoundLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ClientSearchPg [ClientSearchTypeHSORadioButton]";
if (verifyPresent_ClientSearchTypeHSORadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearchPg [ClientSearchTypeOSDCPRadioButton]";
if (verifyPresent_ClientSearchTypeOSDCPRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearchPg [ClientSearchTypeLastNameTextBox]";
if (verifyPresent_ClientSearchTypeLastNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearchPg [ClientSearchTypeOSDCPIDTextBox]";
if (verifyPresent_ClientSearchTypeOSDCPIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearchPg [ClientSearchTypeFirstNameTextBox]";
if (verifyPresent_ClientSearchTypeFirstNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearchPg [ClientSearchTypeDateOfBirthTextBox]";
if (verifyPresent_ClientSearchTypeDateOfBirthTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearchPg [ClientSearchTypeResultSummaryRadioButton]";
if (verifyPresent_ClientSearchTypeResultSummaryRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearchPg [ClientSearchTypeResultDetailsRadioButton]";
if (verifyPresent_ClientSearchTypeResultDetailsRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearchPg [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearchPg [ResetButton]";
if (verifyPresent_ResetButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearchPg [GoBackButton]";
if (verifyPresent_GoBackButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearchPg [ScreeningRecipientMatchNameLabel]";
if (verifyPresent_ScreeningRecipientMatchNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearchPg [ScreeningRecipientMatchOHCNLabel]";
if (verifyPresent_ScreeningRecipientMatchOHCNLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearchPg [ScreeningRecipientMatchDOBLabel]";
if (verifyPresent_ScreeningRecipientMatchDOBLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearchPg [ScreeningRecipientMatchSexLabel]";
if (verifyPresent_ScreeningRecipientMatchSexLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearchPg [ScreeningRecipientMatchGuardianNameLabel]";
if (verifyPresent_ScreeningRecipientMatchGuardianNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearchPg [ScreeningRecipientMatchAddressLabel]";
if (verifyPresent_ScreeningRecipientMatchAddressLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearchPg [ScreeningRecipientMatchHomePhoneLabel]";
if (verifyPresent_ScreeningRecipientMatchHomePhoneLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearchPg [ScreeningRecipientMatchWorkPhoneLabel]";
if (verifyPresent_ScreeningRecipientMatchWorkPhoneLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearchPg [NoClientMatchButton]";
if (verifyPresent_NoClientMatchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
