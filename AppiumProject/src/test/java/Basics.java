import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;

import io.appium.java_client.android.AndroidDriver;

public class Basics extends Base {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		AndroidDriver driver = Capabilities();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//android.widget.TextView[@text='Preference']")).click();
		System.out.println("preference clicked");
		driver.findElement(By.xpath("//android.widget.TextView[@text='3. Preference dependencies']")).click();
		driver.findElement(By.id("android:id/checkbox")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@resource-id='android:id/title' and @text='WiFi settings']")).click();
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='android:id/edit']")).sendKeys("Hello");
		driver.findElement(By.className("android.widget.Button")).click();
	}

}
