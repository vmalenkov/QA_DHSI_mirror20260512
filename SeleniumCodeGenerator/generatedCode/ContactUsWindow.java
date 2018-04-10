package pageObjects.Panorama;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import utility.Properties;
public class ContactUsWindow extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='EPHSpopupBanner']/table/tbody/tr/th")
private WebElement ContactUsBannerLabel;
private String defaultvalue_ContactUsBannerLabel = "Contact Us";
public String defaultvalue_ContactUsBannerLabel (){
return defaultvalue_ContactUsBannerLabel;
}


@FindBy(how=How.XPATH, using="html/body/div[3]/table/tbody/tr[2]/td/table/tbody/tr/td/input")
private WebElement CloseXButton;

public void click_ContactUsBannerLabel(){
ContactUsBannerLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsBannerLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsBannerLabel).click(ContactUsBannerLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactUsBannerLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContactUsBannerLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ContactUsBannerLabel(){
return ContactUsBannerLabel.getText();
}

public void assertText_ContactUsBannerLabel(String expectedValue){
Assert.assertEquals(expectedValue, ContactUsBannerLabel.getText());
}

public boolean verifyText_ContactUsBannerLabel(String expectedValue){
if(ContactUsBannerLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactUsBannerLabel(String attributeName, String expectedValue){
if(ContactUsBannerLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactUsBannerLabel(){
try{
ContactUsBannerLabel.isDisplayed();
return ContactUsBannerLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactUsBannerLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactUsBannerLabel).perform();
ContactUsBannerLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseXButton(){
CloseXButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseXButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CloseXButton).click(CloseXButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseXButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CloseXButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CloseXButton(String attributeName, String expectedValue){
if(CloseXButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CloseXButton(){
try{
CloseXButton.isDisplayed();
return CloseXButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
