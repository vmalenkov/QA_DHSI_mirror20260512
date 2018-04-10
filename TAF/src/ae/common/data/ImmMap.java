package ae.common.data;

import java.util.HashMap;

public class ImmMap {
	
	private HashMap <String,HashMap<Integer,String>> immMap = new  HashMap <String,HashMap<Integer,String>>();
	
	public void addMap(String key,HashMap<Integer,String> value){
		this.immMap.put(key, value);
	}
	
	public void addMap(String ListName,Integer mapKey, String mapValue){
		if(!this.immMap.containsKey(ListName)){
			this.immMap.put(ListName, new HashMap<Integer,String>());
		}
		
		this.immMap.get(ListName).put(mapKey, mapValue.toLowerCase());
	}
	
	public String mapImmunization(String sourceListNm, String targetListNm,String sourceVal) throws Exception{
		
		if(!this.immMap.containsKey(sourceListNm)){
			throw new Exception ("ImmMap Error: source list doesn't exist [" + sourceListNm + "]");
		}
		
		if(!this.immMap.containsKey(targetListNm)){
			throw new Exception ("ImmMap Error: target list doesn't exist [" + targetListNm + "]");
		}
		
		for (Integer key : this.immMap.get(sourceListNm).keySet()){
			if(this.immMap.get(sourceListNm).get(key).equalsIgnoreCase(sourceVal.toLowerCase())){
				return this.immMap.get(targetListNm).get(key).toLowerCase();				
			}
		}
		
		return null;
	}

}
