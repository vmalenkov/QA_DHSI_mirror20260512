package TestEngine;

import utility.Properties;
import utility.Util;

import java.util.ArrayList;

import org.apache.poi.ss.usermodel.Sheet;

public class TestRunner {

	public static void main(String[] args) {

/*		Properties p1 = new Properties();

		try {
			Sheet sheet1 = Util.getXLCSheets("././Common/XLS/AutomationEngineConfigurations.xls", null)[0];

			String ExecPath1 = sheet1.getRow(1).getCell(1).getStringCellValue();// .getCell(1,
																				// 1).getContents();
			p1.testSuiteNM = sheet1.getRow(2).getCell(1).getStringCellValue();// getCell(1,
																				// 2).getContents();
			p1.testSuite = ExecPath1 + "TestSuites/" + p1.testSuiteNM;
			p1.testScript = ExecPath1 + "TestCases/";
			p1.objectRepository = ExecPath1 + sheet1.getRow(3).getCell(1).getStringCellValue();// .getCell(1,
																								// 3).getContents();
			p1.reportsPath = sheet1.getRow(4).getCell(1).getStringCellValue();
			p1.paramsDelimiter = sheet1.getRow(5).getCell(1).getStringCellValue();// getCell(1,
																					// 5).getContents();
			p1.datasetsDelimiter = sheet1.getRow(6).getCell(1).getStringCellValue();// getCell(1,
																					// 6).getContents();
			p1.browserType = sheet1.getRow(7).getCell(1).getStringCellValue();// getCell(1,
																				// 7).getContents();
			p1.reportingLevel = (int) sheet1.getRow(8).getCell(1).getNumericCellValue();// getCell(1,
																						// 8).getContents());
			p1.pageEngineRepositoryPath = sheet1.getRow(9).getCell(1).getStringCellValue();// getCell(1,
																							// 9).getContents();
			p1.dateFormatShort = sheet1.getRow(10).getCell(1).getStringCellValue();// getCell(1,
																					// 10).getContents();
			p1.dateFormat = sheet1.getRow(11).getCell(1).getStringCellValue();// getCell(1,
																				// 11).getContents();
			p1.timeFormat = sheet1.getRow(11).getCell(1).getStringCellValue();// getCell(1,
																				// 11).getContents();
			p1.brBinaryPath = sheet1.getRow(13).getCell(1).getStringCellValue();// getCell(1,
																				// 13).getContents();
			p1.numberOfRetries = (int) sheet1.getRow(14).getCell(1).getNumericCellValue();// getCell(1,
																							// 14).getContents());
			p1.waitShort = (int) sheet1.getRow(15).getCell(1).getNumericCellValue();
			p1.waitLong = (int) sheet1.getRow(16).getCell(1).getNumericCellValue();
			p1.waitImplicit = (int) sheet1.getRow(17).getCell(1).getNumericCellValue();
			p1.defaultProvince = sheet1.getRow(18).getCell(1).getStringCellValue();
			p1.environment = sheet1.getRow(19).getCell(1).getStringCellValue();
			p1.doClearLogs = ((int) sheet1.getRow(20).getCell(1).getNumericCellValue() == 1);
			p1.fireBugPath = sheet1.getRow(21).getCell(1).getStringCellValue();
			p1.fireBugVersion = sheet1.getRow(22).getCell(1).getStringCellValue();
			p1.firePathPath = sheet1.getRow(23).getCell(1).getStringCellValue();
			Thread IMM = new Thread() {
				public void run() {
					try {
						TestEngine imm = new TestEngine(p1);
						imm.setUp();
						imm.executeTestCases();
						imm.tearDown();
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			};

			Properties p2 = new Properties();

			Sheet sheet = Util.getXLCSheets("././Common/XLS/AutomationEngineConfigurations.xls", null)[0];

			String ExecPath = sheet.getRow(1).getCell(2).getStringCellValue();// .getCell(1,
																				// 1).getContents();
			p2.testSuiteNM = sheet.getRow(2).getCell(2).getStringCellValue();// getCell(1,
																				// 2).getContents();
			p2.testSuite = ExecPath + "TestSuites/" + p2.testSuiteNM;
			p2.testScript = ExecPath + "TestCases/";
			p2.objectRepository = ExecPath + sheet.getRow(3).getCell(2).getStringCellValue();// .getCell(1,
																								// 3).getContents();
			p2.reportsPath = sheet.getRow(4).getCell(2).getStringCellValue();
			p2.paramsDelimiter = sheet.getRow(5).getCell(2).getStringCellValue();// getCell(1,
																					// 5).getContents();
			p2.datasetsDelimiter = sheet.getRow(6).getCell(2).getStringCellValue();// getCell(1,
																					// 6).getContents();
			p2.browserType = sheet.getRow(7).getCell(2).getStringCellValue();// getCell(1,
																				// 7).getContents();
			p2.reportingLevel = (int) sheet.getRow(8).getCell(2).getNumericCellValue();// getCell(1,
																						// 8).getContents());
			p2.pageEngineRepositoryPath = sheet.getRow(9).getCell(2).getStringCellValue();// getCell(1,
																							// 9).getContents();
			p2.dateFormatShort = sheet.getRow(10).getCell(2).getStringCellValue();// getCell(1,
																					// 10).getContents();
			p2.dateFormat = sheet.getRow(11).getCell(2).getStringCellValue();// getCell(1,
																				// 11).getContents();
			p2.timeFormat = sheet.getRow(11).getCell(2).getStringCellValue();// getCell(1,
																				// 11).getContents();
			p2.brBinaryPath = sheet.getRow(13).getCell(2).getStringCellValue();// getCell(1,
																				// 13).getContents();
			p2.numberOfRetries = (int) sheet.getRow(14).getCell(2).getNumericCellValue();// getCell(1,
																							// 14).getContents());
			p2.waitShort = (int) sheet.getRow(15).getCell(2).getNumericCellValue();
			p2.waitLong = (int) sheet.getRow(16).getCell(2).getNumericCellValue();
			p2.waitImplicit = (int) sheet.getRow(17).getCell(2).getNumericCellValue();
			p2.defaultProvince = sheet.getRow(18).getCell(2).getStringCellValue();
			p2.environment = sheet.getRow(19).getCell(2).getStringCellValue();
			p2.doClearLogs = ((int) sheet.getRow(20).getCell(2).getNumericCellValue() == 1);
			p2.fireBugPath = sheet.getRow(21).getCell(2).getStringCellValue();
			p2.fireBugVersion = sheet.getRow(22).getCell(2).getStringCellValue();
			p2.firePathPath = sheet.getRow(23).getCell(2).getStringCellValue();
			Thread INV = new Thread() {
				public void run() {
					try {
						TestEngine inv = new TestEngine(p2);
						inv.setUp();
						inv.executeTestCases();
						inv.tearDown();
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			};
			IMM.start();
			INV.start();

			// Wait for them both to finish
			IMM.join();
			INV.join();
		} catch (Exception e) {
			e.printStackTrace();
		}
*/
		TestRunner tr = new TestRunner();
		tr.run();
		System.out.println(Util.getTimeStamp() + " : TestRunner.run - COMPLETED");
		
	}

	public void run() {
		ArrayList<Thread> tEngines = new ArrayList<Thread>();

		try {
			Sheet sheet = Util.getXLCSheets(Properties.utilityPath, null)[0];
			int configCol = 1;

			while (sheet.getRow(1).getCell(configCol) != null) {
				Properties p = new Properties(sheet, configCol);
				Thread thr = new Thread() {
					public void run() {
						try {
							TestEngine te = new TestEngine(p);
							te.setUp();
							te.executeTestCases();
							te.tearDown();
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
				};

				tEngines.add(thr);
				configCol++;
			}

			for (Thread thr : tEngines) {
				thr.start();
			}
			
			// Wait for all threads to finish
			for (Thread thr : tEngines) {				
				thr.join();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
