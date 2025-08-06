package seleniumautiomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class practice {

    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.get("https://magento.softwaretestingboard.com/");
        driver.manage().window().maximize();
        System.out.println("Title: " + driver.getTitle());
        
        //Clicking on Create Account button
       driver.findElement(By.xpath("//a[text()='Create an Account']")).click();
       System.out.println("Title: " + driver.getTitle());
       Thread.sleep(200);
        
        
        //Working on Create new account details by entering details
       driver.findElement(By.id("firstname")).sendKeys("siva");
       driver.findElement(By.id("lastname")).sendKeys("kumar");
       driver.findElement(By.id("email_address")).sendKeys("sivasai091@gmail.com");
       driver.findElement(By.id("password")).sendKeys("Dvssk552@");
       driver.findElement(By.id("password-confirmation")).sendKeys("Dvssk552@");
       driver.findElement(By.cssSelector("button[title='Create an Account']")).click();
        
        
        //Signout from the user 
        WebElement dropdown = driver.findElement(By.xpath("//button[@data-action='customer-menu-toggle']"));
        dropdown.click();
        Thread.sleep(100);

    
        WebElement signOut = driver.findElement(By.xpath("//a[contains(text(),'Sign Out')]"));
        signOut.click();

        Thread.sleep(300);
        System.out.println("Successfully signed out.");
        driver.quit();
        Thread.sleep(300);
        driver.quit();
        
        //sign in from the above user
        
        driver.get("https://magento.softwaretestingboard.com/");
        driver.manage().window().maximize();
        
        
        //Clicking on signin button
        WebElement signInLink = driver.findElement(By.linkText("Sign In"));
        signInLink.click();
        Thread.sleep(300);
        System.out.println("Navigated to Sign In page.");
        
        //entering credentials
        
        WebElement emailField = driver.findElement(By.id("email"));
        emailField.sendKeys("sivasai091@gmail.com");
        WebElement passwordField = driver.findElement(By.id("pass"));
        passwordField.sendKeys("Dvssk552@");

        // Click the Sign In Button
        WebElement signInButton = driver.findElement(By.id("send2"));
        signInButton.click();

        Thread.sleep(1000);
        System.out.println("Sign In process initiated.");
        
        
        
    }
}