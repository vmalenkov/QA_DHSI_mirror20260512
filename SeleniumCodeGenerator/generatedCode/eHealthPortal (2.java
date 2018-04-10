package pageObjects.eHealthPortal;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
public class eHealthPortal (2 extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='content']/h1/font")
private WebElement TitleLink;
private String defaultvalue_TitleLink = "This is PPE - PreProduction Environment";
public String defaultvalue_TitleLink (){
return defaultvalue_TitleLink;
}


@FindBy(how=How.XPATH, using=".//*[@id='aLogin']")
private WebElement LoginButton;

@FindBy(how=How.XPATH, using=".//*[@id='login']")
private WebElement LoginTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='password']")
private WebElement PasswordTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='btnLogin']")
private WebElement PanoramaLoginButton;

@FindBy(how=How.XPATH, using=".//*[@id='pt-portlet-content-5723']/a")
private WebElement PanoramaImmunizationLink;

@FindBy(how=How.XPATH, using=".//*[@id='navtab01']/ul/li[1]/a/span")
private WebElement PanoramaMenuLink;

@FindBy(how=How.XPATH, using=".//*[@id='navtab01']/a/span")
private WebElement ApplicationMenuLink;

@FindBy(how=How.XPATH, using=".//*[@id='navtab01']/a/span")
private WebElement dammeeApplicationMenuLink;

@FindBy(how=How.XPATH, using=".//a[@href='https://www.ehealthontario.ca/portal/server.pt/community/home/1135']")
private WebElement PanoramaLink;

public void click_TitleLink(){
TitleLink.click();
}

public void click_TitleLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(TitleLink).click(TitleLink).perform();
}

public void click_TitleLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TitleLink);
}

public String getText_TitleLink(){
return TitleLink.getText();
}

public void verifyText_TitleLink(String expectedValue){
Assert.assertEquals(TitleLink.getText(), expectedValue);
}

public void hoverover_TitleLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(TitleLink).perform();
TitleLink.click();
}

public void click_LoginButton(){
LoginButton.click();
}

public void click_LoginButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LoginButton).click(LoginButton).perform();
}

public void click_LoginButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LoginButton);
}

public void fill_LoginTextBox(String expectedValue){
LoginTextBox.clear();
if(expectedValue.trim().length()>0){
LoginTextBox.sendKeys(expectedValue);
}
}

public  void clear_LoginTextBox(){
LoginTextBox.clear();
}

public void click_LoginTextBox(){
LoginTextBox.click();
}

public String getText_LoginTextBox(){
return LoginTextBox.getAttribute("value");
}

public void verifyText_LoginTextBox(String expectedValue){
Assert.assertEquals(LoginTextBox.getText(), expectedValue);
}

public void hoverover_LoginTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LoginTextBox).perform();
LoginTextBox.click();
}

public void fill_PasswordTextBox(String expectedValue){
PasswordTextBox.clear();
if(expectedValue.trim().length()>0){
PasswordTextBox.sendKeys(expectedValue);
}
}

public  void clear_PasswordTextBox(){
PasswordTextBox.clear();
}

public void click_PasswordTextBox(){
PasswordTextBox.click();
}

public String getText_PasswordTextBox(){
return PasswordTextBox.getAttribute("value");
}

public void verifyText_PasswordTextBox(String expectedValue){
Assert.assertEquals(PasswordTextBox.getText(), expectedValue);
}

public void hoverover_PasswordTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PasswordTextBox).perform();
PasswordTextBox.click();
}

public void click_PanoramaLoginButton(){
PanoramaLoginButton.click();
}

public void click_PanoramaLoginButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaLoginButton).click(PanoramaLoginButton).perform();
}

public void click_PanoramaLoginButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaLoginButton);
}

public void click_PanoramaImmunizationLink(){
PanoramaImmunizationLink.click();
}

public void click_PanoramaImmunizationLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaImmunizationLink).click(PanoramaImmunizationLink).perform();
}

public void click_PanoramaImmunizationLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaImmunizationLink);
}

public String getText_PanoramaImmunizationLink(){
return PanoramaImmunizationLink.getText();
}

public void verifyText_PanoramaImmunizationLink(String expectedValue){
Assert.assertEquals(PanoramaImmunizationLink.getText(), expectedValue);
}

public void hoverover_PanoramaImmunizationLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaImmunizationLink).perform();
PanoramaImmunizationLink.click();
}

public void click_PanoramaMenuLink(){
PanoramaMenuLink.click();
}

public void click_PanoramaMenuLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaMenuLink).click(PanoramaMenuLink).perform();
}

public void click_PanoramaMenuLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaMenuLink);
}

public String getText_PanoramaMenuLink(){
return PanoramaMenuLink.getText();
}

public void verifyText_PanoramaMenuLink(String expectedValue){
Assert.assertEquals(PanoramaMenuLink.getText(), expectedValue);
}

public void hoverover_PanoramaMenuLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaMenuLink).perform();
PanoramaMenuLink.click();
}

public void click_ApplicationMenuLink(){
ApplicationMenuLink.click();
}

public void click_ApplicationMenuLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ApplicationMenuLink).click(ApplicationMenuLink).perform();
}

public void click_ApplicationMenuLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplicationMenuLink);
}

public String getText_ApplicationMenuLink(){
return ApplicationMenuLink.getText();
}

public void verifyText_ApplicationMenuLink(String expectedValue){
Assert.assertEquals(ApplicationMenuLink.getText(), expectedValue);
}

public void hoverover_ApplicationMenuLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ApplicationMenuLink).perform();
ApplicationMenuLink.click();
}

public void click_dammeeApplicationMenuLink(){
dammeeApplicationMenuLink.click();
}

public void click_dammeeApplicationMenuLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(dammeeApplicationMenuLink).click(dammeeApplicationMenuLink).perform();
}

public void click_dammeeApplicationMenuLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", dammeeApplicationMenuLink);
}

public String getText_dammeeApplicationMenuLink(){
return dammeeApplicationMenuLink.getText();
}

public void verifyText_dammeeApplicationMenuLink(String expectedValue){
Assert.assertEquals(dammeeApplicationMenuLink.getText(), expectedValue);
}

public void hoverover_dammeeApplicationMenuLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(dammeeApplicationMenuLink).perform();
dammeeApplicationMenuLink.click();
}

public void click_PanoramaLink(){
PanoramaLink.click();
}

public void click_PanoramaLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaLink).click(PanoramaLink).perform();
}

public void click_PanoramaLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaLink);
}

public String getText_PanoramaLink(){
return PanoramaLink.getText();
}

public void verifyText_PanoramaLink(String expectedValue){
Assert.assertEquals(PanoramaLink.getText(), expectedValue);
}

public void hoverover_PanoramaLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaLink).perform();
PanoramaLink.click();
}

}
