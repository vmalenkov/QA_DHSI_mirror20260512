package selenium_custom.support.pagefactory;

import com.google.common.base.Preconditions;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import org.openqa.selenium.By;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.pagefactory.AbstractAnnotations;
import selenium_custom.support.pagefactory.SearchWith;
import utility.ObjectRepository;
import utility.Util;

import java.io.FileReader;
import java.lang.reflect.Field;
import java.util.Iterator;
 
class CustomAnnotations2 extends AbstractAnnotations {
    private final Field field;
   // String locatorsFile = null;
    CustomAnnotations2(Field field) {
        this.field = field;
    }
 
    @Override
    public By buildBy() {
        SearchWith search = field.getAnnotation(SearchWith.class);
        //Preconditions.checkArgument(search != null, "Failed to locate the annotation @SearchWith for field [" + field.getName() + "]");
        if (search == null ) {
        	if(!field.getName().equalsIgnoreCase("element")) {
        		//Util.printLog(null,"[WARNING] Failed to locate the annotation @SearchWith for field [" + field.getName() + "]",5);
        	}
        	return null;
        }
        String elementName = search.name();
        String pageName = search.inPage();
        String locatorsFile = search.locatorsFile();
        Preconditions
            .checkArgument(isNotNullAndEmpty(elementName), "Element name is not found.");
        Preconditions.checkArgument(isNotNullAndEmpty(pageName), "Page name is missing.");
        Preconditions.checkArgument(isNotNullAndEmpty(locatorsFile), "Locators File name not provided");
        
        try { 
        	if (pageName.startsWith("Panorama.IMM") || pageName.startsWith("Panorama.PanoramaDashboardPage"))
        	{
        	locatorsFile = "../TAF/common/locators_imm.json";	
        	//ObjectRepository ORimm = new ObjectRepository();
        	//JsonArray array = ObjectRepository.loadObjectRepository(locatorsFile);
        	JsonArray array = new JsonParser().parse(new FileReader(locatorsFile)).getAsJsonArray();
        	JsonObject foundObject = findObject(array, pageName, elementName) ;
        	
            String locateUsing = foundObject.get("locateUsing").getAsString();
            if (! ("xpath".equalsIgnoreCase(locateUsing))) {
                throw new UnsupportedOperationException("Currently " + locateUsing + " is NOT supported. Only xPaths "
                    + "are supported");
            }
            String locator = foundObject.get("locator").getAsString();
            Preconditions.checkArgument(isNotNullAndEmpty(locator), "Locator cannot be null (or) empty.");
            return new By.ByXPath(locator);
        	} else
        	{
        		locatorsFile = "../TAF/common/locators_inv.json";	
        		//ObjectRepository ORinv = new ObjectRepository();
            	//JsonArray array = ObjectRepository.loadObjectRepository(locatorsFile);
        		JsonArray array = new JsonParser().parse(new FileReader(locatorsFile)).getAsJsonArray();
            	JsonObject foundObject = findObject(array, pageName, elementName) ;
                
                String locateUsing = foundObject.get("locateUsing").getAsString();
                if (! ("xpath".equalsIgnoreCase(locateUsing))) {
                    throw new UnsupportedOperationException("Currently " + locateUsing + " is NOT supported. Only xPaths "
                        + "are supported");
                }
                String locator = foundObject.get("locator").getAsString();
                Preconditions.checkArgument(isNotNullAndEmpty(locator), "Locator cannot be null (or) empty.");
                return new By.ByXPath(locator);
        	}
        	
        } catch (Exception e) {
            throw new RuntimeException(e);
        } 
    }
 
    @Override
    public boolean isLookupCached() {
        return (field.getAnnotation(CacheLookup.class) != null);
    }
 
    private boolean isNotNullAndEmpty(String arg) {
        return ((arg != null) && (! arg.trim().isEmpty()));
    }
    
    public JsonObject findObject(JsonArray array, String pageName, String elementName) {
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
            
    //    Preconditions.checkState(foundObject != null, "No entry found for the page/element [" + pageName + "/" +elementName+ "] in the "
     //       + "locators file [" + locatorsFile + "]");            
        
        return foundObject;
	}
}
