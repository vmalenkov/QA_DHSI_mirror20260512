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

public class Dashboard extends  pageObjects.BasePage {

public static final String PAGE = "REACT.Dashboard";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_REACTIMM.json";

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DashboardMenuLink")
private WebElement DashboardMenuLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationMenuLink")
private WebElement ImmunizationMenuLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventoryMenuLink")
private WebElement InventoryMenuLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizeClientSubMenuLink")
private WebElement ImmunizeClientSubMenuLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VaccineWastageSubMenuLink")
private WebElement VaccineWastageSubMenuLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ExtraDosesSubMenuLink")
private WebElement ExtraDosesSubMenuLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OtherDosesSubMenuLink")
private WebElement OtherDosesSubMenuLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MassImmsInvSummarySubMenuLink")
private WebElement MassImmsInvSummarySubMenuLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MaintHPViewInvSubMenuLink")
private WebElement MaintHPViewInvSubMenuLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RecViewReqSubMenuLink")
private WebElement RecViewReqSubMenuLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnWastageSubMenuLink")
private WebElement ReturnWastageSubMenuLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MoveProductSubMenuLink")
private WebElement MoveProductSubMenuLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdjProductQuantitySubMenuLink")
private WebElement AdjProductQuantitySubMenuLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DashboardLabel")
private WebElement DashboardLabel;
private String defaultvalue_DashboardLabel = "Dashboard";
public String defaultvalue_DashboardLabel (){
return defaultvalue_DashboardLabel;
}


@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationLabel")
private WebElement ImmunizationLabel;
private String defaultvalue_ImmunizationLabel = "Immunization";
public String defaultvalue_ImmunizationLabel (){
return defaultvalue_ImmunizationLabel;
}


@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventoryLabel")
private WebElement InventoryLabel;
private String defaultvalue_InventoryLabel = "Inventory";
public String defaultvalue_InventoryLabel (){
return defaultvalue_InventoryLabel;
}


@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizeClientTileLink")
private WebElement ImmunizeClientTileLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VaccineWastageTileLink")
private WebElement VaccineWastageTileLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ExtraDosesTileLink")
private WebElement ExtraDosesTileLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OtherDosesTileLink")
private WebElement OtherDosesTileLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MassImmsInvSummaryTileLink")
private WebElement MassImmsInvSummaryTileLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MaintHPViewInvTileLink")
private WebElement MaintHPViewInvTileLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RecViewReqTileLink")
private WebElement RecViewReqTileLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnWastageTileLink")
private WebElement ReturnWastageTileLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MoveProductTileLink")
private WebElement MoveProductTileLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdjProductQuantityTileLink")
private WebElement AdjProductQuantityTileLink;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SignOutButton")
private WebElement SignOutButton;

@SearchWith (inPage = Dashboard.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PopupMessageLabel")
private WebElement PopupMessageLabel;

public void click_DashboardMenuLink(Properties properties){
DashboardMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DashboardMenuLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DashboardMenuLink).click(DashboardMenuLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DashboardMenuLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DashboardMenuLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DashboardMenuLink(){
return DashboardMenuLink.getText();
}

public void assertText_DashboardMenuLink(String expectedValue){
Assert.assertEquals(expectedValue, DashboardMenuLink.getText());
}

public boolean verifyText_DashboardMenuLink(String expectedValue){
if(DashboardMenuLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DashboardMenuLink(String attributeName, String expectedValue){
if(DashboardMenuLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DashboardMenuLink(WebDriver driver, Properties properties){
if (getElement_DashboardMenuLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "DashboardMenuLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DashboardMenuLink(driver, properties)==null) return null;
}
DashboardMenuLink.isDisplayed();
return DashboardMenuLink;
}

public WebElement verifyEnabled_DashboardMenuLink(Properties properties) throws Exception {
try{
DashboardMenuLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DashboardMenuLink.isEnabled()) {
throw new Exception("DashboardMenuLink is not Enabled");
}
return DashboardMenuLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DashboardMenuLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "DashboardMenuLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DashboardMenuLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DashboardMenuLink).perform();
DashboardMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationMenuLink(Properties properties){
ImmunizationMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationMenuLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationMenuLink).click(ImmunizationMenuLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationMenuLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationMenuLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationMenuLink(){
return ImmunizationMenuLink.getText();
}

public void assertText_ImmunizationMenuLink(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationMenuLink.getText());
}

public boolean verifyText_ImmunizationMenuLink(String expectedValue){
if(ImmunizationMenuLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationMenuLink(String attributeName, String expectedValue){
if(ImmunizationMenuLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationMenuLink(WebDriver driver, Properties properties){
if (getElement_ImmunizationMenuLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "ImmunizationMenuLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizationMenuLink(driver, properties)==null) return null;
}
ImmunizationMenuLink.isDisplayed();
return ImmunizationMenuLink;
}

public WebElement verifyEnabled_ImmunizationMenuLink(Properties properties) throws Exception {
try{
ImmunizationMenuLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizationMenuLink.isEnabled()) {
throw new Exception("ImmunizationMenuLink is not Enabled");
}
return ImmunizationMenuLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationMenuLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "ImmunizationMenuLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationMenuLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationMenuLink).perform();
ImmunizationMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryMenuLink(Properties properties){
InventoryMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryMenuLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryMenuLink).click(InventoryMenuLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryMenuLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventoryMenuLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InventoryMenuLink(){
return InventoryMenuLink.getText();
}

public void assertText_InventoryMenuLink(String expectedValue){
Assert.assertEquals(expectedValue, InventoryMenuLink.getText());
}

public boolean verifyText_InventoryMenuLink(String expectedValue){
if(InventoryMenuLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InventoryMenuLink(String attributeName, String expectedValue){
if(InventoryMenuLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventoryMenuLink(WebDriver driver, Properties properties){
if (getElement_InventoryMenuLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "InventoryMenuLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InventoryMenuLink(driver, properties)==null) return null;
}
InventoryMenuLink.isDisplayed();
return InventoryMenuLink;
}

public WebElement verifyEnabled_InventoryMenuLink(Properties properties) throws Exception {
try{
InventoryMenuLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InventoryMenuLink.isEnabled()) {
throw new Exception("InventoryMenuLink is not Enabled");
}
return InventoryMenuLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventoryMenuLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "InventoryMenuLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InventoryMenuLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryMenuLink).perform();
InventoryMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizeClientSubMenuLink(Properties properties){
ImmunizeClientSubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizeClientSubMenuLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizeClientSubMenuLink).click(ImmunizeClientSubMenuLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizeClientSubMenuLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizeClientSubMenuLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizeClientSubMenuLink(){
return ImmunizeClientSubMenuLink.getText();
}

public void assertText_ImmunizeClientSubMenuLink(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizeClientSubMenuLink.getText());
}

public boolean verifyText_ImmunizeClientSubMenuLink(String expectedValue){
if(ImmunizeClientSubMenuLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizeClientSubMenuLink(String attributeName, String expectedValue){
if(ImmunizeClientSubMenuLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizeClientSubMenuLink(WebDriver driver, Properties properties){
if (getElement_ImmunizeClientSubMenuLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "ImmunizeClientSubMenuLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizeClientSubMenuLink(driver, properties)==null) return null;
}
ImmunizeClientSubMenuLink.isDisplayed();
return ImmunizeClientSubMenuLink;
}

public WebElement verifyEnabled_ImmunizeClientSubMenuLink(Properties properties) throws Exception {
try{
ImmunizeClientSubMenuLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizeClientSubMenuLink.isEnabled()) {
throw new Exception("ImmunizeClientSubMenuLink is not Enabled");
}
return ImmunizeClientSubMenuLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizeClientSubMenuLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "ImmunizeClientSubMenuLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizeClientSubMenuLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizeClientSubMenuLink).perform();
ImmunizeClientSubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VaccineWastageSubMenuLink(Properties properties){
VaccineWastageSubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VaccineWastageSubMenuLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VaccineWastageSubMenuLink).click(VaccineWastageSubMenuLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VaccineWastageSubMenuLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", VaccineWastageSubMenuLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VaccineWastageSubMenuLink(){
return VaccineWastageSubMenuLink.getText();
}

public void assertText_VaccineWastageSubMenuLink(String expectedValue){
Assert.assertEquals(expectedValue, VaccineWastageSubMenuLink.getText());
}

public boolean verifyText_VaccineWastageSubMenuLink(String expectedValue){
if(VaccineWastageSubMenuLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VaccineWastageSubMenuLink(String attributeName, String expectedValue){
if(VaccineWastageSubMenuLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VaccineWastageSubMenuLink(WebDriver driver, Properties properties){
if (getElement_VaccineWastageSubMenuLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "VaccineWastageSubMenuLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VaccineWastageSubMenuLink(driver, properties)==null) return null;
}
VaccineWastageSubMenuLink.isDisplayed();
return VaccineWastageSubMenuLink;
}

public WebElement verifyEnabled_VaccineWastageSubMenuLink(Properties properties) throws Exception {
try{
VaccineWastageSubMenuLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VaccineWastageSubMenuLink.isEnabled()) {
throw new Exception("VaccineWastageSubMenuLink is not Enabled");
}
return VaccineWastageSubMenuLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VaccineWastageSubMenuLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "VaccineWastageSubMenuLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VaccineWastageSubMenuLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VaccineWastageSubMenuLink).perform();
VaccineWastageSubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExtraDosesSubMenuLink(Properties properties){
ExtraDosesSubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExtraDosesSubMenuLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExtraDosesSubMenuLink).click(ExtraDosesSubMenuLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExtraDosesSubMenuLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ExtraDosesSubMenuLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ExtraDosesSubMenuLink(){
return ExtraDosesSubMenuLink.getText();
}

public void assertText_ExtraDosesSubMenuLink(String expectedValue){
Assert.assertEquals(expectedValue, ExtraDosesSubMenuLink.getText());
}

public boolean verifyText_ExtraDosesSubMenuLink(String expectedValue){
if(ExtraDosesSubMenuLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ExtraDosesSubMenuLink(String attributeName, String expectedValue){
if(ExtraDosesSubMenuLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExtraDosesSubMenuLink(WebDriver driver, Properties properties){
if (getElement_ExtraDosesSubMenuLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "ExtraDosesSubMenuLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ExtraDosesSubMenuLink(driver, properties)==null) return null;
}
ExtraDosesSubMenuLink.isDisplayed();
return ExtraDosesSubMenuLink;
}

public WebElement verifyEnabled_ExtraDosesSubMenuLink(Properties properties) throws Exception {
try{
ExtraDosesSubMenuLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ExtraDosesSubMenuLink.isEnabled()) {
throw new Exception("ExtraDosesSubMenuLink is not Enabled");
}
return ExtraDosesSubMenuLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExtraDosesSubMenuLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "ExtraDosesSubMenuLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ExtraDosesSubMenuLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExtraDosesSubMenuLink).perform();
ExtraDosesSubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OtherDosesSubMenuLink(Properties properties){
OtherDosesSubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OtherDosesSubMenuLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OtherDosesSubMenuLink).click(OtherDosesSubMenuLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OtherDosesSubMenuLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OtherDosesSubMenuLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OtherDosesSubMenuLink(){
return OtherDosesSubMenuLink.getText();
}

public void assertText_OtherDosesSubMenuLink(String expectedValue){
Assert.assertEquals(expectedValue, OtherDosesSubMenuLink.getText());
}

public boolean verifyText_OtherDosesSubMenuLink(String expectedValue){
if(OtherDosesSubMenuLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OtherDosesSubMenuLink(String attributeName, String expectedValue){
if(OtherDosesSubMenuLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OtherDosesSubMenuLink(WebDriver driver, Properties properties){
if (getElement_OtherDosesSubMenuLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "OtherDosesSubMenuLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OtherDosesSubMenuLink(driver, properties)==null) return null;
}
OtherDosesSubMenuLink.isDisplayed();
return OtherDosesSubMenuLink;
}

public WebElement verifyEnabled_OtherDosesSubMenuLink(Properties properties) throws Exception {
try{
OtherDosesSubMenuLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OtherDosesSubMenuLink.isEnabled()) {
throw new Exception("OtherDosesSubMenuLink is not Enabled");
}
return OtherDosesSubMenuLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OtherDosesSubMenuLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "OtherDosesSubMenuLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OtherDosesSubMenuLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OtherDosesSubMenuLink).perform();
OtherDosesSubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MassImmsInvSummarySubMenuLink(Properties properties){
MassImmsInvSummarySubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MassImmsInvSummarySubMenuLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MassImmsInvSummarySubMenuLink).click(MassImmsInvSummarySubMenuLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MassImmsInvSummarySubMenuLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MassImmsInvSummarySubMenuLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MassImmsInvSummarySubMenuLink(){
return MassImmsInvSummarySubMenuLink.getText();
}

public void assertText_MassImmsInvSummarySubMenuLink(String expectedValue){
Assert.assertEquals(expectedValue, MassImmsInvSummarySubMenuLink.getText());
}

public boolean verifyText_MassImmsInvSummarySubMenuLink(String expectedValue){
if(MassImmsInvSummarySubMenuLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MassImmsInvSummarySubMenuLink(String attributeName, String expectedValue){
if(MassImmsInvSummarySubMenuLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MassImmsInvSummarySubMenuLink(WebDriver driver, Properties properties){
if (getElement_MassImmsInvSummarySubMenuLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "MassImmsInvSummarySubMenuLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MassImmsInvSummarySubMenuLink(driver, properties)==null) return null;
}
MassImmsInvSummarySubMenuLink.isDisplayed();
return MassImmsInvSummarySubMenuLink;
}

public WebElement verifyEnabled_MassImmsInvSummarySubMenuLink(Properties properties) throws Exception {
try{
MassImmsInvSummarySubMenuLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MassImmsInvSummarySubMenuLink.isEnabled()) {
throw new Exception("MassImmsInvSummarySubMenuLink is not Enabled");
}
return MassImmsInvSummarySubMenuLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MassImmsInvSummarySubMenuLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "MassImmsInvSummarySubMenuLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MassImmsInvSummarySubMenuLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MassImmsInvSummarySubMenuLink).perform();
MassImmsInvSummarySubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MaintHPViewInvSubMenuLink(Properties properties){
MaintHPViewInvSubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MaintHPViewInvSubMenuLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MaintHPViewInvSubMenuLink).click(MaintHPViewInvSubMenuLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MaintHPViewInvSubMenuLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MaintHPViewInvSubMenuLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MaintHPViewInvSubMenuLink(){
return MaintHPViewInvSubMenuLink.getText();
}

public void assertText_MaintHPViewInvSubMenuLink(String expectedValue){
Assert.assertEquals(expectedValue, MaintHPViewInvSubMenuLink.getText());
}

public boolean verifyText_MaintHPViewInvSubMenuLink(String expectedValue){
if(MaintHPViewInvSubMenuLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MaintHPViewInvSubMenuLink(String attributeName, String expectedValue){
if(MaintHPViewInvSubMenuLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MaintHPViewInvSubMenuLink(WebDriver driver, Properties properties){
if (getElement_MaintHPViewInvSubMenuLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "MaintHPViewInvSubMenuLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MaintHPViewInvSubMenuLink(driver, properties)==null) return null;
}
MaintHPViewInvSubMenuLink.isDisplayed();
return MaintHPViewInvSubMenuLink;
}

public WebElement verifyEnabled_MaintHPViewInvSubMenuLink(Properties properties) throws Exception {
try{
MaintHPViewInvSubMenuLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MaintHPViewInvSubMenuLink.isEnabled()) {
throw new Exception("MaintHPViewInvSubMenuLink is not Enabled");
}
return MaintHPViewInvSubMenuLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MaintHPViewInvSubMenuLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "MaintHPViewInvSubMenuLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MaintHPViewInvSubMenuLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MaintHPViewInvSubMenuLink).perform();
MaintHPViewInvSubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecViewReqSubMenuLink(Properties properties){
RecViewReqSubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecViewReqSubMenuLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RecViewReqSubMenuLink).click(RecViewReqSubMenuLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecViewReqSubMenuLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RecViewReqSubMenuLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RecViewReqSubMenuLink(){
return RecViewReqSubMenuLink.getText();
}

public void assertText_RecViewReqSubMenuLink(String expectedValue){
Assert.assertEquals(expectedValue, RecViewReqSubMenuLink.getText());
}

public boolean verifyText_RecViewReqSubMenuLink(String expectedValue){
if(RecViewReqSubMenuLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RecViewReqSubMenuLink(String attributeName, String expectedValue){
if(RecViewReqSubMenuLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RecViewReqSubMenuLink(WebDriver driver, Properties properties){
if (getElement_RecViewReqSubMenuLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "RecViewReqSubMenuLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RecViewReqSubMenuLink(driver, properties)==null) return null;
}
RecViewReqSubMenuLink.isDisplayed();
return RecViewReqSubMenuLink;
}

public WebElement verifyEnabled_RecViewReqSubMenuLink(Properties properties) throws Exception {
try{
RecViewReqSubMenuLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RecViewReqSubMenuLink.isEnabled()) {
throw new Exception("RecViewReqSubMenuLink is not Enabled");
}
return RecViewReqSubMenuLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RecViewReqSubMenuLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "RecViewReqSubMenuLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RecViewReqSubMenuLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RecViewReqSubMenuLink).perform();
RecViewReqSubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnWastageSubMenuLink(Properties properties){
ReturnWastageSubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnWastageSubMenuLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnWastageSubMenuLink).click(ReturnWastageSubMenuLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnWastageSubMenuLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnWastageSubMenuLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReturnWastageSubMenuLink(){
return ReturnWastageSubMenuLink.getText();
}

public void assertText_ReturnWastageSubMenuLink(String expectedValue){
Assert.assertEquals(expectedValue, ReturnWastageSubMenuLink.getText());
}

public boolean verifyText_ReturnWastageSubMenuLink(String expectedValue){
if(ReturnWastageSubMenuLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReturnWastageSubMenuLink(String attributeName, String expectedValue){
if(ReturnWastageSubMenuLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnWastageSubMenuLink(WebDriver driver, Properties properties){
if (getElement_ReturnWastageSubMenuLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "ReturnWastageSubMenuLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReturnWastageSubMenuLink(driver, properties)==null) return null;
}
ReturnWastageSubMenuLink.isDisplayed();
return ReturnWastageSubMenuLink;
}

public WebElement verifyEnabled_ReturnWastageSubMenuLink(Properties properties) throws Exception {
try{
ReturnWastageSubMenuLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReturnWastageSubMenuLink.isEnabled()) {
throw new Exception("ReturnWastageSubMenuLink is not Enabled");
}
return ReturnWastageSubMenuLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnWastageSubMenuLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "ReturnWastageSubMenuLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReturnWastageSubMenuLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnWastageSubMenuLink).perform();
ReturnWastageSubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MoveProductSubMenuLink(Properties properties){
MoveProductSubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MoveProductSubMenuLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MoveProductSubMenuLink).click(MoveProductSubMenuLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MoveProductSubMenuLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MoveProductSubMenuLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MoveProductSubMenuLink(){
return MoveProductSubMenuLink.getText();
}

public void assertText_MoveProductSubMenuLink(String expectedValue){
Assert.assertEquals(expectedValue, MoveProductSubMenuLink.getText());
}

public boolean verifyText_MoveProductSubMenuLink(String expectedValue){
if(MoveProductSubMenuLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MoveProductSubMenuLink(String attributeName, String expectedValue){
if(MoveProductSubMenuLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MoveProductSubMenuLink(WebDriver driver, Properties properties){
if (getElement_MoveProductSubMenuLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "MoveProductSubMenuLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MoveProductSubMenuLink(driver, properties)==null) return null;
}
MoveProductSubMenuLink.isDisplayed();
return MoveProductSubMenuLink;
}

public WebElement verifyEnabled_MoveProductSubMenuLink(Properties properties) throws Exception {
try{
MoveProductSubMenuLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MoveProductSubMenuLink.isEnabled()) {
throw new Exception("MoveProductSubMenuLink is not Enabled");
}
return MoveProductSubMenuLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MoveProductSubMenuLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "MoveProductSubMenuLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MoveProductSubMenuLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MoveProductSubMenuLink).perform();
MoveProductSubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdjProductQuantitySubMenuLink(Properties properties){
AdjProductQuantitySubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdjProductQuantitySubMenuLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdjProductQuantitySubMenuLink).click(AdjProductQuantitySubMenuLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdjProductQuantitySubMenuLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AdjProductQuantitySubMenuLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdjProductQuantitySubMenuLink(){
return AdjProductQuantitySubMenuLink.getText();
}

public void assertText_AdjProductQuantitySubMenuLink(String expectedValue){
Assert.assertEquals(expectedValue, AdjProductQuantitySubMenuLink.getText());
}

public boolean verifyText_AdjProductQuantitySubMenuLink(String expectedValue){
if(AdjProductQuantitySubMenuLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdjProductQuantitySubMenuLink(String attributeName, String expectedValue){
if(AdjProductQuantitySubMenuLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdjProductQuantitySubMenuLink(WebDriver driver, Properties properties){
if (getElement_AdjProductQuantitySubMenuLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "AdjProductQuantitySubMenuLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdjProductQuantitySubMenuLink(driver, properties)==null) return null;
}
AdjProductQuantitySubMenuLink.isDisplayed();
return AdjProductQuantitySubMenuLink;
}

public WebElement verifyEnabled_AdjProductQuantitySubMenuLink(Properties properties) throws Exception {
try{
AdjProductQuantitySubMenuLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdjProductQuantitySubMenuLink.isEnabled()) {
throw new Exception("AdjProductQuantitySubMenuLink is not Enabled");
}
return AdjProductQuantitySubMenuLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdjProductQuantitySubMenuLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "AdjProductQuantitySubMenuLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdjProductQuantitySubMenuLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdjProductQuantitySubMenuLink).perform();
AdjProductQuantitySubMenuLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DashboardLabel(Properties properties){
DashboardLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DashboardLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DashboardLabel).click(DashboardLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DashboardLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DashboardLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DashboardLabel(){
return DashboardLabel.getText();
}

public void assertText_DashboardLabel(String expectedValue){
Assert.assertEquals(expectedValue, DashboardLabel.getText());
}

public boolean verifyText_DashboardLabel(String expectedValue){
if(DashboardLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DashboardLabel(String attributeName, String expectedValue){
if(DashboardLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DashboardLabel(WebDriver driver, Properties properties){
if (getElement_DashboardLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "DashboardLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DashboardLabel(driver, properties)==null) return null;
}
DashboardLabel.isDisplayed();
return DashboardLabel;
}

public WebElement verifyEnabled_DashboardLabel(Properties properties) throws Exception {
try{
DashboardLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DashboardLabel.isEnabled()) {
throw new Exception("DashboardLabel is not Enabled");
}
return DashboardLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DashboardLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "DashboardLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DashboardLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DashboardLabel).perform();
DashboardLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationLabel(Properties properties){
ImmunizationLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationLabel).click(ImmunizationLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationLabel(){
return ImmunizationLabel.getText();
}

public void assertText_ImmunizationLabel(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationLabel.getText());
}

public boolean verifyText_ImmunizationLabel(String expectedValue){
if(ImmunizationLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationLabel(String attributeName, String expectedValue){
if(ImmunizationLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationLabel(WebDriver driver, Properties properties){
if (getElement_ImmunizationLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "ImmunizationLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizationLabel(driver, properties)==null) return null;
}
ImmunizationLabel.isDisplayed();
return ImmunizationLabel;
}

public WebElement verifyEnabled_ImmunizationLabel(Properties properties) throws Exception {
try{
ImmunizationLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizationLabel.isEnabled()) {
throw new Exception("ImmunizationLabel is not Enabled");
}
return ImmunizationLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "ImmunizationLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationLabel).perform();
ImmunizationLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryLabel(Properties properties){
InventoryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryLabel).click(InventoryLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventoryLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InventoryLabel(){
return InventoryLabel.getText();
}

public void assertText_InventoryLabel(String expectedValue){
Assert.assertEquals(expectedValue, InventoryLabel.getText());
}

public boolean verifyText_InventoryLabel(String expectedValue){
if(InventoryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InventoryLabel(String attributeName, String expectedValue){
if(InventoryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventoryLabel(WebDriver driver, Properties properties){
if (getElement_InventoryLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "InventoryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InventoryLabel(driver, properties)==null) return null;
}
InventoryLabel.isDisplayed();
return InventoryLabel;
}

public WebElement verifyEnabled_InventoryLabel(Properties properties) throws Exception {
try{
InventoryLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InventoryLabel.isEnabled()) {
throw new Exception("InventoryLabel is not Enabled");
}
return InventoryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventoryLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "InventoryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InventoryLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryLabel).perform();
InventoryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizeClientTileLink(Properties properties){
ImmunizeClientTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizeClientTileLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizeClientTileLink).click(ImmunizeClientTileLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizeClientTileLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizeClientTileLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizeClientTileLink(){
return ImmunizeClientTileLink.getText();
}

public void assertText_ImmunizeClientTileLink(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizeClientTileLink.getText());
}

public boolean verifyText_ImmunizeClientTileLink(String expectedValue){
if(ImmunizeClientTileLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizeClientTileLink(String attributeName, String expectedValue){
if(ImmunizeClientTileLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizeClientTileLink(WebDriver driver, Properties properties){
if (getElement_ImmunizeClientTileLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "ImmunizeClientTileLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizeClientTileLink(driver, properties)==null) return null;
}
ImmunizeClientTileLink.isDisplayed();
return ImmunizeClientTileLink;
}

public WebElement verifyEnabled_ImmunizeClientTileLink(Properties properties) throws Exception {
try{
ImmunizeClientTileLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizeClientTileLink.isEnabled()) {
throw new Exception("ImmunizeClientTileLink is not Enabled");
}
return ImmunizeClientTileLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizeClientTileLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "ImmunizeClientTileLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizeClientTileLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizeClientTileLink).perform();
ImmunizeClientTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VaccineWastageTileLink(Properties properties){
VaccineWastageTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VaccineWastageTileLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VaccineWastageTileLink).click(VaccineWastageTileLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VaccineWastageTileLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", VaccineWastageTileLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VaccineWastageTileLink(){
return VaccineWastageTileLink.getText();
}

public void assertText_VaccineWastageTileLink(String expectedValue){
Assert.assertEquals(expectedValue, VaccineWastageTileLink.getText());
}

public boolean verifyText_VaccineWastageTileLink(String expectedValue){
if(VaccineWastageTileLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VaccineWastageTileLink(String attributeName, String expectedValue){
if(VaccineWastageTileLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VaccineWastageTileLink(WebDriver driver, Properties properties){
if (getElement_VaccineWastageTileLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "VaccineWastageTileLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VaccineWastageTileLink(driver, properties)==null) return null;
}
VaccineWastageTileLink.isDisplayed();
return VaccineWastageTileLink;
}

public WebElement verifyEnabled_VaccineWastageTileLink(Properties properties) throws Exception {
try{
VaccineWastageTileLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VaccineWastageTileLink.isEnabled()) {
throw new Exception("VaccineWastageTileLink is not Enabled");
}
return VaccineWastageTileLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VaccineWastageTileLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "VaccineWastageTileLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VaccineWastageTileLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VaccineWastageTileLink).perform();
VaccineWastageTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExtraDosesTileLink(Properties properties){
ExtraDosesTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExtraDosesTileLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExtraDosesTileLink).click(ExtraDosesTileLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExtraDosesTileLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ExtraDosesTileLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ExtraDosesTileLink(){
return ExtraDosesTileLink.getText();
}

public void assertText_ExtraDosesTileLink(String expectedValue){
Assert.assertEquals(expectedValue, ExtraDosesTileLink.getText());
}

public boolean verifyText_ExtraDosesTileLink(String expectedValue){
if(ExtraDosesTileLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ExtraDosesTileLink(String attributeName, String expectedValue){
if(ExtraDosesTileLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExtraDosesTileLink(WebDriver driver, Properties properties){
if (getElement_ExtraDosesTileLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "ExtraDosesTileLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ExtraDosesTileLink(driver, properties)==null) return null;
}
ExtraDosesTileLink.isDisplayed();
return ExtraDosesTileLink;
}

public WebElement verifyEnabled_ExtraDosesTileLink(Properties properties) throws Exception {
try{
ExtraDosesTileLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ExtraDosesTileLink.isEnabled()) {
throw new Exception("ExtraDosesTileLink is not Enabled");
}
return ExtraDosesTileLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExtraDosesTileLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "ExtraDosesTileLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ExtraDosesTileLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExtraDosesTileLink).perform();
ExtraDosesTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OtherDosesTileLink(Properties properties){
OtherDosesTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OtherDosesTileLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OtherDosesTileLink).click(OtherDosesTileLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OtherDosesTileLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OtherDosesTileLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OtherDosesTileLink(){
return OtherDosesTileLink.getText();
}

public void assertText_OtherDosesTileLink(String expectedValue){
Assert.assertEquals(expectedValue, OtherDosesTileLink.getText());
}

public boolean verifyText_OtherDosesTileLink(String expectedValue){
if(OtherDosesTileLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OtherDosesTileLink(String attributeName, String expectedValue){
if(OtherDosesTileLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OtherDosesTileLink(WebDriver driver, Properties properties){
if (getElement_OtherDosesTileLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "OtherDosesTileLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OtherDosesTileLink(driver, properties)==null) return null;
}
OtherDosesTileLink.isDisplayed();
return OtherDosesTileLink;
}

public WebElement verifyEnabled_OtherDosesTileLink(Properties properties) throws Exception {
try{
OtherDosesTileLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OtherDosesTileLink.isEnabled()) {
throw new Exception("OtherDosesTileLink is not Enabled");
}
return OtherDosesTileLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OtherDosesTileLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "OtherDosesTileLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OtherDosesTileLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OtherDosesTileLink).perform();
OtherDosesTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MassImmsInvSummaryTileLink(Properties properties){
MassImmsInvSummaryTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MassImmsInvSummaryTileLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MassImmsInvSummaryTileLink).click(MassImmsInvSummaryTileLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MassImmsInvSummaryTileLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MassImmsInvSummaryTileLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MassImmsInvSummaryTileLink(){
return MassImmsInvSummaryTileLink.getText();
}

public void assertText_MassImmsInvSummaryTileLink(String expectedValue){
Assert.assertEquals(expectedValue, MassImmsInvSummaryTileLink.getText());
}

public boolean verifyText_MassImmsInvSummaryTileLink(String expectedValue){
if(MassImmsInvSummaryTileLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MassImmsInvSummaryTileLink(String attributeName, String expectedValue){
if(MassImmsInvSummaryTileLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MassImmsInvSummaryTileLink(WebDriver driver, Properties properties){
if (getElement_MassImmsInvSummaryTileLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "MassImmsInvSummaryTileLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MassImmsInvSummaryTileLink(driver, properties)==null) return null;
}
MassImmsInvSummaryTileLink.isDisplayed();
return MassImmsInvSummaryTileLink;
}

public WebElement verifyEnabled_MassImmsInvSummaryTileLink(Properties properties) throws Exception {
try{
MassImmsInvSummaryTileLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MassImmsInvSummaryTileLink.isEnabled()) {
throw new Exception("MassImmsInvSummaryTileLink is not Enabled");
}
return MassImmsInvSummaryTileLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MassImmsInvSummaryTileLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "MassImmsInvSummaryTileLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MassImmsInvSummaryTileLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MassImmsInvSummaryTileLink).perform();
MassImmsInvSummaryTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MaintHPViewInvTileLink(Properties properties){
MaintHPViewInvTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MaintHPViewInvTileLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MaintHPViewInvTileLink).click(MaintHPViewInvTileLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MaintHPViewInvTileLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MaintHPViewInvTileLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MaintHPViewInvTileLink(){
return MaintHPViewInvTileLink.getText();
}

public void assertText_MaintHPViewInvTileLink(String expectedValue){
Assert.assertEquals(expectedValue, MaintHPViewInvTileLink.getText());
}

public boolean verifyText_MaintHPViewInvTileLink(String expectedValue){
if(MaintHPViewInvTileLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MaintHPViewInvTileLink(String attributeName, String expectedValue){
if(MaintHPViewInvTileLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MaintHPViewInvTileLink(WebDriver driver, Properties properties){
if (getElement_MaintHPViewInvTileLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "MaintHPViewInvTileLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MaintHPViewInvTileLink(driver, properties)==null) return null;
}
MaintHPViewInvTileLink.isDisplayed();
return MaintHPViewInvTileLink;
}

public WebElement verifyEnabled_MaintHPViewInvTileLink(Properties properties) throws Exception {
try{
MaintHPViewInvTileLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MaintHPViewInvTileLink.isEnabled()) {
throw new Exception("MaintHPViewInvTileLink is not Enabled");
}
return MaintHPViewInvTileLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MaintHPViewInvTileLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "MaintHPViewInvTileLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MaintHPViewInvTileLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MaintHPViewInvTileLink).perform();
MaintHPViewInvTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecViewReqTileLink(Properties properties){
RecViewReqTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecViewReqTileLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RecViewReqTileLink).click(RecViewReqTileLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecViewReqTileLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RecViewReqTileLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RecViewReqTileLink(){
return RecViewReqTileLink.getText();
}

public void assertText_RecViewReqTileLink(String expectedValue){
Assert.assertEquals(expectedValue, RecViewReqTileLink.getText());
}

public boolean verifyText_RecViewReqTileLink(String expectedValue){
if(RecViewReqTileLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RecViewReqTileLink(String attributeName, String expectedValue){
if(RecViewReqTileLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RecViewReqTileLink(WebDriver driver, Properties properties){
if (getElement_RecViewReqTileLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "RecViewReqTileLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RecViewReqTileLink(driver, properties)==null) return null;
}
RecViewReqTileLink.isDisplayed();
return RecViewReqTileLink;
}

public WebElement verifyEnabled_RecViewReqTileLink(Properties properties) throws Exception {
try{
RecViewReqTileLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RecViewReqTileLink.isEnabled()) {
throw new Exception("RecViewReqTileLink is not Enabled");
}
return RecViewReqTileLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RecViewReqTileLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "RecViewReqTileLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RecViewReqTileLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RecViewReqTileLink).perform();
RecViewReqTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnWastageTileLink(Properties properties){
ReturnWastageTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnWastageTileLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnWastageTileLink).click(ReturnWastageTileLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnWastageTileLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnWastageTileLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReturnWastageTileLink(){
return ReturnWastageTileLink.getText();
}

public void assertText_ReturnWastageTileLink(String expectedValue){
Assert.assertEquals(expectedValue, ReturnWastageTileLink.getText());
}

public boolean verifyText_ReturnWastageTileLink(String expectedValue){
if(ReturnWastageTileLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReturnWastageTileLink(String attributeName, String expectedValue){
if(ReturnWastageTileLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnWastageTileLink(WebDriver driver, Properties properties){
if (getElement_ReturnWastageTileLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "ReturnWastageTileLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReturnWastageTileLink(driver, properties)==null) return null;
}
ReturnWastageTileLink.isDisplayed();
return ReturnWastageTileLink;
}

public WebElement verifyEnabled_ReturnWastageTileLink(Properties properties) throws Exception {
try{
ReturnWastageTileLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReturnWastageTileLink.isEnabled()) {
throw new Exception("ReturnWastageTileLink is not Enabled");
}
return ReturnWastageTileLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnWastageTileLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "ReturnWastageTileLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReturnWastageTileLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnWastageTileLink).perform();
ReturnWastageTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MoveProductTileLink(Properties properties){
MoveProductTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MoveProductTileLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MoveProductTileLink).click(MoveProductTileLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MoveProductTileLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MoveProductTileLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MoveProductTileLink(){
return MoveProductTileLink.getText();
}

public void assertText_MoveProductTileLink(String expectedValue){
Assert.assertEquals(expectedValue, MoveProductTileLink.getText());
}

public boolean verifyText_MoveProductTileLink(String expectedValue){
if(MoveProductTileLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MoveProductTileLink(String attributeName, String expectedValue){
if(MoveProductTileLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MoveProductTileLink(WebDriver driver, Properties properties){
if (getElement_MoveProductTileLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "MoveProductTileLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MoveProductTileLink(driver, properties)==null) return null;
}
MoveProductTileLink.isDisplayed();
return MoveProductTileLink;
}

public WebElement verifyEnabled_MoveProductTileLink(Properties properties) throws Exception {
try{
MoveProductTileLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MoveProductTileLink.isEnabled()) {
throw new Exception("MoveProductTileLink is not Enabled");
}
return MoveProductTileLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MoveProductTileLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "MoveProductTileLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MoveProductTileLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MoveProductTileLink).perform();
MoveProductTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdjProductQuantityTileLink(Properties properties){
AdjProductQuantityTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdjProductQuantityTileLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdjProductQuantityTileLink).click(AdjProductQuantityTileLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdjProductQuantityTileLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AdjProductQuantityTileLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdjProductQuantityTileLink(){
return AdjProductQuantityTileLink.getText();
}

public void assertText_AdjProductQuantityTileLink(String expectedValue){
Assert.assertEquals(expectedValue, AdjProductQuantityTileLink.getText());
}

public boolean verifyText_AdjProductQuantityTileLink(String expectedValue){
if(AdjProductQuantityTileLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdjProductQuantityTileLink(String attributeName, String expectedValue){
if(AdjProductQuantityTileLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdjProductQuantityTileLink(WebDriver driver, Properties properties){
if (getElement_AdjProductQuantityTileLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "AdjProductQuantityTileLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdjProductQuantityTileLink(driver, properties)==null) return null;
}
AdjProductQuantityTileLink.isDisplayed();
return AdjProductQuantityTileLink;
}

public WebElement verifyEnabled_AdjProductQuantityTileLink(Properties properties) throws Exception {
try{
AdjProductQuantityTileLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdjProductQuantityTileLink.isEnabled()) {
throw new Exception("AdjProductQuantityTileLink is not Enabled");
}
return AdjProductQuantityTileLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdjProductQuantityTileLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "AdjProductQuantityTileLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdjProductQuantityTileLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdjProductQuantityTileLink).perform();
AdjProductQuantityTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SignOutButton(Properties properties){
SignOutButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SignOutButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SignOutButton).click(SignOutButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SignOutButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SignOutButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SignOutButton(String attributeName, String expectedValue){
if(SignOutButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SignOutButton(WebDriver driver, Properties properties){
if (getElement_SignOutButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "SignOutButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SignOutButton(driver, properties)==null) return null;
}
SignOutButton.isDisplayed();
return SignOutButton;
}

public WebElement verifyEnabled_SignOutButton(Properties properties) throws Exception {
try{
SignOutButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SignOutButton.isEnabled()) {
throw new Exception("SignOutButton is not Enabled");
}
return SignOutButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SignOutButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "SignOutButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PopupMessageLabel(Properties properties){
PopupMessageLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PopupMessageLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PopupMessageLabel).click(PopupMessageLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PopupMessageLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PopupMessageLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PopupMessageLabel(){
return PopupMessageLabel.getText();
}

public void assertText_PopupMessageLabel(String expectedValue){
Assert.assertEquals(expectedValue, PopupMessageLabel.getText());
}

public boolean verifyText_PopupMessageLabel(String expectedValue){
if(PopupMessageLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PopupMessageLabel(String attributeName, String expectedValue){
if(PopupMessageLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PopupMessageLabel(WebDriver driver, Properties properties){
if (getElement_PopupMessageLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Dashboard.PAGE, "PopupMessageLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PopupMessageLabel(driver, properties)==null) return null;
}
PopupMessageLabel.isDisplayed();
return PopupMessageLabel;
}

public WebElement verifyEnabled_PopupMessageLabel(Properties properties) throws Exception {
try{
PopupMessageLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PopupMessageLabel.isEnabled()) {
throw new Exception("PopupMessageLabel is not Enabled");
}
return PopupMessageLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PopupMessageLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Dashboard.PAGE, "PopupMessageLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PopupMessageLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PopupMessageLabel).perform();
PopupMessageLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "Dashboard [DashboardMenuLink]";
if (verifyPresent_DashboardMenuLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [ImmunizationMenuLink]";
if (verifyPresent_ImmunizationMenuLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [InventoryMenuLink]";
if (verifyPresent_InventoryMenuLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [ImmunizeClientSubMenuLink]";
if (verifyPresent_ImmunizeClientSubMenuLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [VaccineWastageSubMenuLink]";
if (verifyPresent_VaccineWastageSubMenuLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [ExtraDosesSubMenuLink]";
if (verifyPresent_ExtraDosesSubMenuLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [OtherDosesSubMenuLink]";
if (verifyPresent_OtherDosesSubMenuLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [MassImmsInvSummarySubMenuLink]";
if (verifyPresent_MassImmsInvSummarySubMenuLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [MaintHPViewInvSubMenuLink]";
if (verifyPresent_MaintHPViewInvSubMenuLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [RecViewReqSubMenuLink]";
if (verifyPresent_RecViewReqSubMenuLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [ReturnWastageSubMenuLink]";
if (verifyPresent_ReturnWastageSubMenuLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [MoveProductSubMenuLink]";
if (verifyPresent_MoveProductSubMenuLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [AdjProductQuantitySubMenuLink]";
if (verifyPresent_AdjProductQuantitySubMenuLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [DashboardLabel]";
if (verifyPresent_DashboardLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [ImmunizationLabel]";
if (verifyPresent_ImmunizationLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [InventoryLabel]";
if (verifyPresent_InventoryLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [ImmunizeClientTileLink]";
if (verifyPresent_ImmunizeClientTileLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [VaccineWastageTileLink]";
if (verifyPresent_VaccineWastageTileLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [ExtraDosesTileLink]";
if (verifyPresent_ExtraDosesTileLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [OtherDosesTileLink]";
if (verifyPresent_OtherDosesTileLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [MassImmsInvSummaryTileLink]";
if (verifyPresent_MassImmsInvSummaryTileLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [MaintHPViewInvTileLink]";
if (verifyPresent_MaintHPViewInvTileLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [RecViewReqTileLink]";
if (verifyPresent_RecViewReqTileLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [ReturnWastageTileLink]";
if (verifyPresent_ReturnWastageTileLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [MoveProductTileLink]";
if (verifyPresent_MoveProductTileLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [AdjProductQuantityTileLink]";
if (verifyPresent_AdjProductQuantityTileLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [SignOutButton]";
if (verifyPresent_SignOutButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Dashboard [PopupMessageLabel]";
if (verifyPresent_PopupMessageLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
