package pageObjects;

import java.lang.reflect.Constructor;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.ElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import com.aventstack.extentreports.ExtentTest;
import com.google.gson.JsonObject;

import selenium_custom.support.pagefactory.FileBasedElementLocatorFactory;
import utility.ObjectRepository;
import utility.Properties;
import utility.Util;

public class BasePage {
	
	public static enum IdentifierType {
		id,name,xpath,link,css,frameindex;
	}
	
	protected WebElement element = null;
	//public static boolean isElementFound = false;
	
	public WebElement waitForElement(WebDriver driver, WebElement we, Properties properties){
		WebElement wel = null;
		Util.printLog(null,"**************"+ we.getTagName() +" checking..............",6, properties);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		wel = wait.until(ExpectedConditions.elementToBeClickable(we));
		Util.printLog(null,"**************"+ we.getTagName() +" is ready**************",6, properties);
		return wel;
	}
	
	public WebElement findObj(WebDriver driver, IdentifierType identifierType, String identifier, boolean doHighlight,long MaxWaitSec, Properties properties) throws Exception {
		//System.out.println("HERE");
		if (element!=null) element = null; 
		Util.printLog(null,"IDENTIFIER TYPE "+ identifierType + " "+ "IDENTIFIER "+identifier,6, properties);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(MaxWaitSec));	
		//System.out.println("HERE3");
		try{
			//waitForPageLoaded(wait);
			
			if (identifier.length() > 0) {
				if (identifierType == IdentifierType.id) {					
					element = wait.until(ExpectedConditions.presenceOfElementLocated(By.id(identifier)));
				} else if (identifierType == IdentifierType.name) {
					element = wait.until(ExpectedConditions.presenceOfElementLocated(By.name(identifier)));
				} else if (identifierType == IdentifierType.xpath) {
					element = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(identifier)));
				} else if (identifierType == IdentifierType.link) {
					element = wait.until(ExpectedConditions.presenceOfElementLocated(By.linkText(identifier)));
				} else if (identifierType == IdentifierType.css) {
					element = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(identifier)));
				} else if (identifierType == IdentifierType.frameindex) {
					int frameIndex = Integer.parseInt(identifier);
					driver.switchTo().defaultContent();
					List<WebElement> frameset=driver.findElements(By.tagName("frame"));
					if(properties.reportingLevel>1){
						Util.printLog(null,"Current FrameSet:",6, properties);
						for (WebElement framename :frameset)
						{
							Util.printLog(null,"frame id:" + framename.getAttribute("name"),6, properties);
				        }
					}
					if(frameset.size()>=frameIndex){
						element = frameset.get(frameIndex);
					}
				} 
			}
		} catch(NoSuchElementException ex){
			return null;
		}catch (TimeoutException ex){
			return null;
		}
		
		if (doHighlight) highlightElement(driver,element);
		
		return element;
	}
	
	public static void waitForPageLoaded(WebDriverWait wait){
		
//		ExpectedCondition<Boolean> pageLoadCondition = new
//		        ExpectedCondition<Boolean>() {
//		            public Boolean apply(WebDriver driver) {
//		                return ((JavascriptExecutor)driver).executeScript("return document.readyState").equals("complete");
//		            }
//		        };
//		wait.until(pageLoadCondition);
		
		// 1. Document ready
	    wait.until(d -> ((JavascriptExecutor) d)
	        .executeScript("return document.readyState").equals("complete"));

	    // 2. PrimeFaces AJAX complete
	    wait.until(d -> (Boolean) ((JavascriptExecutor) d)
	        .executeScript("return window.PrimeFaces && PrimeFaces.ajax.Queue.isEmpty()"));
	}
	
	public static void highlightElement(WebDriver driver, WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		for (int i = 0; i < 2; i++) {
			js.executeScript("arguments[0].setAttribute('style', arguments[1]);", element, "color: yellow; border: 2px solid yellow;");
			js.executeScript("arguments[0].setAttribute('style', arguments[1]);", element, "color: transparent; border: none;");
			
		}
	}
	
	public static boolean superClick(WebElement we, WebDriver driver, Properties properties) throws Exception {
		Actions actions = new Actions(driver);
		JavascriptExecutor executor = (JavascriptExecutor) driver;

		driver.manage().timeouts().implicitlyWait(properties.waitLong, TimeUnit.MILLISECONDS);
		for (int i = 0; i <= properties.numberOfRetries; i++) {
			Util.printLog(null,"SuperClick[# " + Integer.toString(i) + "]",6, properties);

			if (verifyPresent(we) == null)
				break;
			we.click();
			Thread.sleep(1000);
			if (verifyPresent(we) == null)
				break;
			actions.moveToElement(we).click(we).perform();
			Thread.sleep(1000);
			if (verifyPresent(we) == null)
				break;
			executor.executeScript("arguments[0].click();window.focus();", we);
			Thread.sleep(1000);			
		}
		driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		return (verifyPresent(we) == null);
	}
	
	public static WebElement verifyPresent(WebElement we) {
		try {
			we.isDisplayed();
			return we;
		} catch (org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}
	
	public static boolean clickButton(WebElement button, WebDriver driver, ExtentTest test, int nbOfReTries, String action, Properties properties)
			throws Exception {
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		boolean isClicled = false;
		try {
			driver.manage().timeouts().implicitlyWait(500, TimeUnit.MILLISECONDS);
			for (int i = 0; i <= nbOfReTries; i++) {
				executor.executeScript("arguments[0].click();window.focus();", button);
				Util.printLog(null,action + " - clickButton [# " + Integer.toString(i) + "]",6, properties);
				Thread.sleep(properties.waitLong);
				if (verifyPresent(button) == null) {					
					Util.printLog(null,action + " NULL",6, properties);
					test.pass(action + " - clicked");
					isClicled = true;
					break;
				}
			}
			return isClicled;

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
		
	}
	

	public String getXPATH(WebElement elem) {
		return elem.toString().substring(elem.toString().indexOf("xpath: ") + 7, elem.toString().length() - 1);
	}
	
	public void waitForDisabledElement(WebDriver driver, WebElement elem, Properties properties) {

		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds((properties.waitLong * 2)/1000))
				.pollingEvery(Duration.ofSeconds(1))
				.ignoring(StaleElementReferenceException.class)
				.ignoring(org.openqa.selenium.StaleElementReferenceException.class);
		
		//Get Element's XPATH Locator
		
		String elemTagName;
		String elemXPATHLocator = elem.toString().substring(elem.toString().indexOf("xpath: ") + 7, elem.toString().length() - 1);

		try {
			elemTagName = elem.getTagName();
		} catch (StaleElementReferenceException e) {
			WebElement staleElem = driver.findElement(By.xpath(elemXPATHLocator));
			elemTagName = staleElem.getTagName();
		}
		
		//Given the element's tag name, execute the corresponding wait for the appropriate disabled element
		try {
			switch(elemTagName) {
				
				case "li":
					if (elem.getAttribute("class").contains("ui-autocomplete-item")) {
						elemXPATHLocator += "/..";
						wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath(elemXPATHLocator), 0));
					} else { //li: class: ui-selectonemenu-item
						
						if (elemXPATHLocator.contains("iTermSelectOneMenu")) {
							elemXPATHLocator = elemXPATHLocator.replaceFirst("iTermSelectOneMenu_(.*)']", "iTermSelectOneMenu_label']");
						} else if (elemXPATHLocator.contains("selectOneMenu")) {
							elemXPATHLocator = elemXPATHLocator.replaceFirst("selectOneMenu_(.*)']", "selectOneMenu_label']");
						}
						
						elemXPATHLocator = elemXPATHLocator.replace("ul", "label");
						elemXPATHLocator = elemXPATHLocator.replace("following::li", "");
						elemXPATHLocator = (elemXPATHLocator.replace("items", "label") + "/../div[1]/input").replace("///", "/");
						wait.until(ExpectedConditions.attributeToBe(By.xpath(elemXPATHLocator), "aria-expanded", "true"));
					}
					
					break;
				case "ul":
					//Find out if selected list or dropdown list
					if (elem.getAttribute("class").contains("ui-selectonemenu-items")) {
						//Drop down lists
						elemXPATHLocator = elemXPATHLocator.replace("ul", "label");
						elemXPATHLocator = (elemXPATHLocator.replace("items", "label") + "/../div[1]/input").replace("///", "/");
						wait.until(ExpectedConditions.attributeToBe(By.xpath(elemXPATHLocator), "aria-expanded", "true"));
					} else {
						elemXPATHLocator = elemXPATHLocator + "/li";
						//Selected Lists
						wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath(elemXPATHLocator), 1));
					}
					
					break;
				case "input":
					//do nothing since input elements is the disabled element
					//Textboxes
					ExpectedCondition<Boolean> textBoxCondition = new
					        ExpectedCondition<Boolean>() {
					            public Boolean apply(WebDriver driver) {
					                return elem.isEnabled() && elem.isDisplayed();
					            }
					        };       
					wait.until(textBoxCondition);
					
					break;
				case "label":
					//wait for enabled drop down list
					elemXPATHLocator = elemXPATHLocator + "/..";
					wait.until(
							ExpectedConditions.and(
								ExpectedConditions.not(ExpectedConditions.attributeContains(By.xpath(elemXPATHLocator), "class", "ui-state-disabled")),
								ExpectedConditions.visibilityOfElementLocated(By.xpath(elemXPATHLocator)),
								ExpectedConditions.elementToBeClickable(By.xpath(elemXPATHLocator))
					));
					
					break;
				case "span":
					elemXPATHLocator = elemXPATHLocator + "/../..";
					wait.until(
							ExpectedConditions.and(
								ExpectedConditions.not(ExpectedConditions.attributeContains(By.xpath(elemXPATHLocator), "class", "ui-state-disabled")),
								ExpectedConditions.visibilityOfElementLocated(By.xpath(elemXPATHLocator)),
								ExpectedConditions.elementToBeClickable(By.xpath(elemXPATHLocator))
					));
					
					break;
				case "button":
					wait.until(
							ExpectedConditions.and(
								ExpectedConditions.attributeContains(By.xpath(elemXPATHLocator), "aria-disabled", "false"),
								ExpectedConditions.visibilityOfElementLocated(By.xpath(elemXPATHLocator)),
								ExpectedConditions.elementToBeClickable(By.xpath(elemXPATHLocator))
							));
					
					break;
				default:
					throw new RuntimeException("Waiting for disabled element type: " + "[" + elem.getTagName() + "] is not implemented");
			}
			
			if (driver.findElement(By.xpath(".//*[@id='blockUI']"))
					.getAttribute("style").contains("display: block")) {
				
				Wait<WebDriver> wait2 = new FluentWait<WebDriver>(driver)
						.withTimeout(Duration.ofSeconds(properties.waitLong))
						.pollingEvery(Duration.ofSeconds(1))
						.ignoring(StaleElementReferenceException.class)
						.ignoring(org.openqa.selenium.StaleElementReferenceException.class);
				
				wait2.until(ExpectedConditions.attributeContains(By.xpath(".//*[@id='blockUI']"), "style", "display: none"));
			}
			
		}catch (org.openqa.selenium.NoSuchElementException e) {
			System.out.println(e.getMessage());
		} catch (Exception e) {
			System.out.println("\nExplicit Wait has timed out while waiting for element with XPATH: [" + elemXPATHLocator + "]\n");
		}
	}
	
	public static WebElement waitForObject(WebDriver driver, Properties properties, String pageName, String objectName) {
		By by = getTestObjectLocator(pageName,objectName);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(properties.waitImplicit/1000));	
		
		return wait.until(ExpectedConditions.presenceOfElementLocated(by));
	}	
	
	public static List <WebElement> findElements(WebDriver driver, String pageName, String objectName) {
		By by = getTestObjectLocator(pageName,objectName);		
		return driver.findElements(by);
	}
	
	public static By getTestObjectLocator(String pageName, String objectName) {
		By by = null;
		JsonObject testObject = ObjectRepository.findObject(pageName, objectName);
		if (testObject == null) {
			throw new RuntimeException(
					"Test Objects Repository doesn't have the object[" + pageName + "." + objectName + "]");
		}
		String locator = testObject.get("locator").getAsString();
		switch (testObject.get("locateUsing").getAsString().toUpperCase()) {
		case "XPATH":
			by = By.xpath(locator);
			break;
		case "ID":
			by = By.id(locator);
			break;
		case "NAME":
			by = By.name(locator);
			break;
		case "CSSSELECTOR":
			by = By.cssSelector(locator);
			break;
		default:
			throw new RuntimeException(
					"locateUsing [" + testObject.get("locateUsing").getAsString() + "] not implemented");
		}
		
		return by;
	}
	
	//private static HashMap<String,BasePage> webPages = new HashMap<String,BasePage>();
	
	public static BasePage getWebPage (String pageName,WebDriver driver) throws Exception {
		BasePage page = null;
	//	if(webPages.containsKey(pageName)) {
	//		page = webPages.get(pageName) ;
	//	}else {
			//pageObjects.Panorama.SecurityWebPortalPage SecurityWebPortalPage = new pageObjects.Panorama.SecurityWebPortalPage();// PageFactory.initElements(driver,
			//page = new pageObjects.Panorama.SecurityWebPortalPage(driver);
			Class<?> c = Class.forName("pageObjects." + pageName);
			Constructor<?> cons = c.getConstructor();
			page = (BasePage) cons.newInstance();
			
			ElementLocatorFactory factory = new FileBasedElementLocatorFactory(driver);
			PageFactory.initElements(factory, page);
			
	//		webPages.put(pageName, page);			
	//	}
		
		return page;
	}
	
	public void select_ListByRegex(String inputdata, Properties properties, WebElement List) {
	    if (inputdata.trim().length() == 0) return;

	    List<WebElement> options = List.findElements(By.tagName("li"));

	    Pattern pattern = Pattern.compile(inputdata, Pattern.CASE_INSENSITIVE);

	    for (WebElement option : options) {
	        String text = option.getText().trim();
	        Matcher matcher = pattern.matcher(text);

	        if (matcher.find()) {   // use matches() if you want full match instead
	            option.click();
	            break;
	        }
	    }

	    try { Thread.sleep(properties.waitShort); } catch (Exception e) {}
	}
}
