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

public class CaseSrhResult extends  pageObjects.BasePage {

public static final String PAGE = "IPHIS.CaseSrhResult";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_IPHIS.json";

@SearchWith (inPage = CaseSrhResult.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OutbreakNumber_HeaderTextBox")
private WebElement OutbreakNumber_HeaderTextBox;

public void fill_OutbreakNumber_HeaderTextBox(String expectedValue, long millis) throws Exception {
OutbreakNumber_HeaderTextBox.clear();
if(expectedValue.trim().length()>0){
OutbreakNumber_HeaderTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OutbreakNumber_HeaderTextBox(Properties properties){
OutbreakNumber_HeaderTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OutbreakNumber_HeaderTextBox(Properties properties){
OutbreakNumber_HeaderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OutbreakNumber_HeaderTextBox(){
return OutbreakNumber_HeaderTextBox.getAttribute("value");
}

public void assertText_OutbreakNumber_HeaderTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OutbreakNumber_HeaderTextBox.getText());
}

public boolean verifyText_OutbreakNumber_HeaderTextBox(String expectedValue){
if(OutbreakNumber_HeaderTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OutbreakNumber_HeaderTextBox(String attributeName, String expectedValue){
if(OutbreakNumber_HeaderTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OutbreakNumber_HeaderTextBox(WebDriver driver, Properties properties){
if (getElement_OutbreakNumber_HeaderTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CaseSrhResult.PAGE, "OutbreakNumber_HeaderTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OutbreakNumber_HeaderTextBox(driver, properties)==null) return null;
}
OutbreakNumber_HeaderTextBox.isDisplayed();
return OutbreakNumber_HeaderTextBox;
}

public WebElement verifyEnabled_OutbreakNumber_HeaderTextBox(Properties properties) throws Exception {
try{
OutbreakNumber_HeaderTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OutbreakNumber_HeaderTextBox.isEnabled()) {
throw new Exception("OutbreakNumber_HeaderTextBox is not Enabled");
}
return OutbreakNumber_HeaderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OutbreakNumber_HeaderTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CaseSrhResult.PAGE, "OutbreakNumber_HeaderTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OutbreakNumber_HeaderTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OutbreakNumber_HeaderTextBox).perform();
OutbreakNumber_HeaderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "CaseSrhResult [OutbreakNumber_HeaderTextBox]";
if (verifyPresent_OutbreakNumber_HeaderTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
