import org.openqa.selenium.By;

import io.appium.java_client.android.AndroidDriver;

public class Browserdemo extends Base{

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		AndroidDriver driver = Capabilities();
		driver.get("http://www.google.com");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//g-dialog/div/div[2]/span/div/div[1]")).sendKeys("appium");

	}

}
