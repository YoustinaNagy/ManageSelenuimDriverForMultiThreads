package Actions;

public class ElementDto {
    public String selector;
    public SeleniumActions.Locators locator;
    public ElementDto(String selector) {
        this(selector, SeleniumActions.Locators.XPath);
    }

    public ElementDto(String selector, SeleniumActions.Locators locator) {
        this.selector = selector;
        this.locator = locator;
    }

//    public ElementDto(String selector, SeleniumActions.Locators... locators) {
//        this.selector = selector;
//        if(locators.length>0){
//            this.locator=locators[0];
//        }
//        else {
//            this.locator = SeleniumActions.Locators.XPath;
//        }
//    }
}
