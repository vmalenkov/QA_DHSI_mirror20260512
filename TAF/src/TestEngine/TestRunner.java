package TestEngine;

import utility.Properties;
import utility.Util;

import java.util.ArrayList;

import org.apache.poi.ss.usermodel.Sheet;

public class TestRunner {

	public static void main(String[] args) {
		
		TestRunner tr = new TestRunner();
		tr.run();
		System.out.println(Util.getTimeStamp() + " : TestRunner.run - COMPLETED");
		
	}

	public void run() {
		ArrayList<Thread> tEngines = new ArrayList<Thread>();

		try {
			Sheet sheet = Util.getXLCSheets(Properties.utilityPath, null)[0];
			int configCol = 1;

			while (sheet.getRow(1).getCell(configCol) != null && !sheet.getRow(1).getCell(configCol).getStringCellValue().isEmpty()) {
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
				Thread.sleep(30000);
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
