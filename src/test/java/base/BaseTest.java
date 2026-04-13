package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.BrowserFactory;
import utils.ConfigReader;

public class BaseTest {

public static WebDriver driver;

@BeforeMethod
public void setup(){

    driver = BrowserFactory.initDriver(ConfigReader.getProperty("browser"));
    driver.get(ConfigReader.getProperty("url"));
    driver.manage().window().maximize();
}

//@AfterMethod
//public void tearDown(){

    //if(driver!=null)
        //driver.quit();
}
