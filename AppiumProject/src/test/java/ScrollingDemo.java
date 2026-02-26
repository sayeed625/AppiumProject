import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ScrollingDemo {

    private AndroidDriver driver;

    // Constructor
    public ScrollingDemo(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    // Page Object element (ONLY declaration here)
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Views']")
    private WebElement viewButton;

    // Method to perform actions
    public void scrollAndClickSwitches() {

        viewButton.click();

        int maxSwipes = 25;
        int swipes = 0;

        Dimension size = driver.manage().window().getSize();
        int left = 0;
        int top = 0;
        int width = size.width;
        int height = size.height / 2;

        List<WebElement> elements =
                driver.findElements(By.xpath("//android.widget.TextView[@content-desc='Switches']"));

        while (elements.isEmpty() && swipes < maxSwipes) {

            driver.executeScript("mobile: swipeGesture", Map.of(
                    "left", left,
                    "top", top,
                    "width", width,
                    "height", height,
                    "direction", "up",
                    "percent", 0.95
            ));

            swipes++;

            elements = driver.findElements(
                    By.xpath("//android.widget.TextView[@content-desc='Switches']"));
        }

        if (!elements.isEmpty()) {
            elements.get(0).click();
            System.out.println("Clicked on Switches element!");
        } else {
            System.out.println("Element not found after " + maxSwipes + " swipes.");
        }
    }
    
    public static void main(String[] args) throws Exception {
        AndroidDriver driver = Base.Capabilities();
        ScrollingDemo demo = new ScrollingDemo(driver);
        
        demo.scrollAndClickSwitches();
    }

}
