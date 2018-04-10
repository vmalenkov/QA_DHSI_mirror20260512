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
public class INV_ReceiveShipmentPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form']/table[1]/tbody/tr/th[contains(.,'Receive Shipment')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsanew127']")
private WebElement ShipToHPLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsanew117']")
private WebElement RequisitionTypeLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsanew144']")
private WebElement PickupDateDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsanew171']")
private WebElement ReqStatusLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsanew116']")
private WebElement ReqIDLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsanew146']")
private WebElement DeliveryMethodDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:CCrequiredcheckBox']")
private WebElement ColdChainQuarCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPLList']")
private WebElement HPLDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:receiveRequisitionContainerDataTable:0:idsanew248']")
private WebElement Container1CheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:receiveRequisitionContainerDataTable:0:idsanew244']")
private WebElement ExpandContainer1Button;

@FindBy(how=How.XPATH, using=".//*[@id='form:receiveItemTableId:0:idsanew344']")
private WebElement ReceiveQTY1TextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:receiveItemTableId:0:idsanew337']")
private WebElement HPL1DropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsanew380']")
private WebElement SaveAsDraftButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsanew376']")
private WebElement ReceiveCompleteButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsanew377']")
private WebElement CancelButton;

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

public void click_ShipToHPLabel(){
ShipToHPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPLabel).click(ShipToHPLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipToHPLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ShipToHPLabel(){
return ShipToHPLabel.getText();
}

public void assertText_ShipToHPLabel(String expectedValue){
Assert.assertEquals(expectedValue, ShipToHPLabel.getText());
}

public boolean verifyText_ShipToHPLabel(String expectedValue){
if(ShipToHPLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipToHPLabel(String attributeName, String expectedValue){
if(ShipToHPLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToHPLabel(){
try{
ShipToHPLabel.isDisplayed();
return ShipToHPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipToHPLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPLabel).perform();
ShipToHPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionTypeLabel(){
RequisitionTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionTypeLabel).click(RequisitionTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RequisitionTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RequisitionTypeLabel(){
return RequisitionTypeLabel.getText();
}

public void assertText_RequisitionTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RequisitionTypeLabel.getText());
}

public boolean verifyText_RequisitionTypeLabel(String expectedValue){
if(RequisitionTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequisitionTypeLabel(String attributeName, String expectedValue){
if(RequisitionTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequisitionTypeLabel(){
try{
RequisitionTypeLabel.isDisplayed();
return RequisitionTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequisitionTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionTypeLabel).perform();
RequisitionTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PickupDateDropDown(String attributeName, String expectedValue){
if(PickupDateDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickupDateDropDown(){
try{
PickupDateDropDown.isDisplayed();
return PickupDateDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PickupDateDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (PickupDateDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_PickupDateDropDown(String inputdata){
new Select (PickupDateDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PickupDateDropDown(){
return new Select (PickupDateDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PickupDateDropDown(){
return new Select (PickupDateDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_ReqStatusLabel(){
ReqStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqStatusLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqStatusLabel).click(ReqStatusLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqStatusLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReqStatusLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ReqStatusLabel(){
return ReqStatusLabel.getText();
}

public void assertText_ReqStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReqStatusLabel.getText());
}

public boolean verifyText_ReqStatusLabel(String expectedValue){
if(ReqStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReqStatusLabel(String attributeName, String expectedValue){
if(ReqStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqStatusLabel(){
try{
ReqStatusLabel.isDisplayed();
return ReqStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqStatusLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqStatusLabel).perform();
ReqStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqIDLabel(){
ReqIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqIDLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqIDLabel).click(ReqIDLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqIDLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReqIDLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ReqIDLabel(){
return ReqIDLabel.getText();
}

public void assertText_ReqIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReqIDLabel.getText());
}

public boolean verifyText_ReqIDLabel(String expectedValue){
if(ReqIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReqIDLabel(String attributeName, String expectedValue){
if(ReqIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqIDLabel(){
try{
ReqIDLabel.isDisplayed();
return ReqIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqIDLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqIDLabel).perform();
ReqIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeliveryMethodDropDown(String attributeName, String expectedValue){
if(DeliveryMethodDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeliveryMethodDropDown(){
try{
DeliveryMethodDropDown.isDisplayed();
return DeliveryMethodDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DeliveryMethodDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (DeliveryMethodDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_DeliveryMethodDropDown(String inputdata){
new Select (DeliveryMethodDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_DeliveryMethodDropDown(){
return new Select (DeliveryMethodDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_DeliveryMethodDropDown(){
return new Select (DeliveryMethodDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_ColdChainQuarCheckBox(String attributeName, String expectedValue){
if(ColdChainQuarCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ColdChainQuarCheckBox(){
try{
ColdChainQuarCheckBox.isDisplayed();
return ColdChainQuarCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ColdChainQuarCheckBox(){
if(!ColdChainQuarCheckBox.isSelected()){
ColdChainQuarCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_ColdChainQuarCheckBox(){
if(ColdChainQuarCheckBox.isSelected()){
ColdChainQuarCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ColdChainQuarCheckBox(){
return ColdChainQuarCheckBox.isSelected();
}

public boolean verifyAttribute_HPLDropDown(String attributeName, String expectedValue){
if(HPLDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPLDropDown(){
try{
HPLDropDown.isDisplayed();
return HPLDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPLDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (HPLDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_HPLDropDown(String inputdata){
new Select (HPLDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_HPLDropDown(){
return new Select (HPLDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_HPLDropDown(){
return new Select (HPLDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_Container1CheckBox(String attributeName, String expectedValue){
if(Container1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Container1CheckBox(){
try{
Container1CheckBox.isDisplayed();
return Container1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_Container1CheckBox(){
if(!Container1CheckBox.isSelected()){
Container1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_Container1CheckBox(){
if(Container1CheckBox.isSelected()){
Container1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_Container1CheckBox(){
return Container1CheckBox.isSelected();
}

public void click_ExpandContainer1Button(){
ExpandContainer1Button.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ExpandContainer1Button_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ExpandContainer1Button).click(ExpandContainer1Button).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ExpandContainer1Button_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ExpandContainer1Button);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ExpandContainer1Button(String attributeName, String expectedValue){
if(ExpandContainer1Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExpandContainer1Button(){
try{
ExpandContainer1Button.isDisplayed();
return ExpandContainer1Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_ReceiveQTY1TextBox(String expectedValue, long millis) throws Exception {
ReceiveQTY1TextBox.clear();
if(expectedValue.trim().length()>0){
ReceiveQTY1TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReceiveQTY1TextBox(){
ReceiveQTY1TextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReceiveQTY1TextBox(){
ReceiveQTY1TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ReceiveQTY1TextBox(){
return ReceiveQTY1TextBox.getAttribute("value");
}

public void assertText_ReceiveQTY1TextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReceiveQTY1TextBox.getText());
}

public boolean verifyText_ReceiveQTY1TextBox(String expectedValue){
if(ReceiveQTY1TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReceiveQTY1TextBox(String attributeName, String expectedValue){
if(ReceiveQTY1TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReceiveQTY1TextBox(){
try{
ReceiveQTY1TextBox.isDisplayed();
return ReceiveQTY1TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReceiveQTY1TextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReceiveQTY1TextBox).perform();
ReceiveQTY1TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HPL1DropDown(String attributeName, String expectedValue){
if(HPL1DropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPL1DropDown(){
try{
HPL1DropDown.isDisplayed();
return HPL1DropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPL1DropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (HPL1DropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_HPL1DropDown(String inputdata){
new Select (HPL1DropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_HPL1DropDown(){
return new Select (HPL1DropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_HPL1DropDown(){
return new Select (HPL1DropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_SaveAsDraftButton(){
SaveAsDraftButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveAsDraftButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAsDraftButton).click(SaveAsDraftButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveAsDraftButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAsDraftButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAsDraftButton(String attributeName, String expectedValue){
if(SaveAsDraftButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAsDraftButton(){
try{
SaveAsDraftButton.isDisplayed();
return SaveAsDraftButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReceiveCompleteButton(){
ReceiveCompleteButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReceiveCompleteButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReceiveCompleteButton).click(ReceiveCompleteButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReceiveCompleteButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReceiveCompleteButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReceiveCompleteButton(String attributeName, String expectedValue){
if(ReceiveCompleteButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReceiveCompleteButton(){
try{
ReceiveCompleteButton.isDisplayed();
return ReceiveCompleteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelButton(){
CancelButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CancelButton).click(CancelButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelButton(String attributeName, String expectedValue){
if(CancelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelButton(){
try{
CancelButton.isDisplayed();
return CancelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
