package appModules;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.io.RandomAccessBuffer;
import org.apache.pdfbox.io.RandomAccessFile;
import org.apache.pdfbox.pdfparser.PDFParser;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.util.IOUtils;
//import org.apache.pdfbox.text.PDFTextStripper;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import pageObjects.BasePage;
import utility.Properties;
import utility.ScreenShot;
import utility.Util;
import utility.SaveImagesInPdf;

public class BaseAction {

	/**
	 * Waits for a window to appear, then switches to it.
	 * 
	 * @param regex
	 *            Regex enabled. Url of the window, or title.
	 * @return
	 */

	public static String reportFolder = "";
	
	public String getReportFolder() {
		return BaseAction.reportFolder;
	}
	
	private static int attempts = 0;

	public static boolean ifAlertPresentSwitchToIt(WebDriver driver, Properties properties) {

		boolean presentFlag = false;
		try {
			Alert alert = driver.switchTo().alert();
			presentFlag = true;
			// alert.accept();

		} catch (NoAlertPresentException ex) {
			// ex.printStackTrace();
			Util.printLog(null, "No Alert Present Exception", 6, properties);
		}
		return presentFlag;
	}

	private static String baseWindowHandle = null;
	private static String switchedToWindowHandle = null;

	public static void closeSubWindow(WebDriver driver) {
		if (baseWindowHandle != null && switchedToWindowHandle != null) {
			driver.switchTo().window(switchedToWindowHandle);
			driver.close();
			driver.switchTo().window(baseWindowHandle);
		}
	}

	public static boolean waitForWindow(WebDriver driver, String regex, Properties properties) throws Exception {
		baseWindowHandle = driver.getWindowHandle();

		Set<String> windows = driver.getWindowHandles();
		// int attempts = 0;
		int MAX_ATTEMPTS = 10;

		for (String window : windows) {
			try {
				driver.switchTo().window(window);

				Pattern p = Pattern.compile(regex);
				Matcher m = p.matcher(driver.getCurrentUrl());

				if (m.find()) {
					attempts = 0;
					return switchToWindow(driver, regex, properties);
				} else {
					// try for title
					m = p.matcher(driver.getTitle());

					if (m.find()) {
						attempts = 0;
						return switchToWindow(driver, regex, properties);
					}
				}
			} catch (NoSuchWindowException e) {
				if (attempts <= MAX_ATTEMPTS) {
					attempts++;

					try {
						Thread.sleep(properties.waitLong);
					} catch (Exception x) {
						x.printStackTrace();
					}

					return waitForWindow(driver, regex, properties);
				} else {
					// fail("Window with url|title: " + regex + " did not appear
					// after " + MAX_ATTEMPTS + " tries. Exiting.");
				}
			}
		}

		// when we reach this point, that means no window exists with that
		// title..
		if (attempts == MAX_ATTEMPTS) {
			// fail("Window with title: " + regex + " did not appear after 5
			// tries. Exiting.");
			attempts = 0;
			return false;
		} else {
			attempts++;
			Util.printLog(null, "#waitForWindow() : Window doesn't exist yet. [" + regex + "] Trying again. " + attempts
					+ "/" + MAX_ATTEMPTS, 6, properties);
			try {
				Thread.sleep(properties.waitLong);
			} catch (Exception x) {
				x.printStackTrace();
			}
			return waitForWindow(driver, regex, properties);
		}
	}

	/**
	 * Switch's to a window that is already in existence.
	 * 
	 * @param regex
	 *            Regex enabled. Url of the window, or title.
	 * @return
	 * @throws Exception 
	 */
	public static boolean switchToWindow(WebDriver driver, String regex, Properties properties) throws Exception {
		Set<String> windows = driver.getWindowHandles();

		for (String window : windows) {
			driver.switchTo().window(window);
			Util.printLog(null,
					String.format("#switchToWindow() : title=%s ; url=%s", driver.getTitle(), driver.getCurrentUrl()),
					6, properties);

			Pattern p = Pattern.compile(regex);
			Matcher m = p.matcher(driver.getTitle());

			if (m.find()) {
				switchedToWindowHandle = window;
				Thread.sleep(properties.waitLong);
				properties.host = driver.getCurrentUrl().split("/")[2];
				driver.manage().window().maximize();
				return true;
			}

			else {
				m = p.matcher(driver.getCurrentUrl());
				if (m.find()) {
					switchedToWindowHandle = window;
					Thread.sleep(properties.waitLong);
					properties.host = driver.getCurrentUrl().split("/")[2];
					driver.manage().window().maximize();
					return true;
				}
			}
		}

		return false;
	}
	
	public static void switchToNewWindow(WebDriver driver, Properties properties, String winHandleSwitchFrom) throws IOException {
	try {
			for(String winHandle : driver.getWindowHandles())
			{
				if(!winHandle.equals(winHandleSwitchFrom))
				{
					driver.switchTo().window(winHandle);
					Util.printLog(null,
							String.format("#switchToWindow() : title=%s ; url=%s", driver.getTitle(), driver.getCurrentUrl()),
							6, properties);
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
	}
	
	/**
	 * Close a window that is already in existence.
	 * 
	 * @param regex
	 *            Regex enabled. Url of the window, or title.
	 * @return
	 * @throws Exception 
	 */
	public static boolean closeWindow(WebDriver driver, String regex, Properties properties) throws Exception {
		Set<String> windows = driver.getWindowHandles();

		for (String window : windows) {
			driver.switchTo().window(window);
			Util.printLog(null,
					String.format("#switchToWindow() : title=%s ; url=%s", driver.getTitle(), driver.getCurrentUrl()),
					6, properties);

			Pattern p = Pattern.compile(regex);
			Matcher m = p.matcher(driver.getTitle());

			if (m.find()) {
				driver.close();
				Set<String> remainingHandles = driver.getWindowHandles();
			    if (!remainingHandles.isEmpty()) {
			        driver.switchTo().window(remainingHandles.iterator().next());
			    }
				return true;
			}

			else {
				m = p.matcher(driver.getCurrentUrl());
				if (m.find()) {
					driver.close();
					Set<String> remainingHandles = driver.getWindowHandles();
				    if (!remainingHandles.isEmpty()) {
				        driver.switchTo().window(remainingHandles.iterator().next());
				    }
					return true;
				}
			}
		}

		return false;
	}
	
	public static String getCurrentWindow(WebDriver driver, Properties properties) throws IOException {
	try {
			String winHandleCurrent = properties.driver.getWindowHandle();		
			Util.printLog(null,
					String.format("#currentWindow() : title=%s ; url=%s", driver.getTitle(), driver.getCurrentUrl()),
					6, properties);
            return winHandleCurrent;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		} 
	}

	public static void switchToFrame(WebDriver driver, Properties properties, boolean tofaultContent, String stFrameName) throws IOException {
	try {
		if (tofaultContent)
			driver.switchTo().defaultContent();
		
//		driver.switchTo().frame("bottom"); 
		driver.switchTo().frame(stFrameName); 
		
		Util.printLog(null,
				String.format("#switchToFrame(): defaultContent=%s; Name=%s", tofaultContent, stFrameName),
				6, properties);
		
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
	}
	
	public static void clickOverridelink(WebDriver driver) {
		try {
		if (driver.getPageSource().contains("Continue to this website (not recommended)")) {
			driver.get("javascript:document.getElementById('continueLink').click();");
		}
		// Continue to this webpage (not recommended)
		if (driver.getPageSource().contains("Continue to this webpage (not recommended)")) {
			driver.get("javascript:document.getElementById('continueLink').click();");
		}
		} catch(UnhandledAlertException | NoAlertPresentException ue) {
			System.out.println("No overide link present");
		}
	}

	public static boolean closeAlert(WebDriver driver, Properties properties) {
		try {
			Alert alert = driver.switchTo().alert();
			Util.printLog(null, "Alert [" + alert.getText() + "]", 6, properties);
			Robot r = new Robot();
			r.keyPress(KeyEvent.VK_ENTER);
			r.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(properties.waitLong * 2);
			return true;
		} // try
		catch (NoAlertPresentException | AWTException | InterruptedException Ex) {
			Util.printLog(null, "No Alert", 6, properties);
		}
		return false;
	}

	public static boolean acceptAlert(WebDriver driver, Properties properties) {
		try {
			Alert alert = driver.switchTo().alert();
			Util.printLog(null, "Alert [" + alert.getText() + "]", 6, properties);
			alert.accept();
			return true;
		} // try
		catch (NoAlertPresentException Ex) {
			Util.printLog(null, "No Alert", 6, properties);
		}
		return false;
	}

	public static void takeScreenShot(String action, ExtentTest test, WebDriver driver, String reportFolder) {
		try {
			ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action.replaceAll("[^A-Za-z0-9]", "") + ".png");
			test.addScreenCaptureFromPath(action.replaceAll("[^A-Za-z0-9]", "") + ".png");
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

	}

	public static String takePDF(URL pdfURL, String action, ExtentTest test, String reportFolder) throws Exception {

		InputStream in = pdfURL.openStream();
		Files.copy(in, Paths.get(reportFolder + "/" + action.replaceAll("[^A-Za-z0-9]", "") + ".pdf"),
				StandardCopyOption.REPLACE_EXISTING);
		in.close();
		return reportFolder + "/" + action.replaceAll("[^A-Za-z0-9]", "") + ".pdf";
	}

	public static enum PDFValidations {
		STRING_EXISTS, REGEX_EXISTS
	}

	public static void verifyPDF(String filePath, String action, ExtentTest test,
			HashMap<String, PDFValidations> validations, Properties properties) throws Exception {

		String pdfText = pdfToText(filePath);

		Util.printLog(null, "pdf text: " + pdfText, 6, properties);

		if (pdfText.length() == 0) {
			throw new Exception(action + "Error: cannot read PDF File [" + filePath + "]");
		}

		// for (PDFValidations validationtype : validations.keySet()) {
		for (String expectedValue : validations.keySet()) {
			PDFValidations validationtype = validations.get(expectedValue);
			switch (validationtype) {
			case STRING_EXISTS:
				if (pdfText.indexOf(expectedValue) > -1) {
					test.pass(action + " - PDF Verified [" + validationtype + "] - expected value [" + expectedValue
							+ "] found");
					// System.out.println(action + " - PDF Verified [" + validationtype + "] -
					// expected value ["
					// + expectedValue + "] found");
				} else {
					Util.printLog(test, action + " - PDF Not Verified [" + validationtype + "] - expected value ["
							+ expectedValue + "] not found in [" + filePath + "]", 4, properties);
				}
				break;
			case REGEX_EXISTS:
				if (Pattern.compile(expectedValue).matcher(pdfText).find()) {
					test.pass(action + " - PDF Verified [" + validationtype + "] - expected value [" + expectedValue
							+ "] found");
					// System.out.println(action + " - PDF Verified [" + validationtype + "] -
					// expected value ["
					// + expectedValue + "] found");
				} else {
					Util.printLog(test, action + " - PDF Not Verified [" + validationtype + "] - expected value ["
							+ expectedValue + "] not found in [" + filePath + "]", 4, properties);
				}
				break;
			default:
				throw new Exception(
						action + " Error: PDF Validation is not implemented [" + validationtype.toString() + "]");
			}
		}

	}

	public static String pdfToText(String filePath) throws IOException {
		PDFParser parser;
		PDFTextStripper pdfStripper;
		PDDocument pdDoc;
		COSDocument cosDoc;

		String Text;
		File file;

		pdfStripper = null;
		pdDoc = null;
		cosDoc = null;

		file = new File(filePath);
		parser = new PDFParser(new RandomAccessFile(file, "r")); // update for
																	// PDFBox V
																	// 2.0

		parser.parse();
		cosDoc = parser.getDocument();
		pdfStripper = new PDFTextStripper();
		pdDoc = new PDDocument(cosDoc);
		pdDoc.getNumberOfPages();
		pdfStripper.setStartPage(1);
		pdfStripper.setEndPage(10);

		// reading text from page 1 to 10
		// if you want to get text from full pdf file use this code
		// pdfStripper.setEndPage(pdDoc.getNumberOfPages());

		Text = pdfStripper.getText(pdDoc);
		return Text;
	}

	public static void selectFileToUpload(WebDriver driver, ExtentTest test, String filePath, String fileName,
			String parentAction,Properties properties) throws Exception {
		String action = "";
		Util.printLog(test, "action: selectFileToUpload", 6, properties);
		Util.printLog(test, "	filePath: " + filePath, 6, properties);
		Util.printLog(test, "	fileName: " + fileName, 6, properties);
		try {
			action = parentAction + " [File Upload Dialog]";
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.alertIsPresent());

			Alert alert = driver.switchTo().alert();

			alert.sendKeys(filePath + fileName); // C:/01.MOH/02.Func/02.Automation/PHIX/PHIX_at.zip

			// hit enter
			Robot r = new Robot();
			r.keyPress(KeyEvent.VK_ENTER);
			r.keyRelease(KeyEvent.VK_ENTER);

			// switch back
			if (!ifAlertPresentSwitchToIt(driver, properties)) {
				driver.switchTo().activeElement();
				test.pass(action + " - uploaded");
			} else {
				throw new Exception("Cannot close File Upload dialog");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void clickAndSaveFileIE() throws Exception {
		Robot robot = new Robot();

		// // Wait for the download manager to open
		Thread.sleep(2000);

		// Switch to download manager tray via Alt+N
		robot.keyPress(KeyEvent.VK_ALT);
		robot.keyPress(KeyEvent.VK_N);
		robot.keyRelease(KeyEvent.VK_N);
		robot.keyRelease(KeyEvent.VK_ALT);
		Thread.sleep(2000);

		// Press S key to save
		robot.keyPress(KeyEvent.VK_S);
		robot.keyRelease(KeyEvent.VK_S);
		Thread.sleep(2000);

		// Switch back to download manager tray via Alt+N
		robot.keyPress(KeyEvent.VK_ALT);
		robot.keyPress(KeyEvent.VK_N);
		robot.keyRelease(KeyEvent.VK_N);
		robot.keyRelease(KeyEvent.VK_ALT);

		// Tab to X exit key
		robot.keyPress(KeyEvent.VK_TAB);
		robot.keyRelease(KeyEvent.VK_TAB);

		robot.keyPress(KeyEvent.VK_TAB);
		robot.keyRelease(KeyEvent.VK_TAB);

		robot.keyPress(KeyEvent.VK_TAB);
		robot.keyRelease(KeyEvent.VK_TAB);

		// Press Enter to close the Download Manager
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
	}

	public static void clickAllowOnesIE() throws Exception {
		Robot robot = new Robot();

		// // Wait for the download manager to open
		Thread.sleep(2000);

		// Switch to download manager tray via Alt+N
		robot.keyPress(KeyEvent.VK_ALT);
		robot.keyPress(KeyEvent.VK_N);
		robot.keyRelease(KeyEvent.VK_N);
		robot.keyRelease(KeyEvent.VK_ALT);
		Thread.sleep(2000);

		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		// // Press S key to save
		// robot.keyPress(KeyEvent.VK_S);
		// robot.keyRelease(KeyEvent.VK_S);
		// Thread.sleep(2000);
		//
		// // Switch back to download manager tray via Alt+N
		// robot.keyPress(KeyEvent.VK_ALT);
		// robot.keyPress(KeyEvent.VK_N);
		// robot.keyRelease(KeyEvent.VK_N);
		// robot.keyRelease(KeyEvent.VK_ALT);

		// // Tab to X exit key
		// robot.keyPress(KeyEvent.VK_TAB);
		// robot.keyRelease(KeyEvent.VK_TAB);
		//
		// robot.keyPress(KeyEvent.VK_TAB);
		// robot.keyRelease(KeyEvent.VK_TAB);
		//
		// robot.keyPress(KeyEvent.VK_TAB);
		// robot.keyRelease(KeyEvent.VK_TAB);
		//
		// // Press Enter to close the Download Manager
		// robot.keyPress(KeyEvent.VK_ENTER);
		// robot.keyRelease(KeyEvent.VK_ENTER);
	}

	public static void enterText(String text) throws Exception {

		StringSelection stringSelection = new StringSelection(text);
		Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
		clipboard.setContents(stringSelection, stringSelection);

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);

		robot.keyPress(KeyEvent.VK_TAB);
		robot.keyRelease(KeyEvent.VK_TAB);
	}

	public static void robotKeyPress(int[] keys) throws Exception {
		Robot robot = new Robot();
		for (int i = 0; i < keys.length; i++) {
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
		}
	}

	public static void verifyPDFReport(ExtentTest test, String directoryPath, Date thresholdDate, String expectedValue)
			throws Exception, IOException {
		File directory = new File(directoryPath);
		File[] files = directory.listFiles();
		File lastFile = null;
		for (File file : files) {
			if (lastFile == null) {
				lastFile = file;
			} else if (lastFile.lastModified() < file.lastModified()) {
				lastFile = file;
			}
		}

		String action = "PDF Report [Search Report File]";
		if (lastFile == null) {
			test.pass(action + " - not found");
		} else {
			test.pass(action + " - found [" + lastFile.getName() + "]");
			System.out.println(
					"found - " + lastFile.getName() + ";" + lastFile.lastModified() + ">" + thresholdDate.getTime()
							+ ";" + (lastFile.lastModified() > thresholdDate.getTime() ? true : false));

			// TODO: Parse PDF
			PDDocument document = PDDocument.load(lastFile);
			PDFTextStripper s = new PDFTextStripper();
			String content = s.getText(document);

			action = "PDF Report [Search expected value]";
			if (content.contains(expectedValue)) {
				test.pass(action + " - found [" + expectedValue + "]");
			} else {
				test.fail(action + " - not found [" + expectedValue + "]");
				System.out.println("Report content: " + content);
			}
		}
	}

	public static String readReport(WebDriver driver, String host, String requesturl, String requestMethod, String user,
			String psw, LinkedHashMap<String, String> urlparammap, String reportFormat) throws Exception {
		String report = null;

		// setup the request
		Set<org.openqa.selenium.Cookie> cookies = driver.manage().getCookies();
		String cookieString = "";

		for (org.openqa.selenium.Cookie cookie : cookies) {
			cookieString += cookie.getName() + "=" + cookie.getValue() + ";";
		}
		javax.net.ssl.HttpsURLConnection.setDefaultHostnameVerifier(new javax.net.ssl.HostnameVerifier() {

			public boolean verify(String hostname, javax.net.ssl.SSLSession sslSession) {
				// if (hostname.equals("10.69.18.20")) {
				if (hostname.equals(host)) {
					return true;
				}
				return false;
			}
		});
		// https://10.69.18.20/Inventory/servlets/LabelsServlet
		String request = "https://" + host + requesturl;

		HttpURLConnection connection = null;
		OutputStreamWriter writer = null;
		InputStream inputStream = null;
		String charset = "UTF-8";
		String paramsString = "";
		if (urlparammap != null) {
			String[] paramnames = urlparammap.keySet().toArray(new String[urlparammap.keySet().size()]);
			for (int i = 0; i < paramnames.length; i++) {
				paramsString += paramnames[i] + "=" + URLEncoder.encode(urlparammap.get(paramnames[i]), charset);
				
				if (i < paramnames.length - 1)
					paramsString += "&";
			}
		}

		System.out.println("paramnames: " + paramsString);
		
		try {
			if (requestMethod.equalsIgnoreCase("GET")) {
				if (paramsString.length() > 0) {
					connection = (HttpURLConnection) new URL(request + "?" + paramsString).openConnection();
				} else {
					connection = (HttpURLConnection) new URL(request).openConnection();
				}

				// String userPassword = "valery.malenkov@oneid.on.ca:training";
				// //"Amol.Kapadia@oneid.on.ca:training";
				String encoding = new String(org.apache.commons.codec.binary.Base64
						.encodeBase64(org.apache.commons.codec.binary.StringUtils.getBytesUtf8(user + ":" + psw)));

				connection.addRequestProperty("Authorization", "Basic " + encoding);
				connection.addRequestProperty("Cookie", cookieString);
				connection.setRequestProperty("Accept-Charset", charset);
				connection.setRequestMethod(requestMethod);
			} else if (requestMethod.equalsIgnoreCase("POST")) {

				connection = (HttpURLConnection) new URL(request).openConnection();
				connection.setDoOutput(true);
				connection.setRequestProperty("Accept-Charset", charset);
				connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded;charset=" + charset);
				// String userPassword = "valery.malenkov@oneid.on.ca:training";
				// //"Amol.Kapadia@oneid.on.ca:training";
				String encoding = new String(org.apache.commons.codec.binary.Base64
						.encodeBase64(org.apache.commons.codec.binary.StringUtils.getBytesUtf8(user + ":" + psw)));

				connection.addRequestProperty("Authorization", "Basic " + encoding);
				connection.addRequestProperty("Cookie", cookieString);
				connection.setRequestMethod(requestMethod);

				if (paramsString.length() > 0) {
					try (OutputStream output = connection.getOutputStream()) {
						output.write(paramsString.getBytes(charset));
					}
				}
			}

			inputStream = connection.getInputStream();
			
			switch (reportFormat) {
			case "pdf":
				try{
					PDFParser TestPDF = new PDFParser(new RandomAccessBuffer(inputStream));
				
				TestPDF.parse();
				report = new PDFTextStripper().getText(TestPDF.getPDDocument());
				System.out.println("parse pdf:" + report);
				}catch(Exception ex) {
					throw new Exception("PDF read/parse Exception: " + ex.getMessage());
				}
				break;
			case "binary":
				BufferedReader bufferedReader = null;
				try {
					bufferedReader = new BufferedReader(new InputStreamReader(inputStream));

					String line;
					StringBuffer response = new StringBuffer();
					while ((line = bufferedReader.readLine()) != null) {
						response.append(line);
						response.append('\r');
					}
					report = response.toString();
					System.out.println("parse binary:" + report);
				} catch (Exception ex) {
					throw ex;
				} finally {
					bufferedReader.close();
				}
				break;
			case "file":
				OutputStream out = null;
				try {
					out = new FileOutputStream(new File("C:\\temp\\temp.html"));
					byte[] buf = new byte[1024];
					int len;
					while ((len = inputStream.read(buf)) > 0) {
						out.write(buf, 0, len);
					}
					report = "C:\\temp\\temp.html";

				} catch (Exception e) {
					throw e;
				} finally {
					out.close();
				}
				break;
			default:
				throw new Exception("Report Format is not implemented [" + reportFormat + "]");
			}
			return report;
		} catch (Exception ex) {
			throw ex;
		} finally {
			if (inputStream != null)
				inputStream.close();
			if (writer != null) {
				writer.close();
			}
			if (connection != null) {
				connection.disconnect();
				connection = null;
			}
			System.gc ();
			System.runFinalization ();
		}
	}
	
	public static String postFormData(WebDriver driver, Properties properties, String host, String requesturl, String requestMethod, String user,
			String psw, String postParam, String reportFormat) throws Exception {
		String report = "";

		// setup the request
		Set<org.openqa.selenium.Cookie> cookies = driver.manage().getCookies();
		String cookieString = "";

		for (org.openqa.selenium.Cookie cookie : cookies) {
			cookieString += cookie.getName() + "=" + cookie.getValue() + ";";
		}
		javax.net.ssl.HttpsURLConnection.setDefaultHostnameVerifier(new javax.net.ssl.HostnameVerifier() {

			public boolean verify(String hostname, javax.net.ssl.SSLSession sslSession) {
				// if (hostname.equals("10.69.18.20")) {
				//commented for GDC
			//	if (hostname.equals(host)) {
					return true;
			//	}
			//	return false;
			}
		}); 
		// https://10.69.18.20/Inventory/servlets/LabelsServlet
 		String request = "https://" + host + requesturl;
		//String request = "https://" + "www.panorama.prod.ehealthontario.ca" + requesturl;
		HttpURLConnection connection = null;
		OutputStreamWriter writer = null;
		InputStream inputStream = null;
		String charset = "UTF-8";
		String paramsString = "";
		//paramsString = postParam;
		int timeout = properties.waitImplicit*30;

		System.out.println("paramnames: " + postParam);

		try {
			   if (requestMethod.equalsIgnoreCase("POST")) {

				connection = (HttpURLConnection) new URL(request).openConnection();
				//connection.setDoOutput(true);
				connection.setRequestProperty("Accept-Charset", "ISO-8859-1,utf-8;q=0.7,*;q=0.7");
				connection.setRequestProperty("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
				connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
				connection.setRequestProperty("X-Requested-With", "XMLHttpRequest");
				// String userPassword = "valery.malenkov@oneid.on.ca:training";
				// //"Amol.Kapadia@oneid.on.ca:training";
				String encoding = new String(org.apache.commons.codec.binary.Base64
						.encodeBase64(org.apache.commons.codec.binary.StringUtils.getBytesUtf8(user + ":" + psw)));

				connection.addRequestProperty("Authorization", "Basic " + encoding);
				connection.addRequestProperty("Cookie", cookieString);
				connection.setRequestMethod(requestMethod);
				connection.setConnectTimeout(timeout);
				connection.setReadTimeout(timeout);
				// For POST only - START
				connection.setDoOutput(true);
				OutputStream os = connection.getOutputStream();
				os.write(postParam.getBytes());
				os.flush();
				os.close();
				// For POST only - END
			}
			   if (requestMethod.equalsIgnoreCase("GET")) {
					if (paramsString.length() > 0) {
						connection = (HttpURLConnection) new URL(request + "?" + paramsString).openConnection();
					} else {
						connection = (HttpURLConnection) new URL(request).openConnection();
					}

					connection.addRequestProperty("Cookie", cookieString);
					connection.setRequestMethod("GET");
				}

			inputStream = connection.getInputStream();
			
			
			switch (reportFormat) {
			case "pdf":
				PDFParser TestPDF = new PDFParser(new RandomAccessBuffer(inputStream));
				TestPDF.parse();
				report = new PDFTextStripper().getText(TestPDF.getPDDocument());
				System.out.println("parse pdf:" + (properties.reportingLevel<3 && report.length() > 99 ? report.substring(0,100) : report));
				SaveImagesInPdf logo = new SaveImagesInPdf();
				logo.getImage(TestPDF.getPDDocument());
				report = report + logo.logoPresent;
				
				
			    
				break;
			case "binary":
				BufferedReader bufferedReader = null;
				try {
					
					bufferedReader = new BufferedReader(new InputStreamReader(inputStream));

					String line;
					StringBuffer response = new StringBuffer();
					while ((line = bufferedReader.readLine()) != null) {
						response.append(line);
						response.append('\r');
					} 
					report = response.toString();
					System.out.println("parse binary:" + (properties.reportingLevel<3 && report.length() > 99 ? report.substring(0,100) : report));
					
				} catch (Exception ex) {
					throw ex;
				} finally {
					bufferedReader.close();
				}
				break;
			case "excel":
				try {
					byte[] buffer =  IOUtils.toByteArray(inputStream);
					ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(buffer);
					Workbook workbook = org.apache.poi.ss.usermodel.WorkbookFactory.create(byteArrayInputStream);
				    Sheet datatypeSheet = workbook.getSheetAt(0);
					Iterator<Row> iterator = datatypeSheet.iterator();
					while (iterator.hasNext()) {

		                Row currentRow = iterator.next();
		                Iterator<Cell> cellIterator = currentRow.iterator();

		                while (cellIterator.hasNext()) {

		                    Cell currentCell = cellIterator.next();
		                    
		                    // JZ - Selenium 4.10.0
		                    if (currentCell.getCellType() == CellType.STRING) {
//		                    if (currentCell.getCellTypeEnum() == CellType.STRING) {
		                        //System.out.print(currentCell.getStringCellValue() + "--");
		                    	report = report.concat(currentCell.getStringCellValue() + " | ");
		                    	// JZ - Selenium 4.10.0
		                    } else if (currentCell.getCellType() == CellType.NUMERIC) {
//		                    } else if (currentCell.getCellTypeEnum() == CellType.NUMERIC) {
		                        //System.out.print(currentCell.getNumericCellValue() + "--");
		                    	report = report.concat(String.valueOf(currentCell.getNumericCellValue()) + " | ");
		                    }
		                }
		                report = report.concat("\n");
		                //System.out.println();

		            }
					//report = workbook.;
					System.out.println("parse excel:" + (properties.reportingLevel<3 && report.length() > 99 ? report.substring(0,100) : report));
					
				} catch (Exception ex) {
					throw ex;
				} 			
			    
				break;
			case "file":
				OutputStream out = null;
				try {
					out = new FileOutputStream(new File("C:\\temp\\temp.html"));
					byte[] buf = new byte[1024];
					int len;
					while ((len = inputStream.read(buf)) > 0) {
						out.write(buf, 0, len);
					}
					report = "C:\\temp\\temp.html";

				} catch (Exception e) {
					throw e;
				} finally {
					out.close();
				}
				break;
			default:
				throw new Exception("Report Format is not implemented [" + reportFormat + "]");
			}
			return report;
		} catch(java.net.SocketTimeoutException toex) {
			throw new java.net.SocketTimeoutException(toex.getMessage() + "[" + timeout + "ms]");
		} catch (Exception ex) {			
			throw ex; 
		} finally {
			if (inputStream != null)
				inputStream.close();
			if (writer != null) {
				writer.close();
			}
			if (connection != null)
				connection.disconnect();
		}
	}
	
	public static String buildRequest(WebDriver driver, String formId)
	{
		String buildReuest = ((JavascriptExecutor)driver).executeScript("var kvpairs = [];" + 
                "var form = document.getElementById('" + formId + "');" + 
                "for ( var i = 0; i < form.elements.length; i++ ) {" + 
                "var e = form.elements[i];" + 
                "kvpairs.push(encodeURIComponent(e.name) + \"=\" + encodeURIComponent(e.value));" + 
                "}" + 
                "var queryString = kvpairs.join(\"&\");" +
                "return queryString;").toString();
		return buildReuest;
	}
	
	public static void read_validateReport(WebDriver driver, ExtentTest test, String action,String url, LinkedHashMap<String, String> urlparammap,
			String[] expectedvalues, Properties properties) throws Exception {
		try {
			//action = action + " [Report]";			
			String report = readReport(driver, properties.host, url, "GET",
					properties.user, properties.psw, urlparammap, "pdf");
			if (report.length() == 0) {
				test.fail(action + " - cannot parse");
				return;
			}
			test.pass(action + " - parsed");

			//action = action + " [Validate Report]";
			if (expectedvalues != null) {
				for (String expectedvalue : expectedvalues) {
					if (report.indexOf(expectedvalue) == -1) {
						test.fail(action + " - expected value not found in report [" + expectedvalue + "]");
					}
				}
			}
			if (test.getStatus() != Status.FAIL) {
				test.pass(action + " - validated");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static LinkedHashMap<String, String> parsemapURLParams(String urlparamsString) {
		LinkedHashMap<String, String> urlparammap = null;
		String[] urlparams = urlparamsString.split("&");
		for (String urlparampare : urlparams) {
			if (urlparammap == null)
				urlparammap = new LinkedHashMap<String, String>();
			String[] urlparam = urlparampare.split("=");
			if (urlparam.length > 1) {
				urlparammap.put(urlparam[0], urlparam[1]);
			}
		}
		return urlparammap;
	}
	
	public static int ordinalIndexOf(String str, String substr, int n) {
	    int pos = -1;
	    do {
	        pos = str.indexOf(substr, pos + 1);
	    } while (n-- > 0 && pos != -1);
	    return pos;
	}
	
	protected static void verifyElement(String action, ExtentTest test, String expectedVal,WebElement we) {
		//action = "SearchCreateClient - Search Results [FirstName]";
		String actualVal = "";
		
		if(expectedVal == null) expectedVal = "";
		
		if (expectedVal.equalsIgnoreCase("NA")) {
			test.pass(action + " - skipped");
		} else {
			if (we != null) {
				actualVal = we.getText();
				if (actualVal.equalsIgnoreCase(expectedVal)) {
					test.pass(action + " - actual value verified [" + actualVal + "]");
				} else {
					test.fail(action + " - actual value [" + actualVal + "] doesn't match expected [" + expectedVal
							+ "]");
				}
			} else {
				test.fail(action + " - not present");
			}
		}
	}
}
