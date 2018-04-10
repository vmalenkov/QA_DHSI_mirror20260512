package pageObjects.PHIX;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import utility.Properties;
public class PHIXDashboardPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='j_id689760804_32f45c50:headerTitle']")
private WebElement HeaderTitleLabel;
private String defaultvalue_HeaderTitleLabel = "Public Health Information Exchange";
public String defaultvalue_HeaderTitleLabel (){
return defaultvalue_HeaderTitleLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='menu']/div[2]/a")
private WebElement FileUploadButton;

@FindBy(how=How.XPATH, using=".//th[@class='ui-state-default ui-sortable-column ui-filter-column'][./span = 'Source']/input")
private WebElement GridFilterSourceTextBox;

@FindBy(how=How.XPATH, using=".//tbody [@id='form:clients_data']")
private WebElement ClientGridWebElement;

@FindBy(how=How.XPATH, using=".//thead [@id='form:clients_head']/tr")
private WebElement ClientGridHeadersWebElement;

public void click_HeaderTitleLabel(){
HeaderTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HeaderTitleLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderTitleLabel).click(HeaderTitleLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HeaderTitleLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HeaderTitleLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HeaderTitleLabel(){
return HeaderTitleLabel.getText();
}

public void assertText_HeaderTitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, HeaderTitleLabel.getText());
}

public boolean verifyText_HeaderTitleLabel(String expectedValue){
if(HeaderTitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HeaderTitleLabel(String attributeName, String expectedValue){
if(HeaderTitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HeaderTitleLabel(){
try{
HeaderTitleLabel.isDisplayed();
return HeaderTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HeaderTitleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderTitleLabel).perform();
HeaderTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FileUploadButton(){
FileUploadButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FileUploadButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FileUploadButton).click(FileUploadButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FileUploadButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FileUploadButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FileUploadButton(String attributeName, String expectedValue){
if(FileUploadButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FileUploadButton(){
try{
FileUploadButton.isDisplayed();
return FileUploadButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_GridFilterSourceTextBox(String expectedValue, long millis) throws Exception {
GridFilterSourceTextBox.clear();
if(expectedValue.trim().length()>0){
GridFilterSourceTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_GridFilterSourceTextBox(){
GridFilterSourceTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GridFilterSourceTextBox(){
GridFilterSourceTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_GridFilterSourceTextBox(){
return GridFilterSourceTextBox.getAttribute("value");
}

public void assertText_GridFilterSourceTextBox(String expectedValue){
Assert.assertEquals(expectedValue, GridFilterSourceTextBox.getText());
}

public boolean verifyText_GridFilterSourceTextBox(String expectedValue){
if(GridFilterSourceTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GridFilterSourceTextBox(String attributeName, String expectedValue){
if(GridFilterSourceTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GridFilterSourceTextBox(){
try{
GridFilterSourceTextBox.isDisplayed();
return GridFilterSourceTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GridFilterSourceTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(GridFilterSourceTextBox).perform();
GridFilterSourceTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientGridWebElement(){
ClientGridWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ClientGridWebElement(){
return ClientGridWebElement.getText();
}

public void assertText_ClientGridWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ClientGridWebElement.getText());
}

public boolean verifyText_ClientGridWebElement(String expectedValue){
if(ClientGridWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientGridWebElement(String attributeName, String expectedValue){
if(ClientGridWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientGridWebElement(){
try{
ClientGridWebElement.isDisplayed();
return ClientGridWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClientGridHeadersWebElement(){
ClientGridHeadersWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ClientGridHeadersWebElement(){
return ClientGridHeadersWebElement.getText();
}

public void assertText_ClientGridHeadersWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ClientGridHeadersWebElement.getText());
}

public boolean verifyText_ClientGridHeadersWebElement(String expectedValue){
if(ClientGridHeadersWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientGridHeadersWebElement(String attributeName, String expectedValue){
if(ClientGridHeadersWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientGridHeadersWebElement(){
try{
ClientGridHeadersWebElement.isDisplayed();
return ClientGridHeadersWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
