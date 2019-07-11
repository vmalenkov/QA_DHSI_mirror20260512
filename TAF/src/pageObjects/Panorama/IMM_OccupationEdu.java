package pageObjects.Panorama;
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

public class IMM_OccupationEdu extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.IMM_OccupationEdu";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OccupationEduLabel")
private WebElement OccupationEduLabel;
private String defaultvalue_OccupationEduLabel = "Education and Occupation";
public String defaultvalue_OccupationEduLabel (){
return defaultvalue_OccupationEduLabel;
}


@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddEducationButton")
private WebElement AddEducationButton;

@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddEducationInfoLabel")
private WebElement AddEducationInfoLabel;
private String defaultvalue_AddEducationInfoLabel = "Add Education Information";
public String defaultvalue_AddEducationInfoLabel (){
return defaultvalue_AddEducationInfoLabel;
}


@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SchoolTextBox")
private WebElement SchoolTextBox;

@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SchoolLabel")
private WebElement SchoolLabel;

@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SchoolYearButton")
private WebElement SchoolYearButton;

@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SchoolYearLabel")
private WebElement SchoolYearLabel;

@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GradeButton")
private WebElement GradeButton;

@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GradeLabel")
private WebElement GradeLabel;

@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClassTextBox")
private WebElement ClassTextBox;

@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EffectiveFromEduTextBox")
private WebElement EffectiveFromEduTextBox;

@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ApplyEduButton")
private WebElement ApplyEduButton;

@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectEducationRadioButton")
private WebElement SelectEducationRadioButton;

@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddOccupationButton")
private WebElement AddOccupationButton;

@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddOccupationLabel")
private WebElement AddOccupationLabel;
private String defaultvalue_AddOccupationLabel = "Add Occupation";
public String defaultvalue_AddOccupationLabel (){
return defaultvalue_AddOccupationLabel;
}


@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OccupationTextBox")
private WebElement OccupationTextBox;

@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OccupationLabel")
private WebElement OccupationLabel;

@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EffectiveFromOccuTextBox")
private WebElement EffectiveFromOccuTextBox;

@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ApplyOccuButton")
private WebElement ApplyOccuButton;

@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectOccupationRadioButton")
private WebElement SelectOccupationRadioButton;

@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = IMM_OccupationEdu.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OccuEduSavedLabel")
private WebElement OccuEduSavedLabel;
private String defaultvalue_OccuEduSavedLabel = "Occupation/Education information was successfully updated.";
public String defaultvalue_OccuEduSavedLabel (){
return defaultvalue_OccuEduSavedLabel;
}


public void click_OccupationEduLabel(Properties properties){
OccupationEduLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OccupationEduLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OccupationEduLabel).click(OccupationEduLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OccupationEduLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OccupationEduLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_OccupationEduLabel(WebDriver driver, Properties properties){
if (getElement_OccupationEduLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "OccupationEduLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OccupationEduLabel(driver, properties)==null) return null;
}
OccupationEduLabel.isDisplayed();
return OccupationEduLabel;
}

public WebElement verifyEnabled_OccupationEduLabel(Properties properties) throws Exception {
try{
OccupationEduLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OccupationEduLabel.isEnabled()) {
throw new Exception("OccupationEduLabel is not Enabled");
}
return OccupationEduLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OccupationEduLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "OccupationEduLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OccupationEduLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OccupationEduLabel).perform();
OccupationEduLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddEducationButton(Properties properties){
AddEducationButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddEducationButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddEducationButton).click(AddEducationButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddEducationButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddEducationButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddEducationButton(String attributeName, String expectedValue){
if(AddEducationButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddEducationButton(WebDriver driver, Properties properties){
if (getElement_AddEducationButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "AddEducationButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddEducationButton(driver, properties)==null) return null;
}
AddEducationButton.isDisplayed();
return AddEducationButton;
}

public WebElement verifyEnabled_AddEducationButton(Properties properties) throws Exception {
try{
AddEducationButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddEducationButton.isEnabled()) {
throw new Exception("AddEducationButton is not Enabled");
}
return AddEducationButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddEducationButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "AddEducationButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddEducationInfoLabel(Properties properties){
AddEducationInfoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddEducationInfoLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddEducationInfoLabel).click(AddEducationInfoLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddEducationInfoLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddEducationInfoLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_AddEducationInfoLabel(WebDriver driver, Properties properties){
if (getElement_AddEducationInfoLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "AddEducationInfoLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddEducationInfoLabel(driver, properties)==null) return null;
}
AddEducationInfoLabel.isDisplayed();
return AddEducationInfoLabel;
}

public WebElement verifyEnabled_AddEducationInfoLabel(Properties properties) throws Exception {
try{
AddEducationInfoLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddEducationInfoLabel.isEnabled()) {
throw new Exception("AddEducationInfoLabel is not Enabled");
}
return AddEducationInfoLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddEducationInfoLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "AddEducationInfoLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddEducationInfoLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddEducationInfoLabel).perform();
AddEducationInfoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SchoolTextBox(String expectedValue, long millis) throws Exception {
SchoolTextBox.clear();
if(expectedValue.trim().length()>0){
SchoolTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SchoolTextBox(Properties properties){
SchoolTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SchoolTextBox(Properties properties){
SchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SchoolTextBox(WebDriver driver, Properties properties){
if (getElement_SchoolTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "SchoolTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SchoolTextBox(driver, properties)==null) return null;
}
SchoolTextBox.isDisplayed();
return SchoolTextBox;
}

public WebElement verifyEnabled_SchoolTextBox(Properties properties) throws Exception {
try{
SchoolTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SchoolTextBox.isEnabled()) {
throw new Exception("SchoolTextBox is not Enabled");
}
return SchoolTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SchoolTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "SchoolTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SchoolTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SchoolTextBox).perform();
SchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SchoolLabel(Properties properties){
SchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SchoolLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SchoolLabel).click(SchoolLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SchoolLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SchoolLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SchoolLabel(WebDriver driver, Properties properties){
if (getElement_SchoolLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "SchoolLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SchoolLabel(driver, properties)==null) return null;
}
SchoolLabel.isDisplayed();
return SchoolLabel;
}

public WebElement verifyEnabled_SchoolLabel(Properties properties) throws Exception {
try{
SchoolLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SchoolLabel.isEnabled()) {
throw new Exception("SchoolLabel is not Enabled");
}
return SchoolLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SchoolLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "SchoolLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SchoolLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SchoolLabel).perform();
SchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SchoolYearButton(Properties properties){
SchoolYearButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SchoolYearButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SchoolYearButton).click(SchoolYearButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SchoolYearButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SchoolYearButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SchoolYearButton(String attributeName, String expectedValue){
if(SchoolYearButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SchoolYearButton(WebDriver driver, Properties properties){
if (getElement_SchoolYearButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "SchoolYearButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SchoolYearButton(driver, properties)==null) return null;
}
SchoolYearButton.isDisplayed();
return SchoolYearButton;
}

public WebElement verifyEnabled_SchoolYearButton(Properties properties) throws Exception {
try{
SchoolYearButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SchoolYearButton.isEnabled()) {
throw new Exception("SchoolYearButton is not Enabled");
}
return SchoolYearButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SchoolYearButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "SchoolYearButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SchoolYearLabel(Properties properties){
SchoolYearLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SchoolYearLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SchoolYearLabel).click(SchoolYearLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SchoolYearLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SchoolYearLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SchoolYearLabel(WebDriver driver, Properties properties){
if (getElement_SchoolYearLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "SchoolYearLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SchoolYearLabel(driver, properties)==null) return null;
}
SchoolYearLabel.isDisplayed();
return SchoolYearLabel;
}

public WebElement verifyEnabled_SchoolYearLabel(Properties properties) throws Exception {
try{
SchoolYearLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SchoolYearLabel.isEnabled()) {
throw new Exception("SchoolYearLabel is not Enabled");
}
return SchoolYearLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SchoolYearLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "SchoolYearLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SchoolYearLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SchoolYearLabel).perform();
SchoolYearLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GradeButton(Properties properties){
GradeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GradeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GradeButton).click(GradeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GradeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GradeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GradeButton(String attributeName, String expectedValue){
if(GradeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GradeButton(WebDriver driver, Properties properties){
if (getElement_GradeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "GradeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GradeButton(driver, properties)==null) return null;
}
GradeButton.isDisplayed();
return GradeButton;
}

public WebElement verifyEnabled_GradeButton(Properties properties) throws Exception {
try{
GradeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GradeButton.isEnabled()) {
throw new Exception("GradeButton is not Enabled");
}
return GradeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GradeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "GradeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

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
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "GradeLabel");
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
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "GradeLabel");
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

public void fill_ClassTextBox(String expectedValue, long millis) throws Exception {
ClassTextBox.clear();
if(expectedValue.trim().length()>0){
ClassTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClassTextBox(Properties properties){
ClassTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClassTextBox(Properties properties){
ClassTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ClassTextBox(WebDriver driver, Properties properties){
if (getElement_ClassTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "ClassTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClassTextBox(driver, properties)==null) return null;
}
ClassTextBox.isDisplayed();
return ClassTextBox;
}

public WebElement verifyEnabled_ClassTextBox(Properties properties) throws Exception {
try{
ClassTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClassTextBox.isEnabled()) {
throw new Exception("ClassTextBox is not Enabled");
}
return ClassTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClassTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "ClassTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClassTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClassTextBox).perform();
ClassTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveFromEduTextBox(String expectedValue, long millis) throws Exception {
EffectiveFromEduTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveFromEduTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveFromEduTextBox(Properties properties){
EffectiveFromEduTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveFromEduTextBox(Properties properties){
EffectiveFromEduTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_EffectiveFromEduTextBox(WebDriver driver, Properties properties){
if (getElement_EffectiveFromEduTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "EffectiveFromEduTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EffectiveFromEduTextBox(driver, properties)==null) return null;
}
EffectiveFromEduTextBox.isDisplayed();
return EffectiveFromEduTextBox;
}

public WebElement verifyEnabled_EffectiveFromEduTextBox(Properties properties) throws Exception {
try{
EffectiveFromEduTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EffectiveFromEduTextBox.isEnabled()) {
throw new Exception("EffectiveFromEduTextBox is not Enabled");
}
return EffectiveFromEduTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EffectiveFromEduTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "EffectiveFromEduTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveFromEduTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveFromEduTextBox).perform();
EffectiveFromEduTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyEduButton(Properties properties){
ApplyEduButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyEduButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ApplyEduButton).click(ApplyEduButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyEduButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplyEduButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyEduButton(String attributeName, String expectedValue){
if(ApplyEduButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyEduButton(WebDriver driver, Properties properties){
if (getElement_ApplyEduButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "ApplyEduButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ApplyEduButton(driver, properties)==null) return null;
}
ApplyEduButton.isDisplayed();
return ApplyEduButton;
}

public WebElement verifyEnabled_ApplyEduButton(Properties properties) throws Exception {
try{
ApplyEduButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ApplyEduButton.isEnabled()) {
throw new Exception("ApplyEduButton is not Enabled");
}
return ApplyEduButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApplyEduButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "ApplyEduButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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

public WebElement verifyPresent_SelectEducationRadioButton(WebDriver driver, Properties properties){
if (getElement_SelectEducationRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "SelectEducationRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectEducationRadioButton(driver, properties)==null) return null;
}
SelectEducationRadioButton.isDisplayed();
return SelectEducationRadioButton;
}

public WebElement verifyEnabled_SelectEducationRadioButton(Properties properties) throws Exception {
try{
SelectEducationRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectEducationRadioButton.isEnabled()) {
throw new Exception("SelectEducationRadioButton is not Enabled");
}
return SelectEducationRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectEducationRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "SelectEducationRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectEducationRadioButton(Properties properties){
if(!SelectEducationRadioButton.isSelected()){
SelectEducationRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectEducationRadioButton(){
return SelectEducationRadioButton.isSelected();
}

public void click_AddOccupationButton(Properties properties){
AddOccupationButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOccupationButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddOccupationButton).click(AddOccupationButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOccupationButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddOccupationButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddOccupationButton(String attributeName, String expectedValue){
if(AddOccupationButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOccupationButton(WebDriver driver, Properties properties){
if (getElement_AddOccupationButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "AddOccupationButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddOccupationButton(driver, properties)==null) return null;
}
AddOccupationButton.isDisplayed();
return AddOccupationButton;
}

public WebElement verifyEnabled_AddOccupationButton(Properties properties) throws Exception {
try{
AddOccupationButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddOccupationButton.isEnabled()) {
throw new Exception("AddOccupationButton is not Enabled");
}
return AddOccupationButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOccupationButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "AddOccupationButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddOccupationLabel(Properties properties){
AddOccupationLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOccupationLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddOccupationLabel).click(AddOccupationLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOccupationLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddOccupationLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_AddOccupationLabel(WebDriver driver, Properties properties){
if (getElement_AddOccupationLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "AddOccupationLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddOccupationLabel(driver, properties)==null) return null;
}
AddOccupationLabel.isDisplayed();
return AddOccupationLabel;
}

public WebElement verifyEnabled_AddOccupationLabel(Properties properties) throws Exception {
try{
AddOccupationLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddOccupationLabel.isEnabled()) {
throw new Exception("AddOccupationLabel is not Enabled");
}
return AddOccupationLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOccupationLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "AddOccupationLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddOccupationLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddOccupationLabel).perform();
AddOccupationLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_OccupationTextBox(String expectedValue, long millis) throws Exception {
OccupationTextBox.clear();
if(expectedValue.trim().length()>0){
OccupationTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OccupationTextBox(Properties properties){
OccupationTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OccupationTextBox(Properties properties){
OccupationTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_OccupationTextBox(WebDriver driver, Properties properties){
if (getElement_OccupationTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "OccupationTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OccupationTextBox(driver, properties)==null) return null;
}
OccupationTextBox.isDisplayed();
return OccupationTextBox;
}

public WebElement verifyEnabled_OccupationTextBox(Properties properties) throws Exception {
try{
OccupationTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OccupationTextBox.isEnabled()) {
throw new Exception("OccupationTextBox is not Enabled");
}
return OccupationTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OccupationTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "OccupationTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OccupationTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OccupationTextBox).perform();
OccupationTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OccupationLabel(Properties properties){
OccupationLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OccupationLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OccupationLabel).click(OccupationLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OccupationLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OccupationLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_OccupationLabel(WebDriver driver, Properties properties){
if (getElement_OccupationLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "OccupationLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OccupationLabel(driver, properties)==null) return null;
}
OccupationLabel.isDisplayed();
return OccupationLabel;
}

public WebElement verifyEnabled_OccupationLabel(Properties properties) throws Exception {
try{
OccupationLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OccupationLabel.isEnabled()) {
throw new Exception("OccupationLabel is not Enabled");
}
return OccupationLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OccupationLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "OccupationLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OccupationLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OccupationLabel).perform();
OccupationLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveFromOccuTextBox(String expectedValue, long millis) throws Exception {
EffectiveFromOccuTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveFromOccuTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveFromOccuTextBox(Properties properties){
EffectiveFromOccuTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveFromOccuTextBox(Properties properties){
EffectiveFromOccuTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_EffectiveFromOccuTextBox(WebDriver driver, Properties properties){
if (getElement_EffectiveFromOccuTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "EffectiveFromOccuTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EffectiveFromOccuTextBox(driver, properties)==null) return null;
}
EffectiveFromOccuTextBox.isDisplayed();
return EffectiveFromOccuTextBox;
}

public WebElement verifyEnabled_EffectiveFromOccuTextBox(Properties properties) throws Exception {
try{
EffectiveFromOccuTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EffectiveFromOccuTextBox.isEnabled()) {
throw new Exception("EffectiveFromOccuTextBox is not Enabled");
}
return EffectiveFromOccuTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EffectiveFromOccuTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "EffectiveFromOccuTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveFromOccuTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveFromOccuTextBox).perform();
EffectiveFromOccuTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyOccuButton(Properties properties){
ApplyOccuButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyOccuButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ApplyOccuButton).click(ApplyOccuButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyOccuButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplyOccuButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyOccuButton(String attributeName, String expectedValue){
if(ApplyOccuButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyOccuButton(WebDriver driver, Properties properties){
if (getElement_ApplyOccuButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "ApplyOccuButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ApplyOccuButton(driver, properties)==null) return null;
}
ApplyOccuButton.isDisplayed();
return ApplyOccuButton;
}

public WebElement verifyEnabled_ApplyOccuButton(Properties properties) throws Exception {
try{
ApplyOccuButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ApplyOccuButton.isEnabled()) {
throw new Exception("ApplyOccuButton is not Enabled");
}
return ApplyOccuButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApplyOccuButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "ApplyOccuButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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

public WebElement verifyPresent_SelectOccupationRadioButton(WebDriver driver, Properties properties){
if (getElement_SelectOccupationRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "SelectOccupationRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectOccupationRadioButton(driver, properties)==null) return null;
}
SelectOccupationRadioButton.isDisplayed();
return SelectOccupationRadioButton;
}

public WebElement verifyEnabled_SelectOccupationRadioButton(Properties properties) throws Exception {
try{
SelectOccupationRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectOccupationRadioButton.isEnabled()) {
throw new Exception("SelectOccupationRadioButton is not Enabled");
}
return SelectOccupationRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectOccupationRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "SelectOccupationRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectOccupationRadioButton(Properties properties){
if(!SelectOccupationRadioButton.isSelected()){
SelectOccupationRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectOccupationRadioButton(){
return SelectOccupationRadioButton.isSelected();
}

public void click_SaveButton(Properties properties){
SaveButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveButton).click(SaveButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveButton(String attributeName, String expectedValue){
if(SaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveButton(WebDriver driver, Properties properties){
if (getElement_SaveButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "SaveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveButton(driver, properties)==null) return null;
}
SaveButton.isDisplayed();
return SaveButton;
}

public WebElement verifyEnabled_SaveButton(Properties properties) throws Exception {
try{
SaveButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveButton.isEnabled()) {
throw new Exception("SaveButton is not Enabled");
}
return SaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_OccuEduSavedLabel(Properties properties){
OccuEduSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OccuEduSavedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OccuEduSavedLabel).click(OccuEduSavedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OccuEduSavedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OccuEduSavedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_OccuEduSavedLabel(WebDriver driver, Properties properties){
if (getElement_OccuEduSavedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_OccupationEdu.PAGE, "OccuEduSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OccuEduSavedLabel(driver, properties)==null) return null;
}
OccuEduSavedLabel.isDisplayed();
return OccuEduSavedLabel;
}

public WebElement verifyEnabled_OccuEduSavedLabel(Properties properties) throws Exception {
try{
OccuEduSavedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OccuEduSavedLabel.isEnabled()) {
throw new Exception("OccuEduSavedLabel is not Enabled");
}
return OccuEduSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OccuEduSavedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_OccupationEdu.PAGE, "OccuEduSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OccuEduSavedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OccuEduSavedLabel).perform();
OccuEduSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "IMM_OccupationEdu [OccupationEduLabel]";
if (verifyPresent_OccupationEduLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [AddEducationButton]";
if (verifyPresent_AddEducationButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [AddEducationInfoLabel]";
if (verifyPresent_AddEducationInfoLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [SchoolTextBox]";
if (verifyPresent_SchoolTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [SchoolLabel]";
if (verifyPresent_SchoolLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [SchoolYearButton]";
if (verifyPresent_SchoolYearButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [SchoolYearLabel]";
if (verifyPresent_SchoolYearLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [GradeButton]";
if (verifyPresent_GradeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [GradeLabel]";
if (verifyPresent_GradeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [ClassTextBox]";
if (verifyPresent_ClassTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [EffectiveFromEduTextBox]";
if (verifyPresent_EffectiveFromEduTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [ApplyEduButton]";
if (verifyPresent_ApplyEduButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [SelectEducationRadioButton]";
if (verifyPresent_SelectEducationRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [AddOccupationButton]";
if (verifyPresent_AddOccupationButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [AddOccupationLabel]";
if (verifyPresent_AddOccupationLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [OccupationTextBox]";
if (verifyPresent_OccupationTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [OccupationLabel]";
if (verifyPresent_OccupationLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [EffectiveFromOccuTextBox]";
if (verifyPresent_EffectiveFromOccuTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [ApplyOccuButton]";
if (verifyPresent_ApplyOccuButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [SelectOccupationRadioButton]";
if (verifyPresent_SelectOccupationRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_OccupationEdu [OccuEduSavedLabel]";
if (verifyPresent_OccuEduSavedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
