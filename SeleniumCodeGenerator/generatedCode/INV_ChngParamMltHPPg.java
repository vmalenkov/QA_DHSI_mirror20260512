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
public class INV_ChngParamMltHPPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form']/table/tbody/tr/th[contains(., 'Change Parameters For Multiple Holding Points')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//table [@ id='form:newids2931']")
private WebElement HPListTableWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='form:selectAllBtn']")
private WebElement SelectAllButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2931:0:newids2933']")
private WebElement HPRow1CheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2954']")
private WebElement HPTypeDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2956']")
private WebElement HPStatusDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2969']")
private WebElement DefReplenishmentSourceDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:hpProductTableId:0:selection']")
private WebElement HPPProductRow1CheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids3144']")
private WebElement UpdateButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids3145']")
private WebElement ViewChangesButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids3146']")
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

public void click_HPListTableWebElement(){
HPListTableWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPListTableWebElement(){
return HPListTableWebElement.getText();
}

public void assertText_HPListTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, HPListTableWebElement.getText());
}

public boolean verifyText_HPListTableWebElement(String expectedValue){
if(HPListTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPListTableWebElement(String attributeName, String expectedValue){
if(HPListTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPListTableWebElement(){
try{
HPListTableWebElement.isDisplayed();
return HPListTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SelectAllButton(){
SelectAllButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SelectAllButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SelectAllButton).click(SelectAllButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SelectAllButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SelectAllButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectAllButton(String attributeName, String expectedValue){
if(SelectAllButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectAllButton(){
try{
SelectAllButton.isDisplayed();
return SelectAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_HPRow1CheckBox(String attributeName, String expectedValue){
if(HPRow1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPRow1CheckBox(){
try{
HPRow1CheckBox.isDisplayed();
return HPRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPRow1CheckBox(){
if(!HPRow1CheckBox.isSelected()){
HPRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_HPRow1CheckBox(){
if(HPRow1CheckBox.isSelected()){
HPRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_HPRow1CheckBox(){
return HPRow1CheckBox.isSelected();
}

public boolean verifyAttribute_HPTypeDropDown(String attributeName, String expectedValue){
if(HPTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPTypeDropDown(){
try{
HPTypeDropDown.isDisplayed();
return HPTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPTypeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (HPTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_HPTypeDropDown(String inputdata){
new Select (HPTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_HPTypeDropDown(){
return new Select (HPTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_HPTypeDropDown(){
return new Select (HPTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_HPStatusDropDown(String attributeName, String expectedValue){
if(HPStatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPStatusDropDown(){
try{
HPStatusDropDown.isDisplayed();
return HPStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPStatusDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (HPStatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_HPStatusDropDown(String inputdata){
new Select (HPStatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_HPStatusDropDown(){
return new Select (HPStatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_HPStatusDropDown(){
return new Select (HPStatusDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_DefReplenishmentSourceDropDown(String attributeName, String expectedValue){
if(DefReplenishmentSourceDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DefReplenishmentSourceDropDown(){
try{
DefReplenishmentSourceDropDown.isDisplayed();
return DefReplenishmentSourceDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DefReplenishmentSourceDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (DefReplenishmentSourceDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_DefReplenishmentSourceDropDown(String inputdata){
new Select (DefReplenishmentSourceDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_DefReplenishmentSourceDropDown(){
return new Select (DefReplenishmentSourceDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_DefReplenishmentSourceDropDown(){
return new Select (DefReplenishmentSourceDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_HPPProductRow1CheckBox(String attributeName, String expectedValue){
if(HPPProductRow1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPPProductRow1CheckBox(){
try{
HPPProductRow1CheckBox.isDisplayed();
return HPPProductRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPPProductRow1CheckBox(){
if(!HPPProductRow1CheckBox.isSelected()){
HPPProductRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_HPPProductRow1CheckBox(){
if(HPPProductRow1CheckBox.isSelected()){
HPPProductRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_HPPProductRow1CheckBox(){
return HPPProductRow1CheckBox.isSelected();
}

public void click_UpdateButton(){
UpdateButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateButton).click(UpdateButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateButton(String attributeName, String expectedValue){
if(UpdateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateButton(){
try{
UpdateButton.isDisplayed();
return UpdateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ViewChangesButton(){
ViewChangesButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewChangesButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ViewChangesButton).click(ViewChangesButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewChangesButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewChangesButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewChangesButton(String attributeName, String expectedValue){
if(ViewChangesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewChangesButton(){
try{
ViewChangesButton.isDisplayed();
return ViewChangesButton;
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
