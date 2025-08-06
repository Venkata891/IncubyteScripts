package seleniumautiomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class practice2 {

	public static void main(String[] args) throws InterruptedException {
//sign in from the above user
		 WebDriver driver = new ChromeDriver();
        driver.get("https://magento.softwaretestingboard.com/");
        driver.manage().window().maximize();
        
        
        //Clicking on signin button
        WebElement signInLink = driver.findElement(By.linkText("Sign In"));
        signInLink.click();
        Thread.sleep(300);
        System.out.println("Navigated to Sign In page.");
        
        //entering credentials
        
        WebElement emailField = driver.findElement(By.id("email"));
        emailField.sendKeys("your_email@example.com");
        WebElement passwordField = driver.findElement(By.id("pass"));
        passwordField.sendKeys("YourPassword123");

        // Click the Sign In Button
        WebElement signInButton = driver.findElement(By.id("send2"));
        signInButton.click();

        Thread.sleep(1000);
        System.out.println("Sign In process initiated.");

	}

}
