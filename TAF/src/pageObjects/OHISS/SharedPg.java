package pageObjects.OHISS;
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

public class SharedPg extends  pageObjects.BasePage {

public static final String PAGE = "OHISS.SharedPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_OHISS.json";

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SkipToContentLink")
private WebElement SkipToContentLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClaimSearchTypeDropDown")
private WebElement ClaimSearchTypeDropDown;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClaimSearchCriteriaTextBox")
private WebElement ClaimSearchCriteriaTextBox;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClaimSearchButton")
private WebElement ClaimSearchButton;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HomeLink")
private WebElement HomeLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientSearchLink")
private WebElement ClientSearchLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CaseLink")
private WebElement CaseLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OverdueClaimInquiryLink")
private WebElement OverdueClaimInquiryLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PSOAggregateLink")
private WebElement PSOAggregateLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ChequeRequisitionLink")
private WebElement ChequeRequisitionLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ChequeRequisitionHistoryLink")
private WebElement ChequeRequisitionHistoryLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportsFormsLink")
private WebElement ReportsFormsLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UserReportsLink")
private WebElement UserReportsLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BlankFormsLink")
private WebElement BlankFormsLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningLink")
private WebElement ScreeningLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ManageClassListsLink")
private WebElement ManageClassListsLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningSessionsLink")
private WebElement ScreeningSessionsLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningResultsLink")
private WebElement ScreeningResultsLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningReportsLink")
private WebElement ScreeningReportsLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AggregateDataEntryLink")
private WebElement AggregateDataEntryLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProviderLink")
private WebElement ProviderLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewProviderLink")
private WebElement NewProviderLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchProviderLink")
private WebElement SearchProviderLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityExpandedLink")
private WebElement FacilityExpandedLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityLink")
private WebElement FacilityLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewFacilityLink")
private WebElement NewFacilityLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchFacilityLink")
private WebElement SearchFacilityLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchFacilityBoardLink")
private WebElement SearchFacilityBoardLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ManageUserRolesLink")
private WebElement ManageUserRolesLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UserTablesLink")
private WebElement UserTablesLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ManageAdviceCodesLink")
private WebElement ManageAdviceCodesLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ManagePlanningAreasLink")
private WebElement ManagePlanningAreasLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ManageServiceScheduleLink")
private WebElement ManageServiceScheduleLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchProcedureCodeLink")
private WebElement SearchProcedureCodeLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ChangeMobilePWLink")
private WebElement ChangeMobilePWLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HealthUnitLink")
private WebElement HealthUnitLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewPHULink")
private WebElement NewPHULink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ListPHULink")
private WebElement ListPHULink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewMainOfficeLink")
private WebElement NewMainOfficeLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditMainOfficeLink")
private WebElement EditMainOfficeLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewNonMainOfficeLink")
private WebElement NewNonMainOfficeLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditNonMainOfficeLink")
private WebElement EditNonMainOfficeLink;

@SearchWith (inPage = SharedPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LogoutLink")
private WebElement LogoutLink;

public void click_SkipToContentLink(Properties properties){
SkipToContentLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SkipToContentLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SkipToContentLink).click(SkipToContentLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SkipToContentLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SkipToContentLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SkipToContentLink(){
return SkipToContentLink.getText();
}

public void assertText_SkipToContentLink(String expectedValue){
Assert.assertEquals(expectedValue, SkipToContentLink.getText());
}

public boolean verifyText_SkipToContentLink(String expectedValue){
if(SkipToContentLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SkipToContentLink(String attributeName, String expectedValue){
if(SkipToContentLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SkipToContentLink(WebDriver driver, Properties properties){
if (getElement_SkipToContentLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "SkipToContentLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SkipToContentLink(driver, properties)==null) return null;
}
SkipToContentLink.isDisplayed();
return SkipToContentLink;
}

public WebElement verifyEnabled_SkipToContentLink(Properties properties) throws Exception {
try{
SkipToContentLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SkipToContentLink.isEnabled()) {
throw new Exception("SkipToContentLink is not Enabled");
}
return SkipToContentLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SkipToContentLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "SkipToContentLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SkipToContentLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SkipToContentLink).perform();
SkipToContentLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClaimSearchTypeDropDown(String attributeName, String expectedValue){
if(ClaimSearchTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClaimSearchTypeDropDown(WebDriver driver, Properties properties){
if (getElement_ClaimSearchTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "ClaimSearchTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClaimSearchTypeDropDown(driver, properties)==null) return null;
}
ClaimSearchTypeDropDown.isDisplayed();
return ClaimSearchTypeDropDown;
}

public WebElement verifyEnabled_ClaimSearchTypeDropDown(Properties properties) throws Exception {
try{
ClaimSearchTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClaimSearchTypeDropDown.isEnabled()) {
throw new Exception("ClaimSearchTypeDropDown is not Enabled");
}
return ClaimSearchTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClaimSearchTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "ClaimSearchTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ClaimSearchTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ClaimSearchTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ClaimSearchTypeDropDown(String inputdata, Properties properties){
new Select (ClaimSearchTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ClaimSearchTypeDropDown(){
return new Select (ClaimSearchTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ClaimSearchTypeDropDown(){
return new Select (ClaimSearchTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_ClaimSearchCriteriaTextBox(String expectedValue, long millis) throws Exception {
ClaimSearchCriteriaTextBox.clear();
if(expectedValue.trim().length()>0){
ClaimSearchCriteriaTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClaimSearchCriteriaTextBox(Properties properties){
ClaimSearchCriteriaTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClaimSearchCriteriaTextBox(Properties properties){
ClaimSearchCriteriaTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClaimSearchCriteriaTextBox(){
return ClaimSearchCriteriaTextBox.getAttribute("value");
}

public void assertText_ClaimSearchCriteriaTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ClaimSearchCriteriaTextBox.getText());
}

public boolean verifyText_ClaimSearchCriteriaTextBox(String expectedValue){
if(ClaimSearchCriteriaTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClaimSearchCriteriaTextBox(String attributeName, String expectedValue){
if(ClaimSearchCriteriaTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClaimSearchCriteriaTextBox(WebDriver driver, Properties properties){
if (getElement_ClaimSearchCriteriaTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "ClaimSearchCriteriaTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClaimSearchCriteriaTextBox(driver, properties)==null) return null;
}
ClaimSearchCriteriaTextBox.isDisplayed();
return ClaimSearchCriteriaTextBox;
}

public WebElement verifyEnabled_ClaimSearchCriteriaTextBox(Properties properties) throws Exception {
try{
ClaimSearchCriteriaTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClaimSearchCriteriaTextBox.isEnabled()) {
throw new Exception("ClaimSearchCriteriaTextBox is not Enabled");
}
return ClaimSearchCriteriaTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClaimSearchCriteriaTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "ClaimSearchCriteriaTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClaimSearchCriteriaTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClaimSearchCriteriaTextBox).perform();
ClaimSearchCriteriaTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClaimSearchButton(Properties properties){
ClaimSearchButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClaimSearchButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClaimSearchButton).click(ClaimSearchButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClaimSearchButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClaimSearchButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClaimSearchButton(String attributeName, String expectedValue){
if(ClaimSearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClaimSearchButton(WebDriver driver, Properties properties){
if (getElement_ClaimSearchButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "ClaimSearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClaimSearchButton(driver, properties)==null) return null;
}
ClaimSearchButton.isDisplayed();
return ClaimSearchButton;
}

public WebElement verifyEnabled_ClaimSearchButton(Properties properties) throws Exception {
try{
ClaimSearchButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClaimSearchButton.isEnabled()) {
throw new Exception("ClaimSearchButton is not Enabled");
}
return ClaimSearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClaimSearchButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "ClaimSearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HomeLink(Properties properties){
HomeLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HomeLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HomeLink).click(HomeLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HomeLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HomeLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HomeLink(){
return HomeLink.getText();
}

public void assertText_HomeLink(String expectedValue){
Assert.assertEquals(expectedValue, HomeLink.getText());
}

public boolean verifyText_HomeLink(String expectedValue){
if(HomeLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HomeLink(String attributeName, String expectedValue){
if(HomeLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HomeLink(WebDriver driver, Properties properties){
if (getElement_HomeLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "HomeLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HomeLink(driver, properties)==null) return null;
}
HomeLink.isDisplayed();
return HomeLink;
}

public WebElement verifyEnabled_HomeLink(Properties properties) throws Exception {
try{
HomeLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HomeLink.isEnabled()) {
throw new Exception("HomeLink is not Enabled");
}
return HomeLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HomeLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "HomeLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HomeLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HomeLink).perform();
HomeLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSearchLink(Properties properties){
ClientSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSearchLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSearchLink).click(ClientSearchLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSearchLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientSearchLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientSearchLink(){
return ClientSearchLink.getText();
}

public void assertText_ClientSearchLink(String expectedValue){
Assert.assertEquals(expectedValue, ClientSearchLink.getText());
}

public boolean verifyText_ClientSearchLink(String expectedValue){
if(ClientSearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientSearchLink(String attributeName, String expectedValue){
if(ClientSearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSearchLink(WebDriver driver, Properties properties){
if (getElement_ClientSearchLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "ClientSearchLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientSearchLink(driver, properties)==null) return null;
}
ClientSearchLink.isDisplayed();
return ClientSearchLink;
}

public WebElement verifyEnabled_ClientSearchLink(Properties properties) throws Exception {
try{
ClientSearchLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientSearchLink.isEnabled()) {
throw new Exception("ClientSearchLink is not Enabled");
}
return ClientSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSearchLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "ClientSearchLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientSearchLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSearchLink).perform();
ClientSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CaseLink(Properties properties){
CaseLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CaseLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CaseLink).click(CaseLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CaseLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CaseLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CaseLink(){
return CaseLink.getText();
}

public void assertText_CaseLink(String expectedValue){
Assert.assertEquals(expectedValue, CaseLink.getText());
}

public boolean verifyText_CaseLink(String expectedValue){
if(CaseLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CaseLink(String attributeName, String expectedValue){
if(CaseLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CaseLink(WebDriver driver, Properties properties){
if (getElement_CaseLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "CaseLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CaseLink(driver, properties)==null) return null;
}
CaseLink.isDisplayed();
return CaseLink;
}

public WebElement verifyEnabled_CaseLink(Properties properties) throws Exception {
try{
CaseLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CaseLink.isEnabled()) {
throw new Exception("CaseLink is not Enabled");
}
return CaseLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CaseLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "CaseLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CaseLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CaseLink).perform();
CaseLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OverdueClaimInquiryLink(Properties properties){
OverdueClaimInquiryLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OverdueClaimInquiryLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OverdueClaimInquiryLink).click(OverdueClaimInquiryLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OverdueClaimInquiryLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OverdueClaimInquiryLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OverdueClaimInquiryLink(){
return OverdueClaimInquiryLink.getText();
}

public void assertText_OverdueClaimInquiryLink(String expectedValue){
Assert.assertEquals(expectedValue, OverdueClaimInquiryLink.getText());
}

public boolean verifyText_OverdueClaimInquiryLink(String expectedValue){
if(OverdueClaimInquiryLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OverdueClaimInquiryLink(String attributeName, String expectedValue){
if(OverdueClaimInquiryLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OverdueClaimInquiryLink(WebDriver driver, Properties properties){
if (getElement_OverdueClaimInquiryLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "OverdueClaimInquiryLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OverdueClaimInquiryLink(driver, properties)==null) return null;
}
OverdueClaimInquiryLink.isDisplayed();
return OverdueClaimInquiryLink;
}

public WebElement verifyEnabled_OverdueClaimInquiryLink(Properties properties) throws Exception {
try{
OverdueClaimInquiryLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OverdueClaimInquiryLink.isEnabled()) {
throw new Exception("OverdueClaimInquiryLink is not Enabled");
}
return OverdueClaimInquiryLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OverdueClaimInquiryLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "OverdueClaimInquiryLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OverdueClaimInquiryLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OverdueClaimInquiryLink).perform();
OverdueClaimInquiryLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PSOAggregateLink(Properties properties){
PSOAggregateLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PSOAggregateLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PSOAggregateLink).click(PSOAggregateLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PSOAggregateLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PSOAggregateLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PSOAggregateLink(){
return PSOAggregateLink.getText();
}

public void assertText_PSOAggregateLink(String expectedValue){
Assert.assertEquals(expectedValue, PSOAggregateLink.getText());
}

public boolean verifyText_PSOAggregateLink(String expectedValue){
if(PSOAggregateLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PSOAggregateLink(String attributeName, String expectedValue){
if(PSOAggregateLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PSOAggregateLink(WebDriver driver, Properties properties){
if (getElement_PSOAggregateLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "PSOAggregateLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PSOAggregateLink(driver, properties)==null) return null;
}
PSOAggregateLink.isDisplayed();
return PSOAggregateLink;
}

public WebElement verifyEnabled_PSOAggregateLink(Properties properties) throws Exception {
try{
PSOAggregateLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PSOAggregateLink.isEnabled()) {
throw new Exception("PSOAggregateLink is not Enabled");
}
return PSOAggregateLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PSOAggregateLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "PSOAggregateLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PSOAggregateLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PSOAggregateLink).perform();
PSOAggregateLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChequeRequisitionLink(Properties properties){
ChequeRequisitionLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChequeRequisitionLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ChequeRequisitionLink).click(ChequeRequisitionLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChequeRequisitionLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ChequeRequisitionLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ChequeRequisitionLink(){
return ChequeRequisitionLink.getText();
}

public void assertText_ChequeRequisitionLink(String expectedValue){
Assert.assertEquals(expectedValue, ChequeRequisitionLink.getText());
}

public boolean verifyText_ChequeRequisitionLink(String expectedValue){
if(ChequeRequisitionLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ChequeRequisitionLink(String attributeName, String expectedValue){
if(ChequeRequisitionLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ChequeRequisitionLink(WebDriver driver, Properties properties){
if (getElement_ChequeRequisitionLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "ChequeRequisitionLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ChequeRequisitionLink(driver, properties)==null) return null;
}
ChequeRequisitionLink.isDisplayed();
return ChequeRequisitionLink;
}

public WebElement verifyEnabled_ChequeRequisitionLink(Properties properties) throws Exception {
try{
ChequeRequisitionLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ChequeRequisitionLink.isEnabled()) {
throw new Exception("ChequeRequisitionLink is not Enabled");
}
return ChequeRequisitionLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ChequeRequisitionLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "ChequeRequisitionLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ChequeRequisitionLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ChequeRequisitionLink).perform();
ChequeRequisitionLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChequeRequisitionHistoryLink(Properties properties){
ChequeRequisitionHistoryLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChequeRequisitionHistoryLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ChequeRequisitionHistoryLink).click(ChequeRequisitionHistoryLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChequeRequisitionHistoryLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ChequeRequisitionHistoryLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ChequeRequisitionHistoryLink(){
return ChequeRequisitionHistoryLink.getText();
}

public void assertText_ChequeRequisitionHistoryLink(String expectedValue){
Assert.assertEquals(expectedValue, ChequeRequisitionHistoryLink.getText());
}

public boolean verifyText_ChequeRequisitionHistoryLink(String expectedValue){
if(ChequeRequisitionHistoryLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ChequeRequisitionHistoryLink(String attributeName, String expectedValue){
if(ChequeRequisitionHistoryLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ChequeRequisitionHistoryLink(WebDriver driver, Properties properties){
if (getElement_ChequeRequisitionHistoryLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "ChequeRequisitionHistoryLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ChequeRequisitionHistoryLink(driver, properties)==null) return null;
}
ChequeRequisitionHistoryLink.isDisplayed();
return ChequeRequisitionHistoryLink;
}

public WebElement verifyEnabled_ChequeRequisitionHistoryLink(Properties properties) throws Exception {
try{
ChequeRequisitionHistoryLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ChequeRequisitionHistoryLink.isEnabled()) {
throw new Exception("ChequeRequisitionHistoryLink is not Enabled");
}
return ChequeRequisitionHistoryLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ChequeRequisitionHistoryLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "ChequeRequisitionHistoryLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ChequeRequisitionHistoryLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ChequeRequisitionHistoryLink).perform();
ChequeRequisitionHistoryLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportsFormsLink(Properties properties){
ReportsFormsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportsFormsLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportsFormsLink).click(ReportsFormsLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportsFormsLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportsFormsLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReportsFormsLink(){
return ReportsFormsLink.getText();
}

public void assertText_ReportsFormsLink(String expectedValue){
Assert.assertEquals(expectedValue, ReportsFormsLink.getText());
}

public boolean verifyText_ReportsFormsLink(String expectedValue){
if(ReportsFormsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReportsFormsLink(String attributeName, String expectedValue){
if(ReportsFormsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportsFormsLink(WebDriver driver, Properties properties){
if (getElement_ReportsFormsLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "ReportsFormsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReportsFormsLink(driver, properties)==null) return null;
}
ReportsFormsLink.isDisplayed();
return ReportsFormsLink;
}

public WebElement verifyEnabled_ReportsFormsLink(Properties properties) throws Exception {
try{
ReportsFormsLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReportsFormsLink.isEnabled()) {
throw new Exception("ReportsFormsLink is not Enabled");
}
return ReportsFormsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportsFormsLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "ReportsFormsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReportsFormsLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportsFormsLink).perform();
ReportsFormsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UserReportsLink(Properties properties){
UserReportsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UserReportsLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UserReportsLink).click(UserReportsLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UserReportsLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UserReportsLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_UserReportsLink(){
return UserReportsLink.getText();
}

public void assertText_UserReportsLink(String expectedValue){
Assert.assertEquals(expectedValue, UserReportsLink.getText());
}

public boolean verifyText_UserReportsLink(String expectedValue){
if(UserReportsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UserReportsLink(String attributeName, String expectedValue){
if(UserReportsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UserReportsLink(WebDriver driver, Properties properties){
if (getElement_UserReportsLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "UserReportsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UserReportsLink(driver, properties)==null) return null;
}
UserReportsLink.isDisplayed();
return UserReportsLink;
}

public WebElement verifyEnabled_UserReportsLink(Properties properties) throws Exception {
try{
UserReportsLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UserReportsLink.isEnabled()) {
throw new Exception("UserReportsLink is not Enabled");
}
return UserReportsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UserReportsLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "UserReportsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UserReportsLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UserReportsLink).perform();
UserReportsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BlankFormsLink(Properties properties){
BlankFormsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BlankFormsLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BlankFormsLink).click(BlankFormsLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BlankFormsLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BlankFormsLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_BlankFormsLink(){
return BlankFormsLink.getText();
}

public void assertText_BlankFormsLink(String expectedValue){
Assert.assertEquals(expectedValue, BlankFormsLink.getText());
}

public boolean verifyText_BlankFormsLink(String expectedValue){
if(BlankFormsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_BlankFormsLink(String attributeName, String expectedValue){
if(BlankFormsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BlankFormsLink(WebDriver driver, Properties properties){
if (getElement_BlankFormsLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "BlankFormsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BlankFormsLink(driver, properties)==null) return null;
}
BlankFormsLink.isDisplayed();
return BlankFormsLink;
}

public WebElement verifyEnabled_BlankFormsLink(Properties properties) throws Exception {
try{
BlankFormsLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BlankFormsLink.isEnabled()) {
throw new Exception("BlankFormsLink is not Enabled");
}
return BlankFormsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BlankFormsLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "BlankFormsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_BlankFormsLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BlankFormsLink).perform();
BlankFormsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningLink(Properties properties){
ScreeningLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningLink).click(ScreeningLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScreeningLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ScreeningLink(){
return ScreeningLink.getText();
}

public void assertText_ScreeningLink(String expectedValue){
Assert.assertEquals(expectedValue, ScreeningLink.getText());
}

public boolean verifyText_ScreeningLink(String expectedValue){
if(ScreeningLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ScreeningLink(String attributeName, String expectedValue){
if(ScreeningLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreeningLink(WebDriver driver, Properties properties){
if (getElement_ScreeningLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "ScreeningLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScreeningLink(driver, properties)==null) return null;
}
ScreeningLink.isDisplayed();
return ScreeningLink;
}

public WebElement verifyEnabled_ScreeningLink(Properties properties) throws Exception {
try{
ScreeningLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScreeningLink.isEnabled()) {
throw new Exception("ScreeningLink is not Enabled");
}
return ScreeningLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreeningLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "ScreeningLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ScreeningLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningLink).perform();
ScreeningLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManageClassListsLink(Properties properties){
ManageClassListsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManageClassListsLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ManageClassListsLink).click(ManageClassListsLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManageClassListsLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ManageClassListsLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ManageClassListsLink(){
return ManageClassListsLink.getText();
}

public void assertText_ManageClassListsLink(String expectedValue){
Assert.assertEquals(expectedValue, ManageClassListsLink.getText());
}

public boolean verifyText_ManageClassListsLink(String expectedValue){
if(ManageClassListsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ManageClassListsLink(String attributeName, String expectedValue){
if(ManageClassListsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManageClassListsLink(WebDriver driver, Properties properties){
if (getElement_ManageClassListsLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "ManageClassListsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ManageClassListsLink(driver, properties)==null) return null;
}
ManageClassListsLink.isDisplayed();
return ManageClassListsLink;
}

public WebElement verifyEnabled_ManageClassListsLink(Properties properties) throws Exception {
try{
ManageClassListsLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ManageClassListsLink.isEnabled()) {
throw new Exception("ManageClassListsLink is not Enabled");
}
return ManageClassListsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManageClassListsLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "ManageClassListsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ManageClassListsLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ManageClassListsLink).perform();
ManageClassListsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningSessionsLink(Properties properties){
ScreeningSessionsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningSessionsLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningSessionsLink).click(ScreeningSessionsLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningSessionsLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScreeningSessionsLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ScreeningSessionsLink(){
return ScreeningSessionsLink.getText();
}

public void assertText_ScreeningSessionsLink(String expectedValue){
Assert.assertEquals(expectedValue, ScreeningSessionsLink.getText());
}

public boolean verifyText_ScreeningSessionsLink(String expectedValue){
if(ScreeningSessionsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ScreeningSessionsLink(String attributeName, String expectedValue){
if(ScreeningSessionsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreeningSessionsLink(WebDriver driver, Properties properties){
if (getElement_ScreeningSessionsLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "ScreeningSessionsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScreeningSessionsLink(driver, properties)==null) return null;
}
ScreeningSessionsLink.isDisplayed();
return ScreeningSessionsLink;
}

public WebElement verifyEnabled_ScreeningSessionsLink(Properties properties) throws Exception {
try{
ScreeningSessionsLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScreeningSessionsLink.isEnabled()) {
throw new Exception("ScreeningSessionsLink is not Enabled");
}
return ScreeningSessionsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreeningSessionsLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "ScreeningSessionsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ScreeningSessionsLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningSessionsLink).perform();
ScreeningSessionsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningResultsLink(Properties properties){
ScreeningResultsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningResultsLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningResultsLink).click(ScreeningResultsLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningResultsLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScreeningResultsLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ScreeningResultsLink(){
return ScreeningResultsLink.getText();
}

public void assertText_ScreeningResultsLink(String expectedValue){
Assert.assertEquals(expectedValue, ScreeningResultsLink.getText());
}

public boolean verifyText_ScreeningResultsLink(String expectedValue){
if(ScreeningResultsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ScreeningResultsLink(String attributeName, String expectedValue){
if(ScreeningResultsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreeningResultsLink(WebDriver driver, Properties properties){
if (getElement_ScreeningResultsLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "ScreeningResultsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScreeningResultsLink(driver, properties)==null) return null;
}
ScreeningResultsLink.isDisplayed();
return ScreeningResultsLink;
}

public WebElement verifyEnabled_ScreeningResultsLink(Properties properties) throws Exception {
try{
ScreeningResultsLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScreeningResultsLink.isEnabled()) {
throw new Exception("ScreeningResultsLink is not Enabled");
}
return ScreeningResultsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreeningResultsLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "ScreeningResultsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ScreeningResultsLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningResultsLink).perform();
ScreeningResultsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningReportsLink(Properties properties){
ScreeningReportsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningReportsLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningReportsLink).click(ScreeningReportsLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScreeningReportsLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScreeningReportsLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ScreeningReportsLink(){
return ScreeningReportsLink.getText();
}

public void assertText_ScreeningReportsLink(String expectedValue){
Assert.assertEquals(expectedValue, ScreeningReportsLink.getText());
}

public boolean verifyText_ScreeningReportsLink(String expectedValue){
if(ScreeningReportsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ScreeningReportsLink(String attributeName, String expectedValue){
if(ScreeningReportsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScreeningReportsLink(WebDriver driver, Properties properties){
if (getElement_ScreeningReportsLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "ScreeningReportsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScreeningReportsLink(driver, properties)==null) return null;
}
ScreeningReportsLink.isDisplayed();
return ScreeningReportsLink;
}

public WebElement verifyEnabled_ScreeningReportsLink(Properties properties) throws Exception {
try{
ScreeningReportsLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScreeningReportsLink.isEnabled()) {
throw new Exception("ScreeningReportsLink is not Enabled");
}
return ScreeningReportsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScreeningReportsLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "ScreeningReportsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ScreeningReportsLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScreeningReportsLink).perform();
ScreeningReportsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AggregateDataEntryLink(Properties properties){
AggregateDataEntryLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AggregateDataEntryLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AggregateDataEntryLink).click(AggregateDataEntryLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AggregateDataEntryLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AggregateDataEntryLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AggregateDataEntryLink(){
return AggregateDataEntryLink.getText();
}

public void assertText_AggregateDataEntryLink(String expectedValue){
Assert.assertEquals(expectedValue, AggregateDataEntryLink.getText());
}

public boolean verifyText_AggregateDataEntryLink(String expectedValue){
if(AggregateDataEntryLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AggregateDataEntryLink(String attributeName, String expectedValue){
if(AggregateDataEntryLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AggregateDataEntryLink(WebDriver driver, Properties properties){
if (getElement_AggregateDataEntryLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "AggregateDataEntryLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AggregateDataEntryLink(driver, properties)==null) return null;
}
AggregateDataEntryLink.isDisplayed();
return AggregateDataEntryLink;
}

public WebElement verifyEnabled_AggregateDataEntryLink(Properties properties) throws Exception {
try{
AggregateDataEntryLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AggregateDataEntryLink.isEnabled()) {
throw new Exception("AggregateDataEntryLink is not Enabled");
}
return AggregateDataEntryLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AggregateDataEntryLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "AggregateDataEntryLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AggregateDataEntryLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AggregateDataEntryLink).perform();
AggregateDataEntryLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProviderLink(Properties properties){
ProviderLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProviderLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProviderLink).click(ProviderLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProviderLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProviderLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProviderLink(){
return ProviderLink.getText();
}

public void assertText_ProviderLink(String expectedValue){
Assert.assertEquals(expectedValue, ProviderLink.getText());
}

public boolean verifyText_ProviderLink(String expectedValue){
if(ProviderLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProviderLink(String attributeName, String expectedValue){
if(ProviderLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProviderLink(WebDriver driver, Properties properties){
if (getElement_ProviderLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "ProviderLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProviderLink(driver, properties)==null) return null;
}
ProviderLink.isDisplayed();
return ProviderLink;
}

public WebElement verifyEnabled_ProviderLink(Properties properties) throws Exception {
try{
ProviderLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProviderLink.isEnabled()) {
throw new Exception("ProviderLink is not Enabled");
}
return ProviderLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProviderLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "ProviderLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProviderLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProviderLink).perform();
ProviderLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewProviderLink(Properties properties){
NewProviderLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewProviderLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewProviderLink).click(NewProviderLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewProviderLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewProviderLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NewProviderLink(){
return NewProviderLink.getText();
}

public void assertText_NewProviderLink(String expectedValue){
Assert.assertEquals(expectedValue, NewProviderLink.getText());
}

public boolean verifyText_NewProviderLink(String expectedValue){
if(NewProviderLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NewProviderLink(String attributeName, String expectedValue){
if(NewProviderLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewProviderLink(WebDriver driver, Properties properties){
if (getElement_NewProviderLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "NewProviderLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewProviderLink(driver, properties)==null) return null;
}
NewProviderLink.isDisplayed();
return NewProviderLink;
}

public WebElement verifyEnabled_NewProviderLink(Properties properties) throws Exception {
try{
NewProviderLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewProviderLink.isEnabled()) {
throw new Exception("NewProviderLink is not Enabled");
}
return NewProviderLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewProviderLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "NewProviderLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NewProviderLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewProviderLink).perform();
NewProviderLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchProviderLink(Properties properties){
SearchProviderLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchProviderLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchProviderLink).click(SearchProviderLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchProviderLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchProviderLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchProviderLink(){
return SearchProviderLink.getText();
}

public void assertText_SearchProviderLink(String expectedValue){
Assert.assertEquals(expectedValue, SearchProviderLink.getText());
}

public boolean verifyText_SearchProviderLink(String expectedValue){
if(SearchProviderLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchProviderLink(String attributeName, String expectedValue){
if(SearchProviderLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchProviderLink(WebDriver driver, Properties properties){
if (getElement_SearchProviderLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "SearchProviderLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchProviderLink(driver, properties)==null) return null;
}
SearchProviderLink.isDisplayed();
return SearchProviderLink;
}

public WebElement verifyEnabled_SearchProviderLink(Properties properties) throws Exception {
try{
SearchProviderLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchProviderLink.isEnabled()) {
throw new Exception("SearchProviderLink is not Enabled");
}
return SearchProviderLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchProviderLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "SearchProviderLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchProviderLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchProviderLink).perform();
SearchProviderLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityExpandedLink(Properties properties){
FacilityExpandedLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityExpandedLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityExpandedLink).click(FacilityExpandedLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityExpandedLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FacilityExpandedLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FacilityExpandedLink(){
return FacilityExpandedLink.getText();
}

public void assertText_FacilityExpandedLink(String expectedValue){
Assert.assertEquals(expectedValue, FacilityExpandedLink.getText());
}

public boolean verifyText_FacilityExpandedLink(String expectedValue){
if(FacilityExpandedLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FacilityExpandedLink(String attributeName, String expectedValue){
if(FacilityExpandedLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FacilityExpandedLink(WebDriver driver, Properties properties){
if (getElement_FacilityExpandedLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "FacilityExpandedLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FacilityExpandedLink(driver, properties)==null) return null;
}
FacilityExpandedLink.isDisplayed();
return FacilityExpandedLink;
}

public WebElement verifyEnabled_FacilityExpandedLink(Properties properties) throws Exception {
try{
FacilityExpandedLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FacilityExpandedLink.isEnabled()) {
throw new Exception("FacilityExpandedLink is not Enabled");
}
return FacilityExpandedLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FacilityExpandedLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "FacilityExpandedLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FacilityExpandedLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityExpandedLink).perform();
FacilityExpandedLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityLink(Properties properties){
FacilityLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityLink).click(FacilityLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FacilityLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FacilityLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FacilityLink(){
return FacilityLink.getText();
}

public void assertText_FacilityLink(String expectedValue){
Assert.assertEquals(expectedValue, FacilityLink.getText());
}

public boolean verifyText_FacilityLink(String expectedValue){
if(FacilityLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FacilityLink(String attributeName, String expectedValue){
if(FacilityLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FacilityLink(WebDriver driver, Properties properties){
if (getElement_FacilityLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "FacilityLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FacilityLink(driver, properties)==null) return null;
}
FacilityLink.isDisplayed();
return FacilityLink;
}

public WebElement verifyEnabled_FacilityLink(Properties properties) throws Exception {
try{
FacilityLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FacilityLink.isEnabled()) {
throw new Exception("FacilityLink is not Enabled");
}
return FacilityLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FacilityLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "FacilityLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FacilityLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FacilityLink).perform();
FacilityLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewFacilityLink(Properties properties){
NewFacilityLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewFacilityLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewFacilityLink).click(NewFacilityLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewFacilityLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewFacilityLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NewFacilityLink(){
return NewFacilityLink.getText();
}

public void assertText_NewFacilityLink(String expectedValue){
Assert.assertEquals(expectedValue, NewFacilityLink.getText());
}

public boolean verifyText_NewFacilityLink(String expectedValue){
if(NewFacilityLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NewFacilityLink(String attributeName, String expectedValue){
if(NewFacilityLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewFacilityLink(WebDriver driver, Properties properties){
if (getElement_NewFacilityLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "NewFacilityLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewFacilityLink(driver, properties)==null) return null;
}
NewFacilityLink.isDisplayed();
return NewFacilityLink;
}

public WebElement verifyEnabled_NewFacilityLink(Properties properties) throws Exception {
try{
NewFacilityLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewFacilityLink.isEnabled()) {
throw new Exception("NewFacilityLink is not Enabled");
}
return NewFacilityLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewFacilityLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "NewFacilityLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NewFacilityLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewFacilityLink).perform();
NewFacilityLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchFacilityLink(Properties properties){
SearchFacilityLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchFacilityLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchFacilityLink).click(SearchFacilityLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchFacilityLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchFacilityLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchFacilityLink(){
return SearchFacilityLink.getText();
}

public void assertText_SearchFacilityLink(String expectedValue){
Assert.assertEquals(expectedValue, SearchFacilityLink.getText());
}

public boolean verifyText_SearchFacilityLink(String expectedValue){
if(SearchFacilityLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchFacilityLink(String attributeName, String expectedValue){
if(SearchFacilityLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchFacilityLink(WebDriver driver, Properties properties){
if (getElement_SearchFacilityLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "SearchFacilityLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchFacilityLink(driver, properties)==null) return null;
}
SearchFacilityLink.isDisplayed();
return SearchFacilityLink;
}

public WebElement verifyEnabled_SearchFacilityLink(Properties properties) throws Exception {
try{
SearchFacilityLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchFacilityLink.isEnabled()) {
throw new Exception("SearchFacilityLink is not Enabled");
}
return SearchFacilityLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchFacilityLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "SearchFacilityLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchFacilityLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchFacilityLink).perform();
SearchFacilityLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchFacilityBoardLink(Properties properties){
SearchFacilityBoardLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchFacilityBoardLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchFacilityBoardLink).click(SearchFacilityBoardLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchFacilityBoardLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchFacilityBoardLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchFacilityBoardLink(){
return SearchFacilityBoardLink.getText();
}

public void assertText_SearchFacilityBoardLink(String expectedValue){
Assert.assertEquals(expectedValue, SearchFacilityBoardLink.getText());
}

public boolean verifyText_SearchFacilityBoardLink(String expectedValue){
if(SearchFacilityBoardLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchFacilityBoardLink(String attributeName, String expectedValue){
if(SearchFacilityBoardLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchFacilityBoardLink(WebDriver driver, Properties properties){
if (getElement_SearchFacilityBoardLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "SearchFacilityBoardLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchFacilityBoardLink(driver, properties)==null) return null;
}
SearchFacilityBoardLink.isDisplayed();
return SearchFacilityBoardLink;
}

public WebElement verifyEnabled_SearchFacilityBoardLink(Properties properties) throws Exception {
try{
SearchFacilityBoardLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchFacilityBoardLink.isEnabled()) {
throw new Exception("SearchFacilityBoardLink is not Enabled");
}
return SearchFacilityBoardLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchFacilityBoardLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "SearchFacilityBoardLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchFacilityBoardLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchFacilityBoardLink).perform();
SearchFacilityBoardLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManageUserRolesLink(Properties properties){
ManageUserRolesLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManageUserRolesLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ManageUserRolesLink).click(ManageUserRolesLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManageUserRolesLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ManageUserRolesLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ManageUserRolesLink(){
return ManageUserRolesLink.getText();
}

public void assertText_ManageUserRolesLink(String expectedValue){
Assert.assertEquals(expectedValue, ManageUserRolesLink.getText());
}

public boolean verifyText_ManageUserRolesLink(String expectedValue){
if(ManageUserRolesLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ManageUserRolesLink(String attributeName, String expectedValue){
if(ManageUserRolesLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManageUserRolesLink(WebDriver driver, Properties properties){
if (getElement_ManageUserRolesLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "ManageUserRolesLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ManageUserRolesLink(driver, properties)==null) return null;
}
ManageUserRolesLink.isDisplayed();
return ManageUserRolesLink;
}

public WebElement verifyEnabled_ManageUserRolesLink(Properties properties) throws Exception {
try{
ManageUserRolesLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ManageUserRolesLink.isEnabled()) {
throw new Exception("ManageUserRolesLink is not Enabled");
}
return ManageUserRolesLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManageUserRolesLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "ManageUserRolesLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ManageUserRolesLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ManageUserRolesLink).perform();
ManageUserRolesLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UserTablesLink(Properties properties){
UserTablesLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UserTablesLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UserTablesLink).click(UserTablesLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UserTablesLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UserTablesLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_UserTablesLink(){
return UserTablesLink.getText();
}

public void assertText_UserTablesLink(String expectedValue){
Assert.assertEquals(expectedValue, UserTablesLink.getText());
}

public boolean verifyText_UserTablesLink(String expectedValue){
if(UserTablesLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UserTablesLink(String attributeName, String expectedValue){
if(UserTablesLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UserTablesLink(WebDriver driver, Properties properties){
if (getElement_UserTablesLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "UserTablesLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UserTablesLink(driver, properties)==null) return null;
}
UserTablesLink.isDisplayed();
return UserTablesLink;
}

public WebElement verifyEnabled_UserTablesLink(Properties properties) throws Exception {
try{
UserTablesLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UserTablesLink.isEnabled()) {
throw new Exception("UserTablesLink is not Enabled");
}
return UserTablesLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UserTablesLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "UserTablesLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UserTablesLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UserTablesLink).perform();
UserTablesLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManageAdviceCodesLink(Properties properties){
ManageAdviceCodesLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManageAdviceCodesLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ManageAdviceCodesLink).click(ManageAdviceCodesLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManageAdviceCodesLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ManageAdviceCodesLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ManageAdviceCodesLink(){
return ManageAdviceCodesLink.getText();
}

public void assertText_ManageAdviceCodesLink(String expectedValue){
Assert.assertEquals(expectedValue, ManageAdviceCodesLink.getText());
}

public boolean verifyText_ManageAdviceCodesLink(String expectedValue){
if(ManageAdviceCodesLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ManageAdviceCodesLink(String attributeName, String expectedValue){
if(ManageAdviceCodesLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManageAdviceCodesLink(WebDriver driver, Properties properties){
if (getElement_ManageAdviceCodesLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "ManageAdviceCodesLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ManageAdviceCodesLink(driver, properties)==null) return null;
}
ManageAdviceCodesLink.isDisplayed();
return ManageAdviceCodesLink;
}

public WebElement verifyEnabled_ManageAdviceCodesLink(Properties properties) throws Exception {
try{
ManageAdviceCodesLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ManageAdviceCodesLink.isEnabled()) {
throw new Exception("ManageAdviceCodesLink is not Enabled");
}
return ManageAdviceCodesLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManageAdviceCodesLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "ManageAdviceCodesLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ManageAdviceCodesLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ManageAdviceCodesLink).perform();
ManageAdviceCodesLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManagePlanningAreasLink(Properties properties){
ManagePlanningAreasLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManagePlanningAreasLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ManagePlanningAreasLink).click(ManagePlanningAreasLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManagePlanningAreasLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ManagePlanningAreasLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ManagePlanningAreasLink(){
return ManagePlanningAreasLink.getText();
}

public void assertText_ManagePlanningAreasLink(String expectedValue){
Assert.assertEquals(expectedValue, ManagePlanningAreasLink.getText());
}

public boolean verifyText_ManagePlanningAreasLink(String expectedValue){
if(ManagePlanningAreasLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ManagePlanningAreasLink(String attributeName, String expectedValue){
if(ManagePlanningAreasLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManagePlanningAreasLink(WebDriver driver, Properties properties){
if (getElement_ManagePlanningAreasLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "ManagePlanningAreasLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ManagePlanningAreasLink(driver, properties)==null) return null;
}
ManagePlanningAreasLink.isDisplayed();
return ManagePlanningAreasLink;
}

public WebElement verifyEnabled_ManagePlanningAreasLink(Properties properties) throws Exception {
try{
ManagePlanningAreasLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ManagePlanningAreasLink.isEnabled()) {
throw new Exception("ManagePlanningAreasLink is not Enabled");
}
return ManagePlanningAreasLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManagePlanningAreasLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "ManagePlanningAreasLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ManagePlanningAreasLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ManagePlanningAreasLink).perform();
ManagePlanningAreasLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManageServiceScheduleLink(Properties properties){
ManageServiceScheduleLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManageServiceScheduleLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ManageServiceScheduleLink).click(ManageServiceScheduleLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManageServiceScheduleLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ManageServiceScheduleLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ManageServiceScheduleLink(){
return ManageServiceScheduleLink.getText();
}

public void assertText_ManageServiceScheduleLink(String expectedValue){
Assert.assertEquals(expectedValue, ManageServiceScheduleLink.getText());
}

public boolean verifyText_ManageServiceScheduleLink(String expectedValue){
if(ManageServiceScheduleLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ManageServiceScheduleLink(String attributeName, String expectedValue){
if(ManageServiceScheduleLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManageServiceScheduleLink(WebDriver driver, Properties properties){
if (getElement_ManageServiceScheduleLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "ManageServiceScheduleLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ManageServiceScheduleLink(driver, properties)==null) return null;
}
ManageServiceScheduleLink.isDisplayed();
return ManageServiceScheduleLink;
}

public WebElement verifyEnabled_ManageServiceScheduleLink(Properties properties) throws Exception {
try{
ManageServiceScheduleLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ManageServiceScheduleLink.isEnabled()) {
throw new Exception("ManageServiceScheduleLink is not Enabled");
}
return ManageServiceScheduleLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManageServiceScheduleLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "ManageServiceScheduleLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ManageServiceScheduleLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ManageServiceScheduleLink).perform();
ManageServiceScheduleLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchProcedureCodeLink(Properties properties){
SearchProcedureCodeLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchProcedureCodeLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchProcedureCodeLink).click(SearchProcedureCodeLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchProcedureCodeLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchProcedureCodeLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchProcedureCodeLink(){
return SearchProcedureCodeLink.getText();
}

public void assertText_SearchProcedureCodeLink(String expectedValue){
Assert.assertEquals(expectedValue, SearchProcedureCodeLink.getText());
}

public boolean verifyText_SearchProcedureCodeLink(String expectedValue){
if(SearchProcedureCodeLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchProcedureCodeLink(String attributeName, String expectedValue){
if(SearchProcedureCodeLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchProcedureCodeLink(WebDriver driver, Properties properties){
if (getElement_SearchProcedureCodeLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "SearchProcedureCodeLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchProcedureCodeLink(driver, properties)==null) return null;
}
SearchProcedureCodeLink.isDisplayed();
return SearchProcedureCodeLink;
}

public WebElement verifyEnabled_SearchProcedureCodeLink(Properties properties) throws Exception {
try{
SearchProcedureCodeLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchProcedureCodeLink.isEnabled()) {
throw new Exception("SearchProcedureCodeLink is not Enabled");
}
return SearchProcedureCodeLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchProcedureCodeLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "SearchProcedureCodeLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchProcedureCodeLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchProcedureCodeLink).perform();
SearchProcedureCodeLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChangeMobilePWLink(Properties properties){
ChangeMobilePWLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChangeMobilePWLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ChangeMobilePWLink).click(ChangeMobilePWLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChangeMobilePWLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ChangeMobilePWLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ChangeMobilePWLink(){
return ChangeMobilePWLink.getText();
}

public void assertText_ChangeMobilePWLink(String expectedValue){
Assert.assertEquals(expectedValue, ChangeMobilePWLink.getText());
}

public boolean verifyText_ChangeMobilePWLink(String expectedValue){
if(ChangeMobilePWLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ChangeMobilePWLink(String attributeName, String expectedValue){
if(ChangeMobilePWLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ChangeMobilePWLink(WebDriver driver, Properties properties){
if (getElement_ChangeMobilePWLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "ChangeMobilePWLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ChangeMobilePWLink(driver, properties)==null) return null;
}
ChangeMobilePWLink.isDisplayed();
return ChangeMobilePWLink;
}

public WebElement verifyEnabled_ChangeMobilePWLink(Properties properties) throws Exception {
try{
ChangeMobilePWLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ChangeMobilePWLink.isEnabled()) {
throw new Exception("ChangeMobilePWLink is not Enabled");
}
return ChangeMobilePWLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ChangeMobilePWLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "ChangeMobilePWLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ChangeMobilePWLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ChangeMobilePWLink).perform();
ChangeMobilePWLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HealthUnitLink(Properties properties){
HealthUnitLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HealthUnitLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HealthUnitLink).click(HealthUnitLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HealthUnitLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HealthUnitLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HealthUnitLink(){
return HealthUnitLink.getText();
}

public void assertText_HealthUnitLink(String expectedValue){
Assert.assertEquals(expectedValue, HealthUnitLink.getText());
}

public boolean verifyText_HealthUnitLink(String expectedValue){
if(HealthUnitLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HealthUnitLink(String attributeName, String expectedValue){
if(HealthUnitLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HealthUnitLink(WebDriver driver, Properties properties){
if (getElement_HealthUnitLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "HealthUnitLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HealthUnitLink(driver, properties)==null) return null;
}
HealthUnitLink.isDisplayed();
return HealthUnitLink;
}

public WebElement verifyEnabled_HealthUnitLink(Properties properties) throws Exception {
try{
HealthUnitLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HealthUnitLink.isEnabled()) {
throw new Exception("HealthUnitLink is not Enabled");
}
return HealthUnitLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HealthUnitLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "HealthUnitLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HealthUnitLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HealthUnitLink).perform();
HealthUnitLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewPHULink(Properties properties){
NewPHULink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewPHULink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewPHULink).click(NewPHULink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewPHULink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewPHULink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NewPHULink(){
return NewPHULink.getText();
}

public void assertText_NewPHULink(String expectedValue){
Assert.assertEquals(expectedValue, NewPHULink.getText());
}

public boolean verifyText_NewPHULink(String expectedValue){
if(NewPHULink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NewPHULink(String attributeName, String expectedValue){
if(NewPHULink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewPHULink(WebDriver driver, Properties properties){
if (getElement_NewPHULink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "NewPHULink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewPHULink(driver, properties)==null) return null;
}
NewPHULink.isDisplayed();
return NewPHULink;
}

public WebElement verifyEnabled_NewPHULink(Properties properties) throws Exception {
try{
NewPHULink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewPHULink.isEnabled()) {
throw new Exception("NewPHULink is not Enabled");
}
return NewPHULink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewPHULink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "NewPHULink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NewPHULink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewPHULink).perform();
NewPHULink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ListPHULink(Properties properties){
ListPHULink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ListPHULink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ListPHULink).click(ListPHULink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ListPHULink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ListPHULink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ListPHULink(){
return ListPHULink.getText();
}

public void assertText_ListPHULink(String expectedValue){
Assert.assertEquals(expectedValue, ListPHULink.getText());
}

public boolean verifyText_ListPHULink(String expectedValue){
if(ListPHULink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ListPHULink(String attributeName, String expectedValue){
if(ListPHULink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ListPHULink(WebDriver driver, Properties properties){
if (getElement_ListPHULink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "ListPHULink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ListPHULink(driver, properties)==null) return null;
}
ListPHULink.isDisplayed();
return ListPHULink;
}

public WebElement verifyEnabled_ListPHULink(Properties properties) throws Exception {
try{
ListPHULink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ListPHULink.isEnabled()) {
throw new Exception("ListPHULink is not Enabled");
}
return ListPHULink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ListPHULink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "ListPHULink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ListPHULink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ListPHULink).perform();
ListPHULink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewMainOfficeLink(Properties properties){
NewMainOfficeLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewMainOfficeLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewMainOfficeLink).click(NewMainOfficeLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewMainOfficeLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewMainOfficeLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NewMainOfficeLink(){
return NewMainOfficeLink.getText();
}

public void assertText_NewMainOfficeLink(String expectedValue){
Assert.assertEquals(expectedValue, NewMainOfficeLink.getText());
}

public boolean verifyText_NewMainOfficeLink(String expectedValue){
if(NewMainOfficeLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NewMainOfficeLink(String attributeName, String expectedValue){
if(NewMainOfficeLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewMainOfficeLink(WebDriver driver, Properties properties){
if (getElement_NewMainOfficeLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "NewMainOfficeLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewMainOfficeLink(driver, properties)==null) return null;
}
NewMainOfficeLink.isDisplayed();
return NewMainOfficeLink;
}

public WebElement verifyEnabled_NewMainOfficeLink(Properties properties) throws Exception {
try{
NewMainOfficeLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewMainOfficeLink.isEnabled()) {
throw new Exception("NewMainOfficeLink is not Enabled");
}
return NewMainOfficeLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewMainOfficeLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "NewMainOfficeLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NewMainOfficeLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewMainOfficeLink).perform();
NewMainOfficeLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditMainOfficeLink(Properties properties){
EditMainOfficeLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditMainOfficeLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditMainOfficeLink).click(EditMainOfficeLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditMainOfficeLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditMainOfficeLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EditMainOfficeLink(){
return EditMainOfficeLink.getText();
}

public void assertText_EditMainOfficeLink(String expectedValue){
Assert.assertEquals(expectedValue, EditMainOfficeLink.getText());
}

public boolean verifyText_EditMainOfficeLink(String expectedValue){
if(EditMainOfficeLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EditMainOfficeLink(String attributeName, String expectedValue){
if(EditMainOfficeLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditMainOfficeLink(WebDriver driver, Properties properties){
if (getElement_EditMainOfficeLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "EditMainOfficeLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditMainOfficeLink(driver, properties)==null) return null;
}
EditMainOfficeLink.isDisplayed();
return EditMainOfficeLink;
}

public WebElement verifyEnabled_EditMainOfficeLink(Properties properties) throws Exception {
try{
EditMainOfficeLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditMainOfficeLink.isEnabled()) {
throw new Exception("EditMainOfficeLink is not Enabled");
}
return EditMainOfficeLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditMainOfficeLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "EditMainOfficeLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EditMainOfficeLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditMainOfficeLink).perform();
EditMainOfficeLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewNonMainOfficeLink(Properties properties){
NewNonMainOfficeLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewNonMainOfficeLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewNonMainOfficeLink).click(NewNonMainOfficeLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewNonMainOfficeLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewNonMainOfficeLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NewNonMainOfficeLink(){
return NewNonMainOfficeLink.getText();
}

public void assertText_NewNonMainOfficeLink(String expectedValue){
Assert.assertEquals(expectedValue, NewNonMainOfficeLink.getText());
}

public boolean verifyText_NewNonMainOfficeLink(String expectedValue){
if(NewNonMainOfficeLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NewNonMainOfficeLink(String attributeName, String expectedValue){
if(NewNonMainOfficeLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewNonMainOfficeLink(WebDriver driver, Properties properties){
if (getElement_NewNonMainOfficeLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "NewNonMainOfficeLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewNonMainOfficeLink(driver, properties)==null) return null;
}
NewNonMainOfficeLink.isDisplayed();
return NewNonMainOfficeLink;
}

public WebElement verifyEnabled_NewNonMainOfficeLink(Properties properties) throws Exception {
try{
NewNonMainOfficeLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewNonMainOfficeLink.isEnabled()) {
throw new Exception("NewNonMainOfficeLink is not Enabled");
}
return NewNonMainOfficeLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewNonMainOfficeLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "NewNonMainOfficeLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NewNonMainOfficeLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewNonMainOfficeLink).perform();
NewNonMainOfficeLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditNonMainOfficeLink(Properties properties){
EditNonMainOfficeLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditNonMainOfficeLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditNonMainOfficeLink).click(EditNonMainOfficeLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditNonMainOfficeLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditNonMainOfficeLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EditNonMainOfficeLink(){
return EditNonMainOfficeLink.getText();
}

public void assertText_EditNonMainOfficeLink(String expectedValue){
Assert.assertEquals(expectedValue, EditNonMainOfficeLink.getText());
}

public boolean verifyText_EditNonMainOfficeLink(String expectedValue){
if(EditNonMainOfficeLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EditNonMainOfficeLink(String attributeName, String expectedValue){
if(EditNonMainOfficeLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditNonMainOfficeLink(WebDriver driver, Properties properties){
if (getElement_EditNonMainOfficeLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "EditNonMainOfficeLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditNonMainOfficeLink(driver, properties)==null) return null;
}
EditNonMainOfficeLink.isDisplayed();
return EditNonMainOfficeLink;
}

public WebElement verifyEnabled_EditNonMainOfficeLink(Properties properties) throws Exception {
try{
EditNonMainOfficeLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditNonMainOfficeLink.isEnabled()) {
throw new Exception("EditNonMainOfficeLink is not Enabled");
}
return EditNonMainOfficeLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditNonMainOfficeLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "EditNonMainOfficeLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EditNonMainOfficeLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditNonMainOfficeLink).perform();
EditNonMainOfficeLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LogoutLink(Properties properties){
LogoutLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LogoutLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LogoutLink).click(LogoutLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LogoutLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LogoutLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LogoutLink(){
return LogoutLink.getText();
}

public void assertText_LogoutLink(String expectedValue){
Assert.assertEquals(expectedValue, LogoutLink.getText());
}

public boolean verifyText_LogoutLink(String expectedValue){
if(LogoutLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LogoutLink(String attributeName, String expectedValue){
if(LogoutLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LogoutLink(WebDriver driver, Properties properties){
if (getElement_LogoutLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SharedPg.PAGE, "LogoutLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LogoutLink(driver, properties)==null) return null;
}
LogoutLink.isDisplayed();
return LogoutLink;
}

public WebElement verifyEnabled_LogoutLink(Properties properties) throws Exception {
try{
LogoutLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LogoutLink.isEnabled()) {
throw new Exception("LogoutLink is not Enabled");
}
return LogoutLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LogoutLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SharedPg.PAGE, "LogoutLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LogoutLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LogoutLink).perform();
LogoutLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "SharedPg [SkipToContentLink]";
if (verifyPresent_SkipToContentLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SharedPg [ClaimSearchTypeDropDown]";
if (verifyPresent_ClaimSearchTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SharedPg [ClaimSearchCriteriaTextBox]";
if (verifyPresent_ClaimSearchCriteriaTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SharedPg [ClaimSearchButton]";
if (verifyPresent_ClaimSearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SharedPg [HomeLink]";
if (verifyPresent_HomeLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SharedPg [ClientSearchLink]";
if (verifyPresent_ClientSearchLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SharedPg [CaseLink]";
if (verifyPresent_CaseLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SharedPg [ScreeningLink]";
if (verifyPresent_ScreeningLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SharedPg [ProviderLink]";
if (verifyPresent_ProviderLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SharedPg [FacilityExpandedLink]";
if (verifyPresent_FacilityExpandedLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SharedPg [FacilityLink]";
if (verifyPresent_FacilityLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SharedPg [ManageUserRolesLink]";
if (verifyPresent_ManageUserRolesLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SharedPg [UserTablesLink]";
if (verifyPresent_UserTablesLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SharedPg [HealthUnitLink]";
if (verifyPresent_HealthUnitLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SharedPg [LogoutLink]";
if (verifyPresent_LogoutLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
