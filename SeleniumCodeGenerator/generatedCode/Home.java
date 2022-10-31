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

public class Home extends  pageObjects.BasePage {

public static final String PAGE = "Covax.Home";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_Covax.json";

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UserNameTextBox")
private WebElement UserNameTextBox;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PasswordTextBox")
private WebElement PasswordTextBox;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LogInButton")
private WebElement LogInButton;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AcceptPolicyButton")
private WebElement AcceptPolicyButton;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientSearchTitleLabel")
private WebElement ClientSearchTitleLabel;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTextBox")
private WebElement SearchTextBox;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientNameLink")
private WebElement ClientNameLink;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RelatedLabel")
private WebElement RelatedLabel;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SociodemographicDataLabel")
private WebElement SociodemographicDataLabel;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FilesLabel")
private WebElement FilesLabel;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PersonHistoryLabel")
private WebElement PersonHistoryLabel;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "JobsLabel")
private WebElement JobsLabel;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "JobStatusLabel")
private WebElement JobStatusLabel;

@SearchWith (inPage = Home.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RefreshButton")
private WebElement RefreshButton;

public void fill_UserNameTextBox(String expectedValue, long millis) throws Exception {
UserNameTextBox.clear();
if(expectedValue.trim().length()>0){
UserNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_UserNameTextBox(Properties properties){
UserNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UserNameTextBox(Properties properties){
UserNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_UserNameTextBox(){
return UserNameTextBox.getAttribute("value");
}

public void assertText_UserNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, UserNameTextBox.getText());
}

public boolean verifyText_UserNameTextBox(String expectedValue){
if(UserNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UserNameTextBox(String attributeName, String expectedValue){
if(UserNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UserNameTextBox(WebDriver driver, Properties properties){
if (getElement_UserNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "UserNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UserNameTextBox(driver, properties)==null) return null;
}
UserNameTextBox.isDisplayed();
return UserNameTextBox;
}

public WebElement verifyEnabled_UserNameTextBox(Properties properties) throws Exception {
try{
UserNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UserNameTextBox.isEnabled()) {
throw new Exception("UserNameTextBox is not Enabled");
}
return UserNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UserNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "UserNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UserNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UserNameTextBox).perform();
UserNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PasswordTextBox(String expectedValue, long millis) throws Exception {
PasswordTextBox.clear();
if(expectedValue.trim().length()>0){
PasswordTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PasswordTextBox(Properties properties){
PasswordTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PasswordTextBox(Properties properties){
PasswordTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PasswordTextBox(){
return PasswordTextBox.getAttribute("value");
}

public void assertText_PasswordTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PasswordTextBox.getText());
}

public boolean verifyText_PasswordTextBox(String expectedValue){
if(PasswordTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PasswordTextBox(String attributeName, String expectedValue){
if(PasswordTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PasswordTextBox(WebDriver driver, Properties properties){
if (getElement_PasswordTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "PasswordTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PasswordTextBox(driver, properties)==null) return null;
}
PasswordTextBox.isDisplayed();
return PasswordTextBox;
}

public WebElement verifyEnabled_PasswordTextBox(Properties properties) throws Exception {
try{
PasswordTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PasswordTextBox.isEnabled()) {
throw new Exception("PasswordTextBox is not Enabled");
}
return PasswordTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PasswordTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "PasswordTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PasswordTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PasswordTextBox).perform();
PasswordTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LogInButton(Properties properties){
LogInButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LogInButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LogInButton).click(LogInButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LogInButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LogInButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LogInButton(String attributeName, String expectedValue){
if(LogInButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LogInButton(WebDriver driver, Properties properties){
if (getElement_LogInButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "LogInButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LogInButton(driver, properties)==null) return null;
}
LogInButton.isDisplayed();
return LogInButton;
}

public WebElement verifyEnabled_LogInButton(Properties properties) throws Exception {
try{
LogInButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LogInButton.isEnabled()) {
throw new Exception("LogInButton is not Enabled");
}
return LogInButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LogInButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "LogInButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AcceptPolicyButton(Properties properties){
AcceptPolicyButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AcceptPolicyButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AcceptPolicyButton).click(AcceptPolicyButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AcceptPolicyButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AcceptPolicyButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AcceptPolicyButton(String attributeName, String expectedValue){
if(AcceptPolicyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AcceptPolicyButton(WebDriver driver, Properties properties){
if (getElement_AcceptPolicyButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "AcceptPolicyButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AcceptPolicyButton(driver, properties)==null) return null;
}
AcceptPolicyButton.isDisplayed();
return AcceptPolicyButton;
}

public WebElement verifyEnabled_AcceptPolicyButton(Properties properties) throws Exception {
try{
AcceptPolicyButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AcceptPolicyButton.isEnabled()) {
throw new Exception("AcceptPolicyButton is not Enabled");
}
return AcceptPolicyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AcceptPolicyButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "AcceptPolicyButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClientSearchTitleLabel(Properties properties){
ClientSearchTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSearchTitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSearchTitleLabel).click(ClientSearchTitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSearchTitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientSearchTitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientSearchTitleLabel(){
return ClientSearchTitleLabel.getText();
}

public void assertText_ClientSearchTitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientSearchTitleLabel.getText());
}

public boolean verifyText_ClientSearchTitleLabel(String expectedValue){
if(ClientSearchTitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientSearchTitleLabel(String attributeName, String expectedValue){
if(ClientSearchTitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSearchTitleLabel(WebDriver driver, Properties properties){
if (getElement_ClientSearchTitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "ClientSearchTitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientSearchTitleLabel(driver, properties)==null) return null;
}
ClientSearchTitleLabel.isDisplayed();
return ClientSearchTitleLabel;
}

public WebElement verifyEnabled_ClientSearchTitleLabel(Properties properties) throws Exception {
try{
ClientSearchTitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientSearchTitleLabel.isEnabled()) {
throw new Exception("ClientSearchTitleLabel is not Enabled");
}
return ClientSearchTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSearchTitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "ClientSearchTitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientSearchTitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSearchTitleLabel).perform();
ClientSearchTitleLabel.click();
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
ObjectRepository.updateRepository(Home.PAGE, "SearchButton");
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
return waitForObject(driver, properties, Home.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_SearchTextBox(String expectedValue, long millis) throws Exception {
SearchTextBox.clear();
if(expectedValue.trim().length()>0){
SearchTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SearchTextBox(Properties properties){
SearchTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTextBox(Properties properties){
SearchTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchTextBox(){
return SearchTextBox.getAttribute("value");
}

public void assertText_SearchTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SearchTextBox.getText());
}

public boolean verifyText_SearchTextBox(String expectedValue){
if(SearchTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchTextBox(String attributeName, String expectedValue){
if(SearchTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchTextBox(WebDriver driver, Properties properties){
if (getElement_SearchTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "SearchTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchTextBox(driver, properties)==null) return null;
}
SearchTextBox.isDisplayed();
return SearchTextBox;
}

public WebElement verifyEnabled_SearchTextBox(Properties properties) throws Exception {
try{
SearchTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchTextBox.isEnabled()) {
throw new Exception("SearchTextBox is not Enabled");
}
return SearchTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "SearchTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTextBox).perform();
SearchTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientNameLink(Properties properties){
ClientNameLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientNameLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientNameLink).click(ClientNameLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientNameLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientNameLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientNameLink(){
return ClientNameLink.getText();
}

public void assertText_ClientNameLink(String expectedValue){
Assert.assertEquals(expectedValue, ClientNameLink.getText());
}

public boolean verifyText_ClientNameLink(String expectedValue){
if(ClientNameLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientNameLink(String attributeName, String expectedValue){
if(ClientNameLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientNameLink(WebDriver driver, Properties properties){
if (getElement_ClientNameLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "ClientNameLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientNameLink(driver, properties)==null) return null;
}
ClientNameLink.isDisplayed();
return ClientNameLink;
}

public WebElement verifyEnabled_ClientNameLink(Properties properties) throws Exception {
try{
ClientNameLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientNameLink.isEnabled()) {
throw new Exception("ClientNameLink is not Enabled");
}
return ClientNameLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientNameLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "ClientNameLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientNameLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientNameLink).perform();
ClientNameLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelatedLabel(Properties properties){
RelatedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelatedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RelatedLabel).click(RelatedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelatedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RelatedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RelatedLabel(){
return RelatedLabel.getText();
}

public void assertText_RelatedLabel(String expectedValue){
Assert.assertEquals(expectedValue, RelatedLabel.getText());
}

public boolean verifyText_RelatedLabel(String expectedValue){
if(RelatedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RelatedLabel(String attributeName, String expectedValue){
if(RelatedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RelatedLabel(WebDriver driver, Properties properties){
if (getElement_RelatedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "RelatedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RelatedLabel(driver, properties)==null) return null;
}
RelatedLabel.isDisplayed();
return RelatedLabel;
}

public WebElement verifyEnabled_RelatedLabel(Properties properties) throws Exception {
try{
RelatedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RelatedLabel.isEnabled()) {
throw new Exception("RelatedLabel is not Enabled");
}
return RelatedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RelatedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "RelatedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RelatedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RelatedLabel).perform();
RelatedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SociodemographicDataLabel(Properties properties){
SociodemographicDataLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SociodemographicDataLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SociodemographicDataLabel).click(SociodemographicDataLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SociodemographicDataLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SociodemographicDataLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SociodemographicDataLabel(){
return SociodemographicDataLabel.getText();
}

public void assertText_SociodemographicDataLabel(String expectedValue){
Assert.assertEquals(expectedValue, SociodemographicDataLabel.getText());
}

public boolean verifyText_SociodemographicDataLabel(String expectedValue){
if(SociodemographicDataLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SociodemographicDataLabel(String attributeName, String expectedValue){
if(SociodemographicDataLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SociodemographicDataLabel(WebDriver driver, Properties properties){
if (getElement_SociodemographicDataLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "SociodemographicDataLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SociodemographicDataLabel(driver, properties)==null) return null;
}
SociodemographicDataLabel.isDisplayed();
return SociodemographicDataLabel;
}

public WebElement verifyEnabled_SociodemographicDataLabel(Properties properties) throws Exception {
try{
SociodemographicDataLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SociodemographicDataLabel.isEnabled()) {
throw new Exception("SociodemographicDataLabel is not Enabled");
}
return SociodemographicDataLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SociodemographicDataLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "SociodemographicDataLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SociodemographicDataLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SociodemographicDataLabel).perform();
SociodemographicDataLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FilesLabel(Properties properties){
FilesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FilesLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FilesLabel).click(FilesLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FilesLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FilesLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FilesLabel(){
return FilesLabel.getText();
}

public void assertText_FilesLabel(String expectedValue){
Assert.assertEquals(expectedValue, FilesLabel.getText());
}

public boolean verifyText_FilesLabel(String expectedValue){
if(FilesLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FilesLabel(String attributeName, String expectedValue){
if(FilesLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FilesLabel(WebDriver driver, Properties properties){
if (getElement_FilesLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "FilesLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FilesLabel(driver, properties)==null) return null;
}
FilesLabel.isDisplayed();
return FilesLabel;
}

public WebElement verifyEnabled_FilesLabel(Properties properties) throws Exception {
try{
FilesLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FilesLabel.isEnabled()) {
throw new Exception("FilesLabel is not Enabled");
}
return FilesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FilesLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "FilesLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FilesLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FilesLabel).perform();
FilesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PersonHistoryLabel(Properties properties){
PersonHistoryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PersonHistoryLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PersonHistoryLabel).click(PersonHistoryLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PersonHistoryLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PersonHistoryLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PersonHistoryLabel(){
return PersonHistoryLabel.getText();
}

public void assertText_PersonHistoryLabel(String expectedValue){
Assert.assertEquals(expectedValue, PersonHistoryLabel.getText());
}

public boolean verifyText_PersonHistoryLabel(String expectedValue){
if(PersonHistoryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PersonHistoryLabel(String attributeName, String expectedValue){
if(PersonHistoryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PersonHistoryLabel(WebDriver driver, Properties properties){
if (getElement_PersonHistoryLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "PersonHistoryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PersonHistoryLabel(driver, properties)==null) return null;
}
PersonHistoryLabel.isDisplayed();
return PersonHistoryLabel;
}

public WebElement verifyEnabled_PersonHistoryLabel(Properties properties) throws Exception {
try{
PersonHistoryLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PersonHistoryLabel.isEnabled()) {
throw new Exception("PersonHistoryLabel is not Enabled");
}
return PersonHistoryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PersonHistoryLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "PersonHistoryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PersonHistoryLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PersonHistoryLabel).perform();
PersonHistoryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_JobsLabel(Properties properties){
JobsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_JobsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(JobsLabel).click(JobsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_JobsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", JobsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_JobsLabel(){
return JobsLabel.getText();
}

public void assertText_JobsLabel(String expectedValue){
Assert.assertEquals(expectedValue, JobsLabel.getText());
}

public boolean verifyText_JobsLabel(String expectedValue){
if(JobsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_JobsLabel(String attributeName, String expectedValue){
if(JobsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_JobsLabel(WebDriver driver, Properties properties){
if (getElement_JobsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "JobsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_JobsLabel(driver, properties)==null) return null;
}
JobsLabel.isDisplayed();
return JobsLabel;
}

public WebElement verifyEnabled_JobsLabel(Properties properties) throws Exception {
try{
JobsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!JobsLabel.isEnabled()) {
throw new Exception("JobsLabel is not Enabled");
}
return JobsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_JobsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "JobsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_JobsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(JobsLabel).perform();
JobsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_JobStatusLabel(Properties properties){
JobStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_JobStatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(JobStatusLabel).click(JobStatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_JobStatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", JobStatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_JobStatusLabel(){
return JobStatusLabel.getText();
}

public void assertText_JobStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, JobStatusLabel.getText());
}

public boolean verifyText_JobStatusLabel(String expectedValue){
if(JobStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_JobStatusLabel(String attributeName, String expectedValue){
if(JobStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_JobStatusLabel(WebDriver driver, Properties properties){
if (getElement_JobStatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "JobStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_JobStatusLabel(driver, properties)==null) return null;
}
JobStatusLabel.isDisplayed();
return JobStatusLabel;
}

public WebElement verifyEnabled_JobStatusLabel(Properties properties) throws Exception {
try{
JobStatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!JobStatusLabel.isEnabled()) {
throw new Exception("JobStatusLabel is not Enabled");
}
return JobStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_JobStatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "JobStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_JobStatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(JobStatusLabel).perform();
JobStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RefreshButton(Properties properties){
RefreshButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RefreshButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RefreshButton).click(RefreshButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RefreshButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RefreshButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RefreshButton(String attributeName, String expectedValue){
if(RefreshButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RefreshButton(WebDriver driver, Properties properties){
if (getElement_RefreshButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Home.PAGE, "RefreshButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RefreshButton(driver, properties)==null) return null;
}
RefreshButton.isDisplayed();
return RefreshButton;
}

public WebElement verifyEnabled_RefreshButton(Properties properties) throws Exception {
try{
RefreshButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RefreshButton.isEnabled()) {
throw new Exception("RefreshButton is not Enabled");
}
return RefreshButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RefreshButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Home.PAGE, "RefreshButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "Home [UserNameTextBox]";
if (verifyPresent_UserNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [PasswordTextBox]";
if (verifyPresent_PasswordTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [LogInButton]";
if (verifyPresent_LogInButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [AcceptPolicyButton]";
if (verifyPresent_AcceptPolicyButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [ClientSearchTitleLabel]";
if (verifyPresent_ClientSearchTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [SearchTextBox]";
if (verifyPresent_SearchTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [ClientNameLink]";
if (verifyPresent_ClientNameLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [RelatedLabel]";
if (verifyPresent_RelatedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [SociodemographicDataLabel]";
if (verifyPresent_SociodemographicDataLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [FilesLabel]";
if (verifyPresent_FilesLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [PersonHistoryLabel]";
if (verifyPresent_PersonHistoryLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [JobsLabel]";
if (verifyPresent_JobsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [JobStatusLabel]";
if (verifyPresent_JobStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Home [RefreshButton]";
if (verifyPresent_RefreshButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
