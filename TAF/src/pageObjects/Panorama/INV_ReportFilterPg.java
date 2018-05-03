package pageObjects.Panorama;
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

public class INV_ReportFilterPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_ReportFilterPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportRO0010Label")
private WebElement ReportRO0010Label;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportOutputRO0010RadioButton")
private WebElement ReportOutputRO0010RadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPCRO0010Label")
private WebElement HPCRO0010Label;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPCRO0010List")
private WebElement HPCRO0010List;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPLTypeRO0010Label")
private WebElement HPLTypeRO0010Label;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPLTypeRO0010List")
private WebElement HPLTypeRO0010List;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AvailableLotStatusRO0010List")
private WebElement AvailableLotStatusRO0010List;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SlectAllLotStatusRO0010Button")
private WebElement SlectAllLotStatusRO0010Button;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectedLotStatusRO0010List")
private WebElement SelectedLotStatusRO0010List;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductAltIDRO0010Label")
private WebElement ProductAltIDRO0010Label;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductAltIDRO0010List")
private WebElement ProductAltIDRO0010List;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MonthsToExpiryRO0010Label")
private WebElement MonthsToExpiryRO0010Label;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MonthsToExpiryRO0010List")
private WebElement MonthsToExpiryRO0010List;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenerateReportNowButton")
private WebElement GenerateReportNowButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScheduleReportButton")
private WebElement ScheduleReportButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetButton")
private WebElement ResetButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnButton")
private WebElement ReturnButton;

public void click_ReportRO0010Label(){
ReportRO0010Label.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReportRO0010Label_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReportRO0010Label).click(ReportRO0010Label).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReportRO0010Label_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportRO0010Label);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ReportRO0010Label(){
return ReportRO0010Label.getText();
}

public void assertText_ReportRO0010Label(String expectedValue){
Assert.assertEquals(expectedValue, ReportRO0010Label.getText());
}

public boolean verifyText_ReportRO0010Label(String expectedValue){
if(ReportRO0010Label.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReportRO0010Label(String attributeName, String expectedValue){
if(ReportRO0010Label.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportRO0010Label(){
if (getElement_ReportRO0010Label() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReportRO0010Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReportRO0010Label()==null) return null;
}
ReportRO0010Label.isDisplayed();
return ReportRO0010Label;
}

public WebElement verifyEnabled_ReportRO0010Label() throws Exception {
try{
ReportRO0010Label.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReportRO0010Label.isEnabled()) {
throw new Exception("ReportRO0010Label is not Enabled");
}
return ReportRO0010Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportRO0010Label(){
try{
return waitForObject(this.PAGE, "ReportRO0010Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReportRO0010Label(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReportRO0010Label).perform();
ReportRO0010Label.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReportOutputRO0010RadioButton(String attributeName, String expectedValue){
if(ReportOutputRO0010RadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportOutputRO0010RadioButton(){
if (getElement_ReportOutputRO0010RadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReportOutputRO0010RadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReportOutputRO0010RadioButton()==null) return null;
}
ReportOutputRO0010RadioButton.isDisplayed();
return ReportOutputRO0010RadioButton;
}

public WebElement verifyEnabled_ReportOutputRO0010RadioButton() throws Exception {
try{
ReportOutputRO0010RadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReportOutputRO0010RadioButton.isEnabled()) {
throw new Exception("ReportOutputRO0010RadioButton is not Enabled");
}
return ReportOutputRO0010RadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportOutputRO0010RadioButton(){
try{
return waitForObject(this.PAGE, "ReportOutputRO0010RadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReportOutputRO0010RadioButton(){
if(!ReportOutputRO0010RadioButton.isSelected()){
ReportOutputRO0010RadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ReportOutputRO0010RadioButton(){
return ReportOutputRO0010RadioButton.isSelected();
}

public void click_HPCRO0010Label(){
HPCRO0010Label.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPCRO0010Label_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPCRO0010Label).click(HPCRO0010Label).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPCRO0010Label_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HPCRO0010Label);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPCRO0010Label(){
return HPCRO0010Label.getText();
}

public void assertText_HPCRO0010Label(String expectedValue){
Assert.assertEquals(expectedValue, HPCRO0010Label.getText());
}

public boolean verifyText_HPCRO0010Label(String expectedValue){
if(HPCRO0010Label.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPCRO0010Label(String attributeName, String expectedValue){
if(HPCRO0010Label.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPCRO0010Label(){
if (getElement_HPCRO0010Label() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HPCRO0010Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HPCRO0010Label()==null) return null;
}
HPCRO0010Label.isDisplayed();
return HPCRO0010Label;
}

public WebElement verifyEnabled_HPCRO0010Label() throws Exception {
try{
HPCRO0010Label.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HPCRO0010Label.isEnabled()) {
throw new Exception("HPCRO0010Label is not Enabled");
}
return HPCRO0010Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPCRO0010Label(){
try{
return waitForObject(this.PAGE, "HPCRO0010Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPCRO0010Label(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPCRO0010Label).perform();
HPCRO0010Label.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HPCRO0010List(String attributeName, String expectedValue){
if(HPCRO0010List.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPCRO0010List(){
if (getElement_HPCRO0010List() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HPCRO0010List");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HPCRO0010List()==null) return null;
}
HPCRO0010List.isDisplayed();
return HPCRO0010List;
}

public WebElement verifyEnabled_HPCRO0010List() throws Exception {
try{
HPCRO0010List.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HPCRO0010List.isEnabled()) {
throw new Exception("HPCRO0010List is not Enabled");
}
return HPCRO0010List;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPCRO0010List(){
try{
return waitForObject(this.PAGE, "HPCRO0010List");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPCRO0010List(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = HPCRO0010List.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_HPCRO0010List(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = HPCRO0010List.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPLTypeRO0010Label(){
HPLTypeRO0010Label.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPLTypeRO0010Label_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPLTypeRO0010Label).click(HPLTypeRO0010Label).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPLTypeRO0010Label_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HPLTypeRO0010Label);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPLTypeRO0010Label(){
return HPLTypeRO0010Label.getText();
}

public void assertText_HPLTypeRO0010Label(String expectedValue){
Assert.assertEquals(expectedValue, HPLTypeRO0010Label.getText());
}

public boolean verifyText_HPLTypeRO0010Label(String expectedValue){
if(HPLTypeRO0010Label.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPLTypeRO0010Label(String attributeName, String expectedValue){
if(HPLTypeRO0010Label.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPLTypeRO0010Label(){
if (getElement_HPLTypeRO0010Label() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HPLTypeRO0010Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HPLTypeRO0010Label()==null) return null;
}
HPLTypeRO0010Label.isDisplayed();
return HPLTypeRO0010Label;
}

public WebElement verifyEnabled_HPLTypeRO0010Label() throws Exception {
try{
HPLTypeRO0010Label.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HPLTypeRO0010Label.isEnabled()) {
throw new Exception("HPLTypeRO0010Label is not Enabled");
}
return HPLTypeRO0010Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPLTypeRO0010Label(){
try{
return waitForObject(this.PAGE, "HPLTypeRO0010Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPLTypeRO0010Label(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPLTypeRO0010Label).perform();
HPLTypeRO0010Label.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HPLTypeRO0010List(String attributeName, String expectedValue){
if(HPLTypeRO0010List.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPLTypeRO0010List(){
if (getElement_HPLTypeRO0010List() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HPLTypeRO0010List");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HPLTypeRO0010List()==null) return null;
}
HPLTypeRO0010List.isDisplayed();
return HPLTypeRO0010List;
}

public WebElement verifyEnabled_HPLTypeRO0010List() throws Exception {
try{
HPLTypeRO0010List.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HPLTypeRO0010List.isEnabled()) {
throw new Exception("HPLTypeRO0010List is not Enabled");
}
return HPLTypeRO0010List;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPLTypeRO0010List(){
try{
return waitForObject(this.PAGE, "HPLTypeRO0010List");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPLTypeRO0010List(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = HPLTypeRO0010List.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_HPLTypeRO0010List(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = HPLTypeRO0010List.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AvailableLotStatusRO0010List(String attributeName, String expectedValue){
if(AvailableLotStatusRO0010List.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AvailableLotStatusRO0010List(){
if (getElement_AvailableLotStatusRO0010List() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AvailableLotStatusRO0010List");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AvailableLotStatusRO0010List()==null) return null;
}
AvailableLotStatusRO0010List.isDisplayed();
return AvailableLotStatusRO0010List;
}

public WebElement verifyEnabled_AvailableLotStatusRO0010List() throws Exception {
try{
AvailableLotStatusRO0010List.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AvailableLotStatusRO0010List.isEnabled()) {
throw new Exception("AvailableLotStatusRO0010List is not Enabled");
}
return AvailableLotStatusRO0010List;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AvailableLotStatusRO0010List(){
try{
return waitForObject(this.PAGE, "AvailableLotStatusRO0010List");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AvailableLotStatusRO0010List(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = AvailableLotStatusRO0010List.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_AvailableLotStatusRO0010List(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = AvailableLotStatusRO0010List.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SlectAllLotStatusRO0010Button(){
SlectAllLotStatusRO0010Button.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SlectAllLotStatusRO0010Button_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SlectAllLotStatusRO0010Button).click(SlectAllLotStatusRO0010Button).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SlectAllLotStatusRO0010Button_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SlectAllLotStatusRO0010Button);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SlectAllLotStatusRO0010Button(String attributeName, String expectedValue){
if(SlectAllLotStatusRO0010Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SlectAllLotStatusRO0010Button(){
if (getElement_SlectAllLotStatusRO0010Button() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SlectAllLotStatusRO0010Button");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SlectAllLotStatusRO0010Button()==null) return null;
}
SlectAllLotStatusRO0010Button.isDisplayed();
return SlectAllLotStatusRO0010Button;
}

public WebElement verifyEnabled_SlectAllLotStatusRO0010Button() throws Exception {
try{
SlectAllLotStatusRO0010Button.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SlectAllLotStatusRO0010Button.isEnabled()) {
throw new Exception("SlectAllLotStatusRO0010Button is not Enabled");
}
return SlectAllLotStatusRO0010Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SlectAllLotStatusRO0010Button(){
try{
return waitForObject(this.PAGE, "SlectAllLotStatusRO0010Button");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SelectedLotStatusRO0010List(String attributeName, String expectedValue){
if(SelectedLotStatusRO0010List.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectedLotStatusRO0010List(){
if (getElement_SelectedLotStatusRO0010List() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SelectedLotStatusRO0010List");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SelectedLotStatusRO0010List()==null) return null;
}
SelectedLotStatusRO0010List.isDisplayed();
return SelectedLotStatusRO0010List;
}

public WebElement verifyEnabled_SelectedLotStatusRO0010List() throws Exception {
try{
SelectedLotStatusRO0010List.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SelectedLotStatusRO0010List.isEnabled()) {
throw new Exception("SelectedLotStatusRO0010List is not Enabled");
}
return SelectedLotStatusRO0010List;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectedLotStatusRO0010List(){
try{
return waitForObject(this.PAGE, "SelectedLotStatusRO0010List");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectedLotStatusRO0010List(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = SelectedLotStatusRO0010List.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_SelectedLotStatusRO0010List(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = SelectedLotStatusRO0010List.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductAltIDRO0010Label(){
ProductAltIDRO0010Label.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductAltIDRO0010Label_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductAltIDRO0010Label).click(ProductAltIDRO0010Label).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductAltIDRO0010Label_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductAltIDRO0010Label);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ProductAltIDRO0010Label(){
return ProductAltIDRO0010Label.getText();
}

public void assertText_ProductAltIDRO0010Label(String expectedValue){
Assert.assertEquals(expectedValue, ProductAltIDRO0010Label.getText());
}

public boolean verifyText_ProductAltIDRO0010Label(String expectedValue){
if(ProductAltIDRO0010Label.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductAltIDRO0010Label(String attributeName, String expectedValue){
if(ProductAltIDRO0010Label.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductAltIDRO0010Label(){
if (getElement_ProductAltIDRO0010Label() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProductAltIDRO0010Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProductAltIDRO0010Label()==null) return null;
}
ProductAltIDRO0010Label.isDisplayed();
return ProductAltIDRO0010Label;
}

public WebElement verifyEnabled_ProductAltIDRO0010Label() throws Exception {
try{
ProductAltIDRO0010Label.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProductAltIDRO0010Label.isEnabled()) {
throw new Exception("ProductAltIDRO0010Label is not Enabled");
}
return ProductAltIDRO0010Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductAltIDRO0010Label(){
try{
return waitForObject(this.PAGE, "ProductAltIDRO0010Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProductAltIDRO0010Label(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductAltIDRO0010Label).perform();
ProductAltIDRO0010Label.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductAltIDRO0010List(String attributeName, String expectedValue){
if(ProductAltIDRO0010List.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductAltIDRO0010List(){
if (getElement_ProductAltIDRO0010List() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProductAltIDRO0010List");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProductAltIDRO0010List()==null) return null;
}
ProductAltIDRO0010List.isDisplayed();
return ProductAltIDRO0010List;
}

public WebElement verifyEnabled_ProductAltIDRO0010List() throws Exception {
try{
ProductAltIDRO0010List.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProductAltIDRO0010List.isEnabled()) {
throw new Exception("ProductAltIDRO0010List is not Enabled");
}
return ProductAltIDRO0010List;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductAltIDRO0010List(){
try{
return waitForObject(this.PAGE, "ProductAltIDRO0010List");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ProductAltIDRO0010List(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = ProductAltIDRO0010List.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_ProductAltIDRO0010List(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = ProductAltIDRO0010List.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MonthsToExpiryRO0010Label(){
MonthsToExpiryRO0010Label.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MonthsToExpiryRO0010Label_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MonthsToExpiryRO0010Label).click(MonthsToExpiryRO0010Label).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MonthsToExpiryRO0010Label_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MonthsToExpiryRO0010Label);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_MonthsToExpiryRO0010Label(){
return MonthsToExpiryRO0010Label.getText();
}

public void assertText_MonthsToExpiryRO0010Label(String expectedValue){
Assert.assertEquals(expectedValue, MonthsToExpiryRO0010Label.getText());
}

public boolean verifyText_MonthsToExpiryRO0010Label(String expectedValue){
if(MonthsToExpiryRO0010Label.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MonthsToExpiryRO0010Label(String attributeName, String expectedValue){
if(MonthsToExpiryRO0010Label.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MonthsToExpiryRO0010Label(){
if (getElement_MonthsToExpiryRO0010Label() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "MonthsToExpiryRO0010Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_MonthsToExpiryRO0010Label()==null) return null;
}
MonthsToExpiryRO0010Label.isDisplayed();
return MonthsToExpiryRO0010Label;
}

public WebElement verifyEnabled_MonthsToExpiryRO0010Label() throws Exception {
try{
MonthsToExpiryRO0010Label.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!MonthsToExpiryRO0010Label.isEnabled()) {
throw new Exception("MonthsToExpiryRO0010Label is not Enabled");
}
return MonthsToExpiryRO0010Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MonthsToExpiryRO0010Label(){
try{
return waitForObject(this.PAGE, "MonthsToExpiryRO0010Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MonthsToExpiryRO0010Label(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MonthsToExpiryRO0010Label).perform();
MonthsToExpiryRO0010Label.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_MonthsToExpiryRO0010List(String attributeName, String expectedValue){
if(MonthsToExpiryRO0010List.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MonthsToExpiryRO0010List(){
if (getElement_MonthsToExpiryRO0010List() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "MonthsToExpiryRO0010List");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_MonthsToExpiryRO0010List()==null) return null;
}
MonthsToExpiryRO0010List.isDisplayed();
return MonthsToExpiryRO0010List;
}

public WebElement verifyEnabled_MonthsToExpiryRO0010List() throws Exception {
try{
MonthsToExpiryRO0010List.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!MonthsToExpiryRO0010List.isEnabled()) {
throw new Exception("MonthsToExpiryRO0010List is not Enabled");
}
return MonthsToExpiryRO0010List;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MonthsToExpiryRO0010List(){
try{
return waitForObject(this.PAGE, "MonthsToExpiryRO0010List");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_MonthsToExpiryRO0010List(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = MonthsToExpiryRO0010List.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_MonthsToExpiryRO0010List(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = MonthsToExpiryRO0010List.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportNowButton(){
GenerateReportNowButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportNowButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(GenerateReportNowButton).click(GenerateReportNowButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportNowButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenerateReportNowButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenerateReportNowButton(String attributeName, String expectedValue){
if(GenerateReportNowButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenerateReportNowButton(){
if (getElement_GenerateReportNowButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "GenerateReportNowButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_GenerateReportNowButton()==null) return null;
}
GenerateReportNowButton.isDisplayed();
return GenerateReportNowButton;
}

public WebElement verifyEnabled_GenerateReportNowButton() throws Exception {
try{
GenerateReportNowButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!GenerateReportNowButton.isEnabled()) {
throw new Exception("GenerateReportNowButton is not Enabled");
}
return GenerateReportNowButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenerateReportNowButton(){
try{
return waitForObject(this.PAGE, "GenerateReportNowButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ScheduleReportButton(){
ScheduleReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ScheduleReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ScheduleReportButton).click(ScheduleReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ScheduleReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScheduleReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ScheduleReportButton(String attributeName, String expectedValue){
if(ScheduleReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScheduleReportButton(){
if (getElement_ScheduleReportButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ScheduleReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ScheduleReportButton()==null) return null;
}
ScheduleReportButton.isDisplayed();
return ScheduleReportButton;
}

public WebElement verifyEnabled_ScheduleReportButton() throws Exception {
try{
ScheduleReportButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ScheduleReportButton.isEnabled()) {
throw new Exception("ScheduleReportButton is not Enabled");
}
return ScheduleReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScheduleReportButton(){
try{
return waitForObject(this.PAGE, "ScheduleReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ResetButton(){
ResetButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResetButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ResetButton).click(ResetButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResetButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetButton(String attributeName, String expectedValue){
if(ResetButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetButton(){
if (getElement_ResetButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ResetButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ResetButton()==null) return null;
}
ResetButton.isDisplayed();
return ResetButton;
}

public WebElement verifyEnabled_ResetButton() throws Exception {
try{
ResetButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ResetButton.isEnabled()) {
throw new Exception("ResetButton is not Enabled");
}
return ResetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetButton(){
try{
return waitForObject(this.PAGE, "ResetButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReturnButton(){
ReturnButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnButton).click(ReturnButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnButton(String attributeName, String expectedValue){
if(ReturnButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnButton(){
if (getElement_ReturnButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReturnButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReturnButton()==null) return null;
}
ReturnButton.isDisplayed();
return ReturnButton;
}

public WebElement verifyEnabled_ReturnButton() throws Exception {
try{
ReturnButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReturnButton.isEnabled()) {
throw new Exception("ReturnButton is not Enabled");
}
return ReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnButton(){
try{
return waitForObject(this.PAGE, "ReturnButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "INV_ReportFilterPg [ReportRO0010Label]";
if (verifyPresent_ReportRO0010Label() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [ReportOutputRO0010RadioButton]";
if (verifyPresent_ReportOutputRO0010RadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [HPCRO0010Label]";
if (verifyPresent_HPCRO0010Label() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [HPCRO0010List]";
if (verifyPresent_HPCRO0010List() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [HPLTypeRO0010Label]";
if (verifyPresent_HPLTypeRO0010Label() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [HPLTypeRO0010List]";
if (verifyPresent_HPLTypeRO0010List() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [AvailableLotStatusRO0010List]";
if (verifyPresent_AvailableLotStatusRO0010List() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [SlectAllLotStatusRO0010Button]";
if (verifyPresent_SlectAllLotStatusRO0010Button() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [SelectedLotStatusRO0010List]";
if (verifyPresent_SelectedLotStatusRO0010List() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [ProductAltIDRO0010Label]";
if (verifyPresent_ProductAltIDRO0010Label() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [ProductAltIDRO0010List]";
if (verifyPresent_ProductAltIDRO0010List() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [MonthsToExpiryRO0010Label]";
if (verifyPresent_MonthsToExpiryRO0010Label() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [MonthsToExpiryRO0010List]";
if (verifyPresent_MonthsToExpiryRO0010List() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [GenerateReportNowButton]";
if (verifyPresent_GenerateReportNowButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [ScheduleReportButton]";
if (verifyPresent_ScheduleReportButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [ResetButton]";
if (verifyPresent_ResetButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [ReturnButton]";
if (verifyPresent_ReturnButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
