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

public class VABProxyInfo extends  pageObjects.BasePage {

public static final String PAGE = "CPP.VABProxyInfo";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CPP.json";

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "YesRadioButton")
private WebElement YesRadioButton;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NoRadioButton")
private WebElement NoRadioButton;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProxyNameTextBox")
private WebElement ProxyNameTextBox;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProxyPhoneTextBox")
private WebElement ProxyPhoneTextBox;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RelationshipLabel")
private WebElement RelationshipLabel;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ParentLabel")
private WebElement ParentLabel;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SpouseLabel")
private WebElement SpouseLabel;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ChildLabel")
private WebElement ChildLabel;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FriendLabel")
private WebElement FriendLabel;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GrandparentLabel")
private WebElement GrandparentLabel;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RoommateLabel")
private WebElement RoommateLabel;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "POALabel")
private WebElement POALabel;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SDMLabel")
private WebElement SDMLabel;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OtherLabel")
private WebElement OtherLabel;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HealthCareRadioButton")
private WebElement HealthCareRadioButton;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunocompromisedRadioButton")
private WebElement ImmunocompromisedRadioButton;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Age18OrAboveRadioButton")
private WebElement Age18OrAboveRadioButton;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContinueButton")
private WebElement ContinueButton;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectEligibilityButton")
private WebElement SelectEligibilityButton;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstLabel")
private WebElement FirstLabel;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SecondLabel")
private WebElement SecondLabel;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SecondNonHCLabel")
private WebElement SecondNonHCLabel;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Booster5PlusLabel")
private WebElement Booster5PlusLabel;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Booster12PlusHCLabel")
private WebElement Booster12PlusHCLabel;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BoosterNonHCLabel")
private WebElement BoosterNonHCLabel;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BoosterJanssenLabel")
private WebElement BoosterJanssenLabel;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FourthImmunocompromisedLabel")
private WebElement FourthImmunocompromisedLabel;

@SearchWith (inPage = VABProxyInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FourthNonHCLabel")
private WebElement FourthNonHCLabel;

public boolean verifyAttribute_YesRadioButton(String attributeName, String expectedValue){
if(YesRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_YesRadioButton(WebDriver driver, Properties properties){
if (getElement_YesRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "YesRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_YesRadioButton(driver, properties)==null) return null;
}
YesRadioButton.isDisplayed();
return YesRadioButton;
}

public WebElement verifyEnabled_YesRadioButton(Properties properties) throws Exception {
try{
YesRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!YesRadioButton.isEnabled()) {
throw new Exception("YesRadioButton is not Enabled");
}
return YesRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_YesRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "YesRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_YesRadioButton(Properties properties){
if(!YesRadioButton.isSelected()){
YesRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_YesRadioButton(){
return YesRadioButton.isSelected();
}

public boolean verifyAttribute_NoRadioButton(String attributeName, String expectedValue){
if(NoRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NoRadioButton(WebDriver driver, Properties properties){
if (getElement_NoRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "NoRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NoRadioButton(driver, properties)==null) return null;
}
NoRadioButton.isDisplayed();
return NoRadioButton;
}

public WebElement verifyEnabled_NoRadioButton(Properties properties) throws Exception {
try{
NoRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NoRadioButton.isEnabled()) {
throw new Exception("NoRadioButton is not Enabled");
}
return NoRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NoRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "NoRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_NoRadioButton(Properties properties){
if(!NoRadioButton.isSelected()){
NoRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_NoRadioButton(){
return NoRadioButton.isSelected();
}

public void fill_ProxyNameTextBox(String expectedValue, long millis) throws Exception {
ProxyNameTextBox.clear();
if(expectedValue.trim().length()>0){
ProxyNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProxyNameTextBox(Properties properties){
ProxyNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProxyNameTextBox(Properties properties){
ProxyNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProxyNameTextBox(){
return ProxyNameTextBox.getAttribute("value");
}

public void assertText_ProxyNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProxyNameTextBox.getText());
}

public boolean verifyText_ProxyNameTextBox(String expectedValue){
if(ProxyNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProxyNameTextBox(String attributeName, String expectedValue){
if(ProxyNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProxyNameTextBox(WebDriver driver, Properties properties){
if (getElement_ProxyNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "ProxyNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProxyNameTextBox(driver, properties)==null) return null;
}
ProxyNameTextBox.isDisplayed();
return ProxyNameTextBox;
}

public WebElement verifyEnabled_ProxyNameTextBox(Properties properties) throws Exception {
try{
ProxyNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProxyNameTextBox.isEnabled()) {
throw new Exception("ProxyNameTextBox is not Enabled");
}
return ProxyNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProxyNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "ProxyNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProxyNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProxyNameTextBox).perform();
ProxyNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ProxyPhoneTextBox(String expectedValue, long millis) throws Exception {
ProxyPhoneTextBox.clear();
if(expectedValue.trim().length()>0){
ProxyPhoneTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProxyPhoneTextBox(Properties properties){
ProxyPhoneTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProxyPhoneTextBox(Properties properties){
ProxyPhoneTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProxyPhoneTextBox(){
return ProxyPhoneTextBox.getAttribute("value");
}

public void assertText_ProxyPhoneTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProxyPhoneTextBox.getText());
}

public boolean verifyText_ProxyPhoneTextBox(String expectedValue){
if(ProxyPhoneTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProxyPhoneTextBox(String attributeName, String expectedValue){
if(ProxyPhoneTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProxyPhoneTextBox(WebDriver driver, Properties properties){
if (getElement_ProxyPhoneTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "ProxyPhoneTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProxyPhoneTextBox(driver, properties)==null) return null;
}
ProxyPhoneTextBox.isDisplayed();
return ProxyPhoneTextBox;
}

public WebElement verifyEnabled_ProxyPhoneTextBox(Properties properties) throws Exception {
try{
ProxyPhoneTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProxyPhoneTextBox.isEnabled()) {
throw new Exception("ProxyPhoneTextBox is not Enabled");
}
return ProxyPhoneTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProxyPhoneTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "ProxyPhoneTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProxyPhoneTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProxyPhoneTextBox).perform();
ProxyPhoneTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipLabel(Properties properties){
RelationshipLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RelationshipLabel).click(RelationshipLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelationshipLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RelationshipLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RelationshipLabel(){
return RelationshipLabel.getText();
}

public void assertText_RelationshipLabel(String expectedValue){
Assert.assertEquals(expectedValue, RelationshipLabel.getText());
}

public boolean verifyText_RelationshipLabel(String expectedValue){
if(RelationshipLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RelationshipLabel(String attributeName, String expectedValue){
if(RelationshipLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RelationshipLabel(WebDriver driver, Properties properties){
if (getElement_RelationshipLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "RelationshipLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RelationshipLabel(driver, properties)==null) return null;
}
RelationshipLabel.isDisplayed();
return RelationshipLabel;
}

public WebElement verifyEnabled_RelationshipLabel(Properties properties) throws Exception {
try{
RelationshipLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RelationshipLabel.isEnabled()) {
throw new Exception("RelationshipLabel is not Enabled");
}
return RelationshipLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RelationshipLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "RelationshipLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RelationshipLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RelationshipLabel).perform();
RelationshipLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ParentLabel(Properties properties){
ParentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ParentLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ParentLabel).click(ParentLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ParentLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ParentLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ParentLabel(){
return ParentLabel.getText();
}

public void assertText_ParentLabel(String expectedValue){
Assert.assertEquals(expectedValue, ParentLabel.getText());
}

public boolean verifyText_ParentLabel(String expectedValue){
if(ParentLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ParentLabel(String attributeName, String expectedValue){
if(ParentLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ParentLabel(WebDriver driver, Properties properties){
if (getElement_ParentLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "ParentLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ParentLabel(driver, properties)==null) return null;
}
ParentLabel.isDisplayed();
return ParentLabel;
}

public WebElement verifyEnabled_ParentLabel(Properties properties) throws Exception {
try{
ParentLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ParentLabel.isEnabled()) {
throw new Exception("ParentLabel is not Enabled");
}
return ParentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ParentLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "ParentLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ParentLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ParentLabel).perform();
ParentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SpouseLabel(Properties properties){
SpouseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SpouseLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SpouseLabel).click(SpouseLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SpouseLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SpouseLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SpouseLabel(){
return SpouseLabel.getText();
}

public void assertText_SpouseLabel(String expectedValue){
Assert.assertEquals(expectedValue, SpouseLabel.getText());
}

public boolean verifyText_SpouseLabel(String expectedValue){
if(SpouseLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SpouseLabel(String attributeName, String expectedValue){
if(SpouseLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SpouseLabel(WebDriver driver, Properties properties){
if (getElement_SpouseLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "SpouseLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SpouseLabel(driver, properties)==null) return null;
}
SpouseLabel.isDisplayed();
return SpouseLabel;
}

public WebElement verifyEnabled_SpouseLabel(Properties properties) throws Exception {
try{
SpouseLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SpouseLabel.isEnabled()) {
throw new Exception("SpouseLabel is not Enabled");
}
return SpouseLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SpouseLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "SpouseLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SpouseLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SpouseLabel).perform();
SpouseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChildLabel(Properties properties){
ChildLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChildLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ChildLabel).click(ChildLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChildLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ChildLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ChildLabel(){
return ChildLabel.getText();
}

public void assertText_ChildLabel(String expectedValue){
Assert.assertEquals(expectedValue, ChildLabel.getText());
}

public boolean verifyText_ChildLabel(String expectedValue){
if(ChildLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ChildLabel(String attributeName, String expectedValue){
if(ChildLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ChildLabel(WebDriver driver, Properties properties){
if (getElement_ChildLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "ChildLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ChildLabel(driver, properties)==null) return null;
}
ChildLabel.isDisplayed();
return ChildLabel;
}

public WebElement verifyEnabled_ChildLabel(Properties properties) throws Exception {
try{
ChildLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ChildLabel.isEnabled()) {
throw new Exception("ChildLabel is not Enabled");
}
return ChildLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ChildLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "ChildLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ChildLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ChildLabel).perform();
ChildLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FriendLabel(Properties properties){
FriendLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FriendLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FriendLabel).click(FriendLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FriendLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FriendLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FriendLabel(){
return FriendLabel.getText();
}

public void assertText_FriendLabel(String expectedValue){
Assert.assertEquals(expectedValue, FriendLabel.getText());
}

public boolean verifyText_FriendLabel(String expectedValue){
if(FriendLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FriendLabel(String attributeName, String expectedValue){
if(FriendLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FriendLabel(WebDriver driver, Properties properties){
if (getElement_FriendLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "FriendLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FriendLabel(driver, properties)==null) return null;
}
FriendLabel.isDisplayed();
return FriendLabel;
}

public WebElement verifyEnabled_FriendLabel(Properties properties) throws Exception {
try{
FriendLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FriendLabel.isEnabled()) {
throw new Exception("FriendLabel is not Enabled");
}
return FriendLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FriendLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "FriendLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FriendLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FriendLabel).perform();
FriendLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GrandparentLabel(Properties properties){
GrandparentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GrandparentLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GrandparentLabel).click(GrandparentLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GrandparentLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GrandparentLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_GrandparentLabel(){
return GrandparentLabel.getText();
}

public void assertText_GrandparentLabel(String expectedValue){
Assert.assertEquals(expectedValue, GrandparentLabel.getText());
}

public boolean verifyText_GrandparentLabel(String expectedValue){
if(GrandparentLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GrandparentLabel(String attributeName, String expectedValue){
if(GrandparentLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GrandparentLabel(WebDriver driver, Properties properties){
if (getElement_GrandparentLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "GrandparentLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GrandparentLabel(driver, properties)==null) return null;
}
GrandparentLabel.isDisplayed();
return GrandparentLabel;
}

public WebElement verifyEnabled_GrandparentLabel(Properties properties) throws Exception {
try{
GrandparentLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GrandparentLabel.isEnabled()) {
throw new Exception("GrandparentLabel is not Enabled");
}
return GrandparentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GrandparentLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "GrandparentLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GrandparentLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GrandparentLabel).perform();
GrandparentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RoommateLabel(Properties properties){
RoommateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RoommateLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RoommateLabel).click(RoommateLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RoommateLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RoommateLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RoommateLabel(){
return RoommateLabel.getText();
}

public void assertText_RoommateLabel(String expectedValue){
Assert.assertEquals(expectedValue, RoommateLabel.getText());
}

public boolean verifyText_RoommateLabel(String expectedValue){
if(RoommateLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RoommateLabel(String attributeName, String expectedValue){
if(RoommateLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RoommateLabel(WebDriver driver, Properties properties){
if (getElement_RoommateLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "RoommateLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RoommateLabel(driver, properties)==null) return null;
}
RoommateLabel.isDisplayed();
return RoommateLabel;
}

public WebElement verifyEnabled_RoommateLabel(Properties properties) throws Exception {
try{
RoommateLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RoommateLabel.isEnabled()) {
throw new Exception("RoommateLabel is not Enabled");
}
return RoommateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RoommateLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "RoommateLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RoommateLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RoommateLabel).perform();
RoommateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_POALabel(Properties properties){
POALabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_POALabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(POALabel).click(POALabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_POALabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", POALabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_POALabel(){
return POALabel.getText();
}

public void assertText_POALabel(String expectedValue){
Assert.assertEquals(expectedValue, POALabel.getText());
}

public boolean verifyText_POALabel(String expectedValue){
if(POALabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_POALabel(String attributeName, String expectedValue){
if(POALabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_POALabel(WebDriver driver, Properties properties){
if (getElement_POALabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "POALabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_POALabel(driver, properties)==null) return null;
}
POALabel.isDisplayed();
return POALabel;
}

public WebElement verifyEnabled_POALabel(Properties properties) throws Exception {
try{
POALabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!POALabel.isEnabled()) {
throw new Exception("POALabel is not Enabled");
}
return POALabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_POALabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "POALabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_POALabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(POALabel).perform();
POALabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SDMLabel(Properties properties){
SDMLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SDMLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SDMLabel).click(SDMLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SDMLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SDMLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SDMLabel(){
return SDMLabel.getText();
}

public void assertText_SDMLabel(String expectedValue){
Assert.assertEquals(expectedValue, SDMLabel.getText());
}

public boolean verifyText_SDMLabel(String expectedValue){
if(SDMLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SDMLabel(String attributeName, String expectedValue){
if(SDMLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SDMLabel(WebDriver driver, Properties properties){
if (getElement_SDMLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "SDMLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SDMLabel(driver, properties)==null) return null;
}
SDMLabel.isDisplayed();
return SDMLabel;
}

public WebElement verifyEnabled_SDMLabel(Properties properties) throws Exception {
try{
SDMLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SDMLabel.isEnabled()) {
throw new Exception("SDMLabel is not Enabled");
}
return SDMLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SDMLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "SDMLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SDMLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SDMLabel).perform();
SDMLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OtherLabel(Properties properties){
OtherLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OtherLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OtherLabel).click(OtherLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OtherLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OtherLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OtherLabel(){
return OtherLabel.getText();
}

public void assertText_OtherLabel(String expectedValue){
Assert.assertEquals(expectedValue, OtherLabel.getText());
}

public boolean verifyText_OtherLabel(String expectedValue){
if(OtherLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OtherLabel(String attributeName, String expectedValue){
if(OtherLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OtherLabel(WebDriver driver, Properties properties){
if (getElement_OtherLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "OtherLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OtherLabel(driver, properties)==null) return null;
}
OtherLabel.isDisplayed();
return OtherLabel;
}

public WebElement verifyEnabled_OtherLabel(Properties properties) throws Exception {
try{
OtherLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OtherLabel.isEnabled()) {
throw new Exception("OtherLabel is not Enabled");
}
return OtherLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OtherLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "OtherLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OtherLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OtherLabel).perform();
OtherLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HealthCareRadioButton(String attributeName, String expectedValue){
if(HealthCareRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HealthCareRadioButton(WebDriver driver, Properties properties){
if (getElement_HealthCareRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "HealthCareRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HealthCareRadioButton(driver, properties)==null) return null;
}
HealthCareRadioButton.isDisplayed();
return HealthCareRadioButton;
}

public WebElement verifyEnabled_HealthCareRadioButton(Properties properties) throws Exception {
try{
HealthCareRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HealthCareRadioButton.isEnabled()) {
throw new Exception("HealthCareRadioButton is not Enabled");
}
return HealthCareRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HealthCareRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "HealthCareRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HealthCareRadioButton(Properties properties){
if(!HealthCareRadioButton.isSelected()){
HealthCareRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_HealthCareRadioButton(){
return HealthCareRadioButton.isSelected();
}

public boolean verifyAttribute_ImmunocompromisedRadioButton(String attributeName, String expectedValue){
if(ImmunocompromisedRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunocompromisedRadioButton(WebDriver driver, Properties properties){
if (getElement_ImmunocompromisedRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "ImmunocompromisedRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunocompromisedRadioButton(driver, properties)==null) return null;
}
ImmunocompromisedRadioButton.isDisplayed();
return ImmunocompromisedRadioButton;
}

public WebElement verifyEnabled_ImmunocompromisedRadioButton(Properties properties) throws Exception {
try{
ImmunocompromisedRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunocompromisedRadioButton.isEnabled()) {
throw new Exception("ImmunocompromisedRadioButton is not Enabled");
}
return ImmunocompromisedRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunocompromisedRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "ImmunocompromisedRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ImmunocompromisedRadioButton(Properties properties){
if(!ImmunocompromisedRadioButton.isSelected()){
ImmunocompromisedRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ImmunocompromisedRadioButton(){
return ImmunocompromisedRadioButton.isSelected();
}

public boolean verifyAttribute_Age18OrAboveRadioButton(String attributeName, String expectedValue){
if(Age18OrAboveRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Age18OrAboveRadioButton(WebDriver driver, Properties properties){
if (getElement_Age18OrAboveRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "Age18OrAboveRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Age18OrAboveRadioButton(driver, properties)==null) return null;
}
Age18OrAboveRadioButton.isDisplayed();
return Age18OrAboveRadioButton;
}

public WebElement verifyEnabled_Age18OrAboveRadioButton(Properties properties) throws Exception {
try{
Age18OrAboveRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Age18OrAboveRadioButton.isEnabled()) {
throw new Exception("Age18OrAboveRadioButton is not Enabled");
}
return Age18OrAboveRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Age18OrAboveRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "Age18OrAboveRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_Age18OrAboveRadioButton(Properties properties){
if(!Age18OrAboveRadioButton.isSelected()){
Age18OrAboveRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_Age18OrAboveRadioButton(){
return Age18OrAboveRadioButton.isSelected();
}

public void click_ContinueButton(Properties properties){
ContinueButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContinueButton).click(ContinueButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContinueButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ContinueButton(String attributeName, String expectedValue){
if(ContinueButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContinueButton(WebDriver driver, Properties properties){
if (getElement_ContinueButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "ContinueButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContinueButton(driver, properties)==null) return null;
}
ContinueButton.isDisplayed();
return ContinueButton;
}

public WebElement verifyEnabled_ContinueButton(Properties properties) throws Exception {
try{
ContinueButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContinueButton.isEnabled()) {
throw new Exception("ContinueButton is not Enabled");
}
return ContinueButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContinueButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "ContinueButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SelectEligibilityButton(Properties properties){
SelectEligibilityButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectEligibilityButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SelectEligibilityButton).click(SelectEligibilityButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectEligibilityButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SelectEligibilityButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectEligibilityButton(String attributeName, String expectedValue){
if(SelectEligibilityButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectEligibilityButton(WebDriver driver, Properties properties){
if (getElement_SelectEligibilityButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "SelectEligibilityButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectEligibilityButton(driver, properties)==null) return null;
}
SelectEligibilityButton.isDisplayed();
return SelectEligibilityButton;
}

public WebElement verifyEnabled_SelectEligibilityButton(Properties properties) throws Exception {
try{
SelectEligibilityButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectEligibilityButton.isEnabled()) {
throw new Exception("SelectEligibilityButton is not Enabled");
}
return SelectEligibilityButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectEligibilityButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "SelectEligibilityButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FirstLabel(Properties properties){
FirstLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstLabel).click(FirstLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FirstLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FirstLabel(){
return FirstLabel.getText();
}

public void assertText_FirstLabel(String expectedValue){
Assert.assertEquals(expectedValue, FirstLabel.getText());
}

public boolean verifyText_FirstLabel(String expectedValue){
if(FirstLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FirstLabel(String attributeName, String expectedValue){
if(FirstLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstLabel(WebDriver driver, Properties properties){
if (getElement_FirstLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "FirstLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FirstLabel(driver, properties)==null) return null;
}
FirstLabel.isDisplayed();
return FirstLabel;
}

public WebElement verifyEnabled_FirstLabel(Properties properties) throws Exception {
try{
FirstLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FirstLabel.isEnabled()) {
throw new Exception("FirstLabel is not Enabled");
}
return FirstLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "FirstLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstLabel).perform();
FirstLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SecondLabel(Properties properties){
SecondLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SecondLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SecondLabel).click(SecondLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SecondLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SecondLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SecondLabel(){
return SecondLabel.getText();
}

public void assertText_SecondLabel(String expectedValue){
Assert.assertEquals(expectedValue, SecondLabel.getText());
}

public boolean verifyText_SecondLabel(String expectedValue){
if(SecondLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SecondLabel(String attributeName, String expectedValue){
if(SecondLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SecondLabel(WebDriver driver, Properties properties){
if (getElement_SecondLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "SecondLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SecondLabel(driver, properties)==null) return null;
}
SecondLabel.isDisplayed();
return SecondLabel;
}

public WebElement verifyEnabled_SecondLabel(Properties properties) throws Exception {
try{
SecondLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SecondLabel.isEnabled()) {
throw new Exception("SecondLabel is not Enabled");
}
return SecondLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SecondLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "SecondLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SecondLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SecondLabel).perform();
SecondLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SecondNonHCLabel(Properties properties){
SecondNonHCLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SecondNonHCLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SecondNonHCLabel).click(SecondNonHCLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SecondNonHCLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SecondNonHCLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SecondNonHCLabel(){
return SecondNonHCLabel.getText();
}

public void assertText_SecondNonHCLabel(String expectedValue){
Assert.assertEquals(expectedValue, SecondNonHCLabel.getText());
}

public boolean verifyText_SecondNonHCLabel(String expectedValue){
if(SecondNonHCLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SecondNonHCLabel(String attributeName, String expectedValue){
if(SecondNonHCLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SecondNonHCLabel(WebDriver driver, Properties properties){
if (getElement_SecondNonHCLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "SecondNonHCLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SecondNonHCLabel(driver, properties)==null) return null;
}
SecondNonHCLabel.isDisplayed();
return SecondNonHCLabel;
}

public WebElement verifyEnabled_SecondNonHCLabel(Properties properties) throws Exception {
try{
SecondNonHCLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SecondNonHCLabel.isEnabled()) {
throw new Exception("SecondNonHCLabel is not Enabled");
}
return SecondNonHCLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SecondNonHCLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "SecondNonHCLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SecondNonHCLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SecondNonHCLabel).perform();
SecondNonHCLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Booster5PlusLabel(Properties properties){
Booster5PlusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Booster5PlusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Booster5PlusLabel).click(Booster5PlusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Booster5PlusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Booster5PlusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Booster5PlusLabel(){
return Booster5PlusLabel.getText();
}

public void assertText_Booster5PlusLabel(String expectedValue){
Assert.assertEquals(expectedValue, Booster5PlusLabel.getText());
}

public boolean verifyText_Booster5PlusLabel(String expectedValue){
if(Booster5PlusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Booster5PlusLabel(String attributeName, String expectedValue){
if(Booster5PlusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Booster5PlusLabel(WebDriver driver, Properties properties){
if (getElement_Booster5PlusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "Booster5PlusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Booster5PlusLabel(driver, properties)==null) return null;
}
Booster5PlusLabel.isDisplayed();
return Booster5PlusLabel;
}

public WebElement verifyEnabled_Booster5PlusLabel(Properties properties) throws Exception {
try{
Booster5PlusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Booster5PlusLabel.isEnabled()) {
throw new Exception("Booster5PlusLabel is not Enabled");
}
return Booster5PlusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Booster5PlusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "Booster5PlusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Booster5PlusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Booster5PlusLabel).perform();
Booster5PlusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Booster12PlusHCLabel(Properties properties){
Booster12PlusHCLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Booster12PlusHCLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Booster12PlusHCLabel).click(Booster12PlusHCLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Booster12PlusHCLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Booster12PlusHCLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Booster12PlusHCLabel(){
return Booster12PlusHCLabel.getText();
}

public void assertText_Booster12PlusHCLabel(String expectedValue){
Assert.assertEquals(expectedValue, Booster12PlusHCLabel.getText());
}

public boolean verifyText_Booster12PlusHCLabel(String expectedValue){
if(Booster12PlusHCLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Booster12PlusHCLabel(String attributeName, String expectedValue){
if(Booster12PlusHCLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Booster12PlusHCLabel(WebDriver driver, Properties properties){
if (getElement_Booster12PlusHCLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "Booster12PlusHCLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Booster12PlusHCLabel(driver, properties)==null) return null;
}
Booster12PlusHCLabel.isDisplayed();
return Booster12PlusHCLabel;
}

public WebElement verifyEnabled_Booster12PlusHCLabel(Properties properties) throws Exception {
try{
Booster12PlusHCLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Booster12PlusHCLabel.isEnabled()) {
throw new Exception("Booster12PlusHCLabel is not Enabled");
}
return Booster12PlusHCLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Booster12PlusHCLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "Booster12PlusHCLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Booster12PlusHCLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Booster12PlusHCLabel).perform();
Booster12PlusHCLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BoosterNonHCLabel(Properties properties){
BoosterNonHCLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BoosterNonHCLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BoosterNonHCLabel).click(BoosterNonHCLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BoosterNonHCLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BoosterNonHCLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_BoosterNonHCLabel(){
return BoosterNonHCLabel.getText();
}

public void assertText_BoosterNonHCLabel(String expectedValue){
Assert.assertEquals(expectedValue, BoosterNonHCLabel.getText());
}

public boolean verifyText_BoosterNonHCLabel(String expectedValue){
if(BoosterNonHCLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_BoosterNonHCLabel(String attributeName, String expectedValue){
if(BoosterNonHCLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BoosterNonHCLabel(WebDriver driver, Properties properties){
if (getElement_BoosterNonHCLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "BoosterNonHCLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BoosterNonHCLabel(driver, properties)==null) return null;
}
BoosterNonHCLabel.isDisplayed();
return BoosterNonHCLabel;
}

public WebElement verifyEnabled_BoosterNonHCLabel(Properties properties) throws Exception {
try{
BoosterNonHCLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BoosterNonHCLabel.isEnabled()) {
throw new Exception("BoosterNonHCLabel is not Enabled");
}
return BoosterNonHCLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BoosterNonHCLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "BoosterNonHCLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_BoosterNonHCLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BoosterNonHCLabel).perform();
BoosterNonHCLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BoosterJanssenLabel(Properties properties){
BoosterJanssenLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BoosterJanssenLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BoosterJanssenLabel).click(BoosterJanssenLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BoosterJanssenLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BoosterJanssenLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_BoosterJanssenLabel(){
return BoosterJanssenLabel.getText();
}

public void assertText_BoosterJanssenLabel(String expectedValue){
Assert.assertEquals(expectedValue, BoosterJanssenLabel.getText());
}

public boolean verifyText_BoosterJanssenLabel(String expectedValue){
if(BoosterJanssenLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_BoosterJanssenLabel(String attributeName, String expectedValue){
if(BoosterJanssenLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BoosterJanssenLabel(WebDriver driver, Properties properties){
if (getElement_BoosterJanssenLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "BoosterJanssenLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BoosterJanssenLabel(driver, properties)==null) return null;
}
BoosterJanssenLabel.isDisplayed();
return BoosterJanssenLabel;
}

public WebElement verifyEnabled_BoosterJanssenLabel(Properties properties) throws Exception {
try{
BoosterJanssenLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BoosterJanssenLabel.isEnabled()) {
throw new Exception("BoosterJanssenLabel is not Enabled");
}
return BoosterJanssenLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BoosterJanssenLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "BoosterJanssenLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_BoosterJanssenLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BoosterJanssenLabel).perform();
BoosterJanssenLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FourthImmunocompromisedLabel(Properties properties){
FourthImmunocompromisedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FourthImmunocompromisedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FourthImmunocompromisedLabel).click(FourthImmunocompromisedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FourthImmunocompromisedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FourthImmunocompromisedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FourthImmunocompromisedLabel(){
return FourthImmunocompromisedLabel.getText();
}

public void assertText_FourthImmunocompromisedLabel(String expectedValue){
Assert.assertEquals(expectedValue, FourthImmunocompromisedLabel.getText());
}

public boolean verifyText_FourthImmunocompromisedLabel(String expectedValue){
if(FourthImmunocompromisedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FourthImmunocompromisedLabel(String attributeName, String expectedValue){
if(FourthImmunocompromisedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FourthImmunocompromisedLabel(WebDriver driver, Properties properties){
if (getElement_FourthImmunocompromisedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "FourthImmunocompromisedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FourthImmunocompromisedLabel(driver, properties)==null) return null;
}
FourthImmunocompromisedLabel.isDisplayed();
return FourthImmunocompromisedLabel;
}

public WebElement verifyEnabled_FourthImmunocompromisedLabel(Properties properties) throws Exception {
try{
FourthImmunocompromisedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FourthImmunocompromisedLabel.isEnabled()) {
throw new Exception("FourthImmunocompromisedLabel is not Enabled");
}
return FourthImmunocompromisedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FourthImmunocompromisedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "FourthImmunocompromisedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FourthImmunocompromisedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FourthImmunocompromisedLabel).perform();
FourthImmunocompromisedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FourthNonHCLabel(Properties properties){
FourthNonHCLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FourthNonHCLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FourthNonHCLabel).click(FourthNonHCLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FourthNonHCLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FourthNonHCLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FourthNonHCLabel(){
return FourthNonHCLabel.getText();
}

public void assertText_FourthNonHCLabel(String expectedValue){
Assert.assertEquals(expectedValue, FourthNonHCLabel.getText());
}

public boolean verifyText_FourthNonHCLabel(String expectedValue){
if(FourthNonHCLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FourthNonHCLabel(String attributeName, String expectedValue){
if(FourthNonHCLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FourthNonHCLabel(WebDriver driver, Properties properties){
if (getElement_FourthNonHCLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABProxyInfo.PAGE, "FourthNonHCLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FourthNonHCLabel(driver, properties)==null) return null;
}
FourthNonHCLabel.isDisplayed();
return FourthNonHCLabel;
}

public WebElement verifyEnabled_FourthNonHCLabel(Properties properties) throws Exception {
try{
FourthNonHCLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FourthNonHCLabel.isEnabled()) {
throw new Exception("FourthNonHCLabel is not Enabled");
}
return FourthNonHCLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FourthNonHCLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABProxyInfo.PAGE, "FourthNonHCLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FourthNonHCLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FourthNonHCLabel).perform();
FourthNonHCLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "VABProxyInfo [YesRadioButton]";
if (verifyPresent_YesRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [NoRadioButton]";
if (verifyPresent_NoRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [ProxyNameTextBox]";
if (verifyPresent_ProxyNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [ProxyPhoneTextBox]";
if (verifyPresent_ProxyPhoneTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [RelationshipLabel]";
if (verifyPresent_RelationshipLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [ParentLabel]";
if (verifyPresent_ParentLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [SpouseLabel]";
if (verifyPresent_SpouseLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [ChildLabel]";
if (verifyPresent_ChildLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [FriendLabel]";
if (verifyPresent_FriendLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [GrandparentLabel]";
if (verifyPresent_GrandparentLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [RoommateLabel]";
if (verifyPresent_RoommateLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [POALabel]";
if (verifyPresent_POALabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [SDMLabel]";
if (verifyPresent_SDMLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [OtherLabel]";
if (verifyPresent_OtherLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [HealthCareRadioButton]";
if (verifyPresent_HealthCareRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [ImmunocompromisedRadioButton]";
if (verifyPresent_ImmunocompromisedRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [Age18OrAboveRadioButton]";
if (verifyPresent_Age18OrAboveRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [ContinueButton]";
if (verifyPresent_ContinueButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [SelectEligibilityButton]";
if (verifyPresent_SelectEligibilityButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [FirstLabel]";
if (verifyPresent_FirstLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [SecondLabel]";
if (verifyPresent_SecondLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [SecondNonHCLabel]";
if (verifyPresent_SecondNonHCLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [Booster5PlusLabel]";
if (verifyPresent_Booster5PlusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [Booster12PlusHCLabel]";
if (verifyPresent_Booster12PlusHCLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [BoosterNonHCLabel]";
if (verifyPresent_BoosterNonHCLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [BoosterJanssenLabel]";
if (verifyPresent_BoosterJanssenLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [FourthImmunocompromisedLabel]";
if (verifyPresent_FourthImmunocompromisedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABProxyInfo [FourthNonHCLabel]";
if (verifyPresent_FourthNonHCLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
