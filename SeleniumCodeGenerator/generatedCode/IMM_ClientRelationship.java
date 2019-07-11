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

public class IMM_ClientRelationship extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.IMM_ClientRelationship";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = IMM_ClientRelationship.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientRelationshipsLabel")
private WebElement ClientRelationshipsLabel;
private String defaultvalue_ClientRelationshipsLabel = "Client Relationships";
public String defaultvalue_ClientRelationshipsLabel (){
return defaultvalue_ClientRelationshipsLabel;
}


@SearchWith (inPage = IMM_ClientRelationship.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddButton")
private WebElement AddButton;

@SearchWith (inPage = IMM_ClientRelationship.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddRelationshipsLabel")
private WebElement AddRelationshipsLabel;
private String defaultvalue_AddRelationshipsLabel = "Add Relationship";
public String defaultvalue_AddRelationshipsLabel (){
return defaultvalue_AddRelationshipsLabel;
}


@SearchWith (inPage = IMM_ClientRelationship.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RelationshipToButton")
private WebElement RelationshipToButton;

@SearchWith (inPage = IMM_ClientRelationship.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FatherLabel")
private WebElement FatherLabel;

@SearchWith (inPage = IMM_ClientRelationship.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RelationshipFromButton")
private WebElement RelationshipFromButton;

@SearchWith (inPage = IMM_ClientRelationship.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ChildLabel")
private WebElement ChildLabel;

@SearchWith (inPage = IMM_ClientRelationship.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EffectiveFromTextBox")
private WebElement EffectiveFromTextBox;

@SearchWith (inPage = IMM_ClientRelationship.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddNonIndexRadioButton")
private WebElement AddNonIndexRadioButton;

@SearchWith (inPage = IMM_ClientRelationship.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastNameTextBox")
private WebElement LastNameTextBox;

@SearchWith (inPage = IMM_ClientRelationship.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstNameTextBox")
private WebElement FirstNameTextBox;

@SearchWith (inPage = IMM_ClientRelationship.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ApplyButton")
private WebElement ApplyButton;

@SearchWith (inPage = IMM_ClientRelationship.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectRadioButton")
private WebElement SelectRadioButton;

@SearchWith (inPage = IMM_ClientRelationship.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = IMM_ClientRelationship.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RelationshipSavedLabel")
private WebElement RelationshipSavedLabel;
private String defaultvalue_RelationshipSavedLabel = "Client Relationships was successfully updated.";
public String defaultvalue_RelationshipSavedLabel (){
return defaultvalue_RelationshipSavedLabel;
}


public void click_ClientRelationshipsLabel(Properties properties){
ClientRelationshipsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientRelationshipsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientRelationshipsLabel).click(ClientRelationshipsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientRelationshipsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientRelationshipsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientRelationshipsLabel(){
return ClientRelationshipsLabel.getText();
}

public void assertText_ClientRelationshipsLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientRelationshipsLabel.getText());
}

public boolean verifyText_ClientRelationshipsLabel(String expectedValue){
if(ClientRelationshipsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientRelationshipsLabel(String attributeName, String expectedValue){
if(ClientRelationshipsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientRelationshipsLabel(WebDriver driver, Properties properties){
if (getElement_ClientRelationshipsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientRelationship.PAGE, "ClientRelationshipsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientRelationshipsLabel(driver, properties)==null) return null;
}
ClientRelationshipsLabel.isDisplayed();
return ClientRelationshipsLabel;
}

public WebElement verifyEnabled_ClientRelationshipsLabel(Properties properties) throws Exception {
try{
ClientRelationshipsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientRelationshipsLabel.isEnabled()) {
throw new Exception("ClientRelationshipsLabel is not Enabled");
}
return ClientRelationshipsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientRelationshipsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientRelationship.PAGE, "ClientRelationshipsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientRelationshipsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientRelationshipsLabel).perform();
ClientRelationshipsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddButton(Properties properties){
AddButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddButton).click(AddButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddButton(String attributeName, String expectedValue){
if(AddButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddButton(WebDriver driver, Properties properties){
if (getElement_AddButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientRelationship.PAGE, "AddButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddButton(driver, properties)==null) return null;
}
AddButton.isDisplayed();
return AddButton;
}

public WebElement verifyEnabled_AddButton(Properties properties) throws Exception {
try{
AddButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddButton.isEnabled()) {
throw new Exception("AddButton is not Enabled");
}
return AddButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientRelationship.PAGE, "AddButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddRelationshipsLabel(Properties properties){
AddRelationshipsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddRelationshipsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddRelationshipsLabel).click(AddRelationshipsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddRelationshipsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddRelationshipsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddRelationshipsLabel(){
return AddRelationshipsLabel.getText();
}

public void assertText_AddRelationshipsLabel(String expectedValue){
Assert.assertEquals(expectedValue, AddRelationshipsLabel.getText());
}

public boolean verifyText_AddRelationshipsLabel(String expectedValue){
if(AddRelationshipsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddRelationshipsLabel(String attributeName, String expectedValue){
if(AddRelationshipsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddRelationshipsLabel(WebDriver driver, Properties properties){
if (getElement_AddRelationshipsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientRelationship.PAGE, "AddRelationshipsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddRelationshipsLabel(driver, properties)==null) return null;
}
AddRelationshipsLabel.isDisplayed();
return AddRelationshipsLabel;
}

public WebElement verifyEnabled_AddRelationshipsLabel(Properties properties) throws Exception {
try{
AddRelationshipsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddRelationshipsLabel.isEnabled()) {
throw new Exception("AddRelationshipsLabel is not Enabled");
}
return AddRelationshipsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddRelationshipsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientRelationship.PAGE, "AddRelationshipsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddRelationshipsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddRelationshipsLabel).perform();
AddRelationshipsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipToButton(Properties properties){
RelationshipToButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipToButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RelationshipToButton).click(RelationshipToButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipToButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RelationshipToButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RelationshipToButton(String attributeName, String expectedValue){
if(RelationshipToButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RelationshipToButton(WebDriver driver, Properties properties){
if (getElement_RelationshipToButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientRelationship.PAGE, "RelationshipToButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RelationshipToButton(driver, properties)==null) return null;
}
RelationshipToButton.isDisplayed();
return RelationshipToButton;
}

public WebElement verifyEnabled_RelationshipToButton(Properties properties) throws Exception {
try{
RelationshipToButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RelationshipToButton.isEnabled()) {
throw new Exception("RelationshipToButton is not Enabled");
}
return RelationshipToButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RelationshipToButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientRelationship.PAGE, "RelationshipToButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FatherLabel(Properties properties){
FatherLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FatherLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FatherLabel).click(FatherLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FatherLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FatherLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FatherLabel(){
return FatherLabel.getText();
}

public void assertText_FatherLabel(String expectedValue){
Assert.assertEquals(expectedValue, FatherLabel.getText());
}

public boolean verifyText_FatherLabel(String expectedValue){
if(FatherLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FatherLabel(String attributeName, String expectedValue){
if(FatherLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FatherLabel(WebDriver driver, Properties properties){
if (getElement_FatherLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientRelationship.PAGE, "FatherLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FatherLabel(driver, properties)==null) return null;
}
FatherLabel.isDisplayed();
return FatherLabel;
}

public WebElement verifyEnabled_FatherLabel(Properties properties) throws Exception {
try{
FatherLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FatherLabel.isEnabled()) {
throw new Exception("FatherLabel is not Enabled");
}
return FatherLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FatherLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientRelationship.PAGE, "FatherLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FatherLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FatherLabel).perform();
FatherLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipFromButton(Properties properties){
RelationshipFromButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipFromButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RelationshipFromButton).click(RelationshipFromButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipFromButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RelationshipFromButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RelationshipFromButton(String attributeName, String expectedValue){
if(RelationshipFromButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RelationshipFromButton(WebDriver driver, Properties properties){
if (getElement_RelationshipFromButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientRelationship.PAGE, "RelationshipFromButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RelationshipFromButton(driver, properties)==null) return null;
}
RelationshipFromButton.isDisplayed();
return RelationshipFromButton;
}

public WebElement verifyEnabled_RelationshipFromButton(Properties properties) throws Exception {
try{
RelationshipFromButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RelationshipFromButton.isEnabled()) {
throw new Exception("RelationshipFromButton is not Enabled");
}
return RelationshipFromButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RelationshipFromButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientRelationship.PAGE, "RelationshipFromButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ChildLabel(Properties properties){
ChildLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChildLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ChildLabel).click(ChildLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChildLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ChildLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ChildLabel(){
return ChildLabel.getText();
}

public void assertText_ChildLabel(String expectedValue){
Assert.assertEquals(expectedValue, ChildLabel.getText());
}

public boolean verifyText_ChildLabel(String expectedValue){
if(ChildLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ChildLabel(String attributeName, String expectedValue){
if(ChildLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ChildLabel(WebDriver driver, Properties properties){
if (getElement_ChildLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientRelationship.PAGE, "ChildLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ChildLabel(driver, properties)==null) return null;
}
ChildLabel.isDisplayed();
return ChildLabel;
}

public WebElement verifyEnabled_ChildLabel(Properties properties) throws Exception {
try{
ChildLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ChildLabel.isEnabled()) {
throw new Exception("ChildLabel is not Enabled");
}
return ChildLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ChildLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientRelationship.PAGE, "ChildLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ChildLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ChildLabel).perform();
ChildLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveFromTextBox(String expectedValue, long millis) throws Exception {
EffectiveFromTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveFromTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveFromTextBox(Properties properties){
EffectiveFromTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveFromTextBox(Properties properties){
EffectiveFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveFromTextBox(){
return EffectiveFromTextBox.getAttribute("value");
}

public void assertText_EffectiveFromTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveFromTextBox.getText());
}

public boolean verifyText_EffectiveFromTextBox(String expectedValue){
if(EffectiveFromTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveFromTextBox(String attributeName, String expectedValue){
if(EffectiveFromTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveFromTextBox(WebDriver driver, Properties properties){
if (getElement_EffectiveFromTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientRelationship.PAGE, "EffectiveFromTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EffectiveFromTextBox(driver, properties)==null) return null;
}
EffectiveFromTextBox.isDisplayed();
return EffectiveFromTextBox;
}

public WebElement verifyEnabled_EffectiveFromTextBox(Properties properties) throws Exception {
try{
EffectiveFromTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EffectiveFromTextBox.isEnabled()) {
throw new Exception("EffectiveFromTextBox is not Enabled");
}
return EffectiveFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EffectiveFromTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientRelationship.PAGE, "EffectiveFromTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveFromTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveFromTextBox).perform();
EffectiveFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddNonIndexRadioButton(String attributeName, String expectedValue){
if(AddNonIndexRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddNonIndexRadioButton(WebDriver driver, Properties properties){
if (getElement_AddNonIndexRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientRelationship.PAGE, "AddNonIndexRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddNonIndexRadioButton(driver, properties)==null) return null;
}
AddNonIndexRadioButton.isDisplayed();
return AddNonIndexRadioButton;
}

public WebElement verifyEnabled_AddNonIndexRadioButton(Properties properties) throws Exception {
try{
AddNonIndexRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddNonIndexRadioButton.isEnabled()) {
throw new Exception("AddNonIndexRadioButton is not Enabled");
}
return AddNonIndexRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddNonIndexRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientRelationship.PAGE, "AddNonIndexRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AddNonIndexRadioButton(Properties properties){
if(!AddNonIndexRadioButton.isSelected()){
AddNonIndexRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_AddNonIndexRadioButton(){
return AddNonIndexRadioButton.isSelected();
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
ObjectRepository.updateRepository(IMM_ClientRelationship.PAGE, "LastNameTextBox");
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
return waitForObject(driver, properties, IMM_ClientRelationship.PAGE, "LastNameTextBox");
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
ObjectRepository.updateRepository(IMM_ClientRelationship.PAGE, "FirstNameTextBox");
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
return waitForObject(driver, properties, IMM_ClientRelationship.PAGE, "FirstNameTextBox");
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

public void click_ApplyButton(Properties properties){
ApplyButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ApplyButton).click(ApplyButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplyButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyButton(String attributeName, String expectedValue){
if(ApplyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyButton(WebDriver driver, Properties properties){
if (getElement_ApplyButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientRelationship.PAGE, "ApplyButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ApplyButton(driver, properties)==null) return null;
}
ApplyButton.isDisplayed();
return ApplyButton;
}

public WebElement verifyEnabled_ApplyButton(Properties properties) throws Exception {
try{
ApplyButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ApplyButton.isEnabled()) {
throw new Exception("ApplyButton is not Enabled");
}
return ApplyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApplyButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientRelationship.PAGE, "ApplyButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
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
ObjectRepository.updateRepository(IMM_ClientRelationship.PAGE, "SelectRadioButton");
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
return waitForObject(driver, properties, IMM_ClientRelationship.PAGE, "SelectRadioButton");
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
ObjectRepository.updateRepository(IMM_ClientRelationship.PAGE, "SaveButton");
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
return waitForObject(driver, properties, IMM_ClientRelationship.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RelationshipSavedLabel(Properties properties){
RelationshipSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipSavedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RelationshipSavedLabel).click(RelationshipSavedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipSavedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RelationshipSavedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RelationshipSavedLabel(){
return RelationshipSavedLabel.getText();
}

public void assertText_RelationshipSavedLabel(String expectedValue){
Assert.assertEquals(expectedValue, RelationshipSavedLabel.getText());
}

public boolean verifyText_RelationshipSavedLabel(String expectedValue){
if(RelationshipSavedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RelationshipSavedLabel(String attributeName, String expectedValue){
if(RelationshipSavedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RelationshipSavedLabel(WebDriver driver, Properties properties){
if (getElement_RelationshipSavedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientRelationship.PAGE, "RelationshipSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RelationshipSavedLabel(driver, properties)==null) return null;
}
RelationshipSavedLabel.isDisplayed();
return RelationshipSavedLabel;
}

public WebElement verifyEnabled_RelationshipSavedLabel(Properties properties) throws Exception {
try{
RelationshipSavedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RelationshipSavedLabel.isEnabled()) {
throw new Exception("RelationshipSavedLabel is not Enabled");
}
return RelationshipSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RelationshipSavedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientRelationship.PAGE, "RelationshipSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RelationshipSavedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RelationshipSavedLabel).perform();
RelationshipSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "IMM_ClientRelationship [ClientRelationshipsLabel]";
if (verifyPresent_ClientRelationshipsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [AddButton]";
if (verifyPresent_AddButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [AddRelationshipsLabel]";
if (verifyPresent_AddRelationshipsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [RelationshipToButton]";
if (verifyPresent_RelationshipToButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [FatherLabel]";
if (verifyPresent_FatherLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [RelationshipFromButton]";
if (verifyPresent_RelationshipFromButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [ChildLabel]";
if (verifyPresent_ChildLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [EffectiveFromTextBox]";
if (verifyPresent_EffectiveFromTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [AddNonIndexRadioButton]";
if (verifyPresent_AddNonIndexRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [LastNameTextBox]";
if (verifyPresent_LastNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [FirstNameTextBox]";
if (verifyPresent_FirstNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [ApplyButton]";
if (verifyPresent_ApplyButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [SelectRadioButton]";
if (verifyPresent_SelectRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [RelationshipSavedLabel]";
if (verifyPresent_RelationshipSavedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
