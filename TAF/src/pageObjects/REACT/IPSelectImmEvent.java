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

public class IPSelectImmEvent extends  pageObjects.BasePage {

public static final String PAGE = "REACT.IPSelectImmEvent";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_REACTIMM.json";

@SearchWith (inPage = IPSelectImmEvent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizeClientRadioButton")
private WebElement ImmunizeClientRadioButton;

@SearchWith (inPage = IPSelectImmEvent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmClientMIERadioButton")
private WebElement ImmClientMIERadioButton;

@SearchWith (inPage = IPSelectImmEvent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectMIETitleLabel")
private WebElement SelectMIETitleLabel;

@SearchWith (inPage = IPSelectImmEvent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EventSelectRadioButton")
private WebElement EventSelectRadioButton;

@SearchWith (inPage = IPSelectImmEvent.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EventParameterLabel")
private WebElement EventParameterLabel;

public boolean verifyAttribute_ImmunizeClientRadioButton(String attributeName, String expectedValue){
if(ImmunizeClientRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizeClientRadioButton(WebDriver driver, Properties properties){
if (getElement_ImmunizeClientRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IPSelectImmEvent.PAGE, "ImmunizeClientRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizeClientRadioButton(driver, properties)==null) return null;
}
ImmunizeClientRadioButton.isDisplayed();
return ImmunizeClientRadioButton;
}

public WebElement verifyEnabled_ImmunizeClientRadioButton(Properties properties) throws Exception {
try{
ImmunizeClientRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizeClientRadioButton.isEnabled()) {
throw new Exception("ImmunizeClientRadioButton is not Enabled");
}
return ImmunizeClientRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizeClientRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IPSelectImmEvent.PAGE, "ImmunizeClientRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ImmunizeClientRadioButton(Properties properties){
if(!ImmunizeClientRadioButton.isSelected()){
ImmunizeClientRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ImmunizeClientRadioButton(){
return ImmunizeClientRadioButton.isSelected();
}

public boolean verifyAttribute_ImmClientMIERadioButton(String attributeName, String expectedValue){
if(ImmClientMIERadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmClientMIERadioButton(WebDriver driver, Properties properties){
if (getElement_ImmClientMIERadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IPSelectImmEvent.PAGE, "ImmClientMIERadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmClientMIERadioButton(driver, properties)==null) return null;
}
ImmClientMIERadioButton.isDisplayed();
return ImmClientMIERadioButton;
}

public WebElement verifyEnabled_ImmClientMIERadioButton(Properties properties) throws Exception {
try{
ImmClientMIERadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmClientMIERadioButton.isEnabled()) {
throw new Exception("ImmClientMIERadioButton is not Enabled");
}
return ImmClientMIERadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmClientMIERadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IPSelectImmEvent.PAGE, "ImmClientMIERadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ImmClientMIERadioButton(Properties properties){
if(!ImmClientMIERadioButton.isSelected()){
ImmClientMIERadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ImmClientMIERadioButton(){
return ImmClientMIERadioButton.isSelected();
}

public void click_SelectMIETitleLabel(Properties properties){
SelectMIETitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectMIETitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SelectMIETitleLabel).click(SelectMIETitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectMIETitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SelectMIETitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SelectMIETitleLabel(){
return SelectMIETitleLabel.getText();
}

public void assertText_SelectMIETitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, SelectMIETitleLabel.getText());
}

public boolean verifyText_SelectMIETitleLabel(String expectedValue){
if(SelectMIETitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SelectMIETitleLabel(String attributeName, String expectedValue){
if(SelectMIETitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectMIETitleLabel(WebDriver driver, Properties properties){
if (getElement_SelectMIETitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IPSelectImmEvent.PAGE, "SelectMIETitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectMIETitleLabel(driver, properties)==null) return null;
}
SelectMIETitleLabel.isDisplayed();
return SelectMIETitleLabel;
}

public WebElement verifyEnabled_SelectMIETitleLabel(Properties properties) throws Exception {
try{
SelectMIETitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectMIETitleLabel.isEnabled()) {
throw new Exception("SelectMIETitleLabel is not Enabled");
}
return SelectMIETitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectMIETitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IPSelectImmEvent.PAGE, "SelectMIETitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SelectMIETitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SelectMIETitleLabel).perform();
SelectMIETitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EventSelectRadioButton(String attributeName, String expectedValue){
if(EventSelectRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EventSelectRadioButton(WebDriver driver, Properties properties){
if (getElement_EventSelectRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IPSelectImmEvent.PAGE, "EventSelectRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EventSelectRadioButton(driver, properties)==null) return null;
}
EventSelectRadioButton.isDisplayed();
return EventSelectRadioButton;
}

public WebElement verifyEnabled_EventSelectRadioButton(Properties properties) throws Exception {
try{
EventSelectRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EventSelectRadioButton.isEnabled()) {
throw new Exception("EventSelectRadioButton is not Enabled");
}
return EventSelectRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventSelectRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IPSelectImmEvent.PAGE, "EventSelectRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_EventSelectRadioButton(Properties properties){
if(!EventSelectRadioButton.isSelected()){
EventSelectRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_EventSelectRadioButton(){
return EventSelectRadioButton.isSelected();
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
ObjectRepository.updateRepository(IPSelectImmEvent.PAGE, "EventParameterLabel");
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
return waitForObject(driver, properties, IPSelectImmEvent.PAGE, "EventParameterLabel");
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
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "IPSelectImmEvent [ImmunizeClientRadioButton]";
if (verifyPresent_ImmunizeClientRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IPSelectImmEvent [ImmClientMIERadioButton]";
if (verifyPresent_ImmClientMIERadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
