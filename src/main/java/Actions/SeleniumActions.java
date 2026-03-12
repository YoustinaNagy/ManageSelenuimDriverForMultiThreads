package Actions;

//import dev.failsafe.internal.util.Assert;
import org.assertj.core.api.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.TimeUnit;


public class SeleniumActions {
    RemoteWebDriver driver;
    Duration tenSeconds = Duration.of(10, ChronoUnit.SECONDS);
    Duration twentyFiveSeconds = Duration.of(25, ChronoUnit.SECONDS);
    Duration fourtySeconds = Duration.of(40, ChronoUnit.SECONDS);
    private static final Logger logger = LoggerFactory.getLogger(SeleniumActions.class);
    public SeleniumActions(String key) {
        this.driver = BrowserActions.driverMap.get(key);

    }

    public SeleniumActions() {
        this.driver = (RemoteWebDriver) BrowserActions.remoteWebDriver;
    }


    public void clickOn(ElementDto ele, Boolean... waitUntilVisibleOnly) {
        By b = returnElementLocatorBy(ele);
        WebElement element;
        if (waitUntilVisibleOnly.length > 0 && waitUntilVisibleOnly[0] == true) {
            element = waitUntil(b, ExpectedConditionsEnum.visibilityOfElementLocated);
        } else {
            element = waitUntil(b, ExpectedConditionsEnum.ElementToBeClickable);
        }

        if (element != null) {
            try {
                element.click();
            } catch (Exception e) {
                try {
                    JavascriptExecutor executor = (JavascriptExecutor) driver;
                    executor.executeScript("arguments[0].click();", element);
                } catch (Exception c) {
                    String message = String.format("Couldn't click on button with selector:" +
                            " %s because of the exception: %s", ele.selector, c.getMessage());
                    logger.error(message, e);

                }
            }
            new WebDriverWait(driver, twentyFiveSeconds).until(
                    webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));
        } else {
            String message = String.format("Element with selector: %s is null", ele.selector);
//            logger.severe(message);
//            Assert.fail(message);
        }
    }

    public WebElement waitUntil(By b, ExpectedConditionsEnum condition, String... attribute) {
        try {
            WebElement element = null;
            switch (condition) {
                case invisibiltyOfElements:
                    boolean f2 = (new WebDriverWait(driver, tenSeconds)).until(ExpectedConditions.invisibilityOfElementLocated(b));
                    if (f2) element = driver.findElement(b);
                    else element = null;
                    return element;
                case presenceOfElement:
                    element = (new WebDriverWait(driver, twentyFiveSeconds)).until(ExpectedConditions.presenceOfElementLocated(b));
                    return element;
                case ElementToBeClickable:
                    element = (new WebDriverWait(driver, twentyFiveSeconds)).until(ExpectedConditions.elementToBeClickable(b));
                    return element;
                case visibilityOfElementLocated:
                    element = (new WebDriverWait(driver, fourtySeconds)).until(ExpectedConditions.visibilityOfElementLocated(b));
                    return element;
                case attributeToBeNotEmpty:
                    boolean flag = (new WebDriverWait(driver, tenSeconds)).until(ExpectedConditions.attributeToBeNotEmpty(driver.findElement(b), attribute[0]));
                    if (flag) element = driver.findElement(b);
                    else element = null;
                    return element;
                case invisibilityOfElementLocated:
                    boolean f = (new WebDriverWait(driver, twentyFiveSeconds)).until(ExpectedConditions.invisibilityOfElementLocated(b));
                    if (f) element = driver.findElement(b);
                    else element = null;
                    return element;
                case pageIsLoaded:
                    driver.manage().timeouts().pageLoadTimeout(15, TimeUnit.SECONDS);
                    return element;
                default:
                    element = null;
//                    Assert.fail("Wrong condition");
            }
            return element;
        } catch (Exception e) {
            return null;
        }
    }

    public void navigateToPage(String url) {
        driver.get(url);
        new WebDriverWait(driver, twentyFiveSeconds).until(
                webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));
    }


    public By returnElementLocatorBy(ElementDto elementDto) {
        switch (elementDto.locator) {
            case XPath:
                return new By.ByXPath(elementDto.selector);

            case id:
                return new By.ById(elementDto.selector);

            case className:
                return new By.ByClassName(elementDto.selector);

            case CSS:
                return new By.ByCssSelector(elementDto.selector);

            default:
                return null;
        }
    }



    public enum Locators {
        XPath,
        CSS,
        id,
        className
    }

    public enum ExpectedConditionsEnum {
        presenceOfElement,
        ElementToBeClickable,
        visibilityOfElementLocated,
        attributeToBeNotEmpty,
        invisibilityOfElementLocated,
        pageIsLoaded,
        invisibiltyOfElements
    }


}
