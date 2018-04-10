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
public class IMM_RO7090B extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='pageTitle']")
private WebElement StandardReportsLabel;
private String defaultvalue_StandardReportsLabel = "Select Report Type";
public String defaultvalue_StandardReportsLabel (){
return defaultvalue_StandardReportsLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='reportfilterButtonImmunization']")
private WebElement ShowImmReportButton;

@FindBy(how=How.XPATH, using=".//*[@id='reportfilterImmunization']/table/tbody/tr[2]/td/table/tbody/tr[3]/td[1]/a")
private WebElement RO7090BLink;

@FindBy(how=How.XPATH, using=".//*[@id='g1fromDateAdministeredFromYear']")
private WebElement DateFromYearTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='g1fromDateAdministeredFromMonth']")
private WebElement DateFromMonthTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='g1fromDateAdministeredFromDay']")
private WebElement DateFromDateTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='prepareReportAction']/table[2]/tbody/tr[2]/td/table/tbody/tr/td[1]/input")
private WebElement GenerateReportButton;

public void click_StandardReportsLabel(){
StandardReportsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StandardReportsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StandardReportsLabel).click(StandardReportsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StandardReportsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StandardReportsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_StandardReportsLabel(){
return StandardReportsLabel.getText();
}

public void assertText_StandardReportsLabel(String expectedValue){
Assert.assertEquals(expectedValue, StandardReportsLabel.getText());
}

public boolean verifyText_StandardReportsLabel(String expectedValue){
if(StandardReportsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StandardReportsLabel(String attributeName, String expectedValue){
if(StandardReportsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StandardReportsLabel(){
try{
StandardReportsLabel.isDisplayed();
return StandardReportsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StandardReportsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StandardReportsLabel).perform();
StandardReportsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowImmReportButton(){
ShowImmReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowImmReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShowImmReportButton).click(ShowImmReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowImmReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowImmReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowImmReportButton(String attributeName, String expectedValue){
if(ShowImmReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowImmReportButton(){
try{
ShowImmReportButton.isDisplayed();
return ShowImmReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO7090BLink(){
RO7090BLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090BLink).click(RO7090BLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7090BLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO7090BLink(){
return RO7090BLink.getText();
}

public void assertText_RO7090BLink(String expectedValue){
Assert.assertEquals(expectedValue, RO7090BLink.getText());
}

public boolean verifyText_RO7090BLink(String expectedValue){
if(RO7090BLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7090BLink(String attributeName, String expectedValue){
if(RO7090BLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090BLink(){
try{
RO7090BLink.isDisplayed();
return RO7090BLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7090BLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090BLink).perform();
RO7090BLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DateFromYearTextBox(String expectedValue, long millis) throws Exception {
DateFromYearTextBox.clear();
if(expectedValue.trim().length()>0){
DateFromYearTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateFromYearTextBox(){
DateFromYearTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DateFromYearTextBox(){
DateFromYearTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_DateFromYearTextBox(){
return DateFromYearTextBox.getAttribute("value");
}

public void assertText_DateFromYearTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateFromYearTextBox.getText());
}

public boolean verifyText_DateFromYearTextBox(String expectedValue){
if(DateFromYearTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateFromYearTextBox(String attributeName, String expectedValue){
if(DateFromYearTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateFromYearTextBox(){
try{
DateFromYearTextBox.isDisplayed();
return DateFromYearTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateFromYearTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DateFromYearTextBox).perform();
DateFromYearTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DateFromMonthTextBox(String expectedValue, long millis) throws Exception {
DateFromMonthTextBox.clear();
if(expectedValue.trim().length()>0){
DateFromMonthTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateFromMonthTextBox(){
DateFromMonthTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DateFromMonthTextBox(){
DateFromMonthTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_DateFromMonthTextBox(){
return DateFromMonthTextBox.getAttribute("value");
}

public void assertText_DateFromMonthTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateFromMonthTextBox.getText());
}

public boolean verifyText_DateFromMonthTextBox(String expectedValue){
if(DateFromMonthTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateFromMonthTextBox(String attributeName, String expectedValue){
if(DateFromMonthTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateFromMonthTextBox(){
try{
DateFromMonthTextBox.isDisplayed();
return DateFromMonthTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateFromMonthTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DateFromMonthTextBox).perform();
DateFromMonthTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DateFromDateTextBox(String expectedValue, long millis) throws Exception {
DateFromDateTextBox.clear();
if(expectedValue.trim().length()>0){
DateFromDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateFromDateTextBox(){
DateFromDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DateFromDateTextBox(){
DateFromDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_DateFromDateTextBox(){
return DateFromDateTextBox.getAttribute("value");
}

public void assertText_DateFromDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateFromDateTextBox.getText());
}

public boolean verifyText_DateFromDateTextBox(String expectedValue){
if(DateFromDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateFromDateTextBox(String attributeName, String expectedValue){
if(DateFromDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateFromDateTextBox(){
try{
DateFromDateTextBox.isDisplayed();
return DateFromDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateFromDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DateFromDateTextBox).perform();
DateFromDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportButton(){
GenerateReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(GenerateReportButton).click(GenerateReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenerateReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenerateReportButton(String attributeName, String expectedValue){
if(GenerateReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenerateReportButton(){
try{
GenerateReportButton.isDisplayed();
return GenerateReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
