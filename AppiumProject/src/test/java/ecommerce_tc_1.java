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

public class ecommerce_tc_1 extends Base {

    public static void main(String[] args) throws Exception {
        AndroidDriver driver = Capabilities();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//        // Spinner XPath on screen
//        String spinner = "//android.widget.Spinner";
//
        // Country you want to select
//        String country = "India";
//
//        // Call helper
//        selectDropdownOption(driver, spinner, country);

        driver.findElement(By.xpath(
            "//android.widget.EditText[@resource-id='com.androidsample.generalstore:id/nameField']"
        )).sendKeys("Rahul");

        driver.findElement(By.xpath(
            "//android.widget.RadioButton[@resource-id='com.androidsample.generalstore:id/radioFemale']"
        )).click();

        driver.findElement(By.xpath(
            "//android.widget.Button[@resource-id='com.androidsample.generalstore:id/btnLetsShop']"
        )).click();
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement toast = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//android.widget.Toast")));

        System.out.println(toast.getText());
    }

//    // ✅ MUST BE INSIDE THE CLASS
//    public static void selectDropdownOption(AndroidDriver driver, String spinnerXPath, String optionText) {
//
//        // 1️⃣ Click spinner
//        driver.findElement(By.xpath(spinnerXPath)).click();
//
//        // 2️⃣ Try direct find
//        List<WebElement> options = driver.findElements(
//                By.xpath("//android.widget.TextView[@text='" + optionText + "']"));
//
//        // 3️⃣ Swipe if not visible
//        int maxSwipes = 20;
//        int swipes = 0;
//
//        Dimension size = driver.manage().window().getSize();
//        int left = 0, top = 0, width = size.width, height = size.height / 2;
//
//        while (options.isEmpty() && swipes < maxSwipes) {
//            driver.executeScript("mobile: swipeGesture", Map.of(
//                    "left", left,
//                    "top", top,
//                    "width", width,
//                    "height", height,
//                    "direction", "up",
//                    "percent", 0.7
//            ));
//            swipes++;
//            options = driver.findElements(
//                    By.xpath("//android.widget.TextView[@text='" + optionText + "']"));
//        }
//
//        // 4️⃣ Click
//        if (!options.isEmpty()) {
//            options.get(0).click();
//            System.out.println("Clicked on option: " + optionText);
//        } else {
//            System.out.println("Option not found: " + optionText);
//        }
//    }
//    
   

    
}
