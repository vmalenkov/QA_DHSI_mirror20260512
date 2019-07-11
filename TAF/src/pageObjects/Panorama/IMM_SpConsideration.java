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

public class IMM_SpConsideration extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.IMM_SpConsideration";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = IMM_SpConsideration.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SpConsiderationsLabel")
private WebElement SpConsiderationsLabel;
private String defaultvalue_SpConsiderationsLabel = "Special Considerations";
public String defaultvalue_SpConsiderationsLabel (){
return defaultvalue_SpConsiderationsLabel;
}


@SearchWith (inPage = IMM_SpConsideration.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddButton")
private WebElement AddButton;

@SearchWith (inPage = IMM_SpConsideration.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddSpConsWindowLabel")
private WebElement AddSpConsWindowLabel;
private String defaultvalue_AddSpConsWindowLabel = "Add Special Consideration";
public String defaultvalue_AddSpConsWindowLabel (){
return defaultvalue_AddSpConsWindowLabel;
}


@SearchWith (inPage = IMM_SpConsideration.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReasonButton")
private WebElement ReasonButton;

@SearchWith (inPage = IMM_SpConsideration.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReasonLabel")
private WebElement ReasonLabel;

@SearchWith (inPage = IMM_SpConsideration.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AntigenButton")
private WebElement AntigenButton;

@SearchWith (inPage = IMM_SpConsideration.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AntigenLabel")
private WebElement AntigenLabel;

@SearchWith (inPage = IMM_SpConsideration.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CommentTextBox")
private WebElement CommentTextBox;

@SearchWith (inPage = IMM_SpConsideration.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ApplyButton")
private WebElement ApplyButton;

@SearchWith (inPage = IMM_SpConsideration.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectRadioButton")
private WebElement SelectRadioButton;

@SearchWith (inPage = IMM_SpConsideration.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = IMM_SpConsideration.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SpConsiderationsSavedLabel")
private WebElement SpConsiderationsSavedLabel;
private String defaultvalue_SpConsiderationsSavedLabel = "Special Considerations was successfully updated.";
public String defaultvalue_SpConsiderationsSavedLabel (){
return defaultvalue_SpConsiderationsSavedLabel;
}


public void click_SpConsiderationsLabel(Properties properties){
SpConsiderationsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SpConsiderationsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SpConsiderationsLabel).click(SpConsiderationsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SpConsiderationsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SpConsiderationsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SpConsiderationsLabel(){
return SpConsiderationsLabel.getText();
}

public void assertText_SpConsiderationsLabel(String expectedValue){
Assert.assertEquals(expectedValue, SpConsiderationsLabel.getText());
}

public boolean verifyText_SpConsiderationsLabel(String expectedValue){
if(SpConsiderationsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SpConsiderationsLabel(String attributeName, String expectedValue){
if(SpConsiderationsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SpConsiderationsLabel(WebDriver driver, Properties properties){
if (getElement_SpConsiderationsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_SpConsideration.PAGE, "SpConsiderationsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SpConsiderationsLabel(driver, properties)==null) return null;
}
SpConsiderationsLabel.isDisplayed();
return SpConsiderationsLabel;
}

public WebElement verifyEnabled_SpConsiderationsLabel(Properties properties) throws Exception {
try{
SpConsiderationsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SpConsiderationsLabel.isEnabled()) {
throw new Exception("SpConsiderationsLabel is not Enabled");
}
return SpConsiderationsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SpConsiderationsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_SpConsideration.PAGE, "SpConsiderationsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SpConsiderationsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SpConsiderationsLabel).perform();
SpConsiderationsLabel.click();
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
ObjectRepository.updateRepository(IMM_SpConsideration.PAGE, "AddButton");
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
return waitForObject(driver, properties, IMM_SpConsideration.PAGE, "AddButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddSpConsWindowLabel(Properties properties){
AddSpConsWindowLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddSpConsWindowLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddSpConsWindowLabel).click(AddSpConsWindowLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddSpConsWindowLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddSpConsWindowLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddSpConsWindowLabel(){
return AddSpConsWindowLabel.getText();
}

public void assertText_AddSpConsWindowLabel(String expectedValue){
Assert.assertEquals(expectedValue, AddSpConsWindowLabel.getText());
}

public boolean verifyText_AddSpConsWindowLabel(String expectedValue){
if(AddSpConsWindowLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddSpConsWindowLabel(String attributeName, String expectedValue){
if(AddSpConsWindowLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddSpConsWindowLabel(WebDriver driver, Properties properties){
if (getElement_AddSpConsWindowLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_SpConsideration.PAGE, "AddSpConsWindowLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddSpConsWindowLabel(driver, properties)==null) return null;
}
AddSpConsWindowLabel.isDisplayed();
return AddSpConsWindowLabel;
}

public WebElement verifyEnabled_AddSpConsWindowLabel(Properties properties) throws Exception {
try{
AddSpConsWindowLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddSpConsWindowLabel.isEnabled()) {
throw new Exception("AddSpConsWindowLabel is not Enabled");
}
return AddSpConsWindowLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddSpConsWindowLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_SpConsideration.PAGE, "AddSpConsWindowLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddSpConsWindowLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddSpConsWindowLabel).perform();
AddSpConsWindowLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonButton(Properties properties){
ReasonButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReasonButton).click(ReasonButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReasonButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReasonButton(String attributeName, String expectedValue){
if(ReasonButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReasonButton(WebDriver driver, Properties properties){
if (getElement_ReasonButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_SpConsideration.PAGE, "ReasonButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReasonButton(driver, properties)==null) return null;
}
ReasonButton.isDisplayed();
return ReasonButton;
}

public WebElement verifyEnabled_ReasonButton(Properties properties) throws Exception {
try{
ReasonButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReasonButton.isEnabled()) {
throw new Exception("ReasonButton is not Enabled");
}
return ReasonButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReasonButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_SpConsideration.PAGE, "ReasonButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReasonLabel(Properties properties){
ReasonLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReasonLabel).click(ReasonLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReasonLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReasonLabel(){
return ReasonLabel.getText();
}

public void assertText_ReasonLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReasonLabel.getText());
}

public boolean verifyText_ReasonLabel(String expectedValue){
if(ReasonLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReasonLabel(String attributeName, String expectedValue){
if(ReasonLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReasonLabel(WebDriver driver, Properties properties){
if (getElement_ReasonLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_SpConsideration.PAGE, "ReasonLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReasonLabel(driver, properties)==null) return null;
}
ReasonLabel.isDisplayed();
return ReasonLabel;
}

public WebElement verifyEnabled_ReasonLabel(Properties properties) throws Exception {
try{
ReasonLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReasonLabel.isEnabled()) {
throw new Exception("ReasonLabel is not Enabled");
}
return ReasonLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReasonLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_SpConsideration.PAGE, "ReasonLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReasonLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReasonLabel).perform();
ReasonLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AntigenButton(Properties properties){
AntigenButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AntigenButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AntigenButton).click(AntigenButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AntigenButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AntigenButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AntigenButton(String attributeName, String expectedValue){
if(AntigenButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AntigenButton(WebDriver driver, Properties properties){
if (getElement_AntigenButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_SpConsideration.PAGE, "AntigenButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AntigenButton(driver, properties)==null) return null;
}
AntigenButton.isDisplayed();
return AntigenButton;
}

public WebElement verifyEnabled_AntigenButton(Properties properties) throws Exception {
try{
AntigenButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AntigenButton.isEnabled()) {
throw new Exception("AntigenButton is not Enabled");
}
return AntigenButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AntigenButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_SpConsideration.PAGE, "AntigenButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AntigenLabel(Properties properties){
AntigenLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AntigenLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AntigenLabel).click(AntigenLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AntigenLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AntigenLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AntigenLabel(){
return AntigenLabel.getText();
}

public void assertText_AntigenLabel(String expectedValue){
Assert.assertEquals(expectedValue, AntigenLabel.getText());
}

public boolean verifyText_AntigenLabel(String expectedValue){
if(AntigenLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AntigenLabel(String attributeName, String expectedValue){
if(AntigenLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AntigenLabel(WebDriver driver, Properties properties){
if (getElement_AntigenLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_SpConsideration.PAGE, "AntigenLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AntigenLabel(driver, properties)==null) return null;
}
AntigenLabel.isDisplayed();
return AntigenLabel;
}

public WebElement verifyEnabled_AntigenLabel(Properties properties) throws Exception {
try{
AntigenLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AntigenLabel.isEnabled()) {
throw new Exception("AntigenLabel is not Enabled");
}
return AntigenLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AntigenLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_SpConsideration.PAGE, "AntigenLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AntigenLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AntigenLabel).perform();
AntigenLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CommentTextBox(String expectedValue, long millis) throws Exception {
CommentTextBox.clear();
if(expectedValue.trim().length()>0){
CommentTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CommentTextBox(Properties properties){
CommentTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CommentTextBox(Properties properties){
CommentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CommentTextBox(){
return CommentTextBox.getAttribute("value");
}

public void assertText_CommentTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CommentTextBox.getText());
}

public boolean verifyText_CommentTextBox(String expectedValue){
if(CommentTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CommentTextBox(String attributeName, String expectedValue){
if(CommentTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CommentTextBox(WebDriver driver, Properties properties){
if (getElement_CommentTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_SpConsideration.PAGE, "CommentTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CommentTextBox(driver, properties)==null) return null;
}
CommentTextBox.isDisplayed();
return CommentTextBox;
}

public WebElement verifyEnabled_CommentTextBox(Properties properties) throws Exception {
try{
CommentTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CommentTextBox.isEnabled()) {
throw new Exception("CommentTextBox is not Enabled");
}
return CommentTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CommentTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_SpConsideration.PAGE, "CommentTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CommentTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CommentTextBox).perform();
CommentTextBox.click();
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
ObjectRepository.updateRepository(IMM_SpConsideration.PAGE, "ApplyButton");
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
return waitForObject(driver, properties, IMM_SpConsideration.PAGE, "ApplyButton");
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
ObjectRepository.updateRepository(IMM_SpConsideration.PAGE, "SelectRadioButton");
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
return waitForObject(driver, properties, IMM_SpConsideration.PAGE, "SelectRadioButton");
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
ObjectRepository.updateRepository(IMM_SpConsideration.PAGE, "SaveButton");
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
return waitForObject(driver, properties, IMM_SpConsideration.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SpConsiderationsSavedLabel(Properties properties){
SpConsiderationsSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SpConsiderationsSavedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SpConsiderationsSavedLabel).click(SpConsiderationsSavedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SpConsiderationsSavedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SpConsiderationsSavedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SpConsiderationsSavedLabel(){
return SpConsiderationsSavedLabel.getText();
}

public void assertText_SpConsiderationsSavedLabel(String expectedValue){
Assert.assertEquals(expectedValue, SpConsiderationsSavedLabel.getText());
}

public boolean verifyText_SpConsiderationsSavedLabel(String expectedValue){
if(SpConsiderationsSavedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SpConsiderationsSavedLabel(String attributeName, String expectedValue){
if(SpConsiderationsSavedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SpConsiderationsSavedLabel(WebDriver driver, Properties properties){
if (getElement_SpConsiderationsSavedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_SpConsideration.PAGE, "SpConsiderationsSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SpConsiderationsSavedLabel(driver, properties)==null) return null;
}
SpConsiderationsSavedLabel.isDisplayed();
return SpConsiderationsSavedLabel;
}

public WebElement verifyEnabled_SpConsiderationsSavedLabel(Properties properties) throws Exception {
try{
SpConsiderationsSavedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SpConsiderationsSavedLabel.isEnabled()) {
throw new Exception("SpConsiderationsSavedLabel is not Enabled");
}
return SpConsiderationsSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SpConsiderationsSavedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_SpConsideration.PAGE, "SpConsiderationsSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SpConsiderationsSavedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SpConsiderationsSavedLabel).perform();
SpConsiderationsSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "IMM_SpConsideration [SpConsiderationsLabel]";
if (verifyPresent_SpConsiderationsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_SpConsideration [AddButton]";
if (verifyPresent_AddButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_SpConsideration [AddSpConsWindowLabel]";
if (verifyPresent_AddSpConsWindowLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_SpConsideration [ReasonButton]";
if (verifyPresent_ReasonButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_SpConsideration [ReasonLabel]";
if (verifyPresent_ReasonLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_SpConsideration [AntigenButton]";
if (verifyPresent_AntigenButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_SpConsideration [AntigenLabel]";
if (verifyPresent_AntigenLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_SpConsideration [CommentTextBox]";
if (verifyPresent_CommentTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_SpConsideration [ApplyButton]";
if (verifyPresent_ApplyButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_SpConsideration [SelectRadioButton]";
if (verifyPresent_SelectRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_SpConsideration [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_SpConsideration [SpConsiderationsSavedLabel]";
if (verifyPresent_SpConsiderationsSavedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
