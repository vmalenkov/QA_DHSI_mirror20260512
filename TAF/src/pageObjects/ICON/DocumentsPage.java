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
public class DocumentsPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='pager-next-button'][./span='Review']")
private WebElement SaveAndProceedToReviewButton;

@FindBy(how=How.XPATH, using=".//label [@class='btn btn-primary btn-lg pull-left']")
private WebElement ChooseFileButton;

@FindBy(how=How.XPATH, using=".//table [@class='icon-document-table icon-table-no-border ng-scope']")
private WebElement UploadedFilesTableWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='page-previous-button']")
private WebElement BackToImmunizationsButton;

@FindBy(how=How.XPATH, using=".//*[@id='pager-next-button'][./span='Submitter']")
private WebElement SaveAndProceedToSubmitterButton;

public void click_SaveAndProceedToReviewButton(){
SaveAndProceedToReviewButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToReviewButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAndProceedToReviewButton).click(SaveAndProceedToReviewButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToReviewButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAndProceedToReviewButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAndProceedToReviewButton(String attributeName, String expectedValue){
if(SaveAndProceedToReviewButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAndProceedToReviewButton(){
try{
SaveAndProceedToReviewButton.isDisplayed();
return SaveAndProceedToReviewButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ChooseFileButton(){
ChooseFileButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ChooseFileButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ChooseFileButton).click(ChooseFileButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ChooseFileButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ChooseFileButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ChooseFileButton(String attributeName, String expectedValue){
if(ChooseFileButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ChooseFileButton(){
try{
ChooseFileButton.isDisplayed();
return ChooseFileButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_UploadedFilesTableWebElement(){
UploadedFilesTableWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_UploadedFilesTableWebElement(){
return UploadedFilesTableWebElement.getText();
}

public void assertText_UploadedFilesTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, UploadedFilesTableWebElement.getText());
}

public boolean verifyText_UploadedFilesTableWebElement(String expectedValue){
if(UploadedFilesTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UploadedFilesTableWebElement(String attributeName, String expectedValue){
if(UploadedFilesTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UploadedFilesTableWebElement(){
try{
UploadedFilesTableWebElement.isDisplayed();
return UploadedFilesTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_BackToImmunizationsButton(){
BackToImmunizationsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_BackToImmunizationsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(BackToImmunizationsButton).click(BackToImmunizationsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_BackToImmunizationsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BackToImmunizationsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BackToImmunizationsButton(String attributeName, String expectedValue){
if(BackToImmunizationsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BackToImmunizationsButton(){
try{
BackToImmunizationsButton.isDisplayed();
return BackToImmunizationsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveAndProceedToSubmitterButton(){
SaveAndProceedToSubmitterButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToSubmitterButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAndProceedToSubmitterButton).click(SaveAndProceedToSubmitterButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToSubmitterButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAndProceedToSubmitterButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAndProceedToSubmitterButton(String attributeName, String expectedValue){
if(SaveAndProceedToSubmitterButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAndProceedToSubmitterButton(){
try{
SaveAndProceedToSubmitterButton.isDisplayed();
return SaveAndProceedToSubmitterButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
