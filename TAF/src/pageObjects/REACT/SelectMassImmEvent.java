package pageObjects.REACT;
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

public class SelectMassImmEvent extends  pageObjects.BasePage {

public static final String PAGE = "REACT.SelectMassImmEvent";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_REACTIMM.json";

@SearchWith (inPage = SelectMassImmEvent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchByColumnSetailsTextBox")
private WebElement SearchByColumnSetailsTextBox;

@SearchWith (inPage = SelectMassImmEvent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EventIDHeaderLabel")
private WebElement EventIDHeaderLabel;

@SearchWith (inPage = SelectMassImmEvent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EventTitleHeaderLabel")
private WebElement EventTitleHeaderLabel;

@SearchWith (inPage = SelectMassImmEvent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SDLHeaderLabel")
private WebElement SDLHeaderLabel;

@SearchWith (inPage = SelectMassImmEvent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EventDateHeaderLabel")
private WebElement EventDateHeaderLabel;

@SearchWith (inPage = SelectMassImmEvent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NoOfClientsHeaderLabel")
private WebElement NoOfClientsHeaderLabel;

@SearchWith (inPage = SelectMassImmEvent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectEventRadioButton")
private WebElement SelectEventRadioButton;

@SearchWith (inPage = SelectMassImmEvent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EventParameterLabel")
private WebElement EventParameterLabel;

@SearchWith (inPage = SelectMassImmEvent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EventRowWebElement")
private WebElement EventRowWebElement;

@SearchWith (inPage = SelectMassImmEvent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EventInfoHeaderLabel")
private WebElement EventInfoHeaderLabel;

public void fill_SearchByColumnSetailsTextBox(String expectedValue, long millis) throws Exception {
SearchByColumnSetailsTextBox.clear();
if(expectedValue.trim().length()>0){
SearchByColumnSetailsTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SearchByColumnSetailsTextBox(Properties properties){
SearchByColumnSetailsTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchByColumnSetailsTextBox(Properties properties){
SearchByColumnSetailsTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchByColumnSetailsTextBox(){
return SearchByColumnSetailsTextBox.getAttribute("value");
}

public void assertText_SearchByColumnSetailsTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SearchByColumnSetailsTextBox.getText());
}

public boolean verifyText_SearchByColumnSetailsTextBox(String expectedValue){
if(SearchByColumnSetailsTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchByColumnSetailsTextBox(String attributeName, String expectedValue){
if(SearchByColumnSetailsTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchByColumnSetailsTextBox(WebDriver driver, Properties properties){
if (getElement_SearchByColumnSetailsTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMassImmEvent.PAGE, "SearchByColumnSetailsTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchByColumnSetailsTextBox(driver, properties)==null) return null;
}
SearchByColumnSetailsTextBox.isDisplayed();
return SearchByColumnSetailsTextBox;
}

public WebElement verifyEnabled_SearchByColumnSetailsTextBox(Properties properties) throws Exception {
try{
SearchByColumnSetailsTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchByColumnSetailsTextBox.isEnabled()) {
throw new Exception("SearchByColumnSetailsTextBox is not Enabled");
}
return SearchByColumnSetailsTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchByColumnSetailsTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMassImmEvent.PAGE, "SearchByColumnSetailsTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchByColumnSetailsTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchByColumnSetailsTextBox).perform();
SearchByColumnSetailsTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventIDHeaderLabel(Properties properties){
EventIDHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventIDHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventIDHeaderLabel).click(EventIDHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventIDHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EventIDHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EventIDHeaderLabel(){
return EventIDHeaderLabel.getText();
}

public void assertText_EventIDHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, EventIDHeaderLabel.getText());
}

public boolean verifyText_EventIDHeaderLabel(String expectedValue){
if(EventIDHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EventIDHeaderLabel(String attributeName, String expectedValue){
if(EventIDHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EventIDHeaderLabel(WebDriver driver, Properties properties){
if (getElement_EventIDHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMassImmEvent.PAGE, "EventIDHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EventIDHeaderLabel(driver, properties)==null) return null;
}
EventIDHeaderLabel.isDisplayed();
return EventIDHeaderLabel;
}

public WebElement verifyEnabled_EventIDHeaderLabel(Properties properties) throws Exception {
try{
EventIDHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EventIDHeaderLabel.isEnabled()) {
throw new Exception("EventIDHeaderLabel is not Enabled");
}
return EventIDHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventIDHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMassImmEvent.PAGE, "EventIDHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventIDHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventIDHeaderLabel).perform();
EventIDHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventTitleHeaderLabel(Properties properties){
EventTitleHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventTitleHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventTitleHeaderLabel).click(EventTitleHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventTitleHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EventTitleHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EventTitleHeaderLabel(){
return EventTitleHeaderLabel.getText();
}

public void assertText_EventTitleHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, EventTitleHeaderLabel.getText());
}

public boolean verifyText_EventTitleHeaderLabel(String expectedValue){
if(EventTitleHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EventTitleHeaderLabel(String attributeName, String expectedValue){
if(EventTitleHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EventTitleHeaderLabel(WebDriver driver, Properties properties){
if (getElement_EventTitleHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMassImmEvent.PAGE, "EventTitleHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EventTitleHeaderLabel(driver, properties)==null) return null;
}
EventTitleHeaderLabel.isDisplayed();
return EventTitleHeaderLabel;
}

public WebElement verifyEnabled_EventTitleHeaderLabel(Properties properties) throws Exception {
try{
EventTitleHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EventTitleHeaderLabel.isEnabled()) {
throw new Exception("EventTitleHeaderLabel is not Enabled");
}
return EventTitleHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventTitleHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMassImmEvent.PAGE, "EventTitleHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventTitleHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventTitleHeaderLabel).perform();
EventTitleHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SDLHeaderLabel(Properties properties){
SDLHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SDLHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SDLHeaderLabel).click(SDLHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SDLHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SDLHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SDLHeaderLabel(){
return SDLHeaderLabel.getText();
}

public void assertText_SDLHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, SDLHeaderLabel.getText());
}

public boolean verifyText_SDLHeaderLabel(String expectedValue){
if(SDLHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SDLHeaderLabel(String attributeName, String expectedValue){
if(SDLHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SDLHeaderLabel(WebDriver driver, Properties properties){
if (getElement_SDLHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMassImmEvent.PAGE, "SDLHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SDLHeaderLabel(driver, properties)==null) return null;
}
SDLHeaderLabel.isDisplayed();
return SDLHeaderLabel;
}

public WebElement verifyEnabled_SDLHeaderLabel(Properties properties) throws Exception {
try{
SDLHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SDLHeaderLabel.isEnabled()) {
throw new Exception("SDLHeaderLabel is not Enabled");
}
return SDLHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SDLHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMassImmEvent.PAGE, "SDLHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SDLHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SDLHeaderLabel).perform();
SDLHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventDateHeaderLabel(Properties properties){
EventDateHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventDateHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventDateHeaderLabel).click(EventDateHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventDateHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EventDateHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EventDateHeaderLabel(){
return EventDateHeaderLabel.getText();
}

public void assertText_EventDateHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, EventDateHeaderLabel.getText());
}

public boolean verifyText_EventDateHeaderLabel(String expectedValue){
if(EventDateHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EventDateHeaderLabel(String attributeName, String expectedValue){
if(EventDateHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EventDateHeaderLabel(WebDriver driver, Properties properties){
if (getElement_EventDateHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMassImmEvent.PAGE, "EventDateHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EventDateHeaderLabel(driver, properties)==null) return null;
}
EventDateHeaderLabel.isDisplayed();
return EventDateHeaderLabel;
}

public WebElement verifyEnabled_EventDateHeaderLabel(Properties properties) throws Exception {
try{
EventDateHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EventDateHeaderLabel.isEnabled()) {
throw new Exception("EventDateHeaderLabel is not Enabled");
}
return EventDateHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventDateHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMassImmEvent.PAGE, "EventDateHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventDateHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventDateHeaderLabel).perform();
EventDateHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoOfClientsHeaderLabel(Properties properties){
NoOfClientsHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoOfClientsHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NoOfClientsHeaderLabel).click(NoOfClientsHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoOfClientsHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NoOfClientsHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NoOfClientsHeaderLabel(){
return NoOfClientsHeaderLabel.getText();
}

public void assertText_NoOfClientsHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, NoOfClientsHeaderLabel.getText());
}

public boolean verifyText_NoOfClientsHeaderLabel(String expectedValue){
if(NoOfClientsHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NoOfClientsHeaderLabel(String attributeName, String expectedValue){
if(NoOfClientsHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NoOfClientsHeaderLabel(WebDriver driver, Properties properties){
if (getElement_NoOfClientsHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMassImmEvent.PAGE, "NoOfClientsHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NoOfClientsHeaderLabel(driver, properties)==null) return null;
}
NoOfClientsHeaderLabel.isDisplayed();
return NoOfClientsHeaderLabel;
}

public WebElement verifyEnabled_NoOfClientsHeaderLabel(Properties properties) throws Exception {
try{
NoOfClientsHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NoOfClientsHeaderLabel.isEnabled()) {
throw new Exception("NoOfClientsHeaderLabel is not Enabled");
}
return NoOfClientsHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NoOfClientsHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMassImmEvent.PAGE, "NoOfClientsHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NoOfClientsHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NoOfClientsHeaderLabel).perform();
NoOfClientsHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectEventRadioButton(String attributeName, String expectedValue){
if(SelectEventRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectEventRadioButton(WebDriver driver, Properties properties){
if (getElement_SelectEventRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMassImmEvent.PAGE, "SelectEventRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectEventRadioButton(driver, properties)==null) return null;
}
SelectEventRadioButton.isDisplayed();
return SelectEventRadioButton;
}

public WebElement verifyEnabled_SelectEventRadioButton(Properties properties) throws Exception {
try{
SelectEventRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectEventRadioButton.isEnabled()) {
throw new Exception("SelectEventRadioButton is not Enabled");
}
return SelectEventRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectEventRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMassImmEvent.PAGE, "SelectEventRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectEventRadioButton(Properties properties){
if(!SelectEventRadioButton.isSelected()){
SelectEventRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectEventRadioButton(){
return SelectEventRadioButton.isSelected();
}

public void click_EventParameterLabel(Properties properties){
EventParameterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventParameterLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventParameterLabel).click(EventParameterLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventParameterLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EventParameterLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EventParameterLabel(){
return EventParameterLabel.getText();
}

public void assertText_EventParameterLabel(String expectedValue){
Assert.assertEquals(expectedValue, EventParameterLabel.getText());
}

public boolean verifyText_EventParameterLabel(String expectedValue){
if(EventParameterLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EventParameterLabel(String attributeName, String expectedValue){
if(EventParameterLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EventParameterLabel(WebDriver driver, Properties properties){
if (getElement_EventParameterLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMassImmEvent.PAGE, "EventParameterLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EventParameterLabel(driver, properties)==null) return null;
}
EventParameterLabel.isDisplayed();
return EventParameterLabel;
}

public WebElement verifyEnabled_EventParameterLabel(Properties properties) throws Exception {
try{
EventParameterLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EventParameterLabel.isEnabled()) {
throw new Exception("EventParameterLabel is not Enabled");
}
return EventParameterLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventParameterLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMassImmEvent.PAGE, "EventParameterLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventParameterLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventParameterLabel).perform();
EventParameterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventRowWebElement(Properties properties){
EventRowWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EventRowWebElement(){
return EventRowWebElement.getText();
}

public void assertText_EventRowWebElement(String expectedValue){
Assert.assertEquals(expectedValue, EventRowWebElement.getText());
}

public boolean verifyText_EventRowWebElement(String expectedValue){
if(EventRowWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EventRowWebElement(String attributeName, String expectedValue){
if(EventRowWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EventRowWebElement(WebDriver driver, Properties properties){
if (getElement_EventRowWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMassImmEvent.PAGE, "EventRowWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EventRowWebElement(driver, properties)==null) return null;
}
EventRowWebElement.isDisplayed();
return EventRowWebElement;
}

public WebElement verifyEnabled_EventRowWebElement(Properties properties) throws Exception {
try{
EventRowWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EventRowWebElement.isEnabled()) {
throw new Exception("EventRowWebElement is not Enabled");
}
return EventRowWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventRowWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMassImmEvent.PAGE, "EventRowWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_EventInfoHeaderLabel(Properties properties){
EventInfoHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventInfoHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventInfoHeaderLabel).click(EventInfoHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventInfoHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EventInfoHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EventInfoHeaderLabel(){
return EventInfoHeaderLabel.getText();
}

public void assertText_EventInfoHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, EventInfoHeaderLabel.getText());
}

public boolean verifyText_EventInfoHeaderLabel(String expectedValue){
if(EventInfoHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EventInfoHeaderLabel(String attributeName, String expectedValue){
if(EventInfoHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EventInfoHeaderLabel(WebDriver driver, Properties properties){
if (getElement_EventInfoHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMassImmEvent.PAGE, "EventInfoHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EventInfoHeaderLabel(driver, properties)==null) return null;
}
EventInfoHeaderLabel.isDisplayed();
return EventInfoHeaderLabel;
}

public WebElement verifyEnabled_EventInfoHeaderLabel(Properties properties) throws Exception {
try{
EventInfoHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EventInfoHeaderLabel.isEnabled()) {
throw new Exception("EventInfoHeaderLabel is not Enabled");
}
return EventInfoHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventInfoHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMassImmEvent.PAGE, "EventInfoHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventInfoHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventInfoHeaderLabel).perform();
EventInfoHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "SelectMassImmEvent [SearchByColumnSetailsTextBox]";
if (verifyPresent_SearchByColumnSetailsTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMassImmEvent [EventIDHeaderLabel]";
if (verifyPresent_EventIDHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMassImmEvent [EventTitleHeaderLabel]";
if (verifyPresent_EventTitleHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMassImmEvent [SDLHeaderLabel]";
if (verifyPresent_SDLHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMassImmEvent [EventDateHeaderLabel]";
if (verifyPresent_EventDateHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMassImmEvent [NoOfClientsHeaderLabel]";
if (verifyPresent_NoOfClientsHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMassImmEvent [SelectEventRadioButton]";
if (verifyPresent_SelectEventRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMassImmEvent [EventParameterLabel]";
if (verifyPresent_EventParameterLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMassImmEvent [EventRowWebElement]";
if (verifyPresent_EventRowWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMassImmEvent [EventInfoHeaderLabel]";
if (verifyPresent_EventInfoHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
