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

public class VaccineWastage extends  pageObjects.BasePage {

public static final String PAGE = "REACT.VaccineWastage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_REACTIMM.json";

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "WastageDateHeaderLabel")
private WebElement WastageDateHeaderLabel;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizingAgentHeaderLabel")
private WebElement ImmunizingAgentHeaderLabel;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNumberHeaderLabel")
private WebElement LotNumberHeaderLabel;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NumberOfDosesHeaderLabel")
private WebElement NumberOfDosesHeaderLabel;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReasonHeaderLabel")
private WebElement ReasonHeaderLabel;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProviderHeaderLabel")
private WebElement ProviderHeaderLabel;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CommentsHeaderLabel")
private WebElement CommentsHeaderLabel;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ActionHeaderLabel")
private WebElement ActionHeaderLabel;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageButton")
private WebElement AddVaccineWastageButton;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "WastageParameterLabel")
private WebElement WastageParameterLabel;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "WastageRowWebElement")
private WebElement WastageRowWebElement;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "WastageInfoHeaderLabel")
private WebElement WastageInfoHeaderLabel;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ActionButton")
private WebElement ActionButton;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageDateTextBox")
private WebElement AddVaccineWastageDateTextBox;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageDateButton")
private WebElement AddVaccineWastageDateButton;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageDateList")
private WebElement AddVaccineWastageDateList;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageAgentTextBox")
private WebElement AddVaccineWastageAgentTextBox;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageAgentButton")
private WebElement AddVaccineWastageAgentButton;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageAgentList")
private WebElement AddVaccineWastageAgentList;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageLotTextBox")
private WebElement AddVaccineWastageLotTextBox;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageLotButton")
private WebElement AddVaccineWastageLotButton;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageLotList")
private WebElement AddVaccineWastageLotList;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageDoseTextBox")
private WebElement AddVaccineWastageDoseTextBox;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageReasonTextBox")
private WebElement AddVaccineWastageReasonTextBox;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageReasonButton")
private WebElement AddVaccineWastageReasonButton;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageReasonList")
private WebElement AddVaccineWastageReasonList;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageProviderTextBox")
private WebElement AddVaccineWastageProviderTextBox;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageProviderButton")
private WebElement AddVaccineWastageProviderButton;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageProviderList")
private WebElement AddVaccineWastageProviderList;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageCommentTextBox")
private WebElement AddVaccineWastageCommentTextBox;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageCancelButton")
private WebElement AddVaccineWastageCancelButton;

@SearchWith (inPage = VaccineWastage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddVaccineWastageAcceptButton")
private WebElement AddVaccineWastageAcceptButton;

public void click_WastageDateHeaderLabel(Properties properties){
WastageDateHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WastageDateHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WastageDateHeaderLabel).click(WastageDateHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WastageDateHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", WastageDateHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_WastageDateHeaderLabel(){
return WastageDateHeaderLabel.getText();
}

public void assertText_WastageDateHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, WastageDateHeaderLabel.getText());
}

public boolean verifyText_WastageDateHeaderLabel(String expectedValue){
if(WastageDateHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_WastageDateHeaderLabel(String attributeName, String expectedValue){
if(WastageDateHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WastageDateHeaderLabel(WebDriver driver, Properties properties){
if (getElement_WastageDateHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "WastageDateHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_WastageDateHeaderLabel(driver, properties)==null) return null;
}
WastageDateHeaderLabel.isDisplayed();
return WastageDateHeaderLabel;
}

public WebElement verifyEnabled_WastageDateHeaderLabel(Properties properties) throws Exception {
try{
WastageDateHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!WastageDateHeaderLabel.isEnabled()) {
throw new Exception("WastageDateHeaderLabel is not Enabled");
}
return WastageDateHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WastageDateHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "WastageDateHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_WastageDateHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WastageDateHeaderLabel).perform();
WastageDateHeaderLabel.click();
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
ObjectRepository.updateRepository(VaccineWastage.PAGE, "ImmunizingAgentHeaderLabel");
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
return waitForObject(driver, properties, VaccineWastage.PAGE, "ImmunizingAgentHeaderLabel");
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
ObjectRepository.updateRepository(VaccineWastage.PAGE, "LotNumberHeaderLabel");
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
return waitForObject(driver, properties, VaccineWastage.PAGE, "LotNumberHeaderLabel");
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
ObjectRepository.updateRepository(VaccineWastage.PAGE, "NumberOfDosesHeaderLabel");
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
return waitForObject(driver, properties, VaccineWastage.PAGE, "NumberOfDosesHeaderLabel");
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

public void click_ReasonHeaderLabel(Properties properties){
ReasonHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReasonHeaderLabel).click(ReasonHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReasonHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReasonHeaderLabel(){
return ReasonHeaderLabel.getText();
}

public void assertText_ReasonHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReasonHeaderLabel.getText());
}

public boolean verifyText_ReasonHeaderLabel(String expectedValue){
if(ReasonHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReasonHeaderLabel(String attributeName, String expectedValue){
if(ReasonHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReasonHeaderLabel(WebDriver driver, Properties properties){
if (getElement_ReasonHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "ReasonHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReasonHeaderLabel(driver, properties)==null) return null;
}
ReasonHeaderLabel.isDisplayed();
return ReasonHeaderLabel;
}

public WebElement verifyEnabled_ReasonHeaderLabel(Properties properties) throws Exception {
try{
ReasonHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReasonHeaderLabel.isEnabled()) {
throw new Exception("ReasonHeaderLabel is not Enabled");
}
return ReasonHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReasonHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "ReasonHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReasonHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReasonHeaderLabel).perform();
ReasonHeaderLabel.click();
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
ObjectRepository.updateRepository(VaccineWastage.PAGE, "ProviderHeaderLabel");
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
return waitForObject(driver, properties, VaccineWastage.PAGE, "ProviderHeaderLabel");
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

public void click_CommentsHeaderLabel(Properties properties){
CommentsHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CommentsHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CommentsHeaderLabel).click(CommentsHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CommentsHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CommentsHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CommentsHeaderLabel(){
return CommentsHeaderLabel.getText();
}

public void assertText_CommentsHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, CommentsHeaderLabel.getText());
}

public boolean verifyText_CommentsHeaderLabel(String expectedValue){
if(CommentsHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CommentsHeaderLabel(String attributeName, String expectedValue){
if(CommentsHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CommentsHeaderLabel(WebDriver driver, Properties properties){
if (getElement_CommentsHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "CommentsHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CommentsHeaderLabel(driver, properties)==null) return null;
}
CommentsHeaderLabel.isDisplayed();
return CommentsHeaderLabel;
}

public WebElement verifyEnabled_CommentsHeaderLabel(Properties properties) throws Exception {
try{
CommentsHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CommentsHeaderLabel.isEnabled()) {
throw new Exception("CommentsHeaderLabel is not Enabled");
}
return CommentsHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CommentsHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "CommentsHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CommentsHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CommentsHeaderLabel).perform();
CommentsHeaderLabel.click();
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
ObjectRepository.updateRepository(VaccineWastage.PAGE, "ActionHeaderLabel");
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
return waitForObject(driver, properties, VaccineWastage.PAGE, "ActionHeaderLabel");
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

public void click_AddVaccineWastageButton(Properties properties){
AddVaccineWastageButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddVaccineWastageButton).click(AddVaccineWastageButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddVaccineWastageButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddVaccineWastageButton(String attributeName, String expectedValue){
if(AddVaccineWastageButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageButton(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageButton(driver, properties)==null) return null;
}
AddVaccineWastageButton.isDisplayed();
return AddVaccineWastageButton;
}

public WebElement verifyEnabled_AddVaccineWastageButton(Properties properties) throws Exception {
try{
AddVaccineWastageButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageButton.isEnabled()) {
throw new Exception("AddVaccineWastageButton is not Enabled");
}
return AddVaccineWastageButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_WastageParameterLabel(Properties properties){
WastageParameterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WastageParameterLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WastageParameterLabel).click(WastageParameterLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WastageParameterLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", WastageParameterLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_WastageParameterLabel(){
return WastageParameterLabel.getText();
}

public void assertText_WastageParameterLabel(String expectedValue){
Assert.assertEquals(expectedValue, WastageParameterLabel.getText());
}

public boolean verifyText_WastageParameterLabel(String expectedValue){
if(WastageParameterLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_WastageParameterLabel(String attributeName, String expectedValue){
if(WastageParameterLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WastageParameterLabel(WebDriver driver, Properties properties){
if (getElement_WastageParameterLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "WastageParameterLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_WastageParameterLabel(driver, properties)==null) return null;
}
WastageParameterLabel.isDisplayed();
return WastageParameterLabel;
}

public WebElement verifyEnabled_WastageParameterLabel(Properties properties) throws Exception {
try{
WastageParameterLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!WastageParameterLabel.isEnabled()) {
throw new Exception("WastageParameterLabel is not Enabled");
}
return WastageParameterLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WastageParameterLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "WastageParameterLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_WastageParameterLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WastageParameterLabel).perform();
WastageParameterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WastageRowWebElement(Properties properties){
WastageRowWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_WastageRowWebElement(){
return WastageRowWebElement.getText();
}

public void assertText_WastageRowWebElement(String expectedValue){
Assert.assertEquals(expectedValue, WastageRowWebElement.getText());
}

public boolean verifyText_WastageRowWebElement(String expectedValue){
if(WastageRowWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_WastageRowWebElement(String attributeName, String expectedValue){
if(WastageRowWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WastageRowWebElement(WebDriver driver, Properties properties){
if (getElement_WastageRowWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "WastageRowWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_WastageRowWebElement(driver, properties)==null) return null;
}
WastageRowWebElement.isDisplayed();
return WastageRowWebElement;
}

public WebElement verifyEnabled_WastageRowWebElement(Properties properties) throws Exception {
try{
WastageRowWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!WastageRowWebElement.isEnabled()) {
throw new Exception("WastageRowWebElement is not Enabled");
}
return WastageRowWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WastageRowWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "WastageRowWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_WastageInfoHeaderLabel(Properties properties){
WastageInfoHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WastageInfoHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WastageInfoHeaderLabel).click(WastageInfoHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WastageInfoHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", WastageInfoHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_WastageInfoHeaderLabel(){
return WastageInfoHeaderLabel.getText();
}

public void assertText_WastageInfoHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, WastageInfoHeaderLabel.getText());
}

public boolean verifyText_WastageInfoHeaderLabel(String expectedValue){
if(WastageInfoHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_WastageInfoHeaderLabel(String attributeName, String expectedValue){
if(WastageInfoHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WastageInfoHeaderLabel(WebDriver driver, Properties properties){
if (getElement_WastageInfoHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "WastageInfoHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_WastageInfoHeaderLabel(driver, properties)==null) return null;
}
WastageInfoHeaderLabel.isDisplayed();
return WastageInfoHeaderLabel;
}

public WebElement verifyEnabled_WastageInfoHeaderLabel(Properties properties) throws Exception {
try{
WastageInfoHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!WastageInfoHeaderLabel.isEnabled()) {
throw new Exception("WastageInfoHeaderLabel is not Enabled");
}
return WastageInfoHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WastageInfoHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "WastageInfoHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_WastageInfoHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WastageInfoHeaderLabel).perform();
WastageInfoHeaderLabel.click();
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
ObjectRepository.updateRepository(VaccineWastage.PAGE, "ActionButton");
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
return waitForObject(driver, properties, VaccineWastage.PAGE, "ActionButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_AddVaccineWastageDateTextBox(String expectedValue, long millis) throws Exception {
AddVaccineWastageDateTextBox.clear();
if(expectedValue.trim().length()>0){
AddVaccineWastageDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddVaccineWastageDateTextBox(Properties properties){
AddVaccineWastageDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageDateTextBox(Properties properties){
AddVaccineWastageDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddVaccineWastageDateTextBox(){
return AddVaccineWastageDateTextBox.getAttribute("value");
}

public void assertText_AddVaccineWastageDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddVaccineWastageDateTextBox.getText());
}

public boolean verifyText_AddVaccineWastageDateTextBox(String expectedValue){
if(AddVaccineWastageDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddVaccineWastageDateTextBox(String attributeName, String expectedValue){
if(AddVaccineWastageDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageDateTextBox(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageDateTextBox(driver, properties)==null) return null;
}
AddVaccineWastageDateTextBox.isDisplayed();
return AddVaccineWastageDateTextBox;
}

public WebElement verifyEnabled_AddVaccineWastageDateTextBox(Properties properties) throws Exception {
try{
AddVaccineWastageDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageDateTextBox.isEnabled()) {
throw new Exception("AddVaccineWastageDateTextBox is not Enabled");
}
return AddVaccineWastageDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddVaccineWastageDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddVaccineWastageDateTextBox).perform();
AddVaccineWastageDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageDateButton(Properties properties){
AddVaccineWastageDateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageDateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddVaccineWastageDateButton).click(AddVaccineWastageDateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageDateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddVaccineWastageDateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddVaccineWastageDateButton(String attributeName, String expectedValue){
if(AddVaccineWastageDateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageDateButton(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageDateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageDateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageDateButton(driver, properties)==null) return null;
}
AddVaccineWastageDateButton.isDisplayed();
return AddVaccineWastageDateButton;
}

public WebElement verifyEnabled_AddVaccineWastageDateButton(Properties properties) throws Exception {
try{
AddVaccineWastageDateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageDateButton.isEnabled()) {
throw new Exception("AddVaccineWastageDateButton is not Enabled");
}
return AddVaccineWastageDateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageDateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageDateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_AddVaccineWastageDateList(String attributeName, String expectedValue){
if(AddVaccineWastageDateList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageDateList(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageDateList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageDateList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageDateList(driver, properties)==null) return null;
}
AddVaccineWastageDateList.isDisplayed();
return AddVaccineWastageDateList;
}

public WebElement verifyEnabled_AddVaccineWastageDateList(Properties properties) throws Exception {
try{
AddVaccineWastageDateList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageDateList.isEnabled()) {
throw new Exception("AddVaccineWastageDateList is not Enabled");
}
return AddVaccineWastageDateList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageDateList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageDateList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AddVaccineWastageDateList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = AddVaccineWastageDateList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_AddVaccineWastageDateList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = AddVaccineWastageDateList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AddVaccineWastageAgentTextBox(String expectedValue, long millis) throws Exception {
AddVaccineWastageAgentTextBox.clear();
if(expectedValue.trim().length()>0){
AddVaccineWastageAgentTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddVaccineWastageAgentTextBox(Properties properties){
AddVaccineWastageAgentTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageAgentTextBox(Properties properties){
AddVaccineWastageAgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddVaccineWastageAgentTextBox(){
return AddVaccineWastageAgentTextBox.getAttribute("value");
}

public void assertText_AddVaccineWastageAgentTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddVaccineWastageAgentTextBox.getText());
}

public boolean verifyText_AddVaccineWastageAgentTextBox(String expectedValue){
if(AddVaccineWastageAgentTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddVaccineWastageAgentTextBox(String attributeName, String expectedValue){
if(AddVaccineWastageAgentTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageAgentTextBox(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageAgentTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageAgentTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageAgentTextBox(driver, properties)==null) return null;
}
AddVaccineWastageAgentTextBox.isDisplayed();
return AddVaccineWastageAgentTextBox;
}

public WebElement verifyEnabled_AddVaccineWastageAgentTextBox(Properties properties) throws Exception {
try{
AddVaccineWastageAgentTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageAgentTextBox.isEnabled()) {
throw new Exception("AddVaccineWastageAgentTextBox is not Enabled");
}
return AddVaccineWastageAgentTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageAgentTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageAgentTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddVaccineWastageAgentTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddVaccineWastageAgentTextBox).perform();
AddVaccineWastageAgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageAgentButton(Properties properties){
AddVaccineWastageAgentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageAgentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddVaccineWastageAgentButton).click(AddVaccineWastageAgentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageAgentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddVaccineWastageAgentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddVaccineWastageAgentButton(String attributeName, String expectedValue){
if(AddVaccineWastageAgentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageAgentButton(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageAgentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageAgentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageAgentButton(driver, properties)==null) return null;
}
AddVaccineWastageAgentButton.isDisplayed();
return AddVaccineWastageAgentButton;
}

public WebElement verifyEnabled_AddVaccineWastageAgentButton(Properties properties) throws Exception {
try{
AddVaccineWastageAgentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageAgentButton.isEnabled()) {
throw new Exception("AddVaccineWastageAgentButton is not Enabled");
}
return AddVaccineWastageAgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageAgentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageAgentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_AddVaccineWastageAgentList(String attributeName, String expectedValue){
if(AddVaccineWastageAgentList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageAgentList(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageAgentList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageAgentList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageAgentList(driver, properties)==null) return null;
}
AddVaccineWastageAgentList.isDisplayed();
return AddVaccineWastageAgentList;
}

public WebElement verifyEnabled_AddVaccineWastageAgentList(Properties properties) throws Exception {
try{
AddVaccineWastageAgentList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageAgentList.isEnabled()) {
throw new Exception("AddVaccineWastageAgentList is not Enabled");
}
return AddVaccineWastageAgentList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageAgentList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageAgentList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AddVaccineWastageAgentList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = AddVaccineWastageAgentList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_AddVaccineWastageAgentList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = AddVaccineWastageAgentList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AddVaccineWastageLotTextBox(String expectedValue, long millis) throws Exception {
AddVaccineWastageLotTextBox.clear();
if(expectedValue.trim().length()>0){
AddVaccineWastageLotTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddVaccineWastageLotTextBox(Properties properties){
AddVaccineWastageLotTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageLotTextBox(Properties properties){
AddVaccineWastageLotTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddVaccineWastageLotTextBox(){
return AddVaccineWastageLotTextBox.getAttribute("value");
}

public void assertText_AddVaccineWastageLotTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddVaccineWastageLotTextBox.getText());
}

public boolean verifyText_AddVaccineWastageLotTextBox(String expectedValue){
if(AddVaccineWastageLotTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddVaccineWastageLotTextBox(String attributeName, String expectedValue){
if(AddVaccineWastageLotTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageLotTextBox(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageLotTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageLotTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageLotTextBox(driver, properties)==null) return null;
}
AddVaccineWastageLotTextBox.isDisplayed();
return AddVaccineWastageLotTextBox;
}

public WebElement verifyEnabled_AddVaccineWastageLotTextBox(Properties properties) throws Exception {
try{
AddVaccineWastageLotTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageLotTextBox.isEnabled()) {
throw new Exception("AddVaccineWastageLotTextBox is not Enabled");
}
return AddVaccineWastageLotTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageLotTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageLotTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddVaccineWastageLotTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddVaccineWastageLotTextBox).perform();
AddVaccineWastageLotTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageLotButton(Properties properties){
AddVaccineWastageLotButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageLotButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddVaccineWastageLotButton).click(AddVaccineWastageLotButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageLotButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddVaccineWastageLotButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddVaccineWastageLotButton(String attributeName, String expectedValue){
if(AddVaccineWastageLotButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageLotButton(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageLotButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageLotButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageLotButton(driver, properties)==null) return null;
}
AddVaccineWastageLotButton.isDisplayed();
return AddVaccineWastageLotButton;
}

public WebElement verifyEnabled_AddVaccineWastageLotButton(Properties properties) throws Exception {
try{
AddVaccineWastageLotButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageLotButton.isEnabled()) {
throw new Exception("AddVaccineWastageLotButton is not Enabled");
}
return AddVaccineWastageLotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageLotButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageLotButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_AddVaccineWastageLotList(String attributeName, String expectedValue){
if(AddVaccineWastageLotList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageLotList(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageLotList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageLotList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageLotList(driver, properties)==null) return null;
}
AddVaccineWastageLotList.isDisplayed();
return AddVaccineWastageLotList;
}

public WebElement verifyEnabled_AddVaccineWastageLotList(Properties properties) throws Exception {
try{
AddVaccineWastageLotList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageLotList.isEnabled()) {
throw new Exception("AddVaccineWastageLotList is not Enabled");
}
return AddVaccineWastageLotList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageLotList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageLotList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AddVaccineWastageLotList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = AddVaccineWastageLotList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_AddVaccineWastageLotList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = AddVaccineWastageLotList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AddVaccineWastageDoseTextBox(String expectedValue, long millis) throws Exception {
AddVaccineWastageDoseTextBox.clear();
if(expectedValue.trim().length()>0){
AddVaccineWastageDoseTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddVaccineWastageDoseTextBox(Properties properties){
AddVaccineWastageDoseTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageDoseTextBox(Properties properties){
AddVaccineWastageDoseTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddVaccineWastageDoseTextBox(){
return AddVaccineWastageDoseTextBox.getAttribute("value");
}

public void assertText_AddVaccineWastageDoseTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddVaccineWastageDoseTextBox.getText());
}

public boolean verifyText_AddVaccineWastageDoseTextBox(String expectedValue){
if(AddVaccineWastageDoseTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddVaccineWastageDoseTextBox(String attributeName, String expectedValue){
if(AddVaccineWastageDoseTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageDoseTextBox(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageDoseTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageDoseTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageDoseTextBox(driver, properties)==null) return null;
}
AddVaccineWastageDoseTextBox.isDisplayed();
return AddVaccineWastageDoseTextBox;
}

public WebElement verifyEnabled_AddVaccineWastageDoseTextBox(Properties properties) throws Exception {
try{
AddVaccineWastageDoseTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageDoseTextBox.isEnabled()) {
throw new Exception("AddVaccineWastageDoseTextBox is not Enabled");
}
return AddVaccineWastageDoseTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageDoseTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageDoseTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddVaccineWastageDoseTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddVaccineWastageDoseTextBox).perform();
AddVaccineWastageDoseTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AddVaccineWastageReasonTextBox(String expectedValue, long millis) throws Exception {
AddVaccineWastageReasonTextBox.clear();
if(expectedValue.trim().length()>0){
AddVaccineWastageReasonTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddVaccineWastageReasonTextBox(Properties properties){
AddVaccineWastageReasonTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageReasonTextBox(Properties properties){
AddVaccineWastageReasonTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddVaccineWastageReasonTextBox(){
return AddVaccineWastageReasonTextBox.getAttribute("value");
}

public void assertText_AddVaccineWastageReasonTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddVaccineWastageReasonTextBox.getText());
}

public boolean verifyText_AddVaccineWastageReasonTextBox(String expectedValue){
if(AddVaccineWastageReasonTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddVaccineWastageReasonTextBox(String attributeName, String expectedValue){
if(AddVaccineWastageReasonTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageReasonTextBox(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageReasonTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageReasonTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageReasonTextBox(driver, properties)==null) return null;
}
AddVaccineWastageReasonTextBox.isDisplayed();
return AddVaccineWastageReasonTextBox;
}

public WebElement verifyEnabled_AddVaccineWastageReasonTextBox(Properties properties) throws Exception {
try{
AddVaccineWastageReasonTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageReasonTextBox.isEnabled()) {
throw new Exception("AddVaccineWastageReasonTextBox is not Enabled");
}
return AddVaccineWastageReasonTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageReasonTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageReasonTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddVaccineWastageReasonTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddVaccineWastageReasonTextBox).perform();
AddVaccineWastageReasonTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageReasonButton(Properties properties){
AddVaccineWastageReasonButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageReasonButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddVaccineWastageReasonButton).click(AddVaccineWastageReasonButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageReasonButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddVaccineWastageReasonButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddVaccineWastageReasonButton(String attributeName, String expectedValue){
if(AddVaccineWastageReasonButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageReasonButton(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageReasonButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageReasonButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageReasonButton(driver, properties)==null) return null;
}
AddVaccineWastageReasonButton.isDisplayed();
return AddVaccineWastageReasonButton;
}

public WebElement verifyEnabled_AddVaccineWastageReasonButton(Properties properties) throws Exception {
try{
AddVaccineWastageReasonButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageReasonButton.isEnabled()) {
throw new Exception("AddVaccineWastageReasonButton is not Enabled");
}
return AddVaccineWastageReasonButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageReasonButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageReasonButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_AddVaccineWastageReasonList(String attributeName, String expectedValue){
if(AddVaccineWastageReasonList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageReasonList(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageReasonList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageReasonList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageReasonList(driver, properties)==null) return null;
}
AddVaccineWastageReasonList.isDisplayed();
return AddVaccineWastageReasonList;
}

public WebElement verifyEnabled_AddVaccineWastageReasonList(Properties properties) throws Exception {
try{
AddVaccineWastageReasonList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageReasonList.isEnabled()) {
throw new Exception("AddVaccineWastageReasonList is not Enabled");
}
return AddVaccineWastageReasonList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageReasonList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageReasonList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AddVaccineWastageReasonList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = AddVaccineWastageReasonList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_AddVaccineWastageReasonList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = AddVaccineWastageReasonList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AddVaccineWastageProviderTextBox(String expectedValue, long millis) throws Exception {
AddVaccineWastageProviderTextBox.clear();
if(expectedValue.trim().length()>0){
AddVaccineWastageProviderTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddVaccineWastageProviderTextBox(Properties properties){
AddVaccineWastageProviderTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageProviderTextBox(Properties properties){
AddVaccineWastageProviderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddVaccineWastageProviderTextBox(){
return AddVaccineWastageProviderTextBox.getAttribute("value");
}

public void assertText_AddVaccineWastageProviderTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddVaccineWastageProviderTextBox.getText());
}

public boolean verifyText_AddVaccineWastageProviderTextBox(String expectedValue){
if(AddVaccineWastageProviderTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddVaccineWastageProviderTextBox(String attributeName, String expectedValue){
if(AddVaccineWastageProviderTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageProviderTextBox(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageProviderTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageProviderTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageProviderTextBox(driver, properties)==null) return null;
}
AddVaccineWastageProviderTextBox.isDisplayed();
return AddVaccineWastageProviderTextBox;
}

public WebElement verifyEnabled_AddVaccineWastageProviderTextBox(Properties properties) throws Exception {
try{
AddVaccineWastageProviderTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageProviderTextBox.isEnabled()) {
throw new Exception("AddVaccineWastageProviderTextBox is not Enabled");
}
return AddVaccineWastageProviderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageProviderTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageProviderTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddVaccineWastageProviderTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddVaccineWastageProviderTextBox).perform();
AddVaccineWastageProviderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageProviderButton(Properties properties){
AddVaccineWastageProviderButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageProviderButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddVaccineWastageProviderButton).click(AddVaccineWastageProviderButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageProviderButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddVaccineWastageProviderButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddVaccineWastageProviderButton(String attributeName, String expectedValue){
if(AddVaccineWastageProviderButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageProviderButton(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageProviderButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageProviderButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageProviderButton(driver, properties)==null) return null;
}
AddVaccineWastageProviderButton.isDisplayed();
return AddVaccineWastageProviderButton;
}

public WebElement verifyEnabled_AddVaccineWastageProviderButton(Properties properties) throws Exception {
try{
AddVaccineWastageProviderButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageProviderButton.isEnabled()) {
throw new Exception("AddVaccineWastageProviderButton is not Enabled");
}
return AddVaccineWastageProviderButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageProviderButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageProviderButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_AddVaccineWastageProviderList(String attributeName, String expectedValue){
if(AddVaccineWastageProviderList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageProviderList(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageProviderList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageProviderList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageProviderList(driver, properties)==null) return null;
}
AddVaccineWastageProviderList.isDisplayed();
return AddVaccineWastageProviderList;
}

public WebElement verifyEnabled_AddVaccineWastageProviderList(Properties properties) throws Exception {
try{
AddVaccineWastageProviderList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageProviderList.isEnabled()) {
throw new Exception("AddVaccineWastageProviderList is not Enabled");
}
return AddVaccineWastageProviderList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageProviderList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageProviderList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AddVaccineWastageProviderList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = AddVaccineWastageProviderList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_AddVaccineWastageProviderList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = AddVaccineWastageProviderList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AddVaccineWastageCommentTextBox(String expectedValue, long millis) throws Exception {
AddVaccineWastageCommentTextBox.clear();
if(expectedValue.trim().length()>0){
AddVaccineWastageCommentTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddVaccineWastageCommentTextBox(Properties properties){
AddVaccineWastageCommentTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageCommentTextBox(Properties properties){
AddVaccineWastageCommentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddVaccineWastageCommentTextBox(){
return AddVaccineWastageCommentTextBox.getAttribute("value");
}

public void assertText_AddVaccineWastageCommentTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddVaccineWastageCommentTextBox.getText());
}

public boolean verifyText_AddVaccineWastageCommentTextBox(String expectedValue){
if(AddVaccineWastageCommentTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddVaccineWastageCommentTextBox(String attributeName, String expectedValue){
if(AddVaccineWastageCommentTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageCommentTextBox(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageCommentTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageCommentTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageCommentTextBox(driver, properties)==null) return null;
}
AddVaccineWastageCommentTextBox.isDisplayed();
return AddVaccineWastageCommentTextBox;
}

public WebElement verifyEnabled_AddVaccineWastageCommentTextBox(Properties properties) throws Exception {
try{
AddVaccineWastageCommentTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageCommentTextBox.isEnabled()) {
throw new Exception("AddVaccineWastageCommentTextBox is not Enabled");
}
return AddVaccineWastageCommentTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageCommentTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageCommentTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddVaccineWastageCommentTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddVaccineWastageCommentTextBox).perform();
AddVaccineWastageCommentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageCancelButton(Properties properties){
AddVaccineWastageCancelButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageCancelButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddVaccineWastageCancelButton).click(AddVaccineWastageCancelButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageCancelButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddVaccineWastageCancelButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddVaccineWastageCancelButton(String attributeName, String expectedValue){
if(AddVaccineWastageCancelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageCancelButton(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageCancelButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageCancelButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageCancelButton(driver, properties)==null) return null;
}
AddVaccineWastageCancelButton.isDisplayed();
return AddVaccineWastageCancelButton;
}

public WebElement verifyEnabled_AddVaccineWastageCancelButton(Properties properties) throws Exception {
try{
AddVaccineWastageCancelButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageCancelButton.isEnabled()) {
throw new Exception("AddVaccineWastageCancelButton is not Enabled");
}
return AddVaccineWastageCancelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageCancelButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageCancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddVaccineWastageAcceptButton(Properties properties){
AddVaccineWastageAcceptButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageAcceptButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddVaccineWastageAcceptButton).click(AddVaccineWastageAcceptButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddVaccineWastageAcceptButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddVaccineWastageAcceptButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddVaccineWastageAcceptButton(String attributeName, String expectedValue){
if(AddVaccineWastageAcceptButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddVaccineWastageAcceptButton(WebDriver driver, Properties properties){
if (getElement_AddVaccineWastageAcceptButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VaccineWastage.PAGE, "AddVaccineWastageAcceptButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddVaccineWastageAcceptButton(driver, properties)==null) return null;
}
AddVaccineWastageAcceptButton.isDisplayed();
return AddVaccineWastageAcceptButton;
}

public WebElement verifyEnabled_AddVaccineWastageAcceptButton(Properties properties) throws Exception {
try{
AddVaccineWastageAcceptButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddVaccineWastageAcceptButton.isEnabled()) {
throw new Exception("AddVaccineWastageAcceptButton is not Enabled");
}
return AddVaccineWastageAcceptButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddVaccineWastageAcceptButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VaccineWastage.PAGE, "AddVaccineWastageAcceptButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "VaccineWastage [WastageParameterLabel]";
if (verifyPresent_WastageParameterLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VaccineWastage [WastageRowWebElement]";
if (verifyPresent_WastageRowWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VaccineWastage [AddVaccineWastageDateTextBox]";
if (verifyPresent_AddVaccineWastageDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VaccineWastage [AddVaccineWastageDateButton]";
if (verifyPresent_AddVaccineWastageDateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VaccineWastage [AddVaccineWastageAgentTextBox]";
if (verifyPresent_AddVaccineWastageAgentTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VaccineWastage [AddVaccineWastageAgentButton]";
if (verifyPresent_AddVaccineWastageAgentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VaccineWastage [AddVaccineWastageLotTextBox]";
if (verifyPresent_AddVaccineWastageLotTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VaccineWastage [AddVaccineWastageLotButton]";
if (verifyPresent_AddVaccineWastageLotButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VaccineWastage [AddVaccineWastageDoseTextBox]";
if (verifyPresent_AddVaccineWastageDoseTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VaccineWastage [AddVaccineWastageReasonTextBox]";
if (verifyPresent_AddVaccineWastageReasonTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VaccineWastage [AddVaccineWastageReasonButton]";
if (verifyPresent_AddVaccineWastageReasonButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VaccineWastage [AddVaccineWastageProviderTextBox]";
if (verifyPresent_AddVaccineWastageProviderTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VaccineWastage [AddVaccineWastageProviderButton]";
if (verifyPresent_AddVaccineWastageProviderButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VaccineWastage [AddVaccineWastageCommentTextBox]";
if (verifyPresent_AddVaccineWastageCommentTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VaccineWastage [AddVaccineWastageCancelButton]";
if (verifyPresent_AddVaccineWastageCancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VaccineWastage [AddVaccineWastageAcceptButton]";
if (verifyPresent_AddVaccineWastageAcceptButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
