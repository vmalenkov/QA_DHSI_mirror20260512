package appModules.CPP;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

//import utility.ExcelUtils;

public class SelectLocationAndTimePageActions extends BaseAction{
	
	public static void selctLocationAndTime(WebDriver driver, Properties properties, ExtentTest test, String clinic) throws Exception {
		String action = "";
		String firstAvailableDate = "";
		String day = "";
		String clinicSpecificSelectButtonXPATH = "";
		pageObjects.CPP.VABSelectLocation selectLocation = (pageObjects.CPP.VABSelectLocation)BasePage.getWebPage(pageObjects.CPP.VABSelectLocation.PAGE, driver);
		try {
			action = "Select location";
			clinicSpecificSelectButtonXPATH = "//*[@data-testid='location-select-location-continue' and contains(.,'" + clinic + "')]";
			WebElement clinicSpecificSelectButton = driver.findElement(By.xpath(clinicSpecificSelectButtonXPATH));
			Thread.sleep(properties.waitShort);
			if(clinicSpecificSelectButton !=null) {
				  clinicSpecificSelectButton.click();
				  test.pass(action);
				  Thread.sleep(properties.waitShort);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		Thread.sleep(properties.waitShort);
		if(CPPHomePageActions.CPP && !CPPDownloadCertificatePageActions.lastVaccineDate.equals("")) {
			try {
				action = "Verify bookings available based on interval";
				if(selectLocation.verifyPresent_FirstAvailableDateWebElement(driver, properties)!=null) {
					firstAvailableDate = selectLocation.getText_FirstAvailableDateWebElement();
					String temp[] = firstAvailableDate.split(",");
					String temp2[] = temp[1].trim().split(" ");
				
					firstAvailableDate = temp[2].trim() + "-" +java.time.Month.valueOf(temp2[0].toUpperCase()).getValue() + "-" + temp2[1];
					SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
					firstAvailableDate = formatter.format(formatter.parse(firstAvailableDate));
					//System.out.println("firstAvailableDate:"+firstAvailableDate);
					if(CPPCheckDoseInterval.portalDoseInterval(CPPDownloadCertificatePageActions.lastVaccineDate, firstAvailableDate, CPPEnterYourInfoPageActions.DoseInterval))
					  test.pass(action);
					else
					  test.fail(action);
					  //Thread.sleep(Properties.waitLong * 4);
				  }else {
					  test.fail(action + " - not present");
				  }
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				test.fail(action + " - failed");
			} 
		}
		Thread.sleep(properties.waitShort);
		Date now = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
		String currentDateString = formatter.format(now);
		String[] temp1 = currentDateString.split("-");
		Date currentDate = formatter.parse(currentDateString);
		if(!firstAvailableDate.equals("")) {
			Date firstAvailableDateDate = formatter.parse(firstAvailableDate);
			if(firstAvailableDateDate.compareTo(currentDate) == 0) {
				if(Integer.valueOf(temp1[2]) == Calendar.getInstance().getActualMaximum(Calendar.DAY_OF_MONTH))
	    		  selectLocation.click_MoveToNextMonthLabel(properties);
				day = getCurrentDayPlusOne();
			} else {
				String[] temp = firstAvailableDate.split("-");
				day = temp[2].replaceFirst("^0+(?!$)", "");
			}
		} else {
			if(Integer.valueOf(temp1[2]) == Calendar.getInstance().getActualMaximum(Calendar.DAY_OF_MONTH))
  		    selectLocation.click_MoveToNextMonthLabel(properties);
			day = getCurrentDayPlusOne();
		}
		action = "Select Event Date";
	    if(selectLocation.verifyPresent_CalendarWebElement(driver, properties)!= null) {
	    	//System.out.println(Calendar.getInstance().getActualMaximum(Calendar.DAY_OF_MONTH));
	    	  
			  WebElement dateWidget = driver.findElement(By.xpath("//div[@class='CalendarMonthGrid_month__horizontal CalendarMonthGrid_month__horizontal_1']//div[@class='CalendarMonth CalendarMonth_1']//table[@class='CalendarMonth_table CalendarMonth_table_1']//tbody")); 
			  List<WebElement> columns=dateWidget.findElements(By.xpath("//td//span"));  
	            for (WebElement cell : columns)
	            {
	               if (cell.getText().equals(day))
	               {
	            	  ((JavascriptExecutor)driver).executeScript("arguments[0].click();",cell);
	                  test.pass(action + " - selected");
	                  break;
	               }
	            }
			  
		 }else {
		  test.fail(action + " - not present");
	     }
	    Thread.sleep(properties.waitShort);
		try {
			action = "Select time";
			if(selectLocation.verifyPresent_TimeButton(driver, properties)!=null) {
				selectLocation.click_TimeButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
				  //Thread.sleep(properties.waitShort);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		
		Thread.sleep(properties.waitShort);
		try {
			action = "Click continue button";
			if(selectLocation.verifyPresent_ContinueButton(driver, properties)!=null) {
				selectLocation.click_ContinueButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
				  //Thread.sleep(properties.waitShort);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		
	}
	
	public static String getCurrentDayPlusOne() throws Exception {
		Calendar calendar = Calendar.getInstance();
		calendar.add(Calendar.DAY_OF_YEAR, 1);
		Date date = calendar.getTime();
		DateFormat format = new SimpleDateFormat("yyyy/MM/dd");
		String sDate = format.format(date).toString();
		String[] temp = sDate.split("/");
		String day = temp[2].replaceFirst("^0+(?!$)", "");
		return day;
	}
		
}
