package stepDefinitions;

import base.BaseTest;
import io.cucumber.java.en.*;
import pages.HomePage;
import pages.MoviesPage;
import pages.SignInPage;
import pages.WeekendSportsPage;

public class BookMyShowSteps extends BaseTest {

    HomePage homePage = new HomePage();
    WeekendSportsPage weekendSportsPage = new WeekendSportsPage();
    MoviesPage moviesPage = new MoviesPage();
    SignInPage signInPage = new SignInPage();


    @Given("User launches application")
    public void user_launches_application() {

       System.out.println("Applications Launched");

    }


    @When("User navigates to sports page")
    public void user_navigates_to_sports_page() {

        weekendSportsPage.navigateToSports();
        weekendSportsPage.clickThisWeekend();
        weekendSportsPage.applyPriceFilter();
        

    }


    @Then("Display sports list")
    public void display_sports_list() {

        weekendSportsPage.displayWeekendSports();

    }



    @When("User navigates to movie section")
    public void user_navigates_to_movie_section() {

        moviesPage.navigateToMovies();

    }


    @Then("Extract languages")
    public void extract_languages() {

        moviesPage.extractLanguages();

    }



    @When("User clicks sign in")
    public void user_clicks_sign_in() {

        signInPage.clickSignIn();

    }


    @And("User enters invalid google credentials")
    public void user_enters_invalid_google_credentials() {

        signInPage.invalidGoogleLogin();

    }


    @Then("Capture error message")
    public void capture_error_message() {

        signInPage.captureError();

    }

}
