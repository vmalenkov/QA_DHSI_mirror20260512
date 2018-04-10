package pageObjects.ICON;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import utility.Properties;
public class YourAddressPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='address-postal-autocomplete']")
private WebElement ZIPAutoTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='address-skip-typeahead']")
private WebElement DoNotSeeAddressCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='address-street-number']")
private WebElement StreetNbTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='address-unit-number']")
private WebElement UnitTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='address-street-name']")
private WebElement StreetTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='address-street-type']")
private WebElement StreetTypeTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='address-street-direction']")
private WebElement StreetDirectionTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='address-city']")
private WebElement CityTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='address-province']")
private WebElement ProvinceDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='address-postal']")
private WebElement ZIPTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='pager-next-button'][./span='Immunizations']")
private WebElement SaveAndProceedToImmunizationsButton;

@FindBy(how=How.XPATH, using=".//*[@id='address-type-street']")
private WebElement AddressTypeStreetButton;

@FindBy(how=How.XPATH, using=".//*[@id='address-type-rural']")
private WebElement AddressTypeRuralButton;

@FindBy(how=How.XPATH, using=".//*[@id='address-type-pobox']")
private WebElement AddressTypePoBoxButton;

@FindBy(how=How.XPATH, using=".//*[@id='page-previous-button']")
private WebElement BackToPatientButton;

public void fill_ZIPAutoTextBox(String expectedValue, long millis) throws Exception {
ZIPAutoTextBox.clear();
if(expectedValue.trim().length()>0){
ZIPAutoTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ZIPAutoTextBox(){
ZIPAutoTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ZIPAutoTextBox(){
ZIPAutoTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ZIPAutoTextBox(){
try{
ZIPAutoTextBox.isDisplayed();
return ZIPAutoTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ZIPAutoTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ZIPAutoTextBox).perform();
ZIPAutoTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DoNotSeeAddressCheckBox(String attributeName, String expectedValue){
if(DoNotSeeAddressCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DoNotSeeAddressCheckBox(){
try{
DoNotSeeAddressCheckBox.isDisplayed();
return DoNotSeeAddressCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DoNotSeeAddressCheckBox(){
if(!DoNotSeeAddressCheckBox.isSelected()){
DoNotSeeAddressCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_DoNotSeeAddressCheckBox(){
if(DoNotSeeAddressCheckBox.isSelected()){
DoNotSeeAddressCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public  void clear_StreetNbTextBox(){
StreetNbTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StreetNbTextBox(){
StreetNbTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_StreetNbTextBox(){
try{
StreetNbTextBox.isDisplayed();
return StreetNbTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetNbTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StreetNbTextBox).perform();
StreetNbTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_UnitTextBox(String expectedValue, long millis) throws Exception {
UnitTextBox.clear();
if(expectedValue.trim().length()>0){
UnitTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_UnitTextBox(){
UnitTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UnitTextBox(){
UnitTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_UnitTextBox(){
try{
UnitTextBox.isDisplayed();
return UnitTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UnitTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UnitTextBox).perform();
UnitTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_StreetTextBox(String expectedValue, long millis) throws Exception {
StreetTextBox.clear();
if(expectedValue.trim().length()>0){
StreetTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetTextBox(){
StreetTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StreetTextBox(){
StreetTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_StreetTextBox(){
try{
StreetTextBox.isDisplayed();
return StreetTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StreetTextBox).perform();
StreetTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_StreetTypeTextBox(String expectedValue, long millis) throws Exception {
StreetTypeTextBox.clear();
if(expectedValue.trim().length()>0){
StreetTypeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetTypeTextBox(){
StreetTypeTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StreetTypeTextBox(){
StreetTypeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_StreetTypeTextBox(){
try{
StreetTypeTextBox.isDisplayed();
return StreetTypeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetTypeTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StreetTypeTextBox).perform();
StreetTypeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_StreetDirectionTextBox(String expectedValue, long millis) throws Exception {
StreetDirectionTextBox.clear();
if(expectedValue.trim().length()>0){
StreetDirectionTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetDirectionTextBox(){
StreetDirectionTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StreetDirectionTextBox(){
StreetDirectionTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_StreetDirectionTextBox(){
try{
StreetDirectionTextBox.isDisplayed();
return StreetDirectionTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetDirectionTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StreetDirectionTextBox).perform();
StreetDirectionTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_CityTextBox(String expectedValue, long millis) throws Exception {
CityTextBox.clear();
if(expectedValue.trim().length()>0){
CityTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CityTextBox(){
CityTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CityTextBox(){
CityTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_CityTextBox(){
try{
CityTextBox.isDisplayed();
return CityTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CityTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CityTextBox).perform();
CityTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProvinceDropDown(String attributeName, String expectedValue){
if(ProvinceDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProvinceDropDown(){
try{
ProvinceDropDown.isDisplayed();
return ProvinceDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ProvinceDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ProvinceDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ProvinceDropDown(String inputdata){
new Select (ProvinceDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public  void clear_ZIPTextBox(){
ZIPTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ZIPTextBox(){
ZIPTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ZIPTextBox(){
try{
ZIPTextBox.isDisplayed();
return ZIPTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ZIPTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ZIPTextBox).perform();
ZIPTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToImmunizationsButton(){
SaveAndProceedToImmunizationsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToImmunizationsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAndProceedToImmunizationsButton).click(SaveAndProceedToImmunizationsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToImmunizationsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAndProceedToImmunizationsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAndProceedToImmunizationsButton(String attributeName, String expectedValue){
if(SaveAndProceedToImmunizationsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAndProceedToImmunizationsButton(){
try{
SaveAndProceedToImmunizationsButton.isDisplayed();
return SaveAndProceedToImmunizationsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddressTypeStreetButton(){
AddressTypeStreetButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypeStreetButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddressTypeStreetButton).click(AddressTypeStreetButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypeStreetButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddressTypeStreetButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddressTypeStreetButton(String attributeName, String expectedValue){
if(AddressTypeStreetButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTypeStreetButton(){
try{
AddressTypeStreetButton.isDisplayed();
return AddressTypeStreetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddressTypeRuralButton(){
AddressTypeRuralButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypeRuralButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddressTypeRuralButton).click(AddressTypeRuralButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypeRuralButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddressTypeRuralButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddressTypeRuralButton(String attributeName, String expectedValue){
if(AddressTypeRuralButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTypeRuralButton(){
try{
AddressTypeRuralButton.isDisplayed();
return AddressTypeRuralButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddressTypePoBoxButton(){
AddressTypePoBoxButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypePoBoxButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddressTypePoBoxButton).click(AddressTypePoBoxButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypePoBoxButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddressTypePoBoxButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddressTypePoBoxButton(String attributeName, String expectedValue){
if(AddressTypePoBoxButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTypePoBoxButton(){
try{
AddressTypePoBoxButton.isDisplayed();
return AddressTypePoBoxButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_BackToPatientButton(){
BackToPatientButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_BackToPatientButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(BackToPatientButton).click(BackToPatientButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_BackToPatientButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BackToPatientButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BackToPatientButton(String attributeName, String expectedValue){
if(BackToPatientButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BackToPatientButton(){
try{
BackToPatientButton.isDisplayed();
return BackToPatientButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
