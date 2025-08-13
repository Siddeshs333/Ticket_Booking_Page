package utils;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

public class ScreenshotUtil {
	public static void capture(String name) throws IOException {
		TakesScreenshot ts=(TakesScreenshot)SharedContext.driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		Files.copy(src, new File("C:\\Users\\HP\\eclipse-workspace\\Ticket_Booking_Page\\test-output\\screenshots/"+name+".png"));
		}
}
