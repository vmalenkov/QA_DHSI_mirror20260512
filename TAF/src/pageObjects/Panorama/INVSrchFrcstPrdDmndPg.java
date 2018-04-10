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
public class INVSrchFrcstPrdDmndPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form']/table[1]/tbody/tr/th[contains(.,'Demand Forecasting Search')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:startPeriodYear_list']")
private WebElement StartYearDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:startPeriodNum_list']")
private WebElement StartPeriodDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:endPeriodYear_list']")
private WebElement EndYearDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:endPeriodNum_list']")
private WebElement EndPeriodDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:DemandForecastSearch_lbls_searchHoldingPointBtn']")
private WebElement SearchHPButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:j_id106:0']")
private WebElement Level2RadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:j_id106:1']")
private WebElement Level5RadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2857']")
private WebElement SearchCIButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids2873']")
private WebElement ShowDemandForecastButton;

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

public boolean verifyAttribute_StartYearDropDown(String attributeName, String expectedValue){
if(StartYearDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StartYearDropDown() throws Exception {
try{
StartYearDropDown.isDisplayed();
return StartYearDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_StartYearDropDown() throws Exception {
try{
StartYearDropDown.isDisplayed();
if(!StartYearDropDown.isEnabled()) {
throw new Exception("StartYearDropDown is not Enabled");
}
return StartYearDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StartYearDropDown(){
try{
return StartYearDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_StartYearDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (StartYearDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_StartYearDropDown(String inputdata){
new Select (StartYearDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_StartYearDropDown(){
return new Select (StartYearDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_StartYearDropDown(){
return new Select (StartYearDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_StartPeriodDropDown(String attributeName, String expectedValue){
if(StartPeriodDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StartPeriodDropDown() throws Exception {
try{
StartPeriodDropDown.isDisplayed();
return StartPeriodDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_StartPeriodDropDown() throws Exception {
try{
StartPeriodDropDown.isDisplayed();
if(!StartPeriodDropDown.isEnabled()) {
throw new Exception("StartPeriodDropDown is not Enabled");
}
return StartPeriodDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StartPeriodDropDown(){
try{
return StartPeriodDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_StartPeriodDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (StartPeriodDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_StartPeriodDropDown(String inputdata){
new Select (StartPeriodDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_StartPeriodDropDown(){
return new Select (StartPeriodDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_StartPeriodDropDown(){
return new Select (StartPeriodDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_EndYearDropDown(String attributeName, String expectedValue){
if(EndYearDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EndYearDropDown() throws Exception {
try{
EndYearDropDown.isDisplayed();
return EndYearDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_EndYearDropDown() throws Exception {
try{
EndYearDropDown.isDisplayed();
if(!EndYearDropDown.isEnabled()) {
throw new Exception("EndYearDropDown is not Enabled");
}
return EndYearDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EndYearDropDown(){
try{
return EndYearDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_EndYearDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (EndYearDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_EndYearDropDown(String inputdata){
new Select (EndYearDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_EndYearDropDown(){
return new Select (EndYearDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_EndYearDropDown(){
return new Select (EndYearDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_EndPeriodDropDown(String attributeName, String expectedValue){
if(EndPeriodDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EndPeriodDropDown() throws Exception {
try{
EndPeriodDropDown.isDisplayed();
return EndPeriodDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_EndPeriodDropDown() throws Exception {
try{
EndPeriodDropDown.isDisplayed();
if(!EndPeriodDropDown.isEnabled()) {
throw new Exception("EndPeriodDropDown is not Enabled");
}
return EndPeriodDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EndPeriodDropDown(){
try{
return EndPeriodDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_EndPeriodDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (EndPeriodDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_EndPeriodDropDown(String inputdata){
new Select (EndPeriodDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_EndPeriodDropDown(){
return new Select (EndPeriodDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_EndPeriodDropDown(){
return new Select (EndPeriodDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_SearchHPButton(){
SearchHPButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchHPButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchHPButton).click(SearchHPButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchHPButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchHPButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchHPButton(String attributeName, String expectedValue){
if(SearchHPButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchHPButton() throws Exception {
try{
SearchHPButton.isDisplayed();
return SearchHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_SearchHPButton() throws Exception {
try{
SearchHPButton.isDisplayed();
if(!SearchHPButton.isEnabled()) {
throw new Exception("SearchHPButton is not Enabled");
}
return SearchHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchHPButton(){
try{
return SearchHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_Level2RadioButton(String attributeName, String expectedValue){
if(Level2RadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level2RadioButton() throws Exception {
try{
Level2RadioButton.isDisplayed();
return Level2RadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_Level2RadioButton() throws Exception {
try{
Level2RadioButton.isDisplayed();
if(!Level2RadioButton.isEnabled()) {
throw new Exception("Level2RadioButton is not Enabled");
}
return Level2RadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Level2RadioButton(){
try{
return Level2RadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_Level2RadioButton(){
if(!Level2RadioButton.isSelected()){
Level2RadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_Level2RadioButton(){
return Level2RadioButton.isSelected();
}

public boolean verifyAttribute_Level5RadioButton(String attributeName, String expectedValue){
if(Level5RadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level5RadioButton() throws Exception {
try{
Level5RadioButton.isDisplayed();
return Level5RadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_Level5RadioButton() throws Exception {
try{
Level5RadioButton.isDisplayed();
if(!Level5RadioButton.isEnabled()) {
throw new Exception("Level5RadioButton is not Enabled");
}
return Level5RadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Level5RadioButton(){
try{
return Level5RadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_Level5RadioButton(){
if(!Level5RadioButton.isSelected()){
Level5RadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_Level5RadioButton(){
return Level5RadioButton.isSelected();
}

public void click_SearchCIButton(){
SearchCIButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchCIButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchCIButton).click(SearchCIButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchCIButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchCIButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchCIButton(String attributeName, String expectedValue){
if(SearchCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchCIButton() throws Exception {
try{
SearchCIButton.isDisplayed();
return SearchCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_SearchCIButton() throws Exception {
try{
SearchCIButton.isDisplayed();
if(!SearchCIButton.isEnabled()) {
throw new Exception("SearchCIButton is not Enabled");
}
return SearchCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchCIButton(){
try{
return SearchCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ShowDemandForecastButton(){
ShowDemandForecastButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowDemandForecastButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShowDemandForecastButton).click(ShowDemandForecastButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowDemandForecastButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowDemandForecastButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowDemandForecastButton(String attributeName, String expectedValue){
if(ShowDemandForecastButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowDemandForecastButton() throws Exception {
try{
ShowDemandForecastButton.isDisplayed();
return ShowDemandForecastButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ShowDemandForecastButton() throws Exception {
try{
ShowDemandForecastButton.isDisplayed();
if(!ShowDemandForecastButton.isEnabled()) {
throw new Exception("ShowDemandForecastButton is not Enabled");
}
return ShowDemandForecastButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShowDemandForecastButton(){
try{
return ShowDemandForecastButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
