package pageObjects.OHISS;
import java.util.List;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.By;
import selenium_custom.support.pagefactory.FileBasedElementLocatorFactory;
import selenium_custom.support.pagefactory.SearchWith;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.PageFactory;
import utility.Properties;
import utility.ObjectRepository;

public class EditScreeningClassroomPg extends  pageObjects.BasePage {

public static final String PAGE = "OHISS.EditScreeningClassroomPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_OHISS.json";

@SearchWith (inPage = EditScreeningClassroomPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GradeLabel")
private WebElement GradeLabel;

@SearchWith (inPage = EditScreeningClassroomPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClassGroupLabel")
private WebElement ClassGroupLabel;

@SearchWith (inPage = EditScreeningClassroomPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TeacherInstructorNameLabel")
private WebElement TeacherInstructorNameLabel;

@SearchWith (inPage = EditScreeningClassroomPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EffectiveStartYearLabel")
private WebElement EffectiveStartYearLabel;

@SearchWith (inPage = EditScreeningClassroomPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningTypeDropDown")
private WebElement ScreeningTypeDropDown;

@SearchWith (inPage = EditScreeningClassroomPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StudentsListStudentNameLink")
private WebElement StudentsListStudentNameLink;

@SearchWith (inPage = EditScreeningClassroomPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeleteStudentButton")
private WebElement DeleteStudentButton;

@SearchWith (inPage = EditScreeningClassroomPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewStudentButton")
private WebElement NewStudentButton;

@SearchWith (inPage = EditScreeningClassroomPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GoBackButton")
private WebElement GoBackButton;

@SearchWith (inPage = EditScreeningClassroomPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

public void click_GradeLabel(Properties properties){
GradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GradeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GradeLabel).click(GradeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GradeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GradeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_GradeLabel(WebDriver driver, Properties properties){
if (getElement_GradeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningClassroomPg.PAGE, "GradeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GradeLabel(driver, properties)==null) return null;
}
GradeLabel.isDisplayed();
return GradeLabel;
}

public WebElement verifyEnabled_GradeLabel(Properties properties) throws Exception {
try{
GradeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GradeLabel.isEnabled()) {
throw new Exception("GradeLabel is not Enabled");
}
return GradeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GradeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningClassroomPg.PAGE, "GradeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GradeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GradeLabel).perform();
GradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClassGroupLabel(Properties properties){
ClassGroupLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClassGroupLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClassGroupLabel).click(ClassGroupLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClassGroupLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClassGroupLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClassGroupLabel(){
return ClassGroupLabel.getText();
}

public void assertText_ClassGroupLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClassGroupLabel.getText());
}

public boolean verifyText_ClassGroupLabel(String expectedValue){
if(ClassGroupLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClassGroupLabel(String attributeName, String expectedValue){
if(ClassGroupLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClassGroupLabel(WebDriver driver, Properties properties){
if (getElement_ClassGroupLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningClassroomPg.PAGE, "ClassGroupLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClassGroupLabel(driver, properties)==null) return null;
}
ClassGroupLabel.isDisplayed();
return ClassGroupLabel;
}

public WebElement verifyEnabled_ClassGroupLabel(Properties properties) throws Exception {
try{
ClassGroupLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClassGroupLabel.isEnabled()) {
throw new Exception("ClassGroupLabel is not Enabled");
}
return ClassGroupLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClassGroupLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningClassroomPg.PAGE, "ClassGroupLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClassGroupLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClassGroupLabel).perform();
ClassGroupLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TeacherInstructorNameLabel(Properties properties){
TeacherInstructorNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TeacherInstructorNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TeacherInstructorNameLabel).click(TeacherInstructorNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TeacherInstructorNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TeacherInstructorNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TeacherInstructorNameLabel(){
return TeacherInstructorNameLabel.getText();
}

public void assertText_TeacherInstructorNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, TeacherInstructorNameLabel.getText());
}

public boolean verifyText_TeacherInstructorNameLabel(String expectedValue){
if(TeacherInstructorNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TeacherInstructorNameLabel(String attributeName, String expectedValue){
if(TeacherInstructorNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TeacherInstructorNameLabel(WebDriver driver, Properties properties){
if (getElement_TeacherInstructorNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningClassroomPg.PAGE, "TeacherInstructorNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TeacherInstructorNameLabel(driver, properties)==null) return null;
}
TeacherInstructorNameLabel.isDisplayed();
return TeacherInstructorNameLabel;
}

public WebElement verifyEnabled_TeacherInstructorNameLabel(Properties properties) throws Exception {
try{
TeacherInstructorNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TeacherInstructorNameLabel.isEnabled()) {
throw new Exception("TeacherInstructorNameLabel is not Enabled");
}
return TeacherInstructorNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TeacherInstructorNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningClassroomPg.PAGE, "TeacherInstructorNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TeacherInstructorNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TeacherInstructorNameLabel).perform();
TeacherInstructorNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveStartYearLabel(Properties properties){
EffectiveStartYearLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveStartYearLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveStartYearLabel).click(EffectiveStartYearLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveStartYearLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EffectiveStartYearLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveStartYearLabel(){
return EffectiveStartYearLabel.getText();
}

public void assertText_EffectiveStartYearLabel(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveStartYearLabel.getText());
}

public boolean verifyText_EffectiveStartYearLabel(String expectedValue){
if(EffectiveStartYearLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveStartYearLabel(String attributeName, String expectedValue){
if(EffectiveStartYearLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveStartYearLabel(WebDriver driver, Properties properties){
if (getElement_EffectiveStartYearLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningClassroomPg.PAGE, "EffectiveStartYearLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EffectiveStartYearLabel(driver, properties)==null) return null;
}
EffectiveStartYearLabel.isDisplayed();
return EffectiveStartYearLabel;
}

public WebElement verifyEnabled_EffectiveStartYearLabel(Properties properties) throws Exception {
try{
EffectiveStartYearLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EffectiveStartYearLabel.isEnabled()) {
throw new Exception("EffectiveStartYearLabel is not Enabled");
}
return EffectiveStartYearLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EffectiveStartYearLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningClassroomPg.PAGE, "EffectiveStartYearLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveStartYearLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveStartYearLabel).perform();
EffectiveStartYearLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ScreeningTypeDropDown(String attributeName, String expectedValue){
if(ScreeningTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreeningTypeDropDown(WebDriver driver, Properties properties){
if (getElement_ScreeningTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningClassroomPg.PAGE, "ScreeningTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScreeningTypeDropDown(driver, properties)==null) return null;
}
ScreeningTypeDropDown.isDisplayed();
return ScreeningTypeDropDown;
}

public WebElement verifyEnabled_ScreeningTypeDropDown(Properties properties) throws Exception {
try{
ScreeningTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScreeningTypeDropDown.isEnabled()) {
throw new Exception("ScreeningTypeDropDown is not Enabled");
}
return ScreeningTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreeningTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningClassroomPg.PAGE, "ScreeningTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ScreeningTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ScreeningTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ScreeningTypeDropDown(String inputdata, Properties properties){
new Select (ScreeningTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ScreeningTypeDropDown(){
return new Select (ScreeningTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ScreeningTypeDropDown(){
return new Select (ScreeningTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_StudentsListStudentNameLink(Properties properties){
StudentsListStudentNameLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StudentsListStudentNameLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StudentsListStudentNameLink).click(StudentsListStudentNameLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StudentsListStudentNameLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StudentsListStudentNameLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StudentsListStudentNameLink(){
return StudentsListStudentNameLink.getText();
}

public void assertText_StudentsListStudentNameLink(String expectedValue){
Assert.assertEquals(expectedValue, StudentsListStudentNameLink.getText());
}

public boolean verifyText_StudentsListStudentNameLink(String expectedValue){
if(StudentsListStudentNameLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StudentsListStudentNameLink(String attributeName, String expectedValue){
if(StudentsListStudentNameLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StudentsListStudentNameLink(WebDriver driver, Properties properties){
if (getElement_StudentsListStudentNameLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningClassroomPg.PAGE, "StudentsListStudentNameLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StudentsListStudentNameLink(driver, properties)==null) return null;
}
StudentsListStudentNameLink.isDisplayed();
return StudentsListStudentNameLink;
}

public WebElement verifyEnabled_StudentsListStudentNameLink(Properties properties) throws Exception {
try{
StudentsListStudentNameLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StudentsListStudentNameLink.isEnabled()) {
throw new Exception("StudentsListStudentNameLink is not Enabled");
}
return StudentsListStudentNameLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StudentsListStudentNameLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningClassroomPg.PAGE, "StudentsListStudentNameLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StudentsListStudentNameLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StudentsListStudentNameLink).perform();
StudentsListStudentNameLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteStudentButton(Properties properties){
DeleteStudentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteStudentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeleteStudentButton).click(DeleteStudentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteStudentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeleteStudentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeleteStudentButton(String attributeName, String expectedValue){
if(DeleteStudentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeleteStudentButton(WebDriver driver, Properties properties){
if (getElement_DeleteStudentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningClassroomPg.PAGE, "DeleteStudentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeleteStudentButton(driver, properties)==null) return null;
}
DeleteStudentButton.isDisplayed();
return DeleteStudentButton;
}

public WebElement verifyEnabled_DeleteStudentButton(Properties properties) throws Exception {
try{
DeleteStudentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeleteStudentButton.isEnabled()) {
throw new Exception("DeleteStudentButton is not Enabled");
}
return DeleteStudentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeleteStudentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningClassroomPg.PAGE, "DeleteStudentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NewStudentButton(Properties properties){
NewStudentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewStudentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewStudentButton).click(NewStudentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewStudentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewStudentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NewStudentButton(String attributeName, String expectedValue){
if(NewStudentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewStudentButton(WebDriver driver, Properties properties){
if (getElement_NewStudentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningClassroomPg.PAGE, "NewStudentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewStudentButton(driver, properties)==null) return null;
}
NewStudentButton.isDisplayed();
return NewStudentButton;
}

public WebElement verifyEnabled_NewStudentButton(Properties properties) throws Exception {
try{
NewStudentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewStudentButton.isEnabled()) {
throw new Exception("NewStudentButton is not Enabled");
}
return NewStudentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewStudentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningClassroomPg.PAGE, "NewStudentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_GoBackButton(Properties properties){
GoBackButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GoBackButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GoBackButton).click(GoBackButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GoBackButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GoBackButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GoBackButton(String attributeName, String expectedValue){
if(GoBackButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GoBackButton(WebDriver driver, Properties properties){
if (getElement_GoBackButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningClassroomPg.PAGE, "GoBackButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GoBackButton(driver, properties)==null) return null;
}
GoBackButton.isDisplayed();
return GoBackButton;
}

public WebElement verifyEnabled_GoBackButton(Properties properties) throws Exception {
try{
GoBackButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GoBackButton.isEnabled()) {
throw new Exception("GoBackButton is not Enabled");
}
return GoBackButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GoBackButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningClassroomPg.PAGE, "GoBackButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelButton(Properties properties){
CancelButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelButton).click(CancelButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelButton(String attributeName, String expectedValue){
if(CancelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelButton(WebDriver driver, Properties properties){
if (getElement_CancelButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EditScreeningClassroomPg.PAGE, "CancelButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelButton(driver, properties)==null) return null;
}
CancelButton.isDisplayed();
return CancelButton;
}

public WebElement verifyEnabled_CancelButton(Properties properties) throws Exception {
try{
CancelButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelButton.isEnabled()) {
throw new Exception("CancelButton is not Enabled");
}
return CancelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EditScreeningClassroomPg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "EditScreeningClassroomPg [GradeLabel]";
if (verifyPresent_GradeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningClassroomPg [ClassGroupLabel]";
if (verifyPresent_ClassGroupLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningClassroomPg [TeacherInstructorNameLabel]";
if (verifyPresent_TeacherInstructorNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningClassroomPg [EffectiveStartYearLabel]";
if (verifyPresent_EffectiveStartYearLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningClassroomPg [ScreeningTypeDropDown]";
if (verifyPresent_ScreeningTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningClassroomPg [StudentsListStudentNameLink]";
if (verifyPresent_StudentsListStudentNameLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningClassroomPg [DeleteStudentButton]";
if (verifyPresent_DeleteStudentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningClassroomPg [NewStudentButton]";
if (verifyPresent_NewStudentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningClassroomPg [GoBackButton]";
if (verifyPresent_GoBackButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EditScreeningClassroomPg [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
