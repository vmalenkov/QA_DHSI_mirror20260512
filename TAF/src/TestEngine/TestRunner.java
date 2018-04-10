package TestEngine;

import java.nio.file.Paths;

import utility.Properties;
import utility.Util;

public class TestRunner {

	public static void main(String[] args) {
		TestEngine te = new TestEngine();
		Util.printLog(null,Paths.get("./.").toAbsolutePath().normalize().toString(),5);
		
		//if(args.length>0){
		//	Properties.utilityPath = args[0];
		//}
		
		try {
			te.setUp();
			//te.executeTestCases();
			te.tearDown();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
	}

}
