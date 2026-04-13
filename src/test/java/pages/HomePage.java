package pages;

import base.BaseTest;
import org.openqa.selenium.By;

public class HomePage extends BaseTest {

By sports = By.xpath("//a[text()='Sports']");

public void clickSports(){
    driver.findElement(sports).click();
}
}