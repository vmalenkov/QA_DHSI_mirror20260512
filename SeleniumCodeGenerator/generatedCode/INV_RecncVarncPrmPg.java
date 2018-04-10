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
public class INV_RecncVarncPrmPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form']/table[1]/tbody/tr/th[contains(., 'Reconcile Variance Parameters')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:RVP_CountNumber_inText']")
private WebElement CountNumberTextBox;

@FindBy(how=How.XPATH, using=".//*[@value='Retrieve Count']")
private WebElement RetrieveCountButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:RVP_sortSequence_dLst']")
private WebElement SortSequenceDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2636-3']")
private WebElement CreateVarianceReportButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2637']")
private WebElement RecountButton;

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

public void fill_CountNumberTextBox(String expectedValue, long millis) throws Exception {
CountNumberTextBox.clear();
if(expectedValue.trim().length()>0){
CountNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CountNumberTextBox(){
CountNumberTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CountNumberTextBox(){
CountNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CountNumberTextBox(){
return CountNumberTextBox.getAttribute("value");
}

public void assertText_CountNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CountNumberTextBox.getText());
}

public boolean verifyText_CountNumberTextBox(String expectedValue){
if(CountNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CountNumberTextBox(String attributeName, String expectedValue){
if(CountNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CountNumberTextBox(){
try{
CountNumberTextBox.isDisplayed();
return CountNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CountNumberTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CountNumberTextBox).perform();
CountNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RetrieveCountButton(){
RetrieveCountButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RetrieveCountButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RetrieveCountButton).click(RetrieveCountButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RetrieveCountButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RetrieveCountButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RetrieveCountButton(String attributeName, String expectedValue){
if(RetrieveCountButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RetrieveCountButton(){
try{
RetrieveCountButton.isDisplayed();
return RetrieveCountButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SortSequenceDropDown(String attributeName, String expectedValue){
if(SortSequenceDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SortSequenceDropDown(){
try{
SortSequenceDropDown.isDisplayed();
return SortSequenceDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SortSequenceDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (SortSequenceDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_SortSequenceDropDown(String inputdata){
new Select (SortSequenceDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SortSequenceDropDown(){
return new Select (SortSequenceDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SortSequenceDropDown(){
return new Select (SortSequenceDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_CreateVarianceReportButton(){
CreateVarianceReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateVarianceReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateVarianceReportButton).click(CreateVarianceReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateVarianceReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateVarianceReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateVarianceReportButton(String attributeName, String expectedValue){
if(CreateVarianceReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateVarianceReportButton(){
try{
CreateVarianceReportButton.isDisplayed();
return CreateVarianceReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RecountButton(){
RecountButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RecountButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RecountButton).click(RecountButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RecountButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RecountButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RecountButton(String attributeName, String expectedValue){
if(RecountButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RecountButton(){
try{
RecountButton.isDisplayed();
return RecountButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
