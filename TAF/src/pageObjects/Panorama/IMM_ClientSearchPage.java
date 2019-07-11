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

public class IMM_ClientSearchPage extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.IMM_ClientSearchPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchClientLabel")
private WebElement SearchClientLabel;
private String defaultvalue_SearchClientLabel = "Search Clients";
public String defaultvalue_SearchClientLabel (){
return defaultvalue_SearchClientLabel;
}


@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetButton")
private WebElement ResetButton;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientNumberTextBox")
private WebElement ClientNumberTextBox;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientNumberTypeDropDown")
private WebElement ClientNumberTypeDropDown;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientNumberTypeLabel")
private WebElement ClientNumberTypeLabel;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientNumberTypeList")
private WebElement ClientNumberTypeList;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenderSelectButton")
private WebElement GenderSelectButton;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenderDropDown")
private WebElement GenderDropDown;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FemaleLabel")
private WebElement FemaleLabel;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MaleLabel")
private WebElement MaleLabel;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OtherLabel")
private WebElement OtherLabel;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UndifferentiatedLabel")
private WebElement UndifferentiatedLabel;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UnknownLabel")
private WebElement UnknownLabel;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastNameTextBox")
private WebElement LastNameTextBox;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstNameTextBox")
private WebElement FirstNameTextBox;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MiddleNameTextBox")
private WebElement MiddleNameTextBox;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateofBirthNARadioButton")
private WebElement DateofBirthNARadioButton;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateofBirthRadioButton")
private WebElement DateofBirthRadioButton;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateofBirthRangeRadioButton")
private WebElement DateofBirthRangeRadioButton;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DOBRangeFromTextBox")
private WebElement DOBRangeFromTextBox;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DOBRangeToTextBox")
private WebElement DOBRangeToTextBox;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OrgTextBox")
private WebElement OrgTextBox;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OrgLabel")
private WebElement OrgLabel;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgeRadioButton")
private WebElement AgeRadioButton;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultsLabel")
private WebElement SearchResultsLabel;
private String defaultvalue_SearchResultsLabel = "Search Results";
public String defaultvalue_SearchResultsLabel (){
return defaultvalue_SearchResultsLabel;
}


@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DataIndicatorWebElement")
private WebElement DataIndicatorWebElement;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectClientCheckBox")
private WebElement SelectClientCheckBox;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SetInContextButton")
private WebElement SetInContextButton;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SetInContextMessageWebElement")
private WebElement SetInContextMessageWebElement;
private String defaultvalue_SetInContextMessageWebElement = "has been set into context";
public String defaultvalue_SetInContextMessageWebElement (){
return defaultvalue_SetInContextMessageWebElement;
}


@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientQuickEntryButton")
private WebElement ClientQuickEntryButton;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TotalLabel")
private WebElement TotalLabel;

@SearchWith (inPage = IMM_ClientSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientImmsProfileButton")
private WebElement ClientImmsProfileButton;

public void click_SearchClientLabel(Properties properties){
SearchClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchClientLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchClientLabel).click(SearchClientLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchClientLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchClientLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SearchClientLabel(WebDriver driver, Properties properties){
if (getElement_SearchClientLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "SearchClientLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchClientLabel(driver, properties)==null) return null;
}
SearchClientLabel.isDisplayed();
return SearchClientLabel;
}

public WebElement verifyEnabled_SearchClientLabel(Properties properties) throws Exception {
try{
SearchClientLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchClientLabel.isEnabled()) {
throw new Exception("SearchClientLabel is not Enabled");
}
return SearchClientLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchClientLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "SearchClientLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchClientLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchClientLabel).perform();
SearchClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "SearchButton");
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
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "SearchButton");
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
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "ResetButton");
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
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "ResetButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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

public  void clear_ClientNumberTextBox(Properties properties){
ClientNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientNumberTextBox(Properties properties){
ClientNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ClientNumberTextBox(WebDriver driver, Properties properties){
if (getElement_ClientNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "ClientNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientNumberTextBox(driver, properties)==null) return null;
}
ClientNumberTextBox.isDisplayed();
return ClientNumberTextBox;
}

public WebElement verifyEnabled_ClientNumberTextBox(Properties properties) throws Exception {
try{
ClientNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientNumberTextBox.isEnabled()) {
throw new Exception("ClientNumberTextBox is not Enabled");
}
return ClientNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "ClientNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientNumberTextBox).perform();
ClientNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClientNumberTypeDropDown(String attributeName, String expectedValue){
if(ClientNumberTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientNumberTypeDropDown(WebDriver driver, Properties properties){
if (getElement_ClientNumberTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "ClientNumberTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientNumberTypeDropDown(driver, properties)==null) return null;
}
ClientNumberTypeDropDown.isDisplayed();
return ClientNumberTypeDropDown;
}

public WebElement verifyEnabled_ClientNumberTypeDropDown(Properties properties) throws Exception {
try{
ClientNumberTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientNumberTypeDropDown.isEnabled()) {
throw new Exception("ClientNumberTypeDropDown is not Enabled");
}
return ClientNumberTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientNumberTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "ClientNumberTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ClientNumberTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ClientNumberTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ClientNumberTypeDropDown(String inputdata, Properties properties){
new Select (ClientNumberTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ClientNumberTypeDropDown(){
return new Select (ClientNumberTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ClientNumberTypeDropDown(){
return new Select (ClientNumberTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_ClientNumberTypeLabel(Properties properties){
ClientNumberTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientNumberTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientNumberTypeLabel).click(ClientNumberTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientNumberTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientNumberTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientNumberTypeLabel(){
return ClientNumberTypeLabel.getText();
}

public void assertText_ClientNumberTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientNumberTypeLabel.getText());
}

public boolean verifyText_ClientNumberTypeLabel(String expectedValue){
if(ClientNumberTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientNumberTypeLabel(String attributeName, String expectedValue){
if(ClientNumberTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientNumberTypeLabel(WebDriver driver, Properties properties){
if (getElement_ClientNumberTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "ClientNumberTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientNumberTypeLabel(driver, properties)==null) return null;
}
ClientNumberTypeLabel.isDisplayed();
return ClientNumberTypeLabel;
}

public WebElement verifyEnabled_ClientNumberTypeLabel(Properties properties) throws Exception {
try{
ClientNumberTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientNumberTypeLabel.isEnabled()) {
throw new Exception("ClientNumberTypeLabel is not Enabled");
}
return ClientNumberTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientNumberTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "ClientNumberTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientNumberTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientNumberTypeLabel).perform();
ClientNumberTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClientNumberTypeList(String attributeName, String expectedValue){
if(ClientNumberTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientNumberTypeList(WebDriver driver, Properties properties){
if (getElement_ClientNumberTypeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "ClientNumberTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientNumberTypeList(driver, properties)==null) return null;
}
ClientNumberTypeList.isDisplayed();
return ClientNumberTypeList;
}

public WebElement verifyEnabled_ClientNumberTypeList(Properties properties) throws Exception {
try{
ClientNumberTypeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientNumberTypeList.isEnabled()) {
throw new Exception("ClientNumberTypeList is not Enabled");
}
return ClientNumberTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientNumberTypeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "ClientNumberTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ClientNumberTypeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = ClientNumberTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_ClientNumberTypeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = ClientNumberTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderSelectButton(Properties properties){
GenderSelectButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderSelectButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenderSelectButton).click(GenderSelectButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderSelectButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenderSelectButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenderSelectButton(String attributeName, String expectedValue){
if(GenderSelectButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenderSelectButton(WebDriver driver, Properties properties){
if (getElement_GenderSelectButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "GenderSelectButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenderSelectButton(driver, properties)==null) return null;
}
GenderSelectButton.isDisplayed();
return GenderSelectButton;
}

public WebElement verifyEnabled_GenderSelectButton(Properties properties) throws Exception {
try{
GenderSelectButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenderSelectButton.isEnabled()) {
throw new Exception("GenderSelectButton is not Enabled");
}
return GenderSelectButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenderSelectButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "GenderSelectButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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

public WebElement verifyPresent_GenderDropDown(WebDriver driver, Properties properties){
if (getElement_GenderDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "GenderDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenderDropDown(driver, properties)==null) return null;
}
GenderDropDown.isDisplayed();
return GenderDropDown;
}

public WebElement verifyEnabled_GenderDropDown(Properties properties) throws Exception {
try{
GenderDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenderDropDown.isEnabled()) {
throw new Exception("GenderDropDown is not Enabled");
}
return GenderDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenderDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "GenderDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GenderDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (GenderDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_GenderDropDown(String inputdata, Properties properties){
new Select (GenderDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_GenderDropDown(){
return new Select (GenderDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_GenderDropDown(){
return new Select (GenderDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_FemaleLabel(Properties properties){
FemaleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FemaleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FemaleLabel).click(FemaleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FemaleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FemaleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_FemaleLabel(WebDriver driver, Properties properties){
if (getElement_FemaleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "FemaleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FemaleLabel(driver, properties)==null) return null;
}
FemaleLabel.isDisplayed();
return FemaleLabel;
}

public WebElement verifyEnabled_FemaleLabel(Properties properties) throws Exception {
try{
FemaleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FemaleLabel.isEnabled()) {
throw new Exception("FemaleLabel is not Enabled");
}
return FemaleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FemaleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "FemaleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FemaleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FemaleLabel).perform();
FemaleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MaleLabel(Properties properties){
MaleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MaleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MaleLabel).click(MaleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MaleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MaleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_MaleLabel(WebDriver driver, Properties properties){
if (getElement_MaleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "MaleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MaleLabel(driver, properties)==null) return null;
}
MaleLabel.isDisplayed();
return MaleLabel;
}

public WebElement verifyEnabled_MaleLabel(Properties properties) throws Exception {
try{
MaleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MaleLabel.isEnabled()) {
throw new Exception("MaleLabel is not Enabled");
}
return MaleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MaleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "MaleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MaleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MaleLabel).perform();
MaleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OtherLabel(Properties properties){
OtherLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OtherLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OtherLabel).click(OtherLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OtherLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OtherLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_OtherLabel(WebDriver driver, Properties properties){
if (getElement_OtherLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "OtherLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OtherLabel(driver, properties)==null) return null;
}
OtherLabel.isDisplayed();
return OtherLabel;
}

public WebElement verifyEnabled_OtherLabel(Properties properties) throws Exception {
try{
OtherLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OtherLabel.isEnabled()) {
throw new Exception("OtherLabel is not Enabled");
}
return OtherLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OtherLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "OtherLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OtherLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OtherLabel).perform();
OtherLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UndifferentiatedLabel(Properties properties){
UndifferentiatedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UndifferentiatedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UndifferentiatedLabel).click(UndifferentiatedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UndifferentiatedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UndifferentiatedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_UndifferentiatedLabel(WebDriver driver, Properties properties){
if (getElement_UndifferentiatedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "UndifferentiatedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UndifferentiatedLabel(driver, properties)==null) return null;
}
UndifferentiatedLabel.isDisplayed();
return UndifferentiatedLabel;
}

public WebElement verifyEnabled_UndifferentiatedLabel(Properties properties) throws Exception {
try{
UndifferentiatedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UndifferentiatedLabel.isEnabled()) {
throw new Exception("UndifferentiatedLabel is not Enabled");
}
return UndifferentiatedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UndifferentiatedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "UndifferentiatedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UndifferentiatedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UndifferentiatedLabel).perform();
UndifferentiatedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UnknownLabel(Properties properties){
UnknownLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UnknownLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UnknownLabel).click(UnknownLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UnknownLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UnknownLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_UnknownLabel(WebDriver driver, Properties properties){
if (getElement_UnknownLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "UnknownLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UnknownLabel(driver, properties)==null) return null;
}
UnknownLabel.isDisplayed();
return UnknownLabel;
}

public WebElement verifyEnabled_UnknownLabel(Properties properties) throws Exception {
try{
UnknownLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UnknownLabel.isEnabled()) {
throw new Exception("UnknownLabel is not Enabled");
}
return UnknownLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UnknownLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "UnknownLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UnknownLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UnknownLabel).perform();
UnknownLabel.click();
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
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "LastNameTextBox");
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
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "LastNameTextBox");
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
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "FirstNameTextBox");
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
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "FirstNameTextBox");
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

public void fill_MiddleNameTextBox(String expectedValue, long millis) throws Exception {
MiddleNameTextBox.clear();
if(expectedValue.trim().length()>0){
MiddleNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_MiddleNameTextBox(Properties properties){
MiddleNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MiddleNameTextBox(Properties properties){
MiddleNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_MiddleNameTextBox(WebDriver driver, Properties properties){
if (getElement_MiddleNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "MiddleNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MiddleNameTextBox(driver, properties)==null) return null;
}
MiddleNameTextBox.isDisplayed();
return MiddleNameTextBox;
}

public WebElement verifyEnabled_MiddleNameTextBox(Properties properties) throws Exception {
try{
MiddleNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MiddleNameTextBox.isEnabled()) {
throw new Exception("MiddleNameTextBox is not Enabled");
}
return MiddleNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MiddleNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "MiddleNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MiddleNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MiddleNameTextBox).perform();
MiddleNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DateofBirthNARadioButton(String attributeName, String expectedValue){
if(DateofBirthNARadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateofBirthNARadioButton(WebDriver driver, Properties properties){
if (getElement_DateofBirthNARadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "DateofBirthNARadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateofBirthNARadioButton(driver, properties)==null) return null;
}
DateofBirthNARadioButton.isDisplayed();
return DateofBirthNARadioButton;
}

public WebElement verifyEnabled_DateofBirthNARadioButton(Properties properties) throws Exception {
try{
DateofBirthNARadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateofBirthNARadioButton.isEnabled()) {
throw new Exception("DateofBirthNARadioButton is not Enabled");
}
return DateofBirthNARadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateofBirthNARadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "DateofBirthNARadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DateofBirthNARadioButton(Properties properties){
if(!DateofBirthNARadioButton.isSelected()){
DateofBirthNARadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DateofBirthRadioButton(WebDriver driver, Properties properties){
if (getElement_DateofBirthRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "DateofBirthRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateofBirthRadioButton(driver, properties)==null) return null;
}
DateofBirthRadioButton.isDisplayed();
return DateofBirthRadioButton;
}

public WebElement verifyEnabled_DateofBirthRadioButton(Properties properties) throws Exception {
try{
DateofBirthRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateofBirthRadioButton.isEnabled()) {
throw new Exception("DateofBirthRadioButton is not Enabled");
}
return DateofBirthRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateofBirthRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "DateofBirthRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DateofBirthRadioButton(Properties properties){
if(!DateofBirthRadioButton.isSelected()){
DateofBirthRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DateofBirthRangeRadioButton(WebDriver driver, Properties properties){
if (getElement_DateofBirthRangeRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "DateofBirthRangeRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateofBirthRangeRadioButton(driver, properties)==null) return null;
}
DateofBirthRangeRadioButton.isDisplayed();
return DateofBirthRangeRadioButton;
}

public WebElement verifyEnabled_DateofBirthRangeRadioButton(Properties properties) throws Exception {
try{
DateofBirthRangeRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateofBirthRangeRadioButton.isEnabled()) {
throw new Exception("DateofBirthRangeRadioButton is not Enabled");
}
return DateofBirthRangeRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateofBirthRangeRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "DateofBirthRangeRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DateofBirthRangeRadioButton(Properties properties){
if(!DateofBirthRangeRadioButton.isSelected()){
DateofBirthRangeRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public  void clear_DOBRangeFromTextBox(Properties properties){
DOBRangeFromTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBRangeFromTextBox(Properties properties){
DOBRangeFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DOBRangeFromTextBox(WebDriver driver, Properties properties){
if (getElement_DOBRangeFromTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "DOBRangeFromTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DOBRangeFromTextBox(driver, properties)==null) return null;
}
DOBRangeFromTextBox.isDisplayed();
return DOBRangeFromTextBox;
}

public WebElement verifyEnabled_DOBRangeFromTextBox(Properties properties) throws Exception {
try{
DOBRangeFromTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DOBRangeFromTextBox.isEnabled()) {
throw new Exception("DOBRangeFromTextBox is not Enabled");
}
return DOBRangeFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DOBRangeFromTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "DOBRangeFromTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBRangeFromTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DOBRangeFromTextBox).perform();
DOBRangeFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DOBRangeToTextBox(String expectedValue, long millis) throws Exception {
DOBRangeToTextBox.clear();
if(expectedValue.trim().length()>0){
DOBRangeToTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DOBRangeToTextBox(Properties properties){
DOBRangeToTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBRangeToTextBox(Properties properties){
DOBRangeToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DOBRangeToTextBox(WebDriver driver, Properties properties){
if (getElement_DOBRangeToTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "DOBRangeToTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DOBRangeToTextBox(driver, properties)==null) return null;
}
DOBRangeToTextBox.isDisplayed();
return DOBRangeToTextBox;
}

public WebElement verifyEnabled_DOBRangeToTextBox(Properties properties) throws Exception {
try{
DOBRangeToTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DOBRangeToTextBox.isEnabled()) {
throw new Exception("DOBRangeToTextBox is not Enabled");
}
return DOBRangeToTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DOBRangeToTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "DOBRangeToTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBRangeToTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DOBRangeToTextBox).perform();
DOBRangeToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_OrgTextBox(String expectedValue, long millis) throws Exception {
OrgTextBox.clear();
if(expectedValue.trim().length()>0){
OrgTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OrgTextBox(Properties properties){
OrgTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OrgTextBox(Properties properties){
OrgTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OrgTextBox(){
return OrgTextBox.getAttribute("value");
}

public void assertText_OrgTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OrgTextBox.getText());
}

public boolean verifyText_OrgTextBox(String expectedValue){
if(OrgTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OrgTextBox(String attributeName, String expectedValue){
if(OrgTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OrgTextBox(WebDriver driver, Properties properties){
if (getElement_OrgTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "OrgTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OrgTextBox(driver, properties)==null) return null;
}
OrgTextBox.isDisplayed();
return OrgTextBox;
}

public WebElement verifyEnabled_OrgTextBox(Properties properties) throws Exception {
try{
OrgTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OrgTextBox.isEnabled()) {
throw new Exception("OrgTextBox is not Enabled");
}
return OrgTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OrgTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "OrgTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OrgTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OrgTextBox).perform();
OrgTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OrgLabel(Properties properties){
OrgLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OrgLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OrgLabel).click(OrgLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OrgLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OrgLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OrgLabel(){
return OrgLabel.getText();
}

public void assertText_OrgLabel(String expectedValue){
Assert.assertEquals(expectedValue, OrgLabel.getText());
}

public boolean verifyText_OrgLabel(String expectedValue){
if(OrgLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OrgLabel(String attributeName, String expectedValue){
if(OrgLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OrgLabel(WebDriver driver, Properties properties){
if (getElement_OrgLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "OrgLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OrgLabel(driver, properties)==null) return null;
}
OrgLabel.isDisplayed();
return OrgLabel;
}

public WebElement verifyEnabled_OrgLabel(Properties properties) throws Exception {
try{
OrgLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OrgLabel.isEnabled()) {
throw new Exception("OrgLabel is not Enabled");
}
return OrgLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OrgLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "OrgLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OrgLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OrgLabel).perform();
OrgLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AgeRadioButton(String attributeName, String expectedValue){
if(AgeRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgeRadioButton(WebDriver driver, Properties properties){
if (getElement_AgeRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "AgeRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AgeRadioButton(driver, properties)==null) return null;
}
AgeRadioButton.isDisplayed();
return AgeRadioButton;
}

public WebElement verifyEnabled_AgeRadioButton(Properties properties) throws Exception {
try{
AgeRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AgeRadioButton.isEnabled()) {
throw new Exception("AgeRadioButton is not Enabled");
}
return AgeRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgeRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "AgeRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AgeRadioButton(Properties properties){
if(!AgeRadioButton.isSelected()){
AgeRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_AgeRadioButton(){
return AgeRadioButton.isSelected();
}

public void click_SearchResultsLabel(Properties properties){
SearchResultsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchResultsLabel).click(SearchResultsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchResultsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SearchResultsLabel(WebDriver driver, Properties properties){
if (getElement_SearchResultsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "SearchResultsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchResultsLabel(driver, properties)==null) return null;
}
SearchResultsLabel.isDisplayed();
return SearchResultsLabel;
}

public WebElement verifyEnabled_SearchResultsLabel(Properties properties) throws Exception {
try{
SearchResultsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchResultsLabel.isEnabled()) {
throw new Exception("SearchResultsLabel is not Enabled");
}
return SearchResultsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "SearchResultsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchResultsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchResultsLabel).perform();
SearchResultsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DataIndicatorWebElement(Properties properties){
DataIndicatorWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DataIndicatorWebElement(WebDriver driver, Properties properties){
if (getElement_DataIndicatorWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "DataIndicatorWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DataIndicatorWebElement(driver, properties)==null) return null;
}
DataIndicatorWebElement.isDisplayed();
return DataIndicatorWebElement;
}

public WebElement verifyEnabled_DataIndicatorWebElement(Properties properties) throws Exception {
try{
DataIndicatorWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DataIndicatorWebElement.isEnabled()) {
throw new Exception("DataIndicatorWebElement is not Enabled");
}
return DataIndicatorWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DataIndicatorWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "DataIndicatorWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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

public WebElement verifyPresent_SelectClientCheckBox(WebDriver driver, Properties properties){
if (getElement_SelectClientCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "SelectClientCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectClientCheckBox(driver, properties)==null) return null;
}
SelectClientCheckBox.isDisplayed();
return SelectClientCheckBox;
}

public WebElement verifyEnabled_SelectClientCheckBox(Properties properties) throws Exception {
try{
SelectClientCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectClientCheckBox.isEnabled()) {
throw new Exception("SelectClientCheckBox is not Enabled");
}
return SelectClientCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectClientCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "SelectClientCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectClientCheckBox(Properties properties){
if(!SelectClientCheckBox.isSelected()){
SelectClientCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SelectClientCheckBox(Properties properties){
if(SelectClientCheckBox.isSelected()){
SelectClientCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectClientCheckBox(){
return SelectClientCheckBox.isSelected();
}

public void click_SetInContextButton(Properties properties){
SetInContextButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SetInContextButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SetInContextButton).click(SetInContextButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SetInContextButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SetInContextButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SetInContextButton(String attributeName, String expectedValue){
if(SetInContextButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SetInContextButton(WebDriver driver, Properties properties){
if (getElement_SetInContextButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "SetInContextButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SetInContextButton(driver, properties)==null) return null;
}
SetInContextButton.isDisplayed();
return SetInContextButton;
}

public WebElement verifyEnabled_SetInContextButton(Properties properties) throws Exception {
try{
SetInContextButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SetInContextButton.isEnabled()) {
throw new Exception("SetInContextButton is not Enabled");
}
return SetInContextButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SetInContextButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "SetInContextButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SetInContextMessageWebElement(Properties properties){
SetInContextMessageWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SetInContextMessageWebElement(WebDriver driver, Properties properties){
if (getElement_SetInContextMessageWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "SetInContextMessageWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SetInContextMessageWebElement(driver, properties)==null) return null;
}
SetInContextMessageWebElement.isDisplayed();
return SetInContextMessageWebElement;
}

public WebElement verifyEnabled_SetInContextMessageWebElement(Properties properties) throws Exception {
try{
SetInContextMessageWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SetInContextMessageWebElement.isEnabled()) {
throw new Exception("SetInContextMessageWebElement is not Enabled");
}
return SetInContextMessageWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SetInContextMessageWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "SetInContextMessageWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClientQuickEntryButton(Properties properties){
ClientQuickEntryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientQuickEntryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientQuickEntryButton).click(ClientQuickEntryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientQuickEntryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientQuickEntryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClientQuickEntryButton(String attributeName, String expectedValue){
if(ClientQuickEntryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientQuickEntryButton(WebDriver driver, Properties properties){
if (getElement_ClientQuickEntryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "ClientQuickEntryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientQuickEntryButton(driver, properties)==null) return null;
}
ClientQuickEntryButton.isDisplayed();
return ClientQuickEntryButton;
}

public WebElement verifyEnabled_ClientQuickEntryButton(Properties properties) throws Exception {
try{
ClientQuickEntryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientQuickEntryButton.isEnabled()) {
throw new Exception("ClientQuickEntryButton is not Enabled");
}
return ClientQuickEntryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientQuickEntryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "ClientQuickEntryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_TotalLabel(Properties properties){
TotalLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TotalLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TotalLabel).click(TotalLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TotalLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TotalLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_TotalLabel(WebDriver driver, Properties properties){
if (getElement_TotalLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "TotalLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TotalLabel(driver, properties)==null) return null;
}
TotalLabel.isDisplayed();
return TotalLabel;
}

public WebElement verifyEnabled_TotalLabel(Properties properties) throws Exception {
try{
TotalLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TotalLabel.isEnabled()) {
throw new Exception("TotalLabel is not Enabled");
}
return TotalLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TotalLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "TotalLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TotalLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TotalLabel).perform();
TotalLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientImmsProfileButton(Properties properties){
ClientImmsProfileButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientImmsProfileButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientImmsProfileButton).click(ClientImmsProfileButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientImmsProfileButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientImmsProfileButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClientImmsProfileButton(String attributeName, String expectedValue){
if(ClientImmsProfileButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientImmsProfileButton(WebDriver driver, Properties properties){
if (getElement_ClientImmsProfileButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_ClientSearchPage.PAGE, "ClientImmsProfileButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientImmsProfileButton(driver, properties)==null) return null;
}
ClientImmsProfileButton.isDisplayed();
return ClientImmsProfileButton;
}

public WebElement verifyEnabled_ClientImmsProfileButton(Properties properties) throws Exception {
try{
ClientImmsProfileButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientImmsProfileButton.isEnabled()) {
throw new Exception("ClientImmsProfileButton is not Enabled");
}
return ClientImmsProfileButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientImmsProfileButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_ClientSearchPage.PAGE, "ClientImmsProfileButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "IMM_ClientSearchPage [SearchClientLabel]";
if (verifyPresent_SearchClientLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [ResetButton]";
if (verifyPresent_ResetButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [ClientNumberTextBox]";
if (verifyPresent_ClientNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [ClientNumberTypeDropDown]";
if (verifyPresent_ClientNumberTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [ClientNumberTypeLabel]";
if (verifyPresent_ClientNumberTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [ClientNumberTypeList]";
if (verifyPresent_ClientNumberTypeList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [GenderSelectButton]";
if (verifyPresent_GenderSelectButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [GenderDropDown]";
if (verifyPresent_GenderDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [FemaleLabel]";
if (verifyPresent_FemaleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [MaleLabel]";
if (verifyPresent_MaleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [OtherLabel]";
if (verifyPresent_OtherLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [UndifferentiatedLabel]";
if (verifyPresent_UndifferentiatedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [UnknownLabel]";
if (verifyPresent_UnknownLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [LastNameTextBox]";
if (verifyPresent_LastNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [FirstNameTextBox]";
if (verifyPresent_FirstNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [MiddleNameTextBox]";
if (verifyPresent_MiddleNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [DateofBirthNARadioButton]";
if (verifyPresent_DateofBirthNARadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [DateofBirthRadioButton]";
if (verifyPresent_DateofBirthRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [DateofBirthRangeRadioButton]";
if (verifyPresent_DateofBirthRangeRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [DOBRangeFromTextBox]";
if (verifyPresent_DOBRangeFromTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [DOBRangeToTextBox]";
if (verifyPresent_DOBRangeToTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [OrgTextBox]";
if (verifyPresent_OrgTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [OrgLabel]";
if (verifyPresent_OrgLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [AgeRadioButton]";
if (verifyPresent_AgeRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [SearchResultsLabel]";
if (verifyPresent_SearchResultsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [DataIndicatorWebElement]";
if (verifyPresent_DataIndicatorWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [SelectClientCheckBox]";
if (verifyPresent_SelectClientCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [SetInContextButton]";
if (verifyPresent_SetInContextButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [SetInContextMessageWebElement]";
if (verifyPresent_SetInContextMessageWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [ClientQuickEntryButton]";
if (verifyPresent_ClientQuickEntryButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [TotalLabel]";
if (verifyPresent_TotalLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientSearchPage [ClientImmsProfileButton]";
if (verifyPresent_ClientImmsProfileButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
