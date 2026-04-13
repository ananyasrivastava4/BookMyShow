package stepDefinitions;

import base.BaseTest;
//import io.cucumber.java.After;
import io.cucumber.java.Before;
import pages.LocationPage;
import utils.BrowserFactory;
import utils.ConfigReader;

public class Hooks extends BaseTest {

    @Before
    public void setup(){

        driver = BrowserFactory.initDriver(
                ConfigReader.getProperty("browser")
        );

        driver.get(ConfigReader.getProperty("url"));
        driver.manage().window().maximize();

        // Select Location
        LocationPage location = new LocationPage();
        location.selectLocation();
    }

//    @After
//    public void tearDown(){
//
//        if(driver != null)
//            driver.quit();
//    }
}
