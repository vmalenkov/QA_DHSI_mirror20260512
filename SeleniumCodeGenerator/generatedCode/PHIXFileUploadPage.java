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
public class PHIXFileUploadPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='fileUpload:fileUploadFld']/span[1]")
private WebElement BrowseButton;

@FindBy(how=How.XPATH, using=".//*[@id='fileUpload:fileUploadFld']/span[2]")
private WebElement FileSelectedLabel;

@FindBy(how=How.XPATH, using=".//*[@id='fileUpload:secret']")
private WebElement PasswordTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='fileUpload:sourceType']")
private WebElement SourceTypeDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='fileUpload:uploadButton']")
private WebElement UploadButton;

@FindBy(how=How.XPATH, using=".//*[@id='fileUpload:j_id54314125_2_577d01af']")
private WebElement DownloadButton;

@FindBy(how=How.XPATH, using=".//*[@id='fileUploadResults']")
private WebElement UploadResultsLabel;
private String defaultvalue_UploadResultsLabel = "has been successfully uploaded";
public String defaultvalue_UploadResultsLabel (){
return defaultvalue_UploadResultsLabel;
}


public void click_BrowseButton(){
BrowseButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_BrowseButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(BrowseButton).click(BrowseButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_BrowseButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BrowseButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BrowseButton(String attributeName, String expectedValue){
if(BrowseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BrowseButton(){
try{
BrowseButton.isDisplayed();
return BrowseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FileSelectedLabel(){
FileSelectedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FileSelectedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FileSelectedLabel).click(FileSelectedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FileSelectedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FileSelectedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_FileSelectedLabel(){
return FileSelectedLabel.getText();
}

public void assertText_FileSelectedLabel(String expectedValue){
Assert.assertEquals(expectedValue, FileSelectedLabel.getText());
}

public boolean verifyText_FileSelectedLabel(String expectedValue){
if(FileSelectedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FileSelectedLabel(String attributeName, String expectedValue){
if(FileSelectedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FileSelectedLabel(){
try{
FileSelectedLabel.isDisplayed();
return FileSelectedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FileSelectedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FileSelectedLabel).perform();
FileSelectedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_PasswordTextBox(String expectedValue, long millis) throws Exception {
PasswordTextBox.clear();
if(expectedValue.trim().length()>0){
PasswordTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PasswordTextBox(){
PasswordTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PasswordTextBox(){
PasswordTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PasswordTextBox(){
return PasswordTextBox.getAttribute("value");
}

public void assertText_PasswordTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PasswordTextBox.getText());
}

public boolean verifyText_PasswordTextBox(String expectedValue){
if(PasswordTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PasswordTextBox(String attributeName, String expectedValue){
if(PasswordTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PasswordTextBox(){
try{
PasswordTextBox.isDisplayed();
return PasswordTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PasswordTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PasswordTextBox).perform();
PasswordTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SourceTypeDropDown(String attributeName, String expectedValue){
if(SourceTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SourceTypeDropDown(){
try{
SourceTypeDropDown.isDisplayed();
return SourceTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SourceTypeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (SourceTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_SourceTypeDropDown(String inputdata){
new Select (SourceTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SourceTypeDropDown(){
return new Select (SourceTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SourceTypeDropDown(){
return new Select (SourceTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_UploadButton(){
UploadButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UploadButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UploadButton).click(UploadButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UploadButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UploadButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UploadButton(String attributeName, String expectedValue){
if(UploadButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UploadButton(){
try{
UploadButton.isDisplayed();
return UploadButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DownloadButton(){
DownloadButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DownloadButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DownloadButton).click(DownloadButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DownloadButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DownloadButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DownloadButton(String attributeName, String expectedValue){
if(DownloadButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DownloadButton(){
try{
DownloadButton.isDisplayed();
return DownloadButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_UploadResultsLabel(){
UploadResultsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UploadResultsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UploadResultsLabel).click(UploadResultsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UploadResultsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UploadResultsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_UploadResultsLabel(){
return UploadResultsLabel.getText();
}

public void assertText_UploadResultsLabel(String expectedValue){
Assert.assertEquals(expectedValue, UploadResultsLabel.getText());
}

public boolean verifyText_UploadResultsLabel(String expectedValue){
if(UploadResultsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UploadResultsLabel(String attributeName, String expectedValue){
if(UploadResultsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UploadResultsLabel(){
try{
UploadResultsLabel.isDisplayed();
return UploadResultsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UploadResultsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UploadResultsLabel).perform();
UploadResultsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
