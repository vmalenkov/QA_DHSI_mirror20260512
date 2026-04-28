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

public class SelectMIEInvSummary extends  pageObjects.BasePage {

public static final String PAGE = "REACT.SelectMIEInvSummary";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_REACTIMM.json";

@SearchWith (inPage = SelectMIEInvSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EventNameLabel")
private WebElement EventNameLabel;

@SearchWith (inPage = SelectMIEInvSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SDLLabel")
private WebElement SDLLabel;

@SearchWith (inPage = SelectMIEInvSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgentHeaderLabel")
private WebElement AgentHeaderLabel;

@SearchWith (inPage = SelectMIEInvSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNumberHeaderLabel")
private WebElement LotNumberHeaderLabel;

@SearchWith (inPage = SelectMIEInvSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AvailableDosesHeaderLabel")
private WebElement AvailableDosesHeaderLabel;

@SearchWith (inPage = SelectMIEInvSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DosesAdministeredKnownClientHeaderLabel")
private WebElement DosesAdministeredKnownClientHeaderLabel;

@SearchWith (inPage = SelectMIEInvSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DosesWastedHeaderLabel")
private WebElement DosesWastedHeaderLabel;

@SearchWith (inPage = SelectMIEInvSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DosesAdministeredOtherDosesHeaderLabel")
private WebElement DosesAdministeredOtherDosesHeaderLabel;

@SearchWith (inPage = SelectMIEInvSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ExtraDosesFromVialHeaderLabel")
private WebElement ExtraDosesFromVialHeaderLabel;

@SearchWith (inPage = SelectMIEInvSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgentParameterLabel")
private WebElement AgentParameterLabel;

@SearchWith (inPage = SelectMIEInvSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgentRowWebElement")
private WebElement AgentRowWebElement;

@SearchWith (inPage = SelectMIEInvSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgentInfoHeaderLabel")
private WebElement AgentInfoHeaderLabel;

public void click_EventNameLabel(Properties properties){
EventNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventNameLabel).click(EventNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EventNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EventNameLabel(){
return EventNameLabel.getText();
}

public void assertText_EventNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, EventNameLabel.getText());
}

public boolean verifyText_EventNameLabel(String expectedValue){
if(EventNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EventNameLabel(String attributeName, String expectedValue){
if(EventNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EventNameLabel(WebDriver driver, Properties properties){
if (getElement_EventNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMIEInvSummary.PAGE, "EventNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EventNameLabel(driver, properties)==null) return null;
}
EventNameLabel.isDisplayed();
return EventNameLabel;
}

public WebElement verifyEnabled_EventNameLabel(Properties properties) throws Exception {
try{
EventNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EventNameLabel.isEnabled()) {
throw new Exception("EventNameLabel is not Enabled");
}
return EventNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMIEInvSummary.PAGE, "EventNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventNameLabel).perform();
EventNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SDLLabel(Properties properties){
SDLLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SDLLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SDLLabel).click(SDLLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SDLLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SDLLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SDLLabel(){
return SDLLabel.getText();
}

public void assertText_SDLLabel(String expectedValue){
Assert.assertEquals(expectedValue, SDLLabel.getText());
}

public boolean verifyText_SDLLabel(String expectedValue){
if(SDLLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SDLLabel(String attributeName, String expectedValue){
if(SDLLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SDLLabel(WebDriver driver, Properties properties){
if (getElement_SDLLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMIEInvSummary.PAGE, "SDLLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SDLLabel(driver, properties)==null) return null;
}
SDLLabel.isDisplayed();
return SDLLabel;
}

public WebElement verifyEnabled_SDLLabel(Properties properties) throws Exception {
try{
SDLLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SDLLabel.isEnabled()) {
throw new Exception("SDLLabel is not Enabled");
}
return SDLLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SDLLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMIEInvSummary.PAGE, "SDLLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SDLLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SDLLabel).perform();
SDLLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentHeaderLabel(Properties properties){
AgentHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentHeaderLabel).click(AgentHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AgentHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AgentHeaderLabel(){
return AgentHeaderLabel.getText();
}

public void assertText_AgentHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, AgentHeaderLabel.getText());
}

public boolean verifyText_AgentHeaderLabel(String expectedValue){
if(AgentHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AgentHeaderLabel(String attributeName, String expectedValue){
if(AgentHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgentHeaderLabel(WebDriver driver, Properties properties){
if (getElement_AgentHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMIEInvSummary.PAGE, "AgentHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AgentHeaderLabel(driver, properties)==null) return null;
}
AgentHeaderLabel.isDisplayed();
return AgentHeaderLabel;
}

public WebElement verifyEnabled_AgentHeaderLabel(Properties properties) throws Exception {
try{
AgentHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AgentHeaderLabel.isEnabled()) {
throw new Exception("AgentHeaderLabel is not Enabled");
}
return AgentHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgentHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMIEInvSummary.PAGE, "AgentHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AgentHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentHeaderLabel).perform();
AgentHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberHeaderLabel(Properties properties){
LotNumberHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberHeaderLabel).click(LotNumberHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LotNumberHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LotNumberHeaderLabel(){
return LotNumberHeaderLabel.getText();
}

public void assertText_LotNumberHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, LotNumberHeaderLabel.getText());
}

public boolean verifyText_LotNumberHeaderLabel(String expectedValue){
if(LotNumberHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LotNumberHeaderLabel(String attributeName, String expectedValue){
if(LotNumberHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotNumberHeaderLabel(WebDriver driver, Properties properties){
if (getElement_LotNumberHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMIEInvSummary.PAGE, "LotNumberHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LotNumberHeaderLabel(driver, properties)==null) return null;
}
LotNumberHeaderLabel.isDisplayed();
return LotNumberHeaderLabel;
}

public WebElement verifyEnabled_LotNumberHeaderLabel(Properties properties) throws Exception {
try{
LotNumberHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LotNumberHeaderLabel.isEnabled()) {
throw new Exception("LotNumberHeaderLabel is not Enabled");
}
return LotNumberHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotNumberHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMIEInvSummary.PAGE, "LotNumberHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LotNumberHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberHeaderLabel).perform();
LotNumberHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AvailableDosesHeaderLabel(Properties properties){
AvailableDosesHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AvailableDosesHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AvailableDosesHeaderLabel).click(AvailableDosesHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AvailableDosesHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AvailableDosesHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AvailableDosesHeaderLabel(){
return AvailableDosesHeaderLabel.getText();
}

public void assertText_AvailableDosesHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, AvailableDosesHeaderLabel.getText());
}

public boolean verifyText_AvailableDosesHeaderLabel(String expectedValue){
if(AvailableDosesHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AvailableDosesHeaderLabel(String attributeName, String expectedValue){
if(AvailableDosesHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AvailableDosesHeaderLabel(WebDriver driver, Properties properties){
if (getElement_AvailableDosesHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMIEInvSummary.PAGE, "AvailableDosesHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AvailableDosesHeaderLabel(driver, properties)==null) return null;
}
AvailableDosesHeaderLabel.isDisplayed();
return AvailableDosesHeaderLabel;
}

public WebElement verifyEnabled_AvailableDosesHeaderLabel(Properties properties) throws Exception {
try{
AvailableDosesHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AvailableDosesHeaderLabel.isEnabled()) {
throw new Exception("AvailableDosesHeaderLabel is not Enabled");
}
return AvailableDosesHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AvailableDosesHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMIEInvSummary.PAGE, "AvailableDosesHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AvailableDosesHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AvailableDosesHeaderLabel).perform();
AvailableDosesHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DosesAdministeredKnownClientHeaderLabel(Properties properties){
DosesAdministeredKnownClientHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DosesAdministeredKnownClientHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DosesAdministeredKnownClientHeaderLabel).click(DosesAdministeredKnownClientHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DosesAdministeredKnownClientHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DosesAdministeredKnownClientHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DosesAdministeredKnownClientHeaderLabel(){
return DosesAdministeredKnownClientHeaderLabel.getText();
}

public void assertText_DosesAdministeredKnownClientHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, DosesAdministeredKnownClientHeaderLabel.getText());
}

public boolean verifyText_DosesAdministeredKnownClientHeaderLabel(String expectedValue){
if(DosesAdministeredKnownClientHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DosesAdministeredKnownClientHeaderLabel(String attributeName, String expectedValue){
if(DosesAdministeredKnownClientHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DosesAdministeredKnownClientHeaderLabel(WebDriver driver, Properties properties){
if (getElement_DosesAdministeredKnownClientHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMIEInvSummary.PAGE, "DosesAdministeredKnownClientHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DosesAdministeredKnownClientHeaderLabel(driver, properties)==null) return null;
}
DosesAdministeredKnownClientHeaderLabel.isDisplayed();
return DosesAdministeredKnownClientHeaderLabel;
}

public WebElement verifyEnabled_DosesAdministeredKnownClientHeaderLabel(Properties properties) throws Exception {
try{
DosesAdministeredKnownClientHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DosesAdministeredKnownClientHeaderLabel.isEnabled()) {
throw new Exception("DosesAdministeredKnownClientHeaderLabel is not Enabled");
}
return DosesAdministeredKnownClientHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DosesAdministeredKnownClientHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMIEInvSummary.PAGE, "DosesAdministeredKnownClientHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DosesAdministeredKnownClientHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DosesAdministeredKnownClientHeaderLabel).perform();
DosesAdministeredKnownClientHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DosesWastedHeaderLabel(Properties properties){
DosesWastedHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DosesWastedHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DosesWastedHeaderLabel).click(DosesWastedHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DosesWastedHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DosesWastedHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DosesWastedHeaderLabel(){
return DosesWastedHeaderLabel.getText();
}

public void assertText_DosesWastedHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, DosesWastedHeaderLabel.getText());
}

public boolean verifyText_DosesWastedHeaderLabel(String expectedValue){
if(DosesWastedHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DosesWastedHeaderLabel(String attributeName, String expectedValue){
if(DosesWastedHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DosesWastedHeaderLabel(WebDriver driver, Properties properties){
if (getElement_DosesWastedHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMIEInvSummary.PAGE, "DosesWastedHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DosesWastedHeaderLabel(driver, properties)==null) return null;
}
DosesWastedHeaderLabel.isDisplayed();
return DosesWastedHeaderLabel;
}

public WebElement verifyEnabled_DosesWastedHeaderLabel(Properties properties) throws Exception {
try{
DosesWastedHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DosesWastedHeaderLabel.isEnabled()) {
throw new Exception("DosesWastedHeaderLabel is not Enabled");
}
return DosesWastedHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DosesWastedHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMIEInvSummary.PAGE, "DosesWastedHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DosesWastedHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DosesWastedHeaderLabel).perform();
DosesWastedHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DosesAdministeredOtherDosesHeaderLabel(Properties properties){
DosesAdministeredOtherDosesHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DosesAdministeredOtherDosesHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DosesAdministeredOtherDosesHeaderLabel).click(DosesAdministeredOtherDosesHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DosesAdministeredOtherDosesHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DosesAdministeredOtherDosesHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DosesAdministeredOtherDosesHeaderLabel(){
return DosesAdministeredOtherDosesHeaderLabel.getText();
}

public void assertText_DosesAdministeredOtherDosesHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, DosesAdministeredOtherDosesHeaderLabel.getText());
}

public boolean verifyText_DosesAdministeredOtherDosesHeaderLabel(String expectedValue){
if(DosesAdministeredOtherDosesHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DosesAdministeredOtherDosesHeaderLabel(String attributeName, String expectedValue){
if(DosesAdministeredOtherDosesHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DosesAdministeredOtherDosesHeaderLabel(WebDriver driver, Properties properties){
if (getElement_DosesAdministeredOtherDosesHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMIEInvSummary.PAGE, "DosesAdministeredOtherDosesHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DosesAdministeredOtherDosesHeaderLabel(driver, properties)==null) return null;
}
DosesAdministeredOtherDosesHeaderLabel.isDisplayed();
return DosesAdministeredOtherDosesHeaderLabel;
}

public WebElement verifyEnabled_DosesAdministeredOtherDosesHeaderLabel(Properties properties) throws Exception {
try{
DosesAdministeredOtherDosesHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DosesAdministeredOtherDosesHeaderLabel.isEnabled()) {
throw new Exception("DosesAdministeredOtherDosesHeaderLabel is not Enabled");
}
return DosesAdministeredOtherDosesHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DosesAdministeredOtherDosesHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMIEInvSummary.PAGE, "DosesAdministeredOtherDosesHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DosesAdministeredOtherDosesHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DosesAdministeredOtherDosesHeaderLabel).perform();
DosesAdministeredOtherDosesHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExtraDosesFromVialHeaderLabel(Properties properties){
ExtraDosesFromVialHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExtraDosesFromVialHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExtraDosesFromVialHeaderLabel).click(ExtraDosesFromVialHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExtraDosesFromVialHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ExtraDosesFromVialHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ExtraDosesFromVialHeaderLabel(){
return ExtraDosesFromVialHeaderLabel.getText();
}

public void assertText_ExtraDosesFromVialHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, ExtraDosesFromVialHeaderLabel.getText());
}

public boolean verifyText_ExtraDosesFromVialHeaderLabel(String expectedValue){
if(ExtraDosesFromVialHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ExtraDosesFromVialHeaderLabel(String attributeName, String expectedValue){
if(ExtraDosesFromVialHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExtraDosesFromVialHeaderLabel(WebDriver driver, Properties properties){
if (getElement_ExtraDosesFromVialHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMIEInvSummary.PAGE, "ExtraDosesFromVialHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ExtraDosesFromVialHeaderLabel(driver, properties)==null) return null;
}
ExtraDosesFromVialHeaderLabel.isDisplayed();
return ExtraDosesFromVialHeaderLabel;
}

public WebElement verifyEnabled_ExtraDosesFromVialHeaderLabel(Properties properties) throws Exception {
try{
ExtraDosesFromVialHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ExtraDosesFromVialHeaderLabel.isEnabled()) {
throw new Exception("ExtraDosesFromVialHeaderLabel is not Enabled");
}
return ExtraDosesFromVialHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExtraDosesFromVialHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMIEInvSummary.PAGE, "ExtraDosesFromVialHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ExtraDosesFromVialHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExtraDosesFromVialHeaderLabel).perform();
ExtraDosesFromVialHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentParameterLabel(Properties properties){
AgentParameterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentParameterLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentParameterLabel).click(AgentParameterLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentParameterLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AgentParameterLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AgentParameterLabel(){
return AgentParameterLabel.getText();
}

public void assertText_AgentParameterLabel(String expectedValue){
Assert.assertEquals(expectedValue, AgentParameterLabel.getText());
}

public boolean verifyText_AgentParameterLabel(String expectedValue){
if(AgentParameterLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AgentParameterLabel(String attributeName, String expectedValue){
if(AgentParameterLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgentParameterLabel(WebDriver driver, Properties properties){
if (getElement_AgentParameterLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMIEInvSummary.PAGE, "AgentParameterLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AgentParameterLabel(driver, properties)==null) return null;
}
AgentParameterLabel.isDisplayed();
return AgentParameterLabel;
}

public WebElement verifyEnabled_AgentParameterLabel(Properties properties) throws Exception {
try{
AgentParameterLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AgentParameterLabel.isEnabled()) {
throw new Exception("AgentParameterLabel is not Enabled");
}
return AgentParameterLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgentParameterLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMIEInvSummary.PAGE, "AgentParameterLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AgentParameterLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentParameterLabel).perform();
AgentParameterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentRowWebElement(Properties properties){
AgentRowWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AgentRowWebElement(){
return AgentRowWebElement.getText();
}

public void assertText_AgentRowWebElement(String expectedValue){
Assert.assertEquals(expectedValue, AgentRowWebElement.getText());
}

public boolean verifyText_AgentRowWebElement(String expectedValue){
if(AgentRowWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AgentRowWebElement(String attributeName, String expectedValue){
if(AgentRowWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgentRowWebElement(WebDriver driver, Properties properties){
if (getElement_AgentRowWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMIEInvSummary.PAGE, "AgentRowWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AgentRowWebElement(driver, properties)==null) return null;
}
AgentRowWebElement.isDisplayed();
return AgentRowWebElement;
}

public WebElement verifyEnabled_AgentRowWebElement(Properties properties) throws Exception {
try{
AgentRowWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AgentRowWebElement.isEnabled()) {
throw new Exception("AgentRowWebElement is not Enabled");
}
return AgentRowWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgentRowWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMIEInvSummary.PAGE, "AgentRowWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AgentInfoHeaderLabel(Properties properties){
AgentInfoHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentInfoHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentInfoHeaderLabel).click(AgentInfoHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentInfoHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AgentInfoHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AgentInfoHeaderLabel(){
return AgentInfoHeaderLabel.getText();
}

public void assertText_AgentInfoHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, AgentInfoHeaderLabel.getText());
}

public boolean verifyText_AgentInfoHeaderLabel(String expectedValue){
if(AgentInfoHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AgentInfoHeaderLabel(String attributeName, String expectedValue){
if(AgentInfoHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgentInfoHeaderLabel(WebDriver driver, Properties properties){
if (getElement_AgentInfoHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectMIEInvSummary.PAGE, "AgentInfoHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AgentInfoHeaderLabel(driver, properties)==null) return null;
}
AgentInfoHeaderLabel.isDisplayed();
return AgentInfoHeaderLabel;
}

public WebElement verifyEnabled_AgentInfoHeaderLabel(Properties properties) throws Exception {
try{
AgentInfoHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AgentInfoHeaderLabel.isEnabled()) {
throw new Exception("AgentInfoHeaderLabel is not Enabled");
}
return AgentInfoHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgentInfoHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectMIEInvSummary.PAGE, "AgentInfoHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AgentInfoHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentInfoHeaderLabel).perform();
AgentInfoHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "SelectMIEInvSummary [EventNameLabel]";
if (verifyPresent_EventNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMIEInvSummary [SDLLabel]";
if (verifyPresent_SDLLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMIEInvSummary [AgentHeaderLabel]";
if (verifyPresent_AgentHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMIEInvSummary [LotNumberHeaderLabel]";
if (verifyPresent_LotNumberHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMIEInvSummary [AvailableDosesHeaderLabel]";
if (verifyPresent_AvailableDosesHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMIEInvSummary [DosesAdministeredKnownClientHeaderLabel]";
if (verifyPresent_DosesAdministeredKnownClientHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMIEInvSummary [DosesWastedHeaderLabel]";
if (verifyPresent_DosesWastedHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMIEInvSummary [DosesAdministeredOtherDosesHeaderLabel]";
if (verifyPresent_DosesAdministeredOtherDosesHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMIEInvSummary [ExtraDosesFromVialHeaderLabel]";
if (verifyPresent_ExtraDosesFromVialHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMIEInvSummary [AgentParameterLabel]";
if (verifyPresent_AgentParameterLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMIEInvSummary [AgentRowWebElement]";
if (verifyPresent_AgentRowWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectMIEInvSummary [AgentInfoHeaderLabel]";
if (verifyPresent_AgentInfoHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
