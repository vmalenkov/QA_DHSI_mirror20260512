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

public class SpecifyAgents extends  pageObjects.BasePage {

public static final String PAGE = "REACT.SpecifyAgents";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_REACTIMM.json";

@SearchWith (inPage = SpecifyAgents.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateAdministeredTextBox")
private WebElement DateAdministeredTextBox;

@SearchWith (inPage = SpecifyAgents.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddAgentButton")
private WebElement AddAgentButton;

@SearchWith (inPage = SpecifyAgents.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizingAgentTextBox")
private WebElement ImmunizingAgentTextBox;

@SearchWith (inPage = SpecifyAgents.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizingAgentButton")
private WebElement ImmunizingAgentButton;

@SearchWith (inPage = SpecifyAgents.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizingAgentList")
private WebElement ImmunizingAgentList;

@SearchWith (inPage = SpecifyAgents.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TradeNameTextBox")
private WebElement TradeNameTextBox;

@SearchWith (inPage = SpecifyAgents.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNumberTextBox")
private WebElement LotNumberTextBox;

@SearchWith (inPage = SpecifyAgents.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNumberButton")
private WebElement LotNumberButton;

@SearchWith (inPage = SpecifyAgents.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNumberList")
private WebElement LotNumberList;

@SearchWith (inPage = SpecifyAgents.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HoldingPointTextBox")
private WebElement HoldingPointTextBox;

@SearchWith (inPage = SpecifyAgents.PAGE, locatorsFile = ObjectRepositoryJSON, name = "holdingPointLocationTextBox")
private WebElement holdingPointLocationTextBox;

@SearchWith (inPage = SpecifyAgents.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

@SearchWith (inPage = SpecifyAgents.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AcceptButton")
private WebElement AcceptButton;

public void fill_DateAdministeredTextBox(String expectedValue, long millis) throws Exception {
DateAdministeredTextBox.clear();
if(expectedValue.trim().length()>0){
DateAdministeredTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateAdministeredTextBox(Properties properties){
DateAdministeredTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateAdministeredTextBox(Properties properties){
DateAdministeredTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateAdministeredTextBox(){
return DateAdministeredTextBox.getAttribute("value");
}

public void assertText_DateAdministeredTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateAdministeredTextBox.getText());
}

public boolean verifyText_DateAdministeredTextBox(String expectedValue){
if(DateAdministeredTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateAdministeredTextBox(String attributeName, String expectedValue){
if(DateAdministeredTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateAdministeredTextBox(WebDriver driver, Properties properties){
if (getElement_DateAdministeredTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SpecifyAgents.PAGE, "DateAdministeredTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateAdministeredTextBox(driver, properties)==null) return null;
}
DateAdministeredTextBox.isDisplayed();
return DateAdministeredTextBox;
}

public WebElement verifyEnabled_DateAdministeredTextBox(Properties properties) throws Exception {
try{
DateAdministeredTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateAdministeredTextBox.isEnabled()) {
throw new Exception("DateAdministeredTextBox is not Enabled");
}
return DateAdministeredTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateAdministeredTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SpecifyAgents.PAGE, "DateAdministeredTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateAdministeredTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateAdministeredTextBox).perform();
DateAdministeredTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAgentButton(Properties properties){
AddAgentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAgentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddAgentButton).click(AddAgentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAgentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddAgentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddAgentButton(String attributeName, String expectedValue){
if(AddAgentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddAgentButton(WebDriver driver, Properties properties){
if (getElement_AddAgentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SpecifyAgents.PAGE, "AddAgentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddAgentButton(driver, properties)==null) return null;
}
AddAgentButton.isDisplayed();
return AddAgentButton;
}

public WebElement verifyEnabled_AddAgentButton(Properties properties) throws Exception {
try{
AddAgentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddAgentButton.isEnabled()) {
throw new Exception("AddAgentButton is not Enabled");
}
return AddAgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddAgentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SpecifyAgents.PAGE, "AddAgentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_ImmunizingAgentTextBox(String expectedValue, long millis) throws Exception {
ImmunizingAgentTextBox.clear();
if(expectedValue.trim().length()>0){
ImmunizingAgentTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ImmunizingAgentTextBox(Properties properties){
ImmunizingAgentTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizingAgentTextBox(Properties properties){
ImmunizingAgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizingAgentTextBox(){
return ImmunizingAgentTextBox.getAttribute("value");
}

public void assertText_ImmunizingAgentTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizingAgentTextBox.getText());
}

public boolean verifyText_ImmunizingAgentTextBox(String expectedValue){
if(ImmunizingAgentTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizingAgentTextBox(String attributeName, String expectedValue){
if(ImmunizingAgentTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizingAgentTextBox(WebDriver driver, Properties properties){
if (getElement_ImmunizingAgentTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SpecifyAgents.PAGE, "ImmunizingAgentTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizingAgentTextBox(driver, properties)==null) return null;
}
ImmunizingAgentTextBox.isDisplayed();
return ImmunizingAgentTextBox;
}

public WebElement verifyEnabled_ImmunizingAgentTextBox(Properties properties) throws Exception {
try{
ImmunizingAgentTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizingAgentTextBox.isEnabled()) {
throw new Exception("ImmunizingAgentTextBox is not Enabled");
}
return ImmunizingAgentTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizingAgentTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SpecifyAgents.PAGE, "ImmunizingAgentTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizingAgentTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizingAgentTextBox).perform();
ImmunizingAgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizingAgentButton(Properties properties){
ImmunizingAgentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizingAgentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizingAgentButton).click(ImmunizingAgentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizingAgentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizingAgentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ImmunizingAgentButton(String attributeName, String expectedValue){
if(ImmunizingAgentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizingAgentButton(WebDriver driver, Properties properties){
if (getElement_ImmunizingAgentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SpecifyAgents.PAGE, "ImmunizingAgentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizingAgentButton(driver, properties)==null) return null;
}
ImmunizingAgentButton.isDisplayed();
return ImmunizingAgentButton;
}

public WebElement verifyEnabled_ImmunizingAgentButton(Properties properties) throws Exception {
try{
ImmunizingAgentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizingAgentButton.isEnabled()) {
throw new Exception("ImmunizingAgentButton is not Enabled");
}
return ImmunizingAgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizingAgentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SpecifyAgents.PAGE, "ImmunizingAgentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_ImmunizingAgentList(String attributeName, String expectedValue){
if(ImmunizingAgentList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizingAgentList(WebDriver driver, Properties properties){
if (getElement_ImmunizingAgentList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SpecifyAgents.PAGE, "ImmunizingAgentList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizingAgentList(driver, properties)==null) return null;
}
ImmunizingAgentList.isDisplayed();
return ImmunizingAgentList;
}

public WebElement verifyEnabled_ImmunizingAgentList(Properties properties) throws Exception {
try{
ImmunizingAgentList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizingAgentList.isEnabled()) {
throw new Exception("ImmunizingAgentList is not Enabled");
}
return ImmunizingAgentList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizingAgentList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SpecifyAgents.PAGE, "ImmunizingAgentList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ImmunizingAgentList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = ImmunizingAgentList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_ImmunizingAgentList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = ImmunizingAgentList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_TradeNameTextBox(String expectedValue, long millis) throws Exception {
TradeNameTextBox.clear();
if(expectedValue.trim().length()>0){
TradeNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_TradeNameTextBox(Properties properties){
TradeNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TradeNameTextBox(Properties properties){
TradeNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TradeNameTextBox(){
return TradeNameTextBox.getAttribute("value");
}

public void assertText_TradeNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, TradeNameTextBox.getText());
}

public boolean verifyText_TradeNameTextBox(String expectedValue){
if(TradeNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TradeNameTextBox(String attributeName, String expectedValue){
if(TradeNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TradeNameTextBox(WebDriver driver, Properties properties){
if (getElement_TradeNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SpecifyAgents.PAGE, "TradeNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TradeNameTextBox(driver, properties)==null) return null;
}
TradeNameTextBox.isDisplayed();
return TradeNameTextBox;
}

public WebElement verifyEnabled_TradeNameTextBox(Properties properties) throws Exception {
try{
TradeNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TradeNameTextBox.isEnabled()) {
throw new Exception("TradeNameTextBox is not Enabled");
}
return TradeNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TradeNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SpecifyAgents.PAGE, "TradeNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TradeNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TradeNameTextBox).perform();
TradeNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_LotNumberTextBox(String expectedValue, long millis) throws Exception {
LotNumberTextBox.clear();
if(expectedValue.trim().length()>0){
LotNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LotNumberTextBox(Properties properties){
LotNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberTextBox(Properties properties){
LotNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LotNumberTextBox(){
return LotNumberTextBox.getAttribute("value");
}

public void assertText_LotNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LotNumberTextBox.getText());
}

public boolean verifyText_LotNumberTextBox(String expectedValue){
if(LotNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LotNumberTextBox(String attributeName, String expectedValue){
if(LotNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotNumberTextBox(WebDriver driver, Properties properties){
if (getElement_LotNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SpecifyAgents.PAGE, "LotNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LotNumberTextBox(driver, properties)==null) return null;
}
LotNumberTextBox.isDisplayed();
return LotNumberTextBox;
}

public WebElement verifyEnabled_LotNumberTextBox(Properties properties) throws Exception {
try{
LotNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LotNumberTextBox.isEnabled()) {
throw new Exception("LotNumberTextBox is not Enabled");
}
return LotNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SpecifyAgents.PAGE, "LotNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LotNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberTextBox).perform();
LotNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberButton(Properties properties){
LotNumberButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberButton).click(LotNumberButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LotNumberButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LotNumberButton(String attributeName, String expectedValue){
if(LotNumberButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotNumberButton(WebDriver driver, Properties properties){
if (getElement_LotNumberButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SpecifyAgents.PAGE, "LotNumberButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LotNumberButton(driver, properties)==null) return null;
}
LotNumberButton.isDisplayed();
return LotNumberButton;
}

public WebElement verifyEnabled_LotNumberButton(Properties properties) throws Exception {
try{
LotNumberButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LotNumberButton.isEnabled()) {
throw new Exception("LotNumberButton is not Enabled");
}
return LotNumberButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotNumberButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SpecifyAgents.PAGE, "LotNumberButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_LotNumberList(String attributeName, String expectedValue){
if(LotNumberList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotNumberList(WebDriver driver, Properties properties){
if (getElement_LotNumberList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SpecifyAgents.PAGE, "LotNumberList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LotNumberList(driver, properties)==null) return null;
}
LotNumberList.isDisplayed();
return LotNumberList;
}

public WebElement verifyEnabled_LotNumberList(Properties properties) throws Exception {
try{
LotNumberList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LotNumberList.isEnabled()) {
throw new Exception("LotNumberList is not Enabled");
}
return LotNumberList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotNumberList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SpecifyAgents.PAGE, "LotNumberList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_LotNumberList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = LotNumberList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_LotNumberList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = LotNumberList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_HoldingPointTextBox(String expectedValue, long millis) throws Exception {
HoldingPointTextBox.clear();
if(expectedValue.trim().length()>0){
HoldingPointTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HoldingPointTextBox(Properties properties){
HoldingPointTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HoldingPointTextBox(Properties properties){
HoldingPointTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HoldingPointTextBox(){
return HoldingPointTextBox.getAttribute("value");
}

public void assertText_HoldingPointTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HoldingPointTextBox.getText());
}

public boolean verifyText_HoldingPointTextBox(String expectedValue){
if(HoldingPointTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HoldingPointTextBox(String attributeName, String expectedValue){
if(HoldingPointTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HoldingPointTextBox(WebDriver driver, Properties properties){
if (getElement_HoldingPointTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SpecifyAgents.PAGE, "HoldingPointTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HoldingPointTextBox(driver, properties)==null) return null;
}
HoldingPointTextBox.isDisplayed();
return HoldingPointTextBox;
}

public WebElement verifyEnabled_HoldingPointTextBox(Properties properties) throws Exception {
try{
HoldingPointTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HoldingPointTextBox.isEnabled()) {
throw new Exception("HoldingPointTextBox is not Enabled");
}
return HoldingPointTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HoldingPointTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SpecifyAgents.PAGE, "HoldingPointTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HoldingPointTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HoldingPointTextBox).perform();
HoldingPointTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_holdingPointLocationTextBox(String expectedValue, long millis) throws Exception {
holdingPointLocationTextBox.clear();
if(expectedValue.trim().length()>0){
holdingPointLocationTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_holdingPointLocationTextBox(Properties properties){
holdingPointLocationTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_holdingPointLocationTextBox(Properties properties){
holdingPointLocationTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_holdingPointLocationTextBox(){
return holdingPointLocationTextBox.getAttribute("value");
}

public void assertText_holdingPointLocationTextBox(String expectedValue){
Assert.assertEquals(expectedValue, holdingPointLocationTextBox.getText());
}

public boolean verifyText_holdingPointLocationTextBox(String expectedValue){
if(holdingPointLocationTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_holdingPointLocationTextBox(String attributeName, String expectedValue){
if(holdingPointLocationTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_holdingPointLocationTextBox(WebDriver driver, Properties properties){
if (getElement_holdingPointLocationTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SpecifyAgents.PAGE, "holdingPointLocationTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_holdingPointLocationTextBox(driver, properties)==null) return null;
}
holdingPointLocationTextBox.isDisplayed();
return holdingPointLocationTextBox;
}

public WebElement verifyEnabled_holdingPointLocationTextBox(Properties properties) throws Exception {
try{
holdingPointLocationTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!holdingPointLocationTextBox.isEnabled()) {
throw new Exception("holdingPointLocationTextBox is not Enabled");
}
return holdingPointLocationTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_holdingPointLocationTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SpecifyAgents.PAGE, "holdingPointLocationTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_holdingPointLocationTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(holdingPointLocationTextBox).perform();
holdingPointLocationTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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
ObjectRepository.updateRepository(SpecifyAgents.PAGE, "CancelButton");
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
return waitForObject(driver, properties, SpecifyAgents.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AcceptButton(Properties properties){
AcceptButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AcceptButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AcceptButton).click(AcceptButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AcceptButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AcceptButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AcceptButton(String attributeName, String expectedValue){
if(AcceptButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AcceptButton(WebDriver driver, Properties properties){
if (getElement_AcceptButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SpecifyAgents.PAGE, "AcceptButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AcceptButton(driver, properties)==null) return null;
}
AcceptButton.isDisplayed();
return AcceptButton;
}

public WebElement verifyEnabled_AcceptButton(Properties properties) throws Exception {
try{
AcceptButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AcceptButton.isEnabled()) {
throw new Exception("AcceptButton is not Enabled");
}
return AcceptButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AcceptButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SpecifyAgents.PAGE, "AcceptButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "SpecifyAgents [DateAdministeredTextBox]";
if (verifyPresent_DateAdministeredTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SpecifyAgents [AddAgentButton]";
if (verifyPresent_AddAgentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SpecifyAgents [ImmunizingAgentTextBox]";
if (verifyPresent_ImmunizingAgentTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SpecifyAgents [ImmunizingAgentButton]";
if (verifyPresent_ImmunizingAgentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SpecifyAgents [ImmunizingAgentList]";
if (verifyPresent_ImmunizingAgentList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SpecifyAgents [TradeNameTextBox]";
if (verifyPresent_TradeNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SpecifyAgents [LotNumberTextBox]";
if (verifyPresent_LotNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SpecifyAgents [LotNumberButton]";
if (verifyPresent_LotNumberButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SpecifyAgents [LotNumberList]";
if (verifyPresent_LotNumberList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SpecifyAgents [HoldingPointTextBox]";
if (verifyPresent_HoldingPointTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SpecifyAgents [holdingPointLocationTextBox]";
if (verifyPresent_holdingPointLocationTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SpecifyAgents [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SpecifyAgents [AcceptButton]";
if (verifyPresent_AcceptButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
