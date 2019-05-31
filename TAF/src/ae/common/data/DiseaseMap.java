package ae.common.data;

import java.util.HashMap;

public class DiseaseMap {

	private HashMap <String,HashMap<Integer,String>> diseaseMap = new  HashMap <String,HashMap<Integer,String>>();
	
	public void addMap(String key,HashMap<Integer,String> value){
		this.diseaseMap.put(key, value);
	}
	
	public void addMap(String ListName,Integer mapKey, String mapValue){
		if(!this.diseaseMap.containsKey(ListName)){
			this.diseaseMap.put(ListName, new HashMap<Integer,String>());
		}
		
		this.diseaseMap.get(ListName).put(mapKey, mapValue.toLowerCase());
	}
	
	public String mapDisease(String sourceListNm, String targetListNm,String sourceVal) throws Exception{
		
		if(!this.diseaseMap.containsKey(sourceListNm)){
			throw new Exception ("DiseaseMap Error: source list doesn't exist [" + sourceListNm + "]");
		}
		
		if(!this.diseaseMap.containsKey(targetListNm)){
			throw new Exception ("DiseaseMap Error: target list doesn't exist [" + targetListNm + "]");
		}
		
		for (Integer key : this.diseaseMap.get(sourceListNm).keySet()){
			if(this.diseaseMap.get(sourceListNm).get(key).equalsIgnoreCase(sourceVal.toLowerCase())){
				return this.diseaseMap.get(targetListNm).get(key).toLowerCase();				
			}
		}
		
		return null;
	}
}
