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
public class IMM_Cohort extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='layout-toolbar-title']")
private WebElement CohortLabel;
private String defaultvalue_CohortLabel = "Search Cohort";
public String defaultvalue_CohortLabel (){
return defaultvalue_CohortLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='form:CohortSearchCriteria_QueryID:inputText']")
private WebElement CohortIdTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='actionMenuSearch:commandButtonId']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:DataTable:dataTable_paginator_bottom']/span[1]")
private WebElement TotalLabel;
private String defaultvalue_TotalLabel = "Total: 1";
public String defaultvalue_TotalLabel (){
return defaultvalue_TotalLabel;
}


public void click_CohortLabel(){
CohortLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CohortLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CohortLabel).click(CohortLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CohortLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CohortLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CohortLabel(){
return CohortLabel.getText();
}

public void assertText_CohortLabel(String expectedValue){
Assert.assertEquals(expectedValue, CohortLabel.getText());
}

public boolean verifyText_CohortLabel(String expectedValue){
if(CohortLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CohortLabel(String attributeName, String expectedValue){
if(CohortLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CohortLabel(){
try{
CohortLabel.isDisplayed();
return CohortLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CohortLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CohortLabel).perform();
CohortLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_CohortIdTextBox(String expectedValue, long millis) throws Exception {
CohortIdTextBox.clear();
if(expectedValue.trim().length()>0){
CohortIdTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CohortIdTextBox(){
CohortIdTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CohortIdTextBox(){
CohortIdTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CohortIdTextBox(){
return CohortIdTextBox.getAttribute("value");
}

public void assertText_CohortIdTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CohortIdTextBox.getText());
}

public boolean verifyText_CohortIdTextBox(String expectedValue){
if(CohortIdTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CohortIdTextBox(String attributeName, String expectedValue){
if(CohortIdTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CohortIdTextBox(){
try{
CohortIdTextBox.isDisplayed();
return CohortIdTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CohortIdTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CohortIdTextBox).perform();
CohortIdTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton(){
SearchButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchButton).click(SearchButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchButton(String attributeName, String expectedValue){
if(SearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchButton(){
try{
SearchButton.isDisplayed();
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_TotalLabel(){
TotalLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TotalLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(TotalLabel).click(TotalLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TotalLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TotalLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_TotalLabel(){
return TotalLabel.getText();
}

public void assertText_TotalLabel(String expectedValue){
Assert.assertEquals(expectedValue, TotalLabel.getText());
}

public boolean verifyText_TotalLabel(String expectedValue){
if(TotalLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TotalLabel(String attributeName, String expectedValue){
if(TotalLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TotalLabel(){
try{
TotalLabel.isDisplayed();
return TotalLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TotalLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(TotalLabel).perform();
TotalLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
