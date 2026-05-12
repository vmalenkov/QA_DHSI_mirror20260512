package selenium_custom.support.pagefactory;

import com.google.common.base.Preconditions;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.pagefactory.AbstractAnnotations;
import utility.ObjectRepository;
import java.lang.reflect.Field;

class CustomAnnotations extends AbstractAnnotations {
	private final Field field;

	CustomAnnotations(Field field) {
		this.field = field;
	}

	@Override
	public By buildBy() {
		SearchWith search = field.getAnnotation(SearchWith.class);
		// Preconditions.checkArgument(search != null, "Failed to locate the annotation
		// @SearchWith for field [" + field.getName() + "]");
		if (search == null) {
			if (!field.getName().equalsIgnoreCase("element")) {
				// Util.printLog(null,"[WARNING] Failed to locate the annotation @SearchWith for
				// field [" + field.getName() + "]",5);
			}
			return null;
		}
		String elementName = search.name();
		String pageName = search.inPage();
		String locatorsFile = search.locatorsFile();
		Preconditions.checkArgument(isNotNullAndEmpty(elementName), "Element name is not found.");
		Preconditions.checkArgument(isNotNullAndEmpty(pageName), "Page name is missing.");
		Preconditions.checkArgument(isNotNullAndEmpty(locatorsFile), "Locators File name not provided");

		try {
			JsonArray array = ObjectRepository.loadObjectRepository(locatorsFile);

			JsonObject foundObject = ObjectRepository.findObject(array, pageName, elementName);

			String locateUsing = foundObject.get("locateUsing").getAsString();
//TODO:VM
//            if (! ("xpath".equalsIgnoreCase(locateUsing))) {
//                throw new UnsupportedOperationException("Currently " + locateUsing + " is NOT supported. Only xPaths "
//                    + "are supported");
//            }

			String locator = foundObject.get("locator").getAsString();
			Preconditions.checkArgument(isNotNullAndEmpty(locator), "Locator cannot be null (or) empty.");
//TODO:VM            return new By.ByXPath(locator);
			if ("xpath".equalsIgnoreCase(locateUsing)) {
				return new By.ByXPath(locator);
			} else if ("cssselector".equalsIgnoreCase(locateUsing)) {
				return new By.ByCssSelector(locator);
			} else if ("id".equalsIgnoreCase(locateUsing)) {
				return new By.ById(locator);
			} else if ("name".equalsIgnoreCase(locateUsing)) {
				return new By.ByName(locator);
			} else {
				throw new UnsupportedOperationException(
						"Currently " + locateUsing + " is NOT supported. Only xPath, CSSSELECTOR, ID, and NAME are supported");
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
		return ((arg != null) && (!arg.trim().isEmpty()));
	}
}
