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
public class IMM_SpConsideration extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='layout-toolbar-title']")
private WebElement SpConsiderationsLabel;
private String defaultvalue_SpConsiderationsLabel = "Special Considerations";
public String defaultvalue_SpConsiderationsLabel (){
return defaultvalue_SpConsiderationsLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='specialConsiderationForm:specialConsiderationsDataTable:specialConsiderationsFactoryAddButton:btnAdd']")
private WebElement AddButton;

@FindBy(how=How.XPATH, using=".//*[@id='specialConsiderationForm:specialConsiderationsDataTable:specialConsiderationsFactory:factoryToolbarTop']/div[1]/span/div")
private WebElement AddSpConsWindowLabel;
private String defaultvalue_AddSpConsWindowLabel = "Add Special Consideration";
public String defaultvalue_AddSpConsWindowLabel (){
return defaultvalue_AddSpConsWindowLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='specialConsiderationForm:specialConsiderationsDataTable:specialConsiderationsFactory:specialConsiderations_Reason:iTermSelectOneMenu']/div[3]/span")
private WebElement ReasonButton;

@FindBy(how=How.XPATH, using=".//*[@id='specialConsiderationForm:specialConsiderationsDataTable:specialConsiderationsFactory:specialConsiderations_Reason:iTermSelectOneMenu_5']")
private WebElement ReasonLabel;

@FindBy(how=How.XPATH, using=".//*[@id='specialConsiderationForm:specialConsiderationsDataTable:specialConsiderationsFactory:specialConsiderations_AppliesToAntigenMenu:iTermSelectOneMenu']/div[3]/span")
private WebElement AntigenButton;

@FindBy(how=How.XPATH, using=".//*[@id='specialConsiderationForm:specialConsiderationsDataTable:specialConsiderationsFactory:specialConsiderations_AppliesToAntigenMenu:iTermSelectOneMenu_5']")
private WebElement AntigenLabel;

@FindBy(how=How.XPATH, using=".//*[@id='specialConsiderationForm:specialConsiderationsDataTable:specialConsiderationsFactory:specialConsiderationCommentUpdate:commentText1']")
private WebElement CommentTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='specialConsiderationForm:specialConsiderationsDataTable:specialConsiderationsFactory:Bottom_btnApplyAdd']")
private WebElement ApplyButton;

@FindBy(how=How.XPATH, using=".//*[@id='specialConsiderationForm:specialConsiderationsDataTable:dataTable_data']/tr/td[1]/div/div[2]/span")
private WebElement SelectRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='actionMenuSave']")
private WebElement SaveButton;

@FindBy(how=How.XPATH, using=".//*[@id='infoMessage_container']/div/div/div[2]/span")
private WebElement SpConsiderationsSavedLabel;
private String defaultvalue_SpConsiderationsSavedLabel = "Special Considerations was successfully updated.";
public String defaultvalue_SpConsiderationsSavedLabel (){
return defaultvalue_SpConsiderationsSavedLabel;
}


public void click_SpConsiderationsLabel(){
SpConsiderationsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SpConsiderationsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SpConsiderationsLabel).click(SpConsiderationsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SpConsiderationsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SpConsiderationsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SpConsiderationsLabel(){
return SpConsiderationsLabel.getText();
}

public void assertText_SpConsiderationsLabel(String expectedValue){
Assert.assertEquals(expectedValue, SpConsiderationsLabel.getText());
}

public boolean verifyText_SpConsiderationsLabel(String expectedValue){
if(SpConsiderationsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SpConsiderationsLabel(String attributeName, String expectedValue){
if(SpConsiderationsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SpConsiderationsLabel(){
try{
SpConsiderationsLabel.isDisplayed();
return SpConsiderationsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SpConsiderationsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SpConsiderationsLabel).perform();
SpConsiderationsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddButton(){
AddButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddButton).click(AddButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddButton(String attributeName, String expectedValue){
if(AddButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddButton(){
try{
AddButton.isDisplayed();
return AddButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddSpConsWindowLabel(){
AddSpConsWindowLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddSpConsWindowLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddSpConsWindowLabel).click(AddSpConsWindowLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddSpConsWindowLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddSpConsWindowLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_AddSpConsWindowLabel(){
return AddSpConsWindowLabel.getText();
}

public void assertText_AddSpConsWindowLabel(String expectedValue){
Assert.assertEquals(expectedValue, AddSpConsWindowLabel.getText());
}

public boolean verifyText_AddSpConsWindowLabel(String expectedValue){
if(AddSpConsWindowLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddSpConsWindowLabel(String attributeName, String expectedValue){
if(AddSpConsWindowLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddSpConsWindowLabel(){
try{
AddSpConsWindowLabel.isDisplayed();
return AddSpConsWindowLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddSpConsWindowLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddSpConsWindowLabel).perform();
AddSpConsWindowLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReasonButton(){
ReasonButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReasonButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReasonButton).click(ReasonButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReasonButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReasonButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReasonButton(String attributeName, String expectedValue){
if(ReasonButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReasonButton(){
try{
ReasonButton.isDisplayed();
return ReasonButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReasonLabel(){
ReasonLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReasonLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReasonLabel).click(ReasonLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReasonLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReasonLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ReasonLabel(){
return ReasonLabel.getText();
}

public void assertText_ReasonLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReasonLabel.getText());
}

public boolean verifyText_ReasonLabel(String expectedValue){
if(ReasonLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReasonLabel(String attributeName, String expectedValue){
if(ReasonLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReasonLabel(){
try{
ReasonLabel.isDisplayed();
return ReasonLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReasonLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReasonLabel).perform();
ReasonLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AntigenButton(){
AntigenButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AntigenButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AntigenButton).click(AntigenButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AntigenButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AntigenButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AntigenButton(String attributeName, String expectedValue){
if(AntigenButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AntigenButton(){
try{
AntigenButton.isDisplayed();
return AntigenButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AntigenLabel(){
AntigenLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AntigenLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AntigenLabel).click(AntigenLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AntigenLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AntigenLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_AntigenLabel(){
return AntigenLabel.getText();
}

public void assertText_AntigenLabel(String expectedValue){
Assert.assertEquals(expectedValue, AntigenLabel.getText());
}

public boolean verifyText_AntigenLabel(String expectedValue){
if(AntigenLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AntigenLabel(String attributeName, String expectedValue){
if(AntigenLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AntigenLabel(){
try{
AntigenLabel.isDisplayed();
return AntigenLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AntigenLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AntigenLabel).perform();
AntigenLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_CommentTextBox(String expectedValue, long millis) throws Exception {
CommentTextBox.clear();
if(expectedValue.trim().length()>0){
CommentTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CommentTextBox(){
CommentTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CommentTextBox(){
CommentTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CommentTextBox(){
return CommentTextBox.getAttribute("value");
}

public void assertText_CommentTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CommentTextBox.getText());
}

public boolean verifyText_CommentTextBox(String expectedValue){
if(CommentTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CommentTextBox(String attributeName, String expectedValue){
if(CommentTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CommentTextBox(){
try{
CommentTextBox.isDisplayed();
return CommentTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CommentTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CommentTextBox).perform();
CommentTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton(){
ApplyButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ApplyButton).click(ApplyButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplyButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyButton(String attributeName, String expectedValue){
if(ApplyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyButton(){
try{
ApplyButton.isDisplayed();
return ApplyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SelectRadioButton(String attributeName, String expectedValue){
if(SelectRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectRadioButton(){
try{
SelectRadioButton.isDisplayed();
return SelectRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectRadioButton(){
if(!SelectRadioButton.isSelected()){
SelectRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectRadioButton(){
return SelectRadioButton.isSelected();
}

public void click_SaveButton(){
SaveButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveButton).click(SaveButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveButton(String attributeName, String expectedValue){
if(SaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveButton(){
try{
SaveButton.isDisplayed();
return SaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SpConsiderationsSavedLabel(){
SpConsiderationsSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SpConsiderationsSavedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SpConsiderationsSavedLabel).click(SpConsiderationsSavedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SpConsiderationsSavedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SpConsiderationsSavedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SpConsiderationsSavedLabel(){
return SpConsiderationsSavedLabel.getText();
}

public void assertText_SpConsiderationsSavedLabel(String expectedValue){
Assert.assertEquals(expectedValue, SpConsiderationsSavedLabel.getText());
}

public boolean verifyText_SpConsiderationsSavedLabel(String expectedValue){
if(SpConsiderationsSavedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SpConsiderationsSavedLabel(String attributeName, String expectedValue){
if(SpConsiderationsSavedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SpConsiderationsSavedLabel(){
try{
SpConsiderationsSavedLabel.isDisplayed();
return SpConsiderationsSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SpConsiderationsSavedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SpConsiderationsSavedLabel).perform();
SpConsiderationsSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
