import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.collect.ImmutableList;

import io.appium.java_client.android.AndroidDriver;



public class ecommerce_tc_1_1 extends Base {
	

    AndroidDriver driver; // make driver class-level so all methods can access it

    public static void main(String[] args) throws Exception {
        ecommerce_tc_1_1 test = new ecommerce_tc_1_1(); // create instance
        test.runTest();
    }

    public void runTest() throws Exception {
        driver = Capabilities(); // initialize class-level driver
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Select country dynamically
        selectCountry("Egypt");

//        driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Rahul");
//
//        driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
//
//        driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
//
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//        WebElement toast = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//android.widget.Toast")));
//        System.out.println(toast.getText());
    }

    public void selectCountry(String countryName) {
        // 1️⃣ Open the country dropdown
        By spinnerBy = By.id("com.androidsample.generalstore:id/spinnerCountry");
        driver.findElement(spinnerBy).click();

        // 2️⃣ Scroll and select the desired country
        By countryTextBy = By.xpath("//android.widget.TextView[@text='" + countryName + "']");
        int maxScrolls = 15;
        int scrollCount = 0;
        boolean found = false;

        while (!found && scrollCount < maxScrolls) {
            List<WebElement> countries = driver.findElements(countryTextBy);
            if (!countries.isEmpty()) {
                countries.get(0).click();  // select the country
                System.out.println(countryName + " selected");
                found = true;
                break;
            } else {
                scrollCount++;
                scrollTo(countryTextBy, countryName, "down"); // scroll using scrollTo
            }
        }

        if (!found) {
            throw new RuntimeException(countryName + " not found in the dropdown");
        }
    }

    public void scrollTo(By by, String elementName, String scrollDirection) {
        int maxScrollAttempts = 50;
        int currentAttempt = 0;

        while (currentAttempt < maxScrollAttempts) {
            currentAttempt++;

            Dimension size = driver.manage().window().getSize();
            Point midPoint = new Point(size.width / 2, size.height / 2);

            int bottom = midPoint.y + (int)(midPoint.y * 0.2);
            int top = midPoint.y - (int)(midPoint.y * 0.2);
            int mid = midPoint.y - (int)(midPoint.y * 0.3);

            Point start, end;

            if (scrollDirection.equalsIgnoreCase("down")) {
                start = new Point(midPoint.x, bottom);
                end = new Point(midPoint.x, top);
            } else if (scrollDirection.equalsIgnoreCase("mid")) {
                start = new Point(midPoint.x, bottom);
                end = new Point(midPoint.x, mid);
            } else {
                start = new Point(midPoint.x, top);
                end = new Point(midPoint.x, bottom);
            }

            PointerInput input = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
            Sequence swipe = new Sequence(input, 0);

            swipe.addAction(input.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), start.x, start.y));
            swipe.addAction(input.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(input.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), end.x, end.y));
            swipe.addAction(input.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

            driver.perform(ImmutableList.of(swipe));

            // Check if element is visible after scroll
            if (!driver.findElements(by).isEmpty()) {
                return;
            }
        }

        throw new RuntimeException(elementName + " not found after scrolling.");
    }

}
