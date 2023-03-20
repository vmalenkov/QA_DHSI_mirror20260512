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

public class Client extends  pageObjects.BasePage {

public static final String PAGE = "Covax.Client";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_Covax.json";

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientsTabLabel")
private WebElement ClientsTabLabel;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewButton")
private WebElement NewButton;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewClientLabel")
private WebElement NewClientLabel;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientLabel")
private WebElement ClientLabel;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NextButton")
private WebElement NextButton;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstNameTextBox")
private WebElement FirstNameTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MiddleNameTextBox")
private WebElement MiddleNameTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastNameTextBox")
private WebElement LastNameTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenderLabel")
private WebElement GenderLabel;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DuplicateKeyTextBox")
private WebElement DuplicateKeyTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenderNoneLabel")
private WebElement GenderNoneLabel;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FemaleLabel")
private WebElement FemaleLabel;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MaleLabel")
private WebElement MaleLabel;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NonBinaryLabel")
private WebElement NonBinaryLabel;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreferNotToSayLabel")
private WebElement PreferNotToSayLabel;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OtherLabel")
private WebElement OtherLabel;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UnknownLabel")
private WebElement UnknownLabel;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DOBTextBox")
private WebElement DOBTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PHUTextBox")
private WebElement PHUTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HCNTextBox")
private WebElement HCNTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddressSearchTextBox")
private WebElement AddressSearchTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetTextBox")
private WebElement StreetTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CityTextBox")
private WebElement CityTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProvinceTextBox")
private WebElement ProvinceTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PostalCodeTextBox")
private WebElement PostalCodeTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CountryTextBox")
private WebElement CountryTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HomePhoneTextBox")
private WebElement HomePhoneTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "WorkPhoneExtTextBox")
private WebElement WorkPhoneExtTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MobileTextBox")
private WebElement MobileTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "WorkPhoneTextBox")
private WebElement WorkPhoneTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FaxTextBox")
private WebElement FaxTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreferredLanguageList")
private WebElement PreferredLanguageList;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SecondaryLanguageList")
private WebElement SecondaryLanguageList;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PrimaryLanguageList")
private WebElement PrimaryLanguageList;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HasProxyCheckBox")
private WebElement HasProxyCheckBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProxyNameTextBox")
private WebElement ProxyNameTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProxyPhoneTextBox")
private WebElement ProxyPhoneTextBox;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RelationshipToClientList")
private WebElement RelationshipToClientList;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConsentLabel")
private WebElement ConsentLabel;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

@SearchWith (inPage = Client.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PersonAccountLabel")
private WebElement PersonAccountLabel;

public void click_ClientsTabLabel(Properties properties){
ClientsTabLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientsTabLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientsTabLabel).click(ClientsTabLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientsTabLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientsTabLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientsTabLabel(){
return ClientsTabLabel.getText();
}

public void assertText_ClientsTabLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientsTabLabel.getText());
}

public boolean verifyText_ClientsTabLabel(String expectedValue){
if(ClientsTabLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientsTabLabel(String attributeName, String expectedValue){
if(ClientsTabLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientsTabLabel(WebDriver driver, Properties properties){
if (getElement_ClientsTabLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "ClientsTabLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientsTabLabel(driver, properties)==null) return null;
}
ClientsTabLabel.isDisplayed();
return ClientsTabLabel;
}

public WebElement verifyEnabled_ClientsTabLabel(Properties properties) throws Exception {
try{
ClientsTabLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientsTabLabel.isEnabled()) {
throw new Exception("ClientsTabLabel is not Enabled");
}
return ClientsTabLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientsTabLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "ClientsTabLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientsTabLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientsTabLabel).perform();
ClientsTabLabel.click();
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
ObjectRepository.updateRepository(Client.PAGE, "NewButton");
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
return waitForObject(driver, properties, Client.PAGE, "NewButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NewClientLabel(Properties properties){
NewClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewClientLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewClientLabel).click(NewClientLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewClientLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewClientLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NewClientLabel(){
return NewClientLabel.getText();
}

public void assertText_NewClientLabel(String expectedValue){
Assert.assertEquals(expectedValue, NewClientLabel.getText());
}

public boolean verifyText_NewClientLabel(String expectedValue){
if(NewClientLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NewClientLabel(String attributeName, String expectedValue){
if(NewClientLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewClientLabel(WebDriver driver, Properties properties){
if (getElement_NewClientLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "NewClientLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewClientLabel(driver, properties)==null) return null;
}
NewClientLabel.isDisplayed();
return NewClientLabel;
}

public WebElement verifyEnabled_NewClientLabel(Properties properties) throws Exception {
try{
NewClientLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewClientLabel.isEnabled()) {
throw new Exception("NewClientLabel is not Enabled");
}
return NewClientLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewClientLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "NewClientLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NewClientLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewClientLabel).perform();
NewClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientLabel(Properties properties){
ClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientLabel).click(ClientLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientLabel(){
return ClientLabel.getText();
}

public void assertText_ClientLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientLabel.getText());
}

public boolean verifyText_ClientLabel(String expectedValue){
if(ClientLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientLabel(String attributeName, String expectedValue){
if(ClientLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientLabel(WebDriver driver, Properties properties){
if (getElement_ClientLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "ClientLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientLabel(driver, properties)==null) return null;
}
ClientLabel.isDisplayed();
return ClientLabel;
}

public WebElement verifyEnabled_ClientLabel(Properties properties) throws Exception {
try{
ClientLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientLabel.isEnabled()) {
throw new Exception("ClientLabel is not Enabled");
}
return ClientLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "ClientLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientLabel).perform();
ClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton(Properties properties){
NextButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NextButton).click(NextButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NextButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NextButton(String attributeName, String expectedValue){
if(NextButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NextButton(WebDriver driver, Properties properties){
if (getElement_NextButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "NextButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NextButton(driver, properties)==null) return null;
}
NextButton.isDisplayed();
return NextButton;
}

public WebElement verifyEnabled_NextButton(Properties properties) throws Exception {
try{
NextButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NextButton.isEnabled()) {
throw new Exception("NextButton is not Enabled");
}
return NextButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NextButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "NextButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_FirstNameTextBox(String expectedValue, long millis) throws Exception {
FirstNameTextBox.clear();
if(expectedValue.trim().length()>0){
FirstNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_FirstNameTextBox(Properties properties){
FirstNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameTextBox(Properties properties){
FirstNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FirstNameTextBox(){
return FirstNameTextBox.getAttribute("value");
}

public void assertText_FirstNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, FirstNameTextBox.getText());
}

public boolean verifyText_FirstNameTextBox(String expectedValue){
if(FirstNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FirstNameTextBox(String attributeName, String expectedValue){
if(FirstNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstNameTextBox(WebDriver driver, Properties properties){
if (getElement_FirstNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "FirstNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FirstNameTextBox(driver, properties)==null) return null;
}
FirstNameTextBox.isDisplayed();
return FirstNameTextBox;
}

public WebElement verifyEnabled_FirstNameTextBox(Properties properties) throws Exception {
try{
FirstNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FirstNameTextBox.isEnabled()) {
throw new Exception("FirstNameTextBox is not Enabled");
}
return FirstNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "FirstNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameTextBox).perform();
FirstNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_MiddleNameTextBox(String expectedValue, long millis) throws Exception {
MiddleNameTextBox.clear();
if(expectedValue.trim().length()>0){
MiddleNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_MiddleNameTextBox(Properties properties){
MiddleNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MiddleNameTextBox(Properties properties){
MiddleNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MiddleNameTextBox(){
return MiddleNameTextBox.getAttribute("value");
}

public void assertText_MiddleNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, MiddleNameTextBox.getText());
}

public boolean verifyText_MiddleNameTextBox(String expectedValue){
if(MiddleNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MiddleNameTextBox(String attributeName, String expectedValue){
if(MiddleNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MiddleNameTextBox(WebDriver driver, Properties properties){
if (getElement_MiddleNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "MiddleNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MiddleNameTextBox(driver, properties)==null) return null;
}
MiddleNameTextBox.isDisplayed();
return MiddleNameTextBox;
}

public WebElement verifyEnabled_MiddleNameTextBox(Properties properties) throws Exception {
try{
MiddleNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MiddleNameTextBox.isEnabled()) {
throw new Exception("MiddleNameTextBox is not Enabled");
}
return MiddleNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MiddleNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "MiddleNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MiddleNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MiddleNameTextBox).perform();
MiddleNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_LastNameTextBox(String expectedValue, long millis) throws Exception {
LastNameTextBox.clear();
if(expectedValue.trim().length()>0){
LastNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LastNameTextBox(Properties properties){
LastNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastNameTextBox(Properties properties){
LastNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LastNameTextBox(){
return LastNameTextBox.getAttribute("value");
}

public void assertText_LastNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LastNameTextBox.getText());
}

public boolean verifyText_LastNameTextBox(String expectedValue){
if(LastNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LastNameTextBox(String attributeName, String expectedValue){
if(LastNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastNameTextBox(WebDriver driver, Properties properties){
if (getElement_LastNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "LastNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LastNameTextBox(driver, properties)==null) return null;
}
LastNameTextBox.isDisplayed();
return LastNameTextBox;
}

public WebElement verifyEnabled_LastNameTextBox(Properties properties) throws Exception {
try{
LastNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LastNameTextBox.isEnabled()) {
throw new Exception("LastNameTextBox is not Enabled");
}
return LastNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "LastNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastNameTextBox).perform();
LastNameTextBox.click();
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
ObjectRepository.updateRepository(Client.PAGE, "GenderLabel");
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
return waitForObject(driver, properties, Client.PAGE, "GenderLabel");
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

public void fill_DuplicateKeyTextBox(String expectedValue, long millis) throws Exception {
DuplicateKeyTextBox.clear();
if(expectedValue.trim().length()>0){
DuplicateKeyTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DuplicateKeyTextBox(Properties properties){
DuplicateKeyTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DuplicateKeyTextBox(Properties properties){
DuplicateKeyTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DuplicateKeyTextBox(){
return DuplicateKeyTextBox.getAttribute("value");
}

public void assertText_DuplicateKeyTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DuplicateKeyTextBox.getText());
}

public boolean verifyText_DuplicateKeyTextBox(String expectedValue){
if(DuplicateKeyTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DuplicateKeyTextBox(String attributeName, String expectedValue){
if(DuplicateKeyTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DuplicateKeyTextBox(WebDriver driver, Properties properties){
if (getElement_DuplicateKeyTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "DuplicateKeyTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DuplicateKeyTextBox(driver, properties)==null) return null;
}
DuplicateKeyTextBox.isDisplayed();
return DuplicateKeyTextBox;
}

public WebElement verifyEnabled_DuplicateKeyTextBox(Properties properties) throws Exception {
try{
DuplicateKeyTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DuplicateKeyTextBox.isEnabled()) {
throw new Exception("DuplicateKeyTextBox is not Enabled");
}
return DuplicateKeyTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DuplicateKeyTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "DuplicateKeyTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DuplicateKeyTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DuplicateKeyTextBox).perform();
DuplicateKeyTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderNoneLabel(Properties properties){
GenderNoneLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderNoneLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenderNoneLabel).click(GenderNoneLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderNoneLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenderNoneLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_GenderNoneLabel(){
return GenderNoneLabel.getText();
}

public void assertText_GenderNoneLabel(String expectedValue){
Assert.assertEquals(expectedValue, GenderNoneLabel.getText());
}

public boolean verifyText_GenderNoneLabel(String expectedValue){
if(GenderNoneLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GenderNoneLabel(String attributeName, String expectedValue){
if(GenderNoneLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenderNoneLabel(WebDriver driver, Properties properties){
if (getElement_GenderNoneLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "GenderNoneLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenderNoneLabel(driver, properties)==null) return null;
}
GenderNoneLabel.isDisplayed();
return GenderNoneLabel;
}

public WebElement verifyEnabled_GenderNoneLabel(Properties properties) throws Exception {
try{
GenderNoneLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenderNoneLabel.isEnabled()) {
throw new Exception("GenderNoneLabel is not Enabled");
}
return GenderNoneLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenderNoneLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "GenderNoneLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GenderNoneLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenderNoneLabel).perform();
GenderNoneLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FemaleLabel(Properties properties){
FemaleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FemaleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FemaleLabel).click(FemaleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FemaleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FemaleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FemaleLabel(){
return FemaleLabel.getText();
}

public void assertText_FemaleLabel(String expectedValue){
Assert.assertEquals(expectedValue, FemaleLabel.getText());
}

public boolean verifyText_FemaleLabel(String expectedValue){
if(FemaleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FemaleLabel(String attributeName, String expectedValue){
if(FemaleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FemaleLabel(WebDriver driver, Properties properties){
if (getElement_FemaleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "FemaleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FemaleLabel(driver, properties)==null) return null;
}
FemaleLabel.isDisplayed();
return FemaleLabel;
}

public WebElement verifyEnabled_FemaleLabel(Properties properties) throws Exception {
try{
FemaleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FemaleLabel.isEnabled()) {
throw new Exception("FemaleLabel is not Enabled");
}
return FemaleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FemaleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "FemaleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FemaleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FemaleLabel).perform();
FemaleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MaleLabel(Properties properties){
MaleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MaleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MaleLabel).click(MaleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MaleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MaleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MaleLabel(){
return MaleLabel.getText();
}

public void assertText_MaleLabel(String expectedValue){
Assert.assertEquals(expectedValue, MaleLabel.getText());
}

public boolean verifyText_MaleLabel(String expectedValue){
if(MaleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MaleLabel(String attributeName, String expectedValue){
if(MaleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MaleLabel(WebDriver driver, Properties properties){
if (getElement_MaleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "MaleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MaleLabel(driver, properties)==null) return null;
}
MaleLabel.isDisplayed();
return MaleLabel;
}

public WebElement verifyEnabled_MaleLabel(Properties properties) throws Exception {
try{
MaleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MaleLabel.isEnabled()) {
throw new Exception("MaleLabel is not Enabled");
}
return MaleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MaleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "MaleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MaleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MaleLabel).perform();
MaleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NonBinaryLabel(Properties properties){
NonBinaryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NonBinaryLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NonBinaryLabel).click(NonBinaryLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NonBinaryLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NonBinaryLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NonBinaryLabel(){
return NonBinaryLabel.getText();
}

public void assertText_NonBinaryLabel(String expectedValue){
Assert.assertEquals(expectedValue, NonBinaryLabel.getText());
}

public boolean verifyText_NonBinaryLabel(String expectedValue){
if(NonBinaryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NonBinaryLabel(String attributeName, String expectedValue){
if(NonBinaryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NonBinaryLabel(WebDriver driver, Properties properties){
if (getElement_NonBinaryLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "NonBinaryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NonBinaryLabel(driver, properties)==null) return null;
}
NonBinaryLabel.isDisplayed();
return NonBinaryLabel;
}

public WebElement verifyEnabled_NonBinaryLabel(Properties properties) throws Exception {
try{
NonBinaryLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NonBinaryLabel.isEnabled()) {
throw new Exception("NonBinaryLabel is not Enabled");
}
return NonBinaryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NonBinaryLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "NonBinaryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NonBinaryLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NonBinaryLabel).perform();
NonBinaryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PreferNotToSayLabel(Properties properties){
PreferNotToSayLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PreferNotToSayLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PreferNotToSayLabel).click(PreferNotToSayLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PreferNotToSayLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PreferNotToSayLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PreferNotToSayLabel(){
return PreferNotToSayLabel.getText();
}

public void assertText_PreferNotToSayLabel(String expectedValue){
Assert.assertEquals(expectedValue, PreferNotToSayLabel.getText());
}

public boolean verifyText_PreferNotToSayLabel(String expectedValue){
if(PreferNotToSayLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PreferNotToSayLabel(String attributeName, String expectedValue){
if(PreferNotToSayLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreferNotToSayLabel(WebDriver driver, Properties properties){
if (getElement_PreferNotToSayLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "PreferNotToSayLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PreferNotToSayLabel(driver, properties)==null) return null;
}
PreferNotToSayLabel.isDisplayed();
return PreferNotToSayLabel;
}

public WebElement verifyEnabled_PreferNotToSayLabel(Properties properties) throws Exception {
try{
PreferNotToSayLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PreferNotToSayLabel.isEnabled()) {
throw new Exception("PreferNotToSayLabel is not Enabled");
}
return PreferNotToSayLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreferNotToSayLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "PreferNotToSayLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PreferNotToSayLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PreferNotToSayLabel).perform();
PreferNotToSayLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OtherLabel(Properties properties){
OtherLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OtherLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OtherLabel).click(OtherLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OtherLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OtherLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OtherLabel(){
return OtherLabel.getText();
}

public void assertText_OtherLabel(String expectedValue){
Assert.assertEquals(expectedValue, OtherLabel.getText());
}

public boolean verifyText_OtherLabel(String expectedValue){
if(OtherLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OtherLabel(String attributeName, String expectedValue){
if(OtherLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OtherLabel(WebDriver driver, Properties properties){
if (getElement_OtherLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "OtherLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OtherLabel(driver, properties)==null) return null;
}
OtherLabel.isDisplayed();
return OtherLabel;
}

public WebElement verifyEnabled_OtherLabel(Properties properties) throws Exception {
try{
OtherLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OtherLabel.isEnabled()) {
throw new Exception("OtherLabel is not Enabled");
}
return OtherLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OtherLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "OtherLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OtherLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OtherLabel).perform();
OtherLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UnknownLabel(Properties properties){
UnknownLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UnknownLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UnknownLabel).click(UnknownLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UnknownLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UnknownLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_UnknownLabel(){
return UnknownLabel.getText();
}

public void assertText_UnknownLabel(String expectedValue){
Assert.assertEquals(expectedValue, UnknownLabel.getText());
}

public boolean verifyText_UnknownLabel(String expectedValue){
if(UnknownLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UnknownLabel(String attributeName, String expectedValue){
if(UnknownLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UnknownLabel(WebDriver driver, Properties properties){
if (getElement_UnknownLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "UnknownLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UnknownLabel(driver, properties)==null) return null;
}
UnknownLabel.isDisplayed();
return UnknownLabel;
}

public WebElement verifyEnabled_UnknownLabel(Properties properties) throws Exception {
try{
UnknownLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UnknownLabel.isEnabled()) {
throw new Exception("UnknownLabel is not Enabled");
}
return UnknownLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UnknownLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "UnknownLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UnknownLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UnknownLabel).perform();
UnknownLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DOBTextBox(String expectedValue, long millis) throws Exception {
DOBTextBox.clear();
if(expectedValue.trim().length()>0){
DOBTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DOBTextBox(Properties properties){
DOBTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBTextBox(Properties properties){
DOBTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DOBTextBox(){
return DOBTextBox.getAttribute("value");
}

public void assertText_DOBTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DOBTextBox.getText());
}

public boolean verifyText_DOBTextBox(String expectedValue){
if(DOBTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DOBTextBox(String attributeName, String expectedValue){
if(DOBTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DOBTextBox(WebDriver driver, Properties properties){
if (getElement_DOBTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "DOBTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DOBTextBox(driver, properties)==null) return null;
}
DOBTextBox.isDisplayed();
return DOBTextBox;
}

public WebElement verifyEnabled_DOBTextBox(Properties properties) throws Exception {
try{
DOBTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DOBTextBox.isEnabled()) {
throw new Exception("DOBTextBox is not Enabled");
}
return DOBTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DOBTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "DOBTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DOBTextBox).perform();
DOBTextBox.click();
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
ObjectRepository.updateRepository(Client.PAGE, "PHUTextBox");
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
return waitForObject(driver, properties, Client.PAGE, "PHUTextBox");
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

public void fill_HCNTextBox(String expectedValue, long millis) throws Exception {
HCNTextBox.clear();
if(expectedValue.trim().length()>0){
HCNTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HCNTextBox(Properties properties){
HCNTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HCNTextBox(Properties properties){
HCNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HCNTextBox(){
return HCNTextBox.getAttribute("value");
}

public void assertText_HCNTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HCNTextBox.getText());
}

public boolean verifyText_HCNTextBox(String expectedValue){
if(HCNTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HCNTextBox(String attributeName, String expectedValue){
if(HCNTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HCNTextBox(WebDriver driver, Properties properties){
if (getElement_HCNTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "HCNTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HCNTextBox(driver, properties)==null) return null;
}
HCNTextBox.isDisplayed();
return HCNTextBox;
}

public WebElement verifyEnabled_HCNTextBox(Properties properties) throws Exception {
try{
HCNTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HCNTextBox.isEnabled()) {
throw new Exception("HCNTextBox is not Enabled");
}
return HCNTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HCNTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "HCNTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HCNTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HCNTextBox).perform();
HCNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AddressSearchTextBox(String expectedValue, long millis) throws Exception {
AddressSearchTextBox.clear();
if(expectedValue.trim().length()>0){
AddressSearchTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddressSearchTextBox(Properties properties){
AddressSearchTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressSearchTextBox(Properties properties){
AddressSearchTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddressSearchTextBox(){
return AddressSearchTextBox.getAttribute("value");
}

public void assertText_AddressSearchTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddressSearchTextBox.getText());
}

public boolean verifyText_AddressSearchTextBox(String expectedValue){
if(AddressSearchTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddressSearchTextBox(String attributeName, String expectedValue){
if(AddressSearchTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressSearchTextBox(WebDriver driver, Properties properties){
if (getElement_AddressSearchTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "AddressSearchTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddressSearchTextBox(driver, properties)==null) return null;
}
AddressSearchTextBox.isDisplayed();
return AddressSearchTextBox;
}

public WebElement verifyEnabled_AddressSearchTextBox(Properties properties) throws Exception {
try{
AddressSearchTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddressSearchTextBox.isEnabled()) {
throw new Exception("AddressSearchTextBox is not Enabled");
}
return AddressSearchTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressSearchTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "AddressSearchTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddressSearchTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddressSearchTextBox).perform();
AddressSearchTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_StreetTextBox(String expectedValue, long millis) throws Exception {
StreetTextBox.clear();
if(expectedValue.trim().length()>0){
StreetTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetTextBox(Properties properties){
StreetTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetTextBox(Properties properties){
StreetTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StreetTextBox(){
return StreetTextBox.getAttribute("value");
}

public void assertText_StreetTextBox(String expectedValue){
Assert.assertEquals(expectedValue, StreetTextBox.getText());
}

public boolean verifyText_StreetTextBox(String expectedValue){
if(StreetTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StreetTextBox(String attributeName, String expectedValue){
if(StreetTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetTextBox(WebDriver driver, Properties properties){
if (getElement_StreetTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "StreetTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetTextBox(driver, properties)==null) return null;
}
StreetTextBox.isDisplayed();
return StreetTextBox;
}

public WebElement verifyEnabled_StreetTextBox(Properties properties) throws Exception {
try{
StreetTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetTextBox.isEnabled()) {
throw new Exception("StreetTextBox is not Enabled");
}
return StreetTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "StreetTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StreetTextBox).perform();
StreetTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CityTextBox(String expectedValue, long millis) throws Exception {
CityTextBox.clear();
if(expectedValue.trim().length()>0){
CityTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CityTextBox(Properties properties){
CityTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CityTextBox(Properties properties){
CityTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CityTextBox(){
return CityTextBox.getAttribute("value");
}

public void assertText_CityTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CityTextBox.getText());
}

public boolean verifyText_CityTextBox(String expectedValue){
if(CityTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CityTextBox(String attributeName, String expectedValue){
if(CityTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CityTextBox(WebDriver driver, Properties properties){
if (getElement_CityTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "CityTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CityTextBox(driver, properties)==null) return null;
}
CityTextBox.isDisplayed();
return CityTextBox;
}

public WebElement verifyEnabled_CityTextBox(Properties properties) throws Exception {
try{
CityTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CityTextBox.isEnabled()) {
throw new Exception("CityTextBox is not Enabled");
}
return CityTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CityTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "CityTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CityTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CityTextBox).perform();
CityTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ProvinceTextBox(String expectedValue, long millis) throws Exception {
ProvinceTextBox.clear();
if(expectedValue.trim().length()>0){
ProvinceTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProvinceTextBox(Properties properties){
ProvinceTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProvinceTextBox(Properties properties){
ProvinceTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProvinceTextBox(){
return ProvinceTextBox.getAttribute("value");
}

public void assertText_ProvinceTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProvinceTextBox.getText());
}

public boolean verifyText_ProvinceTextBox(String expectedValue){
if(ProvinceTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProvinceTextBox(String attributeName, String expectedValue){
if(ProvinceTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProvinceTextBox(WebDriver driver, Properties properties){
if (getElement_ProvinceTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "ProvinceTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProvinceTextBox(driver, properties)==null) return null;
}
ProvinceTextBox.isDisplayed();
return ProvinceTextBox;
}

public WebElement verifyEnabled_ProvinceTextBox(Properties properties) throws Exception {
try{
ProvinceTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProvinceTextBox.isEnabled()) {
throw new Exception("ProvinceTextBox is not Enabled");
}
return ProvinceTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProvinceTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "ProvinceTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProvinceTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProvinceTextBox).perform();
ProvinceTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PostalCodeTextBox(String expectedValue, long millis) throws Exception {
PostalCodeTextBox.clear();
if(expectedValue.trim().length()>0){
PostalCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PostalCodeTextBox(Properties properties){
PostalCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PostalCodeTextBox(Properties properties){
PostalCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PostalCodeTextBox(){
return PostalCodeTextBox.getAttribute("value");
}

public void assertText_PostalCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PostalCodeTextBox.getText());
}

public boolean verifyText_PostalCodeTextBox(String expectedValue){
if(PostalCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PostalCodeTextBox(String attributeName, String expectedValue){
if(PostalCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PostalCodeTextBox(WebDriver driver, Properties properties){
if (getElement_PostalCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "PostalCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PostalCodeTextBox(driver, properties)==null) return null;
}
PostalCodeTextBox.isDisplayed();
return PostalCodeTextBox;
}

public WebElement verifyEnabled_PostalCodeTextBox(Properties properties) throws Exception {
try{
PostalCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PostalCodeTextBox.isEnabled()) {
throw new Exception("PostalCodeTextBox is not Enabled");
}
return PostalCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PostalCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "PostalCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PostalCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PostalCodeTextBox).perform();
PostalCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CountryTextBox(String expectedValue, long millis) throws Exception {
CountryTextBox.clear();
if(expectedValue.trim().length()>0){
CountryTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CountryTextBox(Properties properties){
CountryTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CountryTextBox(Properties properties){
CountryTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CountryTextBox(){
return CountryTextBox.getAttribute("value");
}

public void assertText_CountryTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CountryTextBox.getText());
}

public boolean verifyText_CountryTextBox(String expectedValue){
if(CountryTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CountryTextBox(String attributeName, String expectedValue){
if(CountryTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CountryTextBox(WebDriver driver, Properties properties){
if (getElement_CountryTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "CountryTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CountryTextBox(driver, properties)==null) return null;
}
CountryTextBox.isDisplayed();
return CountryTextBox;
}

public WebElement verifyEnabled_CountryTextBox(Properties properties) throws Exception {
try{
CountryTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CountryTextBox.isEnabled()) {
throw new Exception("CountryTextBox is not Enabled");
}
return CountryTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CountryTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "CountryTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CountryTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CountryTextBox).perform();
CountryTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_HomePhoneTextBox(String expectedValue, long millis) throws Exception {
HomePhoneTextBox.clear();
if(expectedValue.trim().length()>0){
HomePhoneTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HomePhoneTextBox(Properties properties){
HomePhoneTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HomePhoneTextBox(Properties properties){
HomePhoneTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HomePhoneTextBox(){
return HomePhoneTextBox.getAttribute("value");
}

public void assertText_HomePhoneTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HomePhoneTextBox.getText());
}

public boolean verifyText_HomePhoneTextBox(String expectedValue){
if(HomePhoneTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HomePhoneTextBox(String attributeName, String expectedValue){
if(HomePhoneTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HomePhoneTextBox(WebDriver driver, Properties properties){
if (getElement_HomePhoneTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "HomePhoneTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HomePhoneTextBox(driver, properties)==null) return null;
}
HomePhoneTextBox.isDisplayed();
return HomePhoneTextBox;
}

public WebElement verifyEnabled_HomePhoneTextBox(Properties properties) throws Exception {
try{
HomePhoneTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HomePhoneTextBox.isEnabled()) {
throw new Exception("HomePhoneTextBox is not Enabled");
}
return HomePhoneTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HomePhoneTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "HomePhoneTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HomePhoneTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HomePhoneTextBox).perform();
HomePhoneTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_WorkPhoneExtTextBox(String expectedValue, long millis) throws Exception {
WorkPhoneExtTextBox.clear();
if(expectedValue.trim().length()>0){
WorkPhoneExtTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_WorkPhoneExtTextBox(Properties properties){
WorkPhoneExtTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WorkPhoneExtTextBox(Properties properties){
WorkPhoneExtTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_WorkPhoneExtTextBox(){
return WorkPhoneExtTextBox.getAttribute("value");
}

public void assertText_WorkPhoneExtTextBox(String expectedValue){
Assert.assertEquals(expectedValue, WorkPhoneExtTextBox.getText());
}

public boolean verifyText_WorkPhoneExtTextBox(String expectedValue){
if(WorkPhoneExtTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_WorkPhoneExtTextBox(String attributeName, String expectedValue){
if(WorkPhoneExtTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WorkPhoneExtTextBox(WebDriver driver, Properties properties){
if (getElement_WorkPhoneExtTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "WorkPhoneExtTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_WorkPhoneExtTextBox(driver, properties)==null) return null;
}
WorkPhoneExtTextBox.isDisplayed();
return WorkPhoneExtTextBox;
}

public WebElement verifyEnabled_WorkPhoneExtTextBox(Properties properties) throws Exception {
try{
WorkPhoneExtTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!WorkPhoneExtTextBox.isEnabled()) {
throw new Exception("WorkPhoneExtTextBox is not Enabled");
}
return WorkPhoneExtTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WorkPhoneExtTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "WorkPhoneExtTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_WorkPhoneExtTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WorkPhoneExtTextBox).perform();
WorkPhoneExtTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_MobileTextBox(String expectedValue, long millis) throws Exception {
MobileTextBox.clear();
if(expectedValue.trim().length()>0){
MobileTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_MobileTextBox(Properties properties){
MobileTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MobileTextBox(Properties properties){
MobileTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MobileTextBox(){
return MobileTextBox.getAttribute("value");
}

public void assertText_MobileTextBox(String expectedValue){
Assert.assertEquals(expectedValue, MobileTextBox.getText());
}

public boolean verifyText_MobileTextBox(String expectedValue){
if(MobileTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MobileTextBox(String attributeName, String expectedValue){
if(MobileTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MobileTextBox(WebDriver driver, Properties properties){
if (getElement_MobileTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "MobileTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MobileTextBox(driver, properties)==null) return null;
}
MobileTextBox.isDisplayed();
return MobileTextBox;
}

public WebElement verifyEnabled_MobileTextBox(Properties properties) throws Exception {
try{
MobileTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MobileTextBox.isEnabled()) {
throw new Exception("MobileTextBox is not Enabled");
}
return MobileTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MobileTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "MobileTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MobileTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MobileTextBox).perform();
MobileTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_WorkPhoneTextBox(String expectedValue, long millis) throws Exception {
WorkPhoneTextBox.clear();
if(expectedValue.trim().length()>0){
WorkPhoneTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_WorkPhoneTextBox(Properties properties){
WorkPhoneTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WorkPhoneTextBox(Properties properties){
WorkPhoneTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_WorkPhoneTextBox(){
return WorkPhoneTextBox.getAttribute("value");
}

public void assertText_WorkPhoneTextBox(String expectedValue){
Assert.assertEquals(expectedValue, WorkPhoneTextBox.getText());
}

public boolean verifyText_WorkPhoneTextBox(String expectedValue){
if(WorkPhoneTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_WorkPhoneTextBox(String attributeName, String expectedValue){
if(WorkPhoneTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WorkPhoneTextBox(WebDriver driver, Properties properties){
if (getElement_WorkPhoneTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "WorkPhoneTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_WorkPhoneTextBox(driver, properties)==null) return null;
}
WorkPhoneTextBox.isDisplayed();
return WorkPhoneTextBox;
}

public WebElement verifyEnabled_WorkPhoneTextBox(Properties properties) throws Exception {
try{
WorkPhoneTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!WorkPhoneTextBox.isEnabled()) {
throw new Exception("WorkPhoneTextBox is not Enabled");
}
return WorkPhoneTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WorkPhoneTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "WorkPhoneTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_WorkPhoneTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WorkPhoneTextBox).perform();
WorkPhoneTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_FaxTextBox(String expectedValue, long millis) throws Exception {
FaxTextBox.clear();
if(expectedValue.trim().length()>0){
FaxTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_FaxTextBox(Properties properties){
FaxTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FaxTextBox(Properties properties){
FaxTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FaxTextBox(){
return FaxTextBox.getAttribute("value");
}

public void assertText_FaxTextBox(String expectedValue){
Assert.assertEquals(expectedValue, FaxTextBox.getText());
}

public boolean verifyText_FaxTextBox(String expectedValue){
if(FaxTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FaxTextBox(String attributeName, String expectedValue){
if(FaxTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FaxTextBox(WebDriver driver, Properties properties){
if (getElement_FaxTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "FaxTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FaxTextBox(driver, properties)==null) return null;
}
FaxTextBox.isDisplayed();
return FaxTextBox;
}

public WebElement verifyEnabled_FaxTextBox(Properties properties) throws Exception {
try{
FaxTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FaxTextBox.isEnabled()) {
throw new Exception("FaxTextBox is not Enabled");
}
return FaxTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FaxTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "FaxTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FaxTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FaxTextBox).perform();
FaxTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PreferredLanguageList(String attributeName, String expectedValue){
if(PreferredLanguageList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreferredLanguageList(WebDriver driver, Properties properties){
if (getElement_PreferredLanguageList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "PreferredLanguageList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PreferredLanguageList(driver, properties)==null) return null;
}
PreferredLanguageList.isDisplayed();
return PreferredLanguageList;
}

public WebElement verifyEnabled_PreferredLanguageList(Properties properties) throws Exception {
try{
PreferredLanguageList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PreferredLanguageList.isEnabled()) {
throw new Exception("PreferredLanguageList is not Enabled");
}
return PreferredLanguageList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreferredLanguageList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "PreferredLanguageList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PreferredLanguageList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = PreferredLanguageList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_PreferredLanguageList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = PreferredLanguageList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SecondaryLanguageList(String attributeName, String expectedValue){
if(SecondaryLanguageList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SecondaryLanguageList(WebDriver driver, Properties properties){
if (getElement_SecondaryLanguageList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "SecondaryLanguageList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SecondaryLanguageList(driver, properties)==null) return null;
}
SecondaryLanguageList.isDisplayed();
return SecondaryLanguageList;
}

public WebElement verifyEnabled_SecondaryLanguageList(Properties properties) throws Exception {
try{
SecondaryLanguageList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SecondaryLanguageList.isEnabled()) {
throw new Exception("SecondaryLanguageList is not Enabled");
}
return SecondaryLanguageList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SecondaryLanguageList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "SecondaryLanguageList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SecondaryLanguageList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = SecondaryLanguageList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_SecondaryLanguageList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = SecondaryLanguageList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrimaryLanguageList(String attributeName, String expectedValue){
if(PrimaryLanguageList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrimaryLanguageList(WebDriver driver, Properties properties){
if (getElement_PrimaryLanguageList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "PrimaryLanguageList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PrimaryLanguageList(driver, properties)==null) return null;
}
PrimaryLanguageList.isDisplayed();
return PrimaryLanguageList;
}

public WebElement verifyEnabled_PrimaryLanguageList(Properties properties) throws Exception {
try{
PrimaryLanguageList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PrimaryLanguageList.isEnabled()) {
throw new Exception("PrimaryLanguageList is not Enabled");
}
return PrimaryLanguageList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrimaryLanguageList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "PrimaryLanguageList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PrimaryLanguageList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = PrimaryLanguageList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_PrimaryLanguageList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = PrimaryLanguageList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HasProxyCheckBox(String attributeName, String expectedValue){
if(HasProxyCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HasProxyCheckBox(WebDriver driver, Properties properties){
if (getElement_HasProxyCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "HasProxyCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HasProxyCheckBox(driver, properties)==null) return null;
}
HasProxyCheckBox.isDisplayed();
return HasProxyCheckBox;
}

public WebElement verifyEnabled_HasProxyCheckBox(Properties properties) throws Exception {
try{
HasProxyCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HasProxyCheckBox.isEnabled()) {
throw new Exception("HasProxyCheckBox is not Enabled");
}
return HasProxyCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HasProxyCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "HasProxyCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HasProxyCheckBox(Properties properties){
if(!HasProxyCheckBox.isSelected()){
HasProxyCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_HasProxyCheckBox(Properties properties){
if(HasProxyCheckBox.isSelected()){
HasProxyCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_HasProxyCheckBox(){
return HasProxyCheckBox.isSelected();
}

public void fill_ProxyNameTextBox(String expectedValue, long millis) throws Exception {
ProxyNameTextBox.clear();
if(expectedValue.trim().length()>0){
ProxyNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProxyNameTextBox(Properties properties){
ProxyNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProxyNameTextBox(Properties properties){
ProxyNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProxyNameTextBox(){
return ProxyNameTextBox.getAttribute("value");
}

public void assertText_ProxyNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProxyNameTextBox.getText());
}

public boolean verifyText_ProxyNameTextBox(String expectedValue){
if(ProxyNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProxyNameTextBox(String attributeName, String expectedValue){
if(ProxyNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProxyNameTextBox(WebDriver driver, Properties properties){
if (getElement_ProxyNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "ProxyNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProxyNameTextBox(driver, properties)==null) return null;
}
ProxyNameTextBox.isDisplayed();
return ProxyNameTextBox;
}

public WebElement verifyEnabled_ProxyNameTextBox(Properties properties) throws Exception {
try{
ProxyNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProxyNameTextBox.isEnabled()) {
throw new Exception("ProxyNameTextBox is not Enabled");
}
return ProxyNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProxyNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "ProxyNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProxyNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProxyNameTextBox).perform();
ProxyNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ProxyPhoneTextBox(String expectedValue, long millis) throws Exception {
ProxyPhoneTextBox.clear();
if(expectedValue.trim().length()>0){
ProxyPhoneTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProxyPhoneTextBox(Properties properties){
ProxyPhoneTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProxyPhoneTextBox(Properties properties){
ProxyPhoneTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProxyPhoneTextBox(){
return ProxyPhoneTextBox.getAttribute("value");
}

public void assertText_ProxyPhoneTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProxyPhoneTextBox.getText());
}

public boolean verifyText_ProxyPhoneTextBox(String expectedValue){
if(ProxyPhoneTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProxyPhoneTextBox(String attributeName, String expectedValue){
if(ProxyPhoneTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProxyPhoneTextBox(WebDriver driver, Properties properties){
if (getElement_ProxyPhoneTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "ProxyPhoneTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProxyPhoneTextBox(driver, properties)==null) return null;
}
ProxyPhoneTextBox.isDisplayed();
return ProxyPhoneTextBox;
}

public WebElement verifyEnabled_ProxyPhoneTextBox(Properties properties) throws Exception {
try{
ProxyPhoneTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProxyPhoneTextBox.isEnabled()) {
throw new Exception("ProxyPhoneTextBox is not Enabled");
}
return ProxyPhoneTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProxyPhoneTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "ProxyPhoneTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProxyPhoneTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProxyPhoneTextBox).perform();
ProxyPhoneTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RelationshipToClientList(String attributeName, String expectedValue){
if(RelationshipToClientList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RelationshipToClientList(WebDriver driver, Properties properties){
if (getElement_RelationshipToClientList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "RelationshipToClientList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RelationshipToClientList(driver, properties)==null) return null;
}
RelationshipToClientList.isDisplayed();
return RelationshipToClientList;
}

public WebElement verifyEnabled_RelationshipToClientList(Properties properties) throws Exception {
try{
RelationshipToClientList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RelationshipToClientList.isEnabled()) {
throw new Exception("RelationshipToClientList is not Enabled");
}
return RelationshipToClientList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RelationshipToClientList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "RelationshipToClientList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RelationshipToClientList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RelationshipToClientList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RelationshipToClientList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RelationshipToClientList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConsentLabel(Properties properties){
ConsentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConsentLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConsentLabel).click(ConsentLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConsentLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConsentLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ConsentLabel(){
return ConsentLabel.getText();
}

public void assertText_ConsentLabel(String expectedValue){
Assert.assertEquals(expectedValue, ConsentLabel.getText());
}

public boolean verifyText_ConsentLabel(String expectedValue){
if(ConsentLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ConsentLabel(String attributeName, String expectedValue){
if(ConsentLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConsentLabel(WebDriver driver, Properties properties){
if (getElement_ConsentLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "ConsentLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ConsentLabel(driver, properties)==null) return null;
}
ConsentLabel.isDisplayed();
return ConsentLabel;
}

public WebElement verifyEnabled_ConsentLabel(Properties properties) throws Exception {
try{
ConsentLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ConsentLabel.isEnabled()) {
throw new Exception("ConsentLabel is not Enabled");
}
return ConsentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConsentLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "ConsentLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ConsentLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConsentLabel).perform();
ConsentLabel.click();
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
ObjectRepository.updateRepository(Client.PAGE, "SaveButton");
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
return waitForObject(driver, properties, Client.PAGE, "SaveButton");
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
ObjectRepository.updateRepository(Client.PAGE, "CancelButton");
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
return waitForObject(driver, properties, Client.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PersonAccountLabel(Properties properties){
PersonAccountLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PersonAccountLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PersonAccountLabel).click(PersonAccountLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PersonAccountLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PersonAccountLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PersonAccountLabel(){
return PersonAccountLabel.getText();
}

public void assertText_PersonAccountLabel(String expectedValue){
Assert.assertEquals(expectedValue, PersonAccountLabel.getText());
}

public boolean verifyText_PersonAccountLabel(String expectedValue){
if(PersonAccountLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PersonAccountLabel(String attributeName, String expectedValue){
if(PersonAccountLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PersonAccountLabel(WebDriver driver, Properties properties){
if (getElement_PersonAccountLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Client.PAGE, "PersonAccountLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PersonAccountLabel(driver, properties)==null) return null;
}
PersonAccountLabel.isDisplayed();
return PersonAccountLabel;
}

public WebElement verifyEnabled_PersonAccountLabel(Properties properties) throws Exception {
try{
PersonAccountLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PersonAccountLabel.isEnabled()) {
throw new Exception("PersonAccountLabel is not Enabled");
}
return PersonAccountLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PersonAccountLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Client.PAGE, "PersonAccountLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PersonAccountLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PersonAccountLabel).perform();
PersonAccountLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "Client [ClientsTabLabel]";
if (verifyPresent_ClientsTabLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [NewButton]";
if (verifyPresent_NewButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [NewClientLabel]";
if (verifyPresent_NewClientLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [ClientLabel]";
if (verifyPresent_ClientLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [NextButton]";
if (verifyPresent_NextButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [FirstNameTextBox]";
if (verifyPresent_FirstNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [MiddleNameTextBox]";
if (verifyPresent_MiddleNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [LastNameTextBox]";
if (verifyPresent_LastNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [GenderLabel]";
if (verifyPresent_GenderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [DuplicateKeyTextBox]";
if (verifyPresent_DuplicateKeyTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [GenderNoneLabel]";
if (verifyPresent_GenderNoneLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [FemaleLabel]";
if (verifyPresent_FemaleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [MaleLabel]";
if (verifyPresent_MaleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [NonBinaryLabel]";
if (verifyPresent_NonBinaryLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [PreferNotToSayLabel]";
if (verifyPresent_PreferNotToSayLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [OtherLabel]";
if (verifyPresent_OtherLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [UnknownLabel]";
if (verifyPresent_UnknownLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [DOBTextBox]";
if (verifyPresent_DOBTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [PHUTextBox]";
if (verifyPresent_PHUTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [HCNTextBox]";
if (verifyPresent_HCNTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [AddressSearchTextBox]";
if (verifyPresent_AddressSearchTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [StreetTextBox]";
if (verifyPresent_StreetTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [CityTextBox]";
if (verifyPresent_CityTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [ProvinceTextBox]";
if (verifyPresent_ProvinceTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [PostalCodeTextBox]";
if (verifyPresent_PostalCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [CountryTextBox]";
if (verifyPresent_CountryTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [HomePhoneTextBox]";
if (verifyPresent_HomePhoneTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [WorkPhoneExtTextBox]";
if (verifyPresent_WorkPhoneExtTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [MobileTextBox]";
if (verifyPresent_MobileTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [WorkPhoneTextBox]";
if (verifyPresent_WorkPhoneTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [FaxTextBox]";
if (verifyPresent_FaxTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [PreferredLanguageList]";
if (verifyPresent_PreferredLanguageList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [SecondaryLanguageList]";
if (verifyPresent_SecondaryLanguageList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [PrimaryLanguageList]";
if (verifyPresent_PrimaryLanguageList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [HasProxyCheckBox]";
if (verifyPresent_HasProxyCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [ProxyNameTextBox]";
if (verifyPresent_ProxyNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [ProxyPhoneTextBox]";
if (verifyPresent_ProxyPhoneTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [RelationshipToClientList]";
if (verifyPresent_RelationshipToClientList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [ConsentLabel]";
if (verifyPresent_ConsentLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Client [PersonAccountLabel]";
if (verifyPresent_PersonAccountLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
