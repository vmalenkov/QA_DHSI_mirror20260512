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
public class INV_QOHAdjDetailsPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='adjustQOHForm:adjustQOHSection:ajaxCollapsableSection']/table[1]/tbody/tr/th[contains(., 'QOH Adjustment Details')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='adjustQOHForm:adjustQOHSection:AdjustQOH_lbls_AdjustQOHDetails_Adjust_btn0']")
private WebElement AdjustButton;

@FindBy(how=How.XPATH, using=".//*[@id='adjustQOHForm:AdjustQOH_lbls_AdjustQOHDetails_AddProduct_btn0']")
private WebElement AddProductButton;

@FindBy(how=How.XPATH, using=".//*[@id='adjustQOHForm:AdjustQOH_lbls_AdjustQOHDetails_Cancel_btn0']")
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

public void click_AdjustButton(){
AdjustButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AdjustButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AdjustButton).click(AdjustButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AdjustButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AdjustButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AdjustButton(String attributeName, String expectedValue){
if(AdjustButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdjustButton(){
try{
AdjustButton.isDisplayed();
return AdjustButton;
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
