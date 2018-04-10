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
public class INV_MaintainMassReq extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='massRequisitionForm:massReqHeaderCollapsibleSection:ajaxCollapsableSection']/table[1]/tbody/tr/th")
private WebElement MaintainMassRequisitionLabel;
private String defaultvalue_MaintainMassRequisitionLabel = "Maintain Mass Requisition";
public String defaultvalue_MaintainMassRequisitionLabel (){
return defaultvalue_MaintainMassRequisitionLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='massRequisitionForm:massReqHeaderCollapsibleSection:hpTypeaheadSearch']")
private WebElement ReplenishmentHPTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='massRequisitionForm:massReqHeaderCollapsibleSection:idsnew2603']")
private WebElement ReplenishmentHPSearchLink;

@FindBy(how=How.XPATH, using=".//*[@id='massRequisitionForm:massReqFactoryCollapsibleSection:ajaxCollapsableSection']/table[1]/tbody/tr/th")
private WebElement RequisitionUpdateTableLabel;
private String defaultvalue_RequisitionUpdateTableLabel = "Requisition Update Table";
public String defaultvalue_RequisitionUpdateTableLabel (){
return defaultvalue_RequisitionUpdateTableLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='massRequisitionForm:massReqFactoryCollapsibleSection:massReqAddCatalogueItemButtonId']")
private WebElement AddCatalogueItemButton;

@FindBy(how=How.XPATH, using=".//*[@id='massRequisitionForm:massReqSummaryCollapsibleSection:massReqAddHPButtonId']")
private WebElement AddHPButton;

public void click_MaintainMassRequisitionLabel(){
MaintainMassRequisitionLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MaintainMassRequisitionLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MaintainMassRequisitionLabel).click(MaintainMassRequisitionLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MaintainMassRequisitionLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MaintainMassRequisitionLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_MaintainMassRequisitionLabel(){
return MaintainMassRequisitionLabel.getText();
}

public void assertText_MaintainMassRequisitionLabel(String expectedValue){
Assert.assertEquals(expectedValue, MaintainMassRequisitionLabel.getText());
}

public boolean verifyText_MaintainMassRequisitionLabel(String expectedValue){
if(MaintainMassRequisitionLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MaintainMassRequisitionLabel(String attributeName, String expectedValue){
if(MaintainMassRequisitionLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MaintainMassRequisitionLabel(){
try{
MaintainMassRequisitionLabel.isDisplayed();
return MaintainMassRequisitionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MaintainMassRequisitionLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MaintainMassRequisitionLabel).perform();
MaintainMassRequisitionLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ReplenishmentHPTextBox(String expectedValue, long millis) throws Exception {
ReplenishmentHPTextBox.clear();
if(expectedValue.trim().length()>0){
ReplenishmentHPTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReplenishmentHPTextBox(){
ReplenishmentHPTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReplenishmentHPTextBox(){
ReplenishmentHPTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ReplenishmentHPTextBox(){
return ReplenishmentHPTextBox.getAttribute("value");
}

public void assertText_ReplenishmentHPTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReplenishmentHPTextBox.getText());
}

public boolean verifyText_ReplenishmentHPTextBox(String expectedValue){
if(ReplenishmentHPTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReplenishmentHPTextBox(String attributeName, String expectedValue){
if(ReplenishmentHPTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReplenishmentHPTextBox(){
try{
ReplenishmentHPTextBox.isDisplayed();
return ReplenishmentHPTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReplenishmentHPTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReplenishmentHPTextBox).perform();
ReplenishmentHPTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReplenishmentHPSearchLink(){
ReplenishmentHPSearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReplenishmentHPSearchLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReplenishmentHPSearchLink).click(ReplenishmentHPSearchLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReplenishmentHPSearchLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReplenishmentHPSearchLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ReplenishmentHPSearchLink(){
return ReplenishmentHPSearchLink.getText();
}

public void assertText_ReplenishmentHPSearchLink(String expectedValue){
Assert.assertEquals(expectedValue, ReplenishmentHPSearchLink.getText());
}

public boolean verifyText_ReplenishmentHPSearchLink(String expectedValue){
if(ReplenishmentHPSearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReplenishmentHPSearchLink(String attributeName, String expectedValue){
if(ReplenishmentHPSearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReplenishmentHPSearchLink(){
try{
ReplenishmentHPSearchLink.isDisplayed();
return ReplenishmentHPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReplenishmentHPSearchLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReplenishmentHPSearchLink).perform();
ReplenishmentHPSearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionUpdateTableLabel(){
RequisitionUpdateTableLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionUpdateTableLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionUpdateTableLabel).click(RequisitionUpdateTableLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionUpdateTableLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RequisitionUpdateTableLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RequisitionUpdateTableLabel(){
return RequisitionUpdateTableLabel.getText();
}

public void assertText_RequisitionUpdateTableLabel(String expectedValue){
Assert.assertEquals(expectedValue, RequisitionUpdateTableLabel.getText());
}

public boolean verifyText_RequisitionUpdateTableLabel(String expectedValue){
if(RequisitionUpdateTableLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequisitionUpdateTableLabel(String attributeName, String expectedValue){
if(RequisitionUpdateTableLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequisitionUpdateTableLabel(){
try{
RequisitionUpdateTableLabel.isDisplayed();
return RequisitionUpdateTableLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequisitionUpdateTableLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionUpdateTableLabel).perform();
RequisitionUpdateTableLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddCatalogueItemButton(){
AddCatalogueItemButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddCatalogueItemButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddCatalogueItemButton).click(AddCatalogueItemButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddCatalogueItemButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddCatalogueItemButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddCatalogueItemButton(String attributeName, String expectedValue){
if(AddCatalogueItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddCatalogueItemButton(){
try{
AddCatalogueItemButton.isDisplayed();
return AddCatalogueItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddHPButton(){
AddHPButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddHPButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddHPButton).click(AddHPButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddHPButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddHPButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddHPButton(String attributeName, String expectedValue){
if(AddHPButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddHPButton(){
try{
AddHPButton.isDisplayed();
return AddHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
