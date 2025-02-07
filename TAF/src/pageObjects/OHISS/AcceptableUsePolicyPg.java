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

public class AcceptableUsePolicyPg extends  pageObjects.BasePage {

public static final String PAGE = "OHISS.AcceptableUsePolicyPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_OHISS.json";

@SearchWith (inPage = AcceptableUsePolicyPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AcceptButton")
private WebElement AcceptButton;

public void click_AcceptButton(Properties properties){
AcceptButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AcceptButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AcceptButton).click(AcceptButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AcceptButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AcceptButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AcceptButton(String attributeName, String expectedValue){
if(AcceptButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AcceptButton(WebDriver driver, Properties properties){
if (getElement_AcceptButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(AcceptableUsePolicyPg.PAGE, "AcceptButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AcceptButton(driver, properties)==null) return null;
}
AcceptButton.isDisplayed();
return AcceptButton;
}

public WebElement verifyEnabled_AcceptButton(Properties properties) throws Exception {
try{
AcceptButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AcceptButton.isEnabled()) {
throw new Exception("AcceptButton is not Enabled");
}
return AcceptButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AcceptButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, AcceptableUsePolicyPg.PAGE, "AcceptButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "AcceptableUsePolicyPg [AcceptButton]";
if (verifyPresent_AcceptButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
