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
public class INV_ContractDetailsPG extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form']/table[1]/tbody/tr/th[contains(.,'Contract')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1777']")
private WebElement SupplierCodeDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1780']")
private WebElement ContractTypeDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1769']")
private WebElement StatusLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:effectiveStartDate_year']")
private WebElement EffectiveFromYTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:effectiveStartDate_month']")
private WebElement EffectiveFromMTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:effectiveStartDate']")
private WebElement EffectiveFromDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:effectiveEndDate_year']")
private WebElement EffectiveToYTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:effectiveEndDate_month']")
private WebElement EffectiveToMTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:effectiveEndDate']")
private WebElement EffectiveToDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:procurementLeadTimeId']")
private WebElement ProcurementLeadTimeTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1820']")
private WebElement ProcurementLeadTimeUOMDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1839']")
private WebElement RemoveFromContractButton;

@FindBy(how=How.XPATH, using=".//table [@ id='form:newids1842']/tbody")
private WebElement HPsTableWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1841']")
private WebElement AddHPsButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1870']")
private WebElement CancelProductButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1872']")
private WebElement AddProductButton;

@FindBy(how=How.XPATH, using=".//table [@ id='form:productHtmlTable']/tbody")
private WebElement ProductsTableWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1915d']")
private WebElement AmendContractButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1915aa']")
private WebElement ViewHistoryButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1915b']")
private WebElement SuspendContractButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1915c']")
private WebElement LandContractButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1917']")
private WebElement AddAttachmentsButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1918']")
private WebElement CreateCopyButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1919']")
private WebElement SaveContractButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1920']")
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

public boolean verifyAttribute_SupplierCodeDropDown(String attributeName, String expectedValue){
if(SupplierCodeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SupplierCodeDropDown(){
try{
SupplierCodeDropDown.isDisplayed();
return SupplierCodeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SupplierCodeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (SupplierCodeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_SupplierCodeDropDown(String inputdata){
new Select (SupplierCodeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SupplierCodeDropDown(){
return new Select (SupplierCodeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SupplierCodeDropDown(){
return new Select (SupplierCodeDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_ContractTypeDropDown(String attributeName, String expectedValue){
if(ContractTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContractTypeDropDown(){
try{
ContractTypeDropDown.isDisplayed();
return ContractTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ContractTypeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ContractTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ContractTypeDropDown(String inputdata){
new Select (ContractTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ContractTypeDropDown(){
return new Select (ContractTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ContractTypeDropDown(){
return new Select (ContractTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_StatusLabel(){
StatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StatusLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StatusLabel).click(StatusLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StatusLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StatusLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_StatusLabel(){
return StatusLabel.getText();
}

public void assertText_StatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, StatusLabel.getText());
}

public boolean verifyText_StatusLabel(String expectedValue){
if(StatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StatusLabel(String attributeName, String expectedValue){
if(StatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StatusLabel(){
try{
StatusLabel.isDisplayed();
return StatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StatusLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StatusLabel).perform();
StatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public void fill_EffectiveToYTextBox(String expectedValue, long millis) throws Exception {
EffectiveToYTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveToYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveToYTextBox(){
EffectiveToYTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveToYTextBox(){
EffectiveToYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveToYTextBox(){
return EffectiveToYTextBox.getAttribute("value");
}

public void assertText_EffectiveToYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveToYTextBox.getText());
}

public boolean verifyText_EffectiveToYTextBox(String expectedValue){
if(EffectiveToYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveToYTextBox(String attributeName, String expectedValue){
if(EffectiveToYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveToYTextBox(){
try{
EffectiveToYTextBox.isDisplayed();
return EffectiveToYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveToYTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveToYTextBox).perform();
EffectiveToYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveToMTextBox(String expectedValue, long millis) throws Exception {
EffectiveToMTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveToMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveToMTextBox(){
EffectiveToMTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveToMTextBox(){
EffectiveToMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveToMTextBox(){
return EffectiveToMTextBox.getAttribute("value");
}

public void assertText_EffectiveToMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveToMTextBox.getText());
}

public boolean verifyText_EffectiveToMTextBox(String expectedValue){
if(EffectiveToMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveToMTextBox(String attributeName, String expectedValue){
if(EffectiveToMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveToMTextBox(){
try{
EffectiveToMTextBox.isDisplayed();
return EffectiveToMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveToMTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveToMTextBox).perform();
EffectiveToMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveToDTextBox(String expectedValue, long millis) throws Exception {
EffectiveToDTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveToDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveToDTextBox(){
EffectiveToDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveToDTextBox(){
EffectiveToDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveToDTextBox(){
return EffectiveToDTextBox.getAttribute("value");
}

public void assertText_EffectiveToDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveToDTextBox.getText());
}

public boolean verifyText_EffectiveToDTextBox(String expectedValue){
if(EffectiveToDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveToDTextBox(String attributeName, String expectedValue){
if(EffectiveToDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveToDTextBox(){
try{
EffectiveToDTextBox.isDisplayed();
return EffectiveToDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveToDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveToDTextBox).perform();
EffectiveToDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ProcurementLeadTimeTextBox(String expectedValue, long millis) throws Exception {
ProcurementLeadTimeTextBox.clear();
if(expectedValue.trim().length()>0){
ProcurementLeadTimeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProcurementLeadTimeTextBox(){
ProcurementLeadTimeTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProcurementLeadTimeTextBox(){
ProcurementLeadTimeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ProcurementLeadTimeTextBox(){
return ProcurementLeadTimeTextBox.getAttribute("value");
}

public void assertText_ProcurementLeadTimeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProcurementLeadTimeTextBox.getText());
}

public boolean verifyText_ProcurementLeadTimeTextBox(String expectedValue){
if(ProcurementLeadTimeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProcurementLeadTimeTextBox(String attributeName, String expectedValue){
if(ProcurementLeadTimeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProcurementLeadTimeTextBox(){
try{
ProcurementLeadTimeTextBox.isDisplayed();
return ProcurementLeadTimeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProcurementLeadTimeTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProcurementLeadTimeTextBox).perform();
ProcurementLeadTimeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProcurementLeadTimeUOMDropDown(String attributeName, String expectedValue){
if(ProcurementLeadTimeUOMDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProcurementLeadTimeUOMDropDown(){
try{
ProcurementLeadTimeUOMDropDown.isDisplayed();
return ProcurementLeadTimeUOMDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ProcurementLeadTimeUOMDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ProcurementLeadTimeUOMDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ProcurementLeadTimeUOMDropDown(String inputdata){
new Select (ProcurementLeadTimeUOMDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ProcurementLeadTimeUOMDropDown(){
return new Select (ProcurementLeadTimeUOMDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ProcurementLeadTimeUOMDropDown(){
return new Select (ProcurementLeadTimeUOMDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_RemoveFromContractButton(){
RemoveFromContractButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RemoveFromContractButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RemoveFromContractButton).click(RemoveFromContractButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RemoveFromContractButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RemoveFromContractButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RemoveFromContractButton(String attributeName, String expectedValue){
if(RemoveFromContractButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RemoveFromContractButton(){
try{
RemoveFromContractButton.isDisplayed();
return RemoveFromContractButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HPsTableWebElement(){
HPsTableWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPsTableWebElement(){
return HPsTableWebElement.getText();
}

public void assertText_HPsTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, HPsTableWebElement.getText());
}

public boolean verifyText_HPsTableWebElement(String expectedValue){
if(HPsTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPsTableWebElement(String attributeName, String expectedValue){
if(HPsTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPsTableWebElement(){
try{
HPsTableWebElement.isDisplayed();
return HPsTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddHPsButton(){
AddHPsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddHPsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddHPsButton).click(AddHPsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddHPsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddHPsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddHPsButton(String attributeName, String expectedValue){
if(AddHPsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddHPsButton(){
try{
AddHPsButton.isDisplayed();
return AddHPsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelProductButton(){
CancelProductButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelProductButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CancelProductButton).click(CancelProductButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelProductButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelProductButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelProductButton(String attributeName, String expectedValue){
if(CancelProductButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelProductButton(){
try{
CancelProductButton.isDisplayed();
return CancelProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddProductButton(){
AddProductButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddProductButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddProductButton).click(AddProductButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddProductButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddProductButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddProductButton(String attributeName, String expectedValue){
if(AddProductButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddProductButton(){
try{
AddProductButton.isDisplayed();
return AddProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductsTableWebElement(){
ProductsTableWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ProductsTableWebElement(){
return ProductsTableWebElement.getText();
}

public void assertText_ProductsTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ProductsTableWebElement.getText());
}

public boolean verifyText_ProductsTableWebElement(String expectedValue){
if(ProductsTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductsTableWebElement(String attributeName, String expectedValue){
if(ProductsTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductsTableWebElement(){
try{
ProductsTableWebElement.isDisplayed();
return ProductsTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AmendContractButton(){
AmendContractButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AmendContractButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AmendContractButton).click(AmendContractButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AmendContractButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AmendContractButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AmendContractButton(String attributeName, String expectedValue){
if(AmendContractButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AmendContractButton(){
try{
AmendContractButton.isDisplayed();
return AmendContractButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ViewHistoryButton(){
ViewHistoryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewHistoryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ViewHistoryButton).click(ViewHistoryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewHistoryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewHistoryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewHistoryButton(String attributeName, String expectedValue){
if(ViewHistoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewHistoryButton(){
try{
ViewHistoryButton.isDisplayed();
return ViewHistoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SuspendContractButton(){
SuspendContractButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SuspendContractButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SuspendContractButton).click(SuspendContractButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SuspendContractButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SuspendContractButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SuspendContractButton(String attributeName, String expectedValue){
if(SuspendContractButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SuspendContractButton(){
try{
SuspendContractButton.isDisplayed();
return SuspendContractButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_LandContractButton(){
LandContractButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LandContractButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LandContractButton).click(LandContractButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LandContractButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LandContractButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LandContractButton(String attributeName, String expectedValue){
if(LandContractButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LandContractButton(){
try{
LandContractButton.isDisplayed();
return LandContractButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddAttachmentsButton(){
AddAttachmentsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAttachmentsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddAttachmentsButton).click(AddAttachmentsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAttachmentsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddAttachmentsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddAttachmentsButton(String attributeName, String expectedValue){
if(AddAttachmentsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddAttachmentsButton(){
try{
AddAttachmentsButton.isDisplayed();
return AddAttachmentsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateCopyButton(){
CreateCopyButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateCopyButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateCopyButton).click(CreateCopyButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateCopyButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateCopyButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateCopyButton(String attributeName, String expectedValue){
if(CreateCopyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateCopyButton(){
try{
CreateCopyButton.isDisplayed();
return CreateCopyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveContractButton(){
SaveContractButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveContractButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveContractButton).click(SaveContractButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveContractButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveContractButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveContractButton(String attributeName, String expectedValue){
if(SaveContractButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveContractButton(){
try{
SaveContractButton.isDisplayed();
return SaveContractButton;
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
