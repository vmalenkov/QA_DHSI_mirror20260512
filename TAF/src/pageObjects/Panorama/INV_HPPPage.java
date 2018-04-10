package pageObjects.Panorama;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import utility.Properties;
public class INV_HPPPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form:HPHeaderSectionHPHeaderSection:ajaxCollapsableSection']/table[1]/tbody/tr/th[contains(., 'Holding Point Profile')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPHeaderSectionHPHeaderSection:subview1:HPProfile_holdingPointCode_inTxt']")
private WebElement HPCodeTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPHeaderSectionHPHeaderSection:subview1:HPProfile_holdingPointName_inTxt']")
private WebElement HPNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPHeaderSectionHPHeaderSection:subview1:HPProfile_status_dLst']")
private WebElement StatusDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPHeaderSectionHPHeaderSection:subview1:HPProfile_effectiveStatusBeginDate_inDate_year']")
private WebElement EffectiveFromYTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPHeaderSectionHPHeaderSection:subview1:HPProfile_effectiveStatusBeginDate_inDate_month']")
private WebElement EffectiveFromMTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPHeaderSectionHPHeaderSection:subview1:HPProfile_effectiveStatusBeginDate_inDate']")
private WebElement EffectiveFromDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPHeaderSectionHPHeaderSection:subview2:HPProfile_defaultReplenishmentSource_dLst']")
private WebElement DefReplenishmentSourceDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPHeaderSectionHPHeaderSection:subview2:HPProfile_defaultIncomingDeliveryFrequency_dLst']")
private WebElement DefaultIncomingDeliveryFrequencyDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPHeaderSectionHPHeaderSection:subview2:HPProfile_nextDefaultIncomingDeliveryFrequencyDate_inDate_year']")
private WebElement NextDefInDeliveryFrequencyDateYTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPHeaderSectionHPHeaderSection:subview2:HPProfile_nextDefaultIncomingDeliveryFrequencyDate_inDate_month']")
private WebElement NextDefInDeliveryFrequencyDateMTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPHeaderSectionHPHeaderSection:subview2:HPProfile_nextDefaultIncomingDeliveryFrequencyDate_inDate']")
private WebElement NextDefInDeliveryFrequencyDateDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPHeaderSectionHPHeaderSection:subview2:HPProfile_systemInventoryControl_dLst']")
private WebElement SystemInventoryControlDropDown;

@FindBy(how=How.XPATH, using=".//table [@id='form:HPProductSectionHPProductSection:productDataTable']")
private WebElement ProductDataTableWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPProductSectionHPProductSection:newids3289c']")
private WebElement AddCIButton;

@FindBy(how=How.XPATH, using=".//table [@id='form:HPAddressSectionHPProductSection:AddressTable2567']")
private WebElement AddressDataTableWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPAddressSectionHPProductSection:newids3427']")
private WebElement AddNewAddressButton;

@FindBy(how=How.XPATH, using=".//table [@id='form:HPContactSectionHPProductSection:hpContactTable67855']")
private WebElement ContactDataTableWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPContactSectionHPProductSection:newids10441']")
private WebElement AddNewContactButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids3470']")
private WebElement SaveButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids3471']")
private WebElement CancelButton;

public void click_PageTitleLabel(){
PageTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).click(PageTitleLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PageTitleLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PageTitleLabel(){
return PageTitleLabel.getText();
}

public void assertText_PageTitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, PageTitleLabel.getText());
}

public boolean verifyText_PageTitleLabel(String expectedValue){
if(PageTitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PageTitleLabel(String attributeName, String expectedValue){
if(PageTitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PageTitleLabel(){
try{
PageTitleLabel.isDisplayed();
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PageTitleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).perform();
PageTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_HPCodeTextBox(String expectedValue, long millis) throws Exception {
HPCodeTextBox.clear();
if(expectedValue.trim().length()>0){
HPCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HPCodeTextBox(){
HPCodeTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPCodeTextBox(){
HPCodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPCodeTextBox(){
return HPCodeTextBox.getAttribute("value");
}

public void assertText_HPCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HPCodeTextBox.getText());
}

public boolean verifyText_HPCodeTextBox(String expectedValue){
if(HPCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPCodeTextBox(String attributeName, String expectedValue){
if(HPCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPCodeTextBox(){
try{
HPCodeTextBox.isDisplayed();
return HPCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPCodeTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPCodeTextBox).perform();
HPCodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_HPNameTextBox(String expectedValue, long millis) throws Exception {
HPNameTextBox.clear();
if(expectedValue.trim().length()>0){
HPNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HPNameTextBox(){
HPNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPNameTextBox(){
HPNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPNameTextBox(){
return HPNameTextBox.getAttribute("value");
}

public void assertText_HPNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HPNameTextBox.getText());
}

public boolean verifyText_HPNameTextBox(String expectedValue){
if(HPNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPNameTextBox(String attributeName, String expectedValue){
if(HPNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPNameTextBox(){
try{
HPNameTextBox.isDisplayed();
return HPNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPNameTextBox).perform();
HPNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_StatusDropDown(String attributeName, String expectedValue){
if(StatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StatusDropDown(){
try{
StatusDropDown.isDisplayed();
return StatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_StatusDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (StatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_StatusDropDown(String inputdata){
new Select (StatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_StatusDropDown(){
return new Select (StatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_StatusDropDown(){
return new Select (StatusDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_EffectiveFromYTextBox(String expectedValue, long millis) throws Exception {
EffectiveFromYTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveFromYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveFromYTextBox(){
EffectiveFromYTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveFromYTextBox(){
EffectiveFromYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveFromYTextBox(){
return EffectiveFromYTextBox.getAttribute("value");
}

public void assertText_EffectiveFromYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveFromYTextBox.getText());
}

public boolean verifyText_EffectiveFromYTextBox(String expectedValue){
if(EffectiveFromYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveFromYTextBox(String attributeName, String expectedValue){
if(EffectiveFromYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveFromYTextBox(){
try{
EffectiveFromYTextBox.isDisplayed();
return EffectiveFromYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveFromYTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveFromYTextBox).perform();
EffectiveFromYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveFromMTextBox(String expectedValue, long millis) throws Exception {
EffectiveFromMTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveFromMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveFromMTextBox(){
EffectiveFromMTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveFromMTextBox(){
EffectiveFromMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveFromMTextBox(){
return EffectiveFromMTextBox.getAttribute("value");
}

public void assertText_EffectiveFromMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveFromMTextBox.getText());
}

public boolean verifyText_EffectiveFromMTextBox(String expectedValue){
if(EffectiveFromMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveFromMTextBox(String attributeName, String expectedValue){
if(EffectiveFromMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveFromMTextBox(){
try{
EffectiveFromMTextBox.isDisplayed();
return EffectiveFromMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveFromMTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveFromMTextBox).perform();
EffectiveFromMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveFromDTextBox(String expectedValue, long millis) throws Exception {
EffectiveFromDTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveFromDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveFromDTextBox(){
EffectiveFromDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveFromDTextBox(){
EffectiveFromDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveFromDTextBox(){
return EffectiveFromDTextBox.getAttribute("value");
}

public void assertText_EffectiveFromDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveFromDTextBox.getText());
}

public boolean verifyText_EffectiveFromDTextBox(String expectedValue){
if(EffectiveFromDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveFromDTextBox(String attributeName, String expectedValue){
if(EffectiveFromDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveFromDTextBox(){
try{
EffectiveFromDTextBox.isDisplayed();
return EffectiveFromDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveFromDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveFromDTextBox).perform();
EffectiveFromDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DefReplenishmentSourceDropDown(String attributeName, String expectedValue){
if(DefReplenishmentSourceDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DefReplenishmentSourceDropDown(){
try{
DefReplenishmentSourceDropDown.isDisplayed();
return DefReplenishmentSourceDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DefReplenishmentSourceDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (DefReplenishmentSourceDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_DefReplenishmentSourceDropDown(String inputdata){
new Select (DefReplenishmentSourceDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_DefReplenishmentSourceDropDown(){
return new Select (DefReplenishmentSourceDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_DefReplenishmentSourceDropDown(){
return new Select (DefReplenishmentSourceDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_DefaultIncomingDeliveryFrequencyDropDown(String attributeName, String expectedValue){
if(DefaultIncomingDeliveryFrequencyDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DefaultIncomingDeliveryFrequencyDropDown(){
try{
DefaultIncomingDeliveryFrequencyDropDown.isDisplayed();
return DefaultIncomingDeliveryFrequencyDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DefaultIncomingDeliveryFrequencyDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (DefaultIncomingDeliveryFrequencyDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_DefaultIncomingDeliveryFrequencyDropDown(String inputdata){
new Select (DefaultIncomingDeliveryFrequencyDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_DefaultIncomingDeliveryFrequencyDropDown(){
return new Select (DefaultIncomingDeliveryFrequencyDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_DefaultIncomingDeliveryFrequencyDropDown(){
return new Select (DefaultIncomingDeliveryFrequencyDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_NextDefInDeliveryFrequencyDateYTextBox(String expectedValue, long millis) throws Exception {
NextDefInDeliveryFrequencyDateYTextBox.clear();
if(expectedValue.trim().length()>0){
NextDefInDeliveryFrequencyDateYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_NextDefInDeliveryFrequencyDateYTextBox(){
NextDefInDeliveryFrequencyDateYTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NextDefInDeliveryFrequencyDateYTextBox(){
NextDefInDeliveryFrequencyDateYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_NextDefInDeliveryFrequencyDateYTextBox(){
return NextDefInDeliveryFrequencyDateYTextBox.getAttribute("value");
}

public void assertText_NextDefInDeliveryFrequencyDateYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, NextDefInDeliveryFrequencyDateYTextBox.getText());
}

public boolean verifyText_NextDefInDeliveryFrequencyDateYTextBox(String expectedValue){
if(NextDefInDeliveryFrequencyDateYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NextDefInDeliveryFrequencyDateYTextBox(String attributeName, String expectedValue){
if(NextDefInDeliveryFrequencyDateYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NextDefInDeliveryFrequencyDateYTextBox(){
try{
NextDefInDeliveryFrequencyDateYTextBox.isDisplayed();
return NextDefInDeliveryFrequencyDateYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NextDefInDeliveryFrequencyDateYTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NextDefInDeliveryFrequencyDateYTextBox).perform();
NextDefInDeliveryFrequencyDateYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_NextDefInDeliveryFrequencyDateMTextBox(String expectedValue, long millis) throws Exception {
NextDefInDeliveryFrequencyDateMTextBox.clear();
if(expectedValue.trim().length()>0){
NextDefInDeliveryFrequencyDateMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_NextDefInDeliveryFrequencyDateMTextBox(){
NextDefInDeliveryFrequencyDateMTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NextDefInDeliveryFrequencyDateMTextBox(){
NextDefInDeliveryFrequencyDateMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_NextDefInDeliveryFrequencyDateMTextBox(){
return NextDefInDeliveryFrequencyDateMTextBox.getAttribute("value");
}

public void assertText_NextDefInDeliveryFrequencyDateMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, NextDefInDeliveryFrequencyDateMTextBox.getText());
}

public boolean verifyText_NextDefInDeliveryFrequencyDateMTextBox(String expectedValue){
if(NextDefInDeliveryFrequencyDateMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NextDefInDeliveryFrequencyDateMTextBox(String attributeName, String expectedValue){
if(NextDefInDeliveryFrequencyDateMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NextDefInDeliveryFrequencyDateMTextBox(){
try{
NextDefInDeliveryFrequencyDateMTextBox.isDisplayed();
return NextDefInDeliveryFrequencyDateMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NextDefInDeliveryFrequencyDateMTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NextDefInDeliveryFrequencyDateMTextBox).perform();
NextDefInDeliveryFrequencyDateMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_NextDefInDeliveryFrequencyDateDTextBox(String expectedValue, long millis) throws Exception {
NextDefInDeliveryFrequencyDateDTextBox.clear();
if(expectedValue.trim().length()>0){
NextDefInDeliveryFrequencyDateDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_NextDefInDeliveryFrequencyDateDTextBox(){
NextDefInDeliveryFrequencyDateDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NextDefInDeliveryFrequencyDateDTextBox(){
NextDefInDeliveryFrequencyDateDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_NextDefInDeliveryFrequencyDateDTextBox(){
return NextDefInDeliveryFrequencyDateDTextBox.getAttribute("value");
}

public void assertText_NextDefInDeliveryFrequencyDateDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, NextDefInDeliveryFrequencyDateDTextBox.getText());
}

public boolean verifyText_NextDefInDeliveryFrequencyDateDTextBox(String expectedValue){
if(NextDefInDeliveryFrequencyDateDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NextDefInDeliveryFrequencyDateDTextBox(String attributeName, String expectedValue){
if(NextDefInDeliveryFrequencyDateDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NextDefInDeliveryFrequencyDateDTextBox(){
try{
NextDefInDeliveryFrequencyDateDTextBox.isDisplayed();
return NextDefInDeliveryFrequencyDateDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NextDefInDeliveryFrequencyDateDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NextDefInDeliveryFrequencyDateDTextBox).perform();
NextDefInDeliveryFrequencyDateDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SystemInventoryControlDropDown(String attributeName, String expectedValue){
if(SystemInventoryControlDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SystemInventoryControlDropDown(){
try{
SystemInventoryControlDropDown.isDisplayed();
return SystemInventoryControlDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SystemInventoryControlDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (SystemInventoryControlDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_SystemInventoryControlDropDown(String inputdata){
new Select (SystemInventoryControlDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SystemInventoryControlDropDown(){
return new Select (SystemInventoryControlDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SystemInventoryControlDropDown(){
return new Select (SystemInventoryControlDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_ProductDataTableWebElement(){
ProductDataTableWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ProductDataTableWebElement(){
return ProductDataTableWebElement.getText();
}

public void assertText_ProductDataTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ProductDataTableWebElement.getText());
}

public boolean verifyText_ProductDataTableWebElement(String expectedValue){
if(ProductDataTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductDataTableWebElement(String attributeName, String expectedValue){
if(ProductDataTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductDataTableWebElement(){
try{
ProductDataTableWebElement.isDisplayed();
return ProductDataTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddCIButton(){
AddCIButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddCIButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddCIButton).click(AddCIButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddCIButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddCIButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddCIButton(String attributeName, String expectedValue){
if(AddCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddCIButton(){
try{
AddCIButton.isDisplayed();
return AddCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddressDataTableWebElement(){
AddressDataTableWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_AddressDataTableWebElement(){
return AddressDataTableWebElement.getText();
}

public void assertText_AddressDataTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, AddressDataTableWebElement.getText());
}

public boolean verifyText_AddressDataTableWebElement(String expectedValue){
if(AddressDataTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddressDataTableWebElement(String attributeName, String expectedValue){
if(AddressDataTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressDataTableWebElement(){
try{
AddressDataTableWebElement.isDisplayed();
return AddressDataTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddNewAddressButton(){
AddNewAddressButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddNewAddressButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddNewAddressButton).click(AddNewAddressButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddNewAddressButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddNewAddressButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddNewAddressButton(String attributeName, String expectedValue){
if(AddNewAddressButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddNewAddressButton(){
try{
AddNewAddressButton.isDisplayed();
return AddNewAddressButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ContactDataTableWebElement(){
ContactDataTableWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ContactDataTableWebElement(){
return ContactDataTableWebElement.getText();
}

public void assertText_ContactDataTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ContactDataTableWebElement.getText());
}

public boolean verifyText_ContactDataTableWebElement(String expectedValue){
if(ContactDataTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactDataTableWebElement(String attributeName, String expectedValue){
if(ContactDataTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactDataTableWebElement(){
try{
ContactDataTableWebElement.isDisplayed();
return ContactDataTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddNewContactButton(){
AddNewContactButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddNewContactButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddNewContactButton).click(AddNewContactButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddNewContactButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddNewContactButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddNewContactButton(String attributeName, String expectedValue){
if(AddNewContactButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddNewContactButton(){
try{
AddNewContactButton.isDisplayed();
return AddNewContactButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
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
try{
SaveButton.isDisplayed();
return SaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelButton(){
CancelButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CancelButton).click(CancelButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelButton(String attributeName, String expectedValue){
if(CancelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelButton(){
try{
CancelButton.isDisplayed();
return CancelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
