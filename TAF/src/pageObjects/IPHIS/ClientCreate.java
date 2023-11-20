package pageObjects.IPHIS;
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

public class ClientCreate extends  pageObjects.BasePage {

public static final String PAGE = "IPHIS.ClientCreate";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_IPHIS.json";

@SearchWith (inPage = ClientCreate.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewClient_LabelWebElement")
private WebElement NewClient_LabelWebElement;

@SearchWith (inPage = ClientCreate.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewClient_InfoWebElement")
private WebElement NewClient_InfoWebElement;

@SearchWith (inPage = ClientCreate.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HNTextBox")
private WebElement HNTextBox;

@SearchWith (inPage = ClientCreate.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HUDropDown")
private WebElement HUDropDown;

@SearchWith (inPage = ClientCreate.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LNTextBox")
private WebElement LNTextBox;

@SearchWith (inPage = ClientCreate.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FNTextBox")
private WebElement FNTextBox;

@SearchWith (inPage = ClientCreate.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DoBTextBox")
private WebElement DoBTextBox;

@SearchWith (inPage = ClientCreate.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenderDropDown")
private WebElement GenderDropDown;

@SearchWith (inPage = ClientCreate.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmAndOtherLink")
private WebElement ImmAndOtherLink;

@SearchWith (inPage = ClientCreate.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmFileNumTextBox")
private WebElement ImmFileNumTextBox;

@SearchWith (inPage = ClientCreate.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstNationsLink")
private WebElement FirstNationsLink;

@SearchWith (inPage = ClientCreate.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DIANDnumTextBox")
private WebElement DIANDnumTextBox;

@SearchWith (inPage = ClientCreate.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

public void click_NewClient_LabelWebElement(Properties properties){
NewClient_LabelWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NewClient_LabelWebElement(){
return NewClient_LabelWebElement.getText();
}

public void assertText_NewClient_LabelWebElement(String expectedValue){
Assert.assertEquals(expectedValue, NewClient_LabelWebElement.getText());
}

public boolean verifyText_NewClient_LabelWebElement(String expectedValue){
if(NewClient_LabelWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NewClient_LabelWebElement(String attributeName, String expectedValue){
if(NewClient_LabelWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewClient_LabelWebElement(WebDriver driver, Properties properties){
if (getElement_NewClient_LabelWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientCreate.PAGE, "NewClient_LabelWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewClient_LabelWebElement(driver, properties)==null) return null;
}
NewClient_LabelWebElement.isDisplayed();
return NewClient_LabelWebElement;
}

public WebElement verifyEnabled_NewClient_LabelWebElement(Properties properties) throws Exception {
try{
NewClient_LabelWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewClient_LabelWebElement.isEnabled()) {
throw new Exception("NewClient_LabelWebElement is not Enabled");
}
return NewClient_LabelWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewClient_LabelWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientCreate.PAGE, "NewClient_LabelWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NewClient_InfoWebElement(Properties properties){
NewClient_InfoWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NewClient_InfoWebElement(){
return NewClient_InfoWebElement.getText();
}

public void assertText_NewClient_InfoWebElement(String expectedValue){
Assert.assertEquals(expectedValue, NewClient_InfoWebElement.getText());
}

public boolean verifyText_NewClient_InfoWebElement(String expectedValue){
if(NewClient_InfoWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NewClient_InfoWebElement(String attributeName, String expectedValue){
if(NewClient_InfoWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewClient_InfoWebElement(WebDriver driver, Properties properties){
if (getElement_NewClient_InfoWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientCreate.PAGE, "NewClient_InfoWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewClient_InfoWebElement(driver, properties)==null) return null;
}
NewClient_InfoWebElement.isDisplayed();
return NewClient_InfoWebElement;
}

public WebElement verifyEnabled_NewClient_InfoWebElement(Properties properties) throws Exception {
try{
NewClient_InfoWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewClient_InfoWebElement.isEnabled()) {
throw new Exception("NewClient_InfoWebElement is not Enabled");
}
return NewClient_InfoWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewClient_InfoWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientCreate.PAGE, "NewClient_InfoWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_HNTextBox(String expectedValue, long millis) throws Exception {
HNTextBox.clear();
if(expectedValue.trim().length()>0){
HNTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HNTextBox(Properties properties){
HNTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HNTextBox(Properties properties){
HNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HNTextBox(){
return HNTextBox.getAttribute("value");
}

public void assertText_HNTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HNTextBox.getText());
}

public boolean verifyText_HNTextBox(String expectedValue){
if(HNTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HNTextBox(String attributeName, String expectedValue){
if(HNTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HNTextBox(WebDriver driver, Properties properties){
if (getElement_HNTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientCreate.PAGE, "HNTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HNTextBox(driver, properties)==null) return null;
}
HNTextBox.isDisplayed();
return HNTextBox;
}

public WebElement verifyEnabled_HNTextBox(Properties properties) throws Exception {
try{
HNTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HNTextBox.isEnabled()) {
throw new Exception("HNTextBox is not Enabled");
}
return HNTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HNTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientCreate.PAGE, "HNTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HNTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HNTextBox).perform();
HNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HUDropDown(String attributeName, String expectedValue){
if(HUDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HUDropDown(WebDriver driver, Properties properties){
if (getElement_HUDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientCreate.PAGE, "HUDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HUDropDown(driver, properties)==null) return null;
}
HUDropDown.isDisplayed();
return HUDropDown;
}

public WebElement verifyEnabled_HUDropDown(Properties properties) throws Exception {
try{
HUDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HUDropDown.isEnabled()) {
throw new Exception("HUDropDown is not Enabled");
}
return HUDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HUDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientCreate.PAGE, "HUDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HUDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (HUDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_HUDropDown(String inputdata, Properties properties){
new Select (HUDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_HUDropDown(){
return new Select (HUDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_HUDropDown(){
return new Select (HUDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_LNTextBox(String expectedValue, long millis) throws Exception {
LNTextBox.clear();
if(expectedValue.trim().length()>0){
LNTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LNTextBox(Properties properties){
LNTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LNTextBox(Properties properties){
LNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LNTextBox(){
return LNTextBox.getAttribute("value");
}

public void assertText_LNTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LNTextBox.getText());
}

public boolean verifyText_LNTextBox(String expectedValue){
if(LNTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LNTextBox(String attributeName, String expectedValue){
if(LNTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LNTextBox(WebDriver driver, Properties properties){
if (getElement_LNTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientCreate.PAGE, "LNTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LNTextBox(driver, properties)==null) return null;
}
LNTextBox.isDisplayed();
return LNTextBox;
}

public WebElement verifyEnabled_LNTextBox(Properties properties) throws Exception {
try{
LNTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LNTextBox.isEnabled()) {
throw new Exception("LNTextBox is not Enabled");
}
return LNTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LNTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientCreate.PAGE, "LNTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LNTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LNTextBox).perform();
LNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_FNTextBox(String expectedValue, long millis) throws Exception {
FNTextBox.clear();
if(expectedValue.trim().length()>0){
FNTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_FNTextBox(Properties properties){
FNTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FNTextBox(Properties properties){
FNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FNTextBox(){
return FNTextBox.getAttribute("value");
}

public void assertText_FNTextBox(String expectedValue){
Assert.assertEquals(expectedValue, FNTextBox.getText());
}

public boolean verifyText_FNTextBox(String expectedValue){
if(FNTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FNTextBox(String attributeName, String expectedValue){
if(FNTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FNTextBox(WebDriver driver, Properties properties){
if (getElement_FNTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientCreate.PAGE, "FNTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FNTextBox(driver, properties)==null) return null;
}
FNTextBox.isDisplayed();
return FNTextBox;
}

public WebElement verifyEnabled_FNTextBox(Properties properties) throws Exception {
try{
FNTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FNTextBox.isEnabled()) {
throw new Exception("FNTextBox is not Enabled");
}
return FNTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FNTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientCreate.PAGE, "FNTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FNTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FNTextBox).perform();
FNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DoBTextBox(String expectedValue, long millis) throws Exception {
DoBTextBox.clear();
if(expectedValue.trim().length()>0){
DoBTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DoBTextBox(Properties properties){
DoBTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DoBTextBox(Properties properties){
DoBTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DoBTextBox(){
return DoBTextBox.getAttribute("value");
}

public void assertText_DoBTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DoBTextBox.getText());
}

public boolean verifyText_DoBTextBox(String expectedValue){
if(DoBTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DoBTextBox(String attributeName, String expectedValue){
if(DoBTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DoBTextBox(WebDriver driver, Properties properties){
if (getElement_DoBTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientCreate.PAGE, "DoBTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DoBTextBox(driver, properties)==null) return null;
}
DoBTextBox.isDisplayed();
return DoBTextBox;
}

public WebElement verifyEnabled_DoBTextBox(Properties properties) throws Exception {
try{
DoBTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DoBTextBox.isEnabled()) {
throw new Exception("DoBTextBox is not Enabled");
}
return DoBTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DoBTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientCreate.PAGE, "DoBTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DoBTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DoBTextBox).perform();
DoBTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenderDropDown(String attributeName, String expectedValue){
if(GenderDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenderDropDown(WebDriver driver, Properties properties){
if (getElement_GenderDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientCreate.PAGE, "GenderDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenderDropDown(driver, properties)==null) return null;
}
GenderDropDown.isDisplayed();
return GenderDropDown;
}

public WebElement verifyEnabled_GenderDropDown(Properties properties) throws Exception {
try{
GenderDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenderDropDown.isEnabled()) {
throw new Exception("GenderDropDown is not Enabled");
}
return GenderDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenderDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientCreate.PAGE, "GenderDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GenderDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (GenderDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_GenderDropDown(String inputdata, Properties properties){
new Select (GenderDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_GenderDropDown(){
return new Select (GenderDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_GenderDropDown(){
return new Select (GenderDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_ImmAndOtherLink(Properties properties){
ImmAndOtherLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmAndOtherLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmAndOtherLink).click(ImmAndOtherLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmAndOtherLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmAndOtherLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmAndOtherLink(){
return ImmAndOtherLink.getText();
}

public void assertText_ImmAndOtherLink(String expectedValue){
Assert.assertEquals(expectedValue, ImmAndOtherLink.getText());
}

public boolean verifyText_ImmAndOtherLink(String expectedValue){
if(ImmAndOtherLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmAndOtherLink(String attributeName, String expectedValue){
if(ImmAndOtherLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmAndOtherLink(WebDriver driver, Properties properties){
if (getElement_ImmAndOtherLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientCreate.PAGE, "ImmAndOtherLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmAndOtherLink(driver, properties)==null) return null;
}
ImmAndOtherLink.isDisplayed();
return ImmAndOtherLink;
}

public WebElement verifyEnabled_ImmAndOtherLink(Properties properties) throws Exception {
try{
ImmAndOtherLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmAndOtherLink.isEnabled()) {
throw new Exception("ImmAndOtherLink is not Enabled");
}
return ImmAndOtherLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmAndOtherLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientCreate.PAGE, "ImmAndOtherLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmAndOtherLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmAndOtherLink).perform();
ImmAndOtherLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ImmFileNumTextBox(String expectedValue, long millis) throws Exception {
ImmFileNumTextBox.clear();
if(expectedValue.trim().length()>0){
ImmFileNumTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ImmFileNumTextBox(Properties properties){
ImmFileNumTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmFileNumTextBox(Properties properties){
ImmFileNumTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmFileNumTextBox(){
return ImmFileNumTextBox.getAttribute("value");
}

public void assertText_ImmFileNumTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ImmFileNumTextBox.getText());
}

public boolean verifyText_ImmFileNumTextBox(String expectedValue){
if(ImmFileNumTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmFileNumTextBox(String attributeName, String expectedValue){
if(ImmFileNumTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmFileNumTextBox(WebDriver driver, Properties properties){
if (getElement_ImmFileNumTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientCreate.PAGE, "ImmFileNumTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmFileNumTextBox(driver, properties)==null) return null;
}
ImmFileNumTextBox.isDisplayed();
return ImmFileNumTextBox;
}

public WebElement verifyEnabled_ImmFileNumTextBox(Properties properties) throws Exception {
try{
ImmFileNumTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmFileNumTextBox.isEnabled()) {
throw new Exception("ImmFileNumTextBox is not Enabled");
}
return ImmFileNumTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmFileNumTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientCreate.PAGE, "ImmFileNumTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmFileNumTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmFileNumTextBox).perform();
ImmFileNumTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstNationsLink(Properties properties){
FirstNationsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstNationsLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNationsLink).click(FirstNationsLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstNationsLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FirstNationsLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FirstNationsLink(){
return FirstNationsLink.getText();
}

public void assertText_FirstNationsLink(String expectedValue){
Assert.assertEquals(expectedValue, FirstNationsLink.getText());
}

public boolean verifyText_FirstNationsLink(String expectedValue){
if(FirstNationsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FirstNationsLink(String attributeName, String expectedValue){
if(FirstNationsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstNationsLink(WebDriver driver, Properties properties){
if (getElement_FirstNationsLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientCreate.PAGE, "FirstNationsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FirstNationsLink(driver, properties)==null) return null;
}
FirstNationsLink.isDisplayed();
return FirstNationsLink;
}

public WebElement verifyEnabled_FirstNationsLink(Properties properties) throws Exception {
try{
FirstNationsLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FirstNationsLink.isEnabled()) {
throw new Exception("FirstNationsLink is not Enabled");
}
return FirstNationsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstNationsLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientCreate.PAGE, "FirstNationsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstNationsLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNationsLink).perform();
FirstNationsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DIANDnumTextBox(String expectedValue, long millis) throws Exception {
DIANDnumTextBox.clear();
if(expectedValue.trim().length()>0){
DIANDnumTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DIANDnumTextBox(Properties properties){
DIANDnumTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DIANDnumTextBox(Properties properties){
DIANDnumTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DIANDnumTextBox(){
return DIANDnumTextBox.getAttribute("value");
}

public void assertText_DIANDnumTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DIANDnumTextBox.getText());
}

public boolean verifyText_DIANDnumTextBox(String expectedValue){
if(DIANDnumTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DIANDnumTextBox(String attributeName, String expectedValue){
if(DIANDnumTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DIANDnumTextBox(WebDriver driver, Properties properties){
if (getElement_DIANDnumTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientCreate.PAGE, "DIANDnumTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DIANDnumTextBox(driver, properties)==null) return null;
}
DIANDnumTextBox.isDisplayed();
return DIANDnumTextBox;
}

public WebElement verifyEnabled_DIANDnumTextBox(Properties properties) throws Exception {
try{
DIANDnumTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DIANDnumTextBox.isEnabled()) {
throw new Exception("DIANDnumTextBox is not Enabled");
}
return DIANDnumTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DIANDnumTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientCreate.PAGE, "DIANDnumTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DIANDnumTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DIANDnumTextBox).perform();
DIANDnumTextBox.click();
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
ObjectRepository.updateRepository(ClientCreate.PAGE, "SaveButton");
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
return waitForObject(driver, properties, ClientCreate.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ClientCreate [NewClient_LabelWebElement]";
if (verifyPresent_NewClient_LabelWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientCreate [NewClient_InfoWebElement]";
if (verifyPresent_NewClient_InfoWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientCreate [HNTextBox]";
if (verifyPresent_HNTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientCreate [HUDropDown]";
if (verifyPresent_HUDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientCreate [LNTextBox]";
if (verifyPresent_LNTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientCreate [FNTextBox]";
if (verifyPresent_FNTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientCreate [DoBTextBox]";
if (verifyPresent_DoBTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientCreate [GenderDropDown]";
if (verifyPresent_GenderDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientCreate [ImmAndOtherLink]";
if (verifyPresent_ImmAndOtherLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientCreate [ImmFileNumTextBox]";
if (verifyPresent_ImmFileNumTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientCreate [FirstNationsLink]";
if (verifyPresent_FirstNationsLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientCreate [DIANDnumTextBox]";
if (verifyPresent_DIANDnumTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientCreate [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
