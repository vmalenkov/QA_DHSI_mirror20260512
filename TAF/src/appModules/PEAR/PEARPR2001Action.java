package appModules.PEAR;

import java.io.PrintWriter;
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

public class PEARPR2001Action extends PEARPRBaseAction {

	public static void ValidatePR2001Page(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.PEAR.PR2001Page PR2001Page = (pageObjects.PEAR.PR2001Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2001Page.PAGE, driver);

			action = "PR2001Page [TitleLabel]";
			if (PR2001Page.verifyPresent_TitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "PR2001Page [SchoolBoardList]";
			if (PR2001Page.verifyPresent_SchoolBoardList(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "PR2001Page [SchoolBoardSelectAllLink]";
			if (PR2001Page.verifyPresent_SchoolBoardSelectAllLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "PR2001Page [GenderList]";
			if (PR2001Page.verifyPresent_GenderList(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "PR2001Page [GenderSelectAllLink]";
			if (PR2001Page.verifyPresent_GenderSelectAllLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "PR2001Page [DateofBirthFromTextBox]";
			if (PR2001Page.verifyPresent_DateofBirthFromTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "PR2001Page [DateofBirthToTextBox]";
			if (PR2001Page.verifyPresent_DateofBirthToTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "PR2001Page [DiseaseList]";
			if (PR2001Page.verifyPresent_DiseaseList(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "PR2001Page [DiseaseSelectAllLink]";
			if (PR2001Page.verifyPresent_DiseaseSelectAllLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "PR2001Page [ForecastStatusList]";
			if (PR2001Page.verifyPresent_ForecastStatusList(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "PR2001Page [ForecastStatusSelectAllLink]";
			if (PR2001Page.verifyPresent_ForecastStatusSelectAllLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "PR2001Page [GroupByList]";
			if (PR2001Page.verifyPresent_GroupByList(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "PR2001Page [FinishButton]";
			if (PR2001Page.verifyPresent_FinishButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (test.getStatus() != Status.PASS) {
				BaseAction.takeScreenShot(action, test, driver, reportFolder);
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectSchoolBoard(WebDriver driver, Properties properties, ExtentTest test, String inputdata)
			throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2001Page PR2001Page = (pageObjects.PEAR.PR2001Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2001Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);

			action = "PR2001 [SchoolBoard List]";
			WebElement SchoolBoardList = PR2001Page.verifyPresent_SchoolBoardList(driver, properties);
			if (SchoolBoardList != null) {
				if (inputdata.equalsIgnoreCase("NA")) {
					selectbyind_List(SchoolBoardList, DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				} else if (inputdata.equalsIgnoreCase("!ALL!")) {
					PEARPR2001Action.SelectAllSchoolBoards(driver, properties, test);
					test.pass(action + " - selected [" + inputdata + "]");

				} else {
					select_List(SchoolBoardList, inputdata, properties);
					test.pass(action + " - selected [" + inputdata + "]");
				}

			} else {
				test.fail(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}

	public static void SelectAllSchoolBoards(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2001Page PR2001Page = (pageObjects.PEAR.PR2001Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2001Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);

			action = "PR2001 [SchoolBoard SelectAll Link]";

			if (PR2001Page.verifyPresent_SchoolBoardSelectAllLink(driver, properties) != null) {
				PR2001Page.click_SchoolBoardSelectAllLink(properties);
				test.pass(action + " - clicked");
			} else {
				test.fail(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}
	
	public static void SelectGender(WebDriver driver, Properties properties, ExtentTest test, String inputdata)
			throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2001Page PR2001Page = (pageObjects.PEAR.PR2001Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2001Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);

			action = "PR2001 [Gender List]";
			WebElement list = PR2001Page.verifyPresent_GenderList(driver, properties);
			if (list != null) {
				if (inputdata.equalsIgnoreCase("NA")) {
					selectbyind_List(list, DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				} else if (inputdata.equalsIgnoreCase("!ALL!")) {
					PEARPR2001Action.SelectAllGenders(driver, properties, test);
					test.pass(action + " - selected [" + inputdata + "]");

				} else {
					select_List(list, inputdata, properties);
					test.pass(action + " - selected [" + inputdata + "]");					
				}

				// test.pass(action + " - selected [" + (inputdata.equalsIgnoreCase("NA")?"" +
				// DefaultListElementIndex + "":inputdata) + "]");
			} else {
				test.fail(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}
	
	public static void SelectAllGenders(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2001Page PR2001Page = (pageObjects.PEAR.PR2001Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2001Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);

			action = "PR2001 [Gender SelectAll Link]";

			if (PR2001Page.verifyPresent_GenderSelectAllLink(driver, properties) != null) {
				PR2001Page.click_GenderSelectAllLink(properties);
				test.pass(action + " - clicked");
			} else {
				test.fail(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}

	public static void FillDateofBirthFrom(WebDriver driver, Properties properties, ExtentTest test,
			String expectedValue) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2001Page PR2001Page = (pageObjects.PEAR.PR2001Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2001Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);

			action = "PR2001 [DateofBirthFrom TextBox]";
			if (PR2001Page.verifyPresent_DateofBirthFromTextBox(driver, properties) != null) {
				if (!expectedValue.equalsIgnoreCase("NA")) {
					PR2001Page.fill_DateofBirthFromTextBox(expectedValue, properties.waitShort);
					
					String actual = PR2001Page.getElement_DateofBirthFromHidenTextBox(driver, properties).getAttribute("value");
					if (actual.contains(expectedValue)) {
						test.pass(action + " - filled [" + expectedValue + "]");
					} else {
						test.fail(action + " - not filled [" + expectedValue + "]");
					}
				}
			} else {
				test.fail(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}
	
	public static void FillDateofBirthTo(WebDriver driver, Properties properties, ExtentTest test,
			String expectedValue) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2001Page PR2001Page = (pageObjects.PEAR.PR2001Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2001Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);

			action = "PR2001 [DateofBirthTo TextBox]";
			if (PR2001Page.verifyPresent_DateofBirthToTextBox(driver, properties) != null) {
				if (!expectedValue.equalsIgnoreCase("NA")) {
					PR2001Page.fill_DateofBirthToTextBox(expectedValue, properties.waitShort);

					String actual = PR2001Page.getElement_DateofBirthToHidenTextBox(driver, properties).getAttribute("value");
					if (actual.contains(expectedValue)) {
						test.pass(action + " - filled [" + expectedValue + "]");
					} else {
						test.fail(action + " - not filled [" + expectedValue + "]");
					}
				}
			} else {
				test.fail(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}
	
	public static void SelectDisease (WebDriver driver, Properties properties, ExtentTest test, String inputdata)
			throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2001Page PR2001Page = (pageObjects.PEAR.PR2001Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2001Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);

			action = "PR2001 [Disease List]";
			WebElement list = PR2001Page.verifyPresent_DiseaseList(driver, properties);
			if (list != null) {
				if (inputdata.equalsIgnoreCase("NA")) {
					selectbyind_List(list, DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				} else if (inputdata.equalsIgnoreCase("!ALL!")) {
					PEARPR2001Action.SelectAllDiseases(driver, properties, test);
					test.pass(action + " - selected [" + inputdata + "]");

				} else {
					select_List(list, inputdata, properties);
					test.pass(action + " - selected [" + inputdata + "]");					
				}

				// test.pass(action + " - selected [" + (inputdata.equalsIgnoreCase("NA")?"" +
				// DefaultListElementIndex + "":inputdata) + "]");
			} else {
				test.fail(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}
	
	public static void SelectAllDiseases(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2001Page PR2001Page = (pageObjects.PEAR.PR2001Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2001Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);

			action = "PR2001 [Disease SelectAll Link]";

			if (PR2001Page.verifyPresent_DiseaseSelectAllLink(driver, properties) != null) {
				PR2001Page.click_DiseaseSelectAllLink(properties);
				test.pass(action + " - clicked");
			} else {
				test.fail(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}
	
	public static void SelectForecastStatus (WebDriver driver, Properties properties, ExtentTest test, String inputdata)
			throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2001Page PR2001Page = (pageObjects.PEAR.PR2001Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2001Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);

			action = "PR2001 [ForecastStatus List]";
			WebElement list = PR2001Page.verifyPresent_ForecastStatusList(driver, properties);
			if (list != null) {
				if (inputdata.equalsIgnoreCase("NA")) {
					selectbyind_List(list, DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				} else if (inputdata.equalsIgnoreCase("!ALL!")) {
					PEARPR2001Action.SelectAllForecastStatuses(driver, properties, test);
					test.pass(action + " - selected [" + inputdata + "]");

				} else {
					select_List(list, inputdata, properties);
					test.pass(action + " - selected [" + inputdata + "]");					
				}

				// test.pass(action + " - selected [" + (inputdata.equalsIgnoreCase("NA")?"" +
				// DefaultListElementIndex + "":inputdata) + "]");
			} else {
				test.fail(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}
	
	public static void SelectAllForecastStatuses(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2001Page PR2001Page = (pageObjects.PEAR.PR2001Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2001Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);

			action = "PR2001 [ForecastStatus SelectAll Link]";

			if (PR2001Page.verifyPresent_ForecastStatusSelectAllLink(driver, properties) != null) {
				PR2001Page.click_ForecastStatusSelectAllLink(properties);
				test.pass(action + " - clicked");
			} else {
				test.fail(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}

	public static void SelectGroupBy (WebDriver driver, Properties properties, ExtentTest test, String inputdata)
			throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2001Page PR2001Page = (pageObjects.PEAR.PR2001Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2001Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);

			action = "PR2001 [GroupBy List]";
			WebElement list = PR2001Page.verifyPresent_GroupByList(driver, properties);
			if (list != null) {
				if (!inputdata.equalsIgnoreCase("NA")) {
					//select_List(list, inputdata, properties);	
					WebElement groupByCheckBox = list.findElement(By.xpath("div[label[text()='"+inputdata+"']]//input"));
					if(groupByCheckBox != null) {
						groupByCheckBox.click();
					}					
					try {
						Thread.sleep(properties.waitShort);
					} catch (Exception e) {
					}
					test.pass(action + " - selected [" + inputdata + "]");
				}

				// test.pass(action + " - selected [" + (inputdata.equalsIgnoreCase("NA")?"" +
				// DefaultListElementIndex + "":inputdata) + "]");
			} else {
				test.fail(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}	

	public static void RunReport(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2001Page PR2001Page = (pageObjects.PEAR.PR2001Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2001Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);

			action = "PR2001 [Finish Button]";

			if (PR2001Page.verifyPresent_FinishButton(driver, properties) != null) {
				PR2001Page.click_FinishButton(properties);
				test.pass(action + " - clicked");
				
//				PR2001Page.verifyPresent_modalWaitPageWebElement(driver, properties);
//				int cnt = 0;
//				while(PR2001Page.verifyPresent_modalWaitPageWebElement(driver, properties)!=null || ++cnt<=properties.numberOfRetries) {
//					Thread.sleep(properties.waitShort);
//					System.out.println("wait....");
//				}
			} else {
				test.fail(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}

	public static void ValidatePR2001ReportOutputPage(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {

			pageObjects.PEAR.PR2001Page PR2001Page = (pageObjects.PEAR.PR2001Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2001Page.PAGE, driver);

			action = "PR2001Page [LegalFooter Label]";
			if (PR2001Page.verifyPresent_Report_LegalFooterLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (test.getStatus() != Status.PASS) {
				BaseAction.takeScreenShot(action, test, driver, reportFolder);
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigatePR2003BySchool(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2001Page PR2001Page = (pageObjects.PEAR.PR2001Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2001Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);

			action = "PR2001 [PR2003 Link]";

			if (PR2001Page.verifyPresent_Report_PR2003BySchoolLink(driver, properties) != null) {
				PR2001Page.click_Report_PR2003BySchoolLink(properties);
				test.pass(action + " - clicked");
			} else {
				test.warning(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}
	
	public static void NavigatePR2003ByBirthYear(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2001Page PR2001Page = (pageObjects.PEAR.PR2001Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2001Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);

			action = "PR2001 [PR2003 Link]";

			if (PR2001Page.verifyPresent_Report_PR2003ByBirthYearLink(driver, properties) != null) {
				PR2001Page.click_Report_PR2003ByBirthYearLink(properties);
				test.pass(action + " - clicked");
			} else {
				test.warning(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}
	
	public static void NavigateReport_PR2004_PR2002(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2001Page PR2001Page = (pageObjects.PEAR.PR2001Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2001Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);

			action = "PR2001 [PR2004 Link]";

			if (PR2001Page.verifyPresent_Report_PR2004_PR2002Link(driver, properties) != null) {
				PR2001Page.click_Report_PR2004_PR2002Link(properties);
				test.pass(action + " - clicked");
			} else {
				test.warning(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}
}
