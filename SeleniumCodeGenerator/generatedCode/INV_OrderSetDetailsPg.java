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
public class INV_OrderSetDetailsPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form']/table[2]/tbody/tr/th[contains(.,'Order Set Details')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsnew1188']")
private WebElement OSNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:OSD_effectiveFromDate_inDate_year']")
private WebElement EffectiveFromYTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:OSD_effectiveFromDate_inDate_month']")
private WebElement EffectiveFromMTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:OSD_effectiveFromDate_inDate']")
private WebElement EffectiveFromDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:safetyStockLevel']")
private WebElement SafetyStockLevelTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:squareids3355']")
private WebElement SafetyStockMaximumMeasureDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:squareids3339']")
private WebElement UOMDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:squareids3399']")
private WebElement InventoryGroupLink;

@FindBy(how=How.XPATH, using=".//*[@id='form:maxStockLevel']")
private WebElement MaxStockLevelTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsnew1207']")
private WebElement RemoveCIButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsnew1209']")
private WebElement AddCIButton;

@FindBy(how=How.XPATH, using=".//table [@ id='form:catalogItemListTable']/tbody")
private WebElement CITableWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsnew1207009']")
private WebElement RemoveHPButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1841']")
private WebElement AddHPButton;

@FindBy(how=How.XPATH, using=".//table [@ id='form:holdingPointListTable']/tbody")
private WebElement HPTableWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsnew1238']")
private WebElement SaveButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsnew1239']")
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

public void fill_OSNameTextBox(String expectedValue, long millis) throws Exception {
OSNameTextBox.clear();
if(expectedValue.trim().length()>0){
OSNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OSNameTextBox(){
OSNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OSNameTextBox(){
OSNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_OSNameTextBox(){
return OSNameTextBox.getAttribute("value");
}

public void assertText_OSNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OSNameTextBox.getText());
}

public boolean verifyText_OSNameTextBox(String expectedValue){
if(OSNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OSNameTextBox(String attributeName, String expectedValue){
if(OSNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OSNameTextBox(){
try{
OSNameTextBox.isDisplayed();
return OSNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OSNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OSNameTextBox).perform();
OSNameTextBox.click();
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

public void fill_SafetyStockLevelTextBox(String expectedValue, long millis) throws Exception {
SafetyStockLevelTextBox.clear();
if(expectedValue.trim().length()>0){
SafetyStockLevelTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SafetyStockLevelTextBox(){
SafetyStockLevelTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SafetyStockLevelTextBox(){
SafetyStockLevelTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SafetyStockLevelTextBox(){
return SafetyStockLevelTextBox.getAttribute("value");
}

public void assertText_SafetyStockLevelTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SafetyStockLevelTextBox.getText());
}

public boolean verifyText_SafetyStockLevelTextBox(String expectedValue){
if(SafetyStockLevelTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SafetyStockLevelTextBox(String attributeName, String expectedValue){
if(SafetyStockLevelTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SafetyStockLevelTextBox(){
try{
SafetyStockLevelTextBox.isDisplayed();
return SafetyStockLevelTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SafetyStockLevelTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SafetyStockLevelTextBox).perform();
SafetyStockLevelTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SafetyStockMaximumMeasureDropDown(String attributeName, String expectedValue){
if(SafetyStockMaximumMeasureDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SafetyStockMaximumMeasureDropDown(){
try{
SafetyStockMaximumMeasureDropDown.isDisplayed();
return SafetyStockMaximumMeasureDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SafetyStockMaximumMeasureDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (SafetyStockMaximumMeasureDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_SafetyStockMaximumMeasureDropDown(String inputdata){
new Select (SafetyStockMaximumMeasureDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SafetyStockMaximumMeasureDropDown(){
return new Select (SafetyStockMaximumMeasureDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SafetyStockMaximumMeasureDropDown(){
return new Select (SafetyStockMaximumMeasureDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_UOMDropDown(String attributeName, String expectedValue){
if(UOMDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UOMDropDown(){
try{
UOMDropDown.isDisplayed();
return UOMDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_UOMDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (UOMDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_UOMDropDown(String inputdata){
new Select (UOMDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_UOMDropDown(){
return new Select (UOMDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_UOMDropDown(){
return new Select (UOMDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_InventoryGroupLink(){
InventoryGroupLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InventoryGroupLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryGroupLink).click(InventoryGroupLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InventoryGroupLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventoryGroupLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_InventoryGroupLink(){
return InventoryGroupLink.getText();
}

public void assertText_InventoryGroupLink(String expectedValue){
Assert.assertEquals(expectedValue, InventoryGroupLink.getText());
}

public boolean verifyText_InventoryGroupLink(String expectedValue){
if(InventoryGroupLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InventoryGroupLink(String attributeName, String expectedValue){
if(InventoryGroupLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventoryGroupLink(){
try{
InventoryGroupLink.isDisplayed();
return InventoryGroupLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InventoryGroupLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryGroupLink).perform();
InventoryGroupLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_MaxStockLevelTextBox(String expectedValue, long millis) throws Exception {
MaxStockLevelTextBox.clear();
if(expectedValue.trim().length()>0){
MaxStockLevelTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_MaxStockLevelTextBox(){
MaxStockLevelTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MaxStockLevelTextBox(){
MaxStockLevelTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_MaxStockLevelTextBox(){
return MaxStockLevelTextBox.getAttribute("value");
}

public void assertText_MaxStockLevelTextBox(String expectedValue){
Assert.assertEquals(expectedValue, MaxStockLevelTextBox.getText());
}

public boolean verifyText_MaxStockLevelTextBox(String expectedValue){
if(MaxStockLevelTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MaxStockLevelTextBox(String attributeName, String expectedValue){
if(MaxStockLevelTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MaxStockLevelTextBox(){
try{
MaxStockLevelTextBox.isDisplayed();
return MaxStockLevelTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MaxStockLevelTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MaxStockLevelTextBox).perform();
MaxStockLevelTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RemoveCIButton(){
RemoveCIButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RemoveCIButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RemoveCIButton).click(RemoveCIButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RemoveCIButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RemoveCIButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RemoveCIButton(String attributeName, String expectedValue){
if(RemoveCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RemoveCIButton(){
try{
RemoveCIButton.isDisplayed();
return RemoveCIButton;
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

public void click_CITableWebElement(){
CITableWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CITableWebElement(){
return CITableWebElement.getText();
}

public void assertText_CITableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, CITableWebElement.getText());
}

public boolean verifyText_CITableWebElement(String expectedValue){
if(CITableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CITableWebElement(String attributeName, String expectedValue){
if(CITableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CITableWebElement(){
try{
CITableWebElement.isDisplayed();
return CITableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RemoveHPButton(){
RemoveHPButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RemoveHPButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RemoveHPButton).click(RemoveHPButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RemoveHPButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RemoveHPButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RemoveHPButton(String attributeName, String expectedValue){
if(RemoveHPButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RemoveHPButton(){
try{
RemoveHPButton.isDisplayed();
return RemoveHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddHPButton(){
AddHPButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddHPButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddHPButton).click(AddHPButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddHPButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddHPButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddHPButton(String attributeName, String expectedValue){
if(AddHPButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddHPButton(){
try{
AddHPButton.isDisplayed();
return AddHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HPTableWebElement(){
HPTableWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPTableWebElement(){
return HPTableWebElement.getText();
}

public void assertText_HPTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, HPTableWebElement.getText());
}

public boolean verifyText_HPTableWebElement(String expectedValue){
if(HPTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPTableWebElement(String attributeName, String expectedValue){
if(HPTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPTableWebElement(){
try{
HPTableWebElement.isDisplayed();
return HPTableWebElement;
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
