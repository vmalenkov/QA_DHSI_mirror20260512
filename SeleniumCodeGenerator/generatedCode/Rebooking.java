package pageObjects.CPP;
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

public class Rebooking extends  pageObjects.BasePage {

public static final String PAGE = "CPP.Rebooking";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CPP.json";

@SearchWith (inPage = Rebooking.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TitleLabel")
private WebElement TitleLabel;
private String defaultvalue_TitleLabel = "You already have an existing COVID-19 vaccination appointment";
public String defaultvalue_TitleLabel (){
return defaultvalue_TitleLabel;
}


@SearchWith (inPage = Rebooking.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelAppointmentLink")
private WebElement CancelAppointmentLink;

@SearchWith (inPage = Rebooking.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BackToMenuButton")
private WebElement BackToMenuButton;

@SearchWith (inPage = Rebooking.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ChangeAppointmentButton")
private WebElement ChangeAppointmentButton;

@SearchWith (inPage = Rebooking.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FullyVaccinatedLabel")
private WebElement FullyVaccinatedLabel;
private String defaultvalue_FullyVaccinatedLabel = "Our records indicate you have received all the necessary doses";
public String defaultvalue_FullyVaccinatedLabel (){
return defaultvalue_FullyVaccinatedLabel;
}


public void click_TitleLabel(Properties properties){
TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TitleLabel).click(TitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TitleLabel(){
return TitleLabel.getText();
}

public void assertText_TitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, TitleLabel.getText());
}

public boolean verifyText_TitleLabel(String expectedValue){
if(TitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TitleLabel(String attributeName, String expectedValue){
if(TitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TitleLabel(WebDriver driver, Properties properties){
if (getElement_TitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Rebooking.PAGE, "TitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TitleLabel(driver, properties)==null) return null;
}
TitleLabel.isDisplayed();
return TitleLabel;
}

public WebElement verifyEnabled_TitleLabel(Properties properties) throws Exception {
try{
TitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TitleLabel.isEnabled()) {
throw new Exception("TitleLabel is not Enabled");
}
return TitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Rebooking.PAGE, "TitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TitleLabel).perform();
TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelAppointmentLink(Properties properties){
CancelAppointmentLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelAppointmentLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelAppointmentLink).click(CancelAppointmentLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelAppointmentLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelAppointmentLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CancelAppointmentLink(){
return CancelAppointmentLink.getText();
}

public void assertText_CancelAppointmentLink(String expectedValue){
Assert.assertEquals(expectedValue, CancelAppointmentLink.getText());
}

public boolean verifyText_CancelAppointmentLink(String expectedValue){
if(CancelAppointmentLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CancelAppointmentLink(String attributeName, String expectedValue){
if(CancelAppointmentLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelAppointmentLink(WebDriver driver, Properties properties){
if (getElement_CancelAppointmentLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Rebooking.PAGE, "CancelAppointmentLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelAppointmentLink(driver, properties)==null) return null;
}
CancelAppointmentLink.isDisplayed();
return CancelAppointmentLink;
}

public WebElement verifyEnabled_CancelAppointmentLink(Properties properties) throws Exception {
try{
CancelAppointmentLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelAppointmentLink.isEnabled()) {
throw new Exception("CancelAppointmentLink is not Enabled");
}
return CancelAppointmentLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelAppointmentLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Rebooking.PAGE, "CancelAppointmentLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CancelAppointmentLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelAppointmentLink).perform();
CancelAppointmentLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToMenuButton(Properties properties){
BackToMenuButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToMenuButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BackToMenuButton).click(BackToMenuButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToMenuButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BackToMenuButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BackToMenuButton(String attributeName, String expectedValue){
if(BackToMenuButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BackToMenuButton(WebDriver driver, Properties properties){
if (getElement_BackToMenuButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Rebooking.PAGE, "BackToMenuButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BackToMenuButton(driver, properties)==null) return null;
}
BackToMenuButton.isDisplayed();
return BackToMenuButton;
}

public WebElement verifyEnabled_BackToMenuButton(Properties properties) throws Exception {
try{
BackToMenuButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BackToMenuButton.isEnabled()) {
throw new Exception("BackToMenuButton is not Enabled");
}
return BackToMenuButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BackToMenuButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Rebooking.PAGE, "BackToMenuButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ChangeAppointmentButton(Properties properties){
ChangeAppointmentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChangeAppointmentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ChangeAppointmentButton).click(ChangeAppointmentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChangeAppointmentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ChangeAppointmentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ChangeAppointmentButton(String attributeName, String expectedValue){
if(ChangeAppointmentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ChangeAppointmentButton(WebDriver driver, Properties properties){
if (getElement_ChangeAppointmentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Rebooking.PAGE, "ChangeAppointmentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ChangeAppointmentButton(driver, properties)==null) return null;
}
ChangeAppointmentButton.isDisplayed();
return ChangeAppointmentButton;
}

public WebElement verifyEnabled_ChangeAppointmentButton(Properties properties) throws Exception {
try{
ChangeAppointmentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ChangeAppointmentButton.isEnabled()) {
throw new Exception("ChangeAppointmentButton is not Enabled");
}
return ChangeAppointmentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ChangeAppointmentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Rebooking.PAGE, "ChangeAppointmentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FullyVaccinatedLabel(Properties properties){
FullyVaccinatedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FullyVaccinatedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FullyVaccinatedLabel).click(FullyVaccinatedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FullyVaccinatedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FullyVaccinatedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FullyVaccinatedLabel(){
return FullyVaccinatedLabel.getText();
}

public void assertText_FullyVaccinatedLabel(String expectedValue){
Assert.assertEquals(expectedValue, FullyVaccinatedLabel.getText());
}

public boolean verifyText_FullyVaccinatedLabel(String expectedValue){
if(FullyVaccinatedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FullyVaccinatedLabel(String attributeName, String expectedValue){
if(FullyVaccinatedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FullyVaccinatedLabel(WebDriver driver, Properties properties){
if (getElement_FullyVaccinatedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Rebooking.PAGE, "FullyVaccinatedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FullyVaccinatedLabel(driver, properties)==null) return null;
}
FullyVaccinatedLabel.isDisplayed();
return FullyVaccinatedLabel;
}

public WebElement verifyEnabled_FullyVaccinatedLabel(Properties properties) throws Exception {
try{
FullyVaccinatedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FullyVaccinatedLabel.isEnabled()) {
throw new Exception("FullyVaccinatedLabel is not Enabled");
}
return FullyVaccinatedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FullyVaccinatedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Rebooking.PAGE, "FullyVaccinatedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FullyVaccinatedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FullyVaccinatedLabel).perform();
FullyVaccinatedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "Rebooking [TitleLabel]";
if (verifyPresent_TitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Rebooking [CancelAppointmentLink]";
if (verifyPresent_CancelAppointmentLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Rebooking [BackToMenuButton]";
if (verifyPresent_BackToMenuButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Rebooking [ChangeAppointmentButton]";
if (verifyPresent_ChangeAppointmentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Rebooking [FullyVaccinatedLabel]";
if (verifyPresent_FullyVaccinatedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
