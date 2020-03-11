package pageObjects.PEAR;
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

public class PR2001Page extends  pageObjects.BasePage {

public static final String PAGE = "PEAR.PR2001Page";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_pear.json";

@SearchWith (inPage = PR2001Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TitleLabel")
private WebElement TitleLabel;

@SearchWith (inPage = PR2001Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SchoolBoardList")
private WebElement SchoolBoardList;

@SearchWith (inPage = PR2001Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SchoolBoardSelectAllLink")
private WebElement SchoolBoardSelectAllLink;

@SearchWith (inPage = PR2001Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenderList")
private WebElement GenderList;

@SearchWith (inPage = PR2001Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenderSelectAllLink")
private WebElement GenderSelectAllLink;

@SearchWith (inPage = PR2001Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateofBirthFromTextBox")
private WebElement DateofBirthFromTextBox;

@SearchWith (inPage = PR2001Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateofBirthFromHidenTextBox")
private WebElement DateofBirthFromHidenTextBox;

@SearchWith (inPage = PR2001Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateofBirthToTextBox")
private WebElement DateofBirthToTextBox;

@SearchWith (inPage = PR2001Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateofBirthToHidenTextBox")
private WebElement DateofBirthToHidenTextBox;

@SearchWith (inPage = PR2001Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DiseaseList")
private WebElement DiseaseList;

@SearchWith (inPage = PR2001Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DiseaseSelectAllLink")
private WebElement DiseaseSelectAllLink;

@SearchWith (inPage = PR2001Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ForecastStatusList")
private WebElement ForecastStatusList;

@SearchWith (inPage = PR2001Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ForecastStatusSelectAllLink")
private WebElement ForecastStatusSelectAllLink;

@SearchWith (inPage = PR2001Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GroupByList")
private WebElement GroupByList;

@SearchWith (inPage = PR2001Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FinishButton")
private WebElement FinishButton;

@SearchWith (inPage = PR2001Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Report_LegalFooterLabel")
private WebElement Report_LegalFooterLabel;

@SearchWith (inPage = PR2001Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Report_PR2003BySchoolLink")
private WebElement Report_PR2003BySchoolLink;

@SearchWith (inPage = PR2001Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Report_PR2003ByBirthYearLink")
private WebElement Report_PR2003ByBirthYearLink;

@SearchWith (inPage = PR2001Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Report_PR2004_PR2002Link")
private WebElement Report_PR2004_PR2002Link;

public void click_TitleLabel(Properties properties){
TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TitleLabel).click(TitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TitleLabel(){
return TitleLabel.getText();
}

public void assertText_TitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, TitleLabel.getText());
}

public boolean verifyText_TitleLabel(String expectedValue){
if(TitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TitleLabel(String attributeName, String expectedValue){
if(TitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TitleLabel(WebDriver driver, Properties properties){
if (getElement_TitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2001Page.PAGE, "TitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TitleLabel(driver, properties)==null) return null;
}
TitleLabel.isDisplayed();
return TitleLabel;
}

public WebElement verifyEnabled_TitleLabel(Properties properties) throws Exception {
try{
TitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TitleLabel.isEnabled()) {
throw new Exception("TitleLabel is not Enabled");
}
return TitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2001Page.PAGE, "TitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TitleLabel).perform();
TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SchoolBoardList(String attributeName, String expectedValue){
if(SchoolBoardList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SchoolBoardList(WebDriver driver, Properties properties){
if (getElement_SchoolBoardList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2001Page.PAGE, "SchoolBoardList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SchoolBoardList(driver, properties)==null) return null;
}
SchoolBoardList.isDisplayed();
return SchoolBoardList;
}

public WebElement verifyEnabled_SchoolBoardList(Properties properties) throws Exception {
try{
SchoolBoardList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SchoolBoardList.isEnabled()) {
throw new Exception("SchoolBoardList is not Enabled");
}
return SchoolBoardList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SchoolBoardList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2001Page.PAGE, "SchoolBoardList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SchoolBoardList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = SchoolBoardList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_SchoolBoardList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = SchoolBoardList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SchoolBoardSelectAllLink(Properties properties){
SchoolBoardSelectAllLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SchoolBoardSelectAllLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SchoolBoardSelectAllLink).click(SchoolBoardSelectAllLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SchoolBoardSelectAllLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SchoolBoardSelectAllLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SchoolBoardSelectAllLink(){
return SchoolBoardSelectAllLink.getText();
}

public void assertText_SchoolBoardSelectAllLink(String expectedValue){
Assert.assertEquals(expectedValue, SchoolBoardSelectAllLink.getText());
}

public boolean verifyText_SchoolBoardSelectAllLink(String expectedValue){
if(SchoolBoardSelectAllLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SchoolBoardSelectAllLink(String attributeName, String expectedValue){
if(SchoolBoardSelectAllLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SchoolBoardSelectAllLink(WebDriver driver, Properties properties){
if (getElement_SchoolBoardSelectAllLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2001Page.PAGE, "SchoolBoardSelectAllLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SchoolBoardSelectAllLink(driver, properties)==null) return null;
}
SchoolBoardSelectAllLink.isDisplayed();
return SchoolBoardSelectAllLink;
}

public WebElement verifyEnabled_SchoolBoardSelectAllLink(Properties properties) throws Exception {
try{
SchoolBoardSelectAllLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SchoolBoardSelectAllLink.isEnabled()) {
throw new Exception("SchoolBoardSelectAllLink is not Enabled");
}
return SchoolBoardSelectAllLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SchoolBoardSelectAllLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2001Page.PAGE, "SchoolBoardSelectAllLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SchoolBoardSelectAllLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SchoolBoardSelectAllLink).perform();
SchoolBoardSelectAllLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenderList(String attributeName, String expectedValue){
if(GenderList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenderList(WebDriver driver, Properties properties){
if (getElement_GenderList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2001Page.PAGE, "GenderList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenderList(driver, properties)==null) return null;
}
GenderList.isDisplayed();
return GenderList;
}

public WebElement verifyEnabled_GenderList(Properties properties) throws Exception {
try{
GenderList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenderList.isEnabled()) {
throw new Exception("GenderList is not Enabled");
}
return GenderList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenderList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2001Page.PAGE, "GenderList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GenderList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = GenderList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_GenderList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = GenderList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderSelectAllLink(Properties properties){
GenderSelectAllLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderSelectAllLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenderSelectAllLink).click(GenderSelectAllLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderSelectAllLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenderSelectAllLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_GenderSelectAllLink(){
return GenderSelectAllLink.getText();
}

public void assertText_GenderSelectAllLink(String expectedValue){
Assert.assertEquals(expectedValue, GenderSelectAllLink.getText());
}

public boolean verifyText_GenderSelectAllLink(String expectedValue){
if(GenderSelectAllLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GenderSelectAllLink(String attributeName, String expectedValue){
if(GenderSelectAllLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenderSelectAllLink(WebDriver driver, Properties properties){
if (getElement_GenderSelectAllLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2001Page.PAGE, "GenderSelectAllLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenderSelectAllLink(driver, properties)==null) return null;
}
GenderSelectAllLink.isDisplayed();
return GenderSelectAllLink;
}

public WebElement verifyEnabled_GenderSelectAllLink(Properties properties) throws Exception {
try{
GenderSelectAllLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenderSelectAllLink.isEnabled()) {
throw new Exception("GenderSelectAllLink is not Enabled");
}
return GenderSelectAllLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenderSelectAllLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2001Page.PAGE, "GenderSelectAllLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GenderSelectAllLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenderSelectAllLink).perform();
GenderSelectAllLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DateofBirthFromTextBox(String expectedValue, long millis) throws Exception {
DateofBirthFromTextBox.clear();
if(expectedValue.trim().length()>0){
DateofBirthFromTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateofBirthFromTextBox(Properties properties){
DateofBirthFromTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateofBirthFromTextBox(Properties properties){
DateofBirthFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateofBirthFromTextBox(){
return DateofBirthFromTextBox.getAttribute("value");
}

public void assertText_DateofBirthFromTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateofBirthFromTextBox.getText());
}

public boolean verifyText_DateofBirthFromTextBox(String expectedValue){
if(DateofBirthFromTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateofBirthFromTextBox(String attributeName, String expectedValue){
if(DateofBirthFromTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateofBirthFromTextBox(WebDriver driver, Properties properties){
if (getElement_DateofBirthFromTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2001Page.PAGE, "DateofBirthFromTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateofBirthFromTextBox(driver, properties)==null) return null;
}
DateofBirthFromTextBox.isDisplayed();
return DateofBirthFromTextBox;
}

public WebElement verifyEnabled_DateofBirthFromTextBox(Properties properties) throws Exception {
try{
DateofBirthFromTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateofBirthFromTextBox.isEnabled()) {
throw new Exception("DateofBirthFromTextBox is not Enabled");
}
return DateofBirthFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateofBirthFromTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2001Page.PAGE, "DateofBirthFromTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateofBirthFromTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateofBirthFromTextBox).perform();
DateofBirthFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DateofBirthFromHidenTextBox(String expectedValue, long millis) throws Exception {
DateofBirthFromHidenTextBox.clear();
if(expectedValue.trim().length()>0){
DateofBirthFromHidenTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateofBirthFromHidenTextBox(Properties properties){
DateofBirthFromHidenTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateofBirthFromHidenTextBox(Properties properties){
DateofBirthFromHidenTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateofBirthFromHidenTextBox(){
return DateofBirthFromHidenTextBox.getAttribute("value");
}

public void assertText_DateofBirthFromHidenTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateofBirthFromHidenTextBox.getText());
}

public boolean verifyText_DateofBirthFromHidenTextBox(String expectedValue){
if(DateofBirthFromHidenTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateofBirthFromHidenTextBox(String attributeName, String expectedValue){
if(DateofBirthFromHidenTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateofBirthFromHidenTextBox(WebDriver driver, Properties properties){
if (getElement_DateofBirthFromHidenTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2001Page.PAGE, "DateofBirthFromHidenTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateofBirthFromHidenTextBox(driver, properties)==null) return null;
}
DateofBirthFromHidenTextBox.isDisplayed();
return DateofBirthFromHidenTextBox;
}

public WebElement verifyEnabled_DateofBirthFromHidenTextBox(Properties properties) throws Exception {
try{
DateofBirthFromHidenTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateofBirthFromHidenTextBox.isEnabled()) {
throw new Exception("DateofBirthFromHidenTextBox is not Enabled");
}
return DateofBirthFromHidenTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateofBirthFromHidenTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2001Page.PAGE, "DateofBirthFromHidenTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateofBirthFromHidenTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateofBirthFromHidenTextBox).perform();
DateofBirthFromHidenTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DateofBirthToTextBox(String expectedValue, long millis) throws Exception {
DateofBirthToTextBox.clear();
if(expectedValue.trim().length()>0){
DateofBirthToTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateofBirthToTextBox(Properties properties){
DateofBirthToTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateofBirthToTextBox(Properties properties){
DateofBirthToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateofBirthToTextBox(){
return DateofBirthToTextBox.getAttribute("value");
}

public void assertText_DateofBirthToTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateofBirthToTextBox.getText());
}

public boolean verifyText_DateofBirthToTextBox(String expectedValue){
if(DateofBirthToTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateofBirthToTextBox(String attributeName, String expectedValue){
if(DateofBirthToTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateofBirthToTextBox(WebDriver driver, Properties properties){
if (getElement_DateofBirthToTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2001Page.PAGE, "DateofBirthToTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateofBirthToTextBox(driver, properties)==null) return null;
}
DateofBirthToTextBox.isDisplayed();
return DateofBirthToTextBox;
}

public WebElement verifyEnabled_DateofBirthToTextBox(Properties properties) throws Exception {
try{
DateofBirthToTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateofBirthToTextBox.isEnabled()) {
throw new Exception("DateofBirthToTextBox is not Enabled");
}
return DateofBirthToTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateofBirthToTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2001Page.PAGE, "DateofBirthToTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateofBirthToTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateofBirthToTextBox).perform();
DateofBirthToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DateofBirthToHidenTextBox(String expectedValue, long millis) throws Exception {
DateofBirthToHidenTextBox.clear();
if(expectedValue.trim().length()>0){
DateofBirthToHidenTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateofBirthToHidenTextBox(Properties properties){
DateofBirthToHidenTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateofBirthToHidenTextBox(Properties properties){
DateofBirthToHidenTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateofBirthToHidenTextBox(){
return DateofBirthToHidenTextBox.getAttribute("value");
}

public void assertText_DateofBirthToHidenTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateofBirthToHidenTextBox.getText());
}

public boolean verifyText_DateofBirthToHidenTextBox(String expectedValue){
if(DateofBirthToHidenTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateofBirthToHidenTextBox(String attributeName, String expectedValue){
if(DateofBirthToHidenTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateofBirthToHidenTextBox(WebDriver driver, Properties properties){
if (getElement_DateofBirthToHidenTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2001Page.PAGE, "DateofBirthToHidenTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateofBirthToHidenTextBox(driver, properties)==null) return null;
}
DateofBirthToHidenTextBox.isDisplayed();
return DateofBirthToHidenTextBox;
}

public WebElement verifyEnabled_DateofBirthToHidenTextBox(Properties properties) throws Exception {
try{
DateofBirthToHidenTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateofBirthToHidenTextBox.isEnabled()) {
throw new Exception("DateofBirthToHidenTextBox is not Enabled");
}
return DateofBirthToHidenTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateofBirthToHidenTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2001Page.PAGE, "DateofBirthToHidenTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateofBirthToHidenTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateofBirthToHidenTextBox).perform();
DateofBirthToHidenTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DiseaseList(String attributeName, String expectedValue){
if(DiseaseList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DiseaseList(WebDriver driver, Properties properties){
if (getElement_DiseaseList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2001Page.PAGE, "DiseaseList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DiseaseList(driver, properties)==null) return null;
}
DiseaseList.isDisplayed();
return DiseaseList;
}

public WebElement verifyEnabled_DiseaseList(Properties properties) throws Exception {
try{
DiseaseList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DiseaseList.isEnabled()) {
throw new Exception("DiseaseList is not Enabled");
}
return DiseaseList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DiseaseList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2001Page.PAGE, "DiseaseList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DiseaseList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = DiseaseList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_DiseaseList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = DiseaseList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DiseaseSelectAllLink(Properties properties){
DiseaseSelectAllLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DiseaseSelectAllLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DiseaseSelectAllLink).click(DiseaseSelectAllLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DiseaseSelectAllLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DiseaseSelectAllLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DiseaseSelectAllLink(){
return DiseaseSelectAllLink.getText();
}

public void assertText_DiseaseSelectAllLink(String expectedValue){
Assert.assertEquals(expectedValue, DiseaseSelectAllLink.getText());
}

public boolean verifyText_DiseaseSelectAllLink(String expectedValue){
if(DiseaseSelectAllLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DiseaseSelectAllLink(String attributeName, String expectedValue){
if(DiseaseSelectAllLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DiseaseSelectAllLink(WebDriver driver, Properties properties){
if (getElement_DiseaseSelectAllLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2001Page.PAGE, "DiseaseSelectAllLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DiseaseSelectAllLink(driver, properties)==null) return null;
}
DiseaseSelectAllLink.isDisplayed();
return DiseaseSelectAllLink;
}

public WebElement verifyEnabled_DiseaseSelectAllLink(Properties properties) throws Exception {
try{
DiseaseSelectAllLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DiseaseSelectAllLink.isEnabled()) {
throw new Exception("DiseaseSelectAllLink is not Enabled");
}
return DiseaseSelectAllLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DiseaseSelectAllLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2001Page.PAGE, "DiseaseSelectAllLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DiseaseSelectAllLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DiseaseSelectAllLink).perform();
DiseaseSelectAllLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ForecastStatusList(String attributeName, String expectedValue){
if(ForecastStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ForecastStatusList(WebDriver driver, Properties properties){
if (getElement_ForecastStatusList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2001Page.PAGE, "ForecastStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ForecastStatusList(driver, properties)==null) return null;
}
ForecastStatusList.isDisplayed();
return ForecastStatusList;
}

public WebElement verifyEnabled_ForecastStatusList(Properties properties) throws Exception {
try{
ForecastStatusList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ForecastStatusList.isEnabled()) {
throw new Exception("ForecastStatusList is not Enabled");
}
return ForecastStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ForecastStatusList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2001Page.PAGE, "ForecastStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ForecastStatusList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = ForecastStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_ForecastStatusList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = ForecastStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ForecastStatusSelectAllLink(Properties properties){
ForecastStatusSelectAllLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ForecastStatusSelectAllLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ForecastStatusSelectAllLink).click(ForecastStatusSelectAllLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ForecastStatusSelectAllLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ForecastStatusSelectAllLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ForecastStatusSelectAllLink(){
return ForecastStatusSelectAllLink.getText();
}

public void assertText_ForecastStatusSelectAllLink(String expectedValue){
Assert.assertEquals(expectedValue, ForecastStatusSelectAllLink.getText());
}

public boolean verifyText_ForecastStatusSelectAllLink(String expectedValue){
if(ForecastStatusSelectAllLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ForecastStatusSelectAllLink(String attributeName, String expectedValue){
if(ForecastStatusSelectAllLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ForecastStatusSelectAllLink(WebDriver driver, Properties properties){
if (getElement_ForecastStatusSelectAllLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2001Page.PAGE, "ForecastStatusSelectAllLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ForecastStatusSelectAllLink(driver, properties)==null) return null;
}
ForecastStatusSelectAllLink.isDisplayed();
return ForecastStatusSelectAllLink;
}

public WebElement verifyEnabled_ForecastStatusSelectAllLink(Properties properties) throws Exception {
try{
ForecastStatusSelectAllLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ForecastStatusSelectAllLink.isEnabled()) {
throw new Exception("ForecastStatusSelectAllLink is not Enabled");
}
return ForecastStatusSelectAllLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ForecastStatusSelectAllLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2001Page.PAGE, "ForecastStatusSelectAllLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ForecastStatusSelectAllLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ForecastStatusSelectAllLink).perform();
ForecastStatusSelectAllLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GroupByList(String attributeName, String expectedValue){
if(GroupByList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GroupByList(WebDriver driver, Properties properties){
if (getElement_GroupByList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2001Page.PAGE, "GroupByList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GroupByList(driver, properties)==null) return null;
}
GroupByList.isDisplayed();
return GroupByList;
}

public WebElement verifyEnabled_GroupByList(Properties properties) throws Exception {
try{
GroupByList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GroupByList.isEnabled()) {
throw new Exception("GroupByList is not Enabled");
}
return GroupByList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GroupByList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2001Page.PAGE, "GroupByList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GroupByList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = GroupByList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_GroupByList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = GroupByList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FinishButton(Properties properties){
FinishButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FinishButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FinishButton).click(FinishButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FinishButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FinishButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FinishButton(String attributeName, String expectedValue){
if(FinishButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FinishButton(WebDriver driver, Properties properties){
if (getElement_FinishButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2001Page.PAGE, "FinishButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FinishButton(driver, properties)==null) return null;
}
FinishButton.isDisplayed();
return FinishButton;
}

public WebElement verifyEnabled_FinishButton(Properties properties) throws Exception {
try{
FinishButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FinishButton.isEnabled()) {
throw new Exception("FinishButton is not Enabled");
}
return FinishButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FinishButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2001Page.PAGE, "FinishButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_Report_LegalFooterLabel(Properties properties){
Report_LegalFooterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Report_LegalFooterLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Report_LegalFooterLabel).click(Report_LegalFooterLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Report_LegalFooterLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Report_LegalFooterLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Report_LegalFooterLabel(){
return Report_LegalFooterLabel.getText();
}

public void assertText_Report_LegalFooterLabel(String expectedValue){
Assert.assertEquals(expectedValue, Report_LegalFooterLabel.getText());
}

public boolean verifyText_Report_LegalFooterLabel(String expectedValue){
if(Report_LegalFooterLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Report_LegalFooterLabel(String attributeName, String expectedValue){
if(Report_LegalFooterLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Report_LegalFooterLabel(WebDriver driver, Properties properties){
if (getElement_Report_LegalFooterLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2001Page.PAGE, "Report_LegalFooterLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Report_LegalFooterLabel(driver, properties)==null) return null;
}
Report_LegalFooterLabel.isDisplayed();
return Report_LegalFooterLabel;
}

public WebElement verifyEnabled_Report_LegalFooterLabel(Properties properties) throws Exception {
try{
Report_LegalFooterLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Report_LegalFooterLabel.isEnabled()) {
throw new Exception("Report_LegalFooterLabel is not Enabled");
}
return Report_LegalFooterLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Report_LegalFooterLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2001Page.PAGE, "Report_LegalFooterLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Report_LegalFooterLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Report_LegalFooterLabel).perform();
Report_LegalFooterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Report_PR2003BySchoolLink(Properties properties){
Report_PR2003BySchoolLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Report_PR2003BySchoolLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Report_PR2003BySchoolLink).click(Report_PR2003BySchoolLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Report_PR2003BySchoolLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Report_PR2003BySchoolLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Report_PR2003BySchoolLink(){
return Report_PR2003BySchoolLink.getText();
}

public void assertText_Report_PR2003BySchoolLink(String expectedValue){
Assert.assertEquals(expectedValue, Report_PR2003BySchoolLink.getText());
}

public boolean verifyText_Report_PR2003BySchoolLink(String expectedValue){
if(Report_PR2003BySchoolLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Report_PR2003BySchoolLink(String attributeName, String expectedValue){
if(Report_PR2003BySchoolLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Report_PR2003BySchoolLink(WebDriver driver, Properties properties){
if (getElement_Report_PR2003BySchoolLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2001Page.PAGE, "Report_PR2003BySchoolLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Report_PR2003BySchoolLink(driver, properties)==null) return null;
}
Report_PR2003BySchoolLink.isDisplayed();
return Report_PR2003BySchoolLink;
}

public WebElement verifyEnabled_Report_PR2003BySchoolLink(Properties properties) throws Exception {
try{
Report_PR2003BySchoolLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Report_PR2003BySchoolLink.isEnabled()) {
throw new Exception("Report_PR2003BySchoolLink is not Enabled");
}
return Report_PR2003BySchoolLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Report_PR2003BySchoolLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2001Page.PAGE, "Report_PR2003BySchoolLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Report_PR2003BySchoolLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Report_PR2003BySchoolLink).perform();
Report_PR2003BySchoolLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Report_PR2003ByBirthYearLink(Properties properties){
Report_PR2003ByBirthYearLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Report_PR2003ByBirthYearLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Report_PR2003ByBirthYearLink).click(Report_PR2003ByBirthYearLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Report_PR2003ByBirthYearLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Report_PR2003ByBirthYearLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Report_PR2003ByBirthYearLink(){
return Report_PR2003ByBirthYearLink.getText();
}

public void assertText_Report_PR2003ByBirthYearLink(String expectedValue){
Assert.assertEquals(expectedValue, Report_PR2003ByBirthYearLink.getText());
}

public boolean verifyText_Report_PR2003ByBirthYearLink(String expectedValue){
if(Report_PR2003ByBirthYearLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Report_PR2003ByBirthYearLink(String attributeName, String expectedValue){
if(Report_PR2003ByBirthYearLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Report_PR2003ByBirthYearLink(WebDriver driver, Properties properties){
if (getElement_Report_PR2003ByBirthYearLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2001Page.PAGE, "Report_PR2003ByBirthYearLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Report_PR2003ByBirthYearLink(driver, properties)==null) return null;
}
Report_PR2003ByBirthYearLink.isDisplayed();
return Report_PR2003ByBirthYearLink;
}

public WebElement verifyEnabled_Report_PR2003ByBirthYearLink(Properties properties) throws Exception {
try{
Report_PR2003ByBirthYearLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Report_PR2003ByBirthYearLink.isEnabled()) {
throw new Exception("Report_PR2003ByBirthYearLink is not Enabled");
}
return Report_PR2003ByBirthYearLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Report_PR2003ByBirthYearLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2001Page.PAGE, "Report_PR2003ByBirthYearLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Report_PR2003ByBirthYearLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Report_PR2003ByBirthYearLink).perform();
Report_PR2003ByBirthYearLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Report_PR2004_PR2002Link(Properties properties){
Report_PR2004_PR2002Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Report_PR2004_PR2002Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Report_PR2004_PR2002Link).click(Report_PR2004_PR2002Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Report_PR2004_PR2002Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Report_PR2004_PR2002Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Report_PR2004_PR2002Link(){
return Report_PR2004_PR2002Link.getText();
}

public void assertText_Report_PR2004_PR2002Link(String expectedValue){
Assert.assertEquals(expectedValue, Report_PR2004_PR2002Link.getText());
}

public boolean verifyText_Report_PR2004_PR2002Link(String expectedValue){
if(Report_PR2004_PR2002Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Report_PR2004_PR2002Link(String attributeName, String expectedValue){
if(Report_PR2004_PR2002Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Report_PR2004_PR2002Link(WebDriver driver, Properties properties){
if (getElement_Report_PR2004_PR2002Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2001Page.PAGE, "Report_PR2004_PR2002Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Report_PR2004_PR2002Link(driver, properties)==null) return null;
}
Report_PR2004_PR2002Link.isDisplayed();
return Report_PR2004_PR2002Link;
}

public WebElement verifyEnabled_Report_PR2004_PR2002Link(Properties properties) throws Exception {
try{
Report_PR2004_PR2002Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Report_PR2004_PR2002Link.isEnabled()) {
throw new Exception("Report_PR2004_PR2002Link is not Enabled");
}
return Report_PR2004_PR2002Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Report_PR2004_PR2002Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2001Page.PAGE, "Report_PR2004_PR2002Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Report_PR2004_PR2002Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Report_PR2004_PR2002Link).perform();
Report_PR2004_PR2002Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "PR2001Page [TitleLabel]";
if (verifyPresent_TitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PR2001Page [SchoolBoardList]";
if (verifyPresent_SchoolBoardList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PR2001Page [SchoolBoardSelectAllLink]";
if (verifyPresent_SchoolBoardSelectAllLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PR2001Page [GenderList]";
if (verifyPresent_GenderList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PR2001Page [GenderSelectAllLink]";
if (verifyPresent_GenderSelectAllLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PR2001Page [DateofBirthFromTextBox]";
if (verifyPresent_DateofBirthFromTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PR2001Page [DateofBirthFromHidenTextBox]";
if (verifyPresent_DateofBirthFromHidenTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PR2001Page [DateofBirthToTextBox]";
if (verifyPresent_DateofBirthToTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PR2001Page [DateofBirthToHidenTextBox]";
if (verifyPresent_DateofBirthToHidenTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PR2001Page [DiseaseList]";
if (verifyPresent_DiseaseList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PR2001Page [DiseaseSelectAllLink]";
if (verifyPresent_DiseaseSelectAllLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PR2001Page [ForecastStatusList]";
if (verifyPresent_ForecastStatusList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PR2001Page [ForecastStatusSelectAllLink]";
if (verifyPresent_ForecastStatusSelectAllLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PR2001Page [GroupByList]";
if (verifyPresent_GroupByList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PR2001Page [FinishButton]";
if (verifyPresent_FinishButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
