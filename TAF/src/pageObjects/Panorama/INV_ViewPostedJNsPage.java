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
public class INV_ViewPostedJNsPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='pageTitle'][contains(., 'View Posted JN List')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm:jnPostedJNListDataTableDeleteButton']")
private WebElement RemoveButton;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm:buttonCreateJN']")
private WebElement CreateJNButton;

@FindBy(how=How.XPATH, using=".//table [@id='pageForm:jnPostedJNListDataTable']")
private WebElement TableWebElement;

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

public void click_RemoveButton(){
RemoveButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RemoveButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RemoveButton).click(RemoveButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RemoveButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RemoveButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RemoveButton(String attributeName, String expectedValue){
if(RemoveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RemoveButton(){
try{
RemoveButton.isDisplayed();
return RemoveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateJNButton(){
CreateJNButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateJNButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateJNButton).click(CreateJNButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateJNButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateJNButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateJNButton(String attributeName, String expectedValue){
if(CreateJNButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateJNButton(){
try{
CreateJNButton.isDisplayed();
return CreateJNButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_TableWebElement(){
TableWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_TableWebElement(){
return TableWebElement.getText();
}

public void assertText_TableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, TableWebElement.getText());
}

public boolean verifyText_TableWebElement(String expectedValue){
if(TableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TableWebElement(String attributeName, String expectedValue){
if(TableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TableWebElement(){
try{
TableWebElement.isDisplayed();
return TableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
