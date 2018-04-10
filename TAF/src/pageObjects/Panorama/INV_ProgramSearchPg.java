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
public class INV_ProgramSearchPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='pageTitle'][contains(.,'Program Search')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='psForm:searchCriteria:searchButton']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='psForm:searchResult:programSearchResultTableUpdateButton']")
private WebElement UpdateProgramButton;

@FindBy(how=How.XPATH, using=".//*[@id='psForm:searchResult:programSearchResultTable:0:selection:0']")
private WebElement SearchResultsRow1CheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='psForm:searchResult:createButton']")
private WebElement CreateProgramButton;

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

public void click_UpdateProgramButton(){
UpdateProgramButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateProgramButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateProgramButton).click(UpdateProgramButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateProgramButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateProgramButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateProgramButton(String attributeName, String expectedValue){
if(UpdateProgramButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateProgramButton(){
try{
UpdateProgramButton.isDisplayed();
return UpdateProgramButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SearchResultsRow1CheckBox(String attributeName, String expectedValue){
if(SearchResultsRow1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultsRow1CheckBox(){
try{
SearchResultsRow1CheckBox.isDisplayed();
return SearchResultsRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SearchResultsRow1CheckBox(){
if(!SearchResultsRow1CheckBox.isSelected()){
SearchResultsRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SearchResultsRow1CheckBox(){
if(SearchResultsRow1CheckBox.isSelected()){
SearchResultsRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SearchResultsRow1CheckBox(){
return SearchResultsRow1CheckBox.isSelected();
}

public void click_CreateProgramButton(){
CreateProgramButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateProgramButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateProgramButton).click(CreateProgramButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateProgramButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateProgramButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateProgramButton(String attributeName, String expectedValue){
if(CreateProgramButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateProgramButton(){
try{
CreateProgramButton.isDisplayed();
return CreateProgramButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
