package appModules.CPP;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import appModules.BaseAction;

public class CPPCheckDoseInterval extends BaseAction{
	
	public static boolean portalDoseInterval(String latestDoseDate, String dateAvailable, String interval) throws Exception {
		boolean passFail = false;
		try {
				Calendar cal = Calendar.getInstance();
				Date now = new Date();
				SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
				Date doseDate = formatter.parse(latestDoseDate);
				Date availableDate = formatter.parse(dateAvailable);
				cal.setTime(doseDate);
				cal.add(Calendar.DAY_OF_MONTH, Integer.valueOf(interval));
				String eligibleDateString = formatter.format(cal.getTime());
				Date eligibleDate = formatter.parse(eligibleDateString);
				String currentDateString = formatter.format(now);
				Date currentDate = formatter.parse(currentDateString);
				int result = eligibleDate.compareTo(currentDate);
				if(result <= 0) {
					int result1 = availableDate.compareTo(currentDate);
					if(result1 == 0) {passFail = true;}
					else {passFail = false;}
				} else {
					int result2 = availableDate.compareTo(eligibleDate);
					if(result2 == 0) {passFail = true;}
					else {passFail = false;}
				}
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return passFail;
	}
		
}
