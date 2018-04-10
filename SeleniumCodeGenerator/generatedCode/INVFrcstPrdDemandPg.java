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
public class INVFrcstPrdDemandPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='pageTitle'][contains(.,'Forecast Product Demand')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:acrossPeriodsSelect']")
private WebElement ApplyBaselineAdjustmentandConstraintFactorsforDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2722']")
private WebElement StartPeriodLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2723']")
private WebElement EndPeriodLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2729']")
private WebElement HPCodeLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2730']")
private WebElement CICodeLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2731']")
private WebElement ProductAlternateIDLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids273165']")
private WebElement CINameLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2738']")
private WebElement CalculateButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:demandForecastTable:0:newids2764']")
private WebElement BaselineAdjustmentA1TextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2825']")
private WebElement ApplyFactorstoallProductsinthegroupButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2827']")
private WebElement SaveButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2828']")
private WebElement DisplayPreviousButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2829']")
private WebElement DisplayNextButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2830']")
private WebElement CancelButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:NavigationButtonreport_btn_id']/input")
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

public boolean verifyAttribute_ApplyBaselineAdjustmentandConstraintFactorsforDropDown(String attributeName, String expectedValue){
if(ApplyBaselineAdjustmentandConstraintFactorsforDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyBaselineAdjustmentandConstraintFactorsforDropDown(){
try{
ApplyBaselineAdjustmentandConstraintFactorsforDropDown.isDisplayed();
return ApplyBaselineAdjustmentandConstraintFactorsforDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ApplyBaselineAdjustmentandConstraintFactorsforDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ApplyBaselineAdjustmentandConstraintFactorsforDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ApplyBaselineAdjustmentandConstraintFactorsforDropDown(String inputdata){
new Select (ApplyBaselineAdjustmentandConstraintFactorsforDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ApplyBaselineAdjustmentandConstraintFactorsforDropDown(){
return new Select (ApplyBaselineAdjustmentandConstraintFactorsforDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ApplyBaselineAdjustmentandConstraintFactorsforDropDown(){
return new Select (ApplyBaselineAdjustmentandConstraintFactorsforDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_StartPeriodLabel(){
StartPeriodLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StartPeriodLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StartPeriodLabel).click(StartPeriodLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StartPeriodLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StartPeriodLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_StartPeriodLabel(){
return StartPeriodLabel.getText();
}

public void assertText_StartPeriodLabel(String expectedValue){
Assert.assertEquals(expectedValue, StartPeriodLabel.getText());
}

public boolean verifyText_StartPeriodLabel(String expectedValue){
if(StartPeriodLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StartPeriodLabel(String attributeName, String expectedValue){
if(StartPeriodLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StartPeriodLabel(){
try{
StartPeriodLabel.isDisplayed();
return StartPeriodLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StartPeriodLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StartPeriodLabel).perform();
StartPeriodLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EndPeriodLabel(){
EndPeriodLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EndPeriodLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EndPeriodLabel).click(EndPeriodLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EndPeriodLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EndPeriodLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_EndPeriodLabel(){
return EndPeriodLabel.getText();
}

public void assertText_EndPeriodLabel(String expectedValue){
Assert.assertEquals(expectedValue, EndPeriodLabel.getText());
}

public boolean verifyText_EndPeriodLabel(String expectedValue){
if(EndPeriodLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EndPeriodLabel(String attributeName, String expectedValue){
if(EndPeriodLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EndPeriodLabel(){
try{
EndPeriodLabel.isDisplayed();
return EndPeriodLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EndPeriodLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EndPeriodLabel).perform();
EndPeriodLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPCodeLabel(){
HPCodeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPCodeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPCodeLabel).click(HPCodeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPCodeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HPCodeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPCodeLabel(){
return HPCodeLabel.getText();
}

public void assertText_HPCodeLabel(String expectedValue){
Assert.assertEquals(expectedValue, HPCodeLabel.getText());
}

public boolean verifyText_HPCodeLabel(String expectedValue){
if(HPCodeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPCodeLabel(String attributeName, String expectedValue){
if(HPCodeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPCodeLabel(){
try{
HPCodeLabel.isDisplayed();
return HPCodeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPCodeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPCodeLabel).perform();
HPCodeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CICodeLabel(){
CICodeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CICodeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeLabel).click(CICodeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CICodeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CICodeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CICodeLabel(){
return CICodeLabel.getText();
}

public void assertText_CICodeLabel(String expectedValue){
Assert.assertEquals(expectedValue, CICodeLabel.getText());
}

public boolean verifyText_CICodeLabel(String expectedValue){
if(CICodeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CICodeLabel(String attributeName, String expectedValue){
if(CICodeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CICodeLabel(){
try{
CICodeLabel.isDisplayed();
return CICodeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CICodeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeLabel).perform();
CICodeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductAlternateIDLabel(){
ProductAlternateIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductAlternateIDLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductAlternateIDLabel).click(ProductAlternateIDLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductAlternateIDLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductAlternateIDLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ProductAlternateIDLabel(){
return ProductAlternateIDLabel.getText();
}

public void assertText_ProductAlternateIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, ProductAlternateIDLabel.getText());
}

public boolean verifyText_ProductAlternateIDLabel(String expectedValue){
if(ProductAlternateIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductAlternateIDLabel(String attributeName, String expectedValue){
if(ProductAlternateIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductAlternateIDLabel(){
try{
ProductAlternateIDLabel.isDisplayed();
return ProductAlternateIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProductAlternateIDLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductAlternateIDLabel).perform();
ProductAlternateIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CINameLabel(){
CINameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CINameLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CINameLabel).click(CINameLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CINameLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CINameLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CINameLabel(){
return CINameLabel.getText();
}

public void assertText_CINameLabel(String expectedValue){
Assert.assertEquals(expectedValue, CINameLabel.getText());
}

public boolean verifyText_CINameLabel(String expectedValue){
if(CINameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CINameLabel(String attributeName, String expectedValue){
if(CINameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CINameLabel(){
try{
CINameLabel.isDisplayed();
return CINameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CINameLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CINameLabel).perform();
CINameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CalculateButton(){
CalculateButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CalculateButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CalculateButton).click(CalculateButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CalculateButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CalculateButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CalculateButton(String attributeName, String expectedValue){
if(CalculateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CalculateButton(){
try{
CalculateButton.isDisplayed();
return CalculateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_BaselineAdjustmentA1TextBox(String expectedValue, long millis) throws Exception {
BaselineAdjustmentA1TextBox.clear();
if(expectedValue.trim().length()>0){
BaselineAdjustmentA1TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_BaselineAdjustmentA1TextBox(){
BaselineAdjustmentA1TextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_BaselineAdjustmentA1TextBox(){
BaselineAdjustmentA1TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_BaselineAdjustmentA1TextBox(){
return BaselineAdjustmentA1TextBox.getAttribute("value");
}

public void assertText_BaselineAdjustmentA1TextBox(String expectedValue){
Assert.assertEquals(expectedValue, BaselineAdjustmentA1TextBox.getText());
}

public boolean verifyText_BaselineAdjustmentA1TextBox(String expectedValue){
if(BaselineAdjustmentA1TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_BaselineAdjustmentA1TextBox(String attributeName, String expectedValue){
if(BaselineAdjustmentA1TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BaselineAdjustmentA1TextBox(){
try{
BaselineAdjustmentA1TextBox.isDisplayed();
return BaselineAdjustmentA1TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_BaselineAdjustmentA1TextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(BaselineAdjustmentA1TextBox).perform();
BaselineAdjustmentA1TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyFactorstoallProductsinthegroupButton(){
ApplyFactorstoallProductsinthegroupButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyFactorstoallProductsinthegroupButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ApplyFactorstoallProductsinthegroupButton).click(ApplyFactorstoallProductsinthegroupButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyFactorstoallProductsinthegroupButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplyFactorstoallProductsinthegroupButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyFactorstoallProductsinthegroupButton(String attributeName, String expectedValue){
if(ApplyFactorstoallProductsinthegroupButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyFactorstoallProductsinthegroupButton(){
try{
ApplyFactorstoallProductsinthegroupButton.isDisplayed();
return ApplyFactorstoallProductsinthegroupButton;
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

public void click_DisplayPreviousButton(){
DisplayPreviousButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DisplayPreviousButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DisplayPreviousButton).click(DisplayPreviousButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DisplayPreviousButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DisplayPreviousButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DisplayPreviousButton(String attributeName, String expectedValue){
if(DisplayPreviousButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DisplayPreviousButton(){
try{
DisplayPreviousButton.isDisplayed();
return DisplayPreviousButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DisplayNextButton(){
DisplayNextButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DisplayNextButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DisplayNextButton).click(DisplayNextButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DisplayNextButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DisplayNextButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DisplayNextButton(String attributeName, String expectedValue){
if(DisplayNextButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DisplayNextButton(){
try{
DisplayNextButton.isDisplayed();
return DisplayNextButton;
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
