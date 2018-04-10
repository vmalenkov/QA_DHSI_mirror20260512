package ae.common.data;

import java.util.HashMap;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;

//import jxl.Cell;
import utility.Util;

public class DataRow {
	private Integer rowInd = -1;
	private HashMap <String,String> cells = new HashMap <String,String>();
	
	public DataRow(){}
		
	public DataRow(Integer rowInd, HashMap <Integer,String> columns, Cell[] cells){
		load(rowInd, columns, cells);
	}
	
	public void load(Integer rowInd, HashMap <Integer,String> columns, Cell[] cells){
		this.rowInd = rowInd;
		
		for(Integer columnInd : columns.keySet()){			
			if(columnInd<cells.length){			
				put(columns.get(columnInd),cells[columnInd].getStringCellValue());
			}else{
				put(columns.get(columnInd),"");
			}
		}
	}
	
	public void put(String column, String val){
		cells.put(column, Util.processDataKeyword(val));		
	}
	
	public Set<String> getColumns(){
		return cells.keySet();
	}
	
	public String get(String column){
		return cells.get(column);
	}
	
	public int size(){
		return cells.size();
	}
	
	public int getRowInd(){
		return this.rowInd;
	}	
}
