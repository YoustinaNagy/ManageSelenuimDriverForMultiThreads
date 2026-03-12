package pages;

import Actions.BrowserActions;
import Actions.ElementDto;
import Actions.SeleniumActions;

public class LevelestPage {
    String pageURL = "https://www.levelset.com/";
    ElementDto button = new ElementDto("//a[@href='/lien-waiver-management/']");
    SeleniumActions seleniumActions ;

    public LevelestPage(String key){
        BrowserActions.addWebDriverToMapOfDrivers(BrowserActions.Browsers.chrome, key);
        seleniumActions = new SeleniumActions(key);
    }

    public LevelestPage(){
        seleniumActions = new SeleniumActions();
    }

    public void clickbutton(){
        navigateToPage();
        seleniumActions.clickOn(button);
    }

    public void navigateToPage(){
        seleniumActions.navigateToPage(pageURL);
    }

}
