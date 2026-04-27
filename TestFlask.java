import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestFlask {
    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        driver.get("http://localhost:5000");

        // Test Case 1: Empty form submission
        driver.findElement(By.cssSelector("input[type='submit']")).click();
        String result1 = driver.getPageSource();
        System.out.println("Test 1: " + (result1.contains("Error") ? "Passed" : "Failed"));

        driver.get("http://localhost:5000");

        // Test Case 2: Valid input
        driver.findElement(By.name("name")).sendKeys("Vijay");
        driver.findElement(By.name("email")).sendKeys("vijay@test.com");
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        String result2 = driver.getPageSource();
        System.out.println("Test 2: " + (result2.contains("Successful") ? "Passed" : "Failed"));

        driver.quit();
    }
}

