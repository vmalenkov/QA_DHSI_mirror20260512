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

public class DownloadCertificate extends  pageObjects.BasePage {

public static final String PAGE = "CPP.DownloadCertificate";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CPP.json";

@SearchWith (inPage = DownloadCertificate.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TitleLabel")
private WebElement TitleLabel;
private String defaultvalue_TitleLabel = "Enhanced vaccine certificate";
public String defaultvalue_TitleLabel (){
return defaultvalue_TitleLabel;
}


@SearchWith (inPage = DownloadCertificate.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DownloadCertificateButton")
private WebElement DownloadCertificateButton;

@SearchWith (inPage = DownloadCertificate.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BackToMenuButton")
private WebElement BackToMenuButton;

@SearchWith (inPage = DownloadCertificate.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastVaccineDateLabel")
private WebElement LastVaccineDateLabel;

@SearchWith (inPage = DownloadCertificate.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VaccineHistoryCardLabel")
private WebElement VaccineHistoryCardLabel;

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
ObjectRepository.updateRepository(DownloadCertificate.PAGE, "TitleLabel");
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
return waitForObject(driver, properties, DownloadCertificate.PAGE, "TitleLabel");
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

public void click_DownloadCertificateButton(Properties properties){
DownloadCertificateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DownloadCertificateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DownloadCertificateButton).click(DownloadCertificateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DownloadCertificateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DownloadCertificateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DownloadCertificateButton(String attributeName, String expectedValue){
if(DownloadCertificateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DownloadCertificateButton(WebDriver driver, Properties properties){
if (getElement_DownloadCertificateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(DownloadCertificate.PAGE, "DownloadCertificateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DownloadCertificateButton(driver, properties)==null) return null;
}
DownloadCertificateButton.isDisplayed();
return DownloadCertificateButton;
}

public WebElement verifyEnabled_DownloadCertificateButton(Properties properties) throws Exception {
try{
DownloadCertificateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DownloadCertificateButton.isEnabled()) {
throw new Exception("DownloadCertificateButton is not Enabled");
}
return DownloadCertificateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DownloadCertificateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, DownloadCertificate.PAGE, "DownloadCertificateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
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
ObjectRepository.updateRepository(DownloadCertificate.PAGE, "BackToMenuButton");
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
return waitForObject(driver, properties, DownloadCertificate.PAGE, "BackToMenuButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_LastVaccineDateLabel(Properties properties){
LastVaccineDateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastVaccineDateLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastVaccineDateLabel).click(LastVaccineDateLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastVaccineDateLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastVaccineDateLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LastVaccineDateLabel(){
return LastVaccineDateLabel.getText();
}

public void assertText_LastVaccineDateLabel(String expectedValue){
Assert.assertEquals(expectedValue, LastVaccineDateLabel.getText());
}

public boolean verifyText_LastVaccineDateLabel(String expectedValue){
if(LastVaccineDateLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LastVaccineDateLabel(String attributeName, String expectedValue){
if(LastVaccineDateLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastVaccineDateLabel(WebDriver driver, Properties properties){
if (getElement_LastVaccineDateLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(DownloadCertificate.PAGE, "LastVaccineDateLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LastVaccineDateLabel(driver, properties)==null) return null;
}
LastVaccineDateLabel.isDisplayed();
return LastVaccineDateLabel;
}

public WebElement verifyEnabled_LastVaccineDateLabel(Properties properties) throws Exception {
try{
LastVaccineDateLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LastVaccineDateLabel.isEnabled()) {
throw new Exception("LastVaccineDateLabel is not Enabled");
}
return LastVaccineDateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastVaccineDateLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, DownloadCertificate.PAGE, "LastVaccineDateLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastVaccineDateLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastVaccineDateLabel).perform();
LastVaccineDateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VaccineHistoryCardLabel(Properties properties){
VaccineHistoryCardLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VaccineHistoryCardLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VaccineHistoryCardLabel).click(VaccineHistoryCardLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VaccineHistoryCardLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", VaccineHistoryCardLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VaccineHistoryCardLabel(){
return VaccineHistoryCardLabel.getText();
}

public void assertText_VaccineHistoryCardLabel(String expectedValue){
Assert.assertEquals(expectedValue, VaccineHistoryCardLabel.getText());
}

public boolean verifyText_VaccineHistoryCardLabel(String expectedValue){
if(VaccineHistoryCardLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VaccineHistoryCardLabel(String attributeName, String expectedValue){
if(VaccineHistoryCardLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VaccineHistoryCardLabel(WebDriver driver, Properties properties){
if (getElement_VaccineHistoryCardLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(DownloadCertificate.PAGE, "VaccineHistoryCardLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VaccineHistoryCardLabel(driver, properties)==null) return null;
}
VaccineHistoryCardLabel.isDisplayed();
return VaccineHistoryCardLabel;
}

public WebElement verifyEnabled_VaccineHistoryCardLabel(Properties properties) throws Exception {
try{
VaccineHistoryCardLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VaccineHistoryCardLabel.isEnabled()) {
throw new Exception("VaccineHistoryCardLabel is not Enabled");
}
return VaccineHistoryCardLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VaccineHistoryCardLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, DownloadCertificate.PAGE, "VaccineHistoryCardLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VaccineHistoryCardLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VaccineHistoryCardLabel).perform();
VaccineHistoryCardLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "DownloadCertificate [TitleLabel]";
if (verifyPresent_TitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "DownloadCertificate [DownloadCertificateButton]";
if (verifyPresent_DownloadCertificateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "DownloadCertificate [BackToMenuButton]";
if (verifyPresent_BackToMenuButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "DownloadCertificate [LastVaccineDateLabel]";
if (verifyPresent_LastVaccineDateLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "DownloadCertificate [VaccineHistoryCardLabel]";
if (verifyPresent_VaccineHistoryCardLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
