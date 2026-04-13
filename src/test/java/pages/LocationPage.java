package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LocationPage extends BaseTest {

    By chennai = By.xpath("//p[text()='Chennai']");

    public void selectLocation(){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(
            ExpectedConditions.elementToBeClickable(chennai)
        ).click();

        System.out.println("Location Selected : Chennai");
    }
}

