package utility;

import java.io.File;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Iterator;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import com.google.common.base.Preconditions;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ObjectRepository {
	
	private static String CurrentlocatorsFile = null;	
	private static HashMap<String,JsonArray> objectRep = new HashMap<String,JsonArray>();
	
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		ObjectRepository or = new ObjectRepository();
//		or.askForNewLocator("","","");
//	}
	
	public static JsonArray loadObjectRepository(String locatorsFile) throws Exception {
		if(!ObjectRepository.objectRep.keySet().contains(locatorsFile)) {
    		File file = new File(locatorsFile);
            Preconditions.checkArgument(file.exists(), "Unable to locate " + locatorsFile);
    		objectRep.put(locatorsFile, new JsonParser().parse(new FileReader(file)).getAsJsonArray());
    	}        	
    	    	
    	CurrentlocatorsFile = locatorsFile;    	
    	return objectRep.get(locatorsFile);
	}
	
	public static void saveObjectRepository() throws Exception {
		
		for(String locatorsFile : objectRep.keySet()) {
			JsonArray rep = objectRep.get(locatorsFile);
			String jstring = rep.toString();
			Util.writeFile(locatorsFile, jstring);
		}
    	  	
	}
	
	public static String askForNewLocator(String page, String element, String locator) {
		
		JFrame frame = new JFrame();
		frame.setVisible(true);
		frame.toFront();
		frame.setAlwaysOnTop(true);
		
		String val = JOptionPane.showInputDialog(frame, "Page [" + page + "]; Element [" + element +"]; Locator ["+ locator +"]"
												, "Cannot Find Element", javax.swing.JOptionPane.QUESTION_MESSAGE);
		frame.setVisible(false);
		frame.dispose();	
		
		return val;
	}
	
	public static void updateRepository(String pageName, String elementName) {
		
		//get locators array
		//JsonArray locatorsArray = objectRep.get(CurrentlocatorsFile);
		JsonObject foundObject = findObject(pageName, elementName); //findObject(locatorsArray, pageName, elementName) ;
		
		String locator = foundObject.get("locator").getAsString();
        Preconditions.checkArgument(isNotNullAndEmpty(locator), "Locator cannot be null (or) empty.");
		
		String newLocator = askForNewLocator(pageName,elementName,locator);
		System.out.println("Page ["+pageName+"] element [" + elementName + "] locator updated to " + newLocator);
		
		//update locators array
		if(isNotNullAndEmpty(newLocator)) {
			foundObject.addProperty("locator", newLocator);
		}
	}
	
	public static JsonObject findObject(String pageName, String elementName) {
		JsonArray locatorsArray = objectRep.get(CurrentlocatorsFile);
		JsonObject foundObject = findObject(locatorsArray, pageName, elementName) ;     
        
        return foundObject;
	}
	
	public static JsonObject findObject(JsonArray array, String pageName, String elementName) {
		Iterator<JsonElement> iteratorPage = array.iterator();
        JsonObject foundObject = null;
        while (iteratorPage.hasNext()) {
            JsonObject page = iteratorPage.next().getAsJsonObject();
            if (pageName.equalsIgnoreCase(page.get("pageName").getAsString())) {
            	
            	JsonArray elements = page.get("pageElements").getAsJsonArray();
            	Iterator<JsonElement> iteratorElements = elements.iterator();
            	while (iteratorElements.hasNext()) {
            		JsonObject element = iteratorElements.next().getAsJsonObject();
            	
	                if(elementName.equalsIgnoreCase(element.get("name").getAsString())) {
	                	foundObject = element;
	                	break;
	                }
                }
            }
        }
            
        Preconditions.checkState(foundObject != null, "No entry found for the page [" + pageName + "] in the "
            + "locators file [" + CurrentlocatorsFile + "]");            
        
        return foundObject;
	}
	
	private static boolean isNotNullAndEmpty(String arg) {
        return ((arg != null) && (! arg.trim().isEmpty()));
    }
	
	
	
}
