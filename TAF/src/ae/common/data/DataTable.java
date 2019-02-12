package ae.common.data;

import java.util.HashMap;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;

//import jxl.Sheet;
//import jxl.Cell;
import jxl.write.Label;
import jxl.write.WritableCell;
import jxl.write.WritableSheet;
import jxl.write.WriteException;
import jxl.write.biff.RowsExceededException;
import utility.Properties;

public class DataTable {
	private String tableNm = "";
	private HashMap <Integer,String> columns = null;
	private HashMap <Integer,DataRow> rows = null;
	
	public DataTable(){}
	
	public DataTable(Sheet xlsSheet, Properties properties){
		load(xlsSheet, properties);
	}
	
	public void load(Sheet xlsSheet, Properties properties){
		columns = new HashMap <Integer,String>();
		rows = new HashMap <Integer,DataRow>();
		
		tableNm = xlsSheet.getSheetName();

		//load columns list
		//Cell[] columnCells = xlsSheet.getRow(0);
		Cell[] columnCells = new Cell[xlsSheet.getRow(0).getLastCellNum()];
		for (int i=0;i<columnCells.length;i++){
			//columns.put(new Integer(i), columnCells[i].getContents());
			columns.put(new Integer(i), xlsSheet.getRow(0).getCell(1).getStringCellValue());
		}
		
		//load rows list
		for(int i=1;i<xlsSheet.getLastRowNum();i++){
			
			Cell[] cells = new Cell [xlsSheet.getRow(i).getLastCellNum()];
			for (int j = 0;j<cells.length; j++ ){
				cells[j] = xlsSheet.getRow(i).getCell(j);
			}
			DataRow row = new DataRow(i,columns,cells, properties);
			
			rows.put(new Integer(i), row);
		}
	}
	
	public DataRow get(Integer rowInd) throws Exception{
		if (rows.size()<rowInd){
			throw new Exception("Row Index [" + rowInd + "] out of boundaries [" + rows.size() + "]");
		}
		return rows.get(rowInd);
	}
	
	public int size(){
		return rows.size();
	}
	
	public String getTableName(){
		return this.tableNm;
	}
	
	public void save(WritableSheet xlsSheet) throws Exception{
		
		WritableCell cell = null;
		
		for(DataRow row : this.rows.values()){
			for(Integer columnNb : this.columns.keySet()){
				cell = (WritableCell)new Label(columnNb, row.getRowInd(), row.get(columns.get(columnNb)));
				xlsSheet.addCell(cell);
			}			
		}
	}
}
