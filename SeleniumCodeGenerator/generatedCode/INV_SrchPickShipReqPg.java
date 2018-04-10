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
public class INV_SrchPickShipReqPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReqSearchCommonSectionReqSearchCommonSection:ajaxCollapsableSection']/table[1]/tbody/tr/th[contains(.,'Search Pick / Ship Requisitions')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//select[@ id='formPickShipSearch:ReqSearchCommonSectionReqSearchCommonSection:pickShipReqToHPLIstBox']")
private WebElement ShipToHPDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReqSearchCommonSectionReqSearchCommonSection:pickShipReqToHPSearchLink']")
private WebElement ShipToHPSearchLink;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReqSearchCommonSectionReqSearchCommonSection:pickShipReqFromHPLIst']")
private WebElement ShipFromHPDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReqSearchCommonSectionReqSearchCommonSection:newids8657']")
private WebElement ReqStatusDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReqSearchCommonSectionReqSearchCommonSection:newids8676']")
private WebElement ReqIDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReqSearchCommonSectionReqSearchCommonSection:overrideHPSecurityCheckbox']")
private WebElement OverrideHPSecurityCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:searchBtnId']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:cancelReqBtnId']")
private WebElement CancelReqButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:idsnew2669']")
private WebElement DeliveredButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:idsnew1669']")
private WebElement PickListButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:idsnew1664']")
private WebElement PrintPickListButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:idsnew1670']")
private WebElement PackShipButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:idsnew1671']")
private WebElement FastTrackPackButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:idsnew1677']")
private WebElement CreateManifestButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:idsnew1678']")
private WebElement ResetToPackedButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:idsnew1679']")
private WebElement ShipButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:idsnew1680']")
private WebElement ShipToTransitPointButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:somDeliveryMethod']")
private WebElement PreferredDeliveryMethosDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:btnUpdate']")
private WebElement UpdateButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:printReportId']")
private WebElement PackingReportsDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:printReportButtonId']")
private WebElement PrintPackingReportButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:resultsTable:0:multiSelectSearchResult']")
private WebElement SearchResultRow1CheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:resultsTable:0:requisitionIDOutputLink']")
private WebElement SearchResultRow1Link;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:printShippingLabelId']")
private WebElement ShippingLabelsDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:printShippingLabelInputId']")
private WebElement NoOfLabelsDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:printShippingLabelButtonId']")
private WebElement PrintShippingLabelsButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:idsnew1682']")
private WebElement ManifestReportsDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RequisitionSearchResultsSectionPickShipReqResultsSection:idsnew1683']")
private WebElement PrintManifestReportButton;

@FindBy(how=How.XPATH, using=".//tr[@class='infoMessage']/td")
private WebElement infoMessageLabel;

public void click_PageTitleLabel(){
PageTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).click(PageTitleLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PageTitleLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PageTitleLabel(){
return PageTitleLabel.getText();
}

public void assertText_PageTitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, PageTitleLabel.getText());
}

public boolean verifyText_PageTitleLabel(String expectedValue){
if(PageTitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PageTitleLabel(String attributeName, String expectedValue){
if(PageTitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PageTitleLabel(){
try{
PageTitleLabel.isDisplayed();
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PageTitleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).perform();
PageTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShipToHPDropDown(String attributeName, String expectedValue){
if(ShipToHPDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToHPDropDown(){
try{
ShipToHPDropDown.isDisplayed();
return ShipToHPDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ShipToHPDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ShipToHPDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ShipToHPDropDown(String inputdata){
new Select (ShipToHPDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ShipToHPDropDown(){
return new Select (ShipToHPDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ShipToHPDropDown(){
return new Select (ShipToHPDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_ShipToHPSearchLink(){
ShipToHPSearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPSearchLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPSearchLink).click(ShipToHPSearchLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPSearchLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipToHPSearchLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ShipToHPSearchLink(){
return ShipToHPSearchLink.getText();
}

public void assertText_ShipToHPSearchLink(String expectedValue){
Assert.assertEquals(expectedValue, ShipToHPSearchLink.getText());
}

public boolean verifyText_ShipToHPSearchLink(String expectedValue){
if(ShipToHPSearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipToHPSearchLink(String attributeName, String expectedValue){
if(ShipToHPSearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToHPSearchLink(){
try{
ShipToHPSearchLink.isDisplayed();
return ShipToHPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipToHPSearchLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPSearchLink).perform();
ShipToHPSearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShipFromHPDropDown(String attributeName, String expectedValue){
if(ShipFromHPDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipFromHPDropDown(){
try{
ShipFromHPDropDown.isDisplayed();
return ShipFromHPDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ShipFromHPDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ShipFromHPDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ShipFromHPDropDown(String inputdata){
new Select (ShipFromHPDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ShipFromHPDropDown(){
return new Select (ShipFromHPDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ShipFromHPDropDown(){
return new Select (ShipFromHPDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_ReqStatusDropDown(String attributeName, String expectedValue){
if(ReqStatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqStatusDropDown(){
try{
ReqStatusDropDown.isDisplayed();
return ReqStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReqStatusDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ReqStatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ReqStatusDropDown(String inputdata){
new Select (ReqStatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ReqStatusDropDown(){
return new Select (ReqStatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ReqStatusDropDown(){
return new Select (ReqStatusDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_ReqIDTextBox(String expectedValue, long millis) throws Exception {
ReqIDTextBox.clear();
if(expectedValue.trim().length()>0){
ReqIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReqIDTextBox(){
ReqIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqIDTextBox(){
ReqIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ReqIDTextBox(){
return ReqIDTextBox.getAttribute("value");
}

public void assertText_ReqIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReqIDTextBox.getText());
}

public boolean verifyText_ReqIDTextBox(String expectedValue){
if(ReqIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReqIDTextBox(String attributeName, String expectedValue){
if(ReqIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqIDTextBox(){
try{
ReqIDTextBox.isDisplayed();
return ReqIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqIDTextBox).perform();
ReqIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_OverrideHPSecurityCheckBox(String attributeName, String expectedValue){
if(OverrideHPSecurityCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OverrideHPSecurityCheckBox(){
try{
OverrideHPSecurityCheckBox.isDisplayed();
return OverrideHPSecurityCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OverrideHPSecurityCheckBox(){
if(!OverrideHPSecurityCheckBox.isSelected()){
OverrideHPSecurityCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_OverrideHPSecurityCheckBox(){
if(OverrideHPSecurityCheckBox.isSelected()){
OverrideHPSecurityCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_OverrideHPSecurityCheckBox(){
return OverrideHPSecurityCheckBox.isSelected();
}

public void click_SearchButton(){
SearchButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchButton).click(SearchButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchButton(String attributeName, String expectedValue){
if(SearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchButton(){
try{
SearchButton.isDisplayed();
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelReqButton(){
CancelReqButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelReqButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CancelReqButton).click(CancelReqButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelReqButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelReqButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelReqButton(String attributeName, String expectedValue){
if(CancelReqButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelReqButton(){
try{
CancelReqButton.isDisplayed();
return CancelReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeliveredButton(){
DeliveredButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeliveredButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DeliveredButton).click(DeliveredButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeliveredButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeliveredButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeliveredButton(String attributeName, String expectedValue){
if(DeliveredButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeliveredButton(){
try{
DeliveredButton.isDisplayed();
return DeliveredButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PickListButton(){
PickListButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PickListButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PickListButton).click(PickListButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PickListButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PickListButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PickListButton(String attributeName, String expectedValue){
if(PickListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickListButton(){
try{
PickListButton.isDisplayed();
return PickListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PrintPickListButton(){
PrintPickListButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintPickListButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PrintPickListButton).click(PrintPickListButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintPickListButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintPickListButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintPickListButton(String attributeName, String expectedValue){
if(PrintPickListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintPickListButton(){
try{
PrintPickListButton.isDisplayed();
return PrintPickListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PackShipButton(){
PackShipButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PackShipButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PackShipButton).click(PackShipButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PackShipButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PackShipButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PackShipButton(String attributeName, String expectedValue){
if(PackShipButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PackShipButton(){
try{
PackShipButton.isDisplayed();
return PackShipButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FastTrackPackButton(){
FastTrackPackButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FastTrackPackButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FastTrackPackButton).click(FastTrackPackButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FastTrackPackButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FastTrackPackButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FastTrackPackButton(String attributeName, String expectedValue){
if(FastTrackPackButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FastTrackPackButton(){
try{
FastTrackPackButton.isDisplayed();
return FastTrackPackButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateManifestButton(){
CreateManifestButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateManifestButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateManifestButton).click(CreateManifestButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateManifestButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateManifestButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateManifestButton(String attributeName, String expectedValue){
if(CreateManifestButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateManifestButton(){
try{
CreateManifestButton.isDisplayed();
return CreateManifestButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ResetToPackedButton(){
ResetToPackedButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResetToPackedButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ResetToPackedButton).click(ResetToPackedButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResetToPackedButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetToPackedButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetToPackedButton(String attributeName, String expectedValue){
if(ResetToPackedButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetToPackedButton(){
try{
ResetToPackedButton.isDisplayed();
return ResetToPackedButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ShipButton(){
ShipButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipButton).click(ShipButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShipButton(String attributeName, String expectedValue){
if(ShipButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipButton(){
try{
ShipButton.isDisplayed();
return ShipButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ShipToTransitPointButton(){
ShipToTransitPointButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipToTransitPointButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToTransitPointButton).click(ShipToTransitPointButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipToTransitPointButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipToTransitPointButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShipToTransitPointButton(String attributeName, String expectedValue){
if(ShipToTransitPointButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToTransitPointButton(){
try{
ShipToTransitPointButton.isDisplayed();
return ShipToTransitPointButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_PreferredDeliveryMethosDropDown(String attributeName, String expectedValue){
if(PreferredDeliveryMethosDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreferredDeliveryMethosDropDown(){
try{
PreferredDeliveryMethosDropDown.isDisplayed();
return PreferredDeliveryMethosDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PreferredDeliveryMethosDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (PreferredDeliveryMethosDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_PreferredDeliveryMethosDropDown(String inputdata){
new Select (PreferredDeliveryMethosDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PreferredDeliveryMethosDropDown(){
return new Select (PreferredDeliveryMethosDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PreferredDeliveryMethosDropDown(){
return new Select (PreferredDeliveryMethosDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_UpdateButton(){
UpdateButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateButton).click(UpdateButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateButton(String attributeName, String expectedValue){
if(UpdateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateButton(){
try{
UpdateButton.isDisplayed();
return UpdateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_PackingReportsDropDown(String attributeName, String expectedValue){
if(PackingReportsDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PackingReportsDropDown(){
try{
PackingReportsDropDown.isDisplayed();
return PackingReportsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PackingReportsDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (PackingReportsDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_PackingReportsDropDown(String inputdata){
new Select (PackingReportsDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PackingReportsDropDown(){
return new Select (PackingReportsDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PackingReportsDropDown(){
return new Select (PackingReportsDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_PrintPackingReportButton(){
PrintPackingReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintPackingReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PrintPackingReportButton).click(PrintPackingReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintPackingReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintPackingReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintPackingReportButton(String attributeName, String expectedValue){
if(PrintPackingReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintPackingReportButton(){
try{
PrintPackingReportButton.isDisplayed();
return PrintPackingReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SearchResultRow1CheckBox(String attributeName, String expectedValue){
if(SearchResultRow1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultRow1CheckBox(){
try{
SearchResultRow1CheckBox.isDisplayed();
return SearchResultRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SearchResultRow1CheckBox(){
if(!SearchResultRow1CheckBox.isSelected()){
SearchResultRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SearchResultRow1CheckBox(){
if(SearchResultRow1CheckBox.isSelected()){
SearchResultRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SearchResultRow1CheckBox(){
return SearchResultRow1CheckBox.isSelected();
}

public void click_SearchResultRow1Link(){
SearchResultRow1Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultRow1Link_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchResultRow1Link).click(SearchResultRow1Link).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultRow1Link_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchResultRow1Link);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SearchResultRow1Link(){
return SearchResultRow1Link.getText();
}

public void assertText_SearchResultRow1Link(String expectedValue){
Assert.assertEquals(expectedValue, SearchResultRow1Link.getText());
}

public boolean verifyText_SearchResultRow1Link(String expectedValue){
if(SearchResultRow1Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchResultRow1Link(String attributeName, String expectedValue){
if(SearchResultRow1Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultRow1Link(){
try{
SearchResultRow1Link.isDisplayed();
return SearchResultRow1Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchResultRow1Link(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchResultRow1Link).perform();
SearchResultRow1Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShippingLabelsDropDown(String attributeName, String expectedValue){
if(ShippingLabelsDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippingLabelsDropDown(){
try{
ShippingLabelsDropDown.isDisplayed();
return ShippingLabelsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ShippingLabelsDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ShippingLabelsDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ShippingLabelsDropDown(String inputdata){
new Select (ShippingLabelsDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ShippingLabelsDropDown(){
return new Select (ShippingLabelsDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ShippingLabelsDropDown(){
return new Select (ShippingLabelsDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_NoOfLabelsDropDown(String attributeName, String expectedValue){
if(NoOfLabelsDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NoOfLabelsDropDown(){
try{
NoOfLabelsDropDown.isDisplayed();
return NoOfLabelsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_NoOfLabelsDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (NoOfLabelsDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_NoOfLabelsDropDown(String inputdata){
new Select (NoOfLabelsDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_NoOfLabelsDropDown(){
return new Select (NoOfLabelsDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_NoOfLabelsDropDown(){
return new Select (NoOfLabelsDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_PrintShippingLabelsButton(){
PrintShippingLabelsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintShippingLabelsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PrintShippingLabelsButton).click(PrintShippingLabelsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintShippingLabelsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintShippingLabelsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintShippingLabelsButton(String attributeName, String expectedValue){
if(PrintShippingLabelsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintShippingLabelsButton(){
try{
PrintShippingLabelsButton.isDisplayed();
return PrintShippingLabelsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_ManifestReportsDropDown(String attributeName, String expectedValue){
if(ManifestReportsDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManifestReportsDropDown(){
try{
ManifestReportsDropDown.isDisplayed();
return ManifestReportsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ManifestReportsDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ManifestReportsDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ManifestReportsDropDown(String inputdata){
new Select (ManifestReportsDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ManifestReportsDropDown(){
return new Select (ManifestReportsDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ManifestReportsDropDown(){
return new Select (ManifestReportsDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_PrintManifestReportButton(){
PrintManifestReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintManifestReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PrintManifestReportButton).click(PrintManifestReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintManifestReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintManifestReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintManifestReportButton(String attributeName, String expectedValue){
if(PrintManifestReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintManifestReportButton(){
try{
PrintManifestReportButton.isDisplayed();
return PrintManifestReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_infoMessageLabel(){
infoMessageLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_infoMessageLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(infoMessageLabel).click(infoMessageLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_infoMessageLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", infoMessageLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_infoMessageLabel(){
return infoMessageLabel.getText();
}

public void assertText_infoMessageLabel(String expectedValue){
Assert.assertEquals(expectedValue, infoMessageLabel.getText());
}

public boolean verifyText_infoMessageLabel(String expectedValue){
if(infoMessageLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_infoMessageLabel(String attributeName, String expectedValue){
if(infoMessageLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_infoMessageLabel(){
try{
infoMessageLabel.isDisplayed();
return infoMessageLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_infoMessageLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(infoMessageLabel).perform();
infoMessageLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
