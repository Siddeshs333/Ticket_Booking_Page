package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TicketBookingPage {
    WebDriver driver;
    WebDriverWait wait;
    
    @FindBy(id="travelFrom")
    WebElement from;
    @FindBy(id="travelTo")
    WebElement to;
    @FindBy(id="departure")
    WebElement depa;
    @FindBy(id="selectclass")
    WebElement select;
    @FindBy(id="email")
    WebElement email;
    @FindBy(id="name")
    WebElement name;
    @FindBy(id="phone")
    WebElement phone;
    @FindBy(id="ticket-class-count")
    WebElement count;
    @FindBy(id="book-now")
    WebElement bookNowBtn;
    @FindBy(id="reset-now")
    WebElement resetNowBtn;
    @FindBy(id="errfn")
    WebElement errorMsg;
    @FindBy(id="bookingconfirm")
    WebElement bookingConfirm;
   
    
    
    public TicketBookingPage(WebDriver driver) {
        this.driver = driver;
        wait= new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    
    public void setTravelFrom(String from) {
        this.from.clear();
        this.from.sendKeys(from);
    }

    public void setTravelTo(String to) {
        this.to.clear();
        this.to.sendKeys(to);
    }

    public void setDepartureDate(String date) {
        depa.clear();
        depa.sendKeys(date);
    }

    public void selectClass(String className) {
        Select sel = new Select(select);
        sel.selectByVisibleText(className);
    }

    public void setPassengerName(String name) {
        this.name.clear();
        this.name.sendKeys(name);
    }

    public void setEmail(String emailAddress) {
        email.clear();
        email.sendKeys(emailAddress);
    }

    public void setPhone(String phoneNumber) {
        phone.clear();
        phone.sendKeys(phoneNumber);
    }

    public void setNumberOfPassengers(String num) {
        count.clear();
        count.sendKeys(num);
    }

    public void clickBookNow() {
    	//WebElement element = driver.findElement(bookNowButton);
    	WebElement ele=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("book-now")));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", ele);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", ele);

    }

    public void clickReset() {
    	WebElement element = resetNowBtn;
    	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    	element.click();

    }

    public String getErrorMessage() {
        return errorMsg.getText();
    }

    public boolean isErrorMessageDisplayed() {
        return errorMsg.isDisplayed();
    }

    public String getBookingConfirmation() {
        return bookingConfirm.getText();
    }
} 