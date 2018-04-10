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
public class TermsOfAccessPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@name='agreecheck']")
private WebElement AgreeCheckBox;

@FindBy(how=How.XPATH, using=".//*[@value='Launch Panorama Immunization Application']")
private WebElement LaunchPanoramaImmunizationApplicationButton;

public boolean verifyAttribute_AgreeCheckBox(String attributeName, String expectedValue){
if(AgreeCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgreeCheckBox(){
try{
AgreeCheckBox.isDisplayed();
return AgreeCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AgreeCheckBox(){
if(!AgreeCheckBox.isSelected()){
AgreeCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_AgreeCheckBox(){
if(AgreeCheckBox.isSelected()){
AgreeCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_AgreeCheckBox(){
return AgreeCheckBox.isSelected();
}

public void click_LaunchPanoramaImmunizationApplicationButton(){
LaunchPanoramaImmunizationApplicationButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LaunchPanoramaImmunizationApplicationButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LaunchPanoramaImmunizationApplicationButton).click(LaunchPanoramaImmunizationApplicationButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LaunchPanoramaImmunizationApplicationButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LaunchPanoramaImmunizationApplicationButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LaunchPanoramaImmunizationApplicationButton(String attributeName, String expectedValue){
if(LaunchPanoramaImmunizationApplicationButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LaunchPanoramaImmunizationApplicationButton(){
try{
LaunchPanoramaImmunizationApplicationButton.isDisplayed();
return LaunchPanoramaImmunizationApplicationButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
