import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.LogManager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import io.appium.java_client.android.AndroidDriver;
import io.opentelemetry.api.logs.Logger;

public class DragDropdemo extends Base {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		AndroidDriver driver = Capabilities();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//android.widget.TextView[@content-desc='Views']")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@content-desc='Drag and Drop']")).click();
//		
//		WebElement source = driver.findElement(By.id("io.appium.android.apis:id/drag_dot_1"));
//		WebElement target = driver.findElement(By.id("io.appium.android.apis:id/drag_dot_2"));
//
//		Map<String, Object> params = new HashMap<>();
//		params.put("elementId", ((RemoteWebElement) source).getId());
//		params.put("endX", target.getLocation().getX() + target.getSize().getWidth()/2);
//		params.put("endY", target.getLocation().getY() + target.getSize().getHeight()/2);
//
//		driver.executeScript("mobile: dragGesture", params);
		
		WebElement source = driver.findElement(By.id("io.appium.android.apis:id/drag_dot_1"));
		WebElement target = driver.findElement(By.id("io.appium.android.apis:id/drag_dot_2"));

		System.out.println("Starting drag and drop operation...");
		System.out.println("Source element found: " + source.getTagName());
		System.out.println("Target element found: " + target.getTagName());

		int targetX = target.getLocation().getX();
		int targetY = target.getLocation().getY();
		int targetWidth = target.getSize().getWidth();
		int targetHeight = target.getSize().getHeight();

		int endX = targetX + targetWidth / 2;
		int endY = targetY + targetHeight / 2;

		System.out.println("Target coordinates: X=" + targetX + ", Y=" + targetY);
		System.out.println("Target size: Width=" + targetWidth + ", Height=" + targetHeight);
		System.out.println("Calculated drop point: X=" + endX + ", Y=" + endY);

		Map<String, Object> params = new HashMap<>();
		params.put("elementId", ((RemoteWebElement) source).getId());
		params.put("endX", endX);
		params.put("endY", endY);

		System.out.println("Executing mobile: dragGesture...");
		System.out.println("Parameters: elementId=" + ((RemoteWebElement) source).getId() + 
		                  ", endX=" + endX + ", endY=" + endY);

		driver.executeScript("mobile: dragGesture", params);

		System.out.println("Drag and drop completed successfully!");
	}

}
