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
public class INV_CreateEditCntPrPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form']/table[1]/tbody/tr/th[contains(., 'Create/Edit Count Parameters')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:MPIC_countDate_inDate_year']")
private WebElement CountDateYTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:MPIC_countDate_inDate_month']")
private WebElement CountDateMTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:MPIC_countDate_inDate']")
private WebElement CountDateDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:createPhyscalCountHPTypeahead']")
private WebElement HPDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:countType_dLst']")
private WebElement CountTypeDropDown;

@FindBy(how=How.XPATH, using=".//*[@value='Save']")
private WebElement SaveButton;

@FindBy(how=How.XPATH, using=".//*[@value='Add Catalogue Items']")
private WebElement AddCatalogueItemsButton;

@FindBy(how=How.XPATH, using=".//*[@value='Show Selected Parameters']")
private WebElement ShowSelectedParametersButton;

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

public void fill_CountDateYTextBox(String expectedValue, long millis) throws Exception {
CountDateYTextBox.clear();
if(expectedValue.trim().length()>0){
CountDateYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CountDateYTextBox(){
CountDateYTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CountDateYTextBox(){
CountDateYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CountDateYTextBox(){
return CountDateYTextBox.getAttribute("value");
}

public void assertText_CountDateYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CountDateYTextBox.getText());
}

public boolean verifyText_CountDateYTextBox(String expectedValue){
if(CountDateYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CountDateYTextBox(String attributeName, String expectedValue){
if(CountDateYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CountDateYTextBox(){
try{
CountDateYTextBox.isDisplayed();
return CountDateYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CountDateYTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CountDateYTextBox).perform();
CountDateYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_CountDateMTextBox(String expectedValue, long millis) throws Exception {
CountDateMTextBox.clear();
if(expectedValue.trim().length()>0){
CountDateMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CountDateMTextBox(){
CountDateMTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CountDateMTextBox(){
CountDateMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CountDateMTextBox(){
return CountDateMTextBox.getAttribute("value");
}

public void assertText_CountDateMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CountDateMTextBox.getText());
}

public boolean verifyText_CountDateMTextBox(String expectedValue){
if(CountDateMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CountDateMTextBox(String attributeName, String expectedValue){
if(CountDateMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CountDateMTextBox(){
try{
CountDateMTextBox.isDisplayed();
return CountDateMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CountDateMTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CountDateMTextBox).perform();
CountDateMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_CountDateDTextBox(String expectedValue, long millis) throws Exception {
CountDateDTextBox.clear();
if(expectedValue.trim().length()>0){
CountDateDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CountDateDTextBox(){
CountDateDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CountDateDTextBox(){
CountDateDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CountDateDTextBox(){
return CountDateDTextBox.getAttribute("value");
}

public void assertText_CountDateDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CountDateDTextBox.getText());
}

public boolean verifyText_CountDateDTextBox(String expectedValue){
if(CountDateDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CountDateDTextBox(String attributeName, String expectedValue){
if(CountDateDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CountDateDTextBox(){
try{
CountDateDTextBox.isDisplayed();
return CountDateDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CountDateDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CountDateDTextBox).perform();
CountDateDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HPDropDown(String attributeName, String expectedValue){
if(HPDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPDropDown(){
try{
HPDropDown.isDisplayed();
return HPDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (HPDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_HPDropDown(String inputdata){
new Select (HPDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_HPDropDown(){
return new Select (HPDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_HPDropDown(){
return new Select (HPDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_CountTypeDropDown(String attributeName, String expectedValue){
if(CountTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CountTypeDropDown(){
try{
CountTypeDropDown.isDisplayed();
return CountTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CountTypeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (CountTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_CountTypeDropDown(String inputdata){
new Select (CountTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_CountTypeDropDown(){
return new Select (CountTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_CountTypeDropDown(){
return new Select (CountTypeDropDown).getFirstSelectedOption().getAttribute("value");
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

public void click_AddCatalogueItemsButton(){
AddCatalogueItemsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddCatalogueItemsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddCatalogueItemsButton).click(AddCatalogueItemsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddCatalogueItemsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddCatalogueItemsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddCatalogueItemsButton(String attributeName, String expectedValue){
if(AddCatalogueItemsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddCatalogueItemsButton(){
try{
AddCatalogueItemsButton.isDisplayed();
return AddCatalogueItemsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ShowSelectedParametersButton(){
ShowSelectedParametersButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowSelectedParametersButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShowSelectedParametersButton).click(ShowSelectedParametersButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowSelectedParametersButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowSelectedParametersButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowSelectedParametersButton(String attributeName, String expectedValue){
if(ShowSelectedParametersButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowSelectedParametersButton(){
try{
ShowSelectedParametersButton.isDisplayed();
return ShowSelectedParametersButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
