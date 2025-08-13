package Hooks;


import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.WebElement;
import pages.TicketBookingPage;
import utils.ScreenshotUtil;
import utils.SharedContext;

public class Hooks {

    @Before
    public void setup() {
        SharedContext.driver = new ChromeDriver();
        SharedContext.driver.manage().window().maximize();
        SharedContext.driver.get("https://webapps.tekstac.com/SeleniumApp1/TrainReservation/index.html");

        SharedContext.bookingPage = new TicketBookingPage(SharedContext.driver);
        fillAllFieldsWithValidData();
    }

    public void fillAllFieldsWithValidData() {
        SharedContext.bookingPage.setTravelFrom("Delhi");
        SharedContext.bookingPage.setTravelTo("Mumbai");
        SharedContext.bookingPage.setDepartureDate("21-08-2025");
        SharedContext.bookingPage.selectClass("ACSleeper");
        SharedContext.bookingPage.setEmail("siddesh@example.com");
        SharedContext.bookingPage.setPassengerName("Siddesh");
        SharedContext.bookingPage.setPhone("9876543210");
        SharedContext.bookingPage.setNumberOfPassengers("4");
    }

    @After
    public void tearDown(Scenario scenario) throws IOException {
    	if(scenario.isFailed()) {
    		ScreenshotUtil.capture(scenario.getName().replaceAll(" ", "_"));
    	}
        if (SharedContext.driver != null) {
            SharedContext.driver.quit();
        }
    }
}