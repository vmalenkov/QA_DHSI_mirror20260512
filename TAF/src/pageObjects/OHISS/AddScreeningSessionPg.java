package pageObjects.OHISS;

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

public class AddScreeningSessionPg extends pageObjects.BasePage {

	public static final String PAGE = "OHISS.AddScreeningSessionPg";
	public static final String ObjectRepositoryJSON = "../TAF/common/locators_OHISS.json";

	@SearchWith(inPage = AddScreeningSessionPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningDateTextBox")
	private WebElement ScreeningDateTextBox;

	@SearchWith(inPage = AddScreeningSessionPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SessionDescriptionTextBox")
	private WebElement SessionDescriptionTextBox;

	@SearchWith(inPage = AddScreeningSessionPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StatusTextBox")
	private WebElement StatusTextBox;

	@SearchWith(inPage = AddScreeningSessionPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScreeningTypeDropDown")
	private WebElement ScreeningTypeDropDown;

	@SearchWith(inPage = AddScreeningSessionPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityTypeDropDown")
	private WebElement FacilityTypeDropDown;

	@SearchWith(inPage = AddScreeningSessionPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityBoardDropDown")
	private WebElement FacilityBoardDropDown;

	@SearchWith(inPage = AddScreeningSessionPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FacilityDropDown")
	private WebElement FacilityDropDown;

	@SearchWith(inPage = AddScreeningSessionPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
	private WebElement SaveButton;

	@SearchWith(inPage = AddScreeningSessionPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GoBackButton")
	private WebElement GoBackButton;

	@SearchWith(inPage = AddScreeningSessionPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ValidationErrorWebElement")
	private WebElement ValidationErrorWebElement;

	public void fill_ScreeningDateTextBox(String expectedValue, long millis) throws Exception {
		ScreeningDateTextBox.clear();
		if (expectedValue.trim().length() > 0) {
			ScreeningDateTextBox.sendKeys(expectedValue);
			if (millis > 0) {
				Thread.sleep(millis);
			}
		}
	}

	public void clear_ScreeningDateTextBox(Properties properties) {
		ScreeningDateTextBox.clear();
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public void click_ScreeningDateTextBox(Properties properties) {
		ScreeningDateTextBox.click();
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public String getText_ScreeningDateTextBox() {
		return ScreeningDateTextBox.getAttribute("value");
	}

	public void assertText_ScreeningDateTextBox(String expectedValue) {
		Assert.assertEquals(expectedValue, ScreeningDateTextBox.getText());
	}

	public boolean verifyText_ScreeningDateTextBox(String expectedValue) {
		if (ScreeningDateTextBox.getText().equalsIgnoreCase(expectedValue)) {
			return true;
		} else {
			return false;
		}
	}

	public boolean verifyAttribute_ScreeningDateTextBox(String attributeName, String expectedValue) {
		if (ScreeningDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue)) {
			return true;
		} else {
			return false;
		}
	}

	public WebElement verifyPresent_ScreeningDateTextBox(WebDriver driver, Properties properties) {
		if (getElement_ScreeningDateTextBox(driver, properties) == null) {
			if (properties.reportingLevel < 4)
				return null;
			ObjectRepository.updateRepository(AddScreeningSessionPg.PAGE, "ScreeningDateTextBox");
			PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
			if (getElement_ScreeningDateTextBox(driver, properties) == null)
				return null;
		}
		ScreeningDateTextBox.isDisplayed();
		return ScreeningDateTextBox;
	}

	public WebElement verifyEnabled_ScreeningDateTextBox(Properties properties) throws Exception {
		try {
			ScreeningDateTextBox.isDisplayed();
			Thread.sleep(properties.waitLong);
			if (!ScreeningDateTextBox.isEnabled()) {
				throw new Exception("ScreeningDateTextBox is not Enabled");
			}
			return ScreeningDateTextBox;
		} catch (org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public WebElement getElement_ScreeningDateTextBox(WebDriver driver, Properties properties) {
		try {
			return waitForObject(driver, properties, AddScreeningSessionPg.PAGE, "ScreeningDateTextBox");
		} catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public void hoverover_ScreeningDateTextBox(WebDriver driver, Properties properties) {
		Actions builder = new Actions(driver);
		builder.moveToElement(ScreeningDateTextBox).perform();
		ScreeningDateTextBox.click();
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public void fill_SessionDescriptionTextBox(String expectedValue, long millis) throws Exception {
		SessionDescriptionTextBox.clear();
		if (expectedValue.trim().length() > 0) {
			SessionDescriptionTextBox.sendKeys(expectedValue);
			if (millis > 0) {
				Thread.sleep(millis);
			}
		}
	}

	public void clear_SessionDescriptionTextBox(Properties properties) {
		SessionDescriptionTextBox.clear();
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public void click_SessionDescriptionTextBox(Properties properties) {
		SessionDescriptionTextBox.click();
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public String getText_SessionDescriptionTextBox() {
		return SessionDescriptionTextBox.getAttribute("value");
	}

	public void assertText_SessionDescriptionTextBox(String expectedValue) {
		Assert.assertEquals(expectedValue, SessionDescriptionTextBox.getText());
	}

	public boolean verifyText_SessionDescriptionTextBox(String expectedValue) {
		if (SessionDescriptionTextBox.getText().equalsIgnoreCase(expectedValue)) {
			return true;
		} else {
			return false;
		}
	}

	public boolean verifyAttribute_SessionDescriptionTextBox(String attributeName, String expectedValue) {
		if (SessionDescriptionTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue)) {
			return true;
		} else {
			return false;
		}
	}

	public WebElement verifyPresent_SessionDescriptionTextBox(WebDriver driver, Properties properties) {
		if (getElement_SessionDescriptionTextBox(driver, properties) == null) {
			if (properties.reportingLevel < 4)
				return null;
			ObjectRepository.updateRepository(AddScreeningSessionPg.PAGE, "SessionDescriptionTextBox");
			PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
			if (getElement_SessionDescriptionTextBox(driver, properties) == null)
				return null;
		}
		SessionDescriptionTextBox.isDisplayed();
		return SessionDescriptionTextBox;
	}

	public WebElement verifyEnabled_SessionDescriptionTextBox(Properties properties) throws Exception {
		try {
			SessionDescriptionTextBox.isDisplayed();
			Thread.sleep(properties.waitLong);
			if (!SessionDescriptionTextBox.isEnabled()) {
				throw new Exception("SessionDescriptionTextBox is not Enabled");
			}
			return SessionDescriptionTextBox;
		} catch (org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public WebElement getElement_SessionDescriptionTextBox(WebDriver driver, Properties properties) {
		try {
			return waitForObject(driver, properties, AddScreeningSessionPg.PAGE, "SessionDescriptionTextBox");
		} catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public void hoverover_SessionDescriptionTextBox(WebDriver driver, Properties properties) {
		Actions builder = new Actions(driver);
		builder.moveToElement(SessionDescriptionTextBox).perform();
		SessionDescriptionTextBox.click();
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public void fill_StatusTextBox(String expectedValue, long millis) throws Exception {
		StatusTextBox.clear();
		if (expectedValue.trim().length() > 0) {
			StatusTextBox.sendKeys(expectedValue);
			if (millis > 0) {
				Thread.sleep(millis);
			}
		}
	}

	public void clear_StatusTextBox(Properties properties) {
		StatusTextBox.clear();
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public void click_StatusTextBox(Properties properties) {
		StatusTextBox.click();
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public String getText_StatusTextBox() {
		return StatusTextBox.getAttribute("value");
	}

	public void assertText_StatusTextBox(String expectedValue) {
		Assert.assertEquals(expectedValue, StatusTextBox.getText());
	}

	public boolean verifyText_StatusTextBox(String expectedValue) {
		if (StatusTextBox.getText().equalsIgnoreCase(expectedValue)) {
			return true;
		} else {
			return false;
		}
	}

	public boolean verifyAttribute_StatusTextBox(String attributeName, String expectedValue) {
		if (StatusTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue)) {
			return true;
		} else {
			return false;
		}
	}

	public WebElement verifyPresent_StatusTextBox(WebDriver driver, Properties properties) {
		if (getElement_StatusTextBox(driver, properties) == null) {
			if (properties.reportingLevel < 4)
				return null;
			ObjectRepository.updateRepository(AddScreeningSessionPg.PAGE, "StatusTextBox");
			PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
			if (getElement_StatusTextBox(driver, properties) == null)
				return null;
		}
		StatusTextBox.isDisplayed();
		return StatusTextBox;
	}

	public WebElement verifyEnabled_StatusTextBox(Properties properties) throws Exception {
		try {
			StatusTextBox.isDisplayed();
			Thread.sleep(properties.waitLong);
			if (!StatusTextBox.isEnabled()) {
				throw new Exception("StatusTextBox is not Enabled");
			}
			return StatusTextBox;
		} catch (org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public WebElement getElement_StatusTextBox(WebDriver driver, Properties properties) {
		try {
			return waitForObject(driver, properties, AddScreeningSessionPg.PAGE, "StatusTextBox");
		} catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public void hoverover_StatusTextBox(WebDriver driver, Properties properties) {
		Actions builder = new Actions(driver);
		builder.moveToElement(StatusTextBox).perform();
		StatusTextBox.click();
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public boolean verifyAttribute_ScreeningTypeDropDown(String attributeName, String expectedValue) {
		if (ScreeningTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue)) {
			return true;
		} else {
			return false;
		}
	}

	public WebElement verifyPresent_ScreeningTypeDropDown(WebDriver driver, Properties properties) {
		if (getElement_ScreeningTypeDropDown(driver, properties) == null) {
			if (properties.reportingLevel < 4)
				return null;
			ObjectRepository.updateRepository(AddScreeningSessionPg.PAGE, "ScreeningTypeDropDown");
			PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
			if (getElement_ScreeningTypeDropDown(driver, properties) == null)
				return null;
		}
		ScreeningTypeDropDown.isDisplayed();
		return ScreeningTypeDropDown;
	}

	public WebElement verifyEnabled_ScreeningTypeDropDown(Properties properties) throws Exception {
		try {
			ScreeningTypeDropDown.isDisplayed();
			Thread.sleep(properties.waitLong);
			if (!ScreeningTypeDropDown.isEnabled()) {
				throw new Exception("ScreeningTypeDropDown is not Enabled");
			}
			return ScreeningTypeDropDown;
		} catch (org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public WebElement getElement_ScreeningTypeDropDown(WebDriver driver, Properties properties) {
		try {
			return waitForObject(driver, properties, AddScreeningSessionPg.PAGE, "ScreeningTypeDropDown");
		} catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public void select_ScreeningTypeDropDown(String inputdata, Properties properties) {
		if (inputdata.trim().length() == 0)
			return;
		new Select(ScreeningTypeDropDown).selectByVisibleText(inputdata);
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public void deSelect_ScreeningTypeDropDown(String inputdata, Properties properties) {
		new Select(ScreeningTypeDropDown).deselectByVisibleText(inputdata);
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public String getSelectedText_ScreeningTypeDropDown() {
		return new Select(ScreeningTypeDropDown).getFirstSelectedOption().getText();
	}

	public String getSelectedID_ScreeningTypeDropDown() {
		return new Select(ScreeningTypeDropDown).getFirstSelectedOption().getAttribute("value");
	}

	public boolean verifyAttribute_FacilityTypeDropDown(String attributeName, String expectedValue) {
		if (FacilityTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue)) {
			return true;
		} else {
			return false;
		}
	}

	public WebElement verifyPresent_FacilityTypeDropDown(WebDriver driver, Properties properties) {
		if (getElement_FacilityTypeDropDown(driver, properties) == null) {
			if (properties.reportingLevel < 4)
				return null;
			ObjectRepository.updateRepository(AddScreeningSessionPg.PAGE, "FacilityTypeDropDown");
			PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
			if (getElement_FacilityTypeDropDown(driver, properties) == null)
				return null;
		}
		FacilityTypeDropDown.isDisplayed();
		return FacilityTypeDropDown;
	}

	public WebElement verifyEnabled_FacilityTypeDropDown(Properties properties) throws Exception {
		try {
			FacilityTypeDropDown.isDisplayed();
			Thread.sleep(properties.waitLong);
			if (!FacilityTypeDropDown.isEnabled()) {
				throw new Exception("FacilityTypeDropDown is not Enabled");
			}
			return FacilityTypeDropDown;
		} catch (org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public WebElement getElement_FacilityTypeDropDown(WebDriver driver, Properties properties) {
		try {
			return waitForObject(driver, properties, AddScreeningSessionPg.PAGE, "FacilityTypeDropDown");
		} catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public void select_FacilityTypeDropDown(String inputdata, Properties properties) {
		if (inputdata.trim().length() == 0)
			return;
		new Select(FacilityTypeDropDown).selectByVisibleText(inputdata);
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public void deSelect_FacilityTypeDropDown(String inputdata, Properties properties) {
		new Select(FacilityTypeDropDown).deselectByVisibleText(inputdata);
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public String getSelectedText_FacilityTypeDropDown() {
		return new Select(FacilityTypeDropDown).getFirstSelectedOption().getText();
	}

	public String getSelectedID_FacilityTypeDropDown() {
		return new Select(FacilityTypeDropDown).getFirstSelectedOption().getAttribute("value");
	}

	public boolean verifyAttribute_FacilityBoardDropDown(String attributeName, String expectedValue) {
		if (FacilityBoardDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue)) {
			return true;
		} else {
			return false;
		}
	}

	public WebElement verifyPresent_FacilityBoardDropDown(WebDriver driver, Properties properties) {
		if (getElement_FacilityBoardDropDown(driver, properties) == null) {
			if (properties.reportingLevel < 4)
				return null;
			ObjectRepository.updateRepository(AddScreeningSessionPg.PAGE, "FacilityBoardDropDown");
			PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
			if (getElement_FacilityBoardDropDown(driver, properties) == null)
				return null;
		}
		FacilityBoardDropDown.isDisplayed();
		return FacilityBoardDropDown;
	}

	public WebElement verifyEnabled_FacilityBoardDropDown(Properties properties) throws Exception {
		try {
			FacilityBoardDropDown.isDisplayed();
			Thread.sleep(properties.waitLong);
			if (!FacilityBoardDropDown.isEnabled()) {
				throw new Exception("FacilityBoardDropDown is not Enabled");
			}
			return FacilityBoardDropDown;
		} catch (org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public WebElement getElement_FacilityBoardDropDown(WebDriver driver, Properties properties) {
		try {
			return waitForObject(driver, properties, AddScreeningSessionPg.PAGE, "FacilityBoardDropDown");
		} catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public void select_FacilityBoardDropDown(String inputdata, Properties properties) {
		if (inputdata.trim().length() == 0)
			return;
		new Select(FacilityBoardDropDown).selectByVisibleText(inputdata);
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public void deSelect_FacilityBoardDropDown(String inputdata, Properties properties) {
		new Select(FacilityBoardDropDown).deselectByVisibleText(inputdata);
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public String getSelectedText_FacilityBoardDropDown() {
		return new Select(FacilityBoardDropDown).getFirstSelectedOption().getText();
	}

	public String getSelectedID_FacilityBoardDropDown() {
		return new Select(FacilityBoardDropDown).getFirstSelectedOption().getAttribute("value");
	}

	public boolean verifyAttribute_FacilityDropDown(String attributeName, String expectedValue) {
		if (FacilityDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue)) {
			return true;
		} else {
			return false;
		}
	}

	public WebElement verifyPresent_FacilityDropDown(WebDriver driver, Properties properties) {
		if (getElement_FacilityDropDown(driver, properties) == null) {
			if (properties.reportingLevel < 4)
				return null;
			ObjectRepository.updateRepository(AddScreeningSessionPg.PAGE, "FacilityDropDown");
			PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
			if (getElement_FacilityDropDown(driver, properties) == null)
				return null;
		}
		FacilityDropDown.isDisplayed();
		return FacilityDropDown;
	}

	public WebElement verifyEnabled_FacilityDropDown(Properties properties) throws Exception {
		try {
			FacilityDropDown.isDisplayed();
			Thread.sleep(properties.waitLong);
			if (!FacilityDropDown.isEnabled()) {
				throw new Exception("FacilityDropDown is not Enabled");
			}
			return FacilityDropDown;
		} catch (org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public WebElement getElement_FacilityDropDown(WebDriver driver, Properties properties) {
		try {
			return waitForObject(driver, properties, AddScreeningSessionPg.PAGE, "FacilityDropDown");
		} catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public void select_FacilityDropDown(String inputdata, Properties properties) {
		if (inputdata.trim().length() == 0)
			return;
		new Select(FacilityDropDown).selectByVisibleText(inputdata);
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public void deSelect_FacilityDropDown(String inputdata, Properties properties) {
		new Select(FacilityDropDown).deselectByVisibleText(inputdata);
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public String getSelectedText_FacilityDropDown() {
		return new Select(FacilityDropDown).getFirstSelectedOption().getText();
	}

	public String getSelectedID_FacilityDropDown() {
		return new Select(FacilityDropDown).getFirstSelectedOption().getAttribute("value");
	}

	public void click_SaveButton(Properties properties) {
		SaveButton.click();
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public void click_SaveButton_Actions(WebDriver driver, Properties properties) {
		Actions builder = new Actions(driver);
		builder.moveToElement(SaveButton).click(SaveButton).perform();
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public void click_SaveButton_JavascriptExecutor(WebDriver driver, Properties properties) {
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();window.focus();", SaveButton);
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public boolean verifyAttribute_SaveButton(String attributeName, String expectedValue) {
		if (SaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue)) {
			return true;
		} else {
			return false;
		}
	}

	public WebElement verifyPresent_SaveButton(WebDriver driver, Properties properties) {
		if (getElement_SaveButton(driver, properties) == null) {
			if (properties.reportingLevel < 4)
				return null;
			ObjectRepository.updateRepository(AddScreeningSessionPg.PAGE, "SaveButton");
			PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
			if (getElement_SaveButton(driver, properties) == null)
				return null;
		}
		SaveButton.isDisplayed();
		return SaveButton;
	}

	public WebElement verifyEnabled_SaveButton(Properties properties) throws Exception {
		try {
			SaveButton.isDisplayed();
			Thread.sleep(properties.waitLong);
			if (!SaveButton.isEnabled()) {
				throw new Exception("SaveButton is not Enabled");
			}
			return SaveButton;
		} catch (org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public WebElement getElement_SaveButton(WebDriver driver, Properties properties) {
		try {
			return waitForObject(driver, properties, AddScreeningSessionPg.PAGE, "SaveButton");
		} catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public void click_GoBackButton(Properties properties) {
		GoBackButton.click();
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public void click_GoBackButton_Actions(WebDriver driver, Properties properties) {
		Actions builder = new Actions(driver);
		builder.moveToElement(GoBackButton).click(GoBackButton).perform();
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public void click_GoBackButton_JavascriptExecutor(WebDriver driver, Properties properties) {
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();window.focus();", GoBackButton);
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public boolean verifyAttribute_GoBackButton(String attributeName, String expectedValue) {
		if (GoBackButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue)) {
			return true;
		} else {
			return false;
		}
	}

	public WebElement verifyPresent_GoBackButton(WebDriver driver, Properties properties) {
		if (getElement_GoBackButton(driver, properties) == null) {
			if (properties.reportingLevel < 4)
				return null;
			ObjectRepository.updateRepository(AddScreeningSessionPg.PAGE, "GoBackButton");
			PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
			if (getElement_GoBackButton(driver, properties) == null)
				return null;
		}
		GoBackButton.isDisplayed();
		return GoBackButton;
	}

	public WebElement verifyEnabled_GoBackButton(Properties properties) throws Exception {
		try {
			GoBackButton.isDisplayed();
			Thread.sleep(properties.waitLong);
			if (!GoBackButton.isEnabled()) {
				throw new Exception("GoBackButton is not Enabled");
			}
			return GoBackButton;
		} catch (org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public WebElement getElement_GoBackButton(WebDriver driver, Properties properties) {
		try {
			return waitForObject(driver, properties, AddScreeningSessionPg.PAGE, "GoBackButton");
		} catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public void click_ValidationErrorWebElement(Properties properties) {
		ValidationErrorWebElement.click();
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}

	public String getText_ValidationErrorWebElement() {
		return ValidationErrorWebElement.getText();
	}

	public void assertText_ValidationErrorWebElement(String expectedValue) {
		Assert.assertEquals(expectedValue, ValidationErrorWebElement.getText());
	}

	public boolean verifyText_ValidationErrorWebElement(String expectedValue) {
		if (ValidationErrorWebElement.getText().equalsIgnoreCase(expectedValue)) {
			return true;
		} else {
			return false;
		}
	}

	public boolean verifyAttribute_ValidationErrorWebElement(String attributeName, String expectedValue) {
		if (ValidationErrorWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue)) {
			return true;
		} else {
			return false;
		}
	}

	public WebElement verifyPresent_ValidationErrorWebElement(WebDriver driver, Properties properties) {
		if (getElement_ValidationErrorWebElement(driver, properties) == null) {
			if (properties.reportingLevel < 4)
				return null;
			ObjectRepository.updateRepository(AddScreeningSessionPg.PAGE, "ValidationErrorWebElement");
			PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
			if (getElement_ValidationErrorWebElement(driver, properties) == null)
				return null;
		}
		ValidationErrorWebElement.isDisplayed();
		return ValidationErrorWebElement;
	}

	public WebElement verifyEnabled_ValidationErrorWebElement(Properties properties) throws Exception {
		try {
			ValidationErrorWebElement.isDisplayed();
			Thread.sleep(properties.waitLong);
			if (!ValidationErrorWebElement.isEnabled()) {
				throw new Exception("ValidationErrorWebElement is not Enabled");
			}
			return ValidationErrorWebElement;
		} catch (org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public WebElement getElement_ValidationErrorWebElement(WebDriver driver, Properties properties) {
		try {
			return waitForObject(driver, properties, AddScreeningSessionPg.PAGE, "ValidationErrorWebElement");
		} catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e) {
			return null;
		}
	}

	public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";
		try {
			action = "AddScreeningSessionPg [ScreeningDateTextBox]";
			if (verifyPresent_ScreeningDateTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "AddScreeningSessionPg [SessionDescriptionTextBox]";
			if (verifyPresent_SessionDescriptionTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "AddScreeningSessionPg [StatusTextBox]";
			if (verifyPresent_StatusTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "AddScreeningSessionPg [ScreeningTypeDropDown]";
			if (verifyPresent_ScreeningTypeDropDown(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "AddScreeningSessionPg [FacilityTypeDropDown]";
			if (verifyPresent_FacilityTypeDropDown(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "AddScreeningSessionPg [FacilityBoardDropDown]";
			if (verifyPresent_FacilityBoardDropDown(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "AddScreeningSessionPg [FacilityDropDown]";
			if (verifyPresent_FacilityDropDown(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "AddScreeningSessionPg [SaveButton]";
			if (verifyPresent_SaveButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "AddScreeningSessionPg [GoBackButton]";
			if (verifyPresent_GoBackButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

}
