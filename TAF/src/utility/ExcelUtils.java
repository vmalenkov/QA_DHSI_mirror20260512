package utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Set;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	private String excelPath = "";
	//private String sheetName = "";
	private FileInputStream ExcelFile = null;
	private XSSFSheet ExcelWSheet;
	private XSSFWorkbook ExcelWBook;
	private XSSFCell Cell;

	private static HashMap<String, Integer> columnsMap;

	// This method is to set the File path and to open the Excel file
	// Pass Excel Path and SheetName as Arguments to this method
	public int setExcelFile(String Path, String SheetName) throws Exception {
		int rowcount = -1;
		try{
			if (!excelPath.equalsIgnoreCase(Path)) {
				ExcelFile = new FileInputStream(Path);
				ExcelWBook = new XSSFWorkbook(ExcelFile);
				excelPath = Path;
			}
			rowcount = setExcelSheet(SheetName);
			return rowcount;
		}catch (Exception e){
			throw e;
		}finally {
			ExcelFile.close();
		}
	}

	public int setExcelSheet(String SheetName) throws Exception {
		if (ExcelWBook == null)
			throw new Exception("ExcelUtils.setExcelFile Error: Excel Book is not loaded");
		
		if(!SheetName.equalsIgnoreCase(this.getCurrentSheetName())) {
			ExcelWSheet = ExcelWBook.getSheet(SheetName);
			if (ExcelWSheet == null) {
				throw new Exception("Loaded Excel Book does not have sheet [" + SheetName + "]");
			}
			setColumnsMap();
		}
		return ExcelWSheet.getLastRowNum() + 1;
	}

	public String getCurrentSheetName() {
		if (ExcelWSheet == null)
			return null;

		return ExcelWSheet.getSheetName();
	}

	private void setColumnsMap() throws Exception {
		columnsMap = new HashMap<String, Integer>();

		int ColNum = 0;
		while (getCellData(0, ColNum).length() > 0) {
			columnsMap.put(getCellData(0, ColNum), ColNum);
			ColNum++;
		}
	}

	public Set<String> getColumnList() {
		return columnsMap.keySet();
	}

	public XSSFCell getCell(int RowNum, int ColNum) throws Exception {

		if (RowNum > ExcelWSheet.getLastRowNum()) {
			throw new Exception("Sheet/Row Count [" + ExcelWSheet.getSheetName() + "/"
					+ Integer.toString(ExcelWSheet.getLastRowNum()) + "] doesn't have row [" + Integer.toString(RowNum)
					+ "]");
		}
		Cell = ExcelWSheet.getRow(RowNum).getCell(ColNum);
		return Cell;
	}

	public String getCellData(int RowNum, int ColNum) throws Exception {

		if (RowNum > ExcelWSheet.getLastRowNum()) {
			throw new Exception("Sheet/Row Count [" + ExcelWSheet.getSheetName() + "/"
					+ Integer.toString(ExcelWSheet.getLastRowNum()) + "] doesn't have row [" + Integer.toString(RowNum)
					+ "]");
		}
		// Cell = ExcelWSheet.getRow(RowNum).getCell(ColNum);
		if (getCell(RowNum, ColNum) == null) {
			return "";
		}
		String CellData = Cell.getStringCellValue();
		return CellData;
	}

	public String getCellData(int RowNum, String ColName) throws Exception {
		if (!columnsMap.containsKey(ColName)) {
			throw new Exception("Test Data Column doesn't exists [" + ColName + "]");
		}

		return getCellData(RowNum, columnsMap.get(ColName));
	}

	public String setCellData(String Path,int RowNum, String ColName, String Data) throws Exception {
		//System.out.println(ExcelFile.);
		if (!columnsMap.containsKey(ColName)) {
			throw new Exception("Test Data Column doesn't exists [" + ColName + "]");
		}

		if (getCell(RowNum, columnsMap.get(ColName)) == null) {
		//	throw new Exception("Test Data Cell doesn't exists [" + RowNum + "/" + ColName + "]");
			Cell = ExcelWSheet.getRow(RowNum).createCell(columnsMap.get(ColName));
            
		}

		Cell.setCellValue(Data);
		FileOutputStream outFile =new FileOutputStream(new File(Path));
		ExcelWBook.write(outFile);
        outFile.close();
        
		return getCellData(RowNum, ColName);
	}

	// This method is to get the row count used of the excel sheet
	public int getRowCount(String SheetName) {
		ExcelWSheet = ExcelWBook.getSheet(SheetName);
		int number = ExcelWSheet.getLastRowNum() + 1;
		return number;
	}

}
