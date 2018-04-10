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
public class INV_PDRReceiveProdPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='ReceiveForm']/table[1]/tbody/tr/th[contains(.,'Receive Product')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='ReceiveForm:newids7623']/table[1]/tbody/tr/td[2]")
private WebElement PDRNumberLabel;

@FindBy(how=How.XPATH, using=".//*[@id='ReceiveForm:newids7623']/table[1]/tbody/tr/td[4]")
private WebElement PDRStatusLabel;

@FindBy(how=How.XPATH, using=".//*[@id='ReceiveForm:newids7623']/div[2]/table/tbody/tr/td[1]/table/tbody/tr[1]/td[2]")
private WebElement HPLabel;

@FindBy(how=How.XPATH, using=".//*[@id='ReceiveForm:newids7623']/div[2]/table/tbody/tr/td[1]/table/tbody/tr[2]/td[2]")
private WebElement ContactNameLabel;

@FindBy(how=How.XPATH, using=".//*[@id='ReceiveForm:requestorPhone']")
private WebElement ContactPhoneLabel;

@FindBy(how=How.XPATH, using=".//*[@id='ReceiveForm:newids7623']/div[3]/table/tbody/tr[1]/td[4]")
private WebElement ContractNbLabel;

@FindBy(how=How.XPATH, using=".//*[@id='ReceiveForm:ReceivePDRBtn']")
private WebElement ReceivedPDRButton;

@FindBy(how=How.XPATH, using=".//*[@id='ReceiveForm:cancelLineItemBtn']")
private WebElement CancelReceivedItemButton;

@FindBy(how=How.XPATH, using=".//table[@id='ReceiveForm:pdrItemTable']/tbody/tr[1]")
private WebElement Item1WebElement;

@FindBy(how=How.XPATH, using=".//*[@id='ReceiveForm:addLineItemBtn']")
private WebElement AddReceivedItemButton;

@FindBy(how=How.XPATH, using=".//*[@id='ReceiveForm:receiveproductlabelPrintLabelIdAjax']")
private WebElement PrintLabelButton;

@FindBy(how=How.XPATH, using=".//*[@id='ReceiveForm:pdrItemTable:0:idsanew244']")
private WebElement ExpandRow1Button;

@FindBy(how=How.XPATH, using=".//*[@id='ReceiveForm:newids7684']")
private WebElement SaveButton;

@FindBy(how=How.XPATH, using=".//*[@id='ReceiveForm:newids7686']")
private WebElement CancelButton;

@FindBy(how=How.XPATH, using=".//*[@id='ReceiveForm:NavigationButtonreport_btn_id']/input")
private WebElement PrintButton;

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

public void click_PDRNumberLabel(){
PDRNumberLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PDRNumberLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PDRNumberLabel).click(PDRNumberLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PDRNumberLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PDRNumberLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PDRNumberLabel(){
return PDRNumberLabel.getText();
}

public void assertText_PDRNumberLabel(String expectedValue){
Assert.assertEquals(expectedValue, PDRNumberLabel.getText());
}

public boolean verifyText_PDRNumberLabel(String expectedValue){
if(PDRNumberLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PDRNumberLabel(String attributeName, String expectedValue){
if(PDRNumberLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PDRNumberLabel(){
try{
PDRNumberLabel.isDisplayed();
return PDRNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PDRNumberLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PDRNumberLabel).perform();
PDRNumberLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PDRStatusLabel(){
PDRStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PDRStatusLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PDRStatusLabel).click(PDRStatusLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PDRStatusLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PDRStatusLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PDRStatusLabel(){
return PDRStatusLabel.getText();
}

public void assertText_PDRStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, PDRStatusLabel.getText());
}

public boolean verifyText_PDRStatusLabel(String expectedValue){
if(PDRStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PDRStatusLabel(String attributeName, String expectedValue){
if(PDRStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PDRStatusLabel(){
try{
PDRStatusLabel.isDisplayed();
return PDRStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PDRStatusLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PDRStatusLabel).perform();
PDRStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPLabel(){
HPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPLabel).click(HPLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HPLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPLabel(){
return HPLabel.getText();
}

public void assertText_HPLabel(String expectedValue){
Assert.assertEquals(expectedValue, HPLabel.getText());
}

public boolean verifyText_HPLabel(String expectedValue){
if(HPLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPLabel(String attributeName, String expectedValue){
if(HPLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPLabel(){
try{
HPLabel.isDisplayed();
return HPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPLabel).perform();
HPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactNameLabel(){
ContactNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactNameLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactNameLabel).click(ContactNameLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactNameLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContactNameLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ContactNameLabel(){
return ContactNameLabel.getText();
}

public void assertText_ContactNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, ContactNameLabel.getText());
}

public boolean verifyText_ContactNameLabel(String expectedValue){
if(ContactNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactNameLabel(String attributeName, String expectedValue){
if(ContactNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactNameLabel(){
try{
ContactNameLabel.isDisplayed();
return ContactNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactNameLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactNameLabel).perform();
ContactNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactPhoneLabel(){
ContactPhoneLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactPhoneLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactPhoneLabel).click(ContactPhoneLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactPhoneLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContactPhoneLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ContactPhoneLabel(){
return ContactPhoneLabel.getText();
}

public void assertText_ContactPhoneLabel(String expectedValue){
Assert.assertEquals(expectedValue, ContactPhoneLabel.getText());
}

public boolean verifyText_ContactPhoneLabel(String expectedValue){
if(ContactPhoneLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactPhoneLabel(String attributeName, String expectedValue){
if(ContactPhoneLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactPhoneLabel(){
try{
ContactPhoneLabel.isDisplayed();
return ContactPhoneLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactPhoneLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactPhoneLabel).perform();
ContactPhoneLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContractNbLabel(){
ContractNbLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContractNbLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContractNbLabel).click(ContractNbLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContractNbLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContractNbLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ContractNbLabel(){
return ContractNbLabel.getText();
}

public void assertText_ContractNbLabel(String expectedValue){
Assert.assertEquals(expectedValue, ContractNbLabel.getText());
}

public boolean verifyText_ContractNbLabel(String expectedValue){
if(ContractNbLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContractNbLabel(String attributeName, String expectedValue){
if(ContractNbLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContractNbLabel(){
try{
ContractNbLabel.isDisplayed();
return ContractNbLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContractNbLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContractNbLabel).perform();
ContractNbLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReceivedPDRButton(){
ReceivedPDRButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReceivedPDRButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReceivedPDRButton).click(ReceivedPDRButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReceivedPDRButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReceivedPDRButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReceivedPDRButton(String attributeName, String expectedValue){
if(ReceivedPDRButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReceivedPDRButton(){
try{
ReceivedPDRButton.isDisplayed();
return ReceivedPDRButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelReceivedItemButton(){
CancelReceivedItemButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelReceivedItemButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CancelReceivedItemButton).click(CancelReceivedItemButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelReceivedItemButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelReceivedItemButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelReceivedItemButton(String attributeName, String expectedValue){
if(CancelReceivedItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelReceivedItemButton(){
try{
CancelReceivedItemButton.isDisplayed();
return CancelReceivedItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_Item1WebElement(){
Item1WebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_Item1WebElement(){
return Item1WebElement.getText();
}

public void assertText_Item1WebElement(String expectedValue){
Assert.assertEquals(expectedValue, Item1WebElement.getText());
}

public boolean verifyText_Item1WebElement(String expectedValue){
if(Item1WebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Item1WebElement(String attributeName, String expectedValue){
if(Item1WebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Item1WebElement(){
try{
Item1WebElement.isDisplayed();
return Item1WebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddReceivedItemButton(){
AddReceivedItemButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddReceivedItemButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddReceivedItemButton).click(AddReceivedItemButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddReceivedItemButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddReceivedItemButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddReceivedItemButton(String attributeName, String expectedValue){
if(AddReceivedItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddReceivedItemButton(){
try{
AddReceivedItemButton.isDisplayed();
return AddReceivedItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PrintLabelButton(){
PrintLabelButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintLabelButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PrintLabelButton).click(PrintLabelButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintLabelButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintLabelButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintLabelButton(String attributeName, String expectedValue){
if(PrintLabelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintLabelButton(){
try{
PrintLabelButton.isDisplayed();
return PrintLabelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ExpandRow1Button(){
ExpandRow1Button.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ExpandRow1Button_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ExpandRow1Button).click(ExpandRow1Button).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ExpandRow1Button_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ExpandRow1Button);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ExpandRow1Button(String attributeName, String expectedValue){
if(ExpandRow1Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExpandRow1Button(){
try{
ExpandRow1Button.isDisplayed();
return ExpandRow1Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveButton(){
SaveButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveButton).click(SaveButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveButton(String attributeName, String expectedValue){
if(SaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveButton(){
try{
SaveButton.isDisplayed();
return SaveButton;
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

public void click_PrintButton(){
PrintButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PrintButton).click(PrintButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintButton(String attributeName, String expectedValue){
if(PrintButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintButton(){
try{
PrintButton.isDisplayed();
return PrintButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
