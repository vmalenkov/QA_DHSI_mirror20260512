package pageObjects.Panorama;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import selenium_custom.support.pagefactory.FileBasedElementLocatorFactory;
import selenium_custom.support.pagefactory.SearchWith;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.PageFactory;
import utility.Properties;
import utility.ObjectRepository;

public class IMMPage258 extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.IMMPage258";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationLabel")
private WebElement ImmunizationLabel;
private String defaultvalue_ImmunizationLabel = "Immunization";
public String defaultvalue_ImmunizationLabel (){
return defaultvalue_ImmunizationLabel;
}


@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientLink")
private WebElement ClientLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchClientLink")
private WebElement SearchClientLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientDetailsLink")
private WebElement ClientDetailsLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PersonelInfoLink")
private WebElement PersonelInfoLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OccupationEducationLink")
private WebElement OccupationEducationLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientWarningsLink")
private WebElement ClientWarningsLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientRelationshipsLink")
private WebElement ClientRelationshipsLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientMergeLink")
private WebElement ClientMergeLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResolvedClientMatchesLink")
private WebElement ResolvedClientMatchesLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CohortLink")
private WebElement CohortLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchCohortsLink")
private WebElement SearchCohortsLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UpdateCohortLink")
private WebElement UpdateCohortLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationsLink")
private WebElement ImmunizationsLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RecordUpdateImmsLink")
private WebElement RecordUpdateImmsLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationProfileLink")
private WebElement ImmunizationProfileLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SpecialConsiderationsLink")
private WebElement SpecialConsiderationsLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MassImmunizationEventsLink")
private WebElement MassImmunizationEventsLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EncounterDetailsLink")
private WebElement EncounterDetailsLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubjectSummaryLink")
private WebElement SubjectSummaryLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotesLink")
private WebElement NotesLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportingAnalysisLink")
private WebElement ReportingAnalysisLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StandardReportsLink")
private WebElement StandardReportsLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdhocReportsLink")
private WebElement AdhocReportsLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchReminderRecallLink")
private WebElement SearchReminderRecallLink;

@SearchWith (inPage = IMMPage258.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateReminderRecallLink")
private WebElement CreateReminderRecallLink;

public void click_ImmunizationLabel(){
ImmunizationLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationLabel).click(ImmunizationLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationLabel(){
return ImmunizationLabel.getText();
}

public void assertText_ImmunizationLabel(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationLabel.getText());
}

public boolean verifyText_ImmunizationLabel(String expectedValue){
if(ImmunizationLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationLabel(String attributeName, String expectedValue){
if(ImmunizationLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationLabel(){
if (getElement_ImmunizationLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ImmunizationLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ImmunizationLabel()==null) return null;
}
ImmunizationLabel.isDisplayed();
return ImmunizationLabel;
}

public WebElement verifyEnabled_ImmunizationLabel() throws Exception {
try{
ImmunizationLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ImmunizationLabel.isEnabled()) {
throw new Exception("ImmunizationLabel is not Enabled");
}
return ImmunizationLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationLabel(){
try{
return waitForObject(this.PAGE, "ImmunizationLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationLabel).perform();
ImmunizationLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientLink(){
ClientLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientLink).click(ClientLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ClientLink(){
return ClientLink.getText();
}

public void assertText_ClientLink(String expectedValue){
Assert.assertEquals(expectedValue, ClientLink.getText());
}

public boolean verifyText_ClientLink(String expectedValue){
if(ClientLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientLink(String attributeName, String expectedValue){
if(ClientLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientLink(){
if (getElement_ClientLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientLink()==null) return null;
}
ClientLink.isDisplayed();
return ClientLink;
}

public WebElement verifyEnabled_ClientLink() throws Exception {
try{
ClientLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientLink.isEnabled()) {
throw new Exception("ClientLink is not Enabled");
}
return ClientLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientLink(){
try{
return waitForObject(this.PAGE, "ClientLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientLink).perform();
ClientLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchClientLink(){
SearchClientLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchClientLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchClientLink).click(SearchClientLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchClientLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchClientLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SearchClientLink(){
return SearchClientLink.getText();
}

public void assertText_SearchClientLink(String expectedValue){
Assert.assertEquals(expectedValue, SearchClientLink.getText());
}

public boolean verifyText_SearchClientLink(String expectedValue){
if(SearchClientLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchClientLink(String attributeName, String expectedValue){
if(SearchClientLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchClientLink(){
if (getElement_SearchClientLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SearchClientLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SearchClientLink()==null) return null;
}
SearchClientLink.isDisplayed();
return SearchClientLink;
}

public WebElement verifyEnabled_SearchClientLink() throws Exception {
try{
SearchClientLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SearchClientLink.isEnabled()) {
throw new Exception("SearchClientLink is not Enabled");
}
return SearchClientLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchClientLink(){
try{
return waitForObject(this.PAGE, "SearchClientLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchClientLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchClientLink).perform();
SearchClientLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientDetailsLink(){
ClientDetailsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientDetailsLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientDetailsLink).click(ClientDetailsLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientDetailsLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientDetailsLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ClientDetailsLink(){
return ClientDetailsLink.getText();
}

public void assertText_ClientDetailsLink(String expectedValue){
Assert.assertEquals(expectedValue, ClientDetailsLink.getText());
}

public boolean verifyText_ClientDetailsLink(String expectedValue){
if(ClientDetailsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientDetailsLink(String attributeName, String expectedValue){
if(ClientDetailsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientDetailsLink(){
if (getElement_ClientDetailsLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientDetailsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientDetailsLink()==null) return null;
}
ClientDetailsLink.isDisplayed();
return ClientDetailsLink;
}

public WebElement verifyEnabled_ClientDetailsLink() throws Exception {
try{
ClientDetailsLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientDetailsLink.isEnabled()) {
throw new Exception("ClientDetailsLink is not Enabled");
}
return ClientDetailsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientDetailsLink(){
try{
return waitForObject(this.PAGE, "ClientDetailsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientDetailsLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientDetailsLink).perform();
ClientDetailsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PersonelInfoLink(){
PersonelInfoLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PersonelInfoLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PersonelInfoLink).click(PersonelInfoLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PersonelInfoLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PersonelInfoLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PersonelInfoLink(){
return PersonelInfoLink.getText();
}

public void assertText_PersonelInfoLink(String expectedValue){
Assert.assertEquals(expectedValue, PersonelInfoLink.getText());
}

public boolean verifyText_PersonelInfoLink(String expectedValue){
if(PersonelInfoLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PersonelInfoLink(String attributeName, String expectedValue){
if(PersonelInfoLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PersonelInfoLink(){
if (getElement_PersonelInfoLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PersonelInfoLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PersonelInfoLink()==null) return null;
}
PersonelInfoLink.isDisplayed();
return PersonelInfoLink;
}

public WebElement verifyEnabled_PersonelInfoLink() throws Exception {
try{
PersonelInfoLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PersonelInfoLink.isEnabled()) {
throw new Exception("PersonelInfoLink is not Enabled");
}
return PersonelInfoLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PersonelInfoLink(){
try{
return waitForObject(this.PAGE, "PersonelInfoLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PersonelInfoLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PersonelInfoLink).perform();
PersonelInfoLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OccupationEducationLink(){
OccupationEducationLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OccupationEducationLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OccupationEducationLink).click(OccupationEducationLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OccupationEducationLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OccupationEducationLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_OccupationEducationLink(){
return OccupationEducationLink.getText();
}

public void assertText_OccupationEducationLink(String expectedValue){
Assert.assertEquals(expectedValue, OccupationEducationLink.getText());
}

public boolean verifyText_OccupationEducationLink(String expectedValue){
if(OccupationEducationLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OccupationEducationLink(String attributeName, String expectedValue){
if(OccupationEducationLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OccupationEducationLink(){
if (getElement_OccupationEducationLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "OccupationEducationLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_OccupationEducationLink()==null) return null;
}
OccupationEducationLink.isDisplayed();
return OccupationEducationLink;
}

public WebElement verifyEnabled_OccupationEducationLink() throws Exception {
try{
OccupationEducationLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!OccupationEducationLink.isEnabled()) {
throw new Exception("OccupationEducationLink is not Enabled");
}
return OccupationEducationLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OccupationEducationLink(){
try{
return waitForObject(this.PAGE, "OccupationEducationLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OccupationEducationLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OccupationEducationLink).perform();
OccupationEducationLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientWarningsLink(){
ClientWarningsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientWarningsLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientWarningsLink).click(ClientWarningsLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientWarningsLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientWarningsLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ClientWarningsLink(){
return ClientWarningsLink.getText();
}

public void assertText_ClientWarningsLink(String expectedValue){
Assert.assertEquals(expectedValue, ClientWarningsLink.getText());
}

public boolean verifyText_ClientWarningsLink(String expectedValue){
if(ClientWarningsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientWarningsLink(String attributeName, String expectedValue){
if(ClientWarningsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientWarningsLink(){
if (getElement_ClientWarningsLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientWarningsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientWarningsLink()==null) return null;
}
ClientWarningsLink.isDisplayed();
return ClientWarningsLink;
}

public WebElement verifyEnabled_ClientWarningsLink() throws Exception {
try{
ClientWarningsLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientWarningsLink.isEnabled()) {
throw new Exception("ClientWarningsLink is not Enabled");
}
return ClientWarningsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientWarningsLink(){
try{
return waitForObject(this.PAGE, "ClientWarningsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientWarningsLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientWarningsLink).perform();
ClientWarningsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientRelationshipsLink(){
ClientRelationshipsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientRelationshipsLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientRelationshipsLink).click(ClientRelationshipsLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientRelationshipsLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientRelationshipsLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ClientRelationshipsLink(){
return ClientRelationshipsLink.getText();
}

public void assertText_ClientRelationshipsLink(String expectedValue){
Assert.assertEquals(expectedValue, ClientRelationshipsLink.getText());
}

public boolean verifyText_ClientRelationshipsLink(String expectedValue){
if(ClientRelationshipsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientRelationshipsLink(String attributeName, String expectedValue){
if(ClientRelationshipsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientRelationshipsLink(){
if (getElement_ClientRelationshipsLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientRelationshipsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientRelationshipsLink()==null) return null;
}
ClientRelationshipsLink.isDisplayed();
return ClientRelationshipsLink;
}

public WebElement verifyEnabled_ClientRelationshipsLink() throws Exception {
try{
ClientRelationshipsLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientRelationshipsLink.isEnabled()) {
throw new Exception("ClientRelationshipsLink is not Enabled");
}
return ClientRelationshipsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientRelationshipsLink(){
try{
return waitForObject(this.PAGE, "ClientRelationshipsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientRelationshipsLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientRelationshipsLink).perform();
ClientRelationshipsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientMergeLink(){
ClientMergeLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientMergeLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientMergeLink).click(ClientMergeLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientMergeLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientMergeLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ClientMergeLink(){
return ClientMergeLink.getText();
}

public void assertText_ClientMergeLink(String expectedValue){
Assert.assertEquals(expectedValue, ClientMergeLink.getText());
}

public boolean verifyText_ClientMergeLink(String expectedValue){
if(ClientMergeLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientMergeLink(String attributeName, String expectedValue){
if(ClientMergeLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientMergeLink(){
if (getElement_ClientMergeLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientMergeLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientMergeLink()==null) return null;
}
ClientMergeLink.isDisplayed();
return ClientMergeLink;
}

public WebElement verifyEnabled_ClientMergeLink() throws Exception {
try{
ClientMergeLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientMergeLink.isEnabled()) {
throw new Exception("ClientMergeLink is not Enabled");
}
return ClientMergeLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientMergeLink(){
try{
return waitForObject(this.PAGE, "ClientMergeLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientMergeLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientMergeLink).perform();
ClientMergeLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResolvedClientMatchesLink(){
ResolvedClientMatchesLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResolvedClientMatchesLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ResolvedClientMatchesLink).click(ResolvedClientMatchesLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResolvedClientMatchesLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResolvedClientMatchesLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ResolvedClientMatchesLink(){
return ResolvedClientMatchesLink.getText();
}

public void assertText_ResolvedClientMatchesLink(String expectedValue){
Assert.assertEquals(expectedValue, ResolvedClientMatchesLink.getText());
}

public boolean verifyText_ResolvedClientMatchesLink(String expectedValue){
if(ResolvedClientMatchesLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ResolvedClientMatchesLink(String attributeName, String expectedValue){
if(ResolvedClientMatchesLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResolvedClientMatchesLink(){
if (getElement_ResolvedClientMatchesLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ResolvedClientMatchesLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ResolvedClientMatchesLink()==null) return null;
}
ResolvedClientMatchesLink.isDisplayed();
return ResolvedClientMatchesLink;
}

public WebElement verifyEnabled_ResolvedClientMatchesLink() throws Exception {
try{
ResolvedClientMatchesLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ResolvedClientMatchesLink.isEnabled()) {
throw new Exception("ResolvedClientMatchesLink is not Enabled");
}
return ResolvedClientMatchesLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResolvedClientMatchesLink(){
try{
return waitForObject(this.PAGE, "ResolvedClientMatchesLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ResolvedClientMatchesLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ResolvedClientMatchesLink).perform();
ResolvedClientMatchesLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CohortLink(){
CohortLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CohortLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CohortLink).click(CohortLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CohortLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CohortLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CohortLink(){
return CohortLink.getText();
}

public void assertText_CohortLink(String expectedValue){
Assert.assertEquals(expectedValue, CohortLink.getText());
}

public boolean verifyText_CohortLink(String expectedValue){
if(CohortLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CohortLink(String attributeName, String expectedValue){
if(CohortLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CohortLink(){
if (getElement_CohortLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CohortLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CohortLink()==null) return null;
}
CohortLink.isDisplayed();
return CohortLink;
}

public WebElement verifyEnabled_CohortLink() throws Exception {
try{
CohortLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CohortLink.isEnabled()) {
throw new Exception("CohortLink is not Enabled");
}
return CohortLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CohortLink(){
try{
return waitForObject(this.PAGE, "CohortLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CohortLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CohortLink).perform();
CohortLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchCohortsLink(){
SearchCohortsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchCohortsLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchCohortsLink).click(SearchCohortsLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchCohortsLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchCohortsLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SearchCohortsLink(){
return SearchCohortsLink.getText();
}

public void assertText_SearchCohortsLink(String expectedValue){
Assert.assertEquals(expectedValue, SearchCohortsLink.getText());
}

public boolean verifyText_SearchCohortsLink(String expectedValue){
if(SearchCohortsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchCohortsLink(String attributeName, String expectedValue){
if(SearchCohortsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchCohortsLink(){
if (getElement_SearchCohortsLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SearchCohortsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SearchCohortsLink()==null) return null;
}
SearchCohortsLink.isDisplayed();
return SearchCohortsLink;
}

public WebElement verifyEnabled_SearchCohortsLink() throws Exception {
try{
SearchCohortsLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SearchCohortsLink.isEnabled()) {
throw new Exception("SearchCohortsLink is not Enabled");
}
return SearchCohortsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchCohortsLink(){
try{
return waitForObject(this.PAGE, "SearchCohortsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchCohortsLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchCohortsLink).perform();
SearchCohortsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateCohortLink(){
UpdateCohortLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateCohortLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateCohortLink).click(UpdateCohortLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateCohortLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateCohortLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_UpdateCohortLink(){
return UpdateCohortLink.getText();
}

public void assertText_UpdateCohortLink(String expectedValue){
Assert.assertEquals(expectedValue, UpdateCohortLink.getText());
}

public boolean verifyText_UpdateCohortLink(String expectedValue){
if(UpdateCohortLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UpdateCohortLink(String attributeName, String expectedValue){
if(UpdateCohortLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateCohortLink(){
if (getElement_UpdateCohortLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "UpdateCohortLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_UpdateCohortLink()==null) return null;
}
UpdateCohortLink.isDisplayed();
return UpdateCohortLink;
}

public WebElement verifyEnabled_UpdateCohortLink() throws Exception {
try{
UpdateCohortLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!UpdateCohortLink.isEnabled()) {
throw new Exception("UpdateCohortLink is not Enabled");
}
return UpdateCohortLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateCohortLink(){
try{
return waitForObject(this.PAGE, "UpdateCohortLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UpdateCohortLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateCohortLink).perform();
UpdateCohortLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationsLink(){
ImmunizationsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationsLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationsLink).click(ImmunizationsLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationsLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationsLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationsLink(){
return ImmunizationsLink.getText();
}

public void assertText_ImmunizationsLink(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationsLink.getText());
}

public boolean verifyText_ImmunizationsLink(String expectedValue){
if(ImmunizationsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationsLink(String attributeName, String expectedValue){
if(ImmunizationsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationsLink(){
if (getElement_ImmunizationsLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ImmunizationsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ImmunizationsLink()==null) return null;
}
ImmunizationsLink.isDisplayed();
return ImmunizationsLink;
}

public WebElement verifyEnabled_ImmunizationsLink() throws Exception {
try{
ImmunizationsLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ImmunizationsLink.isEnabled()) {
throw new Exception("ImmunizationsLink is not Enabled");
}
return ImmunizationsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationsLink(){
try{
return waitForObject(this.PAGE, "ImmunizationsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationsLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationsLink).perform();
ImmunizationsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RecordUpdateImmsLink(){
RecordUpdateImmsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RecordUpdateImmsLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RecordUpdateImmsLink).click(RecordUpdateImmsLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RecordUpdateImmsLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RecordUpdateImmsLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RecordUpdateImmsLink(){
return RecordUpdateImmsLink.getText();
}

public void assertText_RecordUpdateImmsLink(String expectedValue){
Assert.assertEquals(expectedValue, RecordUpdateImmsLink.getText());
}

public boolean verifyText_RecordUpdateImmsLink(String expectedValue){
if(RecordUpdateImmsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RecordUpdateImmsLink(String attributeName, String expectedValue){
if(RecordUpdateImmsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RecordUpdateImmsLink(){
if (getElement_RecordUpdateImmsLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RecordUpdateImmsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RecordUpdateImmsLink()==null) return null;
}
RecordUpdateImmsLink.isDisplayed();
return RecordUpdateImmsLink;
}

public WebElement verifyEnabled_RecordUpdateImmsLink() throws Exception {
try{
RecordUpdateImmsLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RecordUpdateImmsLink.isEnabled()) {
throw new Exception("RecordUpdateImmsLink is not Enabled");
}
return RecordUpdateImmsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RecordUpdateImmsLink(){
try{
return waitForObject(this.PAGE, "RecordUpdateImmsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RecordUpdateImmsLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RecordUpdateImmsLink).perform();
RecordUpdateImmsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationProfileLink(){
ImmunizationProfileLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationProfileLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationProfileLink).click(ImmunizationProfileLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationProfileLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationProfileLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationProfileLink(){
return ImmunizationProfileLink.getText();
}

public void assertText_ImmunizationProfileLink(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationProfileLink.getText());
}

public boolean verifyText_ImmunizationProfileLink(String expectedValue){
if(ImmunizationProfileLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationProfileLink(String attributeName, String expectedValue){
if(ImmunizationProfileLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationProfileLink(){
if (getElement_ImmunizationProfileLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ImmunizationProfileLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ImmunizationProfileLink()==null) return null;
}
ImmunizationProfileLink.isDisplayed();
return ImmunizationProfileLink;
}

public WebElement verifyEnabled_ImmunizationProfileLink() throws Exception {
try{
ImmunizationProfileLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ImmunizationProfileLink.isEnabled()) {
throw new Exception("ImmunizationProfileLink is not Enabled");
}
return ImmunizationProfileLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationProfileLink(){
try{
return waitForObject(this.PAGE, "ImmunizationProfileLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationProfileLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationProfileLink).perform();
ImmunizationProfileLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SpecialConsiderationsLink(){
SpecialConsiderationsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SpecialConsiderationsLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SpecialConsiderationsLink).click(SpecialConsiderationsLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SpecialConsiderationsLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SpecialConsiderationsLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SpecialConsiderationsLink(){
return SpecialConsiderationsLink.getText();
}

public void assertText_SpecialConsiderationsLink(String expectedValue){
Assert.assertEquals(expectedValue, SpecialConsiderationsLink.getText());
}

public boolean verifyText_SpecialConsiderationsLink(String expectedValue){
if(SpecialConsiderationsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SpecialConsiderationsLink(String attributeName, String expectedValue){
if(SpecialConsiderationsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SpecialConsiderationsLink(){
if (getElement_SpecialConsiderationsLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SpecialConsiderationsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SpecialConsiderationsLink()==null) return null;
}
SpecialConsiderationsLink.isDisplayed();
return SpecialConsiderationsLink;
}

public WebElement verifyEnabled_SpecialConsiderationsLink() throws Exception {
try{
SpecialConsiderationsLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SpecialConsiderationsLink.isEnabled()) {
throw new Exception("SpecialConsiderationsLink is not Enabled");
}
return SpecialConsiderationsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SpecialConsiderationsLink(){
try{
return waitForObject(this.PAGE, "SpecialConsiderationsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SpecialConsiderationsLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SpecialConsiderationsLink).perform();
SpecialConsiderationsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MassImmunizationEventsLink(){
MassImmunizationEventsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MassImmunizationEventsLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MassImmunizationEventsLink).click(MassImmunizationEventsLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MassImmunizationEventsLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MassImmunizationEventsLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_MassImmunizationEventsLink(){
return MassImmunizationEventsLink.getText();
}

public void assertText_MassImmunizationEventsLink(String expectedValue){
Assert.assertEquals(expectedValue, MassImmunizationEventsLink.getText());
}

public boolean verifyText_MassImmunizationEventsLink(String expectedValue){
if(MassImmunizationEventsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MassImmunizationEventsLink(String attributeName, String expectedValue){
if(MassImmunizationEventsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MassImmunizationEventsLink(){
if (getElement_MassImmunizationEventsLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "MassImmunizationEventsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_MassImmunizationEventsLink()==null) return null;
}
MassImmunizationEventsLink.isDisplayed();
return MassImmunizationEventsLink;
}

public WebElement verifyEnabled_MassImmunizationEventsLink() throws Exception {
try{
MassImmunizationEventsLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!MassImmunizationEventsLink.isEnabled()) {
throw new Exception("MassImmunizationEventsLink is not Enabled");
}
return MassImmunizationEventsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MassImmunizationEventsLink(){
try{
return waitForObject(this.PAGE, "MassImmunizationEventsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MassImmunizationEventsLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MassImmunizationEventsLink).perform();
MassImmunizationEventsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EncounterDetailsLink(){
EncounterDetailsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EncounterDetailsLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EncounterDetailsLink).click(EncounterDetailsLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EncounterDetailsLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EncounterDetailsLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_EncounterDetailsLink(){
return EncounterDetailsLink.getText();
}

public void assertText_EncounterDetailsLink(String expectedValue){
Assert.assertEquals(expectedValue, EncounterDetailsLink.getText());
}

public boolean verifyText_EncounterDetailsLink(String expectedValue){
if(EncounterDetailsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EncounterDetailsLink(String attributeName, String expectedValue){
if(EncounterDetailsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EncounterDetailsLink(){
if (getElement_EncounterDetailsLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "EncounterDetailsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_EncounterDetailsLink()==null) return null;
}
EncounterDetailsLink.isDisplayed();
return EncounterDetailsLink;
}

public WebElement verifyEnabled_EncounterDetailsLink() throws Exception {
try{
EncounterDetailsLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!EncounterDetailsLink.isEnabled()) {
throw new Exception("EncounterDetailsLink is not Enabled");
}
return EncounterDetailsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EncounterDetailsLink(){
try{
return waitForObject(this.PAGE, "EncounterDetailsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EncounterDetailsLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EncounterDetailsLink).perform();
EncounterDetailsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubjectSummaryLink(){
SubjectSummaryLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubjectSummaryLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubjectSummaryLink).click(SubjectSummaryLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubjectSummaryLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubjectSummaryLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SubjectSummaryLink(){
return SubjectSummaryLink.getText();
}

public void assertText_SubjectSummaryLink(String expectedValue){
Assert.assertEquals(expectedValue, SubjectSummaryLink.getText());
}

public boolean verifyText_SubjectSummaryLink(String expectedValue){
if(SubjectSummaryLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SubjectSummaryLink(String attributeName, String expectedValue){
if(SubjectSummaryLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubjectSummaryLink(){
if (getElement_SubjectSummaryLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SubjectSummaryLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SubjectSummaryLink()==null) return null;
}
SubjectSummaryLink.isDisplayed();
return SubjectSummaryLink;
}

public WebElement verifyEnabled_SubjectSummaryLink() throws Exception {
try{
SubjectSummaryLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SubjectSummaryLink.isEnabled()) {
throw new Exception("SubjectSummaryLink is not Enabled");
}
return SubjectSummaryLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubjectSummaryLink(){
try{
return waitForObject(this.PAGE, "SubjectSummaryLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SubjectSummaryLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubjectSummaryLink).perform();
SubjectSummaryLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NotesLink(){
NotesLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NotesLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NotesLink).click(NotesLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NotesLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NotesLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_NotesLink(){
return NotesLink.getText();
}

public void assertText_NotesLink(String expectedValue){
Assert.assertEquals(expectedValue, NotesLink.getText());
}

public boolean verifyText_NotesLink(String expectedValue){
if(NotesLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NotesLink(String attributeName, String expectedValue){
if(NotesLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NotesLink(){
if (getElement_NotesLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "NotesLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_NotesLink()==null) return null;
}
NotesLink.isDisplayed();
return NotesLink;
}

public WebElement verifyEnabled_NotesLink() throws Exception {
try{
NotesLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!NotesLink.isEnabled()) {
throw new Exception("NotesLink is not Enabled");
}
return NotesLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NotesLink(){
try{
return waitForObject(this.PAGE, "NotesLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NotesLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NotesLink).perform();
NotesLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReportingAnalysisLink(){
ReportingAnalysisLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReportingAnalysisLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReportingAnalysisLink).click(ReportingAnalysisLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReportingAnalysisLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportingAnalysisLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ReportingAnalysisLink(){
return ReportingAnalysisLink.getText();
}

public void assertText_ReportingAnalysisLink(String expectedValue){
Assert.assertEquals(expectedValue, ReportingAnalysisLink.getText());
}

public boolean verifyText_ReportingAnalysisLink(String expectedValue){
if(ReportingAnalysisLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReportingAnalysisLink(String attributeName, String expectedValue){
if(ReportingAnalysisLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportingAnalysisLink(){
if (getElement_ReportingAnalysisLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReportingAnalysisLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReportingAnalysisLink()==null) return null;
}
ReportingAnalysisLink.isDisplayed();
return ReportingAnalysisLink;
}

public WebElement verifyEnabled_ReportingAnalysisLink() throws Exception {
try{
ReportingAnalysisLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReportingAnalysisLink.isEnabled()) {
throw new Exception("ReportingAnalysisLink is not Enabled");
}
return ReportingAnalysisLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportingAnalysisLink(){
try{
return waitForObject(this.PAGE, "ReportingAnalysisLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReportingAnalysisLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReportingAnalysisLink).perform();
ReportingAnalysisLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StandardReportsLink(){
StandardReportsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StandardReportsLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StandardReportsLink).click(StandardReportsLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StandardReportsLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StandardReportsLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_StandardReportsLink(){
return StandardReportsLink.getText();
}

public void assertText_StandardReportsLink(String expectedValue){
Assert.assertEquals(expectedValue, StandardReportsLink.getText());
}

public boolean verifyText_StandardReportsLink(String expectedValue){
if(StandardReportsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StandardReportsLink(String attributeName, String expectedValue){
if(StandardReportsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StandardReportsLink(){
if (getElement_StandardReportsLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "StandardReportsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_StandardReportsLink()==null) return null;
}
StandardReportsLink.isDisplayed();
return StandardReportsLink;
}

public WebElement verifyEnabled_StandardReportsLink() throws Exception {
try{
StandardReportsLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!StandardReportsLink.isEnabled()) {
throw new Exception("StandardReportsLink is not Enabled");
}
return StandardReportsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StandardReportsLink(){
try{
return waitForObject(this.PAGE, "StandardReportsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StandardReportsLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StandardReportsLink).perform();
StandardReportsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AdhocReportsLink(){
AdhocReportsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AdhocReportsLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AdhocReportsLink).click(AdhocReportsLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AdhocReportsLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AdhocReportsLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_AdhocReportsLink(){
return AdhocReportsLink.getText();
}

public void assertText_AdhocReportsLink(String expectedValue){
Assert.assertEquals(expectedValue, AdhocReportsLink.getText());
}

public boolean verifyText_AdhocReportsLink(String expectedValue){
if(AdhocReportsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdhocReportsLink(String attributeName, String expectedValue){
if(AdhocReportsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdhocReportsLink(){
if (getElement_AdhocReportsLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AdhocReportsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AdhocReportsLink()==null) return null;
}
AdhocReportsLink.isDisplayed();
return AdhocReportsLink;
}

public WebElement verifyEnabled_AdhocReportsLink() throws Exception {
try{
AdhocReportsLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AdhocReportsLink.isEnabled()) {
throw new Exception("AdhocReportsLink is not Enabled");
}
return AdhocReportsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdhocReportsLink(){
try{
return waitForObject(this.PAGE, "AdhocReportsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdhocReportsLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AdhocReportsLink).perform();
AdhocReportsLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchReminderRecallLink(){
SearchReminderRecallLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchReminderRecallLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchReminderRecallLink).click(SearchReminderRecallLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchReminderRecallLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchReminderRecallLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SearchReminderRecallLink(){
return SearchReminderRecallLink.getText();
}

public void assertText_SearchReminderRecallLink(String expectedValue){
Assert.assertEquals(expectedValue, SearchReminderRecallLink.getText());
}

public boolean verifyText_SearchReminderRecallLink(String expectedValue){
if(SearchReminderRecallLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchReminderRecallLink(String attributeName, String expectedValue){
if(SearchReminderRecallLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchReminderRecallLink(){
if (getElement_SearchReminderRecallLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SearchReminderRecallLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SearchReminderRecallLink()==null) return null;
}
SearchReminderRecallLink.isDisplayed();
return SearchReminderRecallLink;
}

public WebElement verifyEnabled_SearchReminderRecallLink() throws Exception {
try{
SearchReminderRecallLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SearchReminderRecallLink.isEnabled()) {
throw new Exception("SearchReminderRecallLink is not Enabled");
}
return SearchReminderRecallLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchReminderRecallLink(){
try{
return waitForObject(this.PAGE, "SearchReminderRecallLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchReminderRecallLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchReminderRecallLink).perform();
SearchReminderRecallLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateReminderRecallLink(){
CreateReminderRecallLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateReminderRecallLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateReminderRecallLink).click(CreateReminderRecallLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateReminderRecallLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateReminderRecallLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CreateReminderRecallLink(){
return CreateReminderRecallLink.getText();
}

public void assertText_CreateReminderRecallLink(String expectedValue){
Assert.assertEquals(expectedValue, CreateReminderRecallLink.getText());
}

public boolean verifyText_CreateReminderRecallLink(String expectedValue){
if(CreateReminderRecallLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CreateReminderRecallLink(String attributeName, String expectedValue){
if(CreateReminderRecallLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateReminderRecallLink(){
if (getElement_CreateReminderRecallLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CreateReminderRecallLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CreateReminderRecallLink()==null) return null;
}
CreateReminderRecallLink.isDisplayed();
return CreateReminderRecallLink;
}

public WebElement verifyEnabled_CreateReminderRecallLink() throws Exception {
try{
CreateReminderRecallLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CreateReminderRecallLink.isEnabled()) {
throw new Exception("CreateReminderRecallLink is not Enabled");
}
return CreateReminderRecallLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateReminderRecallLink(){
try{
return waitForObject(this.PAGE, "CreateReminderRecallLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CreateReminderRecallLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateReminderRecallLink).perform();
CreateReminderRecallLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "IMMPage258 [ImmunizationLabel]";
if (verifyPresent_ImmunizationLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [ClientLink]";
if (verifyPresent_ClientLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [SearchClientLink]";
if (verifyPresent_SearchClientLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [ClientDetailsLink]";
if (verifyPresent_ClientDetailsLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [PersonelInfoLink]";
if (verifyPresent_PersonelInfoLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [OccupationEducationLink]";
if (verifyPresent_OccupationEducationLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [ClientWarningsLink]";
if (verifyPresent_ClientWarningsLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [ClientRelationshipsLink]";
if (verifyPresent_ClientRelationshipsLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [ClientMergeLink]";
if (verifyPresent_ClientMergeLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [ResolvedClientMatchesLink]";
if (verifyPresent_ResolvedClientMatchesLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [CohortLink]";
if (verifyPresent_CohortLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [SearchCohortsLink]";
if (verifyPresent_SearchCohortsLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [UpdateCohortLink]";
if (verifyPresent_UpdateCohortLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [ImmunizationsLink]";
if (verifyPresent_ImmunizationsLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [RecordUpdateImmsLink]";
if (verifyPresent_RecordUpdateImmsLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [ImmunizationProfileLink]";
if (verifyPresent_ImmunizationProfileLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [SpecialConsiderationsLink]";
if (verifyPresent_SpecialConsiderationsLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [MassImmunizationEventsLink]";
if (verifyPresent_MassImmunizationEventsLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [EncounterDetailsLink]";
if (verifyPresent_EncounterDetailsLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [SubjectSummaryLink]";
if (verifyPresent_SubjectSummaryLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [NotesLink]";
if (verifyPresent_NotesLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [ReportingAnalysisLink]";
if (verifyPresent_ReportingAnalysisLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [StandardReportsLink]";
if (verifyPresent_StandardReportsLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [AdhocReportsLink]";
if (verifyPresent_AdhocReportsLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [SearchReminderRecallLink]";
if (verifyPresent_SearchReminderRecallLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMMPage258 [CreateReminderRecallLink]";
if (verifyPresent_CreateReminderRecallLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
