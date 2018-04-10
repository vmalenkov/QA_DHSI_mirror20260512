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
public class IMM_ClientRelationship extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='layout-toolbar-title']")
private WebElement ClientRelationshipsLabel;
private String defaultvalue_ClientRelationshipsLabel = "Client Relationships";
public String defaultvalue_ClientRelationshipsLabel (){
return defaultvalue_ClientRelationshipsLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='relationshipsForm:dataTable:relationshipsAddButton:btnAdd']")
private WebElement AddButton;

@FindBy(how=How.XPATH, using=".//*[@id='relationshipsForm:dataTable:addRelationshipsFactory:factoryToolbarTop']/div[1]/span/div")
private WebElement AddRelationshipsLabel;
private String defaultvalue_AddRelationshipsLabel = "Add Relationship";
public String defaultvalue_AddRelationshipsLabel (){
return defaultvalue_AddRelationshipsLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='relationshipsForm:dataTable:addRelationshipsFactory:relationshipToInContextId:iTermSelectOneMenu']/div[3]")
private WebElement RelationshipToButton;

@FindBy(how=How.XPATH, using=".//*[@id='relationshipsForm:dataTable:addRelationshipsFactory:relationshipToInContextId:iTermSelectOneMenu_5']")
private WebElement FatherLabel;

@FindBy(how=How.XPATH, using=".//*[@id='relationshipsForm:dataTable:addRelationshipsFactory:relationshipFromInContextId:iTermSelectOneMenu']/div[3]/span")
private WebElement RelationshipFromButton;

@FindBy(how=How.XPATH, using=".//*[@id='relationshipsForm:dataTable:addRelationshipsFactory:relationshipFromInContextId:iTermSelectOneMenu_1']")
private WebElement ChildLabel;

@FindBy(how=How.XPATH, using=".//*[@id='relationshipsForm:dataTable:addRelationshipsFactory:relationshipNewEffectiveDate:frompicker:dateInput_input']")
private WebElement EffectiveFromTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='relationshipsForm:dataTable:addRelationshipsFactory:relationshipRelatedClientSource:selectOneRadio']/tbody/tr/td[3]/div/div[2]/span")
private WebElement AddNonIndexRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='relationshipsForm:dataTable:addRelationshipsFactory:relationshipNonIndexNameId:lastName1:inputText']")
private WebElement LastNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='relationshipsForm:dataTable:addRelationshipsFactory:relationshipNonIndexNameId:firstName1:inputText']")
private WebElement FirstNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='relationshipsForm:dataTable:addRelationshipsFactory:_btnApplyAdd']")
private WebElement ApplyButton;

@FindBy(how=How.XPATH, using=".//*[@id='relationshipsForm:dataTable:dataTable_data']/tr/td[1]/div/div[2]/span")
private WebElement SelectRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='actionMenuSubmit:commandButtonId']")
private WebElement SaveButton;

@FindBy(how=How.XPATH, using=".//*[@id='infoMessage_container']/div/div/div[2]/span")
private WebElement RelationshipSavedLabel;
private String defaultvalue_RelationshipSavedLabel = "Client Relationships was successfully updated.";
public String defaultvalue_RelationshipSavedLabel (){
return defaultvalue_RelationshipSavedLabel;
}


public void click_ClientRelationshipsLabel(){
ClientRelationshipsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientRelationshipsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientRelationshipsLabel).click(ClientRelationshipsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientRelationshipsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientRelationshipsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ClientRelationshipsLabel(){
return ClientRelationshipsLabel.getText();
}

public void assertText_ClientRelationshipsLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientRelationshipsLabel.getText());
}

public boolean verifyText_ClientRelationshipsLabel(String expectedValue){
if(ClientRelationshipsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientRelationshipsLabel(String attributeName, String expectedValue){
if(ClientRelationshipsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientRelationshipsLabel(){
try{
ClientRelationshipsLabel.isDisplayed();
return ClientRelationshipsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientRelationshipsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientRelationshipsLabel).perform();
ClientRelationshipsLabel.click();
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

public void click_AddRelationshipsLabel(){
AddRelationshipsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddRelationshipsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddRelationshipsLabel).click(AddRelationshipsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddRelationshipsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddRelationshipsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_AddRelationshipsLabel(){
return AddRelationshipsLabel.getText();
}

public void assertText_AddRelationshipsLabel(String expectedValue){
Assert.assertEquals(expectedValue, AddRelationshipsLabel.getText());
}

public boolean verifyText_AddRelationshipsLabel(String expectedValue){
if(AddRelationshipsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddRelationshipsLabel(String attributeName, String expectedValue){
if(AddRelationshipsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddRelationshipsLabel(){
try{
AddRelationshipsLabel.isDisplayed();
return AddRelationshipsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddRelationshipsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddRelationshipsLabel).perform();
AddRelationshipsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipToButton(){
RelationshipToButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipToButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RelationshipToButton).click(RelationshipToButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipToButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RelationshipToButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RelationshipToButton(String attributeName, String expectedValue){
if(RelationshipToButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RelationshipToButton(){
try{
RelationshipToButton.isDisplayed();
return RelationshipToButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FatherLabel(){
FatherLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FatherLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FatherLabel).click(FatherLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FatherLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FatherLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_FatherLabel(){
return FatherLabel.getText();
}

public void assertText_FatherLabel(String expectedValue){
Assert.assertEquals(expectedValue, FatherLabel.getText());
}

public boolean verifyText_FatherLabel(String expectedValue){
if(FatherLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FatherLabel(String attributeName, String expectedValue){
if(FatherLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FatherLabel(){
try{
FatherLabel.isDisplayed();
return FatherLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FatherLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FatherLabel).perform();
FatherLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipFromButton(){
RelationshipFromButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipFromButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RelationshipFromButton).click(RelationshipFromButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipFromButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RelationshipFromButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RelationshipFromButton(String attributeName, String expectedValue){
if(RelationshipFromButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RelationshipFromButton(){
try{
RelationshipFromButton.isDisplayed();
return RelationshipFromButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ChildLabel(){
ChildLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ChildLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ChildLabel).click(ChildLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ChildLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ChildLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ChildLabel(){
return ChildLabel.getText();
}

public void assertText_ChildLabel(String expectedValue){
Assert.assertEquals(expectedValue, ChildLabel.getText());
}

public boolean verifyText_ChildLabel(String expectedValue){
if(ChildLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ChildLabel(String attributeName, String expectedValue){
if(ChildLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ChildLabel(){
try{
ChildLabel.isDisplayed();
return ChildLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ChildLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ChildLabel).perform();
ChildLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveFromTextBox(String expectedValue, long millis) throws Exception {
EffectiveFromTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveFromTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveFromTextBox(){
EffectiveFromTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveFromTextBox(){
EffectiveFromTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveFromTextBox(){
return EffectiveFromTextBox.getAttribute("value");
}

public void assertText_EffectiveFromTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveFromTextBox.getText());
}

public boolean verifyText_EffectiveFromTextBox(String expectedValue){
if(EffectiveFromTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveFromTextBox(String attributeName, String expectedValue){
if(EffectiveFromTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveFromTextBox(){
try{
EffectiveFromTextBox.isDisplayed();
return EffectiveFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveFromTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveFromTextBox).perform();
EffectiveFromTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddNonIndexRadioButton(String attributeName, String expectedValue){
if(AddNonIndexRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddNonIndexRadioButton(){
try{
AddNonIndexRadioButton.isDisplayed();
return AddNonIndexRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AddNonIndexRadioButton(){
if(!AddNonIndexRadioButton.isSelected()){
AddNonIndexRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_AddNonIndexRadioButton(){
return AddNonIndexRadioButton.isSelected();
}

public void fill_LastNameTextBox(String expectedValue, long millis) throws Exception {
LastNameTextBox.clear();
if(expectedValue.trim().length()>0){
LastNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LastNameTextBox(){
LastNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastNameTextBox(){
LastNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_LastNameTextBox(){
return LastNameTextBox.getAttribute("value");
}

public void assertText_LastNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LastNameTextBox.getText());
}

public boolean verifyText_LastNameTextBox(String expectedValue){
if(LastNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LastNameTextBox(String attributeName, String expectedValue){
if(LastNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastNameTextBox(){
try{
LastNameTextBox.isDisplayed();
return LastNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LastNameTextBox).perform();
LastNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_FirstNameTextBox(String expectedValue, long millis) throws Exception {
FirstNameTextBox.clear();
if(expectedValue.trim().length()>0){
FirstNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_FirstNameTextBox(){
FirstNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameTextBox(){
FirstNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_FirstNameTextBox(){
return FirstNameTextBox.getAttribute("value");
}

public void assertText_FirstNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, FirstNameTextBox.getText());
}

public boolean verifyText_FirstNameTextBox(String expectedValue){
if(FirstNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FirstNameTextBox(String attributeName, String expectedValue){
if(FirstNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstNameTextBox(){
try{
FirstNameTextBox.isDisplayed();
return FirstNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameTextBox).perform();
FirstNameTextBox.click();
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

public void click_RelationshipSavedLabel(){
RelationshipSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipSavedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RelationshipSavedLabel).click(RelationshipSavedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipSavedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RelationshipSavedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RelationshipSavedLabel(){
return RelationshipSavedLabel.getText();
}

public void assertText_RelationshipSavedLabel(String expectedValue){
Assert.assertEquals(expectedValue, RelationshipSavedLabel.getText());
}

public boolean verifyText_RelationshipSavedLabel(String expectedValue){
if(RelationshipSavedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RelationshipSavedLabel(String attributeName, String expectedValue){
if(RelationshipSavedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RelationshipSavedLabel(){
try{
RelationshipSavedLabel.isDisplayed();
return RelationshipSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RelationshipSavedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RelationshipSavedLabel).perform();
RelationshipSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
