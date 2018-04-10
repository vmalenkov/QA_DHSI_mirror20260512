package pageObjects.Panorama;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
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


public void click_ClientRelationshipsLabel(){
ClientRelationshipsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientRelationshipsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientRelationshipsLabel).click(ClientRelationshipsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientRelationshipsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientRelationshipsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ClientRelationshipsLabel(){
if (getElement_ClientRelationshipsLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientRelationshipsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientRelationshipsLabel()==null) return null;
}
ClientRelationshipsLabel.isDisplayed();
return ClientRelationshipsLabel;
}

public WebElement verifyEnabled_ClientRelationshipsLabel() throws Exception {
try{
ClientRelationshipsLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientRelationshipsLabel.isEnabled()) {
throw new Exception("ClientRelationshipsLabel is not Enabled");
}
return ClientRelationshipsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientRelationshipsLabel(){
try{
return waitForObject(this.PAGE, "ClientRelationshipsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientRelationshipsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientRelationshipsLabel).perform();
ClientRelationshipsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddButton(){
AddButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddButton).click(AddButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddButton(String attributeName, String expectedValue){
if(AddButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddButton(){
if (getElement_AddButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AddButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AddButton()==null) return null;
}
AddButton.isDisplayed();
return AddButton;
}

public WebElement verifyEnabled_AddButton() throws Exception {
try{
AddButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AddButton.isEnabled()) {
throw new Exception("AddButton is not Enabled");
}
return AddButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddButton(){
try{
return waitForObject(this.PAGE, "AddButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddRelationshipsLabel(){
AddRelationshipsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddRelationshipsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddRelationshipsLabel).click(AddRelationshipsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddRelationshipsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddRelationshipsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_AddRelationshipsLabel(){
if (getElement_AddRelationshipsLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AddRelationshipsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AddRelationshipsLabel()==null) return null;
}
AddRelationshipsLabel.isDisplayed();
return AddRelationshipsLabel;
}

public WebElement verifyEnabled_AddRelationshipsLabel() throws Exception {
try{
AddRelationshipsLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AddRelationshipsLabel.isEnabled()) {
throw new Exception("AddRelationshipsLabel is not Enabled");
}
return AddRelationshipsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddRelationshipsLabel(){
try{
return waitForObject(this.PAGE, "AddRelationshipsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddRelationshipsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddRelationshipsLabel).perform();
AddRelationshipsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipToButton(){
RelationshipToButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipToButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RelationshipToButton).click(RelationshipToButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipToButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RelationshipToButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RelationshipToButton(String attributeName, String expectedValue){
if(RelationshipToButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RelationshipToButton(){
if (getElement_RelationshipToButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RelationshipToButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RelationshipToButton()==null) return null;
}
RelationshipToButton.isDisplayed();
return RelationshipToButton;
}

public WebElement verifyEnabled_RelationshipToButton() throws Exception {
try{
RelationshipToButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RelationshipToButton.isEnabled()) {
throw new Exception("RelationshipToButton is not Enabled");
}
return RelationshipToButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RelationshipToButton(){
try{
return waitForObject(this.PAGE, "RelationshipToButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FatherLabel(){
FatherLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FatherLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FatherLabel).click(FatherLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FatherLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FatherLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_FatherLabel(){
if (getElement_FatherLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "FatherLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_FatherLabel()==null) return null;
}
FatherLabel.isDisplayed();
return FatherLabel;
}

public WebElement verifyEnabled_FatherLabel() throws Exception {
try{
FatherLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!FatherLabel.isEnabled()) {
throw new Exception("FatherLabel is not Enabled");
}
return FatherLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FatherLabel(){
try{
return waitForObject(this.PAGE, "FatherLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FatherLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FatherLabel).perform();
FatherLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipFromButton(){
RelationshipFromButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipFromButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RelationshipFromButton).click(RelationshipFromButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipFromButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RelationshipFromButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RelationshipFromButton(String attributeName, String expectedValue){
if(RelationshipFromButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RelationshipFromButton(){
if (getElement_RelationshipFromButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RelationshipFromButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RelationshipFromButton()==null) return null;
}
RelationshipFromButton.isDisplayed();
return RelationshipFromButton;
}

public WebElement verifyEnabled_RelationshipFromButton() throws Exception {
try{
RelationshipFromButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RelationshipFromButton.isEnabled()) {
throw new Exception("RelationshipFromButton is not Enabled");
}
return RelationshipFromButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RelationshipFromButton(){
try{
return waitForObject(this.PAGE, "RelationshipFromButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ChildLabel(){
ChildLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ChildLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ChildLabel).click(ChildLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ChildLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ChildLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ChildLabel(){
if (getElement_ChildLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ChildLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ChildLabel()==null) return null;
}
ChildLabel.isDisplayed();
return ChildLabel;
}

public WebElement verifyEnabled_ChildLabel() throws Exception {
try{
ChildLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ChildLabel.isEnabled()) {
throw new Exception("ChildLabel is not Enabled");
}
return ChildLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ChildLabel(){
try{
return waitForObject(this.PAGE, "ChildLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ChildLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ChildLabel).perform();
ChildLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveFromTextBox(String expectedValue, long millis) throws Exception {
EffectiveFromTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveFromTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveFromTextBox(){
EffectiveFromTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveFromTextBox(){
EffectiveFromTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_EffectiveFromTextBox(){
if (getElement_EffectiveFromTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "EffectiveFromTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_EffectiveFromTextBox()==null) return null;
}
EffectiveFromTextBox.isDisplayed();
return EffectiveFromTextBox;
}

public WebElement verifyEnabled_EffectiveFromTextBox() throws Exception {
try{
EffectiveFromTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!EffectiveFromTextBox.isEnabled()) {
throw new Exception("EffectiveFromTextBox is not Enabled");
}
return EffectiveFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EffectiveFromTextBox(){
try{
return waitForObject(this.PAGE, "EffectiveFromTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveFromTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveFromTextBox).perform();
EffectiveFromTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddNonIndexRadioButton(String attributeName, String expectedValue){
if(AddNonIndexRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddNonIndexRadioButton(){
if (getElement_AddNonIndexRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AddNonIndexRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AddNonIndexRadioButton()==null) return null;
}
AddNonIndexRadioButton.isDisplayed();
return AddNonIndexRadioButton;
}

public WebElement verifyEnabled_AddNonIndexRadioButton() throws Exception {
try{
AddNonIndexRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AddNonIndexRadioButton.isEnabled()) {
throw new Exception("AddNonIndexRadioButton is not Enabled");
}
return AddNonIndexRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddNonIndexRadioButton(){
try{
return waitForObject(this.PAGE, "AddNonIndexRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AddNonIndexRadioButton(){
if(!AddNonIndexRadioButton.isSelected()){
AddNonIndexRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public  void clear_LastNameTextBox(){
LastNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastNameTextBox(){
LastNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_LastNameTextBox(){
if (getElement_LastNameTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "LastNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_LastNameTextBox()==null) return null;
}
LastNameTextBox.isDisplayed();
return LastNameTextBox;
}

public WebElement verifyEnabled_LastNameTextBox() throws Exception {
try{
LastNameTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LastNameTextBox.isEnabled()) {
throw new Exception("LastNameTextBox is not Enabled");
}
return LastNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastNameTextBox(){
try{
return waitForObject(this.PAGE, "LastNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LastNameTextBox).perform();
LastNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_FirstNameTextBox(String expectedValue, long millis) throws Exception {
FirstNameTextBox.clear();
if(expectedValue.trim().length()>0){
FirstNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_FirstNameTextBox(){
FirstNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameTextBox(){
FirstNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_FirstNameTextBox(){
if (getElement_FirstNameTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "FirstNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_FirstNameTextBox()==null) return null;
}
FirstNameTextBox.isDisplayed();
return FirstNameTextBox;
}

public WebElement verifyEnabled_FirstNameTextBox() throws Exception {
try{
FirstNameTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!FirstNameTextBox.isEnabled()) {
throw new Exception("FirstNameTextBox is not Enabled");
}
return FirstNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstNameTextBox(){
try{
return waitForObject(this.PAGE, "FirstNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameTextBox).perform();
FirstNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton(){
ApplyButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ApplyButton).click(ApplyButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplyButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyButton(String attributeName, String expectedValue){
if(ApplyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyButton(){
if (getElement_ApplyButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ApplyButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ApplyButton()==null) return null;
}
ApplyButton.isDisplayed();
return ApplyButton;
}

public WebElement verifyEnabled_ApplyButton() throws Exception {
try{
ApplyButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ApplyButton.isEnabled()) {
throw new Exception("ApplyButton is not Enabled");
}
return ApplyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApplyButton(){
try{
return waitForObject(this.PAGE, "ApplyButton");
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

public WebElement verifyPresent_SelectRadioButton(){
if (getElement_SelectRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SelectRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SelectRadioButton()==null) return null;
}
SelectRadioButton.isDisplayed();
return SelectRadioButton;
}

public WebElement verifyEnabled_SelectRadioButton() throws Exception {
try{
SelectRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SelectRadioButton.isEnabled()) {
throw new Exception("SelectRadioButton is not Enabled");
}
return SelectRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectRadioButton(){
try{
return waitForObject(this.PAGE, "SelectRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectRadioButton(){
if(!SelectRadioButton.isSelected()){
SelectRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectRadioButton(){
return SelectRadioButton.isSelected();
}

public void click_SaveButton(){
SaveButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveButton).click(SaveButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveButton(String attributeName, String expectedValue){
if(SaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveButton(){
if (getElement_SaveButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SaveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SaveButton()==null) return null;
}
SaveButton.isDisplayed();
return SaveButton;
}

public WebElement verifyEnabled_SaveButton() throws Exception {
try{
SaveButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SaveButton.isEnabled()) {
throw new Exception("SaveButton is not Enabled");
}
return SaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveButton(){
try{
return waitForObject(this.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RelationshipSavedLabel(){
RelationshipSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipSavedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RelationshipSavedLabel).click(RelationshipSavedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipSavedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RelationshipSavedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RelationshipSavedLabel(){
if (getElement_RelationshipSavedLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RelationshipSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RelationshipSavedLabel()==null) return null;
}
RelationshipSavedLabel.isDisplayed();
return RelationshipSavedLabel;
}

public WebElement verifyEnabled_RelationshipSavedLabel() throws Exception {
try{
RelationshipSavedLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RelationshipSavedLabel.isEnabled()) {
throw new Exception("RelationshipSavedLabel is not Enabled");
}
return RelationshipSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RelationshipSavedLabel(){
try{
return waitForObject(this.PAGE, "RelationshipSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RelationshipSavedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RelationshipSavedLabel).perform();
RelationshipSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "IMM_ClientRelationship [ClientRelationshipsLabel]";
if (verifyPresent_ClientRelationshipsLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [AddButton]";
if (verifyPresent_AddButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [AddRelationshipsLabel]";
if (verifyPresent_AddRelationshipsLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [RelationshipToButton]";
if (verifyPresent_RelationshipToButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [FatherLabel]";
if (verifyPresent_FatherLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [RelationshipFromButton]";
if (verifyPresent_RelationshipFromButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [ChildLabel]";
if (verifyPresent_ChildLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [EffectiveFromTextBox]";
if (verifyPresent_EffectiveFromTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [AddNonIndexRadioButton]";
if (verifyPresent_AddNonIndexRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [LastNameTextBox]";
if (verifyPresent_LastNameTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [FirstNameTextBox]";
if (verifyPresent_FirstNameTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [ApplyButton]";
if (verifyPresent_ApplyButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [SelectRadioButton]";
if (verifyPresent_SelectRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [SaveButton]";
if (verifyPresent_SaveButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientRelationship [RelationshipSavedLabel]";
if (verifyPresent_RelationshipSavedLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
