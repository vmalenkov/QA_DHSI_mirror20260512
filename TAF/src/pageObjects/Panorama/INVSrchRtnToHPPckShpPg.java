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
public class INVSrchRtnToHPPckShpPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RetSearchCommonSectionReturnSearchCommonSection:ajaxCollapsableSection']/table[1]/tbody/tr/th[contains(.,'Search Pick / Ship Returns')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RetSearchCommonSectionReturnSearchCommonSection:pickShipReqFromHPLIst']")
private WebElement ShipFromHPDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RetSearchCommonSectionReturnSearchCommonSection:pickShipRetToHPSearchLink']")
private WebElement ShipToHPSearchLink;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RetSearchCommonSectionReturnSearchCommonSection:pickShipRetToHPLIstBox']")
private WebElement ShipToHPWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RetSearchCommonSectionReturnSearchCommonSection:newids33']")
private WebElement RetStatusDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RetSearchCommonSectionReturnSearchCommonSection:newids22']")
private WebElement RetTypeDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RetSearchCommonSectionReturnSearchCommonSection:newids8']")
private WebElement RetIDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:RetSearchCommonSectionReturnSearchCommonSection:overrideHPSecurityCheckbox']")
private WebElement OverrideHPSecurityCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:searchBtnId']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReturnSearchResultsSectionPickShipReturnResultsSection:idsnew2669']")
private WebElement DeliveredButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReturnSearchResultsSectionPickShipReturnResultsSection:idsnew1669']")
private WebElement PickListButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReturnSearchResultsSectionPickShipReturnResultsSection:idsnew1664']")
private WebElement PrintPickListButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReturnSearchResultsSectionPickShipReturnResultsSection:idsnew1670']")
private WebElement PackShipButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReturnSearchResultsSectionPickShipReturnResultsSection:idsnew1671']")
private WebElement FastTrackPackButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReturnSearchResultsSectionPickShipReturnResultsSection:idsnew1677']")
private WebElement CreateManifestButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReturnSearchResultsSectionPickShipReturnResultsSection:idsnew1678']")
private WebElement ResetToPackedButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReturnSearchResultsSectionPickShipReturnResultsSection:idsnew1679']")
private WebElement ShipButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReturnSearchResultsSectionPickShipReturnResultsSection:idsnew1680']")
private WebElement ShipToTransitPointButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReturnSearchResultsSectionPickShipReturnResultsSection:resultsTable:0:selection']")
private WebElement SearchResultRow1CheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReturnSearchResultsSectionPickShipReturnResultsSection:printReportId']")
private WebElement PackingReportsDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReturnSearchResultsSectionPickShipReturnResultsSection:printReportButtonId']")
private WebElement PackingReportsButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReturnSearchResultsSectionPickShipReturnResultsSection:printShippingLabelId']")
private WebElement ShippingLabelsDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReturnSearchResultsSectionPickShipReturnResultsSection:printShippingLabelInputId']")
private WebElement ShippingLabelsTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReturnSearchResultsSectionPickShipReturnResultsSection:printShippingLabelButtonId']")
private WebElement ShippingLabelsButton;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReturnSearchResultsSectionPickShipReturnResultsSection:idsnew1682']")
private WebElement ManifestReportsDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='formPickShipSearch:ReturnSearchResultsSectionPickShipReturnResultsSection:idsnew1683']")
private WebElement ManifestReportsButton;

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

public WebElement verifyPresent_PageTitleLabel() throws Exception {
try{
PageTitleLabel.isDisplayed();
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_PageTitleLabel() throws Exception {
try{
PageTitleLabel.isDisplayed();
if(!PageTitleLabel.isEnabled()) {
throw new Exception("PageTitleLabel is not Enabled");
}
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PageTitleLabel(){
try{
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

public boolean verifyAttribute_ShipFromHPDropDown(String attributeName, String expectedValue){
if(ShipFromHPDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipFromHPDropDown() throws Exception {
try{
ShipFromHPDropDown.isDisplayed();
return ShipFromHPDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ShipFromHPDropDown() throws Exception {
try{
ShipFromHPDropDown.isDisplayed();
if(!ShipFromHPDropDown.isEnabled()) {
throw new Exception("ShipFromHPDropDown is not Enabled");
}
return ShipFromHPDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipFromHPDropDown(){
try{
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

public WebElement verifyPresent_ShipToHPSearchLink() throws Exception {
try{
ShipToHPSearchLink.isDisplayed();
return ShipToHPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ShipToHPSearchLink() throws Exception {
try{
ShipToHPSearchLink.isDisplayed();
if(!ShipToHPSearchLink.isEnabled()) {
throw new Exception("ShipToHPSearchLink is not Enabled");
}
return ShipToHPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToHPSearchLink(){
try{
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

public void click_ShipToHPWebElement(){
ShipToHPWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ShipToHPWebElement(){
return ShipToHPWebElement.getText();
}

public void assertText_ShipToHPWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ShipToHPWebElement.getText());
}

public boolean verifyText_ShipToHPWebElement(String expectedValue){
if(ShipToHPWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipToHPWebElement(String attributeName, String expectedValue){
if(ShipToHPWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToHPWebElement() throws Exception {
try{
ShipToHPWebElement.isDisplayed();
return ShipToHPWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ShipToHPWebElement() throws Exception {
try{
ShipToHPWebElement.isDisplayed();
if(!ShipToHPWebElement.isEnabled()) {
throw new Exception("ShipToHPWebElement is not Enabled");
}
return ShipToHPWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToHPWebElement(){
try{
return ShipToHPWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RetStatusDropDown(String attributeName, String expectedValue){
if(RetStatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RetStatusDropDown() throws Exception {
try{
RetStatusDropDown.isDisplayed();
return RetStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_RetStatusDropDown() throws Exception {
try{
RetStatusDropDown.isDisplayed();
if(!RetStatusDropDown.isEnabled()) {
throw new Exception("RetStatusDropDown is not Enabled");
}
return RetStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RetStatusDropDown(){
try{
return RetStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RetStatusDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (RetStatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_RetStatusDropDown(String inputdata){
new Select (RetStatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_RetStatusDropDown(){
return new Select (RetStatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_RetStatusDropDown(){
return new Select (RetStatusDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_RetTypeDropDown(String attributeName, String expectedValue){
if(RetTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RetTypeDropDown() throws Exception {
try{
RetTypeDropDown.isDisplayed();
return RetTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_RetTypeDropDown() throws Exception {
try{
RetTypeDropDown.isDisplayed();
if(!RetTypeDropDown.isEnabled()) {
throw new Exception("RetTypeDropDown is not Enabled");
}
return RetTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RetTypeDropDown(){
try{
return RetTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RetTypeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (RetTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_RetTypeDropDown(String inputdata){
new Select (RetTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_RetTypeDropDown(){
return new Select (RetTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_RetTypeDropDown(){
return new Select (RetTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_RetIDTextBox(String expectedValue, long millis) throws Exception {
RetIDTextBox.clear();
if(expectedValue.trim().length()>0){
RetIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RetIDTextBox(){
RetIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RetIDTextBox(){
RetIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RetIDTextBox(){
return RetIDTextBox.getAttribute("value");
}

public void assertText_RetIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RetIDTextBox.getText());
}

public boolean verifyText_RetIDTextBox(String expectedValue){
if(RetIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RetIDTextBox(String attributeName, String expectedValue){
if(RetIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RetIDTextBox() throws Exception {
try{
RetIDTextBox.isDisplayed();
return RetIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_RetIDTextBox() throws Exception {
try{
RetIDTextBox.isDisplayed();
if(!RetIDTextBox.isEnabled()) {
throw new Exception("RetIDTextBox is not Enabled");
}
return RetIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RetIDTextBox(){
try{
return RetIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RetIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RetIDTextBox).perform();
RetIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_OverrideHPSecurityCheckBox(String attributeName, String expectedValue){
if(OverrideHPSecurityCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OverrideHPSecurityCheckBox() throws Exception {
try{
OverrideHPSecurityCheckBox.isDisplayed();
return OverrideHPSecurityCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_OverrideHPSecurityCheckBox() throws Exception {
try{
OverrideHPSecurityCheckBox.isDisplayed();
if(!OverrideHPSecurityCheckBox.isEnabled()) {
throw new Exception("OverrideHPSecurityCheckBox is not Enabled");
}
return OverrideHPSecurityCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OverrideHPSecurityCheckBox(){
try{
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

public WebElement verifyPresent_SearchButton() throws Exception {
try{
SearchButton.isDisplayed();
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_SearchButton() throws Exception {
try{
SearchButton.isDisplayed();
if(!SearchButton.isEnabled()) {
throw new Exception("SearchButton is not Enabled");
}
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchButton(){
try{
return SearchButton;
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

public WebElement verifyPresent_DeliveredButton() throws Exception {
try{
DeliveredButton.isDisplayed();
return DeliveredButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_DeliveredButton() throws Exception {
try{
DeliveredButton.isDisplayed();
if(!DeliveredButton.isEnabled()) {
throw new Exception("DeliveredButton is not Enabled");
}
return DeliveredButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeliveredButton(){
try{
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

public WebElement verifyPresent_PickListButton() throws Exception {
try{
PickListButton.isDisplayed();
return PickListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_PickListButton() throws Exception {
try{
PickListButton.isDisplayed();
if(!PickListButton.isEnabled()) {
throw new Exception("PickListButton is not Enabled");
}
return PickListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PickListButton(){
try{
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

public WebElement verifyPresent_PrintPickListButton() throws Exception {
try{
PrintPickListButton.isDisplayed();
return PrintPickListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_PrintPickListButton() throws Exception {
try{
PrintPickListButton.isDisplayed();
if(!PrintPickListButton.isEnabled()) {
throw new Exception("PrintPickListButton is not Enabled");
}
return PrintPickListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintPickListButton(){
try{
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

public WebElement verifyPresent_PackShipButton() throws Exception {
try{
PackShipButton.isDisplayed();
return PackShipButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_PackShipButton() throws Exception {
try{
PackShipButton.isDisplayed();
if(!PackShipButton.isEnabled()) {
throw new Exception("PackShipButton is not Enabled");
}
return PackShipButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PackShipButton(){
try{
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

public WebElement verifyPresent_FastTrackPackButton() throws Exception {
try{
FastTrackPackButton.isDisplayed();
return FastTrackPackButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_FastTrackPackButton() throws Exception {
try{
FastTrackPackButton.isDisplayed();
if(!FastTrackPackButton.isEnabled()) {
throw new Exception("FastTrackPackButton is not Enabled");
}
return FastTrackPackButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FastTrackPackButton(){
try{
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

public WebElement verifyPresent_CreateManifestButton() throws Exception {
try{
CreateManifestButton.isDisplayed();
return CreateManifestButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_CreateManifestButton() throws Exception {
try{
CreateManifestButton.isDisplayed();
if(!CreateManifestButton.isEnabled()) {
throw new Exception("CreateManifestButton is not Enabled");
}
return CreateManifestButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateManifestButton(){
try{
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

public WebElement verifyPresent_ResetToPackedButton() throws Exception {
try{
ResetToPackedButton.isDisplayed();
return ResetToPackedButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ResetToPackedButton() throws Exception {
try{
ResetToPackedButton.isDisplayed();
if(!ResetToPackedButton.isEnabled()) {
throw new Exception("ResetToPackedButton is not Enabled");
}
return ResetToPackedButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetToPackedButton(){
try{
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

public WebElement verifyPresent_ShipButton() throws Exception {
try{
ShipButton.isDisplayed();
return ShipButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ShipButton() throws Exception {
try{
ShipButton.isDisplayed();
if(!ShipButton.isEnabled()) {
throw new Exception("ShipButton is not Enabled");
}
return ShipButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipButton(){
try{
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

public WebElement verifyPresent_ShipToTransitPointButton() throws Exception {
try{
ShipToTransitPointButton.isDisplayed();
return ShipToTransitPointButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ShipToTransitPointButton() throws Exception {
try{
ShipToTransitPointButton.isDisplayed();
if(!ShipToTransitPointButton.isEnabled()) {
throw new Exception("ShipToTransitPointButton is not Enabled");
}
return ShipToTransitPointButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToTransitPointButton(){
try{
return ShipToTransitPointButton;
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

public WebElement verifyPresent_SearchResultRow1CheckBox() throws Exception {
try{
SearchResultRow1CheckBox.isDisplayed();
return SearchResultRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_SearchResultRow1CheckBox() throws Exception {
try{
SearchResultRow1CheckBox.isDisplayed();
if(!SearchResultRow1CheckBox.isEnabled()) {
throw new Exception("SearchResultRow1CheckBox is not Enabled");
}
return SearchResultRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultRow1CheckBox(){
try{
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

public boolean verifyAttribute_PackingReportsDropDown(String attributeName, String expectedValue){
if(PackingReportsDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PackingReportsDropDown() throws Exception {
try{
PackingReportsDropDown.isDisplayed();
return PackingReportsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_PackingReportsDropDown() throws Exception {
try{
PackingReportsDropDown.isDisplayed();
if(!PackingReportsDropDown.isEnabled()) {
throw new Exception("PackingReportsDropDown is not Enabled");
}
return PackingReportsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PackingReportsDropDown(){
try{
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

public void click_PackingReportsButton(){
PackingReportsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PackingReportsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PackingReportsButton).click(PackingReportsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PackingReportsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PackingReportsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PackingReportsButton(String attributeName, String expectedValue){
if(PackingReportsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PackingReportsButton() throws Exception {
try{
PackingReportsButton.isDisplayed();
return PackingReportsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_PackingReportsButton() throws Exception {
try{
PackingReportsButton.isDisplayed();
if(!PackingReportsButton.isEnabled()) {
throw new Exception("PackingReportsButton is not Enabled");
}
return PackingReportsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PackingReportsButton(){
try{
return PackingReportsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_ShippingLabelsDropDown(String attributeName, String expectedValue){
if(ShippingLabelsDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippingLabelsDropDown() throws Exception {
try{
ShippingLabelsDropDown.isDisplayed();
return ShippingLabelsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ShippingLabelsDropDown() throws Exception {
try{
ShippingLabelsDropDown.isDisplayed();
if(!ShippingLabelsDropDown.isEnabled()) {
throw new Exception("ShippingLabelsDropDown is not Enabled");
}
return ShippingLabelsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShippingLabelsDropDown(){
try{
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

public void fill_ShippingLabelsTextBox(String expectedValue, long millis) throws Exception {
ShippingLabelsTextBox.clear();
if(expectedValue.trim().length()>0){
ShippingLabelsTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ShippingLabelsTextBox(){
ShippingLabelsTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShippingLabelsTextBox(){
ShippingLabelsTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ShippingLabelsTextBox(){
return ShippingLabelsTextBox.getAttribute("value");
}

public void assertText_ShippingLabelsTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ShippingLabelsTextBox.getText());
}

public boolean verifyText_ShippingLabelsTextBox(String expectedValue){
if(ShippingLabelsTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShippingLabelsTextBox(String attributeName, String expectedValue){
if(ShippingLabelsTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippingLabelsTextBox() throws Exception {
try{
ShippingLabelsTextBox.isDisplayed();
return ShippingLabelsTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ShippingLabelsTextBox() throws Exception {
try{
ShippingLabelsTextBox.isDisplayed();
if(!ShippingLabelsTextBox.isEnabled()) {
throw new Exception("ShippingLabelsTextBox is not Enabled");
}
return ShippingLabelsTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShippingLabelsTextBox(){
try{
return ShippingLabelsTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShippingLabelsTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShippingLabelsTextBox).perform();
ShippingLabelsTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShippingLabelsButton(){
ShippingLabelsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShippingLabelsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShippingLabelsButton).click(ShippingLabelsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShippingLabelsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShippingLabelsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShippingLabelsButton(String attributeName, String expectedValue){
if(ShippingLabelsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippingLabelsButton() throws Exception {
try{
ShippingLabelsButton.isDisplayed();
return ShippingLabelsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ShippingLabelsButton() throws Exception {
try{
ShippingLabelsButton.isDisplayed();
if(!ShippingLabelsButton.isEnabled()) {
throw new Exception("ShippingLabelsButton is not Enabled");
}
return ShippingLabelsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShippingLabelsButton(){
try{
return ShippingLabelsButton;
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

public WebElement verifyPresent_ManifestReportsDropDown() throws Exception {
try{
ManifestReportsDropDown.isDisplayed();
return ManifestReportsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ManifestReportsDropDown() throws Exception {
try{
ManifestReportsDropDown.isDisplayed();
if(!ManifestReportsDropDown.isEnabled()) {
throw new Exception("ManifestReportsDropDown is not Enabled");
}
return ManifestReportsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManifestReportsDropDown(){
try{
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

public void click_ManifestReportsButton(){
ManifestReportsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ManifestReportsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ManifestReportsButton).click(ManifestReportsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ManifestReportsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ManifestReportsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ManifestReportsButton(String attributeName, String expectedValue){
if(ManifestReportsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManifestReportsButton() throws Exception {
try{
ManifestReportsButton.isDisplayed();
return ManifestReportsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ManifestReportsButton() throws Exception {
try{
ManifestReportsButton.isDisplayed();
if(!ManifestReportsButton.isEnabled()) {
throw new Exception("ManifestReportsButton is not Enabled");
}
return ManifestReportsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManifestReportsButton(){
try{
return ManifestReportsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
