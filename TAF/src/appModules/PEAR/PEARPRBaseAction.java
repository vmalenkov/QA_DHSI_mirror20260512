package appModules.PEAR;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class PEARPRBaseAction extends BaseAction{	
	protected static int DefaultListElementIndex = 0;	
	
	public static void selectbyind_List(WebElement list, int inputdata, Properties properties) throws Exception {
		if (inputdata < 0)
			return;
		List<WebElement> options = list.findElements(By.tagName("option"));
		if (inputdata > options.size() - 1)
			throw new Exception("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
		options.get(inputdata).click();
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}
	
	public static void select_List(WebElement list,String inputdata, Properties properties) {
		if (inputdata.trim().length() == 0)
			return;
		List<WebElement> options = list.findElements(By.tagName("option"));
		for (WebElement option : options) {
			if (option.getText().equalsIgnoreCase(inputdata)) {
				option.click();
				break;
			}
		}
		try {
			Thread.sleep(properties.waitShort);
		} catch (Exception e) {
		}
	}
}
