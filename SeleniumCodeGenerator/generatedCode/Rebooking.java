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


@SearchWith (inPage = Rebooking.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FourthDoseLabel")
private WebElement FourthDoseLabel;
private String defaultvalue_FourthDoseLabel = "COVID-19 vaccine 4th dose";
public String defaultvalue_FourthDoseLabel (){
return defaultvalue_FourthDoseLabel;
}


@SearchWith (inPage = Rebooking.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FifthDoseLabel")
private WebElement FifthDoseLabel;
private String defaultvalue_FifthDoseLabel = "COVID-19 vaccine 5th dose";
public String defaultvalue_FifthDoseLabel (){
return defaultvalue_FifthDoseLabel;
}


@SearchWith (inPage = Rebooking.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

@SearchWith (inPage = Rebooking.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelYesButton")
private WebElement CancelYesButton;

@SearchWith (inPage = Rebooking.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelNoButton")
private WebElement CancelNoButton;

@SearchWith (inPage = Rebooking.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelConfirmationLabel")
private WebElement CancelConfirmationLabel;
private String defaultvalue_CancelConfirmationLabel = "Your appointment has been cancelled";
public String defaultvalue_CancelConfirmationLabel (){
return defaultvalue_CancelConfirmationLabel;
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

public void click_FourthDoseLabel(Properties properties){
FourthDoseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FourthDoseLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FourthDoseLabel).click(FourthDoseLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FourthDoseLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FourthDoseLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FourthDoseLabel(){
return FourthDoseLabel.getText();
}

public void assertText_FourthDoseLabel(String expectedValue){
Assert.assertEquals(expectedValue, FourthDoseLabel.getText());
}

public boolean verifyText_FourthDoseLabel(String expectedValue){
if(FourthDoseLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FourthDoseLabel(String attributeName, String expectedValue){
if(FourthDoseLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FourthDoseLabel(WebDriver driver, Properties properties){
if (getElement_FourthDoseLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Rebooking.PAGE, "FourthDoseLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FourthDoseLabel(driver, properties)==null) return null;
}
FourthDoseLabel.isDisplayed();
return FourthDoseLabel;
}

public WebElement verifyEnabled_FourthDoseLabel(Properties properties) throws Exception {
try{
FourthDoseLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FourthDoseLabel.isEnabled()) {
throw new Exception("FourthDoseLabel is not Enabled");
}
return FourthDoseLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FourthDoseLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Rebooking.PAGE, "FourthDoseLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FourthDoseLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FourthDoseLabel).perform();
FourthDoseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FifthDoseLabel(Properties properties){
FifthDoseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FifthDoseLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FifthDoseLabel).click(FifthDoseLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FifthDoseLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FifthDoseLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FifthDoseLabel(){
return FifthDoseLabel.getText();
}

public void assertText_FifthDoseLabel(String expectedValue){
Assert.assertEquals(expectedValue, FifthDoseLabel.getText());
}

public boolean verifyText_FifthDoseLabel(String expectedValue){
if(FifthDoseLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FifthDoseLabel(String attributeName, String expectedValue){
if(FifthDoseLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FifthDoseLabel(WebDriver driver, Properties properties){
if (getElement_FifthDoseLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Rebooking.PAGE, "FifthDoseLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FifthDoseLabel(driver, properties)==null) return null;
}
FifthDoseLabel.isDisplayed();
return FifthDoseLabel;
}

public WebElement verifyEnabled_FifthDoseLabel(Properties properties) throws Exception {
try{
FifthDoseLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FifthDoseLabel.isEnabled()) {
throw new Exception("FifthDoseLabel is not Enabled");
}
return FifthDoseLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FifthDoseLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Rebooking.PAGE, "FifthDoseLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FifthDoseLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FifthDoseLabel).perform();
FifthDoseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton(Properties properties){
CancelButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelButton).click(CancelButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelButton(String attributeName, String expectedValue){
if(CancelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelButton(WebDriver driver, Properties properties){
if (getElement_CancelButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Rebooking.PAGE, "CancelButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelButton(driver, properties)==null) return null;
}
CancelButton.isDisplayed();
return CancelButton;
}

public WebElement verifyEnabled_CancelButton(Properties properties) throws Exception {
try{
CancelButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelButton.isEnabled()) {
throw new Exception("CancelButton is not Enabled");
}
return CancelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Rebooking.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelYesButton(Properties properties){
CancelYesButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelYesButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelYesButton).click(CancelYesButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelYesButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelYesButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelYesButton(String attributeName, String expectedValue){
if(CancelYesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelYesButton(WebDriver driver, Properties properties){
if (getElement_CancelYesButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Rebooking.PAGE, "CancelYesButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelYesButton(driver, properties)==null) return null;
}
CancelYesButton.isDisplayed();
return CancelYesButton;
}

public WebElement verifyEnabled_CancelYesButton(Properties properties) throws Exception {
try{
CancelYesButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelYesButton.isEnabled()) {
throw new Exception("CancelYesButton is not Enabled");
}
return CancelYesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelYesButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Rebooking.PAGE, "CancelYesButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelNoButton(Properties properties){
CancelNoButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelNoButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelNoButton).click(CancelNoButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelNoButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelNoButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelNoButton(String attributeName, String expectedValue){
if(CancelNoButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelNoButton(WebDriver driver, Properties properties){
if (getElement_CancelNoButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Rebooking.PAGE, "CancelNoButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelNoButton(driver, properties)==null) return null;
}
CancelNoButton.isDisplayed();
return CancelNoButton;
}

public WebElement verifyEnabled_CancelNoButton(Properties properties) throws Exception {
try{
CancelNoButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelNoButton.isEnabled()) {
throw new Exception("CancelNoButton is not Enabled");
}
return CancelNoButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelNoButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Rebooking.PAGE, "CancelNoButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelConfirmationLabel(Properties properties){
CancelConfirmationLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelConfirmationLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelConfirmationLabel).click(CancelConfirmationLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelConfirmationLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelConfirmationLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CancelConfirmationLabel(){
return CancelConfirmationLabel.getText();
}

public void assertText_CancelConfirmationLabel(String expectedValue){
Assert.assertEquals(expectedValue, CancelConfirmationLabel.getText());
}

public boolean verifyText_CancelConfirmationLabel(String expectedValue){
if(CancelConfirmationLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CancelConfirmationLabel(String attributeName, String expectedValue){
if(CancelConfirmationLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelConfirmationLabel(WebDriver driver, Properties properties){
if (getElement_CancelConfirmationLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Rebooking.PAGE, "CancelConfirmationLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelConfirmationLabel(driver, properties)==null) return null;
}
CancelConfirmationLabel.isDisplayed();
return CancelConfirmationLabel;
}

public WebElement verifyEnabled_CancelConfirmationLabel(Properties properties) throws Exception {
try{
CancelConfirmationLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelConfirmationLabel.isEnabled()) {
throw new Exception("CancelConfirmationLabel is not Enabled");
}
return CancelConfirmationLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelConfirmationLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Rebooking.PAGE, "CancelConfirmationLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CancelConfirmationLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelConfirmationLabel).perform();
CancelConfirmationLabel.click();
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
action = "Rebooking [FourthDoseLabel]";
if (verifyPresent_FourthDoseLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Rebooking [FifthDoseLabel]";
if (verifyPresent_FifthDoseLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Rebooking [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Rebooking [CancelYesButton]";
if (verifyPresent_CancelYesButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Rebooking [CancelNoButton]";
if (verifyPresent_CancelNoButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Rebooking [CancelConfirmationLabel]";
if (verifyPresent_CancelConfirmationLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
