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
public class INV_CIDetailsPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//th[contains(.,'Level 1 - Category')]")
private WebElement Level1TitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='catalogueForm']/table[1]/tbody/tr/td[contains(.,'Contains Data')]")
private WebElement Level1DataLabel;

@FindBy(how=How.XPATH, using=".//th[contains(.,'Level 2 - Product Group')]")
private WebElement Level2TitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='catalogueForm']/table[2]/tbody/tr/td[contains(.,'Contains Data')]")
private WebElement Level2DataLabel;

@FindBy(how=How.XPATH, using=".//th[contains(.,'Level 3 - Generic Product Strength')]")
private WebElement Level3TitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='catalogueForm']/table[3]/tbody/tr/td[contains(.,'Contains Data')]")
private WebElement Level3DataLabel;

@FindBy(how=How.XPATH, using=".//th[contains(.,'Level 4 - Generic Product Presentation')]")
private WebElement Level4TitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='catalogueForm']/table[4]/tbody/tr/td[contains(.,'Contains Data')]")
private WebElement Level4DataLabel;

@FindBy(how=How.XPATH, using=".//th[contains(.,'Level 5 - Generic Product Package Size')]")
private WebElement Level5TitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='catalogueForm']/table[5]/tbody/tr/td[contains(.,'Contains Data')]")
private WebElement Level5DataLabel;

@FindBy(how=How.XPATH, using=".//th[contains(.,'Level 6 - Trade Product')]")
private WebElement Level6TitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='catalogueForm']/table[5]/tbody/tr/td[contains(.,'Contains Data')]")
private WebElement Level6DataLabel;

@FindBy(how=How.XPATH, using=".//*[@id='catalogueForm:idsnew656']")
private WebElement AttachDocumentButton;

@FindBy(how=How.XPATH, using=".//*[@id='catalogueForm:idsnew657']")
private WebElement DeleteButton;

@FindBy(how=How.XPATH, using=".//*[@id='catalogueForm:idsnew665']")
private WebElement SaveButton;

@FindBy(how=How.XPATH, using=".//*[@id='catalogueForm:idsnew666']")
private WebElement CancelButton;

public void click_Level1TitleLabel(){
Level1TitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level1TitleLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level1TitleLabel).click(Level1TitleLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level1TitleLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level1TitleLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_Level1TitleLabel(){
return Level1TitleLabel.getText();
}

public void assertText_Level1TitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level1TitleLabel.getText());
}

public boolean verifyText_Level1TitleLabel(String expectedValue){
if(Level1TitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level1TitleLabel(String attributeName, String expectedValue){
if(Level1TitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level1TitleLabel(){
try{
Level1TitleLabel.isDisplayed();
return Level1TitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level1TitleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level1TitleLabel).perform();
Level1TitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level1DataLabel(){
Level1DataLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level1DataLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level1DataLabel).click(Level1DataLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level1DataLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level1DataLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_Level1DataLabel(){
return Level1DataLabel.getText();
}

public void assertText_Level1DataLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level1DataLabel.getText());
}

public boolean verifyText_Level1DataLabel(String expectedValue){
if(Level1DataLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level1DataLabel(String attributeName, String expectedValue){
if(Level1DataLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level1DataLabel(){
try{
Level1DataLabel.isDisplayed();
return Level1DataLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level1DataLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level1DataLabel).perform();
Level1DataLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level2TitleLabel(){
Level2TitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level2TitleLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level2TitleLabel).click(Level2TitleLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level2TitleLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level2TitleLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_Level2TitleLabel(){
return Level2TitleLabel.getText();
}

public void assertText_Level2TitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level2TitleLabel.getText());
}

public boolean verifyText_Level2TitleLabel(String expectedValue){
if(Level2TitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level2TitleLabel(String attributeName, String expectedValue){
if(Level2TitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level2TitleLabel(){
try{
Level2TitleLabel.isDisplayed();
return Level2TitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level2TitleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level2TitleLabel).perform();
Level2TitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level2DataLabel(){
Level2DataLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level2DataLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level2DataLabel).click(Level2DataLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level2DataLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level2DataLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_Level2DataLabel(){
return Level2DataLabel.getText();
}

public void assertText_Level2DataLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level2DataLabel.getText());
}

public boolean verifyText_Level2DataLabel(String expectedValue){
if(Level2DataLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level2DataLabel(String attributeName, String expectedValue){
if(Level2DataLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level2DataLabel(){
try{
Level2DataLabel.isDisplayed();
return Level2DataLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level2DataLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level2DataLabel).perform();
Level2DataLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level3TitleLabel(){
Level3TitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level3TitleLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level3TitleLabel).click(Level3TitleLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level3TitleLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level3TitleLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_Level3TitleLabel(){
return Level3TitleLabel.getText();
}

public void assertText_Level3TitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level3TitleLabel.getText());
}

public boolean verifyText_Level3TitleLabel(String expectedValue){
if(Level3TitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level3TitleLabel(String attributeName, String expectedValue){
if(Level3TitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level3TitleLabel(){
try{
Level3TitleLabel.isDisplayed();
return Level3TitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level3TitleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level3TitleLabel).perform();
Level3TitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level3DataLabel(){
Level3DataLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level3DataLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level3DataLabel).click(Level3DataLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level3DataLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level3DataLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_Level3DataLabel(){
return Level3DataLabel.getText();
}

public void assertText_Level3DataLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level3DataLabel.getText());
}

public boolean verifyText_Level3DataLabel(String expectedValue){
if(Level3DataLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level3DataLabel(String attributeName, String expectedValue){
if(Level3DataLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level3DataLabel(){
try{
Level3DataLabel.isDisplayed();
return Level3DataLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level3DataLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level3DataLabel).perform();
Level3DataLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level4TitleLabel(){
Level4TitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level4TitleLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level4TitleLabel).click(Level4TitleLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level4TitleLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level4TitleLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_Level4TitleLabel(){
return Level4TitleLabel.getText();
}

public void assertText_Level4TitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level4TitleLabel.getText());
}

public boolean verifyText_Level4TitleLabel(String expectedValue){
if(Level4TitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level4TitleLabel(String attributeName, String expectedValue){
if(Level4TitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level4TitleLabel(){
try{
Level4TitleLabel.isDisplayed();
return Level4TitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level4TitleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level4TitleLabel).perform();
Level4TitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level4DataLabel(){
Level4DataLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level4DataLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level4DataLabel).click(Level4DataLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level4DataLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level4DataLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_Level4DataLabel(){
return Level4DataLabel.getText();
}

public void assertText_Level4DataLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level4DataLabel.getText());
}

public boolean verifyText_Level4DataLabel(String expectedValue){
if(Level4DataLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level4DataLabel(String attributeName, String expectedValue){
if(Level4DataLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level4DataLabel(){
try{
Level4DataLabel.isDisplayed();
return Level4DataLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level4DataLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level4DataLabel).perform();
Level4DataLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level5TitleLabel(){
Level5TitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level5TitleLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level5TitleLabel).click(Level5TitleLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level5TitleLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level5TitleLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_Level5TitleLabel(){
return Level5TitleLabel.getText();
}

public void assertText_Level5TitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level5TitleLabel.getText());
}

public boolean verifyText_Level5TitleLabel(String expectedValue){
if(Level5TitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level5TitleLabel(String attributeName, String expectedValue){
if(Level5TitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level5TitleLabel(){
try{
Level5TitleLabel.isDisplayed();
return Level5TitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level5TitleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level5TitleLabel).perform();
Level5TitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level5DataLabel(){
Level5DataLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level5DataLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level5DataLabel).click(Level5DataLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level5DataLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level5DataLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_Level5DataLabel(){
return Level5DataLabel.getText();
}

public void assertText_Level5DataLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level5DataLabel.getText());
}

public boolean verifyText_Level5DataLabel(String expectedValue){
if(Level5DataLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level5DataLabel(String attributeName, String expectedValue){
if(Level5DataLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level5DataLabel(){
try{
Level5DataLabel.isDisplayed();
return Level5DataLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level5DataLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level5DataLabel).perform();
Level5DataLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level6TitleLabel(){
Level6TitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level6TitleLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level6TitleLabel).click(Level6TitleLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level6TitleLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level6TitleLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_Level6TitleLabel(){
return Level6TitleLabel.getText();
}

public void assertText_Level6TitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level6TitleLabel.getText());
}

public boolean verifyText_Level6TitleLabel(String expectedValue){
if(Level6TitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level6TitleLabel(String attributeName, String expectedValue){
if(Level6TitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level6TitleLabel(){
try{
Level6TitleLabel.isDisplayed();
return Level6TitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level6TitleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level6TitleLabel).perform();
Level6TitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level6DataLabel(){
Level6DataLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level6DataLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level6DataLabel).click(Level6DataLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Level6DataLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Level6DataLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_Level6DataLabel(){
return Level6DataLabel.getText();
}

public void assertText_Level6DataLabel(String expectedValue){
Assert.assertEquals(expectedValue, Level6DataLabel.getText());
}

public boolean verifyText_Level6DataLabel(String expectedValue){
if(Level6DataLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Level6DataLabel(String attributeName, String expectedValue){
if(Level6DataLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level6DataLabel(){
try{
Level6DataLabel.isDisplayed();
return Level6DataLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Level6DataLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Level6DataLabel).perform();
Level6DataLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AttachDocumentButton(){
AttachDocumentButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AttachDocumentButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AttachDocumentButton).click(AttachDocumentButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AttachDocumentButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AttachDocumentButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AttachDocumentButton(String attributeName, String expectedValue){
if(AttachDocumentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AttachDocumentButton(){
try{
AttachDocumentButton.isDisplayed();
return AttachDocumentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeleteButton(){
DeleteButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeleteButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DeleteButton).click(DeleteButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeleteButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeleteButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeleteButton(String attributeName, String expectedValue){
if(DeleteButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeleteButton(){
try{
DeleteButton.isDisplayed();
return DeleteButton;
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

}
