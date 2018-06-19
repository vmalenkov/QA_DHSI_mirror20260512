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

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030ReportLabel")
private WebElement RO0030ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030ReportOutputExcelRadioButton")
private WebElement RO0030ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030ReportOutputExcelDataOnlyRadioButton")
private WebElement RO0030ReportOutputExcelDataOnlyRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030StartDateTextBox")
private WebElement RO0030StartDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030EndDateTextBox")
private WebElement RO0030EndDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030HPLabel")
private WebElement RO0030HPLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030HPList")
private WebElement RO0030HPList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030AvailableCICategoryList")
private WebElement RO0030AvailableCICategoryList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030SelectedCICategoryList")
private WebElement RO0030SelectedCICategoryList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030SelecteAllCICategoryButton")
private WebElement RO0030SelecteAllCICategoryButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030AvailableProductAlternateIDList")
private WebElement RO0030AvailableProductAlternateIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030SelectedProductAlternateIDList")
private WebElement RO0030SelectedProductAlternateIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030SelecteAllProductAlternateIDButton")
private WebElement RO0030SelecteAllProductAlternateIDButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040ReportLabel")
private WebElement RO0040ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040ReportOutputPDFRadioButton")
private WebElement RO0040ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040AvailableCIList")
private WebElement RO0040AvailableCIList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040SelectedCIList")
private WebElement RO0040SelectedCIList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040SelecteAllCIButton")
private WebElement RO0040SelecteAllCIButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040DrillDownOrderDetailsLabel")
private WebElement RO0040DrillDownOrderDetailsLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040DrillDownOrderDetailsList")
private WebElement RO0040DrillDownOrderDetailsList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040HPLabel")
private WebElement RO0040HPLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040HPList")
private WebElement RO0040HPList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040ReplenishmentSourceLabel")
private WebElement RO0040ReplenishmentSourceLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040ReplenishmentSourceList")
private WebElement RO0040ReplenishmentSourceList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0050ReportLabel")
private WebElement RO0050ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0050ReportOutputPDFRadioButton")
private WebElement RO0050ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0050AvailableCIList")
private WebElement RO0050AvailableCIList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0050SelectedCIList")
private WebElement RO0050SelectedCIList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0050SelecteAllCIButton")
private WebElement RO0050SelecteAllCIButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060ReportLabel")
private WebElement RO0060ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060ReportOutputPDFRadioButton")
private WebElement RO0060ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060AvailableSDLList")
private WebElement RO0060AvailableSDLList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060SelectedSDLList")
private WebElement RO0060SelectedSDLList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060SelecteAllSDLButton")
private WebElement RO0060SelecteAllSDLButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060AvailableHPList")
private WebElement RO0060AvailableHPList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060SelectedHPList")
private WebElement RO0060SelectedHPList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060SelecteAllHPButton")
private WebElement RO0060SelecteAllHPButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060RunByLabel")
private WebElement RO0060RunByLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060RunByList")
private WebElement RO0060RunByList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0070ReportLabel")
private WebElement RO0070ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0070ReportOutputPDFRadioButton")
private WebElement RO0070ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0070ReturnToHPLabel")
private WebElement RO0070ReturnToHPLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0070ReturnToHPList")
private WebElement RO0070ReturnToHPList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0070AvailableDeliveryZonesList")
private WebElement RO0070AvailableDeliveryZonesList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0070SelectedDeliveryZonesList")
private WebElement RO0070SelectedDeliveryZonesList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0070SelecteAllDeliveryZonesButton")
private WebElement RO0070SelecteAllDeliveryZonesButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0090ReportLabel")
private WebElement RO0090ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0090ReportOutputExcelRadioButton")
private WebElement RO0090ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0090ReportOutputExcelDataOnlyRadioButton")
private WebElement RO0090ReportOutputExcelDataOnlyRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0090GroupByLabel")
private WebElement RO0090GroupByLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0090GroupByList")
private WebElement RO0090GroupByList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0090ReplenishmentSourceLabel")
private WebElement RO0090ReplenishmentSourceLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0090ReplenishmentSourceList")
private WebElement RO0090ReplenishmentSourceList;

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

public void click_RO0030ReportLabel(){
RO0030ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030ReportLabel).click(RO0030ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0030ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0030ReportLabel(){
return RO0030ReportLabel.getText();
}

public void assertText_RO0030ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0030ReportLabel.getText());
}

public boolean verifyText_RO0030ReportLabel(String expectedValue){
if(RO0030ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0030ReportLabel(String attributeName, String expectedValue){
if(RO0030ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030ReportLabel(){
if (getElement_RO0030ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030ReportLabel()==null) return null;
}
RO0030ReportLabel.isDisplayed();
return RO0030ReportLabel;
}

public WebElement verifyEnabled_RO0030ReportLabel() throws Exception {
try{
RO0030ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030ReportLabel.isEnabled()) {
throw new Exception("RO0030ReportLabel is not Enabled");
}
return RO0030ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0030ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0030ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030ReportLabel).perform();
RO0030ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0030ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030ReportOutputExcelRadioButton(){
if (getElement_RO0030ReportOutputExcelRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030ReportOutputExcelRadioButton()==null) return null;
}
RO0030ReportOutputExcelRadioButton.isDisplayed();
return RO0030ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0030ReportOutputExcelRadioButton() throws Exception {
try{
RO0030ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0030ReportOutputExcelRadioButton is not Enabled");
}
return RO0030ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030ReportOutputExcelRadioButton(){
try{
return waitForObject(this.PAGE, "RO0030ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030ReportOutputExcelRadioButton(){
if(!RO0030ReportOutputExcelRadioButton.isSelected()){
RO0030ReportOutputExcelRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0030ReportOutputExcelRadioButton(){
return RO0030ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0030ReportOutputExcelDataOnlyRadioButton(String attributeName, String expectedValue){
if(RO0030ReportOutputExcelDataOnlyRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030ReportOutputExcelDataOnlyRadioButton(){
if (getElement_RO0030ReportOutputExcelDataOnlyRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030ReportOutputExcelDataOnlyRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030ReportOutputExcelDataOnlyRadioButton()==null) return null;
}
RO0030ReportOutputExcelDataOnlyRadioButton.isDisplayed();
return RO0030ReportOutputExcelDataOnlyRadioButton;
}

public WebElement verifyEnabled_RO0030ReportOutputExcelDataOnlyRadioButton() throws Exception {
try{
RO0030ReportOutputExcelDataOnlyRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030ReportOutputExcelDataOnlyRadioButton.isEnabled()) {
throw new Exception("RO0030ReportOutputExcelDataOnlyRadioButton is not Enabled");
}
return RO0030ReportOutputExcelDataOnlyRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030ReportOutputExcelDataOnlyRadioButton(){
try{
return waitForObject(this.PAGE, "RO0030ReportOutputExcelDataOnlyRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030ReportOutputExcelDataOnlyRadioButton(){
if(!RO0030ReportOutputExcelDataOnlyRadioButton.isSelected()){
RO0030ReportOutputExcelDataOnlyRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0030ReportOutputExcelDataOnlyRadioButton(){
return RO0030ReportOutputExcelDataOnlyRadioButton.isSelected();
}

public void fill_RO0030StartDateTextBox(String expectedValue, long millis) throws Exception {
RO0030StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0030StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0030StartDateTextBox(){
RO0030StartDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030StartDateTextBox(){
RO0030StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0030StartDateTextBox(){
return RO0030StartDateTextBox.getAttribute("value");
}

public void assertText_RO0030StartDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0030StartDateTextBox.getText());
}

public boolean verifyText_RO0030StartDateTextBox(String expectedValue){
if(RO0030StartDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0030StartDateTextBox(String attributeName, String expectedValue){
if(RO0030StartDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030StartDateTextBox(){
if (getElement_RO0030StartDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030StartDateTextBox()==null) return null;
}
RO0030StartDateTextBox.isDisplayed();
return RO0030StartDateTextBox;
}

public WebElement verifyEnabled_RO0030StartDateTextBox() throws Exception {
try{
RO0030StartDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030StartDateTextBox.isEnabled()) {
throw new Exception("RO0030StartDateTextBox is not Enabled");
}
return RO0030StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030StartDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0030StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0030StartDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030StartDateTextBox).perform();
RO0030StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO0030EndDateTextBox(String expectedValue, long millis) throws Exception {
RO0030EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0030EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0030EndDateTextBox(){
RO0030EndDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030EndDateTextBox(){
RO0030EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0030EndDateTextBox(){
return RO0030EndDateTextBox.getAttribute("value");
}

public void assertText_RO0030EndDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0030EndDateTextBox.getText());
}

public boolean verifyText_RO0030EndDateTextBox(String expectedValue){
if(RO0030EndDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0030EndDateTextBox(String attributeName, String expectedValue){
if(RO0030EndDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030EndDateTextBox(){
if (getElement_RO0030EndDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030EndDateTextBox()==null) return null;
}
RO0030EndDateTextBox.isDisplayed();
return RO0030EndDateTextBox;
}

public WebElement verifyEnabled_RO0030EndDateTextBox() throws Exception {
try{
RO0030EndDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030EndDateTextBox.isEnabled()) {
throw new Exception("RO0030EndDateTextBox is not Enabled");
}
return RO0030EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030EndDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0030EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0030EndDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030EndDateTextBox).perform();
RO0030EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030HPLabel(){
RO0030HPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030HPLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030HPLabel).click(RO0030HPLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030HPLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0030HPLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0030HPLabel(){
return RO0030HPLabel.getText();
}

public void assertText_RO0030HPLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0030HPLabel.getText());
}

public boolean verifyText_RO0030HPLabel(String expectedValue){
if(RO0030HPLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0030HPLabel(String attributeName, String expectedValue){
if(RO0030HPLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030HPLabel(){
if (getElement_RO0030HPLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030HPLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030HPLabel()==null) return null;
}
RO0030HPLabel.isDisplayed();
return RO0030HPLabel;
}

public WebElement verifyEnabled_RO0030HPLabel() throws Exception {
try{
RO0030HPLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030HPLabel.isEnabled()) {
throw new Exception("RO0030HPLabel is not Enabled");
}
return RO0030HPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030HPLabel(){
try{
return waitForObject(this.PAGE, "RO0030HPLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0030HPLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030HPLabel).perform();
RO0030HPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030HPList(String attributeName, String expectedValue){
if(RO0030HPList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030HPList(){
if (getElement_RO0030HPList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030HPList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030HPList()==null) return null;
}
RO0030HPList.isDisplayed();
return RO0030HPList;
}

public WebElement verifyEnabled_RO0030HPList() throws Exception {
try{
RO0030HPList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030HPList.isEnabled()) {
throw new Exception("RO0030HPList is not Enabled");
}
return RO0030HPList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030HPList(){
try{
return waitForObject(this.PAGE, "RO0030HPList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030HPList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0030HPList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0030HPList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0030HPList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030AvailableCICategoryList(String attributeName, String expectedValue){
if(RO0030AvailableCICategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030AvailableCICategoryList(){
if (getElement_RO0030AvailableCICategoryList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030AvailableCICategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030AvailableCICategoryList()==null) return null;
}
RO0030AvailableCICategoryList.isDisplayed();
return RO0030AvailableCICategoryList;
}

public WebElement verifyEnabled_RO0030AvailableCICategoryList() throws Exception {
try{
RO0030AvailableCICategoryList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030AvailableCICategoryList.isEnabled()) {
throw new Exception("RO0030AvailableCICategoryList is not Enabled");
}
return RO0030AvailableCICategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030AvailableCICategoryList(){
try{
return waitForObject(this.PAGE, "RO0030AvailableCICategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030AvailableCICategoryList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0030AvailableCICategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0030AvailableCICategoryList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0030AvailableCICategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030SelectedCICategoryList(String attributeName, String expectedValue){
if(RO0030SelectedCICategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030SelectedCICategoryList(){
if (getElement_RO0030SelectedCICategoryList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030SelectedCICategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030SelectedCICategoryList()==null) return null;
}
RO0030SelectedCICategoryList.isDisplayed();
return RO0030SelectedCICategoryList;
}

public WebElement verifyEnabled_RO0030SelectedCICategoryList() throws Exception {
try{
RO0030SelectedCICategoryList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030SelectedCICategoryList.isEnabled()) {
throw new Exception("RO0030SelectedCICategoryList is not Enabled");
}
return RO0030SelectedCICategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030SelectedCICategoryList(){
try{
return waitForObject(this.PAGE, "RO0030SelectedCICategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030SelectedCICategoryList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0030SelectedCICategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0030SelectedCICategoryList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0030SelectedCICategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030SelecteAllCICategoryButton(){
RO0030SelecteAllCICategoryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030SelecteAllCICategoryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030SelecteAllCICategoryButton).click(RO0030SelecteAllCICategoryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030SelecteAllCICategoryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0030SelecteAllCICategoryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030SelecteAllCICategoryButton(String attributeName, String expectedValue){
if(RO0030SelecteAllCICategoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030SelecteAllCICategoryButton(){
if (getElement_RO0030SelecteAllCICategoryButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030SelecteAllCICategoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030SelecteAllCICategoryButton()==null) return null;
}
RO0030SelecteAllCICategoryButton.isDisplayed();
return RO0030SelecteAllCICategoryButton;
}

public WebElement verifyEnabled_RO0030SelecteAllCICategoryButton() throws Exception {
try{
RO0030SelecteAllCICategoryButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030SelecteAllCICategoryButton.isEnabled()) {
throw new Exception("RO0030SelecteAllCICategoryButton is not Enabled");
}
return RO0030SelecteAllCICategoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030SelecteAllCICategoryButton(){
try{
return waitForObject(this.PAGE, "RO0030SelecteAllCICategoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RO0030AvailableProductAlternateIDList(String attributeName, String expectedValue){
if(RO0030AvailableProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030AvailableProductAlternateIDList(){
if (getElement_RO0030AvailableProductAlternateIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030AvailableProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030AvailableProductAlternateIDList()==null) return null;
}
RO0030AvailableProductAlternateIDList.isDisplayed();
return RO0030AvailableProductAlternateIDList;
}

public WebElement verifyEnabled_RO0030AvailableProductAlternateIDList() throws Exception {
try{
RO0030AvailableProductAlternateIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030AvailableProductAlternateIDList.isEnabled()) {
throw new Exception("RO0030AvailableProductAlternateIDList is not Enabled");
}
return RO0030AvailableProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030AvailableProductAlternateIDList(){
try{
return waitForObject(this.PAGE, "RO0030AvailableProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030AvailableProductAlternateIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0030AvailableProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0030AvailableProductAlternateIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0030AvailableProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030SelectedProductAlternateIDList(String attributeName, String expectedValue){
if(RO0030SelectedProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030SelectedProductAlternateIDList(){
if (getElement_RO0030SelectedProductAlternateIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030SelectedProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030SelectedProductAlternateIDList()==null) return null;
}
RO0030SelectedProductAlternateIDList.isDisplayed();
return RO0030SelectedProductAlternateIDList;
}

public WebElement verifyEnabled_RO0030SelectedProductAlternateIDList() throws Exception {
try{
RO0030SelectedProductAlternateIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030SelectedProductAlternateIDList.isEnabled()) {
throw new Exception("RO0030SelectedProductAlternateIDList is not Enabled");
}
return RO0030SelectedProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030SelectedProductAlternateIDList(){
try{
return waitForObject(this.PAGE, "RO0030SelectedProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030SelectedProductAlternateIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0030SelectedProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0030SelectedProductAlternateIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0030SelectedProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030SelecteAllProductAlternateIDButton(){
RO0030SelecteAllProductAlternateIDButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030SelecteAllProductAlternateIDButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030SelecteAllProductAlternateIDButton).click(RO0030SelecteAllProductAlternateIDButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030SelecteAllProductAlternateIDButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0030SelecteAllProductAlternateIDButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030SelecteAllProductAlternateIDButton(String attributeName, String expectedValue){
if(RO0030SelecteAllProductAlternateIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030SelecteAllProductAlternateIDButton(){
if (getElement_RO0030SelecteAllProductAlternateIDButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030SelecteAllProductAlternateIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030SelecteAllProductAlternateIDButton()==null) return null;
}
RO0030SelecteAllProductAlternateIDButton.isDisplayed();
return RO0030SelecteAllProductAlternateIDButton;
}

public WebElement verifyEnabled_RO0030SelecteAllProductAlternateIDButton() throws Exception {
try{
RO0030SelecteAllProductAlternateIDButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030SelecteAllProductAlternateIDButton.isEnabled()) {
throw new Exception("RO0030SelecteAllProductAlternateIDButton is not Enabled");
}
return RO0030SelecteAllProductAlternateIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030SelecteAllProductAlternateIDButton(){
try{
return waitForObject(this.PAGE, "RO0030SelecteAllProductAlternateIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0040ReportLabel(){
RO0040ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040ReportLabel).click(RO0040ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0040ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0040ReportLabel(){
return RO0040ReportLabel.getText();
}

public void assertText_RO0040ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0040ReportLabel.getText());
}

public boolean verifyText_RO0040ReportLabel(String expectedValue){
if(RO0040ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0040ReportLabel(String attributeName, String expectedValue){
if(RO0040ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040ReportLabel(){
if (getElement_RO0040ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040ReportLabel()==null) return null;
}
RO0040ReportLabel.isDisplayed();
return RO0040ReportLabel;
}

public WebElement verifyEnabled_RO0040ReportLabel() throws Exception {
try{
RO0040ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040ReportLabel.isEnabled()) {
throw new Exception("RO0040ReportLabel is not Enabled");
}
return RO0040ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0040ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0040ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040ReportLabel).perform();
RO0040ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0040ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0040ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040ReportOutputPDFRadioButton(){
if (getElement_RO0040ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040ReportOutputPDFRadioButton()==null) return null;
}
RO0040ReportOutputPDFRadioButton.isDisplayed();
return RO0040ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0040ReportOutputPDFRadioButton() throws Exception {
try{
RO0040ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0040ReportOutputPDFRadioButton is not Enabled");
}
return RO0040ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0040ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0040ReportOutputPDFRadioButton(){
if(!RO0040ReportOutputPDFRadioButton.isSelected()){
RO0040ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0040ReportOutputPDFRadioButton(){
return RO0040ReportOutputPDFRadioButton.isSelected();
}

public boolean verifyAttribute_RO0040AvailableCIList(String attributeName, String expectedValue){
if(RO0040AvailableCIList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040AvailableCIList(){
if (getElement_RO0040AvailableCIList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040AvailableCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040AvailableCIList()==null) return null;
}
RO0040AvailableCIList.isDisplayed();
return RO0040AvailableCIList;
}

public WebElement verifyEnabled_RO0040AvailableCIList() throws Exception {
try{
RO0040AvailableCIList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040AvailableCIList.isEnabled()) {
throw new Exception("RO0040AvailableCIList is not Enabled");
}
return RO0040AvailableCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040AvailableCIList(){
try{
return waitForObject(this.PAGE, "RO0040AvailableCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0040AvailableCIList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0040AvailableCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0040AvailableCIList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0040AvailableCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0040SelectedCIList(String attributeName, String expectedValue){
if(RO0040SelectedCIList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040SelectedCIList(){
if (getElement_RO0040SelectedCIList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040SelectedCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040SelectedCIList()==null) return null;
}
RO0040SelectedCIList.isDisplayed();
return RO0040SelectedCIList;
}

public WebElement verifyEnabled_RO0040SelectedCIList() throws Exception {
try{
RO0040SelectedCIList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040SelectedCIList.isEnabled()) {
throw new Exception("RO0040SelectedCIList is not Enabled");
}
return RO0040SelectedCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040SelectedCIList(){
try{
return waitForObject(this.PAGE, "RO0040SelectedCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0040SelectedCIList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0040SelectedCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0040SelectedCIList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0040SelectedCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040SelecteAllCIButton(){
RO0040SelecteAllCIButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040SelecteAllCIButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040SelecteAllCIButton).click(RO0040SelecteAllCIButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040SelecteAllCIButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0040SelecteAllCIButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0040SelecteAllCIButton(String attributeName, String expectedValue){
if(RO0040SelecteAllCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040SelecteAllCIButton(){
if (getElement_RO0040SelecteAllCIButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040SelecteAllCIButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040SelecteAllCIButton()==null) return null;
}
RO0040SelecteAllCIButton.isDisplayed();
return RO0040SelecteAllCIButton;
}

public WebElement verifyEnabled_RO0040SelecteAllCIButton() throws Exception {
try{
RO0040SelecteAllCIButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040SelecteAllCIButton.isEnabled()) {
throw new Exception("RO0040SelecteAllCIButton is not Enabled");
}
return RO0040SelecteAllCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040SelecteAllCIButton(){
try{
return waitForObject(this.PAGE, "RO0040SelecteAllCIButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0040DrillDownOrderDetailsLabel(){
RO0040DrillDownOrderDetailsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040DrillDownOrderDetailsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040DrillDownOrderDetailsLabel).click(RO0040DrillDownOrderDetailsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040DrillDownOrderDetailsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0040DrillDownOrderDetailsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0040DrillDownOrderDetailsLabel(){
return RO0040DrillDownOrderDetailsLabel.getText();
}

public void assertText_RO0040DrillDownOrderDetailsLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0040DrillDownOrderDetailsLabel.getText());
}

public boolean verifyText_RO0040DrillDownOrderDetailsLabel(String expectedValue){
if(RO0040DrillDownOrderDetailsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0040DrillDownOrderDetailsLabel(String attributeName, String expectedValue){
if(RO0040DrillDownOrderDetailsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040DrillDownOrderDetailsLabel(){
if (getElement_RO0040DrillDownOrderDetailsLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040DrillDownOrderDetailsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040DrillDownOrderDetailsLabel()==null) return null;
}
RO0040DrillDownOrderDetailsLabel.isDisplayed();
return RO0040DrillDownOrderDetailsLabel;
}

public WebElement verifyEnabled_RO0040DrillDownOrderDetailsLabel() throws Exception {
try{
RO0040DrillDownOrderDetailsLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040DrillDownOrderDetailsLabel.isEnabled()) {
throw new Exception("RO0040DrillDownOrderDetailsLabel is not Enabled");
}
return RO0040DrillDownOrderDetailsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040DrillDownOrderDetailsLabel(){
try{
return waitForObject(this.PAGE, "RO0040DrillDownOrderDetailsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0040DrillDownOrderDetailsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040DrillDownOrderDetailsLabel).perform();
RO0040DrillDownOrderDetailsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0040DrillDownOrderDetailsList(String attributeName, String expectedValue){
if(RO0040DrillDownOrderDetailsList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040DrillDownOrderDetailsList(){
if (getElement_RO0040DrillDownOrderDetailsList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040DrillDownOrderDetailsList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040DrillDownOrderDetailsList()==null) return null;
}
RO0040DrillDownOrderDetailsList.isDisplayed();
return RO0040DrillDownOrderDetailsList;
}

public WebElement verifyEnabled_RO0040DrillDownOrderDetailsList() throws Exception {
try{
RO0040DrillDownOrderDetailsList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040DrillDownOrderDetailsList.isEnabled()) {
throw new Exception("RO0040DrillDownOrderDetailsList is not Enabled");
}
return RO0040DrillDownOrderDetailsList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040DrillDownOrderDetailsList(){
try{
return waitForObject(this.PAGE, "RO0040DrillDownOrderDetailsList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0040DrillDownOrderDetailsList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0040DrillDownOrderDetailsList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0040DrillDownOrderDetailsList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0040DrillDownOrderDetailsList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040HPLabel(){
RO0040HPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040HPLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040HPLabel).click(RO0040HPLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040HPLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0040HPLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0040HPLabel(){
return RO0040HPLabel.getText();
}

public void assertText_RO0040HPLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0040HPLabel.getText());
}

public boolean verifyText_RO0040HPLabel(String expectedValue){
if(RO0040HPLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0040HPLabel(String attributeName, String expectedValue){
if(RO0040HPLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040HPLabel(){
if (getElement_RO0040HPLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040HPLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040HPLabel()==null) return null;
}
RO0040HPLabel.isDisplayed();
return RO0040HPLabel;
}

public WebElement verifyEnabled_RO0040HPLabel() throws Exception {
try{
RO0040HPLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040HPLabel.isEnabled()) {
throw new Exception("RO0040HPLabel is not Enabled");
}
return RO0040HPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040HPLabel(){
try{
return waitForObject(this.PAGE, "RO0040HPLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0040HPLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040HPLabel).perform();
RO0040HPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0040HPList(String attributeName, String expectedValue){
if(RO0040HPList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040HPList(){
if (getElement_RO0040HPList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040HPList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040HPList()==null) return null;
}
RO0040HPList.isDisplayed();
return RO0040HPList;
}

public WebElement verifyEnabled_RO0040HPList() throws Exception {
try{
RO0040HPList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040HPList.isEnabled()) {
throw new Exception("RO0040HPList is not Enabled");
}
return RO0040HPList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040HPList(){
try{
return waitForObject(this.PAGE, "RO0040HPList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0040HPList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0040HPList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0040HPList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0040HPList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040ReplenishmentSourceLabel(){
RO0040ReplenishmentSourceLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040ReplenishmentSourceLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040ReplenishmentSourceLabel).click(RO0040ReplenishmentSourceLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040ReplenishmentSourceLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0040ReplenishmentSourceLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0040ReplenishmentSourceLabel(){
return RO0040ReplenishmentSourceLabel.getText();
}

public void assertText_RO0040ReplenishmentSourceLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0040ReplenishmentSourceLabel.getText());
}

public boolean verifyText_RO0040ReplenishmentSourceLabel(String expectedValue){
if(RO0040ReplenishmentSourceLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0040ReplenishmentSourceLabel(String attributeName, String expectedValue){
if(RO0040ReplenishmentSourceLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040ReplenishmentSourceLabel(){
if (getElement_RO0040ReplenishmentSourceLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040ReplenishmentSourceLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040ReplenishmentSourceLabel()==null) return null;
}
RO0040ReplenishmentSourceLabel.isDisplayed();
return RO0040ReplenishmentSourceLabel;
}

public WebElement verifyEnabled_RO0040ReplenishmentSourceLabel() throws Exception {
try{
RO0040ReplenishmentSourceLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040ReplenishmentSourceLabel.isEnabled()) {
throw new Exception("RO0040ReplenishmentSourceLabel is not Enabled");
}
return RO0040ReplenishmentSourceLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040ReplenishmentSourceLabel(){
try{
return waitForObject(this.PAGE, "RO0040ReplenishmentSourceLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0040ReplenishmentSourceLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040ReplenishmentSourceLabel).perform();
RO0040ReplenishmentSourceLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0040ReplenishmentSourceList(String attributeName, String expectedValue){
if(RO0040ReplenishmentSourceList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040ReplenishmentSourceList(){
if (getElement_RO0040ReplenishmentSourceList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040ReplenishmentSourceList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040ReplenishmentSourceList()==null) return null;
}
RO0040ReplenishmentSourceList.isDisplayed();
return RO0040ReplenishmentSourceList;
}

public WebElement verifyEnabled_RO0040ReplenishmentSourceList() throws Exception {
try{
RO0040ReplenishmentSourceList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040ReplenishmentSourceList.isEnabled()) {
throw new Exception("RO0040ReplenishmentSourceList is not Enabled");
}
return RO0040ReplenishmentSourceList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040ReplenishmentSourceList(){
try{
return waitForObject(this.PAGE, "RO0040ReplenishmentSourceList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0040ReplenishmentSourceList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0040ReplenishmentSourceList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0040ReplenishmentSourceList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0040ReplenishmentSourceList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0050ReportLabel(){
RO0050ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0050ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0050ReportLabel).click(RO0050ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0050ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0050ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0050ReportLabel(){
return RO0050ReportLabel.getText();
}

public void assertText_RO0050ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0050ReportLabel.getText());
}

public boolean verifyText_RO0050ReportLabel(String expectedValue){
if(RO0050ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0050ReportLabel(String attributeName, String expectedValue){
if(RO0050ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0050ReportLabel(){
if (getElement_RO0050ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0050ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0050ReportLabel()==null) return null;
}
RO0050ReportLabel.isDisplayed();
return RO0050ReportLabel;
}

public WebElement verifyEnabled_RO0050ReportLabel() throws Exception {
try{
RO0050ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0050ReportLabel.isEnabled()) {
throw new Exception("RO0050ReportLabel is not Enabled");
}
return RO0050ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0050ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0050ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0050ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0050ReportLabel).perform();
RO0050ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0050ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0050ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0050ReportOutputPDFRadioButton(){
if (getElement_RO0050ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0050ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0050ReportOutputPDFRadioButton()==null) return null;
}
RO0050ReportOutputPDFRadioButton.isDisplayed();
return RO0050ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0050ReportOutputPDFRadioButton() throws Exception {
try{
RO0050ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0050ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0050ReportOutputPDFRadioButton is not Enabled");
}
return RO0050ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0050ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0050ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0050ReportOutputPDFRadioButton(){
if(!RO0050ReportOutputPDFRadioButton.isSelected()){
RO0050ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0050ReportOutputPDFRadioButton(){
return RO0050ReportOutputPDFRadioButton.isSelected();
}

public boolean verifyAttribute_RO0050AvailableCIList(String attributeName, String expectedValue){
if(RO0050AvailableCIList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0050AvailableCIList(){
if (getElement_RO0050AvailableCIList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0050AvailableCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0050AvailableCIList()==null) return null;
}
RO0050AvailableCIList.isDisplayed();
return RO0050AvailableCIList;
}

public WebElement verifyEnabled_RO0050AvailableCIList() throws Exception {
try{
RO0050AvailableCIList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0050AvailableCIList.isEnabled()) {
throw new Exception("RO0050AvailableCIList is not Enabled");
}
return RO0050AvailableCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0050AvailableCIList(){
try{
return waitForObject(this.PAGE, "RO0050AvailableCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0050AvailableCIList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0050AvailableCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0050AvailableCIList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0050AvailableCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0050SelectedCIList(String attributeName, String expectedValue){
if(RO0050SelectedCIList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0050SelectedCIList(){
if (getElement_RO0050SelectedCIList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0050SelectedCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0050SelectedCIList()==null) return null;
}
RO0050SelectedCIList.isDisplayed();
return RO0050SelectedCIList;
}

public WebElement verifyEnabled_RO0050SelectedCIList() throws Exception {
try{
RO0050SelectedCIList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0050SelectedCIList.isEnabled()) {
throw new Exception("RO0050SelectedCIList is not Enabled");
}
return RO0050SelectedCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0050SelectedCIList(){
try{
return waitForObject(this.PAGE, "RO0050SelectedCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0050SelectedCIList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0050SelectedCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0050SelectedCIList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0050SelectedCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0050SelecteAllCIButton(){
RO0050SelecteAllCIButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0050SelecteAllCIButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0050SelecteAllCIButton).click(RO0050SelecteAllCIButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0050SelecteAllCIButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0050SelecteAllCIButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0050SelecteAllCIButton(String attributeName, String expectedValue){
if(RO0050SelecteAllCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0050SelecteAllCIButton(){
if (getElement_RO0050SelecteAllCIButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0050SelecteAllCIButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0050SelecteAllCIButton()==null) return null;
}
RO0050SelecteAllCIButton.isDisplayed();
return RO0050SelecteAllCIButton;
}

public WebElement verifyEnabled_RO0050SelecteAllCIButton() throws Exception {
try{
RO0050SelecteAllCIButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0050SelecteAllCIButton.isEnabled()) {
throw new Exception("RO0050SelecteAllCIButton is not Enabled");
}
return RO0050SelecteAllCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0050SelecteAllCIButton(){
try{
return waitForObject(this.PAGE, "RO0050SelecteAllCIButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0060ReportLabel(){
RO0060ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060ReportLabel).click(RO0060ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0060ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0060ReportLabel(){
return RO0060ReportLabel.getText();
}

public void assertText_RO0060ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0060ReportLabel.getText());
}

public boolean verifyText_RO0060ReportLabel(String expectedValue){
if(RO0060ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0060ReportLabel(String attributeName, String expectedValue){
if(RO0060ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060ReportLabel(){
if (getElement_RO0060ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060ReportLabel()==null) return null;
}
RO0060ReportLabel.isDisplayed();
return RO0060ReportLabel;
}

public WebElement verifyEnabled_RO0060ReportLabel() throws Exception {
try{
RO0060ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060ReportLabel.isEnabled()) {
throw new Exception("RO0060ReportLabel is not Enabled");
}
return RO0060ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0060ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0060ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060ReportLabel).perform();
RO0060ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0060ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0060ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060ReportOutputPDFRadioButton(){
if (getElement_RO0060ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060ReportOutputPDFRadioButton()==null) return null;
}
RO0060ReportOutputPDFRadioButton.isDisplayed();
return RO0060ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0060ReportOutputPDFRadioButton() throws Exception {
try{
RO0060ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0060ReportOutputPDFRadioButton is not Enabled");
}
return RO0060ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0060ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0060ReportOutputPDFRadioButton(){
if(!RO0060ReportOutputPDFRadioButton.isSelected()){
RO0060ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0060ReportOutputPDFRadioButton(){
return RO0060ReportOutputPDFRadioButton.isSelected();
}

public boolean verifyAttribute_RO0060AvailableSDLList(String attributeName, String expectedValue){
if(RO0060AvailableSDLList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060AvailableSDLList(){
if (getElement_RO0060AvailableSDLList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060AvailableSDLList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060AvailableSDLList()==null) return null;
}
RO0060AvailableSDLList.isDisplayed();
return RO0060AvailableSDLList;
}

public WebElement verifyEnabled_RO0060AvailableSDLList() throws Exception {
try{
RO0060AvailableSDLList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060AvailableSDLList.isEnabled()) {
throw new Exception("RO0060AvailableSDLList is not Enabled");
}
return RO0060AvailableSDLList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060AvailableSDLList(){
try{
return waitForObject(this.PAGE, "RO0060AvailableSDLList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0060AvailableSDLList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0060AvailableSDLList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0060AvailableSDLList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0060AvailableSDLList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0060SelectedSDLList(String attributeName, String expectedValue){
if(RO0060SelectedSDLList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060SelectedSDLList(){
if (getElement_RO0060SelectedSDLList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060SelectedSDLList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060SelectedSDLList()==null) return null;
}
RO0060SelectedSDLList.isDisplayed();
return RO0060SelectedSDLList;
}

public WebElement verifyEnabled_RO0060SelectedSDLList() throws Exception {
try{
RO0060SelectedSDLList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060SelectedSDLList.isEnabled()) {
throw new Exception("RO0060SelectedSDLList is not Enabled");
}
return RO0060SelectedSDLList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060SelectedSDLList(){
try{
return waitForObject(this.PAGE, "RO0060SelectedSDLList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0060SelectedSDLList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0060SelectedSDLList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0060SelectedSDLList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0060SelectedSDLList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060SelecteAllSDLButton(){
RO0060SelecteAllSDLButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060SelecteAllSDLButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060SelecteAllSDLButton).click(RO0060SelecteAllSDLButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060SelecteAllSDLButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0060SelecteAllSDLButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0060SelecteAllSDLButton(String attributeName, String expectedValue){
if(RO0060SelecteAllSDLButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060SelecteAllSDLButton(){
if (getElement_RO0060SelecteAllSDLButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060SelecteAllSDLButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060SelecteAllSDLButton()==null) return null;
}
RO0060SelecteAllSDLButton.isDisplayed();
return RO0060SelecteAllSDLButton;
}

public WebElement verifyEnabled_RO0060SelecteAllSDLButton() throws Exception {
try{
RO0060SelecteAllSDLButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060SelecteAllSDLButton.isEnabled()) {
throw new Exception("RO0060SelecteAllSDLButton is not Enabled");
}
return RO0060SelecteAllSDLButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060SelecteAllSDLButton(){
try{
return waitForObject(this.PAGE, "RO0060SelecteAllSDLButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RO0060AvailableHPList(String attributeName, String expectedValue){
if(RO0060AvailableHPList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060AvailableHPList(){
if (getElement_RO0060AvailableHPList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060AvailableHPList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060AvailableHPList()==null) return null;
}
RO0060AvailableHPList.isDisplayed();
return RO0060AvailableHPList;
}

public WebElement verifyEnabled_RO0060AvailableHPList() throws Exception {
try{
RO0060AvailableHPList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060AvailableHPList.isEnabled()) {
throw new Exception("RO0060AvailableHPList is not Enabled");
}
return RO0060AvailableHPList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060AvailableHPList(){
try{
return waitForObject(this.PAGE, "RO0060AvailableHPList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0060AvailableHPList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0060AvailableHPList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0060AvailableHPList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0060AvailableHPList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0060SelectedHPList(String attributeName, String expectedValue){
if(RO0060SelectedHPList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060SelectedHPList(){
if (getElement_RO0060SelectedHPList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060SelectedHPList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060SelectedHPList()==null) return null;
}
RO0060SelectedHPList.isDisplayed();
return RO0060SelectedHPList;
}

public WebElement verifyEnabled_RO0060SelectedHPList() throws Exception {
try{
RO0060SelectedHPList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060SelectedHPList.isEnabled()) {
throw new Exception("RO0060SelectedHPList is not Enabled");
}
return RO0060SelectedHPList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060SelectedHPList(){
try{
return waitForObject(this.PAGE, "RO0060SelectedHPList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0060SelectedHPList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0060SelectedHPList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0060SelectedHPList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0060SelectedHPList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060SelecteAllHPButton(){
RO0060SelecteAllHPButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060SelecteAllHPButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060SelecteAllHPButton).click(RO0060SelecteAllHPButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060SelecteAllHPButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0060SelecteAllHPButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0060SelecteAllHPButton(String attributeName, String expectedValue){
if(RO0060SelecteAllHPButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060SelecteAllHPButton(){
if (getElement_RO0060SelecteAllHPButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060SelecteAllHPButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060SelecteAllHPButton()==null) return null;
}
RO0060SelecteAllHPButton.isDisplayed();
return RO0060SelecteAllHPButton;
}

public WebElement verifyEnabled_RO0060SelecteAllHPButton() throws Exception {
try{
RO0060SelecteAllHPButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060SelecteAllHPButton.isEnabled()) {
throw new Exception("RO0060SelecteAllHPButton is not Enabled");
}
return RO0060SelecteAllHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060SelecteAllHPButton(){
try{
return waitForObject(this.PAGE, "RO0060SelecteAllHPButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0060RunByLabel(){
RO0060RunByLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060RunByLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060RunByLabel).click(RO0060RunByLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060RunByLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0060RunByLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0060RunByLabel(){
return RO0060RunByLabel.getText();
}

public void assertText_RO0060RunByLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0060RunByLabel.getText());
}

public boolean verifyText_RO0060RunByLabel(String expectedValue){
if(RO0060RunByLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0060RunByLabel(String attributeName, String expectedValue){
if(RO0060RunByLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060RunByLabel(){
if (getElement_RO0060RunByLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060RunByLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060RunByLabel()==null) return null;
}
RO0060RunByLabel.isDisplayed();
return RO0060RunByLabel;
}

public WebElement verifyEnabled_RO0060RunByLabel() throws Exception {
try{
RO0060RunByLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060RunByLabel.isEnabled()) {
throw new Exception("RO0060RunByLabel is not Enabled");
}
return RO0060RunByLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060RunByLabel(){
try{
return waitForObject(this.PAGE, "RO0060RunByLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0060RunByLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060RunByLabel).perform();
RO0060RunByLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0060RunByList(String attributeName, String expectedValue){
if(RO0060RunByList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060RunByList(){
if (getElement_RO0060RunByList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060RunByList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060RunByList()==null) return null;
}
RO0060RunByList.isDisplayed();
return RO0060RunByList;
}

public WebElement verifyEnabled_RO0060RunByList() throws Exception {
try{
RO0060RunByList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060RunByList.isEnabled()) {
throw new Exception("RO0060RunByList is not Enabled");
}
return RO0060RunByList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060RunByList(){
try{
return waitForObject(this.PAGE, "RO0060RunByList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0060RunByList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0060RunByList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0060RunByList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0060RunByList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0070ReportLabel(){
RO0070ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0070ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0070ReportLabel).click(RO0070ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0070ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0070ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0070ReportLabel(){
return RO0070ReportLabel.getText();
}

public void assertText_RO0070ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0070ReportLabel.getText());
}

public boolean verifyText_RO0070ReportLabel(String expectedValue){
if(RO0070ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0070ReportLabel(String attributeName, String expectedValue){
if(RO0070ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070ReportLabel(){
if (getElement_RO0070ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0070ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0070ReportLabel()==null) return null;
}
RO0070ReportLabel.isDisplayed();
return RO0070ReportLabel;
}

public WebElement verifyEnabled_RO0070ReportLabel() throws Exception {
try{
RO0070ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0070ReportLabel.isEnabled()) {
throw new Exception("RO0070ReportLabel is not Enabled");
}
return RO0070ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0070ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0070ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0070ReportLabel).perform();
RO0070ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0070ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0070ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070ReportOutputPDFRadioButton(){
if (getElement_RO0070ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0070ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0070ReportOutputPDFRadioButton()==null) return null;
}
RO0070ReportOutputPDFRadioButton.isDisplayed();
return RO0070ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0070ReportOutputPDFRadioButton() throws Exception {
try{
RO0070ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0070ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0070ReportOutputPDFRadioButton is not Enabled");
}
return RO0070ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0070ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0070ReportOutputPDFRadioButton(){
if(!RO0070ReportOutputPDFRadioButton.isSelected()){
RO0070ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0070ReportOutputPDFRadioButton(){
return RO0070ReportOutputPDFRadioButton.isSelected();
}

public void click_RO0070ReturnToHPLabel(){
RO0070ReturnToHPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0070ReturnToHPLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0070ReturnToHPLabel).click(RO0070ReturnToHPLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0070ReturnToHPLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0070ReturnToHPLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0070ReturnToHPLabel(){
return RO0070ReturnToHPLabel.getText();
}

public void assertText_RO0070ReturnToHPLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0070ReturnToHPLabel.getText());
}

public boolean verifyText_RO0070ReturnToHPLabel(String expectedValue){
if(RO0070ReturnToHPLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0070ReturnToHPLabel(String attributeName, String expectedValue){
if(RO0070ReturnToHPLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070ReturnToHPLabel(){
if (getElement_RO0070ReturnToHPLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0070ReturnToHPLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0070ReturnToHPLabel()==null) return null;
}
RO0070ReturnToHPLabel.isDisplayed();
return RO0070ReturnToHPLabel;
}

public WebElement verifyEnabled_RO0070ReturnToHPLabel() throws Exception {
try{
RO0070ReturnToHPLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0070ReturnToHPLabel.isEnabled()) {
throw new Exception("RO0070ReturnToHPLabel is not Enabled");
}
return RO0070ReturnToHPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070ReturnToHPLabel(){
try{
return waitForObject(this.PAGE, "RO0070ReturnToHPLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0070ReturnToHPLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0070ReturnToHPLabel).perform();
RO0070ReturnToHPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0070ReturnToHPList(String attributeName, String expectedValue){
if(RO0070ReturnToHPList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070ReturnToHPList(){
if (getElement_RO0070ReturnToHPList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0070ReturnToHPList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0070ReturnToHPList()==null) return null;
}
RO0070ReturnToHPList.isDisplayed();
return RO0070ReturnToHPList;
}

public WebElement verifyEnabled_RO0070ReturnToHPList() throws Exception {
try{
RO0070ReturnToHPList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0070ReturnToHPList.isEnabled()) {
throw new Exception("RO0070ReturnToHPList is not Enabled");
}
return RO0070ReturnToHPList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070ReturnToHPList(){
try{
return waitForObject(this.PAGE, "RO0070ReturnToHPList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0070ReturnToHPList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0070ReturnToHPList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0070ReturnToHPList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0070ReturnToHPList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0070AvailableDeliveryZonesList(String attributeName, String expectedValue){
if(RO0070AvailableDeliveryZonesList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070AvailableDeliveryZonesList(){
if (getElement_RO0070AvailableDeliveryZonesList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0070AvailableDeliveryZonesList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0070AvailableDeliveryZonesList()==null) return null;
}
RO0070AvailableDeliveryZonesList.isDisplayed();
return RO0070AvailableDeliveryZonesList;
}

public WebElement verifyEnabled_RO0070AvailableDeliveryZonesList() throws Exception {
try{
RO0070AvailableDeliveryZonesList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0070AvailableDeliveryZonesList.isEnabled()) {
throw new Exception("RO0070AvailableDeliveryZonesList is not Enabled");
}
return RO0070AvailableDeliveryZonesList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070AvailableDeliveryZonesList(){
try{
return waitForObject(this.PAGE, "RO0070AvailableDeliveryZonesList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0070AvailableDeliveryZonesList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0070AvailableDeliveryZonesList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0070AvailableDeliveryZonesList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0070AvailableDeliveryZonesList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0070SelectedDeliveryZonesList(String attributeName, String expectedValue){
if(RO0070SelectedDeliveryZonesList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070SelectedDeliveryZonesList(){
if (getElement_RO0070SelectedDeliveryZonesList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0070SelectedDeliveryZonesList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0070SelectedDeliveryZonesList()==null) return null;
}
RO0070SelectedDeliveryZonesList.isDisplayed();
return RO0070SelectedDeliveryZonesList;
}

public WebElement verifyEnabled_RO0070SelectedDeliveryZonesList() throws Exception {
try{
RO0070SelectedDeliveryZonesList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0070SelectedDeliveryZonesList.isEnabled()) {
throw new Exception("RO0070SelectedDeliveryZonesList is not Enabled");
}
return RO0070SelectedDeliveryZonesList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070SelectedDeliveryZonesList(){
try{
return waitForObject(this.PAGE, "RO0070SelectedDeliveryZonesList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0070SelectedDeliveryZonesList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0070SelectedDeliveryZonesList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0070SelectedDeliveryZonesList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0070SelectedDeliveryZonesList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0070SelecteAllDeliveryZonesButton(){
RO0070SelecteAllDeliveryZonesButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0070SelecteAllDeliveryZonesButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0070SelecteAllDeliveryZonesButton).click(RO0070SelecteAllDeliveryZonesButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0070SelecteAllDeliveryZonesButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0070SelecteAllDeliveryZonesButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0070SelecteAllDeliveryZonesButton(String attributeName, String expectedValue){
if(RO0070SelecteAllDeliveryZonesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070SelecteAllDeliveryZonesButton(){
if (getElement_RO0070SelecteAllDeliveryZonesButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0070SelecteAllDeliveryZonesButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0070SelecteAllDeliveryZonesButton()==null) return null;
}
RO0070SelecteAllDeliveryZonesButton.isDisplayed();
return RO0070SelecteAllDeliveryZonesButton;
}

public WebElement verifyEnabled_RO0070SelecteAllDeliveryZonesButton() throws Exception {
try{
RO0070SelecteAllDeliveryZonesButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0070SelecteAllDeliveryZonesButton.isEnabled()) {
throw new Exception("RO0070SelecteAllDeliveryZonesButton is not Enabled");
}
return RO0070SelecteAllDeliveryZonesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070SelecteAllDeliveryZonesButton(){
try{
return waitForObject(this.PAGE, "RO0070SelecteAllDeliveryZonesButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0090ReportLabel(){
RO0090ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0090ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090ReportLabel).click(RO0090ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0090ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0090ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0090ReportLabel(){
return RO0090ReportLabel.getText();
}

public void assertText_RO0090ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0090ReportLabel.getText());
}

public boolean verifyText_RO0090ReportLabel(String expectedValue){
if(RO0090ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0090ReportLabel(String attributeName, String expectedValue){
if(RO0090ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0090ReportLabel(){
if (getElement_RO0090ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0090ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0090ReportLabel()==null) return null;
}
RO0090ReportLabel.isDisplayed();
return RO0090ReportLabel;
}

public WebElement verifyEnabled_RO0090ReportLabel() throws Exception {
try{
RO0090ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0090ReportLabel.isEnabled()) {
throw new Exception("RO0090ReportLabel is not Enabled");
}
return RO0090ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0090ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0090ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090ReportLabel).perform();
RO0090ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0090ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0090ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0090ReportOutputExcelRadioButton(){
if (getElement_RO0090ReportOutputExcelRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0090ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0090ReportOutputExcelRadioButton()==null) return null;
}
RO0090ReportOutputExcelRadioButton.isDisplayed();
return RO0090ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0090ReportOutputExcelRadioButton() throws Exception {
try{
RO0090ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0090ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0090ReportOutputExcelRadioButton is not Enabled");
}
return RO0090ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090ReportOutputExcelRadioButton(){
try{
return waitForObject(this.PAGE, "RO0090ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0090ReportOutputExcelRadioButton(){
if(!RO0090ReportOutputExcelRadioButton.isSelected()){
RO0090ReportOutputExcelRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0090ReportOutputExcelRadioButton(){
return RO0090ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0090ReportOutputExcelDataOnlyRadioButton(String attributeName, String expectedValue){
if(RO0090ReportOutputExcelDataOnlyRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0090ReportOutputExcelDataOnlyRadioButton(){
if (getElement_RO0090ReportOutputExcelDataOnlyRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0090ReportOutputExcelDataOnlyRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0090ReportOutputExcelDataOnlyRadioButton()==null) return null;
}
RO0090ReportOutputExcelDataOnlyRadioButton.isDisplayed();
return RO0090ReportOutputExcelDataOnlyRadioButton;
}

public WebElement verifyEnabled_RO0090ReportOutputExcelDataOnlyRadioButton() throws Exception {
try{
RO0090ReportOutputExcelDataOnlyRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0090ReportOutputExcelDataOnlyRadioButton.isEnabled()) {
throw new Exception("RO0090ReportOutputExcelDataOnlyRadioButton is not Enabled");
}
return RO0090ReportOutputExcelDataOnlyRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090ReportOutputExcelDataOnlyRadioButton(){
try{
return waitForObject(this.PAGE, "RO0090ReportOutputExcelDataOnlyRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0090ReportOutputExcelDataOnlyRadioButton(){
if(!RO0090ReportOutputExcelDataOnlyRadioButton.isSelected()){
RO0090ReportOutputExcelDataOnlyRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0090ReportOutputExcelDataOnlyRadioButton(){
return RO0090ReportOutputExcelDataOnlyRadioButton.isSelected();
}

public void click_RO0090GroupByLabel(){
RO0090GroupByLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0090GroupByLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090GroupByLabel).click(RO0090GroupByLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0090GroupByLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0090GroupByLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0090GroupByLabel(){
return RO0090GroupByLabel.getText();
}

public void assertText_RO0090GroupByLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0090GroupByLabel.getText());
}

public boolean verifyText_RO0090GroupByLabel(String expectedValue){
if(RO0090GroupByLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0090GroupByLabel(String attributeName, String expectedValue){
if(RO0090GroupByLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0090GroupByLabel(){
if (getElement_RO0090GroupByLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0090GroupByLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0090GroupByLabel()==null) return null;
}
RO0090GroupByLabel.isDisplayed();
return RO0090GroupByLabel;
}

public WebElement verifyEnabled_RO0090GroupByLabel() throws Exception {
try{
RO0090GroupByLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0090GroupByLabel.isEnabled()) {
throw new Exception("RO0090GroupByLabel is not Enabled");
}
return RO0090GroupByLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090GroupByLabel(){
try{
return waitForObject(this.PAGE, "RO0090GroupByLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0090GroupByLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090GroupByLabel).perform();
RO0090GroupByLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0090GroupByList(String attributeName, String expectedValue){
if(RO0090GroupByList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0090GroupByList(){
if (getElement_RO0090GroupByList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0090GroupByList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0090GroupByList()==null) return null;
}
RO0090GroupByList.isDisplayed();
return RO0090GroupByList;
}

public WebElement verifyEnabled_RO0090GroupByList() throws Exception {
try{
RO0090GroupByList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0090GroupByList.isEnabled()) {
throw new Exception("RO0090GroupByList is not Enabled");
}
return RO0090GroupByList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090GroupByList(){
try{
return waitForObject(this.PAGE, "RO0090GroupByList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0090GroupByList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0090GroupByList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0090GroupByList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0090GroupByList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0090ReplenishmentSourceLabel(){
RO0090ReplenishmentSourceLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0090ReplenishmentSourceLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090ReplenishmentSourceLabel).click(RO0090ReplenishmentSourceLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0090ReplenishmentSourceLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0090ReplenishmentSourceLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0090ReplenishmentSourceLabel(){
return RO0090ReplenishmentSourceLabel.getText();
}

public void assertText_RO0090ReplenishmentSourceLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0090ReplenishmentSourceLabel.getText());
}

public boolean verifyText_RO0090ReplenishmentSourceLabel(String expectedValue){
if(RO0090ReplenishmentSourceLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0090ReplenishmentSourceLabel(String attributeName, String expectedValue){
if(RO0090ReplenishmentSourceLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0090ReplenishmentSourceLabel(){
if (getElement_RO0090ReplenishmentSourceLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0090ReplenishmentSourceLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0090ReplenishmentSourceLabel()==null) return null;
}
RO0090ReplenishmentSourceLabel.isDisplayed();
return RO0090ReplenishmentSourceLabel;
}

public WebElement verifyEnabled_RO0090ReplenishmentSourceLabel() throws Exception {
try{
RO0090ReplenishmentSourceLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0090ReplenishmentSourceLabel.isEnabled()) {
throw new Exception("RO0090ReplenishmentSourceLabel is not Enabled");
}
return RO0090ReplenishmentSourceLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090ReplenishmentSourceLabel(){
try{
return waitForObject(this.PAGE, "RO0090ReplenishmentSourceLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0090ReplenishmentSourceLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090ReplenishmentSourceLabel).perform();
RO0090ReplenishmentSourceLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0090ReplenishmentSourceList(String attributeName, String expectedValue){
if(RO0090ReplenishmentSourceList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0090ReplenishmentSourceList(){
if (getElement_RO0090ReplenishmentSourceList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0090ReplenishmentSourceList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0090ReplenishmentSourceList()==null) return null;
}
RO0090ReplenishmentSourceList.isDisplayed();
return RO0090ReplenishmentSourceList;
}

public WebElement verifyEnabled_RO0090ReplenishmentSourceList() throws Exception {
try{
RO0090ReplenishmentSourceList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0090ReplenishmentSourceList.isEnabled()) {
throw new Exception("RO0090ReplenishmentSourceList is not Enabled");
}
return RO0090ReplenishmentSourceList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090ReplenishmentSourceList(){
try{
return waitForObject(this.PAGE, "RO0090ReplenishmentSourceList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0090ReplenishmentSourceList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0090ReplenishmentSourceList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0090ReplenishmentSourceList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0090ReplenishmentSourceList.findElements(By.tagName("li"));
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
action = "INV_ReportFilterPg [RO0030ReportLabel]";
if (verifyPresent_RO0030ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030ReportOutputExcelRadioButton]";
if (verifyPresent_RO0030ReportOutputExcelRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030ReportOutputExcelDataOnlyRadioButton]";
if (verifyPresent_RO0030ReportOutputExcelDataOnlyRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030StartDateTextBox]";
if (verifyPresent_RO0030StartDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030EndDateTextBox]";
if (verifyPresent_RO0030EndDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030HPLabel]";
if (verifyPresent_RO0030HPLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030HPList]";
if (verifyPresent_RO0030HPList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030AvailableCICategoryList]";
if (verifyPresent_RO0030AvailableCICategoryList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030SelectedCICategoryList]";
if (verifyPresent_RO0030SelectedCICategoryList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030SelecteAllCICategoryButton]";
if (verifyPresent_RO0030SelecteAllCICategoryButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030AvailableProductAlternateIDList]";
if (verifyPresent_RO0030AvailableProductAlternateIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030SelectedProductAlternateIDList]";
if (verifyPresent_RO0030SelectedProductAlternateIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030SelecteAllProductAlternateIDButton]";
if (verifyPresent_RO0030SelecteAllProductAlternateIDButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040ReportLabel]";
if (verifyPresent_RO0040ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040ReportOutputPDFRadioButton]";
if (verifyPresent_RO0040ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040AvailableCIList]";
if (verifyPresent_RO0040AvailableCIList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040SelectedCIList]";
if (verifyPresent_RO0040SelectedCIList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040SelecteAllCIButton]";
if (verifyPresent_RO0040SelecteAllCIButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040DrillDownOrderDetailsLabel]";
if (verifyPresent_RO0040DrillDownOrderDetailsLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040DrillDownOrderDetailsList]";
if (verifyPresent_RO0040DrillDownOrderDetailsList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040HPLabel]";
if (verifyPresent_RO0040HPLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040HPList]";
if (verifyPresent_RO0040HPList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040ReplenishmentSourceLabel]";
if (verifyPresent_RO0040ReplenishmentSourceLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040ReplenishmentSourceList]";
if (verifyPresent_RO0040ReplenishmentSourceList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0050ReportLabel]";
if (verifyPresent_RO0050ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0050ReportOutputPDFRadioButton]";
if (verifyPresent_RO0050ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0050AvailableCIList]";
if (verifyPresent_RO0050AvailableCIList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0050SelectedCIList]";
if (verifyPresent_RO0050SelectedCIList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0050SelecteAllCIButton]";
if (verifyPresent_RO0050SelecteAllCIButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060ReportLabel]";
if (verifyPresent_RO0060ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060ReportOutputPDFRadioButton]";
if (verifyPresent_RO0060ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060AvailableSDLList]";
if (verifyPresent_RO0060AvailableSDLList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060SelectedSDLList]";
if (verifyPresent_RO0060SelectedSDLList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060SelecteAllSDLButton]";
if (verifyPresent_RO0060SelecteAllSDLButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060AvailableHPList]";
if (verifyPresent_RO0060AvailableHPList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060SelectedHPList]";
if (verifyPresent_RO0060SelectedHPList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060SelecteAllHPButton]";
if (verifyPresent_RO0060SelecteAllHPButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060RunByLabel]";
if (verifyPresent_RO0060RunByLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060RunByList]";
if (verifyPresent_RO0060RunByList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0070ReportLabel]";
if (verifyPresent_RO0070ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0070ReportOutputPDFRadioButton]";
if (verifyPresent_RO0070ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0070ReturnToHPLabel]";
if (verifyPresent_RO0070ReturnToHPLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0070ReturnToHPList]";
if (verifyPresent_RO0070ReturnToHPList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0070AvailableDeliveryZonesList]";
if (verifyPresent_RO0070AvailableDeliveryZonesList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0070SelectedDeliveryZonesList]";
if (verifyPresent_RO0070SelectedDeliveryZonesList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0070SelecteAllDeliveryZonesButton]";
if (verifyPresent_RO0070SelecteAllDeliveryZonesButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0090ReportLabel]";
if (verifyPresent_RO0090ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0090ReportOutputExcelRadioButton]";
if (verifyPresent_RO0090ReportOutputExcelRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0090ReportOutputExcelDataOnlyRadioButton]";
if (verifyPresent_RO0090ReportOutputExcelDataOnlyRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0090GroupByLabel]";
if (verifyPresent_RO0090GroupByLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0090GroupByList]";
if (verifyPresent_RO0090GroupByList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0090ReplenishmentSourceLabel]";
if (verifyPresent_RO0090ReplenishmentSourceLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0090ReplenishmentSourceList]";
if (verifyPresent_RO0090ReplenishmentSourceList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
