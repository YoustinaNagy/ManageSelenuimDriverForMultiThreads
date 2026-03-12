package tests;

import Actions.BrowserActions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import pages.LevelestPage;

public class TestingUsingMapsForThreads {
    static String key;
    LevelestPage levelestPage;

    @BeforeTest
    public void setUp (){
        key = String.valueOf(Thread.currentThread().getId());
        levelestPage = new LevelestPage(key);
    }
    @Test
    public void valid_login(){
        levelestPage.clickbutton();
    }
    @AfterMethod
    public void tearDown() {
        BrowserActions.closeDriverAndRemoveFromMap(key);
    }
}
