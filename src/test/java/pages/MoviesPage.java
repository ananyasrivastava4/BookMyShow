package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class MoviesPage extends BaseTest {

    // Movies Tab
    By movies = By.xpath("//a[text()='Movies']");
    
    // Languages Section
    By languages = By.xpath("//div[contains(@class,'fYMbpw')]");


    // Navigate to Movies Section
    public void navigateToMovies(){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement movieElement = wait.until(
                ExpectedConditions.elementToBeClickable(movies)
        );

        // Scroll to Movies
        ((JavascriptExecutor)driver)
                .executeScript("arguments[0].scrollIntoView(true);", movieElement);

        movieElement.click();

        System.out.println("Clicked Movies");
    }


    // Extract Languages
    public void extractLanguages(){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(languages)
        );

        List<WebElement> list = driver.findElements(languages);

        System.out.println("Total Languages Found : " + list.size());

        List<String> langList = new ArrayList<>();

        for(WebElement e : list){

            String lang = e.getText();

            if(!lang.isEmpty()){
                langList.add(lang);
            }
        }

        System.out.println("===== Languages Available =====");

        for(String lang : langList){
            System.out.println(lang);
        }

    }

}