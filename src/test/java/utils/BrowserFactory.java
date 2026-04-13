package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserFactory {

public static WebDriver initDriver(String browser){

    WebDriver driver = null;

    if(browser.equalsIgnoreCase("chrome")){
        driver = new ChromeDriver();
    }
    else if(browser.equalsIgnoreCase("firefox")){
        driver = new FirefoxDriver();
    }

    return driver;
}
}

