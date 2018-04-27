package csvReader;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFName;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

	private static XSSFSheet ExcelWSheet;
	private static Hashtable<String, XSSFSheet> sheets = new Hashtable<String, XSSFSheet>();
	private static List<String> sheetNames = new ArrayList<String>();
	private static XSSFWorkbook ExcelWBook;
	private static XSSFCell Cell;
	
	private static HashMap<String, Integer> columnsMap;

	public static void setExcelFile(String Path) throws Exception {
		if (sheetNames.size() > 0) return;
		
		FileInputStream ExcelFile = new FileInputStream(Path);
		ExcelWBook = new XSSFWorkbook(ExcelFile);

		for (int sheetInd = 0; sheetInd < ExcelWBook.getNumberOfSheets(); sheetInd++) {
			ExcelWSheet = ExcelWBook.getSheetAt(sheetInd);
			sheets.put(ExcelWSheet.getSheetName(), ExcelWSheet);
			sheetNames.add(ExcelWSheet.getSheetName());
		}
	}

	// This method is to set the File path and to open the Excel file
	// Pass Excel Path and SheetName as Arguments to this method
	public static void setExcelFile(String Path, String SheetName) throws Exception {
		FileInputStream ExcelFile = new FileInputStream(Path);
		ExcelWBook = new XSSFWorkbook(ExcelFile);
		ExcelWSheet = ExcelWBook.getSheet(SheetName);
	}

	// This method is to read the test data from the Excel cell
	// In this we are passing parameters/arguments as Row Num and Col Num
	public static String getCellData(int RowNum, int ColNum) throws Exception {
		String CellData = "";
		Cell = ExcelWSheet.getRow(RowNum).getCell(ColNum);
		if (Cell != null) {
			CellData = Cell.getStringCellValue();
		}
		return CellData;
	}
	
	public static String  setCellData(int RowNum, String ColName, String Data) throws Exception {
		//System.out.println(ExcelFile.);
		if (!columnsMap.containsKey(ColName)) {
			throw new Exception("Test Data Column doesn't exists [" + ColName + "]");
		}

		if (getCell(RowNum, columnsMap.get(ColName)) == null) {
		//	throw new Exception("Test Data Cell doesn't exists [" + RowNum + "/" + ColName + "]");
			Cell = ExcelWSheet.getRow(RowNum).createCell(columnsMap.get(ColName));
            
		}

		Cell.setCellValue(Data);        
		return getCellData(RowNum, ColName);
	}
	
	public static String setCellData(String Path,int RowNum, String ColName, String Data) throws Exception {
		//System.out.println(ExcelFile.);
		setCellData(RowNum, ColName, Data);
		
		saveExcel(Path);
        
		return getCellData(RowNum, ColName);
	}
	
	public static void saveExcel(String Path) throws Exception {
		//System.out.println(ExcelFile.);
		FileOutputStream outFile = null;
		try{
			outFile =new FileOutputStream(new File(Path));
			ExcelWBook.write(outFile);
		}catch (Exception e) {
			throw e;
		}finally {
			if (outFile != null) {
				outFile.close();  
			}
		}              
	}
	
	private static void setColumnsMap() throws Exception {
		columnsMap = new HashMap<String, Integer>();

		int ColNum = 0;
		while (getCellData(0, ColNum).length() > 0) {
			columnsMap.put(getCellData(0, ColNum), ColNum);
			ColNum++;
		}
	}

	// This method is to get the row count used of the excel sheet
	public static int getRowCount(String SheetName) {
		//ExcelWSheet = ExcelWBook.getSheet(SheetName);
		int number = ExcelWSheet.getLastRowNum() + 1;
		return number;
	}

	public static int getSheetsCount() {
		return sheetNames.size();
	}

	public static String setSheet(int pageInd) {
		ExcelWSheet = sheets.get(sheetNames.get(pageInd));
		return ExcelWSheet.getSheetName();
	}

	public static int setSheet(String sheetName) throws Exception {
		ExcelWSheet = sheets.get(sheetName);
		setColumnsMap();
		return getRowCount(sheetName);
	}
	
	public static boolean isSheetExists(String sheetName) throws Exception {
		return sheets.containsKey(sheetName);
	}
	
	public static String getCellData(int RowNum, String ColName) throws Exception {
		if (!columnsMap.containsKey(ColName)) {
			throw new Exception("Test Data Column doesn't exists [" + ColName + "]");
		}

		return getCellData(RowNum, columnsMap.get(ColName));
	}
	
	public static XSSFCell getCell(int RowNum, int ColNum) throws Exception {

		if (RowNum > ExcelWSheet.getLastRowNum()) {
			throw new Exception("Sheet/Row Count [" + ExcelWSheet.getSheetName() + "/"
					+ Integer.toString(ExcelWSheet.getLastRowNum()) + "] doesn't have row [" + Integer.toString(RowNum)
					+ "]");
		}
		Cell = ExcelWSheet.getRow(RowNum).getCell(ColNum);
		return Cell;
	}
}
