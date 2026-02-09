package org.example.StepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.pageFile.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;

public class StepDefinition {
    WebDriver driver;
    HomePage object;

    @Given("go to Coursera home page")
    public void go_to_coursera_home_page() {
       driver=new ChromeDriver();
       driver.get("https://www.coursera.org/");
       object=new HomePage(driver);

        // Write code here that turns the phrase above into concrete action
    }
    @Given("locate search bar in the website {string}")
    public void locate_search_bar_in_the_website(String course_name) {
        // Write code here that turns the phrase above into concrete actions
       object.click_on_login_Button(course_name);

    }
    @When("retrive the title of the string")
    public void retrive_the_Title() {

       List<String>Tiltle_Footer=object.retrive_Tiltle();
       for (String var:Tiltle_Footer){
           System.out.println(var);

       }
       object.ClickOnLearning();
    }

    @Then("quit the browser")
    public void quit_the_browser() {


    }
}
