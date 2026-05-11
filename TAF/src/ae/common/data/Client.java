package ae.common.data;

import java.util.ArrayList;
import java.util.HashMap;

public class Client {
	public static String ClientID;
	public static String FirstName;
	public static String LastName;
	public static String MiddleName = "NA";
	public static String DOB_YYYYMMDD;
	public static String DOB_YYYYMMDD_FORMAT;
	public static String Sex_MFO;
	public static String OIID = "NA";
	public static String Email = "NA";
	public static String Phone = "";
	public static HashMap <String,Address> Addresses = null; 
	public static String ReceivedLetter;
	public static String PostalCode;
	public static String IsOntario;
	public static String Format;
	public static String HCN;
	public static String HCNCode;
	public static ArrayList <Immunization> Immunizations = null;
	public static ArrayList <String> OverdueList = null;
	public static String SCN;
	public static String PIN;
	public static String ICONReferenceNumber = "Client static member test - NWHU-37ZAFM265";
	
	public static void reset(){
		Client.ClientID = null;
		Client.FirstName = null;
		Client.LastName = null;
		Client.MiddleName = null;
		Client.DOB_YYYYMMDD = null;
		Client.DOB_YYYYMMDD_FORMAT = null;
		Client.Sex_MFO = null;
		Client.OIID = null;
		Client.Email = null;
		Client.Phone = null;
		Client.HCN = null;
		Client.PostalCode = null;
		Client.SCN = null;
		Client.PIN = null;
		Client.HCNCode = null;
		Client.Addresses = new HashMap<String,Address> ();
		Client.ReceivedLetter = null;
		Client.IsOntario = null;
		Client.Format = null;
		Client.Immunizations = new ArrayList<Immunization> ();
		Client.OverdueList = new ArrayList<String>();
		Client.ICONReferenceNumber = null; //"NWHU-37ZAFM265"; //"NWHU-3RQBQYYQC";
	}
	
	public static void resetToDefault(){
		//MiddleName = "NA";
		OIID = "NA";
		Email = "NA";
		ICONReferenceNumber = "Client static member test - NWHU-37ZAFM265";
	}
}
