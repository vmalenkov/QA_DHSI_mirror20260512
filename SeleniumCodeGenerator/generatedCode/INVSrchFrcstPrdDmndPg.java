package pageObjects.Panorama;
import java.util.List;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.By;
import selenium_custom.support.pagefactory.FileBasedElementLocatorFactory;
import selenium_custom.support.pagefactory.SearchWith;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.PageFactory;
import utility.Properties;
import utility.ObjectRepository;

public class INVSrchFrcstPrdDmndPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INVSrchFrcstPrdDmndPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INVSrchFrcstPrdDmndPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INVSrchFrcstPrdDmndPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StartYearDropDown")
private WebElement StartYearDropDown;

@SearchWith (inPage = INVSrchFrcstPrdDmndPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StartPeriodDropDown")
private WebElement StartPeriodDropDown;

@SearchWith (inPage = INVSrchFrcstPrdDmndPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EndYearDropDown")
private WebElement EndYearDropDown;

@SearchWith (inPage = INVSrchFrcstPrdDmndPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EndPeriodDropDown")
private WebElement EndPeriodDropDown;

@SearchWith (inPage = INVSrchFrcstPrdDmndPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchHPButton")
private WebElement SearchHPButton;

@SearchWith (inPage = INVSrchFrcstPrdDmndPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Level2RadioButton")
private WebElement Level2RadioButton;

@SearchWith (inPage = INVSrchFrcstPrdDmndPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Level5RadioButton")
private WebElement Level5RadioButton;

@SearchWith (inPage = INVSrchFrcstPrdDmndPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchCIButton")
private WebElement SearchCIButton;

@SearchWith (inPage = INVSrchFrcstPrdDmndPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShowDemandForecastButton")
private WebElement ShowDemandForecastButton;

public void click_PageTitleLabel(Properties properties){
PageTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).click(PageTitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PageTitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PageTitleLabel(WebDriver driver, Properties properties){
if (getElement_PageTitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchFrcstPrdDmndPg.PAGE, "PageTitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PageTitleLabel(driver, properties)==null) return null;
}
PageTitleLabel.isDisplayed();
return PageTitleLabel;
}

public WebElement verifyEnabled_PageTitleLabel(Properties properties) throws Exception {
try{
PageTitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PageTitleLabel.isEnabled()) {
throw new Exception("PageTitleLabel is not Enabled");
}
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PageTitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchFrcstPrdDmndPg.PAGE, "PageTitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PageTitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).perform();
PageTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_StartYearDropDown(String attributeName, String expectedValue){
if(StartYearDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StartYearDropDown(WebDriver driver, Properties properties){
if (getElement_StartYearDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchFrcstPrdDmndPg.PAGE, "StartYearDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StartYearDropDown(driver, properties)==null) return null;
}
StartYearDropDown.isDisplayed();
return StartYearDropDown;
}

public WebElement verifyEnabled_StartYearDropDown(Properties properties) throws Exception {
try{
StartYearDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StartYearDropDown.isEnabled()) {
throw new Exception("StartYearDropDown is not Enabled");
}
return StartYearDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StartYearDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchFrcstPrdDmndPg.PAGE, "StartYearDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_StartYearDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (StartYearDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_StartYearDropDown(String inputdata, Properties properties){
new Select (StartYearDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_StartPeriodDropDown(WebDriver driver, Properties properties){
if (getElement_StartPeriodDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchFrcstPrdDmndPg.PAGE, "StartPeriodDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StartPeriodDropDown(driver, properties)==null) return null;
}
StartPeriodDropDown.isDisplayed();
return StartPeriodDropDown;
}

public WebElement verifyEnabled_StartPeriodDropDown(Properties properties) throws Exception {
try{
StartPeriodDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StartPeriodDropDown.isEnabled()) {
throw new Exception("StartPeriodDropDown is not Enabled");
}
return StartPeriodDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StartPeriodDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchFrcstPrdDmndPg.PAGE, "StartPeriodDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_StartPeriodDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (StartPeriodDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_StartPeriodDropDown(String inputdata, Properties properties){
new Select (StartPeriodDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_EndYearDropDown(WebDriver driver, Properties properties){
if (getElement_EndYearDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchFrcstPrdDmndPg.PAGE, "EndYearDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EndYearDropDown(driver, properties)==null) return null;
}
EndYearDropDown.isDisplayed();
return EndYearDropDown;
}

public WebElement verifyEnabled_EndYearDropDown(Properties properties) throws Exception {
try{
EndYearDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EndYearDropDown.isEnabled()) {
throw new Exception("EndYearDropDown is not Enabled");
}
return EndYearDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EndYearDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchFrcstPrdDmndPg.PAGE, "EndYearDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_EndYearDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (EndYearDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_EndYearDropDown(String inputdata, Properties properties){
new Select (EndYearDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_EndPeriodDropDown(WebDriver driver, Properties properties){
if (getElement_EndPeriodDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchFrcstPrdDmndPg.PAGE, "EndPeriodDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EndPeriodDropDown(driver, properties)==null) return null;
}
EndPeriodDropDown.isDisplayed();
return EndPeriodDropDown;
}

public WebElement verifyEnabled_EndPeriodDropDown(Properties properties) throws Exception {
try{
EndPeriodDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EndPeriodDropDown.isEnabled()) {
throw new Exception("EndPeriodDropDown is not Enabled");
}
return EndPeriodDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EndPeriodDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchFrcstPrdDmndPg.PAGE, "EndPeriodDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_EndPeriodDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (EndPeriodDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_EndPeriodDropDown(String inputdata, Properties properties){
new Select (EndPeriodDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_EndPeriodDropDown(){
return new Select (EndPeriodDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_EndPeriodDropDown(){
return new Select (EndPeriodDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_SearchHPButton(Properties properties){
SearchHPButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchHPButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchHPButton).click(SearchHPButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchHPButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchHPButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchHPButton(String attributeName, String expectedValue){
if(SearchHPButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchHPButton(WebDriver driver, Properties properties){
if (getElement_SearchHPButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchFrcstPrdDmndPg.PAGE, "SearchHPButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchHPButton(driver, properties)==null) return null;
}
SearchHPButton.isDisplayed();
return SearchHPButton;
}

public WebElement verifyEnabled_SearchHPButton(Properties properties) throws Exception {
try{
SearchHPButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchHPButton.isEnabled()) {
throw new Exception("SearchHPButton is not Enabled");
}
return SearchHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchHPButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchFrcstPrdDmndPg.PAGE, "SearchHPButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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

public WebElement verifyPresent_Level2RadioButton(WebDriver driver, Properties properties){
if (getElement_Level2RadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchFrcstPrdDmndPg.PAGE, "Level2RadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Level2RadioButton(driver, properties)==null) return null;
}
Level2RadioButton.isDisplayed();
return Level2RadioButton;
}

public WebElement verifyEnabled_Level2RadioButton(Properties properties) throws Exception {
try{
Level2RadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Level2RadioButton.isEnabled()) {
throw new Exception("Level2RadioButton is not Enabled");
}
return Level2RadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Level2RadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchFrcstPrdDmndPg.PAGE, "Level2RadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_Level2RadioButton(Properties properties){
if(!Level2RadioButton.isSelected()){
Level2RadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_Level5RadioButton(WebDriver driver, Properties properties){
if (getElement_Level5RadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchFrcstPrdDmndPg.PAGE, "Level5RadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Level5RadioButton(driver, properties)==null) return null;
}
Level5RadioButton.isDisplayed();
return Level5RadioButton;
}

public WebElement verifyEnabled_Level5RadioButton(Properties properties) throws Exception {
try{
Level5RadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Level5RadioButton.isEnabled()) {
throw new Exception("Level5RadioButton is not Enabled");
}
return Level5RadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Level5RadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchFrcstPrdDmndPg.PAGE, "Level5RadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_Level5RadioButton(Properties properties){
if(!Level5RadioButton.isSelected()){
Level5RadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_Level5RadioButton(){
return Level5RadioButton.isSelected();
}

public void click_SearchCIButton(Properties properties){
SearchCIButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchCIButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchCIButton).click(SearchCIButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchCIButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchCIButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchCIButton(String attributeName, String expectedValue){
if(SearchCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchCIButton(WebDriver driver, Properties properties){
if (getElement_SearchCIButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchFrcstPrdDmndPg.PAGE, "SearchCIButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchCIButton(driver, properties)==null) return null;
}
SearchCIButton.isDisplayed();
return SearchCIButton;
}

public WebElement verifyEnabled_SearchCIButton(Properties properties) throws Exception {
try{
SearchCIButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchCIButton.isEnabled()) {
throw new Exception("SearchCIButton is not Enabled");
}
return SearchCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchCIButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchFrcstPrdDmndPg.PAGE, "SearchCIButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ShowDemandForecastButton(Properties properties){
ShowDemandForecastButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowDemandForecastButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShowDemandForecastButton).click(ShowDemandForecastButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowDemandForecastButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowDemandForecastButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowDemandForecastButton(String attributeName, String expectedValue){
if(ShowDemandForecastButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowDemandForecastButton(WebDriver driver, Properties properties){
if (getElement_ShowDemandForecastButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchFrcstPrdDmndPg.PAGE, "ShowDemandForecastButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShowDemandForecastButton(driver, properties)==null) return null;
}
ShowDemandForecastButton.isDisplayed();
return ShowDemandForecastButton;
}

public WebElement verifyEnabled_ShowDemandForecastButton(Properties properties) throws Exception {
try{
ShowDemandForecastButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShowDemandForecastButton.isEnabled()) {
throw new Exception("ShowDemandForecastButton is not Enabled");
}
return ShowDemandForecastButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShowDemandForecastButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchFrcstPrdDmndPg.PAGE, "ShowDemandForecastButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INVSrchFrcstPrdDmndPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchFrcstPrdDmndPg [StartYearDropDown]";
if (verifyPresent_StartYearDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchFrcstPrdDmndPg [StartPeriodDropDown]";
if (verifyPresent_StartPeriodDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchFrcstPrdDmndPg [EndYearDropDown]";
if (verifyPresent_EndYearDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchFrcstPrdDmndPg [EndPeriodDropDown]";
if (verifyPresent_EndPeriodDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchFrcstPrdDmndPg [SearchHPButton]";
if (verifyPresent_SearchHPButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchFrcstPrdDmndPg [Level2RadioButton]";
if (verifyPresent_Level2RadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchFrcstPrdDmndPg [Level5RadioButton]";
if (verifyPresent_Level5RadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchFrcstPrdDmndPg [SearchCIButton]";
if (verifyPresent_SearchCIButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchFrcstPrdDmndPg [ShowDemandForecastButton]";
if (verifyPresent_ShowDemandForecastButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
