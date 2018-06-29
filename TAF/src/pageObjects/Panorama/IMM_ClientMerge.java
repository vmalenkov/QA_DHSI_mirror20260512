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

public class IMM_ClientMerge extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.IMM_ClientMerge";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientMergeLabel")
private WebElement ClientMergeLabel;
private String defaultvalue_ClientMergeLabel = "Client Merge                                 ";
public String defaultvalue_ClientMergeLabel (){
return defaultvalue_ClientMergeLabel;
}


@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PotentialMatchLabel")
private WebElement PotentialMatchLabel;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectMatchRadioButton")
private WebElement SelectMatchRadioButton;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CompareDemoButton")
private WebElement CompareDemoButton;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CompareDemoLabel")
private WebElement CompareDemoLabel;
private String defaultvalue_CompareDemoLabel = "Compare Matching Client Demographics                                 ";
public String defaultvalue_CompareDemoLabel (){
return defaultvalue_CompareDemoLabel;
}


@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DestClientIDLabel")
private WebElement DestClientIDLabel;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MergeClientIDLabel")
private WebElement MergeClientIDLabel;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreMergeReportDesDropDown")
private WebElement PreMergeReportDesDropDown;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreMergeReportDesLabel")
private WebElement PreMergeReportDesLabel;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewPreMergeReportDesButton")
private WebElement ViewPreMergeReportDesButton;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreMergeReportMergDropDown")
private WebElement PreMergeReportMergDropDown;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreMergeReportMergLabel")
private WebElement PreMergeReportMergLabel;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewPreMergeReportMergButton")
private WebElement ViewPreMergeReportMergButton;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CommentTextBox")
private WebElement CommentTextBox;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StartMergeButton")
private WebElement StartMergeButton;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MergeStartedLabel")
private WebElement MergeStartedLabel;
private String defaultvalue_MergeStartedLabel = "Merge has started";
public String defaultvalue_MergeStartedLabel (){
return defaultvalue_MergeStartedLabel;
}


@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AttachPreMergeReportDesDropDown")
private WebElement AttachPreMergeReportDesDropDown;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AttachPreMergeReportDesLabel")
private WebElement AttachPreMergeReportDesLabel;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AttachPreMergeReportDesButton")
private WebElement AttachPreMergeReportDesButton;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreMergeReportAttachedDesLabel")
private WebElement PreMergeReportAttachedDesLabel;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AttachPreMergeReportMergDropDown")
private WebElement AttachPreMergeReportMergDropDown;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AttachPreMergeReportMergLabel")
private WebElement AttachPreMergeReportMergLabel;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AttachPreMergeReportMergButton")
private WebElement AttachPreMergeReportMergButton;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreMergeReportAttachedMergLabel")
private WebElement PreMergeReportAttachedMergLabel;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreviewMergeButton")
private WebElement PreviewMergeButton;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreviewDestinationClientLabel")
private WebElement PreviewDestinationClientLabel;
private String defaultvalue_PreviewDestinationClientLabel = "Preview Destination Client";
public String defaultvalue_PreviewDestinationClientLabel (){
return defaultvalue_PreviewDestinationClientLabel;
}


@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitMergeButton")
private WebElement SubmitMergeButton;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MergeSubmittedLabel")
private WebElement MergeSubmittedLabel;
private String defaultvalue_MergeSubmittedLabel = "Submitted";
public String defaultvalue_MergeSubmittedLabel (){
return defaultvalue_MergeSubmittedLabel;
}


@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CompleteMergeButton")
private WebElement CompleteMergeButton;

@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MergeCompletedLabel")
private WebElement MergeCompletedLabel;
private String defaultvalue_MergeCompletedLabel = "Merge has been completed";
public String defaultvalue_MergeCompletedLabel (){
return defaultvalue_MergeCompletedLabel;
}


@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResolvedClientLabel")
private WebElement ResolvedClientLabel;
private String defaultvalue_ResolvedClientLabel = "Resolved Client Matches";
public String defaultvalue_ResolvedClientLabel (){
return defaultvalue_ResolvedClientLabel;
}


@SearchWith (inPage = IMM_ClientMerge.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResolvedClientNameLabel")
private WebElement ResolvedClientNameLabel;

public void click_ClientMergeLabel(){
ClientMergeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientMergeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientMergeLabel).click(ClientMergeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientMergeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientMergeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ClientMergeLabel(){
return ClientMergeLabel.getText();
}

public void assertText_ClientMergeLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientMergeLabel.getText());
}

public boolean verifyText_ClientMergeLabel(String expectedValue){
if(ClientMergeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientMergeLabel(String attributeName, String expectedValue){
if(ClientMergeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientMergeLabel(){
if (getElement_ClientMergeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientMergeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientMergeLabel()==null) return null;
}
ClientMergeLabel.isDisplayed();
return ClientMergeLabel;
}

public WebElement verifyEnabled_ClientMergeLabel() throws Exception {
try{
ClientMergeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientMergeLabel.isEnabled()) {
throw new Exception("ClientMergeLabel is not Enabled");
}
return ClientMergeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientMergeLabel(){
try{
return waitForObject(this.PAGE, "ClientMergeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientMergeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientMergeLabel).perform();
ClientMergeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PotentialMatchLabel(){
PotentialMatchLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PotentialMatchLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PotentialMatchLabel).click(PotentialMatchLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PotentialMatchLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PotentialMatchLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PotentialMatchLabel(){
return PotentialMatchLabel.getText();
}

public void assertText_PotentialMatchLabel(String expectedValue){
Assert.assertEquals(expectedValue, PotentialMatchLabel.getText());
}

public boolean verifyText_PotentialMatchLabel(String expectedValue){
if(PotentialMatchLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PotentialMatchLabel(String attributeName, String expectedValue){
if(PotentialMatchLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PotentialMatchLabel(){
if (getElement_PotentialMatchLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PotentialMatchLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PotentialMatchLabel()==null) return null;
}
PotentialMatchLabel.isDisplayed();
return PotentialMatchLabel;
}

public WebElement verifyEnabled_PotentialMatchLabel() throws Exception {
try{
PotentialMatchLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PotentialMatchLabel.isEnabled()) {
throw new Exception("PotentialMatchLabel is not Enabled");
}
return PotentialMatchLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PotentialMatchLabel(){
try{
return waitForObject(this.PAGE, "PotentialMatchLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PotentialMatchLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PotentialMatchLabel).perform();
PotentialMatchLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectMatchRadioButton(String attributeName, String expectedValue){
if(SelectMatchRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectMatchRadioButton(){
if (getElement_SelectMatchRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SelectMatchRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SelectMatchRadioButton()==null) return null;
}
SelectMatchRadioButton.isDisplayed();
return SelectMatchRadioButton;
}

public WebElement verifyEnabled_SelectMatchRadioButton() throws Exception {
try{
SelectMatchRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SelectMatchRadioButton.isEnabled()) {
throw new Exception("SelectMatchRadioButton is not Enabled");
}
return SelectMatchRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectMatchRadioButton(){
try{
return waitForObject(this.PAGE, "SelectMatchRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectMatchRadioButton(){
if(!SelectMatchRadioButton.isSelected()){
SelectMatchRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectMatchRadioButton(){
return SelectMatchRadioButton.isSelected();
}

public void click_CompareDemoButton(){
CompareDemoButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompareDemoButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CompareDemoButton).click(CompareDemoButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompareDemoButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CompareDemoButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CompareDemoButton(String attributeName, String expectedValue){
if(CompareDemoButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CompareDemoButton(){
if (getElement_CompareDemoButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CompareDemoButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CompareDemoButton()==null) return null;
}
CompareDemoButton.isDisplayed();
return CompareDemoButton;
}

public WebElement verifyEnabled_CompareDemoButton() throws Exception {
try{
CompareDemoButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CompareDemoButton.isEnabled()) {
throw new Exception("CompareDemoButton is not Enabled");
}
return CompareDemoButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CompareDemoButton(){
try{
return waitForObject(this.PAGE, "CompareDemoButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CompareDemoLabel(){
CompareDemoLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompareDemoLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CompareDemoLabel).click(CompareDemoLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompareDemoLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CompareDemoLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CompareDemoLabel(){
return CompareDemoLabel.getText();
}

public void assertText_CompareDemoLabel(String expectedValue){
Assert.assertEquals(expectedValue, CompareDemoLabel.getText());
}

public boolean verifyText_CompareDemoLabel(String expectedValue){
if(CompareDemoLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CompareDemoLabel(String attributeName, String expectedValue){
if(CompareDemoLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CompareDemoLabel(){
if (getElement_CompareDemoLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CompareDemoLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CompareDemoLabel()==null) return null;
}
CompareDemoLabel.isDisplayed();
return CompareDemoLabel;
}

public WebElement verifyEnabled_CompareDemoLabel() throws Exception {
try{
CompareDemoLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CompareDemoLabel.isEnabled()) {
throw new Exception("CompareDemoLabel is not Enabled");
}
return CompareDemoLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CompareDemoLabel(){
try{
return waitForObject(this.PAGE, "CompareDemoLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CompareDemoLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CompareDemoLabel).perform();
CompareDemoLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DestClientIDLabel(){
DestClientIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DestClientIDLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DestClientIDLabel).click(DestClientIDLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DestClientIDLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DestClientIDLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_DestClientIDLabel(){
return DestClientIDLabel.getText();
}

public void assertText_DestClientIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, DestClientIDLabel.getText());
}

public boolean verifyText_DestClientIDLabel(String expectedValue){
if(DestClientIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DestClientIDLabel(String attributeName, String expectedValue){
if(DestClientIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DestClientIDLabel(){
if (getElement_DestClientIDLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DestClientIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DestClientIDLabel()==null) return null;
}
DestClientIDLabel.isDisplayed();
return DestClientIDLabel;
}

public WebElement verifyEnabled_DestClientIDLabel() throws Exception {
try{
DestClientIDLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DestClientIDLabel.isEnabled()) {
throw new Exception("DestClientIDLabel is not Enabled");
}
return DestClientIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DestClientIDLabel(){
try{
return waitForObject(this.PAGE, "DestClientIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DestClientIDLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DestClientIDLabel).perform();
DestClientIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MergeClientIDLabel(){
MergeClientIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MergeClientIDLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MergeClientIDLabel).click(MergeClientIDLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MergeClientIDLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MergeClientIDLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_MergeClientIDLabel(){
return MergeClientIDLabel.getText();
}

public void assertText_MergeClientIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, MergeClientIDLabel.getText());
}

public boolean verifyText_MergeClientIDLabel(String expectedValue){
if(MergeClientIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MergeClientIDLabel(String attributeName, String expectedValue){
if(MergeClientIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MergeClientIDLabel(){
if (getElement_MergeClientIDLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "MergeClientIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_MergeClientIDLabel()==null) return null;
}
MergeClientIDLabel.isDisplayed();
return MergeClientIDLabel;
}

public WebElement verifyEnabled_MergeClientIDLabel() throws Exception {
try{
MergeClientIDLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!MergeClientIDLabel.isEnabled()) {
throw new Exception("MergeClientIDLabel is not Enabled");
}
return MergeClientIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MergeClientIDLabel(){
try{
return waitForObject(this.PAGE, "MergeClientIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MergeClientIDLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MergeClientIDLabel).perform();
MergeClientIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PreMergeReportDesDropDown(String attributeName, String expectedValue){
if(PreMergeReportDesDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreMergeReportDesDropDown(){
if (getElement_PreMergeReportDesDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PreMergeReportDesDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PreMergeReportDesDropDown()==null) return null;
}
PreMergeReportDesDropDown.isDisplayed();
return PreMergeReportDesDropDown;
}

public WebElement verifyEnabled_PreMergeReportDesDropDown() throws Exception {
try{
PreMergeReportDesDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PreMergeReportDesDropDown.isEnabled()) {
throw new Exception("PreMergeReportDesDropDown is not Enabled");
}
return PreMergeReportDesDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreMergeReportDesDropDown(){
try{
return waitForObject(this.PAGE, "PreMergeReportDesDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PreMergeReportDesDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (PreMergeReportDesDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_PreMergeReportDesDropDown(String inputdata){
new Select (PreMergeReportDesDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PreMergeReportDesDropDown(){
return new Select (PreMergeReportDesDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PreMergeReportDesDropDown(){
return new Select (PreMergeReportDesDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_PreMergeReportDesLabel(){
PreMergeReportDesLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PreMergeReportDesLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PreMergeReportDesLabel).click(PreMergeReportDesLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PreMergeReportDesLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PreMergeReportDesLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PreMergeReportDesLabel(){
return PreMergeReportDesLabel.getText();
}

public void assertText_PreMergeReportDesLabel(String expectedValue){
Assert.assertEquals(expectedValue, PreMergeReportDesLabel.getText());
}

public boolean verifyText_PreMergeReportDesLabel(String expectedValue){
if(PreMergeReportDesLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PreMergeReportDesLabel(String attributeName, String expectedValue){
if(PreMergeReportDesLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreMergeReportDesLabel(){
if (getElement_PreMergeReportDesLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PreMergeReportDesLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PreMergeReportDesLabel()==null) return null;
}
PreMergeReportDesLabel.isDisplayed();
return PreMergeReportDesLabel;
}

public WebElement verifyEnabled_PreMergeReportDesLabel() throws Exception {
try{
PreMergeReportDesLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PreMergeReportDesLabel.isEnabled()) {
throw new Exception("PreMergeReportDesLabel is not Enabled");
}
return PreMergeReportDesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreMergeReportDesLabel(){
try{
return waitForObject(this.PAGE, "PreMergeReportDesLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PreMergeReportDesLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PreMergeReportDesLabel).perform();
PreMergeReportDesLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewPreMergeReportDesButton(){
ViewPreMergeReportDesButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewPreMergeReportDesButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ViewPreMergeReportDesButton).click(ViewPreMergeReportDesButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewPreMergeReportDesButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewPreMergeReportDesButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewPreMergeReportDesButton(String attributeName, String expectedValue){
if(ViewPreMergeReportDesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewPreMergeReportDesButton(){
if (getElement_ViewPreMergeReportDesButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ViewPreMergeReportDesButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ViewPreMergeReportDesButton()==null) return null;
}
ViewPreMergeReportDesButton.isDisplayed();
return ViewPreMergeReportDesButton;
}

public WebElement verifyEnabled_ViewPreMergeReportDesButton() throws Exception {
try{
ViewPreMergeReportDesButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ViewPreMergeReportDesButton.isEnabled()) {
throw new Exception("ViewPreMergeReportDesButton is not Enabled");
}
return ViewPreMergeReportDesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ViewPreMergeReportDesButton(){
try{
return waitForObject(this.PAGE, "ViewPreMergeReportDesButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_PreMergeReportMergDropDown(String attributeName, String expectedValue){
if(PreMergeReportMergDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreMergeReportMergDropDown(){
if (getElement_PreMergeReportMergDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PreMergeReportMergDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PreMergeReportMergDropDown()==null) return null;
}
PreMergeReportMergDropDown.isDisplayed();
return PreMergeReportMergDropDown;
}

public WebElement verifyEnabled_PreMergeReportMergDropDown() throws Exception {
try{
PreMergeReportMergDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PreMergeReportMergDropDown.isEnabled()) {
throw new Exception("PreMergeReportMergDropDown is not Enabled");
}
return PreMergeReportMergDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreMergeReportMergDropDown(){
try{
return waitForObject(this.PAGE, "PreMergeReportMergDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PreMergeReportMergDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (PreMergeReportMergDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_PreMergeReportMergDropDown(String inputdata){
new Select (PreMergeReportMergDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PreMergeReportMergDropDown(){
return new Select (PreMergeReportMergDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PreMergeReportMergDropDown(){
return new Select (PreMergeReportMergDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_PreMergeReportMergLabel(){
PreMergeReportMergLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PreMergeReportMergLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PreMergeReportMergLabel).click(PreMergeReportMergLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PreMergeReportMergLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PreMergeReportMergLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PreMergeReportMergLabel(){
return PreMergeReportMergLabel.getText();
}

public void assertText_PreMergeReportMergLabel(String expectedValue){
Assert.assertEquals(expectedValue, PreMergeReportMergLabel.getText());
}

public boolean verifyText_PreMergeReportMergLabel(String expectedValue){
if(PreMergeReportMergLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PreMergeReportMergLabel(String attributeName, String expectedValue){
if(PreMergeReportMergLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreMergeReportMergLabel(){
if (getElement_PreMergeReportMergLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PreMergeReportMergLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PreMergeReportMergLabel()==null) return null;
}
PreMergeReportMergLabel.isDisplayed();
return PreMergeReportMergLabel;
}

public WebElement verifyEnabled_PreMergeReportMergLabel() throws Exception {
try{
PreMergeReportMergLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PreMergeReportMergLabel.isEnabled()) {
throw new Exception("PreMergeReportMergLabel is not Enabled");
}
return PreMergeReportMergLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreMergeReportMergLabel(){
try{
return waitForObject(this.PAGE, "PreMergeReportMergLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PreMergeReportMergLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PreMergeReportMergLabel).perform();
PreMergeReportMergLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewPreMergeReportMergButton(){
ViewPreMergeReportMergButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewPreMergeReportMergButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ViewPreMergeReportMergButton).click(ViewPreMergeReportMergButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewPreMergeReportMergButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewPreMergeReportMergButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewPreMergeReportMergButton(String attributeName, String expectedValue){
if(ViewPreMergeReportMergButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewPreMergeReportMergButton(){
if (getElement_ViewPreMergeReportMergButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ViewPreMergeReportMergButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ViewPreMergeReportMergButton()==null) return null;
}
ViewPreMergeReportMergButton.isDisplayed();
return ViewPreMergeReportMergButton;
}

public WebElement verifyEnabled_ViewPreMergeReportMergButton() throws Exception {
try{
ViewPreMergeReportMergButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ViewPreMergeReportMergButton.isEnabled()) {
throw new Exception("ViewPreMergeReportMergButton is not Enabled");
}
return ViewPreMergeReportMergButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ViewPreMergeReportMergButton(){
try{
return waitForObject(this.PAGE, "ViewPreMergeReportMergButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_CommentTextBox(String expectedValue, long millis) throws Exception {
CommentTextBox.clear();
if(expectedValue.trim().length()>0){
CommentTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CommentTextBox(){
CommentTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CommentTextBox(){
CommentTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CommentTextBox(){
return CommentTextBox.getAttribute("value");
}

public void assertText_CommentTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CommentTextBox.getText());
}

public boolean verifyText_CommentTextBox(String expectedValue){
if(CommentTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CommentTextBox(String attributeName, String expectedValue){
if(CommentTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CommentTextBox(){
if (getElement_CommentTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CommentTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CommentTextBox()==null) return null;
}
CommentTextBox.isDisplayed();
return CommentTextBox;
}

public WebElement verifyEnabled_CommentTextBox() throws Exception {
try{
CommentTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CommentTextBox.isEnabled()) {
throw new Exception("CommentTextBox is not Enabled");
}
return CommentTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CommentTextBox(){
try{
return waitForObject(this.PAGE, "CommentTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CommentTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CommentTextBox).perform();
CommentTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StartMergeButton(){
StartMergeButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StartMergeButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StartMergeButton).click(StartMergeButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StartMergeButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StartMergeButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_StartMergeButton(String attributeName, String expectedValue){
if(StartMergeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StartMergeButton(){
if (getElement_StartMergeButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "StartMergeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_StartMergeButton()==null) return null;
}
StartMergeButton.isDisplayed();
return StartMergeButton;
}

public WebElement verifyEnabled_StartMergeButton() throws Exception {
try{
StartMergeButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!StartMergeButton.isEnabled()) {
throw new Exception("StartMergeButton is not Enabled");
}
return StartMergeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StartMergeButton(){
try{
return waitForObject(this.PAGE, "StartMergeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_MergeStartedLabel(){
MergeStartedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MergeStartedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MergeStartedLabel).click(MergeStartedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MergeStartedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MergeStartedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_MergeStartedLabel(){
return MergeStartedLabel.getText();
}

public void assertText_MergeStartedLabel(String expectedValue){
Assert.assertEquals(expectedValue, MergeStartedLabel.getText());
}

public boolean verifyText_MergeStartedLabel(String expectedValue){
if(MergeStartedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MergeStartedLabel(String attributeName, String expectedValue){
if(MergeStartedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MergeStartedLabel(){
if (getElement_MergeStartedLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "MergeStartedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_MergeStartedLabel()==null) return null;
}
MergeStartedLabel.isDisplayed();
return MergeStartedLabel;
}

public WebElement verifyEnabled_MergeStartedLabel() throws Exception {
try{
MergeStartedLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!MergeStartedLabel.isEnabled()) {
throw new Exception("MergeStartedLabel is not Enabled");
}
return MergeStartedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MergeStartedLabel(){
try{
return waitForObject(this.PAGE, "MergeStartedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MergeStartedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MergeStartedLabel).perform();
MergeStartedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AttachPreMergeReportDesDropDown(String attributeName, String expectedValue){
if(AttachPreMergeReportDesDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AttachPreMergeReportDesDropDown(){
if (getElement_AttachPreMergeReportDesDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AttachPreMergeReportDesDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AttachPreMergeReportDesDropDown()==null) return null;
}
AttachPreMergeReportDesDropDown.isDisplayed();
return AttachPreMergeReportDesDropDown;
}

public WebElement verifyEnabled_AttachPreMergeReportDesDropDown() throws Exception {
try{
AttachPreMergeReportDesDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AttachPreMergeReportDesDropDown.isEnabled()) {
throw new Exception("AttachPreMergeReportDesDropDown is not Enabled");
}
return AttachPreMergeReportDesDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AttachPreMergeReportDesDropDown(){
try{
return waitForObject(this.PAGE, "AttachPreMergeReportDesDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AttachPreMergeReportDesDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (AttachPreMergeReportDesDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_AttachPreMergeReportDesDropDown(String inputdata){
new Select (AttachPreMergeReportDesDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_AttachPreMergeReportDesDropDown(){
return new Select (AttachPreMergeReportDesDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_AttachPreMergeReportDesDropDown(){
return new Select (AttachPreMergeReportDesDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_AttachPreMergeReportDesLabel(){
AttachPreMergeReportDesLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AttachPreMergeReportDesLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AttachPreMergeReportDesLabel).click(AttachPreMergeReportDesLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AttachPreMergeReportDesLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AttachPreMergeReportDesLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_AttachPreMergeReportDesLabel(){
return AttachPreMergeReportDesLabel.getText();
}

public void assertText_AttachPreMergeReportDesLabel(String expectedValue){
Assert.assertEquals(expectedValue, AttachPreMergeReportDesLabel.getText());
}

public boolean verifyText_AttachPreMergeReportDesLabel(String expectedValue){
if(AttachPreMergeReportDesLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AttachPreMergeReportDesLabel(String attributeName, String expectedValue){
if(AttachPreMergeReportDesLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AttachPreMergeReportDesLabel(){
if (getElement_AttachPreMergeReportDesLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AttachPreMergeReportDesLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AttachPreMergeReportDesLabel()==null) return null;
}
AttachPreMergeReportDesLabel.isDisplayed();
return AttachPreMergeReportDesLabel;
}

public WebElement verifyEnabled_AttachPreMergeReportDesLabel() throws Exception {
try{
AttachPreMergeReportDesLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AttachPreMergeReportDesLabel.isEnabled()) {
throw new Exception("AttachPreMergeReportDesLabel is not Enabled");
}
return AttachPreMergeReportDesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AttachPreMergeReportDesLabel(){
try{
return waitForObject(this.PAGE, "AttachPreMergeReportDesLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AttachPreMergeReportDesLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AttachPreMergeReportDesLabel).perform();
AttachPreMergeReportDesLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AttachPreMergeReportDesButton(){
AttachPreMergeReportDesButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AttachPreMergeReportDesButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AttachPreMergeReportDesButton).click(AttachPreMergeReportDesButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AttachPreMergeReportDesButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AttachPreMergeReportDesButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AttachPreMergeReportDesButton(String attributeName, String expectedValue){
if(AttachPreMergeReportDesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AttachPreMergeReportDesButton(){
if (getElement_AttachPreMergeReportDesButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AttachPreMergeReportDesButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AttachPreMergeReportDesButton()==null) return null;
}
AttachPreMergeReportDesButton.isDisplayed();
return AttachPreMergeReportDesButton;
}

public WebElement verifyEnabled_AttachPreMergeReportDesButton() throws Exception {
try{
AttachPreMergeReportDesButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AttachPreMergeReportDesButton.isEnabled()) {
throw new Exception("AttachPreMergeReportDesButton is not Enabled");
}
return AttachPreMergeReportDesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AttachPreMergeReportDesButton(){
try{
return waitForObject(this.PAGE, "AttachPreMergeReportDesButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PreMergeReportAttachedDesLabel(){
PreMergeReportAttachedDesLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PreMergeReportAttachedDesLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PreMergeReportAttachedDesLabel).click(PreMergeReportAttachedDesLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PreMergeReportAttachedDesLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PreMergeReportAttachedDesLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PreMergeReportAttachedDesLabel(){
return PreMergeReportAttachedDesLabel.getText();
}

public void assertText_PreMergeReportAttachedDesLabel(String expectedValue){
Assert.assertEquals(expectedValue, PreMergeReportAttachedDesLabel.getText());
}

public boolean verifyText_PreMergeReportAttachedDesLabel(String expectedValue){
if(PreMergeReportAttachedDesLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PreMergeReportAttachedDesLabel(String attributeName, String expectedValue){
if(PreMergeReportAttachedDesLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreMergeReportAttachedDesLabel(){
if (getElement_PreMergeReportAttachedDesLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PreMergeReportAttachedDesLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PreMergeReportAttachedDesLabel()==null) return null;
}
PreMergeReportAttachedDesLabel.isDisplayed();
return PreMergeReportAttachedDesLabel;
}

public WebElement verifyEnabled_PreMergeReportAttachedDesLabel() throws Exception {
try{
PreMergeReportAttachedDesLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PreMergeReportAttachedDesLabel.isEnabled()) {
throw new Exception("PreMergeReportAttachedDesLabel is not Enabled");
}
return PreMergeReportAttachedDesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreMergeReportAttachedDesLabel(){
try{
return waitForObject(this.PAGE, "PreMergeReportAttachedDesLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PreMergeReportAttachedDesLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PreMergeReportAttachedDesLabel).perform();
PreMergeReportAttachedDesLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AttachPreMergeReportMergDropDown(String attributeName, String expectedValue){
if(AttachPreMergeReportMergDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AttachPreMergeReportMergDropDown(){
if (getElement_AttachPreMergeReportMergDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AttachPreMergeReportMergDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AttachPreMergeReportMergDropDown()==null) return null;
}
AttachPreMergeReportMergDropDown.isDisplayed();
return AttachPreMergeReportMergDropDown;
}

public WebElement verifyEnabled_AttachPreMergeReportMergDropDown() throws Exception {
try{
AttachPreMergeReportMergDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AttachPreMergeReportMergDropDown.isEnabled()) {
throw new Exception("AttachPreMergeReportMergDropDown is not Enabled");
}
return AttachPreMergeReportMergDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AttachPreMergeReportMergDropDown(){
try{
return waitForObject(this.PAGE, "AttachPreMergeReportMergDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AttachPreMergeReportMergDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (AttachPreMergeReportMergDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_AttachPreMergeReportMergDropDown(String inputdata){
new Select (AttachPreMergeReportMergDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_AttachPreMergeReportMergDropDown(){
return new Select (AttachPreMergeReportMergDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_AttachPreMergeReportMergDropDown(){
return new Select (AttachPreMergeReportMergDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_AttachPreMergeReportMergLabel(){
AttachPreMergeReportMergLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AttachPreMergeReportMergLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AttachPreMergeReportMergLabel).click(AttachPreMergeReportMergLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AttachPreMergeReportMergLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AttachPreMergeReportMergLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_AttachPreMergeReportMergLabel(){
return AttachPreMergeReportMergLabel.getText();
}

public void assertText_AttachPreMergeReportMergLabel(String expectedValue){
Assert.assertEquals(expectedValue, AttachPreMergeReportMergLabel.getText());
}

public boolean verifyText_AttachPreMergeReportMergLabel(String expectedValue){
if(AttachPreMergeReportMergLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AttachPreMergeReportMergLabel(String attributeName, String expectedValue){
if(AttachPreMergeReportMergLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AttachPreMergeReportMergLabel(){
if (getElement_AttachPreMergeReportMergLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AttachPreMergeReportMergLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AttachPreMergeReportMergLabel()==null) return null;
}
AttachPreMergeReportMergLabel.isDisplayed();
return AttachPreMergeReportMergLabel;
}

public WebElement verifyEnabled_AttachPreMergeReportMergLabel() throws Exception {
try{
AttachPreMergeReportMergLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AttachPreMergeReportMergLabel.isEnabled()) {
throw new Exception("AttachPreMergeReportMergLabel is not Enabled");
}
return AttachPreMergeReportMergLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AttachPreMergeReportMergLabel(){
try{
return waitForObject(this.PAGE, "AttachPreMergeReportMergLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AttachPreMergeReportMergLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AttachPreMergeReportMergLabel).perform();
AttachPreMergeReportMergLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AttachPreMergeReportMergButton(){
AttachPreMergeReportMergButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AttachPreMergeReportMergButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AttachPreMergeReportMergButton).click(AttachPreMergeReportMergButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AttachPreMergeReportMergButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AttachPreMergeReportMergButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AttachPreMergeReportMergButton(String attributeName, String expectedValue){
if(AttachPreMergeReportMergButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AttachPreMergeReportMergButton(){
if (getElement_AttachPreMergeReportMergButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AttachPreMergeReportMergButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AttachPreMergeReportMergButton()==null) return null;
}
AttachPreMergeReportMergButton.isDisplayed();
return AttachPreMergeReportMergButton;
}

public WebElement verifyEnabled_AttachPreMergeReportMergButton() throws Exception {
try{
AttachPreMergeReportMergButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AttachPreMergeReportMergButton.isEnabled()) {
throw new Exception("AttachPreMergeReportMergButton is not Enabled");
}
return AttachPreMergeReportMergButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AttachPreMergeReportMergButton(){
try{
return waitForObject(this.PAGE, "AttachPreMergeReportMergButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PreMergeReportAttachedMergLabel(){
PreMergeReportAttachedMergLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PreMergeReportAttachedMergLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PreMergeReportAttachedMergLabel).click(PreMergeReportAttachedMergLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PreMergeReportAttachedMergLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PreMergeReportAttachedMergLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PreMergeReportAttachedMergLabel(){
return PreMergeReportAttachedMergLabel.getText();
}

public void assertText_PreMergeReportAttachedMergLabel(String expectedValue){
Assert.assertEquals(expectedValue, PreMergeReportAttachedMergLabel.getText());
}

public boolean verifyText_PreMergeReportAttachedMergLabel(String expectedValue){
if(PreMergeReportAttachedMergLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PreMergeReportAttachedMergLabel(String attributeName, String expectedValue){
if(PreMergeReportAttachedMergLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreMergeReportAttachedMergLabel(){
if (getElement_PreMergeReportAttachedMergLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PreMergeReportAttachedMergLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PreMergeReportAttachedMergLabel()==null) return null;
}
PreMergeReportAttachedMergLabel.isDisplayed();
return PreMergeReportAttachedMergLabel;
}

public WebElement verifyEnabled_PreMergeReportAttachedMergLabel() throws Exception {
try{
PreMergeReportAttachedMergLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PreMergeReportAttachedMergLabel.isEnabled()) {
throw new Exception("PreMergeReportAttachedMergLabel is not Enabled");
}
return PreMergeReportAttachedMergLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreMergeReportAttachedMergLabel(){
try{
return waitForObject(this.PAGE, "PreMergeReportAttachedMergLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PreMergeReportAttachedMergLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PreMergeReportAttachedMergLabel).perform();
PreMergeReportAttachedMergLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PreviewMergeButton(){
PreviewMergeButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PreviewMergeButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PreviewMergeButton).click(PreviewMergeButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PreviewMergeButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PreviewMergeButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PreviewMergeButton(String attributeName, String expectedValue){
if(PreviewMergeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreviewMergeButton(){
if (getElement_PreviewMergeButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PreviewMergeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PreviewMergeButton()==null) return null;
}
PreviewMergeButton.isDisplayed();
return PreviewMergeButton;
}

public WebElement verifyEnabled_PreviewMergeButton() throws Exception {
try{
PreviewMergeButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PreviewMergeButton.isEnabled()) {
throw new Exception("PreviewMergeButton is not Enabled");
}
return PreviewMergeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreviewMergeButton(){
try{
return waitForObject(this.PAGE, "PreviewMergeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PreviewDestinationClientLabel(){
PreviewDestinationClientLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PreviewDestinationClientLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PreviewDestinationClientLabel).click(PreviewDestinationClientLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PreviewDestinationClientLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PreviewDestinationClientLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PreviewDestinationClientLabel(){
return PreviewDestinationClientLabel.getText();
}

public void assertText_PreviewDestinationClientLabel(String expectedValue){
Assert.assertEquals(expectedValue, PreviewDestinationClientLabel.getText());
}

public boolean verifyText_PreviewDestinationClientLabel(String expectedValue){
if(PreviewDestinationClientLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PreviewDestinationClientLabel(String attributeName, String expectedValue){
if(PreviewDestinationClientLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreviewDestinationClientLabel(){
if (getElement_PreviewDestinationClientLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PreviewDestinationClientLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PreviewDestinationClientLabel()==null) return null;
}
PreviewDestinationClientLabel.isDisplayed();
return PreviewDestinationClientLabel;
}

public WebElement verifyEnabled_PreviewDestinationClientLabel() throws Exception {
try{
PreviewDestinationClientLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PreviewDestinationClientLabel.isEnabled()) {
throw new Exception("PreviewDestinationClientLabel is not Enabled");
}
return PreviewDestinationClientLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreviewDestinationClientLabel(){
try{
return waitForObject(this.PAGE, "PreviewDestinationClientLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PreviewDestinationClientLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PreviewDestinationClientLabel).perform();
PreviewDestinationClientLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitMergeButton(){
SubmitMergeButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitMergeButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitMergeButton).click(SubmitMergeButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitMergeButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitMergeButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitMergeButton(String attributeName, String expectedValue){
if(SubmitMergeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitMergeButton(){
if (getElement_SubmitMergeButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SubmitMergeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SubmitMergeButton()==null) return null;
}
SubmitMergeButton.isDisplayed();
return SubmitMergeButton;
}

public WebElement verifyEnabled_SubmitMergeButton() throws Exception {
try{
SubmitMergeButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SubmitMergeButton.isEnabled()) {
throw new Exception("SubmitMergeButton is not Enabled");
}
return SubmitMergeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitMergeButton(){
try{
return waitForObject(this.PAGE, "SubmitMergeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_MergeSubmittedLabel(){
MergeSubmittedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MergeSubmittedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MergeSubmittedLabel).click(MergeSubmittedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MergeSubmittedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MergeSubmittedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_MergeSubmittedLabel(){
return MergeSubmittedLabel.getText();
}

public void assertText_MergeSubmittedLabel(String expectedValue){
Assert.assertEquals(expectedValue, MergeSubmittedLabel.getText());
}

public boolean verifyText_MergeSubmittedLabel(String expectedValue){
if(MergeSubmittedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MergeSubmittedLabel(String attributeName, String expectedValue){
if(MergeSubmittedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MergeSubmittedLabel(){
if (getElement_MergeSubmittedLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "MergeSubmittedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_MergeSubmittedLabel()==null) return null;
}
MergeSubmittedLabel.isDisplayed();
return MergeSubmittedLabel;
}

public WebElement verifyEnabled_MergeSubmittedLabel() throws Exception {
try{
MergeSubmittedLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!MergeSubmittedLabel.isEnabled()) {
throw new Exception("MergeSubmittedLabel is not Enabled");
}
return MergeSubmittedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MergeSubmittedLabel(){
try{
return waitForObject(this.PAGE, "MergeSubmittedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MergeSubmittedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MergeSubmittedLabel).perform();
MergeSubmittedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompleteMergeButton(){
CompleteMergeButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompleteMergeButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CompleteMergeButton).click(CompleteMergeButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompleteMergeButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CompleteMergeButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CompleteMergeButton(String attributeName, String expectedValue){
if(CompleteMergeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CompleteMergeButton(){
if (getElement_CompleteMergeButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CompleteMergeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CompleteMergeButton()==null) return null;
}
CompleteMergeButton.isDisplayed();
return CompleteMergeButton;
}

public WebElement verifyEnabled_CompleteMergeButton() throws Exception {
try{
CompleteMergeButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CompleteMergeButton.isEnabled()) {
throw new Exception("CompleteMergeButton is not Enabled");
}
return CompleteMergeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CompleteMergeButton(){
try{
return waitForObject(this.PAGE, "CompleteMergeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_MergeCompletedLabel(){
MergeCompletedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MergeCompletedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MergeCompletedLabel).click(MergeCompletedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MergeCompletedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MergeCompletedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_MergeCompletedLabel(){
return MergeCompletedLabel.getText();
}

public void assertText_MergeCompletedLabel(String expectedValue){
Assert.assertEquals(expectedValue, MergeCompletedLabel.getText());
}

public boolean verifyText_MergeCompletedLabel(String expectedValue){
if(MergeCompletedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MergeCompletedLabel(String attributeName, String expectedValue){
if(MergeCompletedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MergeCompletedLabel(){
if (getElement_MergeCompletedLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "MergeCompletedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_MergeCompletedLabel()==null) return null;
}
MergeCompletedLabel.isDisplayed();
return MergeCompletedLabel;
}

public WebElement verifyEnabled_MergeCompletedLabel() throws Exception {
try{
MergeCompletedLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!MergeCompletedLabel.isEnabled()) {
throw new Exception("MergeCompletedLabel is not Enabled");
}
return MergeCompletedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MergeCompletedLabel(){
try{
return waitForObject(this.PAGE, "MergeCompletedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MergeCompletedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MergeCompletedLabel).perform();
MergeCompletedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResolvedClientLabel(){
ResolvedClientLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResolvedClientLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ResolvedClientLabel).click(ResolvedClientLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResolvedClientLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResolvedClientLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ResolvedClientLabel(){
return ResolvedClientLabel.getText();
}

public void assertText_ResolvedClientLabel(String expectedValue){
Assert.assertEquals(expectedValue, ResolvedClientLabel.getText());
}

public boolean verifyText_ResolvedClientLabel(String expectedValue){
if(ResolvedClientLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ResolvedClientLabel(String attributeName, String expectedValue){
if(ResolvedClientLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResolvedClientLabel(){
if (getElement_ResolvedClientLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ResolvedClientLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ResolvedClientLabel()==null) return null;
}
ResolvedClientLabel.isDisplayed();
return ResolvedClientLabel;
}

public WebElement verifyEnabled_ResolvedClientLabel() throws Exception {
try{
ResolvedClientLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ResolvedClientLabel.isEnabled()) {
throw new Exception("ResolvedClientLabel is not Enabled");
}
return ResolvedClientLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResolvedClientLabel(){
try{
return waitForObject(this.PAGE, "ResolvedClientLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ResolvedClientLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ResolvedClientLabel).perform();
ResolvedClientLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResolvedClientNameLabel(){
ResolvedClientNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResolvedClientNameLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ResolvedClientNameLabel).click(ResolvedClientNameLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResolvedClientNameLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResolvedClientNameLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ResolvedClientNameLabel(){
return ResolvedClientNameLabel.getText();
}

public void assertText_ResolvedClientNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, ResolvedClientNameLabel.getText());
}

public boolean verifyText_ResolvedClientNameLabel(String expectedValue){
if(ResolvedClientNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ResolvedClientNameLabel(String attributeName, String expectedValue){
if(ResolvedClientNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResolvedClientNameLabel(){
if (getElement_ResolvedClientNameLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ResolvedClientNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ResolvedClientNameLabel()==null) return null;
}
ResolvedClientNameLabel.isDisplayed();
return ResolvedClientNameLabel;
}

public WebElement verifyEnabled_ResolvedClientNameLabel() throws Exception {
try{
ResolvedClientNameLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ResolvedClientNameLabel.isEnabled()) {
throw new Exception("ResolvedClientNameLabel is not Enabled");
}
return ResolvedClientNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResolvedClientNameLabel(){
try{
return waitForObject(this.PAGE, "ResolvedClientNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ResolvedClientNameLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ResolvedClientNameLabel).perform();
ResolvedClientNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "IMM_ClientMerge [ClientMergeLabel]";
if (verifyPresent_ClientMergeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [PotentialMatchLabel]";
if (verifyPresent_PotentialMatchLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [SelectMatchRadioButton]";
if (verifyPresent_SelectMatchRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [CompareDemoButton]";
if (verifyPresent_CompareDemoButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [CompareDemoLabel]";
if (verifyPresent_CompareDemoLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [DestClientIDLabel]";
if (verifyPresent_DestClientIDLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [MergeClientIDLabel]";
if (verifyPresent_MergeClientIDLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [PreMergeReportDesDropDown]";
if (verifyPresent_PreMergeReportDesDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [PreMergeReportDesLabel]";
if (verifyPresent_PreMergeReportDesLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [ViewPreMergeReportDesButton]";
if (verifyPresent_ViewPreMergeReportDesButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [PreMergeReportMergDropDown]";
if (verifyPresent_PreMergeReportMergDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [PreMergeReportMergLabel]";
if (verifyPresent_PreMergeReportMergLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [ViewPreMergeReportMergButton]";
if (verifyPresent_ViewPreMergeReportMergButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [CommentTextBox]";
if (verifyPresent_CommentTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [StartMergeButton]";
if (verifyPresent_StartMergeButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [MergeStartedLabel]";
if (verifyPresent_MergeStartedLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [AttachPreMergeReportDesDropDown]";
if (verifyPresent_AttachPreMergeReportDesDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [AttachPreMergeReportDesLabel]";
if (verifyPresent_AttachPreMergeReportDesLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [AttachPreMergeReportDesButton]";
if (verifyPresent_AttachPreMergeReportDesButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [PreMergeReportAttachedDesLabel]";
if (verifyPresent_PreMergeReportAttachedDesLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [AttachPreMergeReportMergDropDown]";
if (verifyPresent_AttachPreMergeReportMergDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [AttachPreMergeReportMergLabel]";
if (verifyPresent_AttachPreMergeReportMergLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [AttachPreMergeReportMergButton]";
if (verifyPresent_AttachPreMergeReportMergButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [PreMergeReportAttachedMergLabel]";
if (verifyPresent_PreMergeReportAttachedMergLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [PreviewMergeButton]";
if (verifyPresent_PreviewMergeButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [PreviewDestinationClientLabel]";
if (verifyPresent_PreviewDestinationClientLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [SubmitMergeButton]";
if (verifyPresent_SubmitMergeButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [MergeSubmittedLabel]";
if (verifyPresent_MergeSubmittedLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [CompleteMergeButton]";
if (verifyPresent_CompleteMergeButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [MergeCompletedLabel]";
if (verifyPresent_MergeCompletedLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [ResolvedClientLabel]";
if (verifyPresent_ResolvedClientLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_ClientMerge [ResolvedClientNameLabel]";
if (verifyPresent_ResolvedClientNameLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
