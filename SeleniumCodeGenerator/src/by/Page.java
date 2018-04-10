package by;

import java.util.ArrayList;
import java.util.List;

public class Page {
	public String pageName;
	public List<Field> fields = new ArrayList<Field>();
	
	public Page(String name){
		this.pageName = name;
	}
}
