package utility;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import com.google.common.base.Preconditions;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ObjectRepository {
	
	public static String CurrentlocatorsFile = null;	
	private static HashMap<String,JsonArray> objectRep = new HashMap<String,JsonArray>();
	
	public static JsonArray loadObjectRepository(String locatorsFile) throws Exception {
		if(!objectRep.keySet().contains(locatorsFile)) {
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
		String val = null;
		JFrame frame = new JFrame();
		frame.setVisible(true);
		frame.toFront();
		frame.setAlwaysOnTop(true);
		
		//String val = JOptionPane.showInputDialog(frame, "Page [" + page + "]; Element [" + element +"]; Locator ["+ locator +"]"
		//										, "Cannot Find Element", javax.swing.JOptionPane.QUESTION_MESSAGE);
		
		
		String[] options = {"OK"};
		JPanel panel = new JPanel(new GridBagLayout()); //new JPanel();
		GridBagConstraints c = new GridBagConstraints();
		
		//GridLayout experimentLayout = new GridLayout(2,2);
		//panel.setLayout(experimentLayout);
		
		//panel.add(new JLabel("Old Locator: "));
		JLabel lblOld = new JLabel("Old Locator: ");
		c.fill = GridBagConstraints.HORIZONTAL;
		c.gridx = 0;
		c.gridy = 0;
		panel.add(lblOld, c);
		
		//panel.add(new JTextField(locator));
		JTextField txtOld = new JTextField(locator);
		c.fill = GridBagConstraints.HORIZONTAL;
		c.gridx = 1;
		c.gridy = 0;
		panel.add(txtOld, c);
		
		
		//panel.add(new JLabel("New Locator: "));
		JLabel lblNew = new JLabel("New Locator: ");
		c.fill = GridBagConstraints.HORIZONTAL;
		c.gridx = 0;
		c.gridy = 1;
		panel.add(lblNew, c);
		
		JTextField newLocator = new JTextField(locator.length());
		//panel.add(newLocator);
		c.fill = GridBagConstraints.HORIZONTAL;
		c.gridx = 1;
		c.gridy = 1;
		panel.add(newLocator, c);
		
		int selectedOption = JOptionPane.showOptionDialog(frame, panel, "Page [" + page + "]; Element [" + element +"]", JOptionPane.NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options , options[0]);

		if(selectedOption == 0)
		{
			val = newLocator.getText();
		    
		}
		frame.setVisible(false);
		frame.dispose();
		return val;
	}
	
	public static boolean updateRepository(String pageName, String elementName) {
		
		//get locators array
		//JsonArray locatorsArray = objectRep.get(CurrentlocatorsFile);
		JsonObject foundObject = findObject(pageName, elementName); //findObject(locatorsArray, pageName, elementName) ;
		
		String locator = foundObject.get("locator").getAsString();
        Preconditions.checkArgument(isNotNullAndEmpty(locator), "Locator cannot be null (or) empty.");
		
		String newLocator = askForNewLocator(pageName,elementName,locator);		
		
		//update locators array
		if(isNotNullAndEmpty(newLocator)) {
			foundObject.addProperty("locator", newLocator);
			System.out.println("Page ["+pageName+"] element [" + elementName + "] locator updated to " + newLocator);
			return true;
		}
		
		System.out.println("Page ["+pageName+"] element [" + elementName + "] locator not updated");
		return false;
	}
	
	public static JsonObject findObject(String pageName, String elementName) {
		String locatorsFile = "";
		/*
		 * if (pageName.startsWith("Panorama.IMM") ||
		 * pageName.startsWith("Panorama.PanoramaDashboardPage")) { locatorsFile =
		 * "../TAF/common/locators_imm.json"; }else if (pageName.startsWith("ICON.")) {
		 * locatorsFile = "../TAF/common/locators_icon.json"; }else { locatorsFile =
		 * "../TAF/common/locators_inv.json"; }
		 */

		// TODO:
		try {
			Class<?> testClass = Class.forName("pageObjects." + pageName);
			Field myField = testClass.getDeclaredField("ObjectRepositoryJSON");
			locatorsFile = (String) myField.get(null);
		} catch (Exception e) {
			return null;
		}

		try {
			loadObjectRepository(locatorsFile);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		JsonArray locatorsArray = objectRep.get(CurrentlocatorsFile);
		JsonObject foundObject = findObject(locatorsArray, pageName, elementName);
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
            
        Preconditions.checkState(foundObject != null, "No entry found for the page/element [" + pageName + "/" +elementName+ "] in the "
            + "locators file [" + CurrentlocatorsFile + "]");            
        
        return foundObject;
	}
	
	private static boolean isNotNullAndEmpty(String arg) {
        return ((arg != null) && (! arg.trim().isEmpty()));
    }
	
	
	
}
