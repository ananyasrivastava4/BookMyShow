package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class WeekendSportsPage extends BaseTest {

    By sportsMenu = By.xpath("//a[text()='Sports']");
	
	By thisWeekend = By.xpath("//div[contains(@class,'sc-7o7nez-0') and contains(@class,'fYMbpw') and normalize-space()='This Weekend']");
	
    // New Filters
    By priceFilter = By.xpath("//*[text()='Price']");
    By zeroToFiveHundred = By.xpath("//div[contains(@class,'sc-7o7nez-0') and normalize-space()='0 - 500']");

    // Sports cards
    By sportsCards = By.xpath("//div[contains(@class,'arVUd') and not(ancestor::div[contains(@class,'sc-1wgzxn0-3')]) and not(ancestor::div[contains(@class,'sc-28e42w-0')])]");
    

  


    // Name & Date
    By sportName = By.xpath(".//div[contains(@class,'fbPirf') and not(contains(text(),'₹'))]");
    //By sportDate = By.xpath(".//div[contains(text(),'Sun') or contains(text(),'Sat')]");


    public void navigateToSports(){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(
                ExpectedConditions.elementToBeClickable(sportsMenu)
        ).click();

        System.out.println("Clicked Sports");
    }


    public void clickThisWeekend(){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(
                ExpectedConditions.elementToBeClickable(thisWeekend)
        ).click();

        System.out.println("Clicked This Weekend");
    }


    // NEW METHOD
    public void applyPriceFilter(){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        wait.until(
                ExpectedConditions.elementToBeClickable(priceFilter)
        ).click();

        System.out.println("Clicked Price Filter");


        wait.until(
                ExpectedConditions.elementToBeClickable(zeroToFiveHundred)
        ).click();

        System.out.println("Selected 0-500 Price Range");
    }


    public void displayWeekendSports(){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(sportsCards)
        );

//        List<WebElement> cards = 
//        		driver.findElements(
//        			    By.xpath("//div[contains(@class,'fbPirf') and not(contains(text(),'₹'))]")
//        			);
//
//
//        System.out.println("Total Sports Cards: " +cards.size());
//       
//        System.out.println("===== Weekend Sports (0-500) =====");
//        
//        List<String> sportsNames = new ArrayList<>();
//
//        for (WebElement sport : cards) {
//            sportsNames.add(sport.getText());
//        }
//
//        System.out.println(sportsNames);

        
        List<WebElement> sports = driver.findElements(
        	    By.xpath("//div[contains(@class,'fbPirf') and not(contains(text(),'₹'))]")
        	);

        	List<WebElement> prices = driver.findElements(
        	    By.xpath("//div[contains(@class,'fbPirf') and (contains(text(),'₹'))]")
        	);

        	Map<String, String> sportPriceMap = new LinkedHashMap<>();

        	for (int i = 0; i < sports.size(); i++) {
        	    sportPriceMap.put(
        	        sports.get(i).getText(),
        	        prices.get(i).getText()
        	    );
        	}

        	System.out.println(sportPriceMap);
        
       
        
        
    }
}
