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

public class OtherDose extends  pageObjects.BasePage {

public static final String PAGE = "REACT.OtherDose";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_REACTIMM.json";

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateHeaderLabel")
private WebElement DateHeaderLabel;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNumberHeaderLabel")
private WebElement LotNumberHeaderLabel;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizingAgentHeaderLabel")
private WebElement ImmunizingAgentHeaderLabel;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProviderHeaderLabel")
private WebElement ProviderHeaderLabel;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CommentHeaderLabel")
private WebElement CommentHeaderLabel;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NumberOfDosesHeaderLabel")
private WebElement NumberOfDosesHeaderLabel;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ActionHeaderLabel")
private WebElement ActionHeaderLabel;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DoseParameterLabel")
private WebElement DoseParameterLabel;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DoseRowWebElement")
private WebElement DoseRowWebElement;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DoseInfoHeaderLabel")
private WebElement DoseInfoHeaderLabel;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ActionButton")
private WebElement ActionButton;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddOtherDoseButton")
private WebElement AddOtherDoseButton;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddOtherDoseDateTextBox")
private WebElement AddOtherDoseDateTextBox;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddOtherDoseAgentTextBox")
private WebElement AddOtherDoseAgentTextBox;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddOtherDoseAgentButton")
private WebElement AddOtherDoseAgentButton;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddOtherDoseAgentList")
private WebElement AddOtherDoseAgentList;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddOtherDoseLotTextBox")
private WebElement AddOtherDoseLotTextBox;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddOtherDoseLotButton")
private WebElement AddOtherDoseLotButton;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddOtherDoseLotList")
private WebElement AddOtherDoseLotList;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddOtherDoseProviderTextBox")
private WebElement AddOtherDoseProviderTextBox;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddOtherDoseProviderButton")
private WebElement AddOtherDoseProviderButton;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddOtherDoseProviderList")
private WebElement AddOtherDoseProviderList;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddOtherDoseCommentTextBox")
private WebElement AddOtherDoseCommentTextBox;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddOtherDoseDoseTextBox")
private WebElement AddOtherDoseDoseTextBox;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddOtherDoseCancelButton")
private WebElement AddOtherDoseCancelButton;

@SearchWith (inPage = OtherDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddOtherDoseAcceptButton")
private WebElement AddOtherDoseAcceptButton;

public void click_DateHeaderLabel(Properties properties){
DateHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateHeaderLabel).click(DateHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DateHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateHeaderLabel(){
return DateHeaderLabel.getText();
}

public void assertText_DateHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, DateHeaderLabel.getText());
}

public boolean verifyText_DateHeaderLabel(String expectedValue){
if(DateHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateHeaderLabel(String attributeName, String expectedValue){
if(DateHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateHeaderLabel(WebDriver driver, Properties properties){
if (getElement_DateHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "DateHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateHeaderLabel(driver, properties)==null) return null;
}
DateHeaderLabel.isDisplayed();
return DateHeaderLabel;
}

public WebElement verifyEnabled_DateHeaderLabel(Properties properties) throws Exception {
try{
DateHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateHeaderLabel.isEnabled()) {
throw new Exception("DateHeaderLabel is not Enabled");
}
return DateHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "DateHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateHeaderLabel).perform();
DateHeaderLabel.click();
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
ObjectRepository.updateRepository(OtherDose.PAGE, "LotNumberHeaderLabel");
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
return waitForObject(driver, properties, OtherDose.PAGE, "LotNumberHeaderLabel");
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

public void click_ImmunizingAgentHeaderLabel(Properties properties){
ImmunizingAgentHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizingAgentHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizingAgentHeaderLabel).click(ImmunizingAgentHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizingAgentHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizingAgentHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizingAgentHeaderLabel(){
return ImmunizingAgentHeaderLabel.getText();
}

public void assertText_ImmunizingAgentHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizingAgentHeaderLabel.getText());
}

public boolean verifyText_ImmunizingAgentHeaderLabel(String expectedValue){
if(ImmunizingAgentHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizingAgentHeaderLabel(String attributeName, String expectedValue){
if(ImmunizingAgentHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizingAgentHeaderLabel(WebDriver driver, Properties properties){
if (getElement_ImmunizingAgentHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "ImmunizingAgentHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizingAgentHeaderLabel(driver, properties)==null) return null;
}
ImmunizingAgentHeaderLabel.isDisplayed();
return ImmunizingAgentHeaderLabel;
}

public WebElement verifyEnabled_ImmunizingAgentHeaderLabel(Properties properties) throws Exception {
try{
ImmunizingAgentHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizingAgentHeaderLabel.isEnabled()) {
throw new Exception("ImmunizingAgentHeaderLabel is not Enabled");
}
return ImmunizingAgentHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizingAgentHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "ImmunizingAgentHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizingAgentHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizingAgentHeaderLabel).perform();
ImmunizingAgentHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProviderHeaderLabel(Properties properties){
ProviderHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProviderHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProviderHeaderLabel).click(ProviderHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProviderHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProviderHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProviderHeaderLabel(){
return ProviderHeaderLabel.getText();
}

public void assertText_ProviderHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, ProviderHeaderLabel.getText());
}

public boolean verifyText_ProviderHeaderLabel(String expectedValue){
if(ProviderHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProviderHeaderLabel(String attributeName, String expectedValue){
if(ProviderHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProviderHeaderLabel(WebDriver driver, Properties properties){
if (getElement_ProviderHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "ProviderHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProviderHeaderLabel(driver, properties)==null) return null;
}
ProviderHeaderLabel.isDisplayed();
return ProviderHeaderLabel;
}

public WebElement verifyEnabled_ProviderHeaderLabel(Properties properties) throws Exception {
try{
ProviderHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProviderHeaderLabel.isEnabled()) {
throw new Exception("ProviderHeaderLabel is not Enabled");
}
return ProviderHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProviderHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "ProviderHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProviderHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProviderHeaderLabel).perform();
ProviderHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CommentHeaderLabel(Properties properties){
CommentHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CommentHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CommentHeaderLabel).click(CommentHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CommentHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CommentHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CommentHeaderLabel(){
return CommentHeaderLabel.getText();
}

public void assertText_CommentHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, CommentHeaderLabel.getText());
}

public boolean verifyText_CommentHeaderLabel(String expectedValue){
if(CommentHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CommentHeaderLabel(String attributeName, String expectedValue){
if(CommentHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CommentHeaderLabel(WebDriver driver, Properties properties){
if (getElement_CommentHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "CommentHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CommentHeaderLabel(driver, properties)==null) return null;
}
CommentHeaderLabel.isDisplayed();
return CommentHeaderLabel;
}

public WebElement verifyEnabled_CommentHeaderLabel(Properties properties) throws Exception {
try{
CommentHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CommentHeaderLabel.isEnabled()) {
throw new Exception("CommentHeaderLabel is not Enabled");
}
return CommentHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CommentHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "CommentHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CommentHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CommentHeaderLabel).perform();
CommentHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NumberOfDosesHeaderLabel(Properties properties){
NumberOfDosesHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NumberOfDosesHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NumberOfDosesHeaderLabel).click(NumberOfDosesHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NumberOfDosesHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NumberOfDosesHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NumberOfDosesHeaderLabel(){
return NumberOfDosesHeaderLabel.getText();
}

public void assertText_NumberOfDosesHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, NumberOfDosesHeaderLabel.getText());
}

public boolean verifyText_NumberOfDosesHeaderLabel(String expectedValue){
if(NumberOfDosesHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NumberOfDosesHeaderLabel(String attributeName, String expectedValue){
if(NumberOfDosesHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NumberOfDosesHeaderLabel(WebDriver driver, Properties properties){
if (getElement_NumberOfDosesHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "NumberOfDosesHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NumberOfDosesHeaderLabel(driver, properties)==null) return null;
}
NumberOfDosesHeaderLabel.isDisplayed();
return NumberOfDosesHeaderLabel;
}

public WebElement verifyEnabled_NumberOfDosesHeaderLabel(Properties properties) throws Exception {
try{
NumberOfDosesHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NumberOfDosesHeaderLabel.isEnabled()) {
throw new Exception("NumberOfDosesHeaderLabel is not Enabled");
}
return NumberOfDosesHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NumberOfDosesHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "NumberOfDosesHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NumberOfDosesHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NumberOfDosesHeaderLabel).perform();
NumberOfDosesHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ActionHeaderLabel(Properties properties){
ActionHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ActionHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ActionHeaderLabel).click(ActionHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ActionHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ActionHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ActionHeaderLabel(){
return ActionHeaderLabel.getText();
}

public void assertText_ActionHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, ActionHeaderLabel.getText());
}

public boolean verifyText_ActionHeaderLabel(String expectedValue){
if(ActionHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ActionHeaderLabel(String attributeName, String expectedValue){
if(ActionHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ActionHeaderLabel(WebDriver driver, Properties properties){
if (getElement_ActionHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "ActionHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ActionHeaderLabel(driver, properties)==null) return null;
}
ActionHeaderLabel.isDisplayed();
return ActionHeaderLabel;
}

public WebElement verifyEnabled_ActionHeaderLabel(Properties properties) throws Exception {
try{
ActionHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ActionHeaderLabel.isEnabled()) {
throw new Exception("ActionHeaderLabel is not Enabled");
}
return ActionHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ActionHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "ActionHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ActionHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ActionHeaderLabel).perform();
ActionHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DoseParameterLabel(Properties properties){
DoseParameterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DoseParameterLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DoseParameterLabel).click(DoseParameterLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DoseParameterLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DoseParameterLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DoseParameterLabel(){
return DoseParameterLabel.getText();
}

public void assertText_DoseParameterLabel(String expectedValue){
Assert.assertEquals(expectedValue, DoseParameterLabel.getText());
}

public boolean verifyText_DoseParameterLabel(String expectedValue){
if(DoseParameterLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DoseParameterLabel(String attributeName, String expectedValue){
if(DoseParameterLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DoseParameterLabel(WebDriver driver, Properties properties){
if (getElement_DoseParameterLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "DoseParameterLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DoseParameterLabel(driver, properties)==null) return null;
}
DoseParameterLabel.isDisplayed();
return DoseParameterLabel;
}

public WebElement verifyEnabled_DoseParameterLabel(Properties properties) throws Exception {
try{
DoseParameterLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DoseParameterLabel.isEnabled()) {
throw new Exception("DoseParameterLabel is not Enabled");
}
return DoseParameterLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DoseParameterLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "DoseParameterLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DoseParameterLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DoseParameterLabel).perform();
DoseParameterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DoseRowWebElement(Properties properties){
DoseRowWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DoseRowWebElement(){
return DoseRowWebElement.getText();
}

public void assertText_DoseRowWebElement(String expectedValue){
Assert.assertEquals(expectedValue, DoseRowWebElement.getText());
}

public boolean verifyText_DoseRowWebElement(String expectedValue){
if(DoseRowWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DoseRowWebElement(String attributeName, String expectedValue){
if(DoseRowWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DoseRowWebElement(WebDriver driver, Properties properties){
if (getElement_DoseRowWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "DoseRowWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DoseRowWebElement(driver, properties)==null) return null;
}
DoseRowWebElement.isDisplayed();
return DoseRowWebElement;
}

public WebElement verifyEnabled_DoseRowWebElement(Properties properties) throws Exception {
try{
DoseRowWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DoseRowWebElement.isEnabled()) {
throw new Exception("DoseRowWebElement is not Enabled");
}
return DoseRowWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DoseRowWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "DoseRowWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DoseInfoHeaderLabel(Properties properties){
DoseInfoHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DoseInfoHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DoseInfoHeaderLabel).click(DoseInfoHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DoseInfoHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DoseInfoHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DoseInfoHeaderLabel(){
return DoseInfoHeaderLabel.getText();
}

public void assertText_DoseInfoHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, DoseInfoHeaderLabel.getText());
}

public boolean verifyText_DoseInfoHeaderLabel(String expectedValue){
if(DoseInfoHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DoseInfoHeaderLabel(String attributeName, String expectedValue){
if(DoseInfoHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DoseInfoHeaderLabel(WebDriver driver, Properties properties){
if (getElement_DoseInfoHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "DoseInfoHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DoseInfoHeaderLabel(driver, properties)==null) return null;
}
DoseInfoHeaderLabel.isDisplayed();
return DoseInfoHeaderLabel;
}

public WebElement verifyEnabled_DoseInfoHeaderLabel(Properties properties) throws Exception {
try{
DoseInfoHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DoseInfoHeaderLabel.isEnabled()) {
throw new Exception("DoseInfoHeaderLabel is not Enabled");
}
return DoseInfoHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DoseInfoHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "DoseInfoHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DoseInfoHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DoseInfoHeaderLabel).perform();
DoseInfoHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ActionButton(Properties properties){
ActionButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ActionButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ActionButton).click(ActionButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ActionButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ActionButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ActionButton(String attributeName, String expectedValue){
if(ActionButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ActionButton(WebDriver driver, Properties properties){
if (getElement_ActionButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "ActionButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ActionButton(driver, properties)==null) return null;
}
ActionButton.isDisplayed();
return ActionButton;
}

public WebElement verifyEnabled_ActionButton(Properties properties) throws Exception {
try{
ActionButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ActionButton.isEnabled()) {
throw new Exception("ActionButton is not Enabled");
}
return ActionButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ActionButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "ActionButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddOtherDoseButton(Properties properties){
AddOtherDoseButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddOtherDoseButton).click(AddOtherDoseButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddOtherDoseButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddOtherDoseButton(String attributeName, String expectedValue){
if(AddOtherDoseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOtherDoseButton(WebDriver driver, Properties properties){
if (getElement_AddOtherDoseButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "AddOtherDoseButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddOtherDoseButton(driver, properties)==null) return null;
}
AddOtherDoseButton.isDisplayed();
return AddOtherDoseButton;
}

public WebElement verifyEnabled_AddOtherDoseButton(Properties properties) throws Exception {
try{
AddOtherDoseButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddOtherDoseButton.isEnabled()) {
throw new Exception("AddOtherDoseButton is not Enabled");
}
return AddOtherDoseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOtherDoseButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "AddOtherDoseButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_AddOtherDoseDateTextBox(String expectedValue, long millis) throws Exception {
AddOtherDoseDateTextBox.clear();
if(expectedValue.trim().length()>0){
AddOtherDoseDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddOtherDoseDateTextBox(Properties properties){
AddOtherDoseDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseDateTextBox(Properties properties){
AddOtherDoseDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddOtherDoseDateTextBox(){
return AddOtherDoseDateTextBox.getAttribute("value");
}

public void assertText_AddOtherDoseDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddOtherDoseDateTextBox.getText());
}

public boolean verifyText_AddOtherDoseDateTextBox(String expectedValue){
if(AddOtherDoseDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddOtherDoseDateTextBox(String attributeName, String expectedValue){
if(AddOtherDoseDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOtherDoseDateTextBox(WebDriver driver, Properties properties){
if (getElement_AddOtherDoseDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "AddOtherDoseDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddOtherDoseDateTextBox(driver, properties)==null) return null;
}
AddOtherDoseDateTextBox.isDisplayed();
return AddOtherDoseDateTextBox;
}

public WebElement verifyEnabled_AddOtherDoseDateTextBox(Properties properties) throws Exception {
try{
AddOtherDoseDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddOtherDoseDateTextBox.isEnabled()) {
throw new Exception("AddOtherDoseDateTextBox is not Enabled");
}
return AddOtherDoseDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOtherDoseDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "AddOtherDoseDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddOtherDoseDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddOtherDoseDateTextBox).perform();
AddOtherDoseDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AddOtherDoseAgentTextBox(String expectedValue, long millis) throws Exception {
AddOtherDoseAgentTextBox.clear();
if(expectedValue.trim().length()>0){
AddOtherDoseAgentTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddOtherDoseAgentTextBox(Properties properties){
AddOtherDoseAgentTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseAgentTextBox(Properties properties){
AddOtherDoseAgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddOtherDoseAgentTextBox(){
return AddOtherDoseAgentTextBox.getAttribute("value");
}

public void assertText_AddOtherDoseAgentTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddOtherDoseAgentTextBox.getText());
}

public boolean verifyText_AddOtherDoseAgentTextBox(String expectedValue){
if(AddOtherDoseAgentTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddOtherDoseAgentTextBox(String attributeName, String expectedValue){
if(AddOtherDoseAgentTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOtherDoseAgentTextBox(WebDriver driver, Properties properties){
if (getElement_AddOtherDoseAgentTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "AddOtherDoseAgentTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddOtherDoseAgentTextBox(driver, properties)==null) return null;
}
AddOtherDoseAgentTextBox.isDisplayed();
return AddOtherDoseAgentTextBox;
}

public WebElement verifyEnabled_AddOtherDoseAgentTextBox(Properties properties) throws Exception {
try{
AddOtherDoseAgentTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddOtherDoseAgentTextBox.isEnabled()) {
throw new Exception("AddOtherDoseAgentTextBox is not Enabled");
}
return AddOtherDoseAgentTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOtherDoseAgentTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "AddOtherDoseAgentTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddOtherDoseAgentTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddOtherDoseAgentTextBox).perform();
AddOtherDoseAgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseAgentButton(Properties properties){
AddOtherDoseAgentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseAgentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddOtherDoseAgentButton).click(AddOtherDoseAgentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseAgentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddOtherDoseAgentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddOtherDoseAgentButton(String attributeName, String expectedValue){
if(AddOtherDoseAgentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOtherDoseAgentButton(WebDriver driver, Properties properties){
if (getElement_AddOtherDoseAgentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "AddOtherDoseAgentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddOtherDoseAgentButton(driver, properties)==null) return null;
}
AddOtherDoseAgentButton.isDisplayed();
return AddOtherDoseAgentButton;
}

public WebElement verifyEnabled_AddOtherDoseAgentButton(Properties properties) throws Exception {
try{
AddOtherDoseAgentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddOtherDoseAgentButton.isEnabled()) {
throw new Exception("AddOtherDoseAgentButton is not Enabled");
}
return AddOtherDoseAgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOtherDoseAgentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "AddOtherDoseAgentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_AddOtherDoseAgentList(String attributeName, String expectedValue){
if(AddOtherDoseAgentList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOtherDoseAgentList(WebDriver driver, Properties properties){
if (getElement_AddOtherDoseAgentList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "AddOtherDoseAgentList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddOtherDoseAgentList(driver, properties)==null) return null;
}
AddOtherDoseAgentList.isDisplayed();
return AddOtherDoseAgentList;
}

public WebElement verifyEnabled_AddOtherDoseAgentList(Properties properties) throws Exception {
try{
AddOtherDoseAgentList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddOtherDoseAgentList.isEnabled()) {
throw new Exception("AddOtherDoseAgentList is not Enabled");
}
return AddOtherDoseAgentList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOtherDoseAgentList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "AddOtherDoseAgentList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AddOtherDoseAgentList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = AddOtherDoseAgentList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_AddOtherDoseAgentList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = AddOtherDoseAgentList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AddOtherDoseLotTextBox(String expectedValue, long millis) throws Exception {
AddOtherDoseLotTextBox.clear();
if(expectedValue.trim().length()>0){
AddOtherDoseLotTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddOtherDoseLotTextBox(Properties properties){
AddOtherDoseLotTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseLotTextBox(Properties properties){
AddOtherDoseLotTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddOtherDoseLotTextBox(){
return AddOtherDoseLotTextBox.getAttribute("value");
}

public void assertText_AddOtherDoseLotTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddOtherDoseLotTextBox.getText());
}

public boolean verifyText_AddOtherDoseLotTextBox(String expectedValue){
if(AddOtherDoseLotTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddOtherDoseLotTextBox(String attributeName, String expectedValue){
if(AddOtherDoseLotTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOtherDoseLotTextBox(WebDriver driver, Properties properties){
if (getElement_AddOtherDoseLotTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "AddOtherDoseLotTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddOtherDoseLotTextBox(driver, properties)==null) return null;
}
AddOtherDoseLotTextBox.isDisplayed();
return AddOtherDoseLotTextBox;
}

public WebElement verifyEnabled_AddOtherDoseLotTextBox(Properties properties) throws Exception {
try{
AddOtherDoseLotTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddOtherDoseLotTextBox.isEnabled()) {
throw new Exception("AddOtherDoseLotTextBox is not Enabled");
}
return AddOtherDoseLotTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOtherDoseLotTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "AddOtherDoseLotTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddOtherDoseLotTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddOtherDoseLotTextBox).perform();
AddOtherDoseLotTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseLotButton(Properties properties){
AddOtherDoseLotButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseLotButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddOtherDoseLotButton).click(AddOtherDoseLotButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseLotButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddOtherDoseLotButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddOtherDoseLotButton(String attributeName, String expectedValue){
if(AddOtherDoseLotButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOtherDoseLotButton(WebDriver driver, Properties properties){
if (getElement_AddOtherDoseLotButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "AddOtherDoseLotButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddOtherDoseLotButton(driver, properties)==null) return null;
}
AddOtherDoseLotButton.isDisplayed();
return AddOtherDoseLotButton;
}

public WebElement verifyEnabled_AddOtherDoseLotButton(Properties properties) throws Exception {
try{
AddOtherDoseLotButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddOtherDoseLotButton.isEnabled()) {
throw new Exception("AddOtherDoseLotButton is not Enabled");
}
return AddOtherDoseLotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOtherDoseLotButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "AddOtherDoseLotButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_AddOtherDoseLotList(String attributeName, String expectedValue){
if(AddOtherDoseLotList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOtherDoseLotList(WebDriver driver, Properties properties){
if (getElement_AddOtherDoseLotList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "AddOtherDoseLotList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddOtherDoseLotList(driver, properties)==null) return null;
}
AddOtherDoseLotList.isDisplayed();
return AddOtherDoseLotList;
}

public WebElement verifyEnabled_AddOtherDoseLotList(Properties properties) throws Exception {
try{
AddOtherDoseLotList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddOtherDoseLotList.isEnabled()) {
throw new Exception("AddOtherDoseLotList is not Enabled");
}
return AddOtherDoseLotList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOtherDoseLotList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "AddOtherDoseLotList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AddOtherDoseLotList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = AddOtherDoseLotList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_AddOtherDoseLotList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = AddOtherDoseLotList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AddOtherDoseProviderTextBox(String expectedValue, long millis) throws Exception {
AddOtherDoseProviderTextBox.clear();
if(expectedValue.trim().length()>0){
AddOtherDoseProviderTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddOtherDoseProviderTextBox(Properties properties){
AddOtherDoseProviderTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseProviderTextBox(Properties properties){
AddOtherDoseProviderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddOtherDoseProviderTextBox(){
return AddOtherDoseProviderTextBox.getAttribute("value");
}

public void assertText_AddOtherDoseProviderTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddOtherDoseProviderTextBox.getText());
}

public boolean verifyText_AddOtherDoseProviderTextBox(String expectedValue){
if(AddOtherDoseProviderTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddOtherDoseProviderTextBox(String attributeName, String expectedValue){
if(AddOtherDoseProviderTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOtherDoseProviderTextBox(WebDriver driver, Properties properties){
if (getElement_AddOtherDoseProviderTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "AddOtherDoseProviderTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddOtherDoseProviderTextBox(driver, properties)==null) return null;
}
AddOtherDoseProviderTextBox.isDisplayed();
return AddOtherDoseProviderTextBox;
}

public WebElement verifyEnabled_AddOtherDoseProviderTextBox(Properties properties) throws Exception {
try{
AddOtherDoseProviderTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddOtherDoseProviderTextBox.isEnabled()) {
throw new Exception("AddOtherDoseProviderTextBox is not Enabled");
}
return AddOtherDoseProviderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOtherDoseProviderTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "AddOtherDoseProviderTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddOtherDoseProviderTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddOtherDoseProviderTextBox).perform();
AddOtherDoseProviderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseProviderButton(Properties properties){
AddOtherDoseProviderButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseProviderButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddOtherDoseProviderButton).click(AddOtherDoseProviderButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseProviderButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddOtherDoseProviderButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddOtherDoseProviderButton(String attributeName, String expectedValue){
if(AddOtherDoseProviderButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOtherDoseProviderButton(WebDriver driver, Properties properties){
if (getElement_AddOtherDoseProviderButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "AddOtherDoseProviderButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddOtherDoseProviderButton(driver, properties)==null) return null;
}
AddOtherDoseProviderButton.isDisplayed();
return AddOtherDoseProviderButton;
}

public WebElement verifyEnabled_AddOtherDoseProviderButton(Properties properties) throws Exception {
try{
AddOtherDoseProviderButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddOtherDoseProviderButton.isEnabled()) {
throw new Exception("AddOtherDoseProviderButton is not Enabled");
}
return AddOtherDoseProviderButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOtherDoseProviderButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "AddOtherDoseProviderButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_AddOtherDoseProviderList(String attributeName, String expectedValue){
if(AddOtherDoseProviderList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOtherDoseProviderList(WebDriver driver, Properties properties){
if (getElement_AddOtherDoseProviderList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "AddOtherDoseProviderList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddOtherDoseProviderList(driver, properties)==null) return null;
}
AddOtherDoseProviderList.isDisplayed();
return AddOtherDoseProviderList;
}

public WebElement verifyEnabled_AddOtherDoseProviderList(Properties properties) throws Exception {
try{
AddOtherDoseProviderList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddOtherDoseProviderList.isEnabled()) {
throw new Exception("AddOtherDoseProviderList is not Enabled");
}
return AddOtherDoseProviderList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOtherDoseProviderList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "AddOtherDoseProviderList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AddOtherDoseProviderList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = AddOtherDoseProviderList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_AddOtherDoseProviderList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = AddOtherDoseProviderList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AddOtherDoseCommentTextBox(String expectedValue, long millis) throws Exception {
AddOtherDoseCommentTextBox.clear();
if(expectedValue.trim().length()>0){
AddOtherDoseCommentTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddOtherDoseCommentTextBox(Properties properties){
AddOtherDoseCommentTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseCommentTextBox(Properties properties){
AddOtherDoseCommentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddOtherDoseCommentTextBox(){
return AddOtherDoseCommentTextBox.getAttribute("value");
}

public void assertText_AddOtherDoseCommentTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddOtherDoseCommentTextBox.getText());
}

public boolean verifyText_AddOtherDoseCommentTextBox(String expectedValue){
if(AddOtherDoseCommentTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddOtherDoseCommentTextBox(String attributeName, String expectedValue){
if(AddOtherDoseCommentTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOtherDoseCommentTextBox(WebDriver driver, Properties properties){
if (getElement_AddOtherDoseCommentTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "AddOtherDoseCommentTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddOtherDoseCommentTextBox(driver, properties)==null) return null;
}
AddOtherDoseCommentTextBox.isDisplayed();
return AddOtherDoseCommentTextBox;
}

public WebElement verifyEnabled_AddOtherDoseCommentTextBox(Properties properties) throws Exception {
try{
AddOtherDoseCommentTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddOtherDoseCommentTextBox.isEnabled()) {
throw new Exception("AddOtherDoseCommentTextBox is not Enabled");
}
return AddOtherDoseCommentTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOtherDoseCommentTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "AddOtherDoseCommentTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddOtherDoseCommentTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddOtherDoseCommentTextBox).perform();
AddOtherDoseCommentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AddOtherDoseDoseTextBox(String expectedValue, long millis) throws Exception {
AddOtherDoseDoseTextBox.clear();
if(expectedValue.trim().length()>0){
AddOtherDoseDoseTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddOtherDoseDoseTextBox(Properties properties){
AddOtherDoseDoseTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseDoseTextBox(Properties properties){
AddOtherDoseDoseTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddOtherDoseDoseTextBox(){
return AddOtherDoseDoseTextBox.getAttribute("value");
}

public void assertText_AddOtherDoseDoseTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddOtherDoseDoseTextBox.getText());
}

public boolean verifyText_AddOtherDoseDoseTextBox(String expectedValue){
if(AddOtherDoseDoseTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddOtherDoseDoseTextBox(String attributeName, String expectedValue){
if(AddOtherDoseDoseTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOtherDoseDoseTextBox(WebDriver driver, Properties properties){
if (getElement_AddOtherDoseDoseTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "AddOtherDoseDoseTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddOtherDoseDoseTextBox(driver, properties)==null) return null;
}
AddOtherDoseDoseTextBox.isDisplayed();
return AddOtherDoseDoseTextBox;
}

public WebElement verifyEnabled_AddOtherDoseDoseTextBox(Properties properties) throws Exception {
try{
AddOtherDoseDoseTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddOtherDoseDoseTextBox.isEnabled()) {
throw new Exception("AddOtherDoseDoseTextBox is not Enabled");
}
return AddOtherDoseDoseTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOtherDoseDoseTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "AddOtherDoseDoseTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddOtherDoseDoseTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddOtherDoseDoseTextBox).perform();
AddOtherDoseDoseTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseCancelButton(Properties properties){
AddOtherDoseCancelButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseCancelButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddOtherDoseCancelButton).click(AddOtherDoseCancelButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseCancelButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddOtherDoseCancelButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddOtherDoseCancelButton(String attributeName, String expectedValue){
if(AddOtherDoseCancelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOtherDoseCancelButton(WebDriver driver, Properties properties){
if (getElement_AddOtherDoseCancelButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "AddOtherDoseCancelButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddOtherDoseCancelButton(driver, properties)==null) return null;
}
AddOtherDoseCancelButton.isDisplayed();
return AddOtherDoseCancelButton;
}

public WebElement verifyEnabled_AddOtherDoseCancelButton(Properties properties) throws Exception {
try{
AddOtherDoseCancelButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddOtherDoseCancelButton.isEnabled()) {
throw new Exception("AddOtherDoseCancelButton is not Enabled");
}
return AddOtherDoseCancelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOtherDoseCancelButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "AddOtherDoseCancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddOtherDoseAcceptButton(Properties properties){
AddOtherDoseAcceptButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseAcceptButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddOtherDoseAcceptButton).click(AddOtherDoseAcceptButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOtherDoseAcceptButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddOtherDoseAcceptButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddOtherDoseAcceptButton(String attributeName, String expectedValue){
if(AddOtherDoseAcceptButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOtherDoseAcceptButton(WebDriver driver, Properties properties){
if (getElement_AddOtherDoseAcceptButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(OtherDose.PAGE, "AddOtherDoseAcceptButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddOtherDoseAcceptButton(driver, properties)==null) return null;
}
AddOtherDoseAcceptButton.isDisplayed();
return AddOtherDoseAcceptButton;
}

public WebElement verifyEnabled_AddOtherDoseAcceptButton(Properties properties) throws Exception {
try{
AddOtherDoseAcceptButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddOtherDoseAcceptButton.isEnabled()) {
throw new Exception("AddOtherDoseAcceptButton is not Enabled");
}
return AddOtherDoseAcceptButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOtherDoseAcceptButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, OtherDose.PAGE, "AddOtherDoseAcceptButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "OtherDose [AddOtherDoseDateTextBox]";
if (verifyPresent_AddOtherDoseDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [AddOtherDoseAgentTextBox]";
if (verifyPresent_AddOtherDoseAgentTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [AddOtherDoseAgentButton]";
if (verifyPresent_AddOtherDoseAgentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [AddOtherDoseAgentList]";
if (verifyPresent_AddOtherDoseAgentList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [AddOtherDoseLotTextBox]";
if (verifyPresent_AddOtherDoseLotTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [AddOtherDoseLotButton]";
if (verifyPresent_AddOtherDoseLotButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [AddOtherDoseLotList]";
if (verifyPresent_AddOtherDoseLotList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [AddOtherDoseProviderTextBox]";
if (verifyPresent_AddOtherDoseProviderTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [AddOtherDoseProviderButton]";
if (verifyPresent_AddOtherDoseProviderButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [AddOtherDoseProviderList]";
if (verifyPresent_AddOtherDoseProviderList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [AddOtherDoseCommentTextBox]";
if (verifyPresent_AddOtherDoseCommentTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [AddOtherDoseDoseTextBox]";
if (verifyPresent_AddOtherDoseDoseTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [AddOtherDoseCancelButton]";
if (verifyPresent_AddOtherDoseCancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [AddOtherDoseAcceptButton]";
if (verifyPresent_AddOtherDoseAcceptButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
