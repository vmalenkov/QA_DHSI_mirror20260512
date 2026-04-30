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
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "OtherDose [DateHeaderLabel]";
if (verifyPresent_DateHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [LotNumberHeaderLabel]";
if (verifyPresent_LotNumberHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [ImmunizingAgentHeaderLabel]";
if (verifyPresent_ImmunizingAgentHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [ProviderHeaderLabel]";
if (verifyPresent_ProviderHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [CommentHeaderLabel]";
if (verifyPresent_CommentHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [NumberOfDosesHeaderLabel]";
if (verifyPresent_NumberOfDosesHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [ActionHeaderLabel]";
if (verifyPresent_ActionHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [DoseRowWebElement]";
if (verifyPresent_DoseRowWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [DoseInfoHeaderLabel]";
if (verifyPresent_DoseInfoHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [ActionButton]";
if (verifyPresent_ActionButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OtherDose [AddOtherDoseButton]";
if (verifyPresent_AddOtherDoseButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
