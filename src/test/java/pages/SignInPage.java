package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class SignInPage extends BaseTest {

By signIn = By.xpath("//div[text()='Sign in']");
By google = By.xpath("//div[text()='Continue with Google']");
By email = By.xpath("//input[@type='email']");
By nextBtn = By.xpath("//span[text()='Next']");
By error = By.xpath("//div[contains(text(),'Couldn')]");


public void clickSignIn(){
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    driver.findElement(signIn).click();
    
    driver.findElement(google).click();

}


public void invalidGoogleLogin(){

    Set<String> windows = driver.getWindowHandles();

    for(String window : windows){
        driver.switchTo().window(window);
    }

    driver.findElement(email).sendKeys("invalid@gmail.com");
    driver.findElement(nextBtn).click();

}


public void captureError(){

    String errorMsg = driver.findElement(error).getText();

    System.out.println("Error Message : "+errorMsg);
}
}