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
public class INV_PrcManfRecallPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form']/table[1]/tbody/tr/th[contains(.,'Process Manufacturer Recall')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7355']")
private WebElement CICodeLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7356']")
private WebElement ProductAlternateIDLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7360']")
private WebElement CINameLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7359']")
private WebElement ProductTradeNameLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7361:0:newids7365']")
private WebElement LotNumberLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7402']")
private WebElement ShowInventoryButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7461']")
private WebElement ShowCurrentRequisitionsButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7529']")
private WebElement ShowPreviousProductMovementsButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7595']")
private WebElement CancellButton;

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

public void click_ProductTradeNameLabel(){
ProductTradeNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductTradeNameLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductTradeNameLabel).click(ProductTradeNameLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductTradeNameLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductTradeNameLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ProductTradeNameLabel(){
return ProductTradeNameLabel.getText();
}

public void assertText_ProductTradeNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, ProductTradeNameLabel.getText());
}

public boolean verifyText_ProductTradeNameLabel(String expectedValue){
if(ProductTradeNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductTradeNameLabel(String attributeName, String expectedValue){
if(ProductTradeNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductTradeNameLabel(){
try{
ProductTradeNameLabel.isDisplayed();
return ProductTradeNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProductTradeNameLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductTradeNameLabel).perform();
ProductTradeNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberLabel(){
LotNumberLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberLabel).click(LotNumberLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LotNumberLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_LotNumberLabel(){
return LotNumberLabel.getText();
}

public void assertText_LotNumberLabel(String expectedValue){
Assert.assertEquals(expectedValue, LotNumberLabel.getText());
}

public boolean verifyText_LotNumberLabel(String expectedValue){
if(LotNumberLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LotNumberLabel(String attributeName, String expectedValue){
if(LotNumberLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotNumberLabel(){
try{
LotNumberLabel.isDisplayed();
return LotNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LotNumberLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberLabel).perform();
LotNumberLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowInventoryButton(){
ShowInventoryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowInventoryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShowInventoryButton).click(ShowInventoryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowInventoryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowInventoryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowInventoryButton(String attributeName, String expectedValue){
if(ShowInventoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowInventoryButton(){
try{
ShowInventoryButton.isDisplayed();
return ShowInventoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ShowCurrentRequisitionsButton(){
ShowCurrentRequisitionsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowCurrentRequisitionsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShowCurrentRequisitionsButton).click(ShowCurrentRequisitionsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowCurrentRequisitionsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowCurrentRequisitionsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowCurrentRequisitionsButton(String attributeName, String expectedValue){
if(ShowCurrentRequisitionsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowCurrentRequisitionsButton(){
try{
ShowCurrentRequisitionsButton.isDisplayed();
return ShowCurrentRequisitionsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ShowPreviousProductMovementsButton(){
ShowPreviousProductMovementsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowPreviousProductMovementsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShowPreviousProductMovementsButton).click(ShowPreviousProductMovementsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowPreviousProductMovementsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowPreviousProductMovementsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowPreviousProductMovementsButton(String attributeName, String expectedValue){
if(ShowPreviousProductMovementsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowPreviousProductMovementsButton(){
try{
ShowPreviousProductMovementsButton.isDisplayed();
return ShowPreviousProductMovementsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancellButton(){
CancellButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancellButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CancellButton).click(CancellButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancellButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancellButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancellButton(String attributeName, String expectedValue){
if(CancellButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancellButton(){
try{
CancellButton.isDisplayed();
return CancellButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
