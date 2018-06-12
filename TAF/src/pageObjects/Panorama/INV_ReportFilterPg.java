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

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010ReportOutputRadioButton")
private WebElement RO0010ReportOutputRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010HPCLabel")
private WebElement RO0010HPCLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010HPCList")
private WebElement RO0010HPCList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010HPLTypeLabel")
private WebElement RO0010HPLTypeLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010HPLTypeList")
private WebElement RO0010HPLTypeList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010AvailableLotStatusList")
private WebElement RO0010AvailableLotStatusList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010SlectAllLotStatusButton")
private WebElement RO0010SlectAllLotStatusButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010SelectedLotStatusList")
private WebElement RO0010SelectedLotStatusList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010ProductAltIDLabel")
private WebElement RO0010ProductAltIDLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010ProductAltIDList")
private WebElement RO0010ProductAltIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010MonthsToExpiryLabel")
private WebElement RO0010MonthsToExpiryLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010MonthsToExpiryList")
private WebElement RO0010MonthsToExpiryList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenerateReportNowButton")
private WebElement GenerateReportNowButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScheduleReportButton")
private WebElement ScheduleReportButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetButton")
private WebElement ResetButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnButton")
private WebElement ReturnButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0020ReportLabel")
private WebElement RO0020ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0020ReportOutputRadioButton")
private WebElement RO0020ReportOutputRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0020DrillDownOrderDetailsLabel")
private WebElement RO0020DrillDownOrderDetailsLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0020DrillDownOrderDetailsList")
private WebElement RO0020DrillDownOrderDetailsList;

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

public boolean verifyAttribute_RO0010ReportOutputRadioButton(String attributeName, String expectedValue){
if(RO0010ReportOutputRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010ReportOutputRadioButton(){
if (getElement_RO0010ReportOutputRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010ReportOutputRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010ReportOutputRadioButton()==null) return null;
}
RO0010ReportOutputRadioButton.isDisplayed();
return RO0010ReportOutputRadioButton;
}

public WebElement verifyEnabled_RO0010ReportOutputRadioButton() throws Exception {
try{
RO0010ReportOutputRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010ReportOutputRadioButton.isEnabled()) {
throw new Exception("RO0010ReportOutputRadioButton is not Enabled");
}
return RO0010ReportOutputRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010ReportOutputRadioButton(){
try{
return waitForObject(this.PAGE, "RO0010ReportOutputRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010ReportOutputRadioButton(){
if(!RO0010ReportOutputRadioButton.isSelected()){
RO0010ReportOutputRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0010ReportOutputRadioButton(){
return RO0010ReportOutputRadioButton.isSelected();
}

public void click_RO0010HPCLabel(){
RO0010HPCLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010HPCLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010HPCLabel).click(RO0010HPCLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010HPCLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0010HPCLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0010HPCLabel(){
return RO0010HPCLabel.getText();
}

public void assertText_RO0010HPCLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0010HPCLabel.getText());
}

public boolean verifyText_RO0010HPCLabel(String expectedValue){
if(RO0010HPCLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0010HPCLabel(String attributeName, String expectedValue){
if(RO0010HPCLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010HPCLabel(){
if (getElement_RO0010HPCLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010HPCLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010HPCLabel()==null) return null;
}
RO0010HPCLabel.isDisplayed();
return RO0010HPCLabel;
}

public WebElement verifyEnabled_RO0010HPCLabel() throws Exception {
try{
RO0010HPCLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010HPCLabel.isEnabled()) {
throw new Exception("RO0010HPCLabel is not Enabled");
}
return RO0010HPCLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010HPCLabel(){
try{
return waitForObject(this.PAGE, "RO0010HPCLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0010HPCLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010HPCLabel).perform();
RO0010HPCLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010HPCList(String attributeName, String expectedValue){
if(RO0010HPCList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010HPCList(){
if (getElement_RO0010HPCList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010HPCList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010HPCList()==null) return null;
}
RO0010HPCList.isDisplayed();
return RO0010HPCList;
}

public WebElement verifyEnabled_RO0010HPCList() throws Exception {
try{
RO0010HPCList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010HPCList.isEnabled()) {
throw new Exception("RO0010HPCList is not Enabled");
}
return RO0010HPCList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010HPCList(){
try{
return waitForObject(this.PAGE, "RO0010HPCList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010HPCList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0010HPCList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0010HPCList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0010HPCList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010HPLTypeLabel(){
RO0010HPLTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010HPLTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010HPLTypeLabel).click(RO0010HPLTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010HPLTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0010HPLTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0010HPLTypeLabel(){
return RO0010HPLTypeLabel.getText();
}

public void assertText_RO0010HPLTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0010HPLTypeLabel.getText());
}

public boolean verifyText_RO0010HPLTypeLabel(String expectedValue){
if(RO0010HPLTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0010HPLTypeLabel(String attributeName, String expectedValue){
if(RO0010HPLTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010HPLTypeLabel(){
if (getElement_RO0010HPLTypeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010HPLTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010HPLTypeLabel()==null) return null;
}
RO0010HPLTypeLabel.isDisplayed();
return RO0010HPLTypeLabel;
}

public WebElement verifyEnabled_RO0010HPLTypeLabel() throws Exception {
try{
RO0010HPLTypeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010HPLTypeLabel.isEnabled()) {
throw new Exception("RO0010HPLTypeLabel is not Enabled");
}
return RO0010HPLTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010HPLTypeLabel(){
try{
return waitForObject(this.PAGE, "RO0010HPLTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0010HPLTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010HPLTypeLabel).perform();
RO0010HPLTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010HPLTypeList(String attributeName, String expectedValue){
if(RO0010HPLTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010HPLTypeList(){
if (getElement_RO0010HPLTypeList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010HPLTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010HPLTypeList()==null) return null;
}
RO0010HPLTypeList.isDisplayed();
return RO0010HPLTypeList;
}

public WebElement verifyEnabled_RO0010HPLTypeList() throws Exception {
try{
RO0010HPLTypeList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010HPLTypeList.isEnabled()) {
throw new Exception("RO0010HPLTypeList is not Enabled");
}
return RO0010HPLTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010HPLTypeList(){
try{
return waitForObject(this.PAGE, "RO0010HPLTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010HPLTypeList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0010HPLTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0010HPLTypeList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0010HPLTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010AvailableLotStatusList(String attributeName, String expectedValue){
if(RO0010AvailableLotStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010AvailableLotStatusList(){
if (getElement_RO0010AvailableLotStatusList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010AvailableLotStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010AvailableLotStatusList()==null) return null;
}
RO0010AvailableLotStatusList.isDisplayed();
return RO0010AvailableLotStatusList;
}

public WebElement verifyEnabled_RO0010AvailableLotStatusList() throws Exception {
try{
RO0010AvailableLotStatusList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010AvailableLotStatusList.isEnabled()) {
throw new Exception("RO0010AvailableLotStatusList is not Enabled");
}
return RO0010AvailableLotStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010AvailableLotStatusList(){
try{
return waitForObject(this.PAGE, "RO0010AvailableLotStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010AvailableLotStatusList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0010AvailableLotStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0010AvailableLotStatusList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0010AvailableLotStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010SlectAllLotStatusButton(){
RO0010SlectAllLotStatusButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010SlectAllLotStatusButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010SlectAllLotStatusButton).click(RO0010SlectAllLotStatusButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010SlectAllLotStatusButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0010SlectAllLotStatusButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010SlectAllLotStatusButton(String attributeName, String expectedValue){
if(RO0010SlectAllLotStatusButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010SlectAllLotStatusButton(){
if (getElement_RO0010SlectAllLotStatusButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010SlectAllLotStatusButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010SlectAllLotStatusButton()==null) return null;
}
RO0010SlectAllLotStatusButton.isDisplayed();
return RO0010SlectAllLotStatusButton;
}

public WebElement verifyEnabled_RO0010SlectAllLotStatusButton() throws Exception {
try{
RO0010SlectAllLotStatusButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010SlectAllLotStatusButton.isEnabled()) {
throw new Exception("RO0010SlectAllLotStatusButton is not Enabled");
}
return RO0010SlectAllLotStatusButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010SlectAllLotStatusButton(){
try{
return waitForObject(this.PAGE, "RO0010SlectAllLotStatusButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RO0010SelectedLotStatusList(String attributeName, String expectedValue){
if(RO0010SelectedLotStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010SelectedLotStatusList(){
if (getElement_RO0010SelectedLotStatusList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010SelectedLotStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010SelectedLotStatusList()==null) return null;
}
RO0010SelectedLotStatusList.isDisplayed();
return RO0010SelectedLotStatusList;
}

public WebElement verifyEnabled_RO0010SelectedLotStatusList() throws Exception {
try{
RO0010SelectedLotStatusList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010SelectedLotStatusList.isEnabled()) {
throw new Exception("RO0010SelectedLotStatusList is not Enabled");
}
return RO0010SelectedLotStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010SelectedLotStatusList(){
try{
return waitForObject(this.PAGE, "RO0010SelectedLotStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010SelectedLotStatusList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0010SelectedLotStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0010SelectedLotStatusList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0010SelectedLotStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010ProductAltIDLabel(){
RO0010ProductAltIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010ProductAltIDLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010ProductAltIDLabel).click(RO0010ProductAltIDLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010ProductAltIDLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0010ProductAltIDLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0010ProductAltIDLabel(){
return RO0010ProductAltIDLabel.getText();
}

public void assertText_RO0010ProductAltIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0010ProductAltIDLabel.getText());
}

public boolean verifyText_RO0010ProductAltIDLabel(String expectedValue){
if(RO0010ProductAltIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0010ProductAltIDLabel(String attributeName, String expectedValue){
if(RO0010ProductAltIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010ProductAltIDLabel(){
if (getElement_RO0010ProductAltIDLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010ProductAltIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010ProductAltIDLabel()==null) return null;
}
RO0010ProductAltIDLabel.isDisplayed();
return RO0010ProductAltIDLabel;
}

public WebElement verifyEnabled_RO0010ProductAltIDLabel() throws Exception {
try{
RO0010ProductAltIDLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010ProductAltIDLabel.isEnabled()) {
throw new Exception("RO0010ProductAltIDLabel is not Enabled");
}
return RO0010ProductAltIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010ProductAltIDLabel(){
try{
return waitForObject(this.PAGE, "RO0010ProductAltIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0010ProductAltIDLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010ProductAltIDLabel).perform();
RO0010ProductAltIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010ProductAltIDList(String attributeName, String expectedValue){
if(RO0010ProductAltIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010ProductAltIDList(){
if (getElement_RO0010ProductAltIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010ProductAltIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010ProductAltIDList()==null) return null;
}
RO0010ProductAltIDList.isDisplayed();
return RO0010ProductAltIDList;
}

public WebElement verifyEnabled_RO0010ProductAltIDList() throws Exception {
try{
RO0010ProductAltIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010ProductAltIDList.isEnabled()) {
throw new Exception("RO0010ProductAltIDList is not Enabled");
}
return RO0010ProductAltIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010ProductAltIDList(){
try{
return waitForObject(this.PAGE, "RO0010ProductAltIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010ProductAltIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0010ProductAltIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0010ProductAltIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0010ProductAltIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010MonthsToExpiryLabel(){
RO0010MonthsToExpiryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010MonthsToExpiryLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010MonthsToExpiryLabel).click(RO0010MonthsToExpiryLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010MonthsToExpiryLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0010MonthsToExpiryLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0010MonthsToExpiryLabel(){
return RO0010MonthsToExpiryLabel.getText();
}

public void assertText_RO0010MonthsToExpiryLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0010MonthsToExpiryLabel.getText());
}

public boolean verifyText_RO0010MonthsToExpiryLabel(String expectedValue){
if(RO0010MonthsToExpiryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0010MonthsToExpiryLabel(String attributeName, String expectedValue){
if(RO0010MonthsToExpiryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010MonthsToExpiryLabel(){
if (getElement_RO0010MonthsToExpiryLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010MonthsToExpiryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010MonthsToExpiryLabel()==null) return null;
}
RO0010MonthsToExpiryLabel.isDisplayed();
return RO0010MonthsToExpiryLabel;
}

public WebElement verifyEnabled_RO0010MonthsToExpiryLabel() throws Exception {
try{
RO0010MonthsToExpiryLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010MonthsToExpiryLabel.isEnabled()) {
throw new Exception("RO0010MonthsToExpiryLabel is not Enabled");
}
return RO0010MonthsToExpiryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010MonthsToExpiryLabel(){
try{
return waitForObject(this.PAGE, "RO0010MonthsToExpiryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0010MonthsToExpiryLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010MonthsToExpiryLabel).perform();
RO0010MonthsToExpiryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010MonthsToExpiryList(String attributeName, String expectedValue){
if(RO0010MonthsToExpiryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010MonthsToExpiryList(){
if (getElement_RO0010MonthsToExpiryList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010MonthsToExpiryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010MonthsToExpiryList()==null) return null;
}
RO0010MonthsToExpiryList.isDisplayed();
return RO0010MonthsToExpiryList;
}

public WebElement verifyEnabled_RO0010MonthsToExpiryList() throws Exception {
try{
RO0010MonthsToExpiryList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010MonthsToExpiryList.isEnabled()) {
throw new Exception("RO0010MonthsToExpiryList is not Enabled");
}
return RO0010MonthsToExpiryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010MonthsToExpiryList(){
try{
return waitForObject(this.PAGE, "RO0010MonthsToExpiryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010MonthsToExpiryList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0010MonthsToExpiryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0010MonthsToExpiryList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0010MonthsToExpiryList.findElements(By.tagName("li"));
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

public void click_RO0020ReportLabel(){
RO0020ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0020ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0020ReportLabel).click(RO0020ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0020ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0020ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0020ReportLabel(){
return RO0020ReportLabel.getText();
}

public void assertText_RO0020ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0020ReportLabel.getText());
}

public boolean verifyText_RO0020ReportLabel(String expectedValue){
if(RO0020ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0020ReportLabel(String attributeName, String expectedValue){
if(RO0020ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0020ReportLabel(){
if (getElement_RO0020ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0020ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0020ReportLabel()==null) return null;
}
RO0020ReportLabel.isDisplayed();
return RO0020ReportLabel;
}

public WebElement verifyEnabled_RO0020ReportLabel() throws Exception {
try{
RO0020ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0020ReportLabel.isEnabled()) {
throw new Exception("RO0020ReportLabel is not Enabled");
}
return RO0020ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0020ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0020ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0020ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0020ReportLabel).perform();
RO0020ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0020ReportOutputRadioButton(String attributeName, String expectedValue){
if(RO0020ReportOutputRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0020ReportOutputRadioButton(){
if (getElement_RO0020ReportOutputRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0020ReportOutputRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0020ReportOutputRadioButton()==null) return null;
}
RO0020ReportOutputRadioButton.isDisplayed();
return RO0020ReportOutputRadioButton;
}

public WebElement verifyEnabled_RO0020ReportOutputRadioButton() throws Exception {
try{
RO0020ReportOutputRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0020ReportOutputRadioButton.isEnabled()) {
throw new Exception("RO0020ReportOutputRadioButton is not Enabled");
}
return RO0020ReportOutputRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0020ReportOutputRadioButton(){
try{
return waitForObject(this.PAGE, "RO0020ReportOutputRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0020ReportOutputRadioButton(){
if(!RO0020ReportOutputRadioButton.isSelected()){
RO0020ReportOutputRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0020ReportOutputRadioButton(){
return RO0020ReportOutputRadioButton.isSelected();
}

public void click_RO0020DrillDownOrderDetailsLabel(){
RO0020DrillDownOrderDetailsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0020DrillDownOrderDetailsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0020DrillDownOrderDetailsLabel).click(RO0020DrillDownOrderDetailsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0020DrillDownOrderDetailsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0020DrillDownOrderDetailsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0020DrillDownOrderDetailsLabel(){
return RO0020DrillDownOrderDetailsLabel.getText();
}

public void assertText_RO0020DrillDownOrderDetailsLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0020DrillDownOrderDetailsLabel.getText());
}

public boolean verifyText_RO0020DrillDownOrderDetailsLabel(String expectedValue){
if(RO0020DrillDownOrderDetailsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0020DrillDownOrderDetailsLabel(String attributeName, String expectedValue){
if(RO0020DrillDownOrderDetailsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0020DrillDownOrderDetailsLabel(){
if (getElement_RO0020DrillDownOrderDetailsLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0020DrillDownOrderDetailsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0020DrillDownOrderDetailsLabel()==null) return null;
}
RO0020DrillDownOrderDetailsLabel.isDisplayed();
return RO0020DrillDownOrderDetailsLabel;
}

public WebElement verifyEnabled_RO0020DrillDownOrderDetailsLabel() throws Exception {
try{
RO0020DrillDownOrderDetailsLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0020DrillDownOrderDetailsLabel.isEnabled()) {
throw new Exception("RO0020DrillDownOrderDetailsLabel is not Enabled");
}
return RO0020DrillDownOrderDetailsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0020DrillDownOrderDetailsLabel(){
try{
return waitForObject(this.PAGE, "RO0020DrillDownOrderDetailsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0020DrillDownOrderDetailsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0020DrillDownOrderDetailsLabel).perform();
RO0020DrillDownOrderDetailsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0020DrillDownOrderDetailsList(String attributeName, String expectedValue){
if(RO0020DrillDownOrderDetailsList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0020DrillDownOrderDetailsList(){
if (getElement_RO0020DrillDownOrderDetailsList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0020DrillDownOrderDetailsList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0020DrillDownOrderDetailsList()==null) return null;
}
RO0020DrillDownOrderDetailsList.isDisplayed();
return RO0020DrillDownOrderDetailsList;
}

public WebElement verifyEnabled_RO0020DrillDownOrderDetailsList() throws Exception {
try{
RO0020DrillDownOrderDetailsList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0020DrillDownOrderDetailsList.isEnabled()) {
throw new Exception("RO0020DrillDownOrderDetailsList is not Enabled");
}
return RO0020DrillDownOrderDetailsList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0020DrillDownOrderDetailsList(){
try{
return waitForObject(this.PAGE, "RO0020DrillDownOrderDetailsList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0020DrillDownOrderDetailsList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0020DrillDownOrderDetailsList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0020DrillDownOrderDetailsList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0020DrillDownOrderDetailsList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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
action = "INV_ReportFilterPg [RO0010ReportOutputRadioButton]";
if (verifyPresent_RO0010ReportOutputRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010HPCLabel]";
if (verifyPresent_RO0010HPCLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010HPCList]";
if (verifyPresent_RO0010HPCList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010HPLTypeLabel]";
if (verifyPresent_RO0010HPLTypeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010HPLTypeList]";
if (verifyPresent_RO0010HPLTypeList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010AvailableLotStatusList]";
if (verifyPresent_RO0010AvailableLotStatusList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010SlectAllLotStatusButton]";
if (verifyPresent_RO0010SlectAllLotStatusButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010SelectedLotStatusList]";
if (verifyPresent_RO0010SelectedLotStatusList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010ProductAltIDLabel]";
if (verifyPresent_RO0010ProductAltIDLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010ProductAltIDList]";
if (verifyPresent_RO0010ProductAltIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010MonthsToExpiryLabel]";
if (verifyPresent_RO0010MonthsToExpiryLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010MonthsToExpiryList]";
if (verifyPresent_RO0010MonthsToExpiryList() == null) {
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
action = "INV_ReportFilterPg [RO0020ReportLabel]";
if (verifyPresent_RO0020ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0020ReportOutputRadioButton]";
if (verifyPresent_RO0020ReportOutputRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0020DrillDownOrderDetailsLabel]";
if (verifyPresent_RO0020DrillDownOrderDetailsLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0020DrillDownOrderDetailsList]";
if (verifyPresent_RO0020DrillDownOrderDetailsList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
