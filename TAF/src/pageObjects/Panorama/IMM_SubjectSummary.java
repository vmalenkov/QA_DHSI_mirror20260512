package pageObjects.Panorama;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import selenium_custom.support.pagefactory.FileBasedElementLocatorFactory;
import selenium_custom.support.pagefactory.SearchWith;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.PageFactory;
import utility.Properties;
import utility.ObjectRepository;

public class IMM_SubjectSummary extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.IMM_SubjectSummary";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = IMM_SubjectSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubjectSummaryLabel")
private WebElement SubjectSummaryLabel;
private String defaultvalue_SubjectSummaryLabel = "Subject Summary";
public String defaultvalue_SubjectSummaryLabel (){
return defaultvalue_SubjectSummaryLabel;
}


@SearchWith (inPage = IMM_SubjectSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EncounterTotalLabel")
private WebElement EncounterTotalLabel;
private String defaultvalue_EncounterTotalLabel = "1 encounter(s) total";
public String defaultvalue_EncounterTotalLabel (){
return defaultvalue_EncounterTotalLabel;
}


@SearchWith (inPage = IMM_SubjectSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateLink")
private WebElement DateLink;

@SearchWith (inPage = IMM_SubjectSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EncounterDetailsLabel")
private WebElement EncounterDetailsLabel;
private String defaultvalue_EncounterDetailsLabel = "Encounter Details";
public String defaultvalue_EncounterDetailsLabel (){
return defaultvalue_EncounterDetailsLabel;
}


@SearchWith (inPage = IMM_SubjectSummary.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationLink")
private WebElement ImmunizationLink;

public void click_SubjectSummaryLabel(){
SubjectSummaryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubjectSummaryLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubjectSummaryLabel).click(SubjectSummaryLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubjectSummaryLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubjectSummaryLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SubjectSummaryLabel(){
return SubjectSummaryLabel.getText();
}

public void assertText_SubjectSummaryLabel(String expectedValue){
Assert.assertEquals(expectedValue, SubjectSummaryLabel.getText());
}

public boolean verifyText_SubjectSummaryLabel(String expectedValue){
if(SubjectSummaryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SubjectSummaryLabel(String attributeName, String expectedValue){
if(SubjectSummaryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubjectSummaryLabel(){
if (getElement_SubjectSummaryLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SubjectSummaryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SubjectSummaryLabel()==null) return null;
}
SubjectSummaryLabel.isDisplayed();
return SubjectSummaryLabel;
}

public WebElement verifyEnabled_SubjectSummaryLabel() throws Exception {
try{
SubjectSummaryLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SubjectSummaryLabel.isEnabled()) {
throw new Exception("SubjectSummaryLabel is not Enabled");
}
return SubjectSummaryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubjectSummaryLabel(){
try{
return waitForObject(this.PAGE, "SubjectSummaryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SubjectSummaryLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubjectSummaryLabel).perform();
SubjectSummaryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EncounterTotalLabel(){
EncounterTotalLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EncounterTotalLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EncounterTotalLabel).click(EncounterTotalLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EncounterTotalLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EncounterTotalLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_EncounterTotalLabel(){
return EncounterTotalLabel.getText();
}

public void assertText_EncounterTotalLabel(String expectedValue){
Assert.assertEquals(expectedValue, EncounterTotalLabel.getText());
}

public boolean verifyText_EncounterTotalLabel(String expectedValue){
if(EncounterTotalLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EncounterTotalLabel(String attributeName, String expectedValue){
if(EncounterTotalLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EncounterTotalLabel(){
if (getElement_EncounterTotalLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "EncounterTotalLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_EncounterTotalLabel()==null) return null;
}
EncounterTotalLabel.isDisplayed();
return EncounterTotalLabel;
}

public WebElement verifyEnabled_EncounterTotalLabel() throws Exception {
try{
EncounterTotalLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!EncounterTotalLabel.isEnabled()) {
throw new Exception("EncounterTotalLabel is not Enabled");
}
return EncounterTotalLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EncounterTotalLabel(){
try{
return waitForObject(this.PAGE, "EncounterTotalLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EncounterTotalLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EncounterTotalLabel).perform();
EncounterTotalLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DateLink(){
DateLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DateLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DateLink).click(DateLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DateLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DateLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_DateLink(){
return DateLink.getText();
}

public void assertText_DateLink(String expectedValue){
Assert.assertEquals(expectedValue, DateLink.getText());
}

public boolean verifyText_DateLink(String expectedValue){
if(DateLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateLink(String attributeName, String expectedValue){
if(DateLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateLink(){
if (getElement_DateLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DateLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DateLink()==null) return null;
}
DateLink.isDisplayed();
return DateLink;
}

public WebElement verifyEnabled_DateLink() throws Exception {
try{
DateLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DateLink.isEnabled()) {
throw new Exception("DateLink is not Enabled");
}
return DateLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateLink(){
try{
return waitForObject(this.PAGE, "DateLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DateLink).perform();
DateLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EncounterDetailsLabel(){
EncounterDetailsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EncounterDetailsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EncounterDetailsLabel).click(EncounterDetailsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EncounterDetailsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EncounterDetailsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_EncounterDetailsLabel(){
return EncounterDetailsLabel.getText();
}

public void assertText_EncounterDetailsLabel(String expectedValue){
Assert.assertEquals(expectedValue, EncounterDetailsLabel.getText());
}

public boolean verifyText_EncounterDetailsLabel(String expectedValue){
if(EncounterDetailsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EncounterDetailsLabel(String attributeName, String expectedValue){
if(EncounterDetailsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EncounterDetailsLabel(){
if (getElement_EncounterDetailsLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "EncounterDetailsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_EncounterDetailsLabel()==null) return null;
}
EncounterDetailsLabel.isDisplayed();
return EncounterDetailsLabel;
}

public WebElement verifyEnabled_EncounterDetailsLabel() throws Exception {
try{
EncounterDetailsLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!EncounterDetailsLabel.isEnabled()) {
throw new Exception("EncounterDetailsLabel is not Enabled");
}
return EncounterDetailsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EncounterDetailsLabel(){
try{
return waitForObject(this.PAGE, "EncounterDetailsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EncounterDetailsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EncounterDetailsLabel).perform();
EncounterDetailsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationLink(){
ImmunizationLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationLink).click(ImmunizationLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationLink(){
return ImmunizationLink.getText();
}

public void assertText_ImmunizationLink(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationLink.getText());
}

public boolean verifyText_ImmunizationLink(String expectedValue){
if(ImmunizationLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationLink(String attributeName, String expectedValue){
if(ImmunizationLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationLink(){
if (getElement_ImmunizationLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ImmunizationLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ImmunizationLink()==null) return null;
}
ImmunizationLink.isDisplayed();
return ImmunizationLink;
}

public WebElement verifyEnabled_ImmunizationLink() throws Exception {
try{
ImmunizationLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ImmunizationLink.isEnabled()) {
throw new Exception("ImmunizationLink is not Enabled");
}
return ImmunizationLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationLink(){
try{
return waitForObject(this.PAGE, "ImmunizationLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationLink).perform();
ImmunizationLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "IMM_SubjectSummary [SubjectSummaryLabel]";
if (verifyPresent_SubjectSummaryLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_SubjectSummary [EncounterTotalLabel]";
if (verifyPresent_EncounterTotalLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_SubjectSummary [DateLink]";
if (verifyPresent_DateLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_SubjectSummary [EncounterDetailsLabel]";
if (verifyPresent_EncounterDetailsLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_SubjectSummary [ImmunizationLink]";
if (verifyPresent_ImmunizationLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
