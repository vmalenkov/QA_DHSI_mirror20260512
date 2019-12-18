package pageObjects.ICON;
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

public class YourAddressPage extends  pageObjects.BasePage {

public static final String PAGE = "ICON.YourAddressPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_icon.json";

@SearchWith (inPage = YourAddressPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ZIPAutoTextBox")
private WebElement ZIPAutoTextBox;

@SearchWith (inPage = YourAddressPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DoNotSeeAddressCheckBox")
private WebElement DoNotSeeAddressCheckBox;

@SearchWith (inPage = YourAddressPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetNbTextBox")
private WebElement StreetNbTextBox;

@SearchWith (inPage = YourAddressPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UnitTextBox")
private WebElement UnitTextBox;

@SearchWith (inPage = YourAddressPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetTextBox")
private WebElement StreetTextBox;

@SearchWith (inPage = YourAddressPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetTypeTextBox")
private WebElement StreetTypeTextBox;

@SearchWith (inPage = YourAddressPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetDirectionTextBox")
private WebElement StreetDirectionTextBox;

@SearchWith (inPage = YourAddressPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CityTextBox")
private WebElement CityTextBox;

@SearchWith (inPage = YourAddressPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProvinceDropDown")
private WebElement ProvinceDropDown;

@SearchWith (inPage = YourAddressPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ZIPTextBox")
private WebElement ZIPTextBox;

@SearchWith (inPage = YourAddressPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveAndProceedToImmunizationsButton")
private WebElement SaveAndProceedToImmunizationsButton;

@SearchWith (inPage = YourAddressPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddressTypeStreetButton")
private WebElement AddressTypeStreetButton;

@SearchWith (inPage = YourAddressPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddressTypeRuralButton")
private WebElement AddressTypeRuralButton;

@SearchWith (inPage = YourAddressPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddressTypePoBoxButton")
private WebElement AddressTypePoBoxButton;

@SearchWith (inPage = YourAddressPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BackToPatientButton")
private WebElement BackToPatientButton;

public void fill_ZIPAutoTextBox(String expectedValue, long millis) throws Exception {
ZIPAutoTextBox.clear();
if(expectedValue.trim().length()>0){
ZIPAutoTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ZIPAutoTextBox(Properties properties){
ZIPAutoTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ZIPAutoTextBox(Properties properties){
ZIPAutoTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ZIPAutoTextBox(){
return ZIPAutoTextBox.getAttribute("value");
}

public void assertText_ZIPAutoTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ZIPAutoTextBox.getText());
}

public boolean verifyText_ZIPAutoTextBox(String expectedValue){
if(ZIPAutoTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ZIPAutoTextBox(String attributeName, String expectedValue){
if(ZIPAutoTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ZIPAutoTextBox(WebDriver driver, Properties properties){
if (getElement_ZIPAutoTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourAddressPage.PAGE, "ZIPAutoTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ZIPAutoTextBox(driver, properties)==null) return null;
}
ZIPAutoTextBox.isDisplayed();
return ZIPAutoTextBox;
}

public WebElement verifyEnabled_ZIPAutoTextBox(Properties properties) throws Exception {
try{
ZIPAutoTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ZIPAutoTextBox.isEnabled()) {
throw new Exception("ZIPAutoTextBox is not Enabled");
}
return ZIPAutoTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ZIPAutoTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourAddressPage.PAGE, "ZIPAutoTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ZIPAutoTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ZIPAutoTextBox).perform();
ZIPAutoTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DoNotSeeAddressCheckBox(String attributeName, String expectedValue){
if(DoNotSeeAddressCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DoNotSeeAddressCheckBox(WebDriver driver, Properties properties){
if (getElement_DoNotSeeAddressCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourAddressPage.PAGE, "DoNotSeeAddressCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DoNotSeeAddressCheckBox(driver, properties)==null) return null;
}
DoNotSeeAddressCheckBox.isDisplayed();
return DoNotSeeAddressCheckBox;
}

public WebElement verifyEnabled_DoNotSeeAddressCheckBox(Properties properties) throws Exception {
try{
DoNotSeeAddressCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DoNotSeeAddressCheckBox.isEnabled()) {
throw new Exception("DoNotSeeAddressCheckBox is not Enabled");
}
return DoNotSeeAddressCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DoNotSeeAddressCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourAddressPage.PAGE, "DoNotSeeAddressCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DoNotSeeAddressCheckBox(Properties properties){
if(!DoNotSeeAddressCheckBox.isSelected()){
DoNotSeeAddressCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_DoNotSeeAddressCheckBox(Properties properties){
if(DoNotSeeAddressCheckBox.isSelected()){
DoNotSeeAddressCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_DoNotSeeAddressCheckBox(){
return DoNotSeeAddressCheckBox.isSelected();
}

public void fill_StreetNbTextBox(String expectedValue, long millis) throws Exception {
StreetNbTextBox.clear();
if(expectedValue.trim().length()>0){
StreetNbTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetNbTextBox(Properties properties){
StreetNbTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetNbTextBox(Properties properties){
StreetNbTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StreetNbTextBox(){
return StreetNbTextBox.getAttribute("value");
}

public void assertText_StreetNbTextBox(String expectedValue){
Assert.assertEquals(expectedValue, StreetNbTextBox.getText());
}

public boolean verifyText_StreetNbTextBox(String expectedValue){
if(StreetNbTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StreetNbTextBox(String attributeName, String expectedValue){
if(StreetNbTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetNbTextBox(WebDriver driver, Properties properties){
if (getElement_StreetNbTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourAddressPage.PAGE, "StreetNbTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetNbTextBox(driver, properties)==null) return null;
}
StreetNbTextBox.isDisplayed();
return StreetNbTextBox;
}

public WebElement verifyEnabled_StreetNbTextBox(Properties properties) throws Exception {
try{
StreetNbTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetNbTextBox.isEnabled()) {
throw new Exception("StreetNbTextBox is not Enabled");
}
return StreetNbTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetNbTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourAddressPage.PAGE, "StreetNbTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetNbTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StreetNbTextBox).perform();
StreetNbTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_UnitTextBox(String expectedValue, long millis) throws Exception {
UnitTextBox.clear();
if(expectedValue.trim().length()>0){
UnitTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_UnitTextBox(Properties properties){
UnitTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UnitTextBox(Properties properties){
UnitTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_UnitTextBox(){
return UnitTextBox.getAttribute("value");
}

public void assertText_UnitTextBox(String expectedValue){
Assert.assertEquals(expectedValue, UnitTextBox.getText());
}

public boolean verifyText_UnitTextBox(String expectedValue){
if(UnitTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UnitTextBox(String attributeName, String expectedValue){
if(UnitTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UnitTextBox(WebDriver driver, Properties properties){
if (getElement_UnitTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourAddressPage.PAGE, "UnitTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UnitTextBox(driver, properties)==null) return null;
}
UnitTextBox.isDisplayed();
return UnitTextBox;
}

public WebElement verifyEnabled_UnitTextBox(Properties properties) throws Exception {
try{
UnitTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UnitTextBox.isEnabled()) {
throw new Exception("UnitTextBox is not Enabled");
}
return UnitTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UnitTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourAddressPage.PAGE, "UnitTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UnitTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UnitTextBox).perform();
UnitTextBox.click();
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
ObjectRepository.updateRepository(YourAddressPage.PAGE, "StreetTextBox");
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
return waitForObject(driver, properties, YourAddressPage.PAGE, "StreetTextBox");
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
ObjectRepository.updateRepository(YourAddressPage.PAGE, "StreetTypeTextBox");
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
return waitForObject(driver, properties, YourAddressPage.PAGE, "StreetTypeTextBox");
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

public void fill_StreetDirectionTextBox(String expectedValue, long millis) throws Exception {
StreetDirectionTextBox.clear();
if(expectedValue.trim().length()>0){
StreetDirectionTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetDirectionTextBox(Properties properties){
StreetDirectionTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetDirectionTextBox(Properties properties){
StreetDirectionTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StreetDirectionTextBox(){
return StreetDirectionTextBox.getAttribute("value");
}

public void assertText_StreetDirectionTextBox(String expectedValue){
Assert.assertEquals(expectedValue, StreetDirectionTextBox.getText());
}

public boolean verifyText_StreetDirectionTextBox(String expectedValue){
if(StreetDirectionTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StreetDirectionTextBox(String attributeName, String expectedValue){
if(StreetDirectionTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetDirectionTextBox(WebDriver driver, Properties properties){
if (getElement_StreetDirectionTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourAddressPage.PAGE, "StreetDirectionTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetDirectionTextBox(driver, properties)==null) return null;
}
StreetDirectionTextBox.isDisplayed();
return StreetDirectionTextBox;
}

public WebElement verifyEnabled_StreetDirectionTextBox(Properties properties) throws Exception {
try{
StreetDirectionTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetDirectionTextBox.isEnabled()) {
throw new Exception("StreetDirectionTextBox is not Enabled");
}
return StreetDirectionTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetDirectionTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourAddressPage.PAGE, "StreetDirectionTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetDirectionTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StreetDirectionTextBox).perform();
StreetDirectionTextBox.click();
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
ObjectRepository.updateRepository(YourAddressPage.PAGE, "CityTextBox");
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
return waitForObject(driver, properties, YourAddressPage.PAGE, "CityTextBox");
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

public boolean verifyAttribute_ProvinceDropDown(String attributeName, String expectedValue){
if(ProvinceDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProvinceDropDown(WebDriver driver, Properties properties){
if (getElement_ProvinceDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourAddressPage.PAGE, "ProvinceDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProvinceDropDown(driver, properties)==null) return null;
}
ProvinceDropDown.isDisplayed();
return ProvinceDropDown;
}

public WebElement verifyEnabled_ProvinceDropDown(Properties properties) throws Exception {
try{
ProvinceDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProvinceDropDown.isEnabled()) {
throw new Exception("ProvinceDropDown is not Enabled");
}
return ProvinceDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProvinceDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourAddressPage.PAGE, "ProvinceDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ProvinceDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ProvinceDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ProvinceDropDown(String inputdata, Properties properties){
new Select (ProvinceDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ProvinceDropDown(){
return new Select (ProvinceDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ProvinceDropDown(){
return new Select (ProvinceDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_ZIPTextBox(String expectedValue, long millis) throws Exception {
ZIPTextBox.clear();
if(expectedValue.trim().length()>0){
ZIPTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ZIPTextBox(Properties properties){
ZIPTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ZIPTextBox(Properties properties){
ZIPTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ZIPTextBox(){
return ZIPTextBox.getAttribute("value");
}

public void assertText_ZIPTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ZIPTextBox.getText());
}

public boolean verifyText_ZIPTextBox(String expectedValue){
if(ZIPTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ZIPTextBox(String attributeName, String expectedValue){
if(ZIPTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ZIPTextBox(WebDriver driver, Properties properties){
if (getElement_ZIPTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourAddressPage.PAGE, "ZIPTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ZIPTextBox(driver, properties)==null) return null;
}
ZIPTextBox.isDisplayed();
return ZIPTextBox;
}

public WebElement verifyEnabled_ZIPTextBox(Properties properties) throws Exception {
try{
ZIPTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ZIPTextBox.isEnabled()) {
throw new Exception("ZIPTextBox is not Enabled");
}
return ZIPTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ZIPTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourAddressPage.PAGE, "ZIPTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ZIPTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ZIPTextBox).perform();
ZIPTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToImmunizationsButton(Properties properties){
SaveAndProceedToImmunizationsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToImmunizationsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAndProceedToImmunizationsButton).click(SaveAndProceedToImmunizationsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToImmunizationsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAndProceedToImmunizationsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAndProceedToImmunizationsButton(String attributeName, String expectedValue){
if(SaveAndProceedToImmunizationsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAndProceedToImmunizationsButton(WebDriver driver, Properties properties){
if (getElement_SaveAndProceedToImmunizationsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourAddressPage.PAGE, "SaveAndProceedToImmunizationsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveAndProceedToImmunizationsButton(driver, properties)==null) return null;
}
SaveAndProceedToImmunizationsButton.isDisplayed();
return SaveAndProceedToImmunizationsButton;
}

public WebElement verifyEnabled_SaveAndProceedToImmunizationsButton(Properties properties) throws Exception {
try{
SaveAndProceedToImmunizationsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveAndProceedToImmunizationsButton.isEnabled()) {
throw new Exception("SaveAndProceedToImmunizationsButton is not Enabled");
}
return SaveAndProceedToImmunizationsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveAndProceedToImmunizationsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourAddressPage.PAGE, "SaveAndProceedToImmunizationsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddressTypeStreetButton(Properties properties){
AddressTypeStreetButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypeStreetButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddressTypeStreetButton).click(AddressTypeStreetButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypeStreetButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddressTypeStreetButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddressTypeStreetButton(String attributeName, String expectedValue){
if(AddressTypeStreetButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTypeStreetButton(WebDriver driver, Properties properties){
if (getElement_AddressTypeStreetButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourAddressPage.PAGE, "AddressTypeStreetButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddressTypeStreetButton(driver, properties)==null) return null;
}
AddressTypeStreetButton.isDisplayed();
return AddressTypeStreetButton;
}

public WebElement verifyEnabled_AddressTypeStreetButton(Properties properties) throws Exception {
try{
AddressTypeStreetButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddressTypeStreetButton.isEnabled()) {
throw new Exception("AddressTypeStreetButton is not Enabled");
}
return AddressTypeStreetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressTypeStreetButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourAddressPage.PAGE, "AddressTypeStreetButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddressTypeRuralButton(Properties properties){
AddressTypeRuralButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypeRuralButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddressTypeRuralButton).click(AddressTypeRuralButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypeRuralButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddressTypeRuralButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddressTypeRuralButton(String attributeName, String expectedValue){
if(AddressTypeRuralButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTypeRuralButton(WebDriver driver, Properties properties){
if (getElement_AddressTypeRuralButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourAddressPage.PAGE, "AddressTypeRuralButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddressTypeRuralButton(driver, properties)==null) return null;
}
AddressTypeRuralButton.isDisplayed();
return AddressTypeRuralButton;
}

public WebElement verifyEnabled_AddressTypeRuralButton(Properties properties) throws Exception {
try{
AddressTypeRuralButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddressTypeRuralButton.isEnabled()) {
throw new Exception("AddressTypeRuralButton is not Enabled");
}
return AddressTypeRuralButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressTypeRuralButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourAddressPage.PAGE, "AddressTypeRuralButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddressTypePoBoxButton(Properties properties){
AddressTypePoBoxButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypePoBoxButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddressTypePoBoxButton).click(AddressTypePoBoxButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypePoBoxButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddressTypePoBoxButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddressTypePoBoxButton(String attributeName, String expectedValue){
if(AddressTypePoBoxButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTypePoBoxButton(WebDriver driver, Properties properties){
if (getElement_AddressTypePoBoxButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourAddressPage.PAGE, "AddressTypePoBoxButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddressTypePoBoxButton(driver, properties)==null) return null;
}
AddressTypePoBoxButton.isDisplayed();
return AddressTypePoBoxButton;
}

public WebElement verifyEnabled_AddressTypePoBoxButton(Properties properties) throws Exception {
try{
AddressTypePoBoxButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddressTypePoBoxButton.isEnabled()) {
throw new Exception("AddressTypePoBoxButton is not Enabled");
}
return AddressTypePoBoxButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressTypePoBoxButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourAddressPage.PAGE, "AddressTypePoBoxButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_BackToPatientButton(Properties properties){
BackToPatientButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToPatientButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BackToPatientButton).click(BackToPatientButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToPatientButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BackToPatientButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BackToPatientButton(String attributeName, String expectedValue){
if(BackToPatientButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BackToPatientButton(WebDriver driver, Properties properties){
if (getElement_BackToPatientButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourAddressPage.PAGE, "BackToPatientButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BackToPatientButton(driver, properties)==null) return null;
}
BackToPatientButton.isDisplayed();
return BackToPatientButton;
}

public WebElement verifyEnabled_BackToPatientButton(Properties properties) throws Exception {
try{
BackToPatientButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BackToPatientButton.isEnabled()) {
throw new Exception("BackToPatientButton is not Enabled");
}
return BackToPatientButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BackToPatientButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourAddressPage.PAGE, "BackToPatientButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "YourAddressPage [ZIPAutoTextBox]";
if (verifyPresent_ZIPAutoTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourAddressPage [DoNotSeeAddressCheckBox]";
if (verifyPresent_DoNotSeeAddressCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourAddressPage [StreetNbTextBox]";
if (verifyPresent_StreetNbTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourAddressPage [UnitTextBox]";
if (verifyPresent_UnitTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourAddressPage [StreetTextBox]";
if (verifyPresent_StreetTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourAddressPage [StreetTypeTextBox]";
if (verifyPresent_StreetTypeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourAddressPage [StreetDirectionTextBox]";
if (verifyPresent_StreetDirectionTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourAddressPage [CityTextBox]";
if (verifyPresent_CityTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourAddressPage [ProvinceDropDown]";
if (verifyPresent_ProvinceDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourAddressPage [ZIPTextBox]";
if (verifyPresent_ZIPTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourAddressPage [SaveAndProceedToImmunizationsButton]";
if (verifyPresent_SaveAndProceedToImmunizationsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourAddressPage [AddressTypeStreetButton]";
if (verifyPresent_AddressTypeStreetButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourAddressPage [AddressTypeRuralButton]";
if (verifyPresent_AddressTypeRuralButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourAddressPage [AddressTypePoBoxButton]";
if (verifyPresent_AddressTypePoBoxButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourAddressPage [BackToPatientButton]";
if (verifyPresent_BackToPatientButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
