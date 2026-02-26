import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;

public class Gestures extends Base {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		AndroidDriver driver = Capabilities();
		
		driver.findElement(By.xpath("//android.widget.TextView[@content-desc='Views']")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@content-desc='Expandable Lists']")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@content-desc='1. Custom Adapter']")).click();
	 //driver.findElement(By.xpath("//android.widget.TextView[@text='People Names']")).click();
	 WebElement peopleNames = driver.findElement(By.xpath("//android.widget.TextView[@text='People Names']"));
	 
	 driver.executeScript("mobile: longClickGesture", Map.of(
		        "elementId", ((RemoteWebElement) peopleNames).getId(),
		        "duration", 2000));
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.xpath("//android.widget.TextView[@resource-id='android:id/title' and @text='Sample menu']")).isDisplayed());
		

	}

}
