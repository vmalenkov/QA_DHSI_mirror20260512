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
public class IMM_ClientSearchPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='layout-toolbar-title']")
private WebElement SearchClientLabel;
private String defaultvalue_SearchClientLabel = "Search Clients";
public String defaultvalue_SearchClientLabel (){
return defaultvalue_SearchClientLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='actionMenuSearch:commandButtonId']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='actionMenuReset:commandButtonId']")
private WebElement ResetButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_ClientNumber:inputText']")
private WebElement ClientNumberTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_ClientNumberType:selectOneMenu_label']")
private WebElement ClientNumberTypeDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_Gender:iTermSelectOneMenu']/div[3]/span")
private WebElement GenderSelectButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_Gender:iTermSelectOneMenu_input']")
private WebElement GenderDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_Gender:iTermSelectOneMenu_1']")
private WebElement FemaleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_Gender:iTermSelectOneMenu_2']")
private WebElement MaleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_Gender:iTermSelectOneMenu_3']")
private WebElement OtherLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_Gender:iTermSelectOneMenu_4']")
private WebElement UndifferentiatedLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_Gender:iTermSelectOneMenu_5']")
private WebElement UnknownLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_Name:lastName1:inputText']")
private WebElement LastNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_Name:firstName1:inputText']")
private WebElement FirstNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_Name:middleName1:inputText']")
private WebElement MiddleNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_dobAgeCriteriaType:opt1']/div[2]/span")
private WebElement DateofBirthNARadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_dobAgeCriteriaType:opt2']/div[2]/span")
private WebElement DateofBirthRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_dobAgeCriteriaType:opt3']/div[2]/span")
private WebElement DateofBirthRangeRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_dobAgeCriteriaType:clientSearchBasic_dobAgeCriteriaTypeDobRange:frompicker:dateInput_input']")
private WebElement DOBRangeFromTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_dobAgeCriteriaType:clientSearchBasic_dobAgeCriteriaTypeDobRange:topicker:dateInput_input']")
private WebElement DOBRangeToTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_dobAgeCriteriaType:opt4']/div[2]/span")
private WebElement AgeRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:j_id_3_207_header']")
private WebElement SearchResultsLabel;
private String defaultvalue_SearchResultsLabel = "Search Results";
public String defaultvalue_SearchResultsLabel (){
return defaultvalue_SearchResultsLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:j_id_3_201_dataIndicator']/span")
private WebElement DataIndicatorWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:dataTable_data']/tr[1]/td[1]/div/div[2]/span")
private WebElement SelectClientCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:selectButtonId:actionButtonId:commandButtonId']")
private WebElement SetInContextButton;

@FindBy(how=How.XPATH, using=".//*[@id='infoMessage_container']/div/div/div[2]/span")
private WebElement SetInContextMessageWebElement;
private String defaultvalue_SetInContextMessageWebElement = "has been set into context";
public String defaultvalue_SetInContextMessageWebElement (){
return defaultvalue_SetInContextMessageWebElement;
}


@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientQuickEntryButtonId:commandButtonId']")
private WebElement ClientQuickEntryButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:dataTable_paginator_bottom']/span[1]")
private WebElement TotalLabel;

public void click_SearchClientLabel(){
SearchClientLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchClientLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchClientLabel).click(SearchClientLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchClientLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchClientLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SearchClientLabel(){
return SearchClientLabel.getText();
}

public void assertText_SearchClientLabel(String expectedValue){
Assert.assertEquals(expectedValue, SearchClientLabel.getText());
}

public boolean verifyText_SearchClientLabel(String expectedValue){
if(SearchClientLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchClientLabel(String attributeName, String expectedValue){
if(SearchClientLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchClientLabel(){
try{
SearchClientLabel.isDisplayed();
return SearchClientLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchClientLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchClientLabel).perform();
SearchClientLabel.click();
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

public void click_ResetButton(){
ResetButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResetButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ResetButton).click(ResetButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResetButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetButton(String attributeName, String expectedValue){
if(ResetButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetButton(){
try{
ResetButton.isDisplayed();
return ResetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_ClientNumberTextBox(String expectedValue, long millis) throws Exception {
ClientNumberTextBox.clear();
if(expectedValue.trim().length()>0){
ClientNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClientNumberTextBox(){
ClientNumberTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientNumberTextBox(){
ClientNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ClientNumberTextBox(){
return ClientNumberTextBox.getAttribute("value");
}

public void assertText_ClientNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ClientNumberTextBox.getText());
}

public boolean verifyText_ClientNumberTextBox(String expectedValue){
if(ClientNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientNumberTextBox(String attributeName, String expectedValue){
if(ClientNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientNumberTextBox(){
try{
ClientNumberTextBox.isDisplayed();
return ClientNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientNumberTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientNumberTextBox).perform();
ClientNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClientNumberTypeDropDown(String attributeName, String expectedValue){
if(ClientNumberTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientNumberTypeDropDown(){
try{
ClientNumberTypeDropDown.isDisplayed();
return ClientNumberTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ClientNumberTypeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ClientNumberTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ClientNumberTypeDropDown(String inputdata){
new Select (ClientNumberTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ClientNumberTypeDropDown(){
return new Select (ClientNumberTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ClientNumberTypeDropDown(){
return new Select (ClientNumberTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_GenderSelectButton(){
GenderSelectButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenderSelectButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(GenderSelectButton).click(GenderSelectButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenderSelectButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenderSelectButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenderSelectButton(String attributeName, String expectedValue){
if(GenderSelectButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenderSelectButton(){
try{
GenderSelectButton.isDisplayed();
return GenderSelectButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_GenderDropDown(String attributeName, String expectedValue){
if(GenderDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenderDropDown(){
try{
GenderDropDown.isDisplayed();
return GenderDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GenderDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (GenderDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_GenderDropDown(String inputdata){
new Select (GenderDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_GenderDropDown(){
return new Select (GenderDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_GenderDropDown(){
return new Select (GenderDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_FemaleLabel(){
FemaleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FemaleLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FemaleLabel).click(FemaleLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FemaleLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FemaleLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_FemaleLabel(){
return FemaleLabel.getText();
}

public void assertText_FemaleLabel(String expectedValue){
Assert.assertEquals(expectedValue, FemaleLabel.getText());
}

public boolean verifyText_FemaleLabel(String expectedValue){
if(FemaleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FemaleLabel(String attributeName, String expectedValue){
if(FemaleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FemaleLabel(){
try{
FemaleLabel.isDisplayed();
return FemaleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FemaleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FemaleLabel).perform();
FemaleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MaleLabel(){
MaleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MaleLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MaleLabel).click(MaleLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MaleLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MaleLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_MaleLabel(){
return MaleLabel.getText();
}

public void assertText_MaleLabel(String expectedValue){
Assert.assertEquals(expectedValue, MaleLabel.getText());
}

public boolean verifyText_MaleLabel(String expectedValue){
if(MaleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MaleLabel(String attributeName, String expectedValue){
if(MaleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MaleLabel(){
try{
MaleLabel.isDisplayed();
return MaleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MaleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MaleLabel).perform();
MaleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OtherLabel(){
OtherLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OtherLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OtherLabel).click(OtherLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OtherLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OtherLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_OtherLabel(){
return OtherLabel.getText();
}

public void assertText_OtherLabel(String expectedValue){
Assert.assertEquals(expectedValue, OtherLabel.getText());
}

public boolean verifyText_OtherLabel(String expectedValue){
if(OtherLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OtherLabel(String attributeName, String expectedValue){
if(OtherLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OtherLabel(){
try{
OtherLabel.isDisplayed();
return OtherLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OtherLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OtherLabel).perform();
OtherLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UndifferentiatedLabel(){
UndifferentiatedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UndifferentiatedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UndifferentiatedLabel).click(UndifferentiatedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UndifferentiatedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UndifferentiatedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_UndifferentiatedLabel(){
return UndifferentiatedLabel.getText();
}

public void assertText_UndifferentiatedLabel(String expectedValue){
Assert.assertEquals(expectedValue, UndifferentiatedLabel.getText());
}

public boolean verifyText_UndifferentiatedLabel(String expectedValue){
if(UndifferentiatedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UndifferentiatedLabel(String attributeName, String expectedValue){
if(UndifferentiatedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UndifferentiatedLabel(){
try{
UndifferentiatedLabel.isDisplayed();
return UndifferentiatedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UndifferentiatedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UndifferentiatedLabel).perform();
UndifferentiatedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UnknownLabel(){
UnknownLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UnknownLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UnknownLabel).click(UnknownLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UnknownLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UnknownLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_UnknownLabel(){
return UnknownLabel.getText();
}

public void assertText_UnknownLabel(String expectedValue){
Assert.assertEquals(expectedValue, UnknownLabel.getText());
}

public boolean verifyText_UnknownLabel(String expectedValue){
if(UnknownLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UnknownLabel(String attributeName, String expectedValue){
if(UnknownLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UnknownLabel(){
try{
UnknownLabel.isDisplayed();
return UnknownLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UnknownLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UnknownLabel).perform();
UnknownLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public void fill_MiddleNameTextBox(String expectedValue, long millis) throws Exception {
MiddleNameTextBox.clear();
if(expectedValue.trim().length()>0){
MiddleNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_MiddleNameTextBox(){
MiddleNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MiddleNameTextBox(){
MiddleNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_MiddleNameTextBox(){
return MiddleNameTextBox.getAttribute("value");
}

public void assertText_MiddleNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, MiddleNameTextBox.getText());
}

public boolean verifyText_MiddleNameTextBox(String expectedValue){
if(MiddleNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MiddleNameTextBox(String attributeName, String expectedValue){
if(MiddleNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MiddleNameTextBox(){
try{
MiddleNameTextBox.isDisplayed();
return MiddleNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MiddleNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MiddleNameTextBox).perform();
MiddleNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DateofBirthNARadioButton(String attributeName, String expectedValue){
if(DateofBirthNARadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateofBirthNARadioButton(){
try{
DateofBirthNARadioButton.isDisplayed();
return DateofBirthNARadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DateofBirthNARadioButton(){
if(!DateofBirthNARadioButton.isSelected()){
DateofBirthNARadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_DateofBirthNARadioButton(){
return DateofBirthNARadioButton.isSelected();
}

public boolean verifyAttribute_DateofBirthRadioButton(String attributeName, String expectedValue){
if(DateofBirthRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateofBirthRadioButton(){
try{
DateofBirthRadioButton.isDisplayed();
return DateofBirthRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DateofBirthRadioButton(){
if(!DateofBirthRadioButton.isSelected()){
DateofBirthRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_DateofBirthRadioButton(){
return DateofBirthRadioButton.isSelected();
}

public boolean verifyAttribute_DateofBirthRangeRadioButton(String attributeName, String expectedValue){
if(DateofBirthRangeRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateofBirthRangeRadioButton(){
try{
DateofBirthRangeRadioButton.isDisplayed();
return DateofBirthRangeRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DateofBirthRangeRadioButton(){
if(!DateofBirthRangeRadioButton.isSelected()){
DateofBirthRangeRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_DateofBirthRangeRadioButton(){
return DateofBirthRangeRadioButton.isSelected();
}

public void fill_DOBRangeFromTextBox(String expectedValue, long millis) throws Exception {
DOBRangeFromTextBox.clear();
if(expectedValue.trim().length()>0){
DOBRangeFromTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DOBRangeFromTextBox(){
DOBRangeFromTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DOBRangeFromTextBox(){
DOBRangeFromTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_DOBRangeFromTextBox(){
return DOBRangeFromTextBox.getAttribute("value");
}

public void assertText_DOBRangeFromTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DOBRangeFromTextBox.getText());
}

public boolean verifyText_DOBRangeFromTextBox(String expectedValue){
if(DOBRangeFromTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DOBRangeFromTextBox(String attributeName, String expectedValue){
if(DOBRangeFromTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DOBRangeFromTextBox(){
try{
DOBRangeFromTextBox.isDisplayed();
return DOBRangeFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBRangeFromTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DOBRangeFromTextBox).perform();
DOBRangeFromTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DOBRangeToTextBox(String expectedValue, long millis) throws Exception {
DOBRangeToTextBox.clear();
if(expectedValue.trim().length()>0){
DOBRangeToTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DOBRangeToTextBox(){
DOBRangeToTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DOBRangeToTextBox(){
DOBRangeToTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_DOBRangeToTextBox(){
return DOBRangeToTextBox.getAttribute("value");
}

public void assertText_DOBRangeToTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DOBRangeToTextBox.getText());
}

public boolean verifyText_DOBRangeToTextBox(String expectedValue){
if(DOBRangeToTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DOBRangeToTextBox(String attributeName, String expectedValue){
if(DOBRangeToTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DOBRangeToTextBox(){
try{
DOBRangeToTextBox.isDisplayed();
return DOBRangeToTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBRangeToTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DOBRangeToTextBox).perform();
DOBRangeToTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AgeRadioButton(String attributeName, String expectedValue){
if(AgeRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgeRadioButton(){
try{
AgeRadioButton.isDisplayed();
return AgeRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AgeRadioButton(){
if(!AgeRadioButton.isSelected()){
AgeRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_AgeRadioButton(){
return AgeRadioButton.isSelected();
}

public void click_SearchResultsLabel(){
SearchResultsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchResultsLabel).click(SearchResultsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchResultsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SearchResultsLabel(){
return SearchResultsLabel.getText();
}

public void assertText_SearchResultsLabel(String expectedValue){
Assert.assertEquals(expectedValue, SearchResultsLabel.getText());
}

public boolean verifyText_SearchResultsLabel(String expectedValue){
if(SearchResultsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchResultsLabel(String attributeName, String expectedValue){
if(SearchResultsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultsLabel(){
try{
SearchResultsLabel.isDisplayed();
return SearchResultsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchResultsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchResultsLabel).perform();
SearchResultsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DataIndicatorWebElement(){
DataIndicatorWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_DataIndicatorWebElement(){
return DataIndicatorWebElement.getText();
}

public void assertText_DataIndicatorWebElement(String expectedValue){
Assert.assertEquals(expectedValue, DataIndicatorWebElement.getText());
}

public boolean verifyText_DataIndicatorWebElement(String expectedValue){
if(DataIndicatorWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DataIndicatorWebElement(String attributeName, String expectedValue){
if(DataIndicatorWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DataIndicatorWebElement(){
try{
DataIndicatorWebElement.isDisplayed();
return DataIndicatorWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SelectClientCheckBox(String attributeName, String expectedValue){
if(SelectClientCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectClientCheckBox(){
try{
SelectClientCheckBox.isDisplayed();
return SelectClientCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectClientCheckBox(){
if(!SelectClientCheckBox.isSelected()){
SelectClientCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SelectClientCheckBox(){
if(SelectClientCheckBox.isSelected()){
SelectClientCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectClientCheckBox(){
return SelectClientCheckBox.isSelected();
}

public void click_SetInContextButton(){
SetInContextButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SetInContextButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SetInContextButton).click(SetInContextButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SetInContextButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SetInContextButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SetInContextButton(String attributeName, String expectedValue){
if(SetInContextButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SetInContextButton(){
try{
SetInContextButton.isDisplayed();
return SetInContextButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SetInContextMessageWebElement(){
SetInContextMessageWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SetInContextMessageWebElement(){
return SetInContextMessageWebElement.getText();
}

public void assertText_SetInContextMessageWebElement(String expectedValue){
Assert.assertEquals(expectedValue, SetInContextMessageWebElement.getText());
}

public boolean verifyText_SetInContextMessageWebElement(String expectedValue){
if(SetInContextMessageWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SetInContextMessageWebElement(String attributeName, String expectedValue){
if(SetInContextMessageWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SetInContextMessageWebElement(){
try{
SetInContextMessageWebElement.isDisplayed();
return SetInContextMessageWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClientQuickEntryButton(){
ClientQuickEntryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientQuickEntryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientQuickEntryButton).click(ClientQuickEntryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientQuickEntryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientQuickEntryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClientQuickEntryButton(String attributeName, String expectedValue){
if(ClientQuickEntryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientQuickEntryButton(){
try{
ClientQuickEntryButton.isDisplayed();
return ClientQuickEntryButton;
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
