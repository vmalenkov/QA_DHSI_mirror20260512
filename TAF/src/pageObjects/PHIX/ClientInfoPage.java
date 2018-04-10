package pageObjects.PHIX;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import utility.Properties;
public class ClientInfoPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//tr [contains(@class,'ui-widget-content ui-panelgrid-even')][./td = 'First Name']/td[2]/.//td [@role='gridcell']")
private WebElement FirstNameLabel;

@FindBy(how=How.XPATH, using=".//tr [contains(@class,'ui-widget-content ui-panelgrid-even')][./td = 'Last Name']/td[2]/.//td [@role='gridcell']")
private WebElement LastNameLabel;

@FindBy(how=How.XPATH, using=".//tr [contains(@class,'ui-widget-content ui-panelgrid-even')][./td = 'Gender']/td[2]/.//td [@role='gridcell']")
private WebElement GenderLabel;

@FindBy(how=How.XPATH, using=".//tr [contains(@class,'ui-widget-content ui-panelgrid-odd')][./td = 'Date of Birth']/td[2]/.//td [@role='gridcell']")
private WebElement DateOfBirthLabel;

@FindBy(how=How.XPATH, using=".//tr [contains(@class,'ui-widget-content ui-panelgrid-even')][./td = 'Health Card Number']/td[2]/.//td [@role='gridcell']")
private WebElement HealthCardNumberLabel;

@FindBy(how=How.XPATH, using=".//tr [contains(@class,'ui-widget-content ui-panelgrid-odd')][./td = 'Address']/td[2]/.//td [@role='gridcell']")
private WebElement AddressLabel;

@FindBy(how=How.XPATH, using=".//tbody [@id='compareImmunizations:phixImms_data']")
private WebElement SibmuttedImmsWebElement;

public void click_FirstNameLabel(){
FirstNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameLabel).click(FirstNameLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FirstNameLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_FirstNameLabel(){
return FirstNameLabel.getText();
}

public void assertText_FirstNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, FirstNameLabel.getText());
}

public boolean verifyText_FirstNameLabel(String expectedValue){
if(FirstNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FirstNameLabel(String attributeName, String expectedValue){
if(FirstNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstNameLabel(){
try{
FirstNameLabel.isDisplayed();
return FirstNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstNameLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameLabel).perform();
FirstNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastNameLabel(){
LastNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastNameLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LastNameLabel).click(LastNameLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastNameLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastNameLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_LastNameLabel(){
return LastNameLabel.getText();
}

public void assertText_LastNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, LastNameLabel.getText());
}

public boolean verifyText_LastNameLabel(String expectedValue){
if(LastNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LastNameLabel(String attributeName, String expectedValue){
if(LastNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastNameLabel(){
try{
LastNameLabel.isDisplayed();
return LastNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastNameLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LastNameLabel).perform();
LastNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenderLabel(){
GenderLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenderLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(GenderLabel).click(GenderLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenderLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenderLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_GenderLabel(){
return GenderLabel.getText();
}

public void assertText_GenderLabel(String expectedValue){
Assert.assertEquals(expectedValue, GenderLabel.getText());
}

public boolean verifyText_GenderLabel(String expectedValue){
if(GenderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GenderLabel(String attributeName, String expectedValue){
if(GenderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenderLabel(){
try{
GenderLabel.isDisplayed();
return GenderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GenderLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(GenderLabel).perform();
GenderLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DateOfBirthLabel(){
DateOfBirthLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DateOfBirthLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DateOfBirthLabel).click(DateOfBirthLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DateOfBirthLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DateOfBirthLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_DateOfBirthLabel(){
return DateOfBirthLabel.getText();
}

public void assertText_DateOfBirthLabel(String expectedValue){
Assert.assertEquals(expectedValue, DateOfBirthLabel.getText());
}

public boolean verifyText_DateOfBirthLabel(String expectedValue){
if(DateOfBirthLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateOfBirthLabel(String attributeName, String expectedValue){
if(DateOfBirthLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateOfBirthLabel(){
try{
DateOfBirthLabel.isDisplayed();
return DateOfBirthLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateOfBirthLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DateOfBirthLabel).perform();
DateOfBirthLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HealthCardNumberLabel(){
HealthCardNumberLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HealthCardNumberLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HealthCardNumberLabel).click(HealthCardNumberLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HealthCardNumberLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HealthCardNumberLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HealthCardNumberLabel(){
return HealthCardNumberLabel.getText();
}

public void assertText_HealthCardNumberLabel(String expectedValue){
Assert.assertEquals(expectedValue, HealthCardNumberLabel.getText());
}

public boolean verifyText_HealthCardNumberLabel(String expectedValue){
if(HealthCardNumberLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HealthCardNumberLabel(String attributeName, String expectedValue){
if(HealthCardNumberLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HealthCardNumberLabel(){
try{
HealthCardNumberLabel.isDisplayed();
return HealthCardNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HealthCardNumberLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HealthCardNumberLabel).perform();
HealthCardNumberLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddressLabel(){
AddressLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddressLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddressLabel).click(AddressLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddressLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddressLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_AddressLabel(){
return AddressLabel.getText();
}

public void assertText_AddressLabel(String expectedValue){
Assert.assertEquals(expectedValue, AddressLabel.getText());
}

public boolean verifyText_AddressLabel(String expectedValue){
if(AddressLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddressLabel(String attributeName, String expectedValue){
if(AddressLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressLabel(){
try{
AddressLabel.isDisplayed();
return AddressLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddressLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddressLabel).perform();
AddressLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SibmuttedImmsWebElement(){
SibmuttedImmsWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SibmuttedImmsWebElement(){
return SibmuttedImmsWebElement.getText();
}

public void assertText_SibmuttedImmsWebElement(String expectedValue){
Assert.assertEquals(expectedValue, SibmuttedImmsWebElement.getText());
}

public boolean verifyText_SibmuttedImmsWebElement(String expectedValue){
if(SibmuttedImmsWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SibmuttedImmsWebElement(String attributeName, String expectedValue){
if(SibmuttedImmsWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SibmuttedImmsWebElement(){
try{
SibmuttedImmsWebElement.isDisplayed();
return SibmuttedImmsWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
