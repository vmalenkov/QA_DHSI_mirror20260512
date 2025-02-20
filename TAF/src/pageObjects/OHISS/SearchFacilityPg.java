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

public class SearchFacilityPg extends  pageObjects.BasePage {

public static final String PAGE = "OHISS.SearchFacilityPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_OHISS.json";

@SearchWith (inPage = SearchFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityTypeDropDown")
private WebElement FacilityTypeDropDown;

@SearchWith (inPage = SearchFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StatusDropDown")
private WebElement StatusDropDown;

@SearchWith (inPage = SearchFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityNumberTextBox")
private WebElement FacilityNumberTextBox;

@SearchWith (inPage = SearchFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityNameTextBox")
private WebElement FacilityNameTextBox;

@SearchWith (inPage = SearchFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IncludeNotSetupByThisPHUCheckBox")
private WebElement IncludeNotSetupByThisPHUCheckBox;

@SearchWith (inPage = SearchFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = SearchFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetButton")
private WebElement ResetButton;

@SearchWith (inPage = SearchFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityNameLink")
private WebElement FacilityNameLink;

@SearchWith (inPage = SearchFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityNumberLabel")
private WebElement FacilityNumberLabel;

@SearchWith (inPage = SearchFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NextButton")
private WebElement NextButton;

@SearchWith (inPage = SearchFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PrevButton")
private WebElement PrevButton;

@SearchWith (inPage = SearchFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClassListImportButton")
private WebElement ClassListImportButton;

@SearchWith (inPage = SearchFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewStudentButton")
private WebElement NewStudentButton;

@SearchWith (inPage = SearchFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NoResultsToDisplayLabel")
private WebElement NoResultsToDisplayLabel;

public boolean verifyAttribute_FacilityTypeDropDown(String attributeName, String expectedValue){
if(FacilityTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FacilityTypeDropDown(WebDriver driver, Properties properties){
if (getElement_FacilityTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchFacilityPg.PAGE, "FacilityTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FacilityTypeDropDown(driver, properties)==null) return null;
}
FacilityTypeDropDown.isDisplayed();
return FacilityTypeDropDown;
}

public WebElement verifyEnabled_FacilityTypeDropDown(Properties properties) throws Exception {
try{
FacilityTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FacilityTypeDropDown.isEnabled()) {
throw new Exception("FacilityTypeDropDown is not Enabled");
}
return FacilityTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FacilityTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchFacilityPg.PAGE, "FacilityTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_FacilityTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (FacilityTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_FacilityTypeDropDown(String inputdata, Properties properties){
new Select (FacilityTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_FacilityTypeDropDown(){
return new Select (FacilityTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_FacilityTypeDropDown(){
return new Select (FacilityTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_StatusDropDown(String attributeName, String expectedValue){
if(StatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StatusDropDown(WebDriver driver, Properties properties){
if (getElement_StatusDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchFacilityPg.PAGE, "StatusDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StatusDropDown(driver, properties)==null) return null;
}
StatusDropDown.isDisplayed();
return StatusDropDown;
}

public WebElement verifyEnabled_StatusDropDown(Properties properties) throws Exception {
try{
StatusDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StatusDropDown.isEnabled()) {
throw new Exception("StatusDropDown is not Enabled");
}
return StatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StatusDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchFacilityPg.PAGE, "StatusDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_StatusDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (StatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_StatusDropDown(String inputdata, Properties properties){
new Select (StatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_StatusDropDown(){
return new Select (StatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_StatusDropDown(){
return new Select (StatusDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_FacilityNumberTextBox(String expectedValue, long millis) throws Exception {
FacilityNumberTextBox.clear();
if(expectedValue.trim().length()>0){
FacilityNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_FacilityNumberTextBox(Properties properties){
FacilityNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityNumberTextBox(Properties properties){
FacilityNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FacilityNumberTextBox(){
return FacilityNumberTextBox.getAttribute("value");
}

public void assertText_FacilityNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, FacilityNumberTextBox.getText());
}

public boolean verifyText_FacilityNumberTextBox(String expectedValue){
if(FacilityNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FacilityNumberTextBox(String attributeName, String expectedValue){
if(FacilityNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FacilityNumberTextBox(WebDriver driver, Properties properties){
if (getElement_FacilityNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchFacilityPg.PAGE, "FacilityNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FacilityNumberTextBox(driver, properties)==null) return null;
}
FacilityNumberTextBox.isDisplayed();
return FacilityNumberTextBox;
}

public WebElement verifyEnabled_FacilityNumberTextBox(Properties properties) throws Exception {
try{
FacilityNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FacilityNumberTextBox.isEnabled()) {
throw new Exception("FacilityNumberTextBox is not Enabled");
}
return FacilityNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FacilityNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchFacilityPg.PAGE, "FacilityNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FacilityNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityNumberTextBox).perform();
FacilityNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_FacilityNameTextBox(String expectedValue, long millis) throws Exception {
FacilityNameTextBox.clear();
if(expectedValue.trim().length()>0){
FacilityNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_FacilityNameTextBox(Properties properties){
FacilityNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityNameTextBox(Properties properties){
FacilityNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FacilityNameTextBox(){
return FacilityNameTextBox.getAttribute("value");
}

public void assertText_FacilityNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, FacilityNameTextBox.getText());
}

public boolean verifyText_FacilityNameTextBox(String expectedValue){
if(FacilityNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FacilityNameTextBox(String attributeName, String expectedValue){
if(FacilityNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FacilityNameTextBox(WebDriver driver, Properties properties){
if (getElement_FacilityNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchFacilityPg.PAGE, "FacilityNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FacilityNameTextBox(driver, properties)==null) return null;
}
FacilityNameTextBox.isDisplayed();
return FacilityNameTextBox;
}

public WebElement verifyEnabled_FacilityNameTextBox(Properties properties) throws Exception {
try{
FacilityNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FacilityNameTextBox.isEnabled()) {
throw new Exception("FacilityNameTextBox is not Enabled");
}
return FacilityNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FacilityNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchFacilityPg.PAGE, "FacilityNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FacilityNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityNameTextBox).perform();
FacilityNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_IncludeNotSetupByThisPHUCheckBox(String attributeName, String expectedValue){
if(IncludeNotSetupByThisPHUCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IncludeNotSetupByThisPHUCheckBox(WebDriver driver, Properties properties){
if (getElement_IncludeNotSetupByThisPHUCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchFacilityPg.PAGE, "IncludeNotSetupByThisPHUCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_IncludeNotSetupByThisPHUCheckBox(driver, properties)==null) return null;
}
IncludeNotSetupByThisPHUCheckBox.isDisplayed();
return IncludeNotSetupByThisPHUCheckBox;
}

public WebElement verifyEnabled_IncludeNotSetupByThisPHUCheckBox(Properties properties) throws Exception {
try{
IncludeNotSetupByThisPHUCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!IncludeNotSetupByThisPHUCheckBox.isEnabled()) {
throw new Exception("IncludeNotSetupByThisPHUCheckBox is not Enabled");
}
return IncludeNotSetupByThisPHUCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IncludeNotSetupByThisPHUCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchFacilityPg.PAGE, "IncludeNotSetupByThisPHUCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_IncludeNotSetupByThisPHUCheckBox(Properties properties){
if(!IncludeNotSetupByThisPHUCheckBox.isSelected()){
IncludeNotSetupByThisPHUCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_IncludeNotSetupByThisPHUCheckBox(Properties properties){
if(IncludeNotSetupByThisPHUCheckBox.isSelected()){
IncludeNotSetupByThisPHUCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_IncludeNotSetupByThisPHUCheckBox(){
return IncludeNotSetupByThisPHUCheckBox.isSelected();
}

public void click_SearchButton(Properties properties){
SearchButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchButton).click(SearchButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchButton(String attributeName, String expectedValue){
if(SearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchButton(WebDriver driver, Properties properties){
if (getElement_SearchButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchFacilityPg.PAGE, "SearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchButton(driver, properties)==null) return null;
}
SearchButton.isDisplayed();
return SearchButton;
}

public WebElement verifyEnabled_SearchButton(Properties properties) throws Exception {
try{
SearchButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchButton.isEnabled()) {
throw new Exception("SearchButton is not Enabled");
}
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchFacilityPg.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ResetButton(Properties properties){
ResetButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ResetButton).click(ResetButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetButton(String attributeName, String expectedValue){
if(ResetButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetButton(WebDriver driver, Properties properties){
if (getElement_ResetButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchFacilityPg.PAGE, "ResetButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ResetButton(driver, properties)==null) return null;
}
ResetButton.isDisplayed();
return ResetButton;
}

public WebElement verifyEnabled_ResetButton(Properties properties) throws Exception {
try{
ResetButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ResetButton.isEnabled()) {
throw new Exception("ResetButton is not Enabled");
}
return ResetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchFacilityPg.PAGE, "ResetButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FacilityNameLink(Properties properties){
FacilityNameLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityNameLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityNameLink).click(FacilityNameLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityNameLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FacilityNameLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FacilityNameLink(){
return FacilityNameLink.getText();
}

public void assertText_FacilityNameLink(String expectedValue){
Assert.assertEquals(expectedValue, FacilityNameLink.getText());
}

public boolean verifyText_FacilityNameLink(String expectedValue){
if(FacilityNameLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FacilityNameLink(String attributeName, String expectedValue){
if(FacilityNameLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FacilityNameLink(WebDriver driver, Properties properties){
if (getElement_FacilityNameLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchFacilityPg.PAGE, "FacilityNameLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FacilityNameLink(driver, properties)==null) return null;
}
FacilityNameLink.isDisplayed();
return FacilityNameLink;
}

public WebElement verifyEnabled_FacilityNameLink(Properties properties) throws Exception {
try{
FacilityNameLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FacilityNameLink.isEnabled()) {
throw new Exception("FacilityNameLink is not Enabled");
}
return FacilityNameLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FacilityNameLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchFacilityPg.PAGE, "FacilityNameLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FacilityNameLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityNameLink).perform();
FacilityNameLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityNumberLabel(Properties properties){
FacilityNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityNumberLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityNumberLabel).click(FacilityNumberLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityNumberLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FacilityNumberLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FacilityNumberLabel(){
return FacilityNumberLabel.getText();
}

public void assertText_FacilityNumberLabel(String expectedValue){
Assert.assertEquals(expectedValue, FacilityNumberLabel.getText());
}

public boolean verifyText_FacilityNumberLabel(String expectedValue){
if(FacilityNumberLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FacilityNumberLabel(String attributeName, String expectedValue){
if(FacilityNumberLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FacilityNumberLabel(WebDriver driver, Properties properties){
if (getElement_FacilityNumberLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchFacilityPg.PAGE, "FacilityNumberLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FacilityNumberLabel(driver, properties)==null) return null;
}
FacilityNumberLabel.isDisplayed();
return FacilityNumberLabel;
}

public WebElement verifyEnabled_FacilityNumberLabel(Properties properties) throws Exception {
try{
FacilityNumberLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FacilityNumberLabel.isEnabled()) {
throw new Exception("FacilityNumberLabel is not Enabled");
}
return FacilityNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FacilityNumberLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchFacilityPg.PAGE, "FacilityNumberLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FacilityNumberLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityNumberLabel).perform();
FacilityNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton(Properties properties){
NextButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NextButton).click(NextButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NextButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NextButton(String attributeName, String expectedValue){
if(NextButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NextButton(WebDriver driver, Properties properties){
if (getElement_NextButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchFacilityPg.PAGE, "NextButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NextButton(driver, properties)==null) return null;
}
NextButton.isDisplayed();
return NextButton;
}

public WebElement verifyEnabled_NextButton(Properties properties) throws Exception {
try{
NextButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NextButton.isEnabled()) {
throw new Exception("NextButton is not Enabled");
}
return NextButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NextButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchFacilityPg.PAGE, "NextButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PrevButton(Properties properties){
PrevButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrevButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PrevButton).click(PrevButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrevButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrevButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrevButton(String attributeName, String expectedValue){
if(PrevButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrevButton(WebDriver driver, Properties properties){
if (getElement_PrevButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchFacilityPg.PAGE, "PrevButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PrevButton(driver, properties)==null) return null;
}
PrevButton.isDisplayed();
return PrevButton;
}

public WebElement verifyEnabled_PrevButton(Properties properties) throws Exception {
try{
PrevButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PrevButton.isEnabled()) {
throw new Exception("PrevButton is not Enabled");
}
return PrevButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrevButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchFacilityPg.PAGE, "PrevButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClassListImportButton(Properties properties){
ClassListImportButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClassListImportButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClassListImportButton).click(ClassListImportButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClassListImportButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClassListImportButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClassListImportButton(String attributeName, String expectedValue){
if(ClassListImportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClassListImportButton(WebDriver driver, Properties properties){
if (getElement_ClassListImportButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchFacilityPg.PAGE, "ClassListImportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClassListImportButton(driver, properties)==null) return null;
}
ClassListImportButton.isDisplayed();
return ClassListImportButton;
}

public WebElement verifyEnabled_ClassListImportButton(Properties properties) throws Exception {
try{
ClassListImportButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClassListImportButton.isEnabled()) {
throw new Exception("ClassListImportButton is not Enabled");
}
return ClassListImportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClassListImportButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchFacilityPg.PAGE, "ClassListImportButton");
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
ObjectRepository.updateRepository(SearchFacilityPg.PAGE, "NewStudentButton");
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
return waitForObject(driver, properties, SearchFacilityPg.PAGE, "NewStudentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NoResultsToDisplayLabel(Properties properties){
NoResultsToDisplayLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoResultsToDisplayLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NoResultsToDisplayLabel).click(NoResultsToDisplayLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoResultsToDisplayLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NoResultsToDisplayLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NoResultsToDisplayLabel(){
return NoResultsToDisplayLabel.getText();
}

public void assertText_NoResultsToDisplayLabel(String expectedValue){
Assert.assertEquals(expectedValue, NoResultsToDisplayLabel.getText());
}

public boolean verifyText_NoResultsToDisplayLabel(String expectedValue){
if(NoResultsToDisplayLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NoResultsToDisplayLabel(String attributeName, String expectedValue){
if(NoResultsToDisplayLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NoResultsToDisplayLabel(WebDriver driver, Properties properties){
if (getElement_NoResultsToDisplayLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchFacilityPg.PAGE, "NoResultsToDisplayLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NoResultsToDisplayLabel(driver, properties)==null) return null;
}
NoResultsToDisplayLabel.isDisplayed();
return NoResultsToDisplayLabel;
}

public WebElement verifyEnabled_NoResultsToDisplayLabel(Properties properties) throws Exception {
try{
NoResultsToDisplayLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NoResultsToDisplayLabel.isEnabled()) {
throw new Exception("NoResultsToDisplayLabel is not Enabled");
}
return NoResultsToDisplayLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NoResultsToDisplayLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchFacilityPg.PAGE, "NoResultsToDisplayLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NoResultsToDisplayLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NoResultsToDisplayLabel).perform();
NoResultsToDisplayLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "SearchFacilityPg [FacilityTypeDropDown]";
if (verifyPresent_FacilityTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchFacilityPg [StatusDropDown]";
if (verifyPresent_StatusDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchFacilityPg [FacilityNumberTextBox]";
if (verifyPresent_FacilityNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchFacilityPg [FacilityNameTextBox]";
if (verifyPresent_FacilityNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchFacilityPg [IncludeNotSetupByThisPHUCheckBox]";
if (verifyPresent_IncludeNotSetupByThisPHUCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchFacilityPg [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchFacilityPg [ResetButton]";
if (verifyPresent_ResetButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
