package pageObjects.PEAR;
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

public class PR2003Page extends  pageObjects.BasePage {

public static final String PAGE = "PEAR.PR2003Page";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_pear.json";

@SearchWith (inPage = PR2003Page.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Report_LegalFooterLabel")
private WebElement Report_LegalFooterLabel;

public void click_Report_LegalFooterLabel(Properties properties){
Report_LegalFooterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Report_LegalFooterLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Report_LegalFooterLabel).click(Report_LegalFooterLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Report_LegalFooterLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Report_LegalFooterLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Report_LegalFooterLabel(){
return Report_LegalFooterLabel.getText();
}

public void assertText_Report_LegalFooterLabel(String expectedValue){
Assert.assertEquals(expectedValue, Report_LegalFooterLabel.getText());
}

public boolean verifyText_Report_LegalFooterLabel(String expectedValue){
if(Report_LegalFooterLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Report_LegalFooterLabel(String attributeName, String expectedValue){
if(Report_LegalFooterLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Report_LegalFooterLabel(WebDriver driver, Properties properties){
if (getElement_Report_LegalFooterLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PR2003Page.PAGE, "Report_LegalFooterLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Report_LegalFooterLabel(driver, properties)==null) return null;
}
Report_LegalFooterLabel.isDisplayed();
return Report_LegalFooterLabel;
}

public WebElement verifyEnabled_Report_LegalFooterLabel(Properties properties) throws Exception {
try{
Report_LegalFooterLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Report_LegalFooterLabel.isEnabled()) {
throw new Exception("Report_LegalFooterLabel is not Enabled");
}
return Report_LegalFooterLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Report_LegalFooterLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PR2003Page.PAGE, "Report_LegalFooterLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Report_LegalFooterLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Report_LegalFooterLabel).perform();
Report_LegalFooterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

}
