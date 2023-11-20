package appModules.IPHIS;

public class IPHISParametersContainer {
	
	//1.[Client Info]
	private String stClientID,stHN,stHU,stLN,stFN,stDoB,stGender,stTBnum;
	//1.1.[Client Info]->[Immigration and Other]  
	private String stImmFileNum;
	//1.2.[Client Info]->[First Nations]
	private String stDIANDnum;

	//2.[Outbreak]
	private String stOutbreakNum,stOutbreakName,stOutbreakType,stOutbreakStatus,stOutbreakHU,stOutbreakClassification,stOutbreakDisease;
	//2.[Outbreak]->[Case]
	private String stOutbreakCaseID,stOutbreakCaseName,stOutbreakCaseStatus,stOutbreakCaseDisposition,stOutbreakCaseHU,stOutbreakCaseClassification,stOutbreakCaseDisease;

	
	public IPHISParametersContainer() 
		{//1.[Client Info]
	    	this.stClientID = "";
			this.stHN = "";
			this.stHU = "";
			this.stLN = "";
			this.stFN  = "";
			this.stDoB = "";
			this.stGender = "";
			this.stTBnum= "";
		    //1.1.[Client Info]->[Immigration and Other]  
			this.stImmFileNum= "";
		    //1.2.[Client Info]->[First Nations]
			this.stDIANDnum= "";
		//2.[Outbreak]
			this.stOutbreakNum= "";
			this.stOutbreakName= "";
			this.stOutbreakType= "";
			this.stOutbreakStatus= "";
			this.stOutbreakHU= "";
			this.stOutbreakClassification= "";
			this.stOutbreakDisease= "";
			//2.[Outbreak]->[Case]
			this.stOutbreakCaseID= "";
			this.stOutbreakCaseName= "";
			this.stOutbreakCaseStatus= "";
			this.stOutbreakCaseDisposition= "";
			this.stOutbreakCaseHU= "";
			this.stOutbreakCaseClassification= "";
			this.stOutbreakCaseDisease= "";
			
	}

	//1.[Client Info]
	public void   setClientID(String stInput) {this.stClientID = stInput;} 
	public String getClientID()        {return this.stClientID;} 
	public void   setHN(String stInput) {this.stHN = stInput;} 
	public String getHN()        {return this.stHN;} 
	public void   setHU(String stInput) {this.stHU = stInput;} 
	public String getHU()        {return this.stHU;} 
	public void   setLN(String stInput) {this.stLN = stInput;} 
	public String getLN()        {return this.stLN;} 
	public void   setFN(String stInput) {this.stFN = stInput;} 
	public String getFN()        {return this.stFN;} 
	public void   setDoB(String stInput) {this.stDoB = stInput;} 
	public String getDoB()        {return this.stDoB;} 
	public void   setGender(String stInput) {this.stGender = stInput;} 
	public String getGender()        {return this.stGender;} 
	public void   setTBnum(String stInput) {this.stTBnum = stInput;} 
	public String getTBnum()        {return this.stTBnum;} 
	

	//1.1.[Client Info]->[Immigration and Other]  
	public void   setImmFileNum(String stInput) {this.stImmFileNum = stInput;} 
	public String getImmFileNum()        {return this.stImmFileNum;} 
	//1.2.[Client Info]->[First Nations]
	public void   setDIANDnum(String stInput) {this.stDIANDnum = stInput;} 
	public String getDIANDnum()        {return this.stDIANDnum;} 


	//2.[Outbreak]
	public void   setOutbreakNum(String stInput) {this.stOutbreakNum = stInput;} 
	public String getOutbreakNum()        {return this.stOutbreakNum;} 
	public void   setOutbreakName(String stInput) {this.stOutbreakName = stInput;} 
	public String getOutbreakName()        {return this.stOutbreakName;} 
	public void   setOutbreakType(String stInput) {this.stOutbreakType = stInput;} 
	public String getOutbreakType()        {return this.stOutbreakType;} 
	public void   setOutbreakStatus(String stInput) {this.stOutbreakStatus = stInput;} 
	public String getOutbreakStatus()        {return this.stOutbreakStatus;} 
	public void   setOutbreakHU(String stInput) {this.stOutbreakHU = stInput;} 
	public String getOutbreakHU()        {return this.stOutbreakHU;} 
	public void   setOutbreakClassification(String stInput) {this.stOutbreakClassification = stInput;} 
	public String getOutbreakClassification()        {return this.stOutbreakClassification;} 
	public void   setOutbreakDisease(String stInput) {this.stOutbreakDisease = stInput;} 
	public String getOutbreakDisease()        {return this.stOutbreakDisease;} 

	//2.[Outbreak]->[Case]
	public void   setOutbreakCaseID(String stInput) {this.stOutbreakCaseID = stInput;} 
	public String getOutbreakCaseID()        {return this.stOutbreakCaseID;} 
	public void   setOutbreakCaseName(String stInput) {this.stOutbreakCaseName = stInput;} 
	public String getOutbreakCaseName()        {return this.stOutbreakCaseName;} 
	public void   setOutbreakCaseStatus(String stInput) {this.stOutbreakCaseStatus = stInput;} 
	public String getOutbreakCaseStatus()        {return this.stOutbreakCaseStatus;} 
	public void   setOutbreakCaseDisposition(String stInput) {this.stOutbreakCaseDisposition = stInput;} 
	public String getOutbreakCaseDisposition()        {return this.stOutbreakCaseDisposition;} 
	public void   setOutbreakCaseHU(String stInput) {this.stOutbreakCaseHU = stInput;} 
	public String getOutbreakCaseHU()        {return this.stOutbreakCaseHU;} 
	public void   setOutbreakCaseClassification(String stInput) {this.stOutbreakCaseClassification = stInput;} 
	public String getOutbreakCaseClassification()        {return this.stOutbreakCaseClassification;} 
	public void   setOutbreakCaseDisease(String stInput) {this.stOutbreakCaseDisease = stInput;} 
	public String getOutbreakCaseDisease()        {return this.stOutbreakCaseDisease;} 
}
