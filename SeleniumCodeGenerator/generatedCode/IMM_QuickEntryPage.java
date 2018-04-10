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
public class IMM_QuickEntryPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientQuickEntryButtonId:commandButtonId']")
private WebElement QuickEntryButton;

@FindBy(how=How.XPATH, using=".//*[@id='layout-toolbar-title']")
private WebElement QuickEntryLabel;
private String defaultvalue_QuickEntryLabel = "Client Quick Entry";
public String defaultvalue_QuickEntryLabel (){
return defaultvalue_QuickEntryLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:personalInfo_Name:lastName1:inputText']")
private WebElement LastNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:personalInfo_Name:firstName1:inputText']")
private WebElement FirstNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:birthDateAge1:birthDate:dateInput_input']")
private WebElement DOBTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:personalInfo_Gender:iTermSelectOneMenu_label']")
private WebElement GenderDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:phoneNumber1:phoneNumberId:inputMask']")
private WebElement PhoneTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:phoneNumber1:usageId:iTermSelectOneMenu_label']")
private WebElement PhoneUsageDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:Address:addressTypeId:iTermSelectOneMenu_label']")
private WebElement AddressTypeDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:Address:addressTypeId:iTermSelectOneMenu']/div[3]/span")
private WebElement AddressTypeButton;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:Address:addressTypeId:iTermSelectOneMenu_1']")
private WebElement HomeLabel;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:Address:streetNumberId:inputText']")
private WebElement StreetNoTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:Address:streetNameId:inputText']")
private WebElement StreetNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:Address:streetTypeId:iTermSelectOneMenu_label']")
private WebElement StreetTypeDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:Address:streetTypeId:iTermSelectOneMenu']/div[3]/span")
private WebElement StreetTypeButton;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:Address:streetTypeId:iTermSelectOneMenu_6']")
private WebElement AvenueLabel;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:Address:regionId:provinceId:iTermSelectOneMenu']/div[3]/span")
private WebElement ProvinceButton;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:Address:regionId:provinceId:iTermSelectOneMenu_9']")
private WebElement ProvinceLabel;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:Address:regionId:cityId:autoComplete_input']")
private WebElement CityTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:Address:postalCodeId:inputMask']")
private WebElement PostalCodeTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:schoolOrgFinder:orgNameAutoComplete:autoComplete_input']")
private WebElement SchoolTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:studentsOnly_SchoolYear:selectOneMenu_label']")
private WebElement SchoolYearDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:studentsOnly_Grade:iTermSelectOneMenu_label']")
private WebElement GradeDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='actionMenuSave:commandButtonId']")
private WebElement SaveButton;

@FindBy(how=How.XPATH, using=".//*[@id='infoMessage_container']/div/div/div[2]/span")
private WebElement ClientSavedLabel;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:Address:regionId:cityId:autoComplete_panel']/ul/li/span")
private WebElement CityLabel;

@FindBy(how=How.XPATH, using=".//*[@title='Help']")
private WebElement HelpButton;

@FindBy(how=How.XPATH, using=".//*[@id='j_id_3_5hi:j_id_3_5hm']")
private WebElement ContactUsLink;

@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:confirmCreateUpdate']/div[1]")
private WebElement ConfirmDuplicateLabel;
private String defaultvalue_ConfirmDuplicateLabel = "Confirm Create/Update Client";
public String defaultvalue_ConfirmDuplicateLabel (){
return defaultvalue_ConfirmDuplicateLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='clientQuickEntryForm:doConfirmButton']")
private WebElement ConfirmDuplicateButton;

@FindBy(how=How.XPATH, using=".//*[@id='uiContextHeaderCCId:uiContextHeaderList:0:uiContextHeaderPanelheaderGridId:1:j_id_3_2pr']/div[2]")
private WebElement ClientSetInContextLabel;

public void click_QuickEntryButton(){
QuickEntryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QuickEntryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QuickEntryButton).click(QuickEntryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QuickEntryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QuickEntryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_QuickEntryButton(String attributeName, String expectedValue){
if(QuickEntryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QuickEntryButton(){
try{
QuickEntryButton.isDisplayed();
return QuickEntryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_QuickEntryLabel(){
QuickEntryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QuickEntryLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QuickEntryLabel).click(QuickEntryLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QuickEntryLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QuickEntryLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_QuickEntryLabel(){
return QuickEntryLabel.getText();
}

public void assertText_QuickEntryLabel(String expectedValue){
Assert.assertEquals(expectedValue, QuickEntryLabel.getText());
}

public boolean verifyText_QuickEntryLabel(String expectedValue){
if(QuickEntryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_QuickEntryLabel(String attributeName, String expectedValue){
if(QuickEntryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QuickEntryLabel(){
try{
QuickEntryLabel.isDisplayed();
return QuickEntryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QuickEntryLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QuickEntryLabel).perform();
QuickEntryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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
try{
LastNameTextBox.isDisplayed();
return LastNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
FirstNameTextBox.isDisplayed();
return FirstNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameTextBox).perform();
FirstNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DOBTextBox(String expectedValue, long millis) throws Exception {
DOBTextBox.clear();
if(expectedValue.trim().length()>0){
DOBTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DOBTextBox(){
DOBTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DOBTextBox(){
DOBTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DOBTextBox(){
try{
DOBTextBox.isDisplayed();
return DOBTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DOBTextBox).perform();
DOBTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenderDropDown(String attributeName, String expectedValue){
if(GenderDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenderDropDown(){
try{
GenderDropDown.isDisplayed();
return GenderDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GenderDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (GenderDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_GenderDropDown(String inputdata){
new Select (GenderDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_GenderDropDown(){
return new Select (GenderDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_GenderDropDown(){
return new Select (GenderDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_PhoneTextBox(String expectedValue, long millis) throws Exception {
PhoneTextBox.clear();
if(expectedValue.trim().length()>0){
PhoneTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PhoneTextBox(){
PhoneTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PhoneTextBox(){
PhoneTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PhoneTextBox(){
return PhoneTextBox.getAttribute("value");
}

public void assertText_PhoneTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PhoneTextBox.getText());
}

public boolean verifyText_PhoneTextBox(String expectedValue){
if(PhoneTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PhoneTextBox(String attributeName, String expectedValue){
if(PhoneTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PhoneTextBox(){
try{
PhoneTextBox.isDisplayed();
return PhoneTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PhoneTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PhoneTextBox).perform();
PhoneTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PhoneUsageDropDown(String attributeName, String expectedValue){
if(PhoneUsageDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PhoneUsageDropDown(){
try{
PhoneUsageDropDown.isDisplayed();
return PhoneUsageDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PhoneUsageDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (PhoneUsageDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_PhoneUsageDropDown(String inputdata){
new Select (PhoneUsageDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PhoneUsageDropDown(){
return new Select (PhoneUsageDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PhoneUsageDropDown(){
return new Select (PhoneUsageDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_AddressTypeDropDown(String attributeName, String expectedValue){
if(AddressTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTypeDropDown(){
try{
AddressTypeDropDown.isDisplayed();
return AddressTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AddressTypeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (AddressTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_AddressTypeDropDown(String inputdata){
new Select (AddressTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_AddressTypeDropDown(){
return new Select (AddressTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_AddressTypeDropDown(){
return new Select (AddressTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_AddressTypeButton(){
AddressTypeButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypeButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddressTypeButton).click(AddressTypeButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddressTypeButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddressTypeButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddressTypeButton(String attributeName, String expectedValue){
if(AddressTypeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTypeButton(){
try{
AddressTypeButton.isDisplayed();
return AddressTypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HomeLabel(){
HomeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HomeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HomeLabel).click(HomeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HomeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HomeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HomeLabel(){
return HomeLabel.getText();
}

public void assertText_HomeLabel(String expectedValue){
Assert.assertEquals(expectedValue, HomeLabel.getText());
}

public boolean verifyText_HomeLabel(String expectedValue){
if(HomeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HomeLabel(String attributeName, String expectedValue){
if(HomeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HomeLabel(){
try{
HomeLabel.isDisplayed();
return HomeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HomeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HomeLabel).perform();
HomeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_StreetNoTextBox(String expectedValue, long millis) throws Exception {
StreetNoTextBox.clear();
if(expectedValue.trim().length()>0){
StreetNoTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetNoTextBox(){
StreetNoTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StreetNoTextBox(){
StreetNoTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_StreetNoTextBox(){
return StreetNoTextBox.getAttribute("value");
}

public void assertText_StreetNoTextBox(String expectedValue){
Assert.assertEquals(expectedValue, StreetNoTextBox.getText());
}

public boolean verifyText_StreetNoTextBox(String expectedValue){
if(StreetNoTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StreetNoTextBox(String attributeName, String expectedValue){
if(StreetNoTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetNoTextBox(){
try{
StreetNoTextBox.isDisplayed();
return StreetNoTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetNoTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StreetNoTextBox).perform();
StreetNoTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_StreetNameTextBox(String expectedValue, long millis) throws Exception {
StreetNameTextBox.clear();
if(expectedValue.trim().length()>0){
StreetNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetNameTextBox(){
StreetNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StreetNameTextBox(){
StreetNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_StreetNameTextBox(){
try{
StreetNameTextBox.isDisplayed();
return StreetNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StreetNameTextBox).perform();
StreetNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_StreetTypeDropDown(String attributeName, String expectedValue){
if(StreetTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetTypeDropDown(){
try{
StreetTypeDropDown.isDisplayed();
return StreetTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_StreetTypeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (StreetTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_StreetTypeDropDown(String inputdata){
new Select (StreetTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_StreetTypeDropDown(){
return new Select (StreetTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_StreetTypeDropDown(){
return new Select (StreetTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_StreetTypeButton(){
StreetTypeButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StreetTypeButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StreetTypeButton).click(StreetTypeButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StreetTypeButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StreetTypeButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_StreetTypeButton(String attributeName, String expectedValue){
if(StreetTypeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetTypeButton(){
try{
StreetTypeButton.isDisplayed();
return StreetTypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AvenueLabel(){
AvenueLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AvenueLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AvenueLabel).click(AvenueLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AvenueLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AvenueLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_AvenueLabel(){
return AvenueLabel.getText();
}

public void assertText_AvenueLabel(String expectedValue){
Assert.assertEquals(expectedValue, AvenueLabel.getText());
}

public boolean verifyText_AvenueLabel(String expectedValue){
if(AvenueLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AvenueLabel(String attributeName, String expectedValue){
if(AvenueLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AvenueLabel(){
try{
AvenueLabel.isDisplayed();
return AvenueLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AvenueLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AvenueLabel).perform();
AvenueLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProvinceButton(){
ProvinceButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProvinceButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProvinceButton).click(ProvinceButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProvinceButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProvinceButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProvinceButton(String attributeName, String expectedValue){
if(ProvinceButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProvinceButton(){
try{
ProvinceButton.isDisplayed();
return ProvinceButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProvinceLabel(){
ProvinceLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProvinceLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProvinceLabel).click(ProvinceLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProvinceLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProvinceLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ProvinceLabel(){
return ProvinceLabel.getText();
}

public void assertText_ProvinceLabel(String expectedValue){
Assert.assertEquals(expectedValue, ProvinceLabel.getText());
}

public boolean verifyText_ProvinceLabel(String expectedValue){
if(ProvinceLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProvinceLabel(String attributeName, String expectedValue){
if(ProvinceLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProvinceLabel(){
try{
ProvinceLabel.isDisplayed();
return ProvinceLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProvinceLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProvinceLabel).perform();
ProvinceLabel.click();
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

public void fill_PostalCodeTextBox(String expectedValue, long millis) throws Exception {
PostalCodeTextBox.clear();
if(expectedValue.trim().length()>0){
PostalCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PostalCodeTextBox(){
PostalCodeTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PostalCodeTextBox(){
PostalCodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PostalCodeTextBox(){
try{
PostalCodeTextBox.isDisplayed();
return PostalCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PostalCodeTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PostalCodeTextBox).perform();
PostalCodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_SchoolTextBox(String expectedValue, long millis) throws Exception {
SchoolTextBox.clear();
if(expectedValue.trim().length()>0){
SchoolTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SchoolTextBox(){
SchoolTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SchoolTextBox(){
SchoolTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SchoolTextBox(){
return SchoolTextBox.getAttribute("value");
}

public void assertText_SchoolTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SchoolTextBox.getText());
}

public boolean verifyText_SchoolTextBox(String expectedValue){
if(SchoolTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SchoolTextBox(String attributeName, String expectedValue){
if(SchoolTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SchoolTextBox(){
try{
SchoolTextBox.isDisplayed();
return SchoolTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SchoolTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SchoolTextBox).perform();
SchoolTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SchoolYearDropDown(String attributeName, String expectedValue){
if(SchoolYearDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SchoolYearDropDown(){
try{
SchoolYearDropDown.isDisplayed();
return SchoolYearDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SchoolYearDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (SchoolYearDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_SchoolYearDropDown(String inputdata){
new Select (SchoolYearDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SchoolYearDropDown(){
return new Select (SchoolYearDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SchoolYearDropDown(){
return new Select (SchoolYearDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_GradeDropDown(String attributeName, String expectedValue){
if(GradeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GradeDropDown(){
try{
GradeDropDown.isDisplayed();
return GradeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GradeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (GradeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_GradeDropDown(String inputdata){
new Select (GradeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_GradeDropDown(){
return new Select (GradeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_GradeDropDown(){
return new Select (GradeDropDown).getFirstSelectedOption().getAttribute("value");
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

public void click_ClientSavedLabel(){
ClientSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientSavedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSavedLabel).click(ClientSavedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientSavedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientSavedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ClientSavedLabel(){
return ClientSavedLabel.getText();
}

public void assertText_ClientSavedLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientSavedLabel.getText());
}

public boolean verifyText_ClientSavedLabel(String expectedValue){
if(ClientSavedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientSavedLabel(String attributeName, String expectedValue){
if(ClientSavedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSavedLabel(){
try{
ClientSavedLabel.isDisplayed();
return ClientSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientSavedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSavedLabel).perform();
ClientSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CityLabel(){
CityLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CityLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CityLabel).click(CityLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CityLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CityLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CityLabel(){
return CityLabel.getText();
}

public void assertText_CityLabel(String expectedValue){
Assert.assertEquals(expectedValue, CityLabel.getText());
}

public boolean verifyText_CityLabel(String expectedValue){
if(CityLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CityLabel(String attributeName, String expectedValue){
if(CityLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CityLabel(){
try{
CityLabel.isDisplayed();
return CityLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CityLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CityLabel).perform();
CityLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HelpButton(){
HelpButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HelpButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HelpButton).click(HelpButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HelpButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HelpButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HelpButton(String attributeName, String expectedValue){
if(HelpButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HelpButton(){
try{
HelpButton.isDisplayed();
return HelpButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ContactUsLink(){
ContactUsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsLink).click(ContactUsLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContactUsLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ContactUsLink(){
return ContactUsLink.getText();
}

public void assertText_ContactUsLink(String expectedValue){
Assert.assertEquals(expectedValue, ContactUsLink.getText());
}

public boolean verifyText_ContactUsLink(String expectedValue){
if(ContactUsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactUsLink(String attributeName, String expectedValue){
if(ContactUsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactUsLink(){
try{
ContactUsLink.isDisplayed();
return ContactUsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactUsLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsLink).perform();
ContactUsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmDuplicateLabel(){
ConfirmDuplicateLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmDuplicateLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmDuplicateLabel).click(ConfirmDuplicateLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmDuplicateLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConfirmDuplicateLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ConfirmDuplicateLabel(){
return ConfirmDuplicateLabel.getText();
}

public void assertText_ConfirmDuplicateLabel(String expectedValue){
Assert.assertEquals(expectedValue, ConfirmDuplicateLabel.getText());
}

public boolean verifyText_ConfirmDuplicateLabel(String expectedValue){
if(ConfirmDuplicateLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ConfirmDuplicateLabel(String attributeName, String expectedValue){
if(ConfirmDuplicateLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConfirmDuplicateLabel(){
try{
ConfirmDuplicateLabel.isDisplayed();
return ConfirmDuplicateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ConfirmDuplicateLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmDuplicateLabel).perform();
ConfirmDuplicateLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmDuplicateButton(){
ConfirmDuplicateButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmDuplicateButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmDuplicateButton).click(ConfirmDuplicateButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmDuplicateButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConfirmDuplicateButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ConfirmDuplicateButton(String attributeName, String expectedValue){
if(ConfirmDuplicateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConfirmDuplicateButton(){
try{
ConfirmDuplicateButton.isDisplayed();
return ConfirmDuplicateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClientSetInContextLabel(){
ClientSetInContextLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientSetInContextLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSetInContextLabel).click(ClientSetInContextLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientSetInContextLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientSetInContextLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ClientSetInContextLabel(){
return ClientSetInContextLabel.getText();
}

public void assertText_ClientSetInContextLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientSetInContextLabel.getText());
}

public boolean verifyText_ClientSetInContextLabel(String expectedValue){
if(ClientSetInContextLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientSetInContextLabel(String attributeName, String expectedValue){
if(ClientSetInContextLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSetInContextLabel(){
try{
ClientSetInContextLabel.isDisplayed();
return ClientSetInContextLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientSetInContextLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSetInContextLabel).perform();
ClientSetInContextLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
