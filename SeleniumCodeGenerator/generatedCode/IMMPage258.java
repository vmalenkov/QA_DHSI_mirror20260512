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
public class IMMPage258 extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='EPHSmainNav']/table/tbody/tr/td[5]/a")
private WebElement ImmunizationLabel;
private String defaultvalue_ImmunizationLabel = "Immunization";
public String defaultvalue_ImmunizationLabel (){
return defaultvalue_ImmunizationLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='1']")
private WebElement ClientLink;

@FindBy(how=How.XPATH, using=".//*[@id='1_1']")
private WebElement SearchClientLink;

@FindBy(how=How.XPATH, using=".//*[@id='1_2']")
private WebElement ClientDetailsLink;

@FindBy(how=How.XPATH, using=".//*[@id='1_2_1']")
private WebElement PersonelInfoLink;

@FindBy(how=How.XPATH, using=".//*[@id='1_2_2']")
private WebElement OccupationEducationLink;

@FindBy(how=How.XPATH, using=".//*[@id='1_3']")
private WebElement ClientWarningsLink;

@FindBy(how=How.XPATH, using=".//*[@id='1_4']")
private WebElement ClientRelationshipsLink;

@FindBy(how=How.XPATH, using=".//*[@id='1_12']")
private WebElement ClientMergeLink;

@FindBy(how=How.XPATH, using=".//*[@id='1_13']")
private WebElement ResolvedClientMatchesLink;

@FindBy(how=How.XPATH, using=".//*[@id='2']")
private WebElement CohortLink;

@FindBy(how=How.XPATH, using=".//*[@id='2_1']")
private WebElement SearchCohortsLink;

@FindBy(how=How.XPATH, using=".//*[@id='2_2']")
private WebElement UpdateCohortLink;

@FindBy(how=How.XPATH, using=".//*[@id='3']")
private WebElement ImmunizationsLink;

@FindBy(how=How.XPATH, using=".//*[@id='3_1']")
private WebElement RecordUpdateImmsLink;

@FindBy(how=How.XPATH, using=".//*[@id='3_1']")
private WebElement ImmunizationProfileLink;

@FindBy(how=How.XPATH, using=".//*[@id='3_2']")
private WebElement SpecialConsiderationsLink;

@FindBy(how=How.XPATH, using=".//*[@id='3_5']")
private WebElement MassImmunizationEventsLink;

@FindBy(how=How.XPATH, using=".//*[@id='3_11']")
private WebElement EncounterDetailsLink;

@FindBy(how=How.XPATH, using=".//*[@id='3_12']")
private WebElement SubjectSummaryLink;

@FindBy(how=How.XPATH, using=".//*[@id='6']")
private WebElement NotesLink;

@FindBy(how=How.XPATH, using=".//*[@id='9']")
private WebElement ReportingAnalysisLink;

@FindBy(how=How.XPATH, using=".//*[@id='9_1']")
private WebElement StandardReportsLink;

@FindBy(how=How.XPATH, using=".//*[@id='9_2']")
private WebElement AdhocReportsLink;

@FindBy(how=How.XPATH, using=".//*[@id='9_3']")
private WebElement SearchReminderRecallLink;

@FindBy(how=How.XPATH, using=".//*[@id='9_4']")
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
try{
ImmunizationLabel.isDisplayed();
return ImmunizationLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ClientLink.isDisplayed();
return ClientLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SearchClientLink.isDisplayed();
return SearchClientLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ClientDetailsLink.isDisplayed();
return ClientDetailsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
PersonelInfoLink.isDisplayed();
return PersonelInfoLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
OccupationEducationLink.isDisplayed();
return OccupationEducationLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ClientWarningsLink.isDisplayed();
return ClientWarningsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ClientRelationshipsLink.isDisplayed();
return ClientRelationshipsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ClientMergeLink.isDisplayed();
return ClientMergeLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ResolvedClientMatchesLink.isDisplayed();
return ResolvedClientMatchesLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
CohortLink.isDisplayed();
return CohortLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SearchCohortsLink.isDisplayed();
return SearchCohortsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
UpdateCohortLink.isDisplayed();
return UpdateCohortLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ImmunizationsLink.isDisplayed();
return ImmunizationsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
RecordUpdateImmsLink.isDisplayed();
return RecordUpdateImmsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ImmunizationProfileLink.isDisplayed();
return ImmunizationProfileLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SpecialConsiderationsLink.isDisplayed();
return SpecialConsiderationsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
MassImmunizationEventsLink.isDisplayed();
return MassImmunizationEventsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
EncounterDetailsLink.isDisplayed();
return EncounterDetailsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SubjectSummaryLink.isDisplayed();
return SubjectSummaryLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
NotesLink.isDisplayed();
return NotesLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ReportingAnalysisLink.isDisplayed();
return ReportingAnalysisLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
StandardReportsLink.isDisplayed();
return StandardReportsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AdhocReportsLink.isDisplayed();
return AdhocReportsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SearchReminderRecallLink.isDisplayed();
return SearchReminderRecallLink;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
CreateReminderRecallLink.isDisplayed();
return CreateReminderRecallLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CreateReminderRecallLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateReminderRecallLink).perform();
CreateReminderRecallLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
