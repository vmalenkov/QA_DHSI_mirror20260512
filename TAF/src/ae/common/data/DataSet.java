package ae.common.data;

import java.util.HashMap;
import java.util.HashSet;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

//import jxl.Sheet;
//import jxl.Workbook;
import jxl.write.WritableWorkbook;
import utility.Properties;

public class DataSet {
	private HashSet <String> tableNames = null;
	private HashMap <String,DataTable> tables = null;
	
	public DataSet(){};
	
	public DataSet(Workbook xlsWorkbook, Properties properties ){
		load(xlsWorkbook, properties);
	}
	
	public void load(Workbook xlsWorkbook, Properties properties){
		//Sheet[] xlsSheets = xlsWorkbook.getSheets();	
		Sheet[] xlsSheets = new Sheet[xlsWorkbook.getNumberOfSheets()];
		for (int i=0; i<xlsWorkbook.getNumberOfSheets(); i++){
			xlsSheets[i] = xlsWorkbook.getSheetAt(i);
		}
		load(xlsSheets, properties);
	}
	
	public void load(Sheet [] xlsSheets, Properties properties){
		tableNames = new HashSet <String>();
		tables = new HashMap <String,DataTable>();
		for(int i=0; i<xlsSheets.length; i++){
			//tableNames.add(xlsSheets[i].getName());
			tableNames.add(xlsSheets[i].getSheetName());
			
			DataTable table = new DataTable(xlsSheets[i], properties);
			tables.put(xlsSheets[i].getSheetName(), table);			
		}
	}
	
	
	public DataTable get(String tableName) throws Exception{
		if (!tableNames.contains(tableName)){
			throw new Exception("Table [" + tableName + "] doesn't exist");
		}
		return tables.get(tableName);
	}
	
	public int size(){
		return tables.size();
	}
	
	public void save(WritableWorkbook xlsWorkbook) throws Exception{
		for(String tableNm : this.tableNames){
			this.tables.get(tableNm).save(xlsWorkbook.getSheet(tableNm));
		}
	}
	
	public HashSet <String> getTableNames(){
		return this.tableNames;
	}
}
