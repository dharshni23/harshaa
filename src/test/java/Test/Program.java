package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class Program {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators for login page elements only
    private final By loginForm = By.cssSelector("div.orangehrm-login-form");
    private final By username  = By.name("username");
    private final By password  = By.name("password");
    private final By submitBtn = By.cssSelector("button[type='submit']");

    @Given("user is on login page")
    public void user_is_on_login_page() {
        driver = new EdgeDriver(); // Selenium Manager resolves msedgedriver
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Only verify that the page is loaded and fields are visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginForm));
        wait.until(ExpectedConditions.visibilityOfElementLocated(username));
        wait.until(ExpectedConditions.visibilityOfElementLocated(password));
        wait.until(ExpectedConditions.visibilityOfElementLocated(submitBtn));
    }

    @Then("login page should display username, password and login button")
    public void login_page_should_display_username_password_and_login_button() {
        boolean usernameVisible = driver.findElement(username).isDisplayed();
        boolean passwordVisible = driver.findElement(password).isDisplayed();
        boolean submitVisible   = driver.findElement(submitBtn).isDisplayed();

        assertTrue("Username field should be visible", usernameVisible);
        assertTrue("Password field should be visible", passwordVisible);
        assertTrue("Login button should be visible", submitVisible);
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}