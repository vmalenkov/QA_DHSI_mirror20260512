package by;

public class Field {
	public String objectName;
	public String objectType;
	public String objectLabel;
	public String identifyBy;
	public String identifier;
	public String expectedValue;
	public boolean addToPageVerify = true;
	
	public Field(String objectName,String objectType,String identifyBy,String identifier,String expectedValue,String addToPageVerify){
		this.objectName = objectName.trim();
		this.objectType=objectType.trim();
		this.objectLabel = this.objectName + this.objectType;
		this.identifyBy=identifyBy;
		this.identifier=identifier;		
		this.expectedValue=expectedValue;
		
		if(addToPageVerify.equalsIgnoreCase("n")) {
			this.addToPageVerify = false;
		}
	}

}
