

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import java.io.File;
import java.nio.file.Files;

public class Screenshot {
    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/");

        // Take screenshot
        File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

        // Save to folder
        Files.copy(src.toPath(), new File("screenshot.png").toPath());

        System.out.println("Screenshot saved!");
        driver.quit();
    }
}