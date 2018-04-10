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
public class INV_ValueAdjDetailsPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form']/table[1]/tbody/tr/th[contains(., 'Value Adjustment Details')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2299']")
private WebElement GrossAdjustmentAmountTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2439']")
private WebElement AddAttachmentButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2449']")
private WebElement AdjustWeightedAverageCostButton;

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

public void fill_GrossAdjustmentAmountTextBox(String expectedValue, long millis) throws Exception {
GrossAdjustmentAmountTextBox.clear();
if(expectedValue.trim().length()>0){
GrossAdjustmentAmountTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_GrossAdjustmentAmountTextBox(){
GrossAdjustmentAmountTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GrossAdjustmentAmountTextBox(){
GrossAdjustmentAmountTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_GrossAdjustmentAmountTextBox(){
return GrossAdjustmentAmountTextBox.getAttribute("value");
}

public void assertText_GrossAdjustmentAmountTextBox(String expectedValue){
Assert.assertEquals(expectedValue, GrossAdjustmentAmountTextBox.getText());
}

public boolean verifyText_GrossAdjustmentAmountTextBox(String expectedValue){
if(GrossAdjustmentAmountTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GrossAdjustmentAmountTextBox(String attributeName, String expectedValue){
if(GrossAdjustmentAmountTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GrossAdjustmentAmountTextBox(){
try{
GrossAdjustmentAmountTextBox.isDisplayed();
return GrossAdjustmentAmountTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GrossAdjustmentAmountTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(GrossAdjustmentAmountTextBox).perform();
GrossAdjustmentAmountTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAttachmentButton(){
AddAttachmentButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAttachmentButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddAttachmentButton).click(AddAttachmentButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAttachmentButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddAttachmentButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddAttachmentButton(String attributeName, String expectedValue){
if(AddAttachmentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddAttachmentButton(){
try{
AddAttachmentButton.isDisplayed();
return AddAttachmentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AdjustWeightedAverageCostButton(){
AdjustWeightedAverageCostButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AdjustWeightedAverageCostButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AdjustWeightedAverageCostButton).click(AdjustWeightedAverageCostButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AdjustWeightedAverageCostButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AdjustWeightedAverageCostButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AdjustWeightedAverageCostButton(String attributeName, String expectedValue){
if(AdjustWeightedAverageCostButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdjustWeightedAverageCostButton(){
try{
AdjustWeightedAverageCostButton.isDisplayed();
return AdjustWeightedAverageCostButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
