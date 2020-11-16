package pageObjects.CCM;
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

public class Investigations extends  pageObjects.BasePage {

public static final String PAGE = "CCM.Investigations";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CCM.json";

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InvestigationTitleLink")
private WebElement InvestigationTitleLink;

public void click_InvestigationTitleLink(Properties properties){
InvestigationTitleLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationTitleLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvestigationTitleLink).click(InvestigationTitleLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationTitleLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InvestigationTitleLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InvestigationTitleLink(){
return InvestigationTitleLink.getText();
}

public void assertText_InvestigationTitleLink(String expectedValue){
Assert.assertEquals(expectedValue, InvestigationTitleLink.getText());
}

public boolean verifyText_InvestigationTitleLink(String expectedValue){
if(InvestigationTitleLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InvestigationTitleLink(String attributeName, String expectedValue){
if(InvestigationTitleLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InvestigationTitleLink(WebDriver driver, Properties properties){
if (getElement_InvestigationTitleLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "InvestigationTitleLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InvestigationTitleLink(driver, properties)==null) return null;
}
InvestigationTitleLink.isDisplayed();
return InvestigationTitleLink;
}

public WebElement verifyEnabled_InvestigationTitleLink(Properties properties) throws Exception {
try{
InvestigationTitleLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InvestigationTitleLink.isEnabled()) {
throw new Exception("InvestigationTitleLink is not Enabled");
}
return InvestigationTitleLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InvestigationTitleLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "InvestigationTitleLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InvestigationTitleLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvestigationTitleLink).perform();
InvestigationTitleLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "Investigations [InvestigationTitleLink]";
if (verifyPresent_InvestigationTitleLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
