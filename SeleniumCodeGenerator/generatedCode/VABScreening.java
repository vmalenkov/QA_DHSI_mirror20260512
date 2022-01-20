package pageObjects.CPP;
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

public class VABScreening extends  pageObjects.BasePage {

public static final String PAGE = "CPP.VABScreening";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CPP.json";

@SearchWith (inPage = VABScreening.PAGE, locatorsFile = ObjectRepositoryJSON, name = "YesRadioButton")
private WebElement YesRadioButton;

@SearchWith (inPage = VABScreening.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NoRadioButton")
private WebElement NoRadioButton;

@SearchWith (inPage = VABScreening.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HCNTextBox")
private WebElement HCNTextBox;

@SearchWith (inPage = VABScreening.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstDoseRadioButton")
private WebElement FirstDoseRadioButton;

@SearchWith (inPage = VABScreening.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SecondDoseRadioButton")
private WebElement SecondDoseRadioButton;

@SearchWith (inPage = VABScreening.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BoosterDoseRadioButton")
private WebElement BoosterDoseRadioButton;

@SearchWith (inPage = VABScreening.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FourthDoseRadioButton")
private WebElement FourthDoseRadioButton;

@SearchWith (inPage = VABScreening.PAGE, locatorsFile = ObjectRepositoryJSON, name = "YearTextBox")
private WebElement YearTextBox;

@SearchWith (inPage = VABScreening.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MonthTextBox")
private WebElement MonthTextBox;

@SearchWith (inPage = VABScreening.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DayTextBox")
private WebElement DayTextBox;

@SearchWith (inPage = VABScreening.PAGE, locatorsFile = ObjectRepositoryJSON, name = "mRNAAdultsRadioButton")
private WebElement mRNAAdultsRadioButton;

@SearchWith (inPage = VABScreening.PAGE, locatorsFile = ObjectRepositoryJSON, name = "mRNAChildrenRadioButton")
private WebElement mRNAChildrenRadioButton;

@SearchWith (inPage = VABScreening.PAGE, locatorsFile = ObjectRepositoryJSON, name = "mRNAPfizerRadioButton")
private WebElement mRNAPfizerRadioButton;

@SearchWith (inPage = VABScreening.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PICTextBox")
private WebElement PICTextBox;

@SearchWith (inPage = VABScreening.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EventIDTextBox")
private WebElement EventIDTextBox;

@SearchWith (inPage = VABScreening.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContinueButton")
private WebElement ContinueButton;

public boolean verifyAttribute_YesRadioButton(String attributeName, String expectedValue){
if(YesRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_YesRadioButton(WebDriver driver, Properties properties){
if (getElement_YesRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABScreening.PAGE, "YesRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_YesRadioButton(driver, properties)==null) return null;
}
YesRadioButton.isDisplayed();
return YesRadioButton;
}

public WebElement verifyEnabled_YesRadioButton(Properties properties) throws Exception {
try{
YesRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!YesRadioButton.isEnabled()) {
throw new Exception("YesRadioButton is not Enabled");
}
return YesRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_YesRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABScreening.PAGE, "YesRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_YesRadioButton(Properties properties){
if(!YesRadioButton.isSelected()){
YesRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_YesRadioButton(){
return YesRadioButton.isSelected();
}

public boolean verifyAttribute_NoRadioButton(String attributeName, String expectedValue){
if(NoRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NoRadioButton(WebDriver driver, Properties properties){
if (getElement_NoRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABScreening.PAGE, "NoRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NoRadioButton(driver, properties)==null) return null;
}
NoRadioButton.isDisplayed();
return NoRadioButton;
}

public WebElement verifyEnabled_NoRadioButton(Properties properties) throws Exception {
try{
NoRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NoRadioButton.isEnabled()) {
throw new Exception("NoRadioButton is not Enabled");
}
return NoRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NoRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABScreening.PAGE, "NoRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_NoRadioButton(Properties properties){
if(!NoRadioButton.isSelected()){
NoRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_NoRadioButton(){
return NoRadioButton.isSelected();
}

public void fill_HCNTextBox(String expectedValue, long millis) throws Exception {
HCNTextBox.clear();
if(expectedValue.trim().length()>0){
HCNTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HCNTextBox(Properties properties){
HCNTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HCNTextBox(Properties properties){
HCNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HCNTextBox(){
return HCNTextBox.getAttribute("value");
}

public void assertText_HCNTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HCNTextBox.getText());
}

public boolean verifyText_HCNTextBox(String expectedValue){
if(HCNTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HCNTextBox(String attributeName, String expectedValue){
if(HCNTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HCNTextBox(WebDriver driver, Properties properties){
if (getElement_HCNTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABScreening.PAGE, "HCNTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HCNTextBox(driver, properties)==null) return null;
}
HCNTextBox.isDisplayed();
return HCNTextBox;
}

public WebElement verifyEnabled_HCNTextBox(Properties properties) throws Exception {
try{
HCNTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HCNTextBox.isEnabled()) {
throw new Exception("HCNTextBox is not Enabled");
}
return HCNTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HCNTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABScreening.PAGE, "HCNTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HCNTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HCNTextBox).perform();
HCNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FirstDoseRadioButton(String attributeName, String expectedValue){
if(FirstDoseRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstDoseRadioButton(WebDriver driver, Properties properties){
if (getElement_FirstDoseRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABScreening.PAGE, "FirstDoseRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FirstDoseRadioButton(driver, properties)==null) return null;
}
FirstDoseRadioButton.isDisplayed();
return FirstDoseRadioButton;
}

public WebElement verifyEnabled_FirstDoseRadioButton(Properties properties) throws Exception {
try{
FirstDoseRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FirstDoseRadioButton.isEnabled()) {
throw new Exception("FirstDoseRadioButton is not Enabled");
}
return FirstDoseRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstDoseRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABScreening.PAGE, "FirstDoseRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_FirstDoseRadioButton(Properties properties){
if(!FirstDoseRadioButton.isSelected()){
FirstDoseRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_FirstDoseRadioButton(){
return FirstDoseRadioButton.isSelected();
}

public boolean verifyAttribute_SecondDoseRadioButton(String attributeName, String expectedValue){
if(SecondDoseRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SecondDoseRadioButton(WebDriver driver, Properties properties){
if (getElement_SecondDoseRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABScreening.PAGE, "SecondDoseRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SecondDoseRadioButton(driver, properties)==null) return null;
}
SecondDoseRadioButton.isDisplayed();
return SecondDoseRadioButton;
}

public WebElement verifyEnabled_SecondDoseRadioButton(Properties properties) throws Exception {
try{
SecondDoseRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SecondDoseRadioButton.isEnabled()) {
throw new Exception("SecondDoseRadioButton is not Enabled");
}
return SecondDoseRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SecondDoseRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABScreening.PAGE, "SecondDoseRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SecondDoseRadioButton(Properties properties){
if(!SecondDoseRadioButton.isSelected()){
SecondDoseRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SecondDoseRadioButton(){
return SecondDoseRadioButton.isSelected();
}

public boolean verifyAttribute_BoosterDoseRadioButton(String attributeName, String expectedValue){
if(BoosterDoseRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BoosterDoseRadioButton(WebDriver driver, Properties properties){
if (getElement_BoosterDoseRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABScreening.PAGE, "BoosterDoseRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BoosterDoseRadioButton(driver, properties)==null) return null;
}
BoosterDoseRadioButton.isDisplayed();
return BoosterDoseRadioButton;
}

public WebElement verifyEnabled_BoosterDoseRadioButton(Properties properties) throws Exception {
try{
BoosterDoseRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BoosterDoseRadioButton.isEnabled()) {
throw new Exception("BoosterDoseRadioButton is not Enabled");
}
return BoosterDoseRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BoosterDoseRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABScreening.PAGE, "BoosterDoseRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_BoosterDoseRadioButton(Properties properties){
if(!BoosterDoseRadioButton.isSelected()){
BoosterDoseRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_BoosterDoseRadioButton(){
return BoosterDoseRadioButton.isSelected();
}

public boolean verifyAttribute_FourthDoseRadioButton(String attributeName, String expectedValue){
if(FourthDoseRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FourthDoseRadioButton(WebDriver driver, Properties properties){
if (getElement_FourthDoseRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABScreening.PAGE, "FourthDoseRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FourthDoseRadioButton(driver, properties)==null) return null;
}
FourthDoseRadioButton.isDisplayed();
return FourthDoseRadioButton;
}

public WebElement verifyEnabled_FourthDoseRadioButton(Properties properties) throws Exception {
try{
FourthDoseRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FourthDoseRadioButton.isEnabled()) {
throw new Exception("FourthDoseRadioButton is not Enabled");
}
return FourthDoseRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FourthDoseRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABScreening.PAGE, "FourthDoseRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_FourthDoseRadioButton(Properties properties){
if(!FourthDoseRadioButton.isSelected()){
FourthDoseRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_FourthDoseRadioButton(){
return FourthDoseRadioButton.isSelected();
}

public void fill_YearTextBox(String expectedValue, long millis) throws Exception {
YearTextBox.clear();
if(expectedValue.trim().length()>0){
YearTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_YearTextBox(Properties properties){
YearTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_YearTextBox(Properties properties){
YearTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_YearTextBox(){
return YearTextBox.getAttribute("value");
}

public void assertText_YearTextBox(String expectedValue){
Assert.assertEquals(expectedValue, YearTextBox.getText());
}

public boolean verifyText_YearTextBox(String expectedValue){
if(YearTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_YearTextBox(String attributeName, String expectedValue){
if(YearTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_YearTextBox(WebDriver driver, Properties properties){
if (getElement_YearTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABScreening.PAGE, "YearTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_YearTextBox(driver, properties)==null) return null;
}
YearTextBox.isDisplayed();
return YearTextBox;
}

public WebElement verifyEnabled_YearTextBox(Properties properties) throws Exception {
try{
YearTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!YearTextBox.isEnabled()) {
throw new Exception("YearTextBox is not Enabled");
}
return YearTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_YearTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABScreening.PAGE, "YearTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_YearTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(YearTextBox).perform();
YearTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_MonthTextBox(String expectedValue, long millis) throws Exception {
MonthTextBox.clear();
if(expectedValue.trim().length()>0){
MonthTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_MonthTextBox(Properties properties){
MonthTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MonthTextBox(Properties properties){
MonthTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MonthTextBox(){
return MonthTextBox.getAttribute("value");
}

public void assertText_MonthTextBox(String expectedValue){
Assert.assertEquals(expectedValue, MonthTextBox.getText());
}

public boolean verifyText_MonthTextBox(String expectedValue){
if(MonthTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MonthTextBox(String attributeName, String expectedValue){
if(MonthTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MonthTextBox(WebDriver driver, Properties properties){
if (getElement_MonthTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABScreening.PAGE, "MonthTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MonthTextBox(driver, properties)==null) return null;
}
MonthTextBox.isDisplayed();
return MonthTextBox;
}

public WebElement verifyEnabled_MonthTextBox(Properties properties) throws Exception {
try{
MonthTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MonthTextBox.isEnabled()) {
throw new Exception("MonthTextBox is not Enabled");
}
return MonthTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MonthTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABScreening.PAGE, "MonthTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MonthTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MonthTextBox).perform();
MonthTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DayTextBox(String expectedValue, long millis) throws Exception {
DayTextBox.clear();
if(expectedValue.trim().length()>0){
DayTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DayTextBox(Properties properties){
DayTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DayTextBox(Properties properties){
DayTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DayTextBox(){
return DayTextBox.getAttribute("value");
}

public void assertText_DayTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DayTextBox.getText());
}

public boolean verifyText_DayTextBox(String expectedValue){
if(DayTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DayTextBox(String attributeName, String expectedValue){
if(DayTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DayTextBox(WebDriver driver, Properties properties){
if (getElement_DayTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABScreening.PAGE, "DayTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DayTextBox(driver, properties)==null) return null;
}
DayTextBox.isDisplayed();
return DayTextBox;
}

public WebElement verifyEnabled_DayTextBox(Properties properties) throws Exception {
try{
DayTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DayTextBox.isEnabled()) {
throw new Exception("DayTextBox is not Enabled");
}
return DayTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DayTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABScreening.PAGE, "DayTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DayTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DayTextBox).perform();
DayTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_mRNAAdultsRadioButton(String attributeName, String expectedValue){
if(mRNAAdultsRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_mRNAAdultsRadioButton(WebDriver driver, Properties properties){
if (getElement_mRNAAdultsRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABScreening.PAGE, "mRNAAdultsRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_mRNAAdultsRadioButton(driver, properties)==null) return null;
}
mRNAAdultsRadioButton.isDisplayed();
return mRNAAdultsRadioButton;
}

public WebElement verifyEnabled_mRNAAdultsRadioButton(Properties properties) throws Exception {
try{
mRNAAdultsRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!mRNAAdultsRadioButton.isEnabled()) {
throw new Exception("mRNAAdultsRadioButton is not Enabled");
}
return mRNAAdultsRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_mRNAAdultsRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABScreening.PAGE, "mRNAAdultsRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_mRNAAdultsRadioButton(Properties properties){
if(!mRNAAdultsRadioButton.isSelected()){
mRNAAdultsRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_mRNAAdultsRadioButton(){
return mRNAAdultsRadioButton.isSelected();
}

public boolean verifyAttribute_mRNAChildrenRadioButton(String attributeName, String expectedValue){
if(mRNAChildrenRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_mRNAChildrenRadioButton(WebDriver driver, Properties properties){
if (getElement_mRNAChildrenRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABScreening.PAGE, "mRNAChildrenRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_mRNAChildrenRadioButton(driver, properties)==null) return null;
}
mRNAChildrenRadioButton.isDisplayed();
return mRNAChildrenRadioButton;
}

public WebElement verifyEnabled_mRNAChildrenRadioButton(Properties properties) throws Exception {
try{
mRNAChildrenRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!mRNAChildrenRadioButton.isEnabled()) {
throw new Exception("mRNAChildrenRadioButton is not Enabled");
}
return mRNAChildrenRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_mRNAChildrenRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABScreening.PAGE, "mRNAChildrenRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_mRNAChildrenRadioButton(Properties properties){
if(!mRNAChildrenRadioButton.isSelected()){
mRNAChildrenRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_mRNAChildrenRadioButton(){
return mRNAChildrenRadioButton.isSelected();
}

public boolean verifyAttribute_mRNAPfizerRadioButton(String attributeName, String expectedValue){
if(mRNAPfizerRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_mRNAPfizerRadioButton(WebDriver driver, Properties properties){
if (getElement_mRNAPfizerRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABScreening.PAGE, "mRNAPfizerRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_mRNAPfizerRadioButton(driver, properties)==null) return null;
}
mRNAPfizerRadioButton.isDisplayed();
return mRNAPfizerRadioButton;
}

public WebElement verifyEnabled_mRNAPfizerRadioButton(Properties properties) throws Exception {
try{
mRNAPfizerRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!mRNAPfizerRadioButton.isEnabled()) {
throw new Exception("mRNAPfizerRadioButton is not Enabled");
}
return mRNAPfizerRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_mRNAPfizerRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABScreening.PAGE, "mRNAPfizerRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_mRNAPfizerRadioButton(Properties properties){
if(!mRNAPfizerRadioButton.isSelected()){
mRNAPfizerRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_mRNAPfizerRadioButton(){
return mRNAPfizerRadioButton.isSelected();
}

public void fill_PICTextBox(String expectedValue, long millis) throws Exception {
PICTextBox.clear();
if(expectedValue.trim().length()>0){
PICTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PICTextBox(Properties properties){
PICTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PICTextBox(Properties properties){
PICTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PICTextBox(){
return PICTextBox.getAttribute("value");
}

public void assertText_PICTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PICTextBox.getText());
}

public boolean verifyText_PICTextBox(String expectedValue){
if(PICTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PICTextBox(String attributeName, String expectedValue){
if(PICTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PICTextBox(WebDriver driver, Properties properties){
if (getElement_PICTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABScreening.PAGE, "PICTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PICTextBox(driver, properties)==null) return null;
}
PICTextBox.isDisplayed();
return PICTextBox;
}

public WebElement verifyEnabled_PICTextBox(Properties properties) throws Exception {
try{
PICTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PICTextBox.isEnabled()) {
throw new Exception("PICTextBox is not Enabled");
}
return PICTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PICTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABScreening.PAGE, "PICTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PICTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PICTextBox).perform();
PICTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_EventIDTextBox(String expectedValue, long millis) throws Exception {
EventIDTextBox.clear();
if(expectedValue.trim().length()>0){
EventIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EventIDTextBox(Properties properties){
EventIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventIDTextBox(Properties properties){
EventIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EventIDTextBox(){
return EventIDTextBox.getAttribute("value");
}

public void assertText_EventIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EventIDTextBox.getText());
}

public boolean verifyText_EventIDTextBox(String expectedValue){
if(EventIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EventIDTextBox(String attributeName, String expectedValue){
if(EventIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EventIDTextBox(WebDriver driver, Properties properties){
if (getElement_EventIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABScreening.PAGE, "EventIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EventIDTextBox(driver, properties)==null) return null;
}
EventIDTextBox.isDisplayed();
return EventIDTextBox;
}

public WebElement verifyEnabled_EventIDTextBox(Properties properties) throws Exception {
try{
EventIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EventIDTextBox.isEnabled()) {
throw new Exception("EventIDTextBox is not Enabled");
}
return EventIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABScreening.PAGE, "EventIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventIDTextBox).perform();
EventIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueButton(Properties properties){
ContinueButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContinueButton).click(ContinueButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContinueButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ContinueButton(String attributeName, String expectedValue){
if(ContinueButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContinueButton(WebDriver driver, Properties properties){
if (getElement_ContinueButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VABScreening.PAGE, "ContinueButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContinueButton(driver, properties)==null) return null;
}
ContinueButton.isDisplayed();
return ContinueButton;
}

public WebElement verifyEnabled_ContinueButton(Properties properties) throws Exception {
try{
ContinueButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContinueButton.isEnabled()) {
throw new Exception("ContinueButton is not Enabled");
}
return ContinueButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContinueButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VABScreening.PAGE, "ContinueButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "VABScreening [YesRadioButton]";
if (verifyPresent_YesRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABScreening [NoRadioButton]";
if (verifyPresent_NoRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABScreening [HCNTextBox]";
if (verifyPresent_HCNTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABScreening [FirstDoseRadioButton]";
if (verifyPresent_FirstDoseRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABScreening [SecondDoseRadioButton]";
if (verifyPresent_SecondDoseRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABScreening [BoosterDoseRadioButton]";
if (verifyPresent_BoosterDoseRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABScreening [FourthDoseRadioButton]";
if (verifyPresent_FourthDoseRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABScreening [YearTextBox]";
if (verifyPresent_YearTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABScreening [MonthTextBox]";
if (verifyPresent_MonthTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABScreening [DayTextBox]";
if (verifyPresent_DayTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABScreening [mRNAAdultsRadioButton]";
if (verifyPresent_mRNAAdultsRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABScreening [mRNAChildrenRadioButton]";
if (verifyPresent_mRNAChildrenRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABScreening [mRNAPfizerRadioButton]";
if (verifyPresent_mRNAPfizerRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABScreening [PICTextBox]";
if (verifyPresent_PICTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABScreening [EventIDTextBox]";
if (verifyPresent_EventIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VABScreening [ContinueButton]";
if (verifyPresent_ContinueButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
