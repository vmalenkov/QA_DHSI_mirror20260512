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
public class IMM_OccupationEdu extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='layout-toolbar-title']")
private WebElement OccupationEduLabel;
private String defaultvalue_OccupationEduLabel = "Education and Occupation";
public String defaultvalue_OccupationEduLabel (){
return defaultvalue_OccupationEduLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='maintainOccupationForm:educationDataTable:educationFactoryAddButton:btnAdd']")
private WebElement AddEducationButton;

@FindBy(how=How.XPATH, using=".//*[@id='maintainOccupationForm:educationDataTable:educationFactory:factoryToolbarTop']/div[1]/span/div")
private WebElement AddEducationInfoLabel;
private String defaultvalue_AddEducationInfoLabel = "Add Education Information";
public String defaultvalue_AddEducationInfoLabel (){
return defaultvalue_AddEducationInfoLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='maintainOccupationForm:educationDataTable:educationFactory:education_orgFinder:orgNameAutoComplete:autoComplete_input']")
private WebElement SchoolTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='maintainOccupationForm:educationDataTable:educationFactory:education_orgFinder:orgNameAutoComplete:autoComplete_panel']/ul/li")
private WebElement SchoolLabel;

@FindBy(how=How.XPATH, using=".//*[@id='maintainOccupationForm:educationDataTable:educationFactory:educationSchoolYearSelOne:iTermSelectOneMenu']/div[3]/span")
private WebElement SchoolYearButton;

@FindBy(how=How.XPATH, using=".//*[@id='maintainOccupationForm:educationDataTable:educationFactory:educationSchoolYearSelOne:iTermSelectOneMenu_7']")
private WebElement SchoolYearLabel;

@FindBy(how=How.XPATH, using=".//*[@id='maintainOccupationForm:educationDataTable:educationFactory:educationSchoolGradeSelOne:iTermSelectOneMenu']/div[3]/span")
private WebElement GradeButton;

@FindBy(how=How.XPATH, using=".//*[@id='maintainOccupationForm:educationDataTable:educationFactory:educationSchoolGradeSelOne:iTermSelectOneMenu_2']")
private WebElement GradeLabel;

@FindBy(how=How.XPATH, using=".//*[@id='maintainOccupationForm:educationDataTable:educationFactory:educationSchoolClassId:inputText']")
private WebElement ClassTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='maintainOccupationForm:educationDataTable:educationFactory:education_NewEffectiveDate:frompicker:dateInput_input']")
private WebElement EffectiveFromEduTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='maintainOccupationForm:educationDataTable:educationFactory:Bottom_btnApplyAdd']")
private WebElement ApplyEduButton;

@FindBy(how=How.XPATH, using=".//*[@id='maintainOccupationForm:educationDataTable:dataTable_data']/tr/td[1]/div/div[2]/span")
private WebElement SelectEducationRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='maintainOccupationForm:occupationDataTable:occupationFactoryAddButton:btnAdd']")
private WebElement AddOccupationButton;

@FindBy(how=How.XPATH, using=".//*[@id='maintainOccupationForm:occupationDataTable:occupationFactory:factoryToolbarTop']/div[1]/span/div")
private WebElement AddOccupationLabel;
private String defaultvalue_AddOccupationLabel = "Add Occupation";
public String defaultvalue_AddOccupationLabel (){
return defaultvalue_AddOccupationLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='maintainOccupationForm:occupationDataTable:occupationFactory:occupationautocomplete:autoComplete_input']")
private WebElement OccupationTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='maintainOccupationForm:occupationDataTable:occupationFactory:occupationautocomplete:autoComplete_panel']/ul/li")
private WebElement OccupationLabel;

@FindBy(how=How.XPATH, using=".//*[@id='maintainOccupationForm:occupationDataTable:occupationFactory:occupation_NewEffectiveDate:frompicker:dateInput_input']")
private WebElement EffectiveFromOccuTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='maintainOccupationForm:occupationDataTable:occupationFactory:Bottom_btnApplyAdd']")
private WebElement ApplyOccuButton;

@FindBy(how=How.XPATH, using=".//*[@id='maintainOccupationForm:occupationDataTable:dataTable_data']/tr/td[1]/div/div[2]/span")
private WebElement SelectOccupationRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='actionMenuSave:commandButtonId']")
private WebElement SaveButton;

@FindBy(how=How.XPATH, using=".//*[@id='infoMessage_container']/div/div/div[2]/span")
private WebElement OccuEduSavedLabel;
private String defaultvalue_OccuEduSavedLabel = "Occupation/Education information was successfully updated.";
public String defaultvalue_OccuEduSavedLabel (){
return defaultvalue_OccuEduSavedLabel;
}


public void click_OccupationEduLabel(){
OccupationEduLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OccupationEduLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OccupationEduLabel).click(OccupationEduLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OccupationEduLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OccupationEduLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_OccupationEduLabel(){
return OccupationEduLabel.getText();
}

public void assertText_OccupationEduLabel(String expectedValue){
Assert.assertEquals(expectedValue, OccupationEduLabel.getText());
}

public boolean verifyText_OccupationEduLabel(String expectedValue){
if(OccupationEduLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OccupationEduLabel(String attributeName, String expectedValue){
if(OccupationEduLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OccupationEduLabel(){
try{
OccupationEduLabel.isDisplayed();
return OccupationEduLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OccupationEduLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OccupationEduLabel).perform();
OccupationEduLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddEducationButton(){
AddEducationButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddEducationButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddEducationButton).click(AddEducationButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddEducationButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddEducationButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddEducationButton(String attributeName, String expectedValue){
if(AddEducationButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddEducationButton(){
try{
AddEducationButton.isDisplayed();
return AddEducationButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddEducationInfoLabel(){
AddEducationInfoLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddEducationInfoLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddEducationInfoLabel).click(AddEducationInfoLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddEducationInfoLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddEducationInfoLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_AddEducationInfoLabel(){
return AddEducationInfoLabel.getText();
}

public void assertText_AddEducationInfoLabel(String expectedValue){
Assert.assertEquals(expectedValue, AddEducationInfoLabel.getText());
}

public boolean verifyText_AddEducationInfoLabel(String expectedValue){
if(AddEducationInfoLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddEducationInfoLabel(String attributeName, String expectedValue){
if(AddEducationInfoLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddEducationInfoLabel(){
try{
AddEducationInfoLabel.isDisplayed();
return AddEducationInfoLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddEducationInfoLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddEducationInfoLabel).perform();
AddEducationInfoLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_SchoolTextBox(String expectedValue, long millis) throws Exception {
SchoolTextBox.clear();
if(expectedValue.trim().length()>0){
SchoolTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SchoolTextBox(){
SchoolTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SchoolTextBox(){
SchoolTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SchoolTextBox(){
return SchoolTextBox.getAttribute("value");
}

public void assertText_SchoolTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SchoolTextBox.getText());
}

public boolean verifyText_SchoolTextBox(String expectedValue){
if(SchoolTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SchoolTextBox(String attributeName, String expectedValue){
if(SchoolTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SchoolTextBox(){
try{
SchoolTextBox.isDisplayed();
return SchoolTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SchoolTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SchoolTextBox).perform();
SchoolTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SchoolLabel(){
SchoolLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SchoolLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SchoolLabel).click(SchoolLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SchoolLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SchoolLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SchoolLabel(){
return SchoolLabel.getText();
}

public void assertText_SchoolLabel(String expectedValue){
Assert.assertEquals(expectedValue, SchoolLabel.getText());
}

public boolean verifyText_SchoolLabel(String expectedValue){
if(SchoolLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SchoolLabel(String attributeName, String expectedValue){
if(SchoolLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SchoolLabel(){
try{
SchoolLabel.isDisplayed();
return SchoolLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SchoolLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SchoolLabel).perform();
SchoolLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SchoolYearButton(){
SchoolYearButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SchoolYearButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SchoolYearButton).click(SchoolYearButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SchoolYearButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SchoolYearButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SchoolYearButton(String attributeName, String expectedValue){
if(SchoolYearButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SchoolYearButton(){
try{
SchoolYearButton.isDisplayed();
return SchoolYearButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SchoolYearLabel(){
SchoolYearLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SchoolYearLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SchoolYearLabel).click(SchoolYearLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SchoolYearLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SchoolYearLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SchoolYearLabel(){
return SchoolYearLabel.getText();
}

public void assertText_SchoolYearLabel(String expectedValue){
Assert.assertEquals(expectedValue, SchoolYearLabel.getText());
}

public boolean verifyText_SchoolYearLabel(String expectedValue){
if(SchoolYearLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SchoolYearLabel(String attributeName, String expectedValue){
if(SchoolYearLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SchoolYearLabel(){
try{
SchoolYearLabel.isDisplayed();
return SchoolYearLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SchoolYearLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SchoolYearLabel).perform();
SchoolYearLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GradeButton(){
GradeButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GradeButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(GradeButton).click(GradeButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GradeButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GradeButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GradeButton(String attributeName, String expectedValue){
if(GradeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GradeButton(){
try{
GradeButton.isDisplayed();
return GradeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_GradeLabel(){
GradeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GradeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(GradeLabel).click(GradeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GradeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GradeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_GradeLabel(){
return GradeLabel.getText();
}

public void assertText_GradeLabel(String expectedValue){
Assert.assertEquals(expectedValue, GradeLabel.getText());
}

public boolean verifyText_GradeLabel(String expectedValue){
if(GradeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GradeLabel(String attributeName, String expectedValue){
if(GradeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GradeLabel(){
try{
GradeLabel.isDisplayed();
return GradeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GradeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(GradeLabel).perform();
GradeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ClassTextBox(String expectedValue, long millis) throws Exception {
ClassTextBox.clear();
if(expectedValue.trim().length()>0){
ClassTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClassTextBox(){
ClassTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClassTextBox(){
ClassTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ClassTextBox(){
return ClassTextBox.getAttribute("value");
}

public void assertText_ClassTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ClassTextBox.getText());
}

public boolean verifyText_ClassTextBox(String expectedValue){
if(ClassTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClassTextBox(String attributeName, String expectedValue){
if(ClassTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClassTextBox(){
try{
ClassTextBox.isDisplayed();
return ClassTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClassTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClassTextBox).perform();
ClassTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveFromEduTextBox(String expectedValue, long millis) throws Exception {
EffectiveFromEduTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveFromEduTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveFromEduTextBox(){
EffectiveFromEduTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveFromEduTextBox(){
EffectiveFromEduTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveFromEduTextBox(){
return EffectiveFromEduTextBox.getAttribute("value");
}

public void assertText_EffectiveFromEduTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveFromEduTextBox.getText());
}

public boolean verifyText_EffectiveFromEduTextBox(String expectedValue){
if(EffectiveFromEduTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveFromEduTextBox(String attributeName, String expectedValue){
if(EffectiveFromEduTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveFromEduTextBox(){
try{
EffectiveFromEduTextBox.isDisplayed();
return EffectiveFromEduTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveFromEduTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveFromEduTextBox).perform();
EffectiveFromEduTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyEduButton(){
ApplyEduButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyEduButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ApplyEduButton).click(ApplyEduButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyEduButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplyEduButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyEduButton(String attributeName, String expectedValue){
if(ApplyEduButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyEduButton(){
try{
ApplyEduButton.isDisplayed();
return ApplyEduButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SelectEducationRadioButton(String attributeName, String expectedValue){
if(SelectEducationRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectEducationRadioButton(){
try{
SelectEducationRadioButton.isDisplayed();
return SelectEducationRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectEducationRadioButton(){
if(!SelectEducationRadioButton.isSelected()){
SelectEducationRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectEducationRadioButton(){
return SelectEducationRadioButton.isSelected();
}

public void click_AddOccupationButton(){
AddOccupationButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddOccupationButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddOccupationButton).click(AddOccupationButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddOccupationButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddOccupationButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddOccupationButton(String attributeName, String expectedValue){
if(AddOccupationButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOccupationButton(){
try{
AddOccupationButton.isDisplayed();
return AddOccupationButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddOccupationLabel(){
AddOccupationLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddOccupationLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddOccupationLabel).click(AddOccupationLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddOccupationLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddOccupationLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_AddOccupationLabel(){
return AddOccupationLabel.getText();
}

public void assertText_AddOccupationLabel(String expectedValue){
Assert.assertEquals(expectedValue, AddOccupationLabel.getText());
}

public boolean verifyText_AddOccupationLabel(String expectedValue){
if(AddOccupationLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddOccupationLabel(String attributeName, String expectedValue){
if(AddOccupationLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOccupationLabel(){
try{
AddOccupationLabel.isDisplayed();
return AddOccupationLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddOccupationLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddOccupationLabel).perform();
AddOccupationLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_OccupationTextBox(String expectedValue, long millis) throws Exception {
OccupationTextBox.clear();
if(expectedValue.trim().length()>0){
OccupationTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OccupationTextBox(){
OccupationTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OccupationTextBox(){
OccupationTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_OccupationTextBox(){
return OccupationTextBox.getAttribute("value");
}

public void assertText_OccupationTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OccupationTextBox.getText());
}

public boolean verifyText_OccupationTextBox(String expectedValue){
if(OccupationTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OccupationTextBox(String attributeName, String expectedValue){
if(OccupationTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OccupationTextBox(){
try{
OccupationTextBox.isDisplayed();
return OccupationTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OccupationTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OccupationTextBox).perform();
OccupationTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OccupationLabel(){
OccupationLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OccupationLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OccupationLabel).click(OccupationLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OccupationLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OccupationLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_OccupationLabel(){
return OccupationLabel.getText();
}

public void assertText_OccupationLabel(String expectedValue){
Assert.assertEquals(expectedValue, OccupationLabel.getText());
}

public boolean verifyText_OccupationLabel(String expectedValue){
if(OccupationLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OccupationLabel(String attributeName, String expectedValue){
if(OccupationLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OccupationLabel(){
try{
OccupationLabel.isDisplayed();
return OccupationLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OccupationLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OccupationLabel).perform();
OccupationLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveFromOccuTextBox(String expectedValue, long millis) throws Exception {
EffectiveFromOccuTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveFromOccuTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveFromOccuTextBox(){
EffectiveFromOccuTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveFromOccuTextBox(){
EffectiveFromOccuTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveFromOccuTextBox(){
return EffectiveFromOccuTextBox.getAttribute("value");
}

public void assertText_EffectiveFromOccuTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveFromOccuTextBox.getText());
}

public boolean verifyText_EffectiveFromOccuTextBox(String expectedValue){
if(EffectiveFromOccuTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveFromOccuTextBox(String attributeName, String expectedValue){
if(EffectiveFromOccuTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveFromOccuTextBox(){
try{
EffectiveFromOccuTextBox.isDisplayed();
return EffectiveFromOccuTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveFromOccuTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveFromOccuTextBox).perform();
EffectiveFromOccuTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyOccuButton(){
ApplyOccuButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyOccuButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ApplyOccuButton).click(ApplyOccuButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyOccuButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplyOccuButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyOccuButton(String attributeName, String expectedValue){
if(ApplyOccuButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyOccuButton(){
try{
ApplyOccuButton.isDisplayed();
return ApplyOccuButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SelectOccupationRadioButton(String attributeName, String expectedValue){
if(SelectOccupationRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectOccupationRadioButton(){
try{
SelectOccupationRadioButton.isDisplayed();
return SelectOccupationRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectOccupationRadioButton(){
if(!SelectOccupationRadioButton.isSelected()){
SelectOccupationRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectOccupationRadioButton(){
return SelectOccupationRadioButton.isSelected();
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

public void click_OccuEduSavedLabel(){
OccuEduSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OccuEduSavedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OccuEduSavedLabel).click(OccuEduSavedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OccuEduSavedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OccuEduSavedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_OccuEduSavedLabel(){
return OccuEduSavedLabel.getText();
}

public void assertText_OccuEduSavedLabel(String expectedValue){
Assert.assertEquals(expectedValue, OccuEduSavedLabel.getText());
}

public boolean verifyText_OccuEduSavedLabel(String expectedValue){
if(OccuEduSavedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OccuEduSavedLabel(String attributeName, String expectedValue){
if(OccuEduSavedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OccuEduSavedLabel(){
try{
OccuEduSavedLabel.isDisplayed();
return OccuEduSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OccuEduSavedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OccuEduSavedLabel).perform();
OccuEduSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
