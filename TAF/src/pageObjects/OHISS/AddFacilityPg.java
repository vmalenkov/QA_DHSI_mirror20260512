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

public class AddFacilityPg extends  pageObjects.BasePage {

public static final String PAGE = "OHISS.AddFacilityPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_OHISS.json";

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityNumberTextBox")
private WebElement FacilityNumberTextBox;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityTypeDropDown")
private WebElement FacilityTypeDropDown;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityNameTextBox")
private WebElement FacilityNameTextBox;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityBoardDropDown")
private WebElement FacilityBoardDropDown;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SalutationDropDown")
private WebElement SalutationDropDown;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstNameTextBox")
private WebElement FirstNameTextBox;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastNameTextBox")
private WebElement LastNameTextBox;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EmailTextBox")
private WebElement EmailTextBox;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UnitTextBox")
private WebElement UnitTextBox;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RuralRouteTextBox")
private WebElement RuralRouteTextBox;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetNumberTextBox")
private WebElement StreetNumberTextBox;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetNameTextBox")
private WebElement StreetNameTextBox;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetTypeDropDown")
private WebElement StreetTypeDropDown;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetDirectionDropDown")
private WebElement StreetDirectionDropDown;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProvinceDropDown")
private WebElement ProvinceDropDown;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddressLine2TextBox")
private WebElement AddressLine2TextBox;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CityTextBox")
private WebElement CityTextBox;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PostalCodeTextBox")
private WebElement PostalCodeTextBox;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PoboxTextBox")
private WebElement PoboxTextBox;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StationInformationTextBox")
private WebElement StationInformationTextBox;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PhoneTextBox")
private WebElement PhoneTextBox;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ExtTextBox")
private WebElement ExtTextBox;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FaxTextBox")
private WebElement FaxTextBox;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddressMemoTextBox")
private WebElement AddressMemoTextBox;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddButton")
private WebElement AddButton;

@SearchWith (inPage = AddFacilityPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ValidationErrorWebElement")
private WebElement ValidationErrorWebElement;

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
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "FacilityNumberTextBox");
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
return waitForObject(driver, properties, AddFacilityPg.PAGE, "FacilityNumberTextBox");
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
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "FacilityTypeDropDown");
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
return waitForObject(driver, properties, AddFacilityPg.PAGE, "FacilityTypeDropDown");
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
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "FacilityNameTextBox");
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
return waitForObject(driver, properties, AddFacilityPg.PAGE, "FacilityNameTextBox");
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

public boolean verifyAttribute_FacilityBoardDropDown(String attributeName, String expectedValue){
if(FacilityBoardDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FacilityBoardDropDown(WebDriver driver, Properties properties){
if (getElement_FacilityBoardDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "FacilityBoardDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FacilityBoardDropDown(driver, properties)==null) return null;
}
FacilityBoardDropDown.isDisplayed();
return FacilityBoardDropDown;
}

public WebElement verifyEnabled_FacilityBoardDropDown(Properties properties) throws Exception {
try{
FacilityBoardDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FacilityBoardDropDown.isEnabled()) {
throw new Exception("FacilityBoardDropDown is not Enabled");
}
return FacilityBoardDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FacilityBoardDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "FacilityBoardDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_FacilityBoardDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (FacilityBoardDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_FacilityBoardDropDown(String inputdata, Properties properties){
new Select (FacilityBoardDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_FacilityBoardDropDown(){
return new Select (FacilityBoardDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_FacilityBoardDropDown(){
return new Select (FacilityBoardDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_SalutationDropDown(String attributeName, String expectedValue){
if(SalutationDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SalutationDropDown(WebDriver driver, Properties properties){
if (getElement_SalutationDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "SalutationDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SalutationDropDown(driver, properties)==null) return null;
}
SalutationDropDown.isDisplayed();
return SalutationDropDown;
}

public WebElement verifyEnabled_SalutationDropDown(Properties properties) throws Exception {
try{
SalutationDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SalutationDropDown.isEnabled()) {
throw new Exception("SalutationDropDown is not Enabled");
}
return SalutationDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SalutationDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "SalutationDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SalutationDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (SalutationDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_SalutationDropDown(String inputdata, Properties properties){
new Select (SalutationDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SalutationDropDown(){
return new Select (SalutationDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SalutationDropDown(){
return new Select (SalutationDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_FirstNameTextBox(String expectedValue, long millis) throws Exception {
FirstNameTextBox.clear();
if(expectedValue.trim().length()>0){
FirstNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_FirstNameTextBox(Properties properties){
FirstNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameTextBox(Properties properties){
FirstNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_FirstNameTextBox(WebDriver driver, Properties properties){
if (getElement_FirstNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "FirstNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FirstNameTextBox(driver, properties)==null) return null;
}
FirstNameTextBox.isDisplayed();
return FirstNameTextBox;
}

public WebElement verifyEnabled_FirstNameTextBox(Properties properties) throws Exception {
try{
FirstNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FirstNameTextBox.isEnabled()) {
throw new Exception("FirstNameTextBox is not Enabled");
}
return FirstNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "FirstNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameTextBox).perform();
FirstNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_LastNameTextBox(String expectedValue, long millis) throws Exception {
LastNameTextBox.clear();
if(expectedValue.trim().length()>0){
LastNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LastNameTextBox(Properties properties){
LastNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastNameTextBox(Properties properties){
LastNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_LastNameTextBox(WebDriver driver, Properties properties){
if (getElement_LastNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "LastNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LastNameTextBox(driver, properties)==null) return null;
}
LastNameTextBox.isDisplayed();
return LastNameTextBox;
}

public WebElement verifyEnabled_LastNameTextBox(Properties properties) throws Exception {
try{
LastNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LastNameTextBox.isEnabled()) {
throw new Exception("LastNameTextBox is not Enabled");
}
return LastNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "LastNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastNameTextBox).perform();
LastNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_EmailTextBox(String expectedValue, long millis) throws Exception {
EmailTextBox.clear();
if(expectedValue.trim().length()>0){
EmailTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EmailTextBox(Properties properties){
EmailTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EmailTextBox(Properties properties){
EmailTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EmailTextBox(){
return EmailTextBox.getAttribute("value");
}

public void assertText_EmailTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EmailTextBox.getText());
}

public boolean verifyText_EmailTextBox(String expectedValue){
if(EmailTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EmailTextBox(String attributeName, String expectedValue){
if(EmailTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EmailTextBox(WebDriver driver, Properties properties){
if (getElement_EmailTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "EmailTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EmailTextBox(driver, properties)==null) return null;
}
EmailTextBox.isDisplayed();
return EmailTextBox;
}

public WebElement verifyEnabled_EmailTextBox(Properties properties) throws Exception {
try{
EmailTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EmailTextBox.isEnabled()) {
throw new Exception("EmailTextBox is not Enabled");
}
return EmailTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EmailTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "EmailTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EmailTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EmailTextBox).perform();
EmailTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_UnitTextBox(String expectedValue, long millis) throws Exception {
UnitTextBox.clear();
if(expectedValue.trim().length()>0){
UnitTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_UnitTextBox(Properties properties){
UnitTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UnitTextBox(Properties properties){
UnitTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_UnitTextBox(){
return UnitTextBox.getAttribute("value");
}

public void assertText_UnitTextBox(String expectedValue){
Assert.assertEquals(expectedValue, UnitTextBox.getText());
}

public boolean verifyText_UnitTextBox(String expectedValue){
if(UnitTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UnitTextBox(String attributeName, String expectedValue){
if(UnitTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UnitTextBox(WebDriver driver, Properties properties){
if (getElement_UnitTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "UnitTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UnitTextBox(driver, properties)==null) return null;
}
UnitTextBox.isDisplayed();
return UnitTextBox;
}

public WebElement verifyEnabled_UnitTextBox(Properties properties) throws Exception {
try{
UnitTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UnitTextBox.isEnabled()) {
throw new Exception("UnitTextBox is not Enabled");
}
return UnitTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UnitTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "UnitTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UnitTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UnitTextBox).perform();
UnitTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RuralRouteTextBox(String expectedValue, long millis) throws Exception {
RuralRouteTextBox.clear();
if(expectedValue.trim().length()>0){
RuralRouteTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RuralRouteTextBox(Properties properties){
RuralRouteTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RuralRouteTextBox(Properties properties){
RuralRouteTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RuralRouteTextBox(){
return RuralRouteTextBox.getAttribute("value");
}

public void assertText_RuralRouteTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RuralRouteTextBox.getText());
}

public boolean verifyText_RuralRouteTextBox(String expectedValue){
if(RuralRouteTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RuralRouteTextBox(String attributeName, String expectedValue){
if(RuralRouteTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RuralRouteTextBox(WebDriver driver, Properties properties){
if (getElement_RuralRouteTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "RuralRouteTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RuralRouteTextBox(driver, properties)==null) return null;
}
RuralRouteTextBox.isDisplayed();
return RuralRouteTextBox;
}

public WebElement verifyEnabled_RuralRouteTextBox(Properties properties) throws Exception {
try{
RuralRouteTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RuralRouteTextBox.isEnabled()) {
throw new Exception("RuralRouteTextBox is not Enabled");
}
return RuralRouteTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RuralRouteTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "RuralRouteTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RuralRouteTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RuralRouteTextBox).perform();
RuralRouteTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_StreetNumberTextBox(String expectedValue, long millis) throws Exception {
StreetNumberTextBox.clear();
if(expectedValue.trim().length()>0){
StreetNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetNumberTextBox(Properties properties){
StreetNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetNumberTextBox(Properties properties){
StreetNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StreetNumberTextBox(){
return StreetNumberTextBox.getAttribute("value");
}

public void assertText_StreetNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, StreetNumberTextBox.getText());
}

public boolean verifyText_StreetNumberTextBox(String expectedValue){
if(StreetNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StreetNumberTextBox(String attributeName, String expectedValue){
if(StreetNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetNumberTextBox(WebDriver driver, Properties properties){
if (getElement_StreetNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "StreetNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetNumberTextBox(driver, properties)==null) return null;
}
StreetNumberTextBox.isDisplayed();
return StreetNumberTextBox;
}

public WebElement verifyEnabled_StreetNumberTextBox(Properties properties) throws Exception {
try{
StreetNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetNumberTextBox.isEnabled()) {
throw new Exception("StreetNumberTextBox is not Enabled");
}
return StreetNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "StreetNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StreetNumberTextBox).perform();
StreetNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_StreetNameTextBox(String expectedValue, long millis) throws Exception {
StreetNameTextBox.clear();
if(expectedValue.trim().length()>0){
StreetNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetNameTextBox(Properties properties){
StreetNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetNameTextBox(Properties properties){
StreetNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StreetNameTextBox(){
return StreetNameTextBox.getAttribute("value");
}

public void assertText_StreetNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, StreetNameTextBox.getText());
}

public boolean verifyText_StreetNameTextBox(String expectedValue){
if(StreetNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StreetNameTextBox(String attributeName, String expectedValue){
if(StreetNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetNameTextBox(WebDriver driver, Properties properties){
if (getElement_StreetNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "StreetNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetNameTextBox(driver, properties)==null) return null;
}
StreetNameTextBox.isDisplayed();
return StreetNameTextBox;
}

public WebElement verifyEnabled_StreetNameTextBox(Properties properties) throws Exception {
try{
StreetNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetNameTextBox.isEnabled()) {
throw new Exception("StreetNameTextBox is not Enabled");
}
return StreetNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "StreetNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StreetNameTextBox).perform();
StreetNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_StreetTypeDropDown(String attributeName, String expectedValue){
if(StreetTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetTypeDropDown(WebDriver driver, Properties properties){
if (getElement_StreetTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "StreetTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetTypeDropDown(driver, properties)==null) return null;
}
StreetTypeDropDown.isDisplayed();
return StreetTypeDropDown;
}

public WebElement verifyEnabled_StreetTypeDropDown(Properties properties) throws Exception {
try{
StreetTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetTypeDropDown.isEnabled()) {
throw new Exception("StreetTypeDropDown is not Enabled");
}
return StreetTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "StreetTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_StreetTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (StreetTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_StreetTypeDropDown(String inputdata, Properties properties){
new Select (StreetTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_StreetTypeDropDown(){
return new Select (StreetTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_StreetTypeDropDown(){
return new Select (StreetTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_StreetDirectionDropDown(String attributeName, String expectedValue){
if(StreetDirectionDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetDirectionDropDown(WebDriver driver, Properties properties){
if (getElement_StreetDirectionDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "StreetDirectionDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetDirectionDropDown(driver, properties)==null) return null;
}
StreetDirectionDropDown.isDisplayed();
return StreetDirectionDropDown;
}

public WebElement verifyEnabled_StreetDirectionDropDown(Properties properties) throws Exception {
try{
StreetDirectionDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetDirectionDropDown.isEnabled()) {
throw new Exception("StreetDirectionDropDown is not Enabled");
}
return StreetDirectionDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetDirectionDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "StreetDirectionDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_StreetDirectionDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (StreetDirectionDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_StreetDirectionDropDown(String inputdata, Properties properties){
new Select (StreetDirectionDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_StreetDirectionDropDown(){
return new Select (StreetDirectionDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_StreetDirectionDropDown(){
return new Select (StreetDirectionDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_ProvinceDropDown(String attributeName, String expectedValue){
if(ProvinceDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProvinceDropDown(WebDriver driver, Properties properties){
if (getElement_ProvinceDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "ProvinceDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProvinceDropDown(driver, properties)==null) return null;
}
ProvinceDropDown.isDisplayed();
return ProvinceDropDown;
}

public WebElement verifyEnabled_ProvinceDropDown(Properties properties) throws Exception {
try{
ProvinceDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProvinceDropDown.isEnabled()) {
throw new Exception("ProvinceDropDown is not Enabled");
}
return ProvinceDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProvinceDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "ProvinceDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ProvinceDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ProvinceDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ProvinceDropDown(String inputdata, Properties properties){
new Select (ProvinceDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ProvinceDropDown(){
return new Select (ProvinceDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ProvinceDropDown(){
return new Select (ProvinceDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_AddressLine2TextBox(String expectedValue, long millis) throws Exception {
AddressLine2TextBox.clear();
if(expectedValue.trim().length()>0){
AddressLine2TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddressLine2TextBox(Properties properties){
AddressLine2TextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressLine2TextBox(Properties properties){
AddressLine2TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddressLine2TextBox(){
return AddressLine2TextBox.getAttribute("value");
}

public void assertText_AddressLine2TextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddressLine2TextBox.getText());
}

public boolean verifyText_AddressLine2TextBox(String expectedValue){
if(AddressLine2TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddressLine2TextBox(String attributeName, String expectedValue){
if(AddressLine2TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressLine2TextBox(WebDriver driver, Properties properties){
if (getElement_AddressLine2TextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "AddressLine2TextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddressLine2TextBox(driver, properties)==null) return null;
}
AddressLine2TextBox.isDisplayed();
return AddressLine2TextBox;
}

public WebElement verifyEnabled_AddressLine2TextBox(Properties properties) throws Exception {
try{
AddressLine2TextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddressLine2TextBox.isEnabled()) {
throw new Exception("AddressLine2TextBox is not Enabled");
}
return AddressLine2TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressLine2TextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "AddressLine2TextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddressLine2TextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddressLine2TextBox).perform();
AddressLine2TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CityTextBox(String expectedValue, long millis) throws Exception {
CityTextBox.clear();
if(expectedValue.trim().length()>0){
CityTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CityTextBox(Properties properties){
CityTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CityTextBox(Properties properties){
CityTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CityTextBox(){
return CityTextBox.getAttribute("value");
}

public void assertText_CityTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CityTextBox.getText());
}

public boolean verifyText_CityTextBox(String expectedValue){
if(CityTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CityTextBox(String attributeName, String expectedValue){
if(CityTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CityTextBox(WebDriver driver, Properties properties){
if (getElement_CityTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "CityTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CityTextBox(driver, properties)==null) return null;
}
CityTextBox.isDisplayed();
return CityTextBox;
}

public WebElement verifyEnabled_CityTextBox(Properties properties) throws Exception {
try{
CityTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CityTextBox.isEnabled()) {
throw new Exception("CityTextBox is not Enabled");
}
return CityTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CityTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "CityTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CityTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CityTextBox).perform();
CityTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PostalCodeTextBox(String expectedValue, long millis) throws Exception {
PostalCodeTextBox.clear();
if(expectedValue.trim().length()>0){
PostalCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PostalCodeTextBox(Properties properties){
PostalCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PostalCodeTextBox(Properties properties){
PostalCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PostalCodeTextBox(){
return PostalCodeTextBox.getAttribute("value");
}

public void assertText_PostalCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PostalCodeTextBox.getText());
}

public boolean verifyText_PostalCodeTextBox(String expectedValue){
if(PostalCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PostalCodeTextBox(String attributeName, String expectedValue){
if(PostalCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PostalCodeTextBox(WebDriver driver, Properties properties){
if (getElement_PostalCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "PostalCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PostalCodeTextBox(driver, properties)==null) return null;
}
PostalCodeTextBox.isDisplayed();
return PostalCodeTextBox;
}

public WebElement verifyEnabled_PostalCodeTextBox(Properties properties) throws Exception {
try{
PostalCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PostalCodeTextBox.isEnabled()) {
throw new Exception("PostalCodeTextBox is not Enabled");
}
return PostalCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PostalCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "PostalCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PostalCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PostalCodeTextBox).perform();
PostalCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PoboxTextBox(String expectedValue, long millis) throws Exception {
PoboxTextBox.clear();
if(expectedValue.trim().length()>0){
PoboxTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PoboxTextBox(Properties properties){
PoboxTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PoboxTextBox(Properties properties){
PoboxTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PoboxTextBox(){
return PoboxTextBox.getAttribute("value");
}

public void assertText_PoboxTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PoboxTextBox.getText());
}

public boolean verifyText_PoboxTextBox(String expectedValue){
if(PoboxTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PoboxTextBox(String attributeName, String expectedValue){
if(PoboxTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PoboxTextBox(WebDriver driver, Properties properties){
if (getElement_PoboxTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "PoboxTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PoboxTextBox(driver, properties)==null) return null;
}
PoboxTextBox.isDisplayed();
return PoboxTextBox;
}

public WebElement verifyEnabled_PoboxTextBox(Properties properties) throws Exception {
try{
PoboxTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PoboxTextBox.isEnabled()) {
throw new Exception("PoboxTextBox is not Enabled");
}
return PoboxTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PoboxTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "PoboxTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PoboxTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PoboxTextBox).perform();
PoboxTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_StationInformationTextBox(String expectedValue, long millis) throws Exception {
StationInformationTextBox.clear();
if(expectedValue.trim().length()>0){
StationInformationTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StationInformationTextBox(Properties properties){
StationInformationTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StationInformationTextBox(Properties properties){
StationInformationTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StationInformationTextBox(){
return StationInformationTextBox.getAttribute("value");
}

public void assertText_StationInformationTextBox(String expectedValue){
Assert.assertEquals(expectedValue, StationInformationTextBox.getText());
}

public boolean verifyText_StationInformationTextBox(String expectedValue){
if(StationInformationTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StationInformationTextBox(String attributeName, String expectedValue){
if(StationInformationTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StationInformationTextBox(WebDriver driver, Properties properties){
if (getElement_StationInformationTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "StationInformationTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StationInformationTextBox(driver, properties)==null) return null;
}
StationInformationTextBox.isDisplayed();
return StationInformationTextBox;
}

public WebElement verifyEnabled_StationInformationTextBox(Properties properties) throws Exception {
try{
StationInformationTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StationInformationTextBox.isEnabled()) {
throw new Exception("StationInformationTextBox is not Enabled");
}
return StationInformationTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StationInformationTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "StationInformationTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StationInformationTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StationInformationTextBox).perform();
StationInformationTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PhoneTextBox(String expectedValue, long millis) throws Exception {
PhoneTextBox.clear();
if(expectedValue.trim().length()>0){
PhoneTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PhoneTextBox(Properties properties){
PhoneTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PhoneTextBox(Properties properties){
PhoneTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PhoneTextBox(){
return PhoneTextBox.getAttribute("value");
}

public void assertText_PhoneTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PhoneTextBox.getText());
}

public boolean verifyText_PhoneTextBox(String expectedValue){
if(PhoneTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PhoneTextBox(String attributeName, String expectedValue){
if(PhoneTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PhoneTextBox(WebDriver driver, Properties properties){
if (getElement_PhoneTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "PhoneTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PhoneTextBox(driver, properties)==null) return null;
}
PhoneTextBox.isDisplayed();
return PhoneTextBox;
}

public WebElement verifyEnabled_PhoneTextBox(Properties properties) throws Exception {
try{
PhoneTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PhoneTextBox.isEnabled()) {
throw new Exception("PhoneTextBox is not Enabled");
}
return PhoneTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PhoneTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "PhoneTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PhoneTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PhoneTextBox).perform();
PhoneTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ExtTextBox(String expectedValue, long millis) throws Exception {
ExtTextBox.clear();
if(expectedValue.trim().length()>0){
ExtTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ExtTextBox(Properties properties){
ExtTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExtTextBox(Properties properties){
ExtTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ExtTextBox(){
return ExtTextBox.getAttribute("value");
}

public void assertText_ExtTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ExtTextBox.getText());
}

public boolean verifyText_ExtTextBox(String expectedValue){
if(ExtTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ExtTextBox(String attributeName, String expectedValue){
if(ExtTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExtTextBox(WebDriver driver, Properties properties){
if (getElement_ExtTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "ExtTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ExtTextBox(driver, properties)==null) return null;
}
ExtTextBox.isDisplayed();
return ExtTextBox;
}

public WebElement verifyEnabled_ExtTextBox(Properties properties) throws Exception {
try{
ExtTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ExtTextBox.isEnabled()) {
throw new Exception("ExtTextBox is not Enabled");
}
return ExtTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExtTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "ExtTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ExtTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExtTextBox).perform();
ExtTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_FaxTextBox(String expectedValue, long millis) throws Exception {
FaxTextBox.clear();
if(expectedValue.trim().length()>0){
FaxTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_FaxTextBox(Properties properties){
FaxTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FaxTextBox(Properties properties){
FaxTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FaxTextBox(){
return FaxTextBox.getAttribute("value");
}

public void assertText_FaxTextBox(String expectedValue){
Assert.assertEquals(expectedValue, FaxTextBox.getText());
}

public boolean verifyText_FaxTextBox(String expectedValue){
if(FaxTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FaxTextBox(String attributeName, String expectedValue){
if(FaxTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FaxTextBox(WebDriver driver, Properties properties){
if (getElement_FaxTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "FaxTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FaxTextBox(driver, properties)==null) return null;
}
FaxTextBox.isDisplayed();
return FaxTextBox;
}

public WebElement verifyEnabled_FaxTextBox(Properties properties) throws Exception {
try{
FaxTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FaxTextBox.isEnabled()) {
throw new Exception("FaxTextBox is not Enabled");
}
return FaxTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FaxTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "FaxTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FaxTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FaxTextBox).perform();
FaxTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AddressMemoTextBox(String expectedValue, long millis) throws Exception {
AddressMemoTextBox.clear();
if(expectedValue.trim().length()>0){
AddressMemoTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddressMemoTextBox(Properties properties){
AddressMemoTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressMemoTextBox(Properties properties){
AddressMemoTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddressMemoTextBox(){
return AddressMemoTextBox.getAttribute("value");
}

public void assertText_AddressMemoTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddressMemoTextBox.getText());
}

public boolean verifyText_AddressMemoTextBox(String expectedValue){
if(AddressMemoTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddressMemoTextBox(String attributeName, String expectedValue){
if(AddressMemoTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressMemoTextBox(WebDriver driver, Properties properties){
if (getElement_AddressMemoTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "AddressMemoTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddressMemoTextBox(driver, properties)==null) return null;
}
AddressMemoTextBox.isDisplayed();
return AddressMemoTextBox;
}

public WebElement verifyEnabled_AddressMemoTextBox(Properties properties) throws Exception {
try{
AddressMemoTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddressMemoTextBox.isEnabled()) {
throw new Exception("AddressMemoTextBox is not Enabled");
}
return AddressMemoTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressMemoTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "AddressMemoTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddressMemoTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddressMemoTextBox).perform();
AddressMemoTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddButton(Properties properties){
AddButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddButton).click(AddButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddButton(String attributeName, String expectedValue){
if(AddButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddButton(WebDriver driver, Properties properties){
if (getElement_AddButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "AddButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddButton(driver, properties)==null) return null;
}
AddButton.isDisplayed();
return AddButton;
}

public WebElement verifyEnabled_AddButton(Properties properties) throws Exception {
try{
AddButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddButton.isEnabled()) {
throw new Exception("AddButton is not Enabled");
}
return AddButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "AddButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ValidationErrorWebElement(Properties properties){
ValidationErrorWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ValidationErrorWebElement(){
return ValidationErrorWebElement.getText();
}

public void assertText_ValidationErrorWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ValidationErrorWebElement.getText());
}

public boolean verifyText_ValidationErrorWebElement(String expectedValue){
if(ValidationErrorWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ValidationErrorWebElement(String attributeName, String expectedValue){
if(ValidationErrorWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ValidationErrorWebElement(WebDriver driver, Properties properties){
if (getElement_ValidationErrorWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AddFacilityPg.PAGE, "ValidationErrorWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ValidationErrorWebElement(driver, properties)==null) return null;
}
ValidationErrorWebElement.isDisplayed();
return ValidationErrorWebElement;
}

public WebElement verifyEnabled_ValidationErrorWebElement(Properties properties) throws Exception {
try{
ValidationErrorWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ValidationErrorWebElement.isEnabled()) {
throw new Exception("ValidationErrorWebElement is not Enabled");
}
return ValidationErrorWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ValidationErrorWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AddFacilityPg.PAGE, "ValidationErrorWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "AddFacilityPg [FacilityNumberTextBox]";
if (verifyPresent_FacilityNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [FacilityTypeDropDown]";
if (verifyPresent_FacilityTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [FacilityNameTextBox]";
if (verifyPresent_FacilityNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [FacilityBoardDropDown]";
if (verifyPresent_FacilityBoardDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [SalutationDropDown]";
if (verifyPresent_SalutationDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [FirstNameTextBox]";
if (verifyPresent_FirstNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [LastNameTextBox]";
if (verifyPresent_LastNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [EmailTextBox]";
if (verifyPresent_EmailTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [UnitTextBox]";
if (verifyPresent_UnitTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [RuralRouteTextBox]";
if (verifyPresent_RuralRouteTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [StreetNumberTextBox]";
if (verifyPresent_StreetNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [StreetNameTextBox]";
if (verifyPresent_StreetNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [StreetTypeDropDown]";
if (verifyPresent_StreetTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [StreetDirectionDropDown]";
if (verifyPresent_StreetDirectionDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [ProvinceDropDown]";
if (verifyPresent_ProvinceDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [AddressLine2TextBox]";
if (verifyPresent_AddressLine2TextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [CityTextBox]";
if (verifyPresent_CityTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [PostalCodeTextBox]";
if (verifyPresent_PostalCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [PoboxTextBox]";
if (verifyPresent_PoboxTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [StationInformationTextBox]";
if (verifyPresent_StationInformationTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [PhoneTextBox]";
if (verifyPresent_PhoneTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [ExtTextBox]";
if (verifyPresent_ExtTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [FaxTextBox]";
if (verifyPresent_FaxTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [AddressMemoTextBox]";
if (verifyPresent_AddressMemoTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "AddFacilityPg [AddButton]";
if (verifyPresent_AddButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
