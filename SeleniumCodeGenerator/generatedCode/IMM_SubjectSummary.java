package pageObjects.Panorama;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import utility.Properties;
public class IMM_SubjectSummary extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='pageTitle']")
private WebElement SubjectSummaryLabel;
private String defaultvalue_SubjectSummaryLabel = "Subject Summary                                 ";
public String defaultvalue_SubjectSummaryLabel (){
return defaultvalue_SubjectSummaryLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='noninvencounters_483467']/div[1]/table/tbody/tr/td[1]")
private WebElement EncounterTotalLabel;
private String defaultvalue_EncounterTotalLabel = "1 encounter(s) total";
public String defaultvalue_EncounterTotalLabel (){
return defaultvalue_EncounterTotalLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='viewSubjectSummaryForm:tableEncounterGroupList_:3:encGroupSectionId_:tableNonInvNonEpEncounters:0:textEncounterDate']")
private WebElement DateLink;

@FindBy(how=How.XPATH, using=".//*[@id='pageTitle']")
private WebElement EncounterDetailsLabel;
private String defaultvalue_EncounterDetailsLabel = "Encounter Details                                 ";
public String defaultvalue_EncounterDetailsLabel (){
return defaultvalue_EncounterDetailsLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='formEncounter:immsDataTable:0:immsItem']")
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
try{
SubjectSummaryLabel.isDisplayed();
return SubjectSummaryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
EncounterTotalLabel.isDisplayed();
return EncounterTotalLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
DateLink.isDisplayed();
return DateLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
EncounterDetailsLabel.isDisplayed();
return EncounterDetailsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ImmunizationLink.isDisplayed();
return ImmunizationLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationLink).perform();
ImmunizationLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
