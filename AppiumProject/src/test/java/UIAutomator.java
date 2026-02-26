import java.time.Duration;

import io.appium.java_client.android.AndroidDriver;

public class UIAutomator extends Base {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		AndroidDriver driver = Capabilities();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//driver.fin

	}

}
