import java.time.Duration;
import java.util.Map;

import javax.sound.midi.Sequence;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.android.AndroidDriver;

import org.openqa.selenium.interactions.PointerInput;
import java.time.Duration;
import java.util.Arrays;

public class swipedemo extends Base{

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
	AndroidDriver driver = Capabilities();
		
		driver.findElement(By.xpath("//android.widget.TextView[@content-desc='Views']")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@text='Date Widgets']")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@content-desc='2. Inline']")).click();
//		WebElement peopleNames = driver.findElement(By.xpath("//android.widget.RadialTimePickerView.RadialPickerTouchHelper[@content-desc='12']"));
//		 driver.executeScript("mobile: swipeGesture", Map.of(
//				    "elementId", ((RemoteWebElement) peopleNames).getId(),
//				    "direction", "down",
//				    "percent", 0.8));
//			Thread.sleep(2000);
//		driver.findElement(By.xpath("//android.widget.RadialTimePickerView.RadialPickerTouchHelper[@content-desc='6']")).click();
		

//		// Get screen dimensions and calculate coordinates as before
//		Dimension size = driver.manage().window().getSize();
//		int centerX = size.width / 2;
//		int centerY = size.height / 2;
//		int radius = (int) (Math.min(size.width, size.height) * 0.25);
//		
//		// Add some logging
//		System.out.println("Screen size: " + size.width + "x" + size.height);
//		System.out.println("Center: (" + centerX + ", " + centerY + ")");
//	
//
//		int startX = centerX;
//		int startY = centerY - radius;
//		int endX = centerX;
//		int endY = centerY + radius;
//		
//		
//
//		// Use the Actions class for simpler touch actions
//		Actions actions = new Actions(driver);
//		actions.moveToLocation(startX, startY)
//		       .clickAndHold()
//		       .pause(Duration.ofMillis(500))
//		       .moveToLocation(endX, endY)
//		       .pause(Duration.ofMillis(500))
//		       .release()
//		       .perform();
		
		// Get screen dimensions and calculate coordinates as before
		Dimension size = driver.manage().window().getSize();
		System.out.println("=== SCREEN DIMENSIONS ===");
		System.out.println("Screen size retrieved: " + size.width + "x" + size.height);

		int centerX = size.width / 2;
		int centerY = size.height / 2;
		System.out.println("Screen center calculated: (" + centerX + ", " + centerY + ")");

		int radius = (int) (Math.min(size.width, size.height) * 0.25);
		System.out.println("Swipe radius (25% of min dimension): " + radius + " pixels");

		int startX = centerX;
		int startY = centerY - radius;
		int endX = centerX;
		int endY = centerY + radius;

		System.out.println("=== SWIPE COORDINATES ===");
		System.out.println("Start point (12 o'clock): (" + startX + ", " + startY + ")");
		System.out.println("End point (6 o'clock): (" + endX + ", " + endY + ")");
		System.out.println("Vertical distance: " + (endY - startY) + " pixels");

		System.out.println("=== EXECUTING SWIPE ACTION ===");
		System.out.println("Creating Actions object...");

		// Use the Actions class for simpler touch actions
		Actions actions = new Actions(driver);
		System.out.println("Step 1/6: Moving to start position (" + startX + ", " + startY + ")");
		actions.moveToLocation(startX, startY);

		System.out.println("Step 2/6: Clicking and holding...");
		actions.clickAndHold();

		System.out.println("Step 3/6: Pausing for 500ms...");
		actions.pause(Duration.ofMillis(500));

		System.out.println("Step 4/6: Moving to end position (" + endX + ", " + endY + ")");
		actions.moveToLocation(endX, endY);

		System.out.println("Step 5/6: Pausing for 500ms...");
		actions.pause(Duration.ofMillis(500));

		System.out.println("Step 6/6: Releasing...");
		actions.release();

		System.out.println("Performing the complete action sequence...");
		try {
		    actions.perform();
		    System.out.println("✅ SWIPE COMPLETED SUCCESSFULLY!");
		    System.out.println("Action: Swiped vertically from 12 o'clock to 6 o'clock position");
		} catch (Exception e) {
		    System.out.println("❌ SWIPE FAILED!");
		    System.out.println("Error: " + e.getMessage());
		    e.printStackTrace();
		}

		// Optional: Add timestamp
		System.out.println("Timestamp: " + java.time.LocalDateTime.now());
	}

}
