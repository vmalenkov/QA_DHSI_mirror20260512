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

public class CDAddUpdateAddress extends  pageObjects.BasePage {

public static final String PAGE = "REACT.CDAddUpdateAddress";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_REACTIMM.json";

@SearchWith (inPage = CDAddUpdateAddress.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddressTypeTextBox")
private WebElement AddressTypeTextBox;

@SearchWith (inPage = CDAddUpdateAddress.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddressTypeButton")
private WebElement AddressTypeButton;

@SearchWith (inPage = CDAddUpdateAddress.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddressTypeList")
private WebElement AddressTypeList;

@SearchWith (inPage = CDAddUpdateAddress.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetNumberTextBox")
private WebElement StreetNumberTextBox;

@SearchWith (inPage = CDAddUpdateAddress.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetNameTextBox")
private WebElement StreetNameTextBox;

@SearchWith (inPage = CDAddUpdateAddress.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetTypeTextBox")
private WebElement StreetTypeTextBox;

@SearchWith (inPage = CDAddUpdateAddress.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetTypeButton")
private WebElement StreetTypeButton;

@SearchWith (inPage = CDAddUpdateAddress.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetTypeList")
private WebElement StreetTypeList;

@SearchWith (inPage = CDAddUpdateAddress.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProvinceTextBox")
private WebElement ProvinceTextBox;

@SearchWith (inPage = CDAddUpdateAddress.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CityTextBox")
private WebElement CityTextBox;

@SearchWith (inPage = CDAddUpdateAddress.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CityButton")
private WebElement CityButton;

@SearchWith (inPage = CDAddUpdateAddress.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CityList")
private WebElement CityList;

@SearchWith (inPage = CDAddUpdateAddress.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PostalCodeTextBox")
private WebElement PostalCodeTextBox;

@SearchWith (inPage = CDAddUpdateAddress.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

@SearchWith (inPage = CDAddUpdateAddress.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddEditButton")
private WebElement AddEditButton;

@SearchWith (inPage = CDAddUpdateAddress.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CloseButton")
private WebElement CloseButton;

public void fill_AddressTypeTextBox(String expectedValue, long millis) throws Exception {
AddressTypeTextBox.clear();
if(expectedValue.trim().length()>0){
AddressTypeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddressTypeTextBox(Properties properties){
AddressTypeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypeTextBox(Properties properties){
AddressTypeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddressTypeTextBox(){
return AddressTypeTextBox.getAttribute("value");
}

public void assertText_AddressTypeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddressTypeTextBox.getText());
}

public boolean verifyText_AddressTypeTextBox(String expectedValue){
if(AddressTypeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddressTypeTextBox(String attributeName, String expectedValue){
if(AddressTypeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTypeTextBox(WebDriver driver, Properties properties){
if (getElement_AddressTypeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDAddUpdateAddress.PAGE, "AddressTypeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddressTypeTextBox(driver, properties)==null) return null;
}
AddressTypeTextBox.isDisplayed();
return AddressTypeTextBox;
}

public WebElement verifyEnabled_AddressTypeTextBox(Properties properties) throws Exception {
try{
AddressTypeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddressTypeTextBox.isEnabled()) {
throw new Exception("AddressTypeTextBox is not Enabled");
}
return AddressTypeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressTypeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDAddUpdateAddress.PAGE, "AddressTypeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddressTypeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddressTypeTextBox).perform();
AddressTypeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypeButton(Properties properties){
AddressTypeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddressTypeButton).click(AddressTypeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddressTypeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddressTypeButton(String attributeName, String expectedValue){
if(AddressTypeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTypeButton(WebDriver driver, Properties properties){
if (getElement_AddressTypeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDAddUpdateAddress.PAGE, "AddressTypeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddressTypeButton(driver, properties)==null) return null;
}
AddressTypeButton.isDisplayed();
return AddressTypeButton;
}

public WebElement verifyEnabled_AddressTypeButton(Properties properties) throws Exception {
try{
AddressTypeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddressTypeButton.isEnabled()) {
throw new Exception("AddressTypeButton is not Enabled");
}
return AddressTypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressTypeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDAddUpdateAddress.PAGE, "AddressTypeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_AddressTypeList(String attributeName, String expectedValue){
if(AddressTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTypeList(WebDriver driver, Properties properties){
if (getElement_AddressTypeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDAddUpdateAddress.PAGE, "AddressTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddressTypeList(driver, properties)==null) return null;
}
AddressTypeList.isDisplayed();
return AddressTypeList;
}

public WebElement verifyEnabled_AddressTypeList(Properties properties) throws Exception {
try{
AddressTypeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddressTypeList.isEnabled()) {
throw new Exception("AddressTypeList is not Enabled");
}
return AddressTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressTypeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDAddUpdateAddress.PAGE, "AddressTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AddressTypeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = AddressTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_AddressTypeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = AddressTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_StreetNumberTextBox(String expectedValue, long millis) throws Exception {
StreetNumberTextBox.clear();
if(expectedValue.trim().length()>0){
StreetNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetNumberTextBox(Properties properties){
StreetNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetNumberTextBox(Properties properties){
StreetNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StreetNumberTextBox(){
return StreetNumberTextBox.getAttribute("value");
}

public void assertText_StreetNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, StreetNumberTextBox.getText());
}

public boolean verifyText_StreetNumberTextBox(String expectedValue){
if(StreetNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StreetNumberTextBox(String attributeName, String expectedValue){
if(StreetNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetNumberTextBox(WebDriver driver, Properties properties){
if (getElement_StreetNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDAddUpdateAddress.PAGE, "StreetNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetNumberTextBox(driver, properties)==null) return null;
}
StreetNumberTextBox.isDisplayed();
return StreetNumberTextBox;
}

public WebElement verifyEnabled_StreetNumberTextBox(Properties properties) throws Exception {
try{
StreetNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetNumberTextBox.isEnabled()) {
throw new Exception("StreetNumberTextBox is not Enabled");
}
return StreetNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDAddUpdateAddress.PAGE, "StreetNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StreetNumberTextBox).perform();
StreetNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_StreetNameTextBox(String expectedValue, long millis) throws Exception {
StreetNameTextBox.clear();
if(expectedValue.trim().length()>0){
StreetNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetNameTextBox(Properties properties){
StreetNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetNameTextBox(Properties properties){
StreetNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StreetNameTextBox(){
return StreetNameTextBox.getAttribute("value");
}

public void assertText_StreetNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, StreetNameTextBox.getText());
}

public boolean verifyText_StreetNameTextBox(String expectedValue){
if(StreetNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StreetNameTextBox(String attributeName, String expectedValue){
if(StreetNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetNameTextBox(WebDriver driver, Properties properties){
if (getElement_StreetNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDAddUpdateAddress.PAGE, "StreetNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetNameTextBox(driver, properties)==null) return null;
}
StreetNameTextBox.isDisplayed();
return StreetNameTextBox;
}

public WebElement verifyEnabled_StreetNameTextBox(Properties properties) throws Exception {
try{
StreetNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetNameTextBox.isEnabled()) {
throw new Exception("StreetNameTextBox is not Enabled");
}
return StreetNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDAddUpdateAddress.PAGE, "StreetNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StreetNameTextBox).perform();
StreetNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_StreetTypeTextBox(String expectedValue, long millis) throws Exception {
StreetTypeTextBox.clear();
if(expectedValue.trim().length()>0){
StreetTypeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetTypeTextBox(Properties properties){
StreetTypeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetTypeTextBox(Properties properties){
StreetTypeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StreetTypeTextBox(){
return StreetTypeTextBox.getAttribute("value");
}

public void assertText_StreetTypeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, StreetTypeTextBox.getText());
}

public boolean verifyText_StreetTypeTextBox(String expectedValue){
if(StreetTypeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StreetTypeTextBox(String attributeName, String expectedValue){
if(StreetTypeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetTypeTextBox(WebDriver driver, Properties properties){
if (getElement_StreetTypeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDAddUpdateAddress.PAGE, "StreetTypeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetTypeTextBox(driver, properties)==null) return null;
}
StreetTypeTextBox.isDisplayed();
return StreetTypeTextBox;
}

public WebElement verifyEnabled_StreetTypeTextBox(Properties properties) throws Exception {
try{
StreetTypeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetTypeTextBox.isEnabled()) {
throw new Exception("StreetTypeTextBox is not Enabled");
}
return StreetTypeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetTypeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDAddUpdateAddress.PAGE, "StreetTypeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetTypeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StreetTypeTextBox).perform();
StreetTypeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetTypeButton(Properties properties){
StreetTypeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetTypeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StreetTypeButton).click(StreetTypeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetTypeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StreetTypeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_StreetTypeButton(String attributeName, String expectedValue){
if(StreetTypeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetTypeButton(WebDriver driver, Properties properties){
if (getElement_StreetTypeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDAddUpdateAddress.PAGE, "StreetTypeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetTypeButton(driver, properties)==null) return null;
}
StreetTypeButton.isDisplayed();
return StreetTypeButton;
}

public WebElement verifyEnabled_StreetTypeButton(Properties properties) throws Exception {
try{
StreetTypeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetTypeButton.isEnabled()) {
throw new Exception("StreetTypeButton is not Enabled");
}
return StreetTypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetTypeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDAddUpdateAddress.PAGE, "StreetTypeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_StreetTypeList(String attributeName, String expectedValue){
if(StreetTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetTypeList(WebDriver driver, Properties properties){
if (getElement_StreetTypeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDAddUpdateAddress.PAGE, "StreetTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetTypeList(driver, properties)==null) return null;
}
StreetTypeList.isDisplayed();
return StreetTypeList;
}

public WebElement verifyEnabled_StreetTypeList(Properties properties) throws Exception {
try{
StreetTypeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetTypeList.isEnabled()) {
throw new Exception("StreetTypeList is not Enabled");
}
return StreetTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetTypeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDAddUpdateAddress.PAGE, "StreetTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_StreetTypeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = StreetTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_StreetTypeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = StreetTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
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
ObjectRepository.updateRepository(CDAddUpdateAddress.PAGE, "ProvinceTextBox");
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
return waitForObject(driver, properties, CDAddUpdateAddress.PAGE, "ProvinceTextBox");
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
ObjectRepository.updateRepository(CDAddUpdateAddress.PAGE, "CityTextBox");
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
return waitForObject(driver, properties, CDAddUpdateAddress.PAGE, "CityTextBox");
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

public void click_CityButton(Properties properties){
CityButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CityButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CityButton).click(CityButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CityButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CityButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CityButton(String attributeName, String expectedValue){
if(CityButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CityButton(WebDriver driver, Properties properties){
if (getElement_CityButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDAddUpdateAddress.PAGE, "CityButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CityButton(driver, properties)==null) return null;
}
CityButton.isDisplayed();
return CityButton;
}

public WebElement verifyEnabled_CityButton(Properties properties) throws Exception {
try{
CityButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CityButton.isEnabled()) {
throw new Exception("CityButton is not Enabled");
}
return CityButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CityButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDAddUpdateAddress.PAGE, "CityButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_CityList(String attributeName, String expectedValue){
if(CityList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CityList(WebDriver driver, Properties properties){
if (getElement_CityList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDAddUpdateAddress.PAGE, "CityList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CityList(driver, properties)==null) return null;
}
CityList.isDisplayed();
return CityList;
}

public WebElement verifyEnabled_CityList(Properties properties) throws Exception {
try{
CityList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CityList.isEnabled()) {
throw new Exception("CityList is not Enabled");
}
return CityList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CityList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDAddUpdateAddress.PAGE, "CityList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CityList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = CityList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_CityList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = CityList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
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
ObjectRepository.updateRepository(CDAddUpdateAddress.PAGE, "PostalCodeTextBox");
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
return waitForObject(driver, properties, CDAddUpdateAddress.PAGE, "PostalCodeTextBox");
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
ObjectRepository.updateRepository(CDAddUpdateAddress.PAGE, "CancelButton");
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
return waitForObject(driver, properties, CDAddUpdateAddress.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddEditButton(Properties properties){
AddEditButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddEditButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddEditButton).click(AddEditButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddEditButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddEditButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddEditButton(String attributeName, String expectedValue){
if(AddEditButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddEditButton(WebDriver driver, Properties properties){
if (getElement_AddEditButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDAddUpdateAddress.PAGE, "AddEditButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddEditButton(driver, properties)==null) return null;
}
AddEditButton.isDisplayed();
return AddEditButton;
}

public WebElement verifyEnabled_AddEditButton(Properties properties) throws Exception {
try{
AddEditButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddEditButton.isEnabled()) {
throw new Exception("AddEditButton is not Enabled");
}
return AddEditButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddEditButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDAddUpdateAddress.PAGE, "AddEditButton");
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
ObjectRepository.updateRepository(CDAddUpdateAddress.PAGE, "CloseButton");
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
return waitForObject(driver, properties, CDAddUpdateAddress.PAGE, "CloseButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "CDAddUpdateAddress [AddressTypeTextBox]";
if (verifyPresent_AddressTypeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CDAddUpdateAddress [AddressTypeButton]";
if (verifyPresent_AddressTypeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CDAddUpdateAddress [StreetNumberTextBox]";
if (verifyPresent_StreetNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CDAddUpdateAddress [StreetNameTextBox]";
if (verifyPresent_StreetNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CDAddUpdateAddress [StreetTypeTextBox]";
if (verifyPresent_StreetTypeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CDAddUpdateAddress [StreetTypeButton]";
if (verifyPresent_StreetTypeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CDAddUpdateAddress [ProvinceTextBox]";
if (verifyPresent_ProvinceTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CDAddUpdateAddress [CityTextBox]";
if (verifyPresent_CityTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CDAddUpdateAddress [CityButton]";
if (verifyPresent_CityButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CDAddUpdateAddress [PostalCodeTextBox]";
if (verifyPresent_PostalCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CDAddUpdateAddress [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CDAddUpdateAddress [AddEditButton]";
if (verifyPresent_AddEditButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CDAddUpdateAddress [CloseButton]";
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
