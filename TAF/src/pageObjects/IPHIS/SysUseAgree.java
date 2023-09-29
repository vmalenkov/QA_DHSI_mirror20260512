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

public class SysUseAgree extends  pageObjects.BasePage {

public static final String PAGE = "IPHIS.SysUseAgree";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_IPHIS.json";

@SearchWith (inPage = SysUseAgree.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IacceptButton")
private WebElement IacceptButton;

public void click_IacceptButton(Properties properties){
IacceptButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IacceptButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(IacceptButton).click(IacceptButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IacceptButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", IacceptButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_IacceptButton(String attributeName, String expectedValue){
if(IacceptButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IacceptButton(WebDriver driver, Properties properties){
if (getElement_IacceptButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SysUseAgree.PAGE, "IacceptButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_IacceptButton(driver, properties)==null) return null;
}
IacceptButton.isDisplayed();
return IacceptButton;
}

public WebElement verifyEnabled_IacceptButton(Properties properties) throws Exception {
try{
IacceptButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!IacceptButton.isEnabled()) {
throw new Exception("IacceptButton is not Enabled");
}
return IacceptButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IacceptButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SysUseAgree.PAGE, "IacceptButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "SysUseAgree [IacceptButton]";
if (verifyPresent_IacceptButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
