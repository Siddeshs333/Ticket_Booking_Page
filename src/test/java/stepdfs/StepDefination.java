package stepdfs;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import Hooks.Hooks;
import pages.TicketBookingPage;
import utils.SharedContext;

public class StepDefination {
	
	WebDriver driver;
	Alert alert;
	TicketBookingPage bookingPage;
	WebDriverWait wait ;
	@Given("User is on the Ticket Booking Page")
	public void user_is_on_the_ticket_booking_page() {
		//driver.get("https://webapps.tekstac.com/SeleniumApp1/TrainReservation/index.html");
		driver=SharedContext.driver;
		bookingPage = SharedContext.bookingPage;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	@When("User enters a phone number with less than or more than 10 digits")
	public void user_enters_a_phone_number_with_less_than_or_more_than_digits() {
	    bookingPage.setPhone("54321");
	}
	@Then("An error message should be displayed indicating phone number must be 10 digits")
	public void an_error_message_should_be_displayed_indicating_phone_number_must_be_valid() throws InterruptedException {
		Assert.assertTrue(bookingPage.isErrorMessageDisplayed());
        //Assert.assertEquals("Phone number must be exactly 10 digits", error.getText());
        // Thread.sleep(Duration.ofSeconds(5)); // Not recommended, use waits if needed
        Thread.sleep(Duration.ofSeconds(5));

	}

	
	
	@When("User enters an invalid date format in the date field")
	public void user_enters_an_invalid_date_format_in_the_date_field() {
		bookingPage.setDepartureDate("2025/32/41");
	}
	@Then("An error message should be shown indicating the correct date format is required")
	public void an_error_message_should_be_shown_indicating_the_correct_date_format_is_required() {
		Assert.assertTrue(bookingPage.isErrorMessageDisplayed());
	}
	
	
	@When("User leaves the number of passengers field empty or enters zero")
	public void user_leaves_the_number_of_passengers_field_empty_or_enters_zero() {
		bookingPage.setNumberOfPassengers(""); 
	}
	@And("Clicks the Submit button")
	public void clicks_the_submit_button() {
		bookingPage.clickBookNow();
	}
	@Then("Form should not be submitted and an error message should appear")
	public void form_should_not_be_submitted_and_an_error_message_should_appear() {
		Assert.assertTrue(bookingPage.isErrorMessageDisplayed());
	}

	public boolean isAlertPresent() {
	    try {
	        Alert alert = driver.switchTo().alert();
	        return true;
	    } catch (NoAlertPresentException e) {
	        return false;
	    }
	}

	
	@When("User clicks on the Reset button")
	public void user_clicks_on_the_reset_button() {
		bookingPage.clickReset();
	}
	@Then("A confirmation popup should appear asking if the user wants to clear the form")
	public void a_confirmation_popup_should_appear_asking_if_the_user_wants_to_clear_the_form() {
	  
        
       
            if (isAlertPresent()) {
                Alert alert = driver.switchTo().alert();
                String alertText = alert.getText();
                Assert.assertEquals("Are you sure you want to reset the form?", alertText);
                alert.accept(); // or alert.dismiss() based on your test
            } else {
                Assert.fail("No alert was displayed.");
            }
        

	}

	

	
	@When("User fills all the required fields with valid data")
	public void user_fills_all_the_required_fields_with_valid_data() {
	    
		bookingPage.setTravelFrom("Chennai");
        bookingPage.setTravelTo("Bangalore");
        bookingPage.setDepartureDate("2024-06-30");
        bookingPage.selectClass("ACSleeper");
        bookingPage.setPassengerName("John Doe");
        bookingPage.setEmail("john@example.com");
        bookingPage.setPhone("9876543210");
        bookingPage.setNumberOfPassengers("2");
	}
	
	@Then("Booking should be successful and a confirmation message should appear")
	public void booking_should_be_successful_and_a_confirmation_message_should_appear() {
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("bookingconfirm")));
	    Assert.assertEquals("Your Reservation has been Confirmed !", bookingPage.getBookingConfirmation());
	}

	

	
	@When("User leaves one or more mandatory fields empty")
	public void user_leaves_one_or_more_mandatory_fields_empty() {
		bookingPage.setTravelFrom("");
	}
	
	@Then("The form should not submit and respective field error messages should appear")
	public void the_form_should_not_submit_and_respective_field_error_messages_should_appear() {
	    // Write code here that turns the phrase above into concrete actions
		Assert.assertTrue(bookingPage.isErrorMessageDisplayed());

	}









}
