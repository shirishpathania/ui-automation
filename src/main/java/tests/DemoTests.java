package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DemoTests {

    WebDriver driver = new ChromeDriver();
    WebElement loginButton = driver.findElement(By.xpath("//input[@id='login-button']"));
    WebElement userName = driver.findElement(By.xpath("//input[@id='user-name']"));
    WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
    WebElement homePage = driver.findElement(By.xpath("//span[contains(text(), 'Products')]"));
    WebElement loginPageErrorMessage = driver.findElement(By.xpath("//h3[contains(text(), 'Username and password do not match any user in this service')]"));


    @BeforeTest
    public void navigateToLoginPage() {

        System.out.println("Before Test Method executed");

        driver.manage().window().maximize();

        // Action
        driver.navigate().to("https://www.saucedemo.com/");

        // Assertion
        Assert.assertTrue(loginButton.isDisplayed(), "Navigation failed, user is not on the login page");
    }

    @Test
    public void validLoginTest() {

        System.out.println("validLoginTest Method executed");


        userName.sendKeys("standard_user");
        password.sendKeys("secret_sauce");
        loginButton.click();
        Assert.assertEquals(homePage.getText(), "Products", "Login failed, user is not authorised");

    }

    @Test
    public void invalidLoginTest() {

        System.out.println("invalidLoginTest Method executed");


        userName.sendKeys("standard_user");
        password.sendKeys("secret_sauce");
        loginButton.click();
        Assert.assertEquals(loginPageErrorMessage.getText(), "Username and password do not match any user in this service", "Login was successful for an unauthorised user");

    }


    @AfterTest
    public void tearDown() {
        System.out.println("tearDown Method executed");


        // Tear down
        driver.quit();
    }
}
