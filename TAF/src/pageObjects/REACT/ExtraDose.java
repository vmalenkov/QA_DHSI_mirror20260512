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

public class ExtraDose extends  pageObjects.BasePage {

public static final String PAGE = "REACT.ExtraDose";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_REACTIMM.json";

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateHeaderLabel")
private WebElement DateHeaderLabel;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNumberHeaderLabel")
private WebElement LotNumberHeaderLabel;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizingAgentHeaderLabel")
private WebElement ImmunizingAgentHeaderLabel;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProviderHeaderLabel")
private WebElement ProviderHeaderLabel;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CommentHeaderLabel")
private WebElement CommentHeaderLabel;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NumberOfDosesHeaderLabel")
private WebElement NumberOfDosesHeaderLabel;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ActionHeaderLabel")
private WebElement ActionHeaderLabel;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DoseParameterLabel")
private WebElement DoseParameterLabel;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DoseRowWebElement")
private WebElement DoseRowWebElement;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DoseInfoHeaderLabel")
private WebElement DoseInfoHeaderLabel;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ActionButton")
private WebElement ActionButton;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddDoseButton")
private WebElement AddDoseButton;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddDoseDateTextBox")
private WebElement AddDoseDateTextBox;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddDoseAgentTextBox")
private WebElement AddDoseAgentTextBox;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddDoseAgentButton")
private WebElement AddDoseAgentButton;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddDoseAgentList")
private WebElement AddDoseAgentList;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddDoseLotTextBox")
private WebElement AddDoseLotTextBox;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddDoseLotButton")
private WebElement AddDoseLotButton;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddDoseLotList")
private WebElement AddDoseLotList;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddDoseProviderTextBox")
private WebElement AddDoseProviderTextBox;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddDoseProviderButton")
private WebElement AddDoseProviderButton;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddDoseProviderList")
private WebElement AddDoseProviderList;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddDoseCommentTextBox")
private WebElement AddDoseCommentTextBox;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddDoseDoseTextBox")
private WebElement AddDoseDoseTextBox;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddDoseCancelButton")
private WebElement AddDoseCancelButton;

@SearchWith (inPage = ExtraDose.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddDoseAcceptButton")
private WebElement AddDoseAcceptButton;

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
ObjectRepository.updateRepository(ExtraDose.PAGE, "DateHeaderLabel");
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
return waitForObject(driver, properties, ExtraDose.PAGE, "DateHeaderLabel");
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
ObjectRepository.updateRepository(ExtraDose.PAGE, "LotNumberHeaderLabel");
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
return waitForObject(driver, properties, ExtraDose.PAGE, "LotNumberHeaderLabel");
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
ObjectRepository.updateRepository(ExtraDose.PAGE, "ImmunizingAgentHeaderLabel");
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
return waitForObject(driver, properties, ExtraDose.PAGE, "ImmunizingAgentHeaderLabel");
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
ObjectRepository.updateRepository(ExtraDose.PAGE, "ProviderHeaderLabel");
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
return waitForObject(driver, properties, ExtraDose.PAGE, "ProviderHeaderLabel");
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
ObjectRepository.updateRepository(ExtraDose.PAGE, "CommentHeaderLabel");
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
return waitForObject(driver, properties, ExtraDose.PAGE, "CommentHeaderLabel");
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
ObjectRepository.updateRepository(ExtraDose.PAGE, "NumberOfDosesHeaderLabel");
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
return waitForObject(driver, properties, ExtraDose.PAGE, "NumberOfDosesHeaderLabel");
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
ObjectRepository.updateRepository(ExtraDose.PAGE, "ActionHeaderLabel");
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
return waitForObject(driver, properties, ExtraDose.PAGE, "ActionHeaderLabel");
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
ObjectRepository.updateRepository(ExtraDose.PAGE, "DoseParameterLabel");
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
return waitForObject(driver, properties, ExtraDose.PAGE, "DoseParameterLabel");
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
ObjectRepository.updateRepository(ExtraDose.PAGE, "DoseRowWebElement");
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
return waitForObject(driver, properties, ExtraDose.PAGE, "DoseRowWebElement");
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
ObjectRepository.updateRepository(ExtraDose.PAGE, "DoseInfoHeaderLabel");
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
return waitForObject(driver, properties, ExtraDose.PAGE, "DoseInfoHeaderLabel");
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
ObjectRepository.updateRepository(ExtraDose.PAGE, "ActionButton");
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
return waitForObject(driver, properties, ExtraDose.PAGE, "ActionButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddDoseButton(Properties properties){
AddDoseButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddDoseButton).click(AddDoseButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddDoseButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddDoseButton(String attributeName, String expectedValue){
if(AddDoseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDoseButton(WebDriver driver, Properties properties){
if (getElement_AddDoseButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ExtraDose.PAGE, "AddDoseButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddDoseButton(driver, properties)==null) return null;
}
AddDoseButton.isDisplayed();
return AddDoseButton;
}

public WebElement verifyEnabled_AddDoseButton(Properties properties) throws Exception {
try{
AddDoseButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddDoseButton.isEnabled()) {
throw new Exception("AddDoseButton is not Enabled");
}
return AddDoseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDoseButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ExtraDose.PAGE, "AddDoseButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_AddDoseDateTextBox(String expectedValue, long millis) throws Exception {
AddDoseDateTextBox.clear();
if(expectedValue.trim().length()>0){
AddDoseDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddDoseDateTextBox(Properties properties){
AddDoseDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseDateTextBox(Properties properties){
AddDoseDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddDoseDateTextBox(){
return AddDoseDateTextBox.getAttribute("value");
}

public void assertText_AddDoseDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddDoseDateTextBox.getText());
}

public boolean verifyText_AddDoseDateTextBox(String expectedValue){
if(AddDoseDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddDoseDateTextBox(String attributeName, String expectedValue){
if(AddDoseDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDoseDateTextBox(WebDriver driver, Properties properties){
if (getElement_AddDoseDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ExtraDose.PAGE, "AddDoseDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddDoseDateTextBox(driver, properties)==null) return null;
}
AddDoseDateTextBox.isDisplayed();
return AddDoseDateTextBox;
}

public WebElement verifyEnabled_AddDoseDateTextBox(Properties properties) throws Exception {
try{
AddDoseDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddDoseDateTextBox.isEnabled()) {
throw new Exception("AddDoseDateTextBox is not Enabled");
}
return AddDoseDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDoseDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ExtraDose.PAGE, "AddDoseDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddDoseDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddDoseDateTextBox).perform();
AddDoseDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AddDoseAgentTextBox(String expectedValue, long millis) throws Exception {
AddDoseAgentTextBox.clear();
if(expectedValue.trim().length()>0){
AddDoseAgentTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddDoseAgentTextBox(Properties properties){
AddDoseAgentTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseAgentTextBox(Properties properties){
AddDoseAgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddDoseAgentTextBox(){
return AddDoseAgentTextBox.getAttribute("value");
}

public void assertText_AddDoseAgentTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddDoseAgentTextBox.getText());
}

public boolean verifyText_AddDoseAgentTextBox(String expectedValue){
if(AddDoseAgentTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddDoseAgentTextBox(String attributeName, String expectedValue){
if(AddDoseAgentTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDoseAgentTextBox(WebDriver driver, Properties properties){
if (getElement_AddDoseAgentTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ExtraDose.PAGE, "AddDoseAgentTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddDoseAgentTextBox(driver, properties)==null) return null;
}
AddDoseAgentTextBox.isDisplayed();
return AddDoseAgentTextBox;
}

public WebElement verifyEnabled_AddDoseAgentTextBox(Properties properties) throws Exception {
try{
AddDoseAgentTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddDoseAgentTextBox.isEnabled()) {
throw new Exception("AddDoseAgentTextBox is not Enabled");
}
return AddDoseAgentTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDoseAgentTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ExtraDose.PAGE, "AddDoseAgentTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddDoseAgentTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddDoseAgentTextBox).perform();
AddDoseAgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseAgentButton(Properties properties){
AddDoseAgentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseAgentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddDoseAgentButton).click(AddDoseAgentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseAgentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddDoseAgentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddDoseAgentButton(String attributeName, String expectedValue){
if(AddDoseAgentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDoseAgentButton(WebDriver driver, Properties properties){
if (getElement_AddDoseAgentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ExtraDose.PAGE, "AddDoseAgentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddDoseAgentButton(driver, properties)==null) return null;
}
AddDoseAgentButton.isDisplayed();
return AddDoseAgentButton;
}

public WebElement verifyEnabled_AddDoseAgentButton(Properties properties) throws Exception {
try{
AddDoseAgentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddDoseAgentButton.isEnabled()) {
throw new Exception("AddDoseAgentButton is not Enabled");
}
return AddDoseAgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDoseAgentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ExtraDose.PAGE, "AddDoseAgentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_AddDoseAgentList(String attributeName, String expectedValue){
if(AddDoseAgentList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDoseAgentList(WebDriver driver, Properties properties){
if (getElement_AddDoseAgentList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ExtraDose.PAGE, "AddDoseAgentList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddDoseAgentList(driver, properties)==null) return null;
}
AddDoseAgentList.isDisplayed();
return AddDoseAgentList;
}

public WebElement verifyEnabled_AddDoseAgentList(Properties properties) throws Exception {
try{
AddDoseAgentList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddDoseAgentList.isEnabled()) {
throw new Exception("AddDoseAgentList is not Enabled");
}
return AddDoseAgentList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDoseAgentList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ExtraDose.PAGE, "AddDoseAgentList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AddDoseAgentList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = AddDoseAgentList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_AddDoseAgentList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = AddDoseAgentList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AddDoseLotTextBox(String expectedValue, long millis) throws Exception {
AddDoseLotTextBox.clear();
if(expectedValue.trim().length()>0){
AddDoseLotTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddDoseLotTextBox(Properties properties){
AddDoseLotTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseLotTextBox(Properties properties){
AddDoseLotTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddDoseLotTextBox(){
return AddDoseLotTextBox.getAttribute("value");
}

public void assertText_AddDoseLotTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddDoseLotTextBox.getText());
}

public boolean verifyText_AddDoseLotTextBox(String expectedValue){
if(AddDoseLotTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddDoseLotTextBox(String attributeName, String expectedValue){
if(AddDoseLotTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDoseLotTextBox(WebDriver driver, Properties properties){
if (getElement_AddDoseLotTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ExtraDose.PAGE, "AddDoseLotTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddDoseLotTextBox(driver, properties)==null) return null;
}
AddDoseLotTextBox.isDisplayed();
return AddDoseLotTextBox;
}

public WebElement verifyEnabled_AddDoseLotTextBox(Properties properties) throws Exception {
try{
AddDoseLotTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddDoseLotTextBox.isEnabled()) {
throw new Exception("AddDoseLotTextBox is not Enabled");
}
return AddDoseLotTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDoseLotTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ExtraDose.PAGE, "AddDoseLotTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddDoseLotTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddDoseLotTextBox).perform();
AddDoseLotTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseLotButton(Properties properties){
AddDoseLotButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseLotButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddDoseLotButton).click(AddDoseLotButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseLotButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddDoseLotButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddDoseLotButton(String attributeName, String expectedValue){
if(AddDoseLotButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDoseLotButton(WebDriver driver, Properties properties){
if (getElement_AddDoseLotButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ExtraDose.PAGE, "AddDoseLotButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddDoseLotButton(driver, properties)==null) return null;
}
AddDoseLotButton.isDisplayed();
return AddDoseLotButton;
}

public WebElement verifyEnabled_AddDoseLotButton(Properties properties) throws Exception {
try{
AddDoseLotButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddDoseLotButton.isEnabled()) {
throw new Exception("AddDoseLotButton is not Enabled");
}
return AddDoseLotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDoseLotButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ExtraDose.PAGE, "AddDoseLotButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_AddDoseLotList(String attributeName, String expectedValue){
if(AddDoseLotList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDoseLotList(WebDriver driver, Properties properties){
if (getElement_AddDoseLotList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ExtraDose.PAGE, "AddDoseLotList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddDoseLotList(driver, properties)==null) return null;
}
AddDoseLotList.isDisplayed();
return AddDoseLotList;
}

public WebElement verifyEnabled_AddDoseLotList(Properties properties) throws Exception {
try{
AddDoseLotList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddDoseLotList.isEnabled()) {
throw new Exception("AddDoseLotList is not Enabled");
}
return AddDoseLotList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDoseLotList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ExtraDose.PAGE, "AddDoseLotList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AddDoseLotList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = AddDoseLotList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_AddDoseLotList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = AddDoseLotList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AddDoseProviderTextBox(String expectedValue, long millis) throws Exception {
AddDoseProviderTextBox.clear();
if(expectedValue.trim().length()>0){
AddDoseProviderTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddDoseProviderTextBox(Properties properties){
AddDoseProviderTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseProviderTextBox(Properties properties){
AddDoseProviderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddDoseProviderTextBox(){
return AddDoseProviderTextBox.getAttribute("value");
}

public void assertText_AddDoseProviderTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddDoseProviderTextBox.getText());
}

public boolean verifyText_AddDoseProviderTextBox(String expectedValue){
if(AddDoseProviderTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddDoseProviderTextBox(String attributeName, String expectedValue){
if(AddDoseProviderTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDoseProviderTextBox(WebDriver driver, Properties properties){
if (getElement_AddDoseProviderTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ExtraDose.PAGE, "AddDoseProviderTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddDoseProviderTextBox(driver, properties)==null) return null;
}
AddDoseProviderTextBox.isDisplayed();
return AddDoseProviderTextBox;
}

public WebElement verifyEnabled_AddDoseProviderTextBox(Properties properties) throws Exception {
try{
AddDoseProviderTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddDoseProviderTextBox.isEnabled()) {
throw new Exception("AddDoseProviderTextBox is not Enabled");
}
return AddDoseProviderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDoseProviderTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ExtraDose.PAGE, "AddDoseProviderTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddDoseProviderTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddDoseProviderTextBox).perform();
AddDoseProviderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseProviderButton(Properties properties){
AddDoseProviderButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseProviderButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddDoseProviderButton).click(AddDoseProviderButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseProviderButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddDoseProviderButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddDoseProviderButton(String attributeName, String expectedValue){
if(AddDoseProviderButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDoseProviderButton(WebDriver driver, Properties properties){
if (getElement_AddDoseProviderButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ExtraDose.PAGE, "AddDoseProviderButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddDoseProviderButton(driver, properties)==null) return null;
}
AddDoseProviderButton.isDisplayed();
return AddDoseProviderButton;
}

public WebElement verifyEnabled_AddDoseProviderButton(Properties properties) throws Exception {
try{
AddDoseProviderButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddDoseProviderButton.isEnabled()) {
throw new Exception("AddDoseProviderButton is not Enabled");
}
return AddDoseProviderButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDoseProviderButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ExtraDose.PAGE, "AddDoseProviderButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_AddDoseProviderList(String attributeName, String expectedValue){
if(AddDoseProviderList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDoseProviderList(WebDriver driver, Properties properties){
if (getElement_AddDoseProviderList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ExtraDose.PAGE, "AddDoseProviderList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddDoseProviderList(driver, properties)==null) return null;
}
AddDoseProviderList.isDisplayed();
return AddDoseProviderList;
}

public WebElement verifyEnabled_AddDoseProviderList(Properties properties) throws Exception {
try{
AddDoseProviderList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddDoseProviderList.isEnabled()) {
throw new Exception("AddDoseProviderList is not Enabled");
}
return AddDoseProviderList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDoseProviderList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ExtraDose.PAGE, "AddDoseProviderList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AddDoseProviderList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = AddDoseProviderList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_AddDoseProviderList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = AddDoseProviderList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AddDoseCommentTextBox(String expectedValue, long millis) throws Exception {
AddDoseCommentTextBox.clear();
if(expectedValue.trim().length()>0){
AddDoseCommentTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddDoseCommentTextBox(Properties properties){
AddDoseCommentTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseCommentTextBox(Properties properties){
AddDoseCommentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddDoseCommentTextBox(){
return AddDoseCommentTextBox.getAttribute("value");
}

public void assertText_AddDoseCommentTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddDoseCommentTextBox.getText());
}

public boolean verifyText_AddDoseCommentTextBox(String expectedValue){
if(AddDoseCommentTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddDoseCommentTextBox(String attributeName, String expectedValue){
if(AddDoseCommentTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDoseCommentTextBox(WebDriver driver, Properties properties){
if (getElement_AddDoseCommentTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ExtraDose.PAGE, "AddDoseCommentTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddDoseCommentTextBox(driver, properties)==null) return null;
}
AddDoseCommentTextBox.isDisplayed();
return AddDoseCommentTextBox;
}

public WebElement verifyEnabled_AddDoseCommentTextBox(Properties properties) throws Exception {
try{
AddDoseCommentTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddDoseCommentTextBox.isEnabled()) {
throw new Exception("AddDoseCommentTextBox is not Enabled");
}
return AddDoseCommentTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDoseCommentTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ExtraDose.PAGE, "AddDoseCommentTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddDoseCommentTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddDoseCommentTextBox).perform();
AddDoseCommentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AddDoseDoseTextBox(String expectedValue, long millis) throws Exception {
AddDoseDoseTextBox.clear();
if(expectedValue.trim().length()>0){
AddDoseDoseTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddDoseDoseTextBox(Properties properties){
AddDoseDoseTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseDoseTextBox(Properties properties){
AddDoseDoseTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddDoseDoseTextBox(){
return AddDoseDoseTextBox.getAttribute("value");
}

public void assertText_AddDoseDoseTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddDoseDoseTextBox.getText());
}

public boolean verifyText_AddDoseDoseTextBox(String expectedValue){
if(AddDoseDoseTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddDoseDoseTextBox(String attributeName, String expectedValue){
if(AddDoseDoseTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDoseDoseTextBox(WebDriver driver, Properties properties){
if (getElement_AddDoseDoseTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ExtraDose.PAGE, "AddDoseDoseTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddDoseDoseTextBox(driver, properties)==null) return null;
}
AddDoseDoseTextBox.isDisplayed();
return AddDoseDoseTextBox;
}

public WebElement verifyEnabled_AddDoseDoseTextBox(Properties properties) throws Exception {
try{
AddDoseDoseTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddDoseDoseTextBox.isEnabled()) {
throw new Exception("AddDoseDoseTextBox is not Enabled");
}
return AddDoseDoseTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDoseDoseTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ExtraDose.PAGE, "AddDoseDoseTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddDoseDoseTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddDoseDoseTextBox).perform();
AddDoseDoseTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseCancelButton(Properties properties){
AddDoseCancelButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseCancelButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddDoseCancelButton).click(AddDoseCancelButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseCancelButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddDoseCancelButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddDoseCancelButton(String attributeName, String expectedValue){
if(AddDoseCancelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDoseCancelButton(WebDriver driver, Properties properties){
if (getElement_AddDoseCancelButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ExtraDose.PAGE, "AddDoseCancelButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddDoseCancelButton(driver, properties)==null) return null;
}
AddDoseCancelButton.isDisplayed();
return AddDoseCancelButton;
}

public WebElement verifyEnabled_AddDoseCancelButton(Properties properties) throws Exception {
try{
AddDoseCancelButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddDoseCancelButton.isEnabled()) {
throw new Exception("AddDoseCancelButton is not Enabled");
}
return AddDoseCancelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDoseCancelButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ExtraDose.PAGE, "AddDoseCancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddDoseAcceptButton(Properties properties){
AddDoseAcceptButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseAcceptButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddDoseAcceptButton).click(AddDoseAcceptButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDoseAcceptButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddDoseAcceptButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddDoseAcceptButton(String attributeName, String expectedValue){
if(AddDoseAcceptButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDoseAcceptButton(WebDriver driver, Properties properties){
if (getElement_AddDoseAcceptButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ExtraDose.PAGE, "AddDoseAcceptButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddDoseAcceptButton(driver, properties)==null) return null;
}
AddDoseAcceptButton.isDisplayed();
return AddDoseAcceptButton;
}

public WebElement verifyEnabled_AddDoseAcceptButton(Properties properties) throws Exception {
try{
AddDoseAcceptButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddDoseAcceptButton.isEnabled()) {
throw new Exception("AddDoseAcceptButton is not Enabled");
}
return AddDoseAcceptButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDoseAcceptButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ExtraDose.PAGE, "AddDoseAcceptButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ExtraDose [AddDoseDateTextBox]";
if (verifyPresent_AddDoseDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ExtraDose [AddDoseAgentTextBox]";
if (verifyPresent_AddDoseAgentTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ExtraDose [AddDoseAgentButton]";
if (verifyPresent_AddDoseAgentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ExtraDose [AddDoseAgentList]";
if (verifyPresent_AddDoseAgentList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ExtraDose [AddDoseLotTextBox]";
if (verifyPresent_AddDoseLotTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ExtraDose [AddDoseLotButton]";
if (verifyPresent_AddDoseLotButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ExtraDose [AddDoseLotList]";
if (verifyPresent_AddDoseLotList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ExtraDose [AddDoseProviderTextBox]";
if (verifyPresent_AddDoseProviderTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ExtraDose [AddDoseProviderButton]";
if (verifyPresent_AddDoseProviderButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ExtraDose [AddDoseProviderList]";
if (verifyPresent_AddDoseProviderList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ExtraDose [AddDoseCommentTextBox]";
if (verifyPresent_AddDoseCommentTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ExtraDose [AddDoseDoseTextBox]";
if (verifyPresent_AddDoseDoseTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ExtraDose [AddDoseCancelButton]";
if (verifyPresent_AddDoseCancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ExtraDose [AddDoseAcceptButton]";
if (verifyPresent_AddDoseAcceptButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
