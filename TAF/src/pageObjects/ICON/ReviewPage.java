package pageObjects.ICON;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import utility.Properties;
public class ReviewPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='review-submit']")
private WebElement SubmitImmunizationsButton;

public void click_SubmitImmunizationsButton(){
SubmitImmunizationsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitImmunizationsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitImmunizationsButton).click(SubmitImmunizationsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitImmunizationsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitImmunizationsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitImmunizationsButton(String attributeName, String expectedValue){
if(SubmitImmunizationsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitImmunizationsButton(){
try{
SubmitImmunizationsButton.isDisplayed();
return SubmitImmunizationsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
