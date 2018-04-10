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
public class TwoOptionsPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//button[@id='submit-anon-self-button']")
private WebElement SubmitForMyselfButton;

@FindBy(how=How.XPATH, using=".//*[@id='submit-anon-other-button']")
private WebElement SubmitForDependentButton;

public void click_SubmitForMyselfButton(){
SubmitForMyselfButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitForMyselfButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitForMyselfButton).click(SubmitForMyselfButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitForMyselfButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitForMyselfButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitForMyselfButton(String attributeName, String expectedValue){
if(SubmitForMyselfButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitForMyselfButton(){
try{
SubmitForMyselfButton.isDisplayed();
return SubmitForMyselfButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SubmitForDependentButton(){
SubmitForDependentButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitForDependentButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitForDependentButton).click(SubmitForDependentButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitForDependentButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitForDependentButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitForDependentButton(String attributeName, String expectedValue){
if(SubmitForDependentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitForDependentButton(){
try{
SubmitForDependentButton.isDisplayed();
return SubmitForDependentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
