package pageObjects.ICON;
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

public class ReviewPage extends  pageObjects.BasePage {

public static final String PAGE = "ICON.ReviewPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_icon.json";

@SearchWith (inPage = ReviewPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitImmunizationsButton")
private WebElement SubmitImmunizationsButton;

public void click_SubmitImmunizationsButton(Properties properties){
SubmitImmunizationsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitImmunizationsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitImmunizationsButton).click(SubmitImmunizationsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitImmunizationsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitImmunizationsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitImmunizationsButton(String attributeName, String expectedValue){
if(SubmitImmunizationsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitImmunizationsButton(WebDriver driver, Properties properties){
if (getElement_SubmitImmunizationsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ReviewPage.PAGE, "SubmitImmunizationsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubmitImmunizationsButton(driver, properties)==null) return null;
}
SubmitImmunizationsButton.isDisplayed();
return SubmitImmunizationsButton;
}

public WebElement verifyEnabled_SubmitImmunizationsButton(Properties properties) throws Exception {
try{
SubmitImmunizationsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubmitImmunizationsButton.isEnabled()) {
throw new Exception("SubmitImmunizationsButton is not Enabled");
}
return SubmitImmunizationsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitImmunizationsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ReviewPage.PAGE, "SubmitImmunizationsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ReviewPage [SubmitImmunizationsButton]";
if (verifyPresent_SubmitImmunizationsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
