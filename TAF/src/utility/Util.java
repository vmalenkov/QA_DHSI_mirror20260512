package utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.jacob.com.ComThread;
import com.jacob.com.LibraryLoader;

import ae.common.data.Address;
import ae.common.data.Client;
import ae.common.data.Immunization;
import autoitx4java.AutoItX;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import jxl.WorkbookSettings;

public class Util {

	private static ca.moh.panorama.client.Client ClientAutoGen = null;
	private static SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
	//private static pageObjects.Panorama.IMMPage iMMPage=PageFactory.initElements(properties.driver, pageObjects.Panorama.IMMPage.class);
	//pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
	public static enum BrowserType {
		// Util.mapForSwitch("IE=>0;FF=>1;CH=>2;Remote=>3",BrowserType.toUpperCase());
		IE, FF, CH, HTMLUNIT, REMOTE, EDGE
	}

	public static int mapForSwitch(String map, String val) {
		String[] aMaps = map.split(";");
		for (String sMap : aMaps) {
			String[] aMap = sMap.split("=>");
			if (aMap[0].equals(val)) {
				return Integer.valueOf(aMap[1]);
			}
		}

		return -1;
	}

	public static Hashtable<String, Sheet> getXLCSheets(String xlsPath) throws Exception {
		Hashtable<String, Sheet> list = new Hashtable<String, Sheet>();

		Sheet[] sheets = getXLCSheets(xlsPath, null);

		if (sheets != null) {
			for (int i = 0; i < sheets.length; i++) {
				// list.put(sheets[i].getName(), sheets[i]);
				list.put(sheets[i].getSheetName(), sheets[i]);
			}
		}
		return list;
	}

	public static Sheet[] getXLCSheets(String xlsPath, String[] sheetNames) throws Exception {
		FileInputStream fs1 = null;
		WorkbookSettings ws1 = null;
		Sheet[] TScsheets = null;

		try {
			fs1 = new FileInputStream(new File(xlsPath));
		} catch (FileNotFoundException e) {

			e.printStackTrace();
			throw e;
		}

		ws1 = new WorkbookSettings();
		ws1.setLocale(new Locale("en", "EN"));
		Workbook TScworkbook;
		try {
			// TScworkbook = Workbook.getWorkbook(fs1, ws1);
			if (xlsPath.endsWith(".xlsx")) {
				TScworkbook = new XSSFWorkbook(fs1);
			} else {
				TScworkbook = new HSSFWorkbook(fs1);
			}

			// TScworkbook.getSheets();

			if (sheetNames == null) {
				// TScsheets = TScworkbook.getSheets();
				TScsheets = new Sheet[TScworkbook.getNumberOfSheets()];
				for (int i = 0; i < TScworkbook.getNumberOfSheets(); i++) {
					TScsheets[i] = TScworkbook.getSheetAt(i);
				}

			} else {
				TScsheets = new Sheet[sheetNames.length];
				for (int i = 0; i < sheetNames.length; i++) {
					TScsheets[i] = TScworkbook.getSheet(sheetNames[i]);
				}
			}
			// } catch (BiffException e) {
			// e.printStackTrace();
			// throw e;
			TScworkbook.close();
		} catch (IOException e) {
			e.printStackTrace();
			throw e;
		} finally {

			if (ws1 != null)
				ws1 = null;
			if (fs1 != null) {
				fs1.close();
				fs1 = null;
			}
		}

		return TScsheets;
	}

	public static String processDataKeyword(String val, Properties properties) {
		SimpleDateFormat dFormat = null;

		switch (val.toUpperCase()) {
		case "!CURRENTDATESHORT!":
			dFormat = new SimpleDateFormat(properties.dateFormatShort);
			return dFormat.format(new Date());
		case "!CURRENTDATE!":
			dFormat = new SimpleDateFormat(properties.dateFormat);
			return dFormat.format(new Date());
		case "!CURRENTTIME!":
			dFormat = new SimpleDateFormat(properties.timeFormat);
			return dFormat.format(new Date());
		case "!RANDOM!":			
			return randomString(properties.defaultRandomStringLen);
		}

		return val;
	}
	
	public static String randomString(int maxLen) {
		String randomString = "";
		int randomNum;

		while(randomString.length()<maxLen) {
			randomNum = new Random().nextInt((122 - 48) + 1) + 48;
			if(Character.isLetterOrDigit((char)randomNum)) {
				randomString += (char)randomNum;
			}
		}
	    
	    return randomString;
	}

	public static String getTimeStamp() {
		return getTimeStamp("yyyy-MM-dd HH:mm:ss");
	}

	public static String getTimeStamp(String format) {
		return (new SimpleDateFormat(format)).format(new Date());
	}

	public static void mapClientComplete(String dataRowNumber, Properties properties, ExcelUtils ExcelUtils) throws Exception {
		mapClient(dataRowNumber, properties, ExcelUtils);
		mapAddresses(dataRowNumber, properties, ExcelUtils);
		mapImmunizations(dataRowNumber, properties, ExcelUtils);
	}

	public static void mapClient(String dataRowNumber, Properties properties, ExcelUtils ExcelUtils) throws Exception {
		int dataRowNb = Integer.parseInt(dataRowNumber) - 1;
		// Client client = new Client();
		Client.reset();

		if (!ExcelUtils.getCurrentSheetName().equalsIgnoreCase(properties.environment)) {
			ExcelUtils.setExcelSheet(properties.environment);
		}
		String clientInfoDataPath = ExcelUtils.getCellData(dataRowNb, 1);
		if (clientInfoDataPath.equalsIgnoreCase("NA")) {
			throw new Exception("Client Info is not provided");
		}

		String clientInfoTab = clientInfoDataPath.split(properties.paramsDelimiter)[0];
		int clientInfoRow = Integer.parseInt(clientInfoDataPath.split(properties.paramsDelimiter)[1]) - 1;

		ExcelUtils.setExcelSheet(clientInfoTab);
		// !RANDOM!
		
		Client.FirstName = ExcelUtils.getCellData(clientInfoRow, "FirstName");
		if (Client.FirstName.equals("!RANDOM!")) {
			Client.FirstName = ClientAutoGen.getFirstName();
			// save back to Excel
			ExcelUtils.setCellData(properties.testSuite, clientInfoRow, "FirstName", Client.FirstName);
		}

		Client.LastName = ExcelUtils.getCellData(clientInfoRow, "LastName");
		if (Client.LastName.equals("!RANDOM!")) {
			Client.LastName = ClientAutoGen.getLastName();
			ExcelUtils.setCellData(properties.testSuite, clientInfoRow, "LastName", Client.LastName);
		}

		Client.DOB_YYYYMMDD = ExcelUtils.getCellData(clientInfoRow, "DOB_YYYYMMDD");
		if (Client.DOB_YYYYMMDD.equals("!RANDOM!")) {
			Client.DOB_YYYYMMDD = simpleDateFormat.format(simpleDateFormat.parse(ClientAutoGen.getDateOfBirth()));
			ExcelUtils.setCellData(properties.testSuite, clientInfoRow, "DOB_YYYYMMDD", Client.DOB_YYYYMMDD);
		}

		Client.Sex_MFO = ExcelUtils.getCellData(clientInfoRow, "Sex_MFO");
		if (Client.Sex_MFO.equals("!RANDOM!")) {
			Client.Sex_MFO = (!ClientAutoGen.getGender().equalsIgnoreCase("M")
					&& !ClientAutoGen.getGender().equalsIgnoreCase("F") ? "O" : ClientAutoGen.getGender());
			ExcelUtils.setCellData(properties.testSuite, clientInfoRow, "Sex_MFO", Client.Sex_MFO);
		}

		Client.OIID = ExcelUtils.getCellData(clientInfoRow, "OIID");
		Client.PIN = ExcelUtils.getCellData(clientInfoRow, "PIN");

		Client.Email = ExcelUtils.getCellData(clientInfoRow, "Email");
		if (Client.Email.equals("!RANDOM!")) {
			Client.Email = (ClientAutoGen.getEmailAddress().length() == 0 ? "NA" : ClientAutoGen.getEmailAddress());
			ExcelUtils.setCellData(properties.testSuite, clientInfoRow, "Email", Client.Email);
		}

		Client.Phone = ExcelUtils.getCellData(clientInfoRow, "Phone");
		if (Client.Phone.equals("!RANDOM!")) {
			Client.Phone = ClientAutoGen.getPhone1AreaCode() + ClientAutoGen.getPhone1Number();
			ExcelUtils.setCellData(properties.testSuite, clientInfoRow, "Phone", Client.Phone);
		}

		Client.HCN = ExcelUtils.getCellData(clientInfoRow, "HCN");
		Client.HCNCode = ExcelUtils.getCellData(clientInfoRow, "VersionCode");
		Client.SCN = ExcelUtils.getCellData(clientInfoRow, "SCN");
		Client.PostalCode = ExcelUtils.getCellData(clientInfoRow, "PostalCode");
		Client.ReceivedLetter = ExcelUtils.getCellData(clientInfoRow, "ReceivedLetter");
		Client.IsOntario = ExcelUtils.getCellData(clientInfoRow, "IsOntario");
		Client.Format = ExcelUtils.getCellData(clientInfoRow, "Format");
		//Client.ICONReferenceNumber = ExcelUtils.getCellData(clientInfoRow, "ICONReferenceNumber");
		ExcelUtils.setExcelSheet(properties.environment);
	}

	public static Address mapAddresses(String dataRowNumber, Properties properties, ExcelUtils ExcelUtils) throws Exception {

		int dataRowNb = Integer.parseInt(dataRowNumber) - 1;
		if (!ExcelUtils.getCurrentSheetName().equalsIgnoreCase(properties.environment)) {
			ExcelUtils.setExcelSheet(properties.environment);
		}
		String clientInfoDataPath = ExcelUtils.getCellData(dataRowNb, 1);
		if (clientInfoDataPath.equalsIgnoreCase("NA")) {
			throw new Exception("Client Info is not provided");
		}
		String clientInfoTab = clientInfoDataPath.split(properties.paramsDelimiter)[0];
		int clientInfoRow = Integer.parseInt(clientInfoDataPath.split(properties.paramsDelimiter)[1]) - 1;
		ExcelUtils.setExcelSheet(clientInfoTab);

		String addressDataPath = ExcelUtils.getCellData(clientInfoRow, "Address");
		if (addressDataPath.equalsIgnoreCase("NA")) {
			throw new Exception("Client Address is not provided");
		}
		String[] addresses = addressDataPath.split(properties.datasetsDelimiter);
		String addressTab = "";
		Address address = null;
		for (int i = 0; i < addresses.length; i++) {
			if (!addressTab.equalsIgnoreCase(addresses[i].split(properties.paramsDelimiter)[0])) {
				addressTab = addresses[i].split(properties.paramsDelimiter)[0];
				ExcelUtils.setExcelSheet(addressTab);
			}
			int addressRow = Integer.parseInt(addresses[i].split(properties.paramsDelimiter)[1]) - 1;

			address = new Address();
			address.AddressType = ExcelUtils.getCellData(addressRow, "AddressType");
			address.StreetNb = ExcelUtils.getCellData(addressRow, "StreetNb");
			if (address.StreetNb.equals("!RANDOM!")) {
				address.StreetNb = ClientAutoGen.getAddressStreetNum().replace('"', ' ').trim();
				ExcelUtils.setCellData(properties.testSuite, addressRow, "StreetNb", address.StreetNb);
			}
			address.Unit = ExcelUtils.getCellData(addressRow, "Unit");
			if (address.Unit.equals("!RANDOM!")) {
				address.Unit = ClientAutoGen.getAddressUnitNumber().replace('"', ' ').trim();
				ExcelUtils.setCellData(properties.testSuite, addressRow, "Unit", address.Unit);
			}
			address.Street = ExcelUtils.getCellData(addressRow, "Street");
			if (address.Street.equals("!RANDOM!")) {
				address.Street = ClientAutoGen.getAddressStreetName().replace('"', ' ').trim();
				ExcelUtils.setCellData(properties.testSuite, addressRow, "Street", address.Street);
			}
			address.StreetType = ExcelUtils.getCellData(addressRow, "StreetType");
			if (address.StreetType.equals("!RANDOM!")) {
				address.StreetType = ClientAutoGen.getAddressStreetType().replace('"', ' ').trim();
				ExcelUtils.setCellData(properties.testSuite, addressRow, "StreetType", address.StreetType);
			}
			address.StreetDirection = ExcelUtils.getCellData(addressRow, "StreetDirection");
			if (address.StreetDirection.equals("!RANDOM!")) {
				address.StreetDirection = ClientAutoGen.getAddressStringDirection().replace('"', ' ').trim();
				ExcelUtils.setCellData(properties.testSuite, addressRow, "StreetDirection", address.StreetDirection);
			}
			address.City = ExcelUtils.getCellData(addressRow, "City");
			if (address.City.equals("!RANDOM!")) {
				address.City = ClientAutoGen.getAddressCity().replace('"', ' ').trim();
				ExcelUtils.setCellData(properties.testSuite, addressRow, "City", address.City);
			}
			address.Province = ExcelUtils.getCellData(addressRow, "Province");
			if (address.Province.equals("!RANDOM!")) {
				address.Province = mapProvince(ClientAutoGen.getAddressProvince().replace('"', ' ').trim());
				ExcelUtils.setCellData(properties.testSuite, addressRow, "Province", address.Province);
			}
			address.ZIP = ExcelUtils.getCellData(addressRow, "ZIP");
			if (address.ZIP.equals("!RANDOM!")) {
				address.ZIP = ClientAutoGen.getAddressPostalCode().replace('"', ' ').trim();
				ExcelUtils.setCellData(properties.testSuite, addressRow, "ZIP", address.ZIP);
			}

			Client.Addresses.put(address.AddressType, address);
		}

		return address;
	}

	public static int mapImmunizations(String dataRowNumber, Properties properties, ExcelUtils ExcelUtils) throws Exception {
		int dataRowNb = Integer.parseInt(dataRowNumber) - 1;
	
		//Sets the Excel Sheet to Environment
		if (!ExcelUtils.getCurrentSheetName().equalsIgnoreCase(properties.environment)) {
			ExcelUtils.setExcelSheet(properties.environment);

		}
		String clientInfoDataPath = ExcelUtils.getCellData(dataRowNb, 1);
		if (clientInfoDataPath.equalsIgnoreCase("NA")) {
			throw new Exception("Client Info is not provided");
		}
		
		//Sets the Excel Sheet to "Client"
		String clientInfoTab = clientInfoDataPath.split(properties.paramsDelimiter)[0];
		int clientInfoRow = Integer.parseInt(clientInfoDataPath.split(properties.paramsDelimiter)[1]) - 1;
		ExcelUtils.setExcelSheet(clientInfoTab);

		String immunizationDataPath = ExcelUtils.getCellData(clientInfoRow, "Immunization");
		if (immunizationDataPath.equalsIgnoreCase("NA")) {
			throw new Exception("Client Immunization is not provided");
		}

		String[] immunizations = immunizationDataPath.split(properties.datasetsDelimiter);
		String immunizationTab = "";
		Immunization immunization = null;
		
		
		
		int i;
		for (i = 0; i < immunizations.length; i++) {
			//Change to the immunization tab, checks if null
			if (immunizations[i].split(properties.paramsDelimiter)[0].length() > 0
					& !immunizationTab.equalsIgnoreCase(immunizations[i].split(properties.paramsDelimiter)[0])) {
				immunizationTab = immunizations[i].split(properties.paramsDelimiter)[0];
				ExcelUtils.setExcelSheet(immunizationTab);
			}
			
			int immunizationRow = Integer.parseInt(immunizations[i].split(properties.paramsDelimiter)[1]) - 1;
			immunization = new Immunization();
			immunization.Date_YYYYMMDD = ExcelUtils.getCellData(immunizationRow, "Date_YYYYMMDD");
			immunization.DateIsEstimated_YesNo = ExcelUtils.getCellData(immunizationRow, "DateIsEstimated_YesNo");
			immunization.ImmunizationBrand = ExcelUtils.getCellData(immunizationRow, "ImmunizationBrand");

			Client.Immunizations.add(immunization);
		}

		//Return the count of immunizations added
		return immunizations.length;
	}

	public static void generateClient(Properties properties) {
		ca.moh.panorama.client.ClientGenerator clientGen = new ca.moh.panorama.client.ClientGenerator();
		do {
			ClientAutoGen = clientGen.getClient();
			System.out.println("Next Client: " + ClientAutoGen.getLastName() + " - "
					+ ClientAutoGen.getAddressPostalCode() + " - " + ClientAutoGen.getAddressProvince());

		} while ((!properties.defaultProvince.equalsIgnoreCase("NA")
				&& (ClientAutoGen.getAddressPostalCode().replace('"', ' ').trim().length() == 0 || !ClientAutoGen
						.getAddressProvince().replace('"', ' ').trim().matches(properties.defaultProvince)))
				|| (properties.defaultProvince.equalsIgnoreCase("NA")
						&& (ClientAutoGen.getAddressPostalCode().replace('"', ' ').trim().length() == 0)));

		// System.out.println("getLastName: " + ClientAutoGen.getLastName());
		ClientAutoGen.setLastName(ClientAutoGen.getLastName().replaceAll("ON", "XXSupport"));
		ClientAutoGen.setFirstName("XXSupport" + ClientAutoGen.getFirstName());
	}

	public static String mapProvince(String source) {
		Map<String, String> map = new HashMap<String, String>();
		map.put("AB", "Alberta");
		map.put("BC", "British Columbia");
		map.put("MB", "Manitoba");
		map.put("NB", "New Brunswick");
		map.put("NL", "Newfoundland and Labrador");
		map.put("NS", "Nova Scotia");
		map.put("NT", "Northwest Territories");
		map.put("NU", "Nunavut");
		map.put("ON", "Ontario");
		map.put("PE", "Prince Edward Island");
		map.put("QC", "Quebec");
		map.put("SK", "Saskatchewan");
		map.put("YT", "Yukon");

		return map.get(source);
	}

	public static void printLog(ExtentTest test, String log, int logTypeId, Properties properties) {

		if ((properties.reportingLevel == 0 && logTypeId == 4) || (properties.reportingLevel == 1 && logTypeId < 6)
				|| (properties.reportingLevel >=2)) {
			if (test != null) {
				if (logTypeId == 4) {
					test.fail(log);
				} else if (logTypeId > 4) {
					test.log(Status.INFO, log);
				}
			}
//			try {
//				SqLiteUtil.insertRunLog(properties.logURL, properties.runid, log, logTypeId);
//			} catch (Exception e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
			System.out.println(Util.getTimeStamp() + " : [" + properties.testSuiteNM + "] " + log );
		}
	}

	public static WebDriver initBrowser(String BrowserType, String brBinaryPath, Properties properties) throws Exception {
		// if (wDriver != null) wDriver.quit();
		WebDriver wd = DriverFactory.getInstance().getDriver();
		DesiredCapabilities capabilities = null;

		Util.printLog(null, BrowserType, 6, properties);
		switch (Util.BrowserType.valueOf(BrowserType.toUpperCase())) {

	/*	case IE:
			// case 0:
			capabilities = DesiredCapabilities.internetExplorer();
			capabilities.setCapability(InternetExplorerDriver.INTRODUCE_FLAKINESS_BY_IGNORING_SECURITY_DOMAINS, true);
			capabilities.setCapability("useLegacyInternalServer", true);
			capabilities.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);
			capabilities.setCapability(InternetExplorerDriver.NATIVE_EVENTS, false);
			capabilities.setCapability("ignoreZoomSetting", true);

			// capabilities.setCapability(CapabilityType.BROWSER_NAME, "IE");
			capabilities.setCapability(InternetExplorerDriver.IE_ENSURE_CLEAN_SESSION, true);
			// capabilities.setCapability("browserstack.ie.enablePopups", "true");

			System.setProperty("webdriver.ie.driver", brBinaryPath);

			wd = new InternetExplorerDriver(capabilities);
			wd.getWindowHandle();

			break; */
		case EDGE:
			System.setProperty("webdriver.edge.driver", brBinaryPath); // put actual location
			wd = new EdgeDriver();
			break;
		case FF:
			// VM - Selenium 3 code
/*			 System.setProperty("webdriver.gecko.driver", brBinaryPath);
			 capabilities = DesiredCapabilities.firefox();
			 capabilities.setCapability("marionette", true);
			 capabilities.setCapability("acceptInsecureCerts", true);
			
			// FirefoxOptions options = new FirefoxOptions();
			// options.setBinary("./Common/SeleniumResources/firefox-46.0.win32.sdk/firefox-sdk/bin/firefox - Copy.exe"); //("C:/01.MOH/03.Tools/Mozila/32bit/firefox.exe");
			// capabilities.setCapability("moz:firefoxOptions", options);
			
			 wd = new FirefoxDriver(capabilities);
			 wd.get("https://google.com"); */
			// VM - Selenium 2
			System.setProperty("webdriver.gecko.driver", brBinaryPath);
			//File binaryFile = new File(brBinaryPath);// ("C:\\01.MOH\\02.Func\\02.Automation\\PHIX\\framework\\TAF\\common\\SeleniumResources\\firefox-46.0.1.win32.sdk\\firefox-sdk\\bin\\firefox.exe");
			//FirefoxBinary binary = new FirefoxBinary(binaryFile);
			FirefoxProfile profile = new FirefoxProfile();
			
			//TODO: load firebug
			if(properties.reportingLevel==4) {
				File firebug = new File(properties.fireBugPath);//"./common/SeleniumResources/firebug@software.joehewitt.com.xpi");
				profile.addExtension(firebug);				
				profile.setPreference("extensions.firebug.currentVersion",properties.fireBugVersion);// "2.0.19");
				
				File firepath = new File(properties.firePathPath);//"./common/SeleniumResources/FireXPath@pierre.tholence.com.xpi");
				profile.addExtension(firepath);
			}
			
			profile.setPreference("browser.formfill.enable", "false");
			profile.setPreference("dom.disable_beforeunload", true); //AK: added to disable warning when navigating away from ICON
			profile.setPreference("browser.link.open_newwindow.restriction", 0); //AK: added to open link in same tab for PHIX
			profile.setPreference("browser.link.open_newwindow", 1); //AK: added to open link in same tab for PHIX
			profile.setAcceptUntrustedCertificates(true);
			profile.setPreference("browser.download.folderList", 2);
			profile.setPreference("browser.download.manager.showWhenStarting", false);
			profile.setPreference("browser.helperApps.neverAsk.saveToDisk",
					"application/pdf,application/x-pdf,application/octet-stream");
			//TODO:vm
			profile.setPreference("network.proxy.type", 0);
			profile.setPreference("javascript.enabled", true);
		
			FirefoxOptions ffoptions = new FirefoxOptions();
			ffoptions.setCapability(CapabilityType.UNHANDLED_PROMPT_BEHAVIOUR,
					org.openqa.selenium.UnexpectedAlertBehaviour.IGNORE);
			ffoptions.setBinary("C:\\Program Files (x86)\\Mozilla Firefox\\firefox.exe"); //AK: added to resolve binary not found issue 2024-09-26
			wd = new FirefoxDriver(ffoptions);
			break;
		case CH:
			// case 2:
			// System.setProperty("webdriver.chrome.driver",
			// "../Common/lib/chromedriver.exe");
			System.setProperty("webdriver.chrome.driver", brBinaryPath);
			
			ChromeOptions options = new ChromeOptions();
		    options.addArguments("test-type");
		    options.addArguments("start-maximized");
		    options.addArguments("--js-flags=--expose-gc");
		    options.addArguments("--enable-precise-memory-info");
		    options.addArguments("--disable-popup-blocking");
		    options.addArguments("--disable-default-apps");
		    options.addArguments("--disable-gpu");
		    options.addArguments("--enable-automation");
		    options.addArguments("test-type=browser");
		    options.addArguments("disable-infobars");
		    options.addArguments("disable-extensions");
		    options.addArguments("disable-notifications");
		    options.setExperimentalOption("useAutomationExtension", false);

		    wd = new ChromeDriver(options);
			//wd.get("http://www.google.com/xhtml");
			break;
		case HTMLUNIT:
			// VM - Selenium 3 code
			// wd = new HtmlUnitDriver(BrowserVersion.INTERNET_EXPLORER);
			// ((HtmlUnitDriver)wd).setJavascriptEnabled(true);
			//
			// wd.get("http://www.google.com/xhtml");
			break;
		case REMOTE:
			// TODO: commented to implement Appium
			// capabilities = DesiredCapabilities.firefox();
			// wd = new RemoteWebDriver(new URL("http://192.168.1.21:5566/wd/hub"),
			// capabilities);
			// wd.get("http://www.google.com/xhtml");
			capabilities = new DesiredCapabilities();
			String path = new File(brBinaryPath).getCanonicalPath();
			capabilities.setCapability("app", path);// "Microsoft.WindowsCalculator_8wekyb3d8bbwe!App");
			wd = new RemoteWebDriver(new URL("http://127.0.0.1:4723"), capabilities); // new WindowsDriver(new
																						// URL("http://0.0.0.0:4723/wd/hub"),
																						// capabilities); //new
																						// RemoteWebDriver(new
																						// URL("http://127.0.0.1:4723"),
																						// capabilities);
			// wd.findElement(new By.ByXPath("//Button[starts-with(@Name,
			// 'Menu')]")).click();

			// String windhandl = wd.
			// wd.get("http://www.google.com/xhtml");
			wd.quit();

			break;
		default:
			throw new Exception("Error : Invalid browser type");
		}
		
		wd.manage().window().maximize();
		wd.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		return wd;
	}

	public static void fileDialog( ) {
		ComThread.Release();
		File file = new File("lib", "jacob-1.18-x64.dll"); // "jacob-1.15-M4-x64.dll"); //path to the jacob dll
		System.setProperty(LibraryLoader.JACOB_DLL_PATH, file.getAbsolutePath());

		AutoItX x = new AutoItX();
		String notepad = "Untitled - Notepad";
		String testString = "this is a test.";
		x.run("notepad.exe");
		x.winActivate(notepad);
		x.winWaitActive(notepad);
		x.send(testString);
		// Assert.assertTrue(x.winExists(notepad, testString));
		x.winClose(notepad, testString);
		x.winWaitActive("Notepad");
		x.send("{ALT}n");
		// Assert.assertFalse(x.winExists(notepad, testString));
		ComThread.Release();
	}

	private static boolean resultSwitchExpectedValue = true;
	private static boolean isResultSwitchPass = true;

	public static void initResultSwitch(boolean expected) {
		resultSwitchExpectedValue = expected;
	}

	public static boolean setResultSwitch(boolean actual) {
		if (resultSwitchExpectedValue != actual)
			isResultSwitchPass = false;
		return isResultSwitchPass;
	}

	public static boolean isResultSwitchPass() {
		return isResultSwitchPass;
	}
	
	public static boolean isAlertPresent(WebDriver driver) {
        try {
        	driver.switchTo().alert();
            return true;
            } catch (NoAlertPresentException e) {
          return false;
          }
        }
	
	public static void isUIblocked(WebDriver driver, Properties properties) {
          try {
        	   //String styleBottom = iMMPage.getElement_BlockUIBottomWebElement().getCssValue("display"); //Properties.driver.findElement(By.xpath("//div[@class='ui-widget-overlay ui-spotlight ui-spotlight-bottom ui-helper-hidden']")).getCssValue("display");
        	   //String styleLeft = iMMPage.getElement_BlockUILeftWebElement().getCssValue("display"); //Properties.driver.findElement(By.xpath("//div[@class='ui-widget-overlay ui-spotlight ui-spotlight-left ui-helper-hidden']")).getCssValue("display");
        	
        	   String styleBottom = driver.findElement(By.xpath("//div[@class='ui-widget-overlay ui-spotlight ui-spotlight-bottom ui-helper-hidden']")).getCssValue("display");
        	   String styleLeft = driver.findElement(By.xpath("//div[@class='ui-widget-overlay ui-spotlight ui-spotlight-left ui-helper-hidden']")).getCssValue("display");
        	   if(styleBottom.contains("block") || styleLeft.contains("block"))
        	   {
        		   //iMMPage.click_CloseButton();
        		   driver.findElement(By.xpath("//div[@class='phsdsm-ui-command-button-cc phsdsm-ui-button-right']")).click();
        		   driver.switchTo().alert().accept();
				   try {
					Thread.sleep(properties.waitLong * 2);
				    } catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
        	   }
               } catch (NoSuchElementException e) {
                   
               }
        }

	public static void writeFile(String filePath, String fileContent) throws IOException {
		FileWriter wr = null;
		try {
			wr = new FileWriter(filePath, false);
			wr.write(fileContent); //(locatorsFile);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			throw new RuntimeException(e);
		} finally {			
			wr.flush();
			wr.close();
		}
	}
	
	public static void fluentWait(WebDriver driver, int timeoutSec, int pollingSec, String elementXPath) {
		try {
			//Declare and initialise a fluent wait
			FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
			//Specify the timout of the wait
			wait.withTimeout(Duration.ofSeconds(timeoutSec));
			//Sepcify polling time
			wait.pollingEvery(Duration.ofSeconds(pollingSec));
			//Specify what exceptions to ignore
			wait.ignoring(NoSuchElementException.class);
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(elementXPath)));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			throw new RuntimeException(e);
		} 
	}
	
	public static void getTabFocus(WebDriver driver, String tabTitle) {
		try {
			Object[] windowHandles=driver.getWindowHandles().toArray();
			
			for(Object winHandle:windowHandles) {
				driver.switchTo().window((String) winHandle);
				if((driver.getTitle()).contains(tabTitle)) break;
				}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			throw new RuntimeException(e);
		} 
	}
}
