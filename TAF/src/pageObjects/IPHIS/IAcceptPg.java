package pageObjects.IPHIS;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import selenium_custom.support.pagefactory.FileBasedElementLocatorFactory;
import selenium_custom.support.pagefactory.SearchWith;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.support.PageFactory;
import utility.Properties;
import utility.ObjectRepository;

public class IAcceptPg extends  pageObjects.BasePage {

public static final String PAGE = "IPHIS.IAcceptPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_IPHIS.json";

@SearchWith (inPage = IAcceptPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IAcceptButton")
private WebElement IAcceptButton;

public void click_IAcceptButton(Properties properties){
IAcceptButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IAcceptButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(IAcceptButton).click(IAcceptButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IAcceptButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", IAcceptButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_IAcceptButton(String attributeName, String expectedValue){
if(IAcceptButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IAcceptButton(WebDriver driver, Properties properties){
if (getElement_IAcceptButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IAcceptPg.PAGE, "IAcceptButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_IAcceptButton(driver, properties)==null) return null;
}
IAcceptButton.isDisplayed();
return IAcceptButton;
}

public WebElement verifyEnabled_IAcceptButton(Properties properties) throws Exception {
try{
IAcceptButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!IAcceptButton.isEnabled()) {
throw new Exception("IAcceptButton is not Enabled");
}
return IAcceptButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IAcceptButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IAcceptPg.PAGE, "IAcceptButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "IAcceptPg [IAcceptButton]";
if (verifyPresent_IAcceptButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
