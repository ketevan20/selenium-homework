import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;

public class CommandsTest {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("http://the-internet.herokuapp.com/dynamic_controls");



        driver.findElement(By.xpath("//*[@id=\"input-example\"]/button")).click();



        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"input-example\"]/input")));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("message")));
        System.out.println("Input field enabled and text visible");

        wait.until(ExpectedConditions.textToBe(By.xpath("//*[@id=\"input-example\"]/button"), "Disable"));
        System.out.println("Button text changed successfully");

        driver.findElement(By.xpath("//*[@id=\"input-example\"]/input")).sendKeys("Bootcamp");
        driver.findElement(By.xpath("//*[@id=\"input-example\"]/input")).clear();

        driver.navigate().to("http://the-internet.herokuapp.com/drag_and_drop");

        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("column-a")));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("column-b")));

        if( driver.findElement(By.id("column-a")).getLocation().getY() == driver.findElement(By.id("column-b")).getLocation().getY() ) {
            System.out.println("Columns A and B aligned successfully");
        }

        driver.quit();
    }


}
