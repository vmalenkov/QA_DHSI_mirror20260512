package selenium_custom.support.pagefactory;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.support.pagefactory.ElementLocator;
import selenium_custom.support.pagefactory.FileBasedElementLocator;
import org.openqa.selenium.support.pagefactory.ElementLocatorFactory;
 
import java.lang.reflect.Field;
 
public class FileBasedElementLocatorFactory implements ElementLocatorFactory {
    private final SearchContext searchContext;
 
    public FileBasedElementLocatorFactory(SearchContext searchContext) {
        this.searchContext = searchContext;
    }
 
    @Override
    public ElementLocator createLocator(Field field) {
        //return (!field.getName().equalsIgnoreCase("element")?new FileBasedElementLocator(searchContext, new CustomAnnotations(field)):null);
        return new FileBasedElementLocator(searchContext, new CustomAnnotations(field));
    }
}