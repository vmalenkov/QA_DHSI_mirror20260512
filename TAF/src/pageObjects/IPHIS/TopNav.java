package pageObjects.IPHIS;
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

public class TopNav extends  pageObjects.BasePage {

public static final String PAGE = "IPHIS.TopNav";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_IPHIS.json";

@SearchWith (inPage = TopNav.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HomeLink")
private WebElement HomeLink;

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
ObjectRepository.updateRepository(TopNav.PAGE, "HomeLink");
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
return waitForObject(driver, properties, TopNav.PAGE, "HomeLink");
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
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "TopNav [HomeLink]";
if (verifyPresent_HomeLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
