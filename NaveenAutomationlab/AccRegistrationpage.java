package NaveenAutomationlab;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AccRegistrationpage {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//div[@id='content']")).click();
        driver.findElement(By.id("input-firstname")).sendKeys("Sachin");
        driver.findElement(By.id("input-lastname")).sendKeys("S");
        driver.findElement(By.id("input-email")).sendKeys("sachu1037@gmail.com");
        driver.findElement(By.id("input-telephone")).sendKeys("8075868503");
        driver.findElement(By.id("input-password")).sendKeys("Password@12345");
        driver.findElement(By.id("input-confirm")).sendKeys("Password@1234");
        Thread.sleep(1000);
        driver.findElement(By.xpath("(//div[@id='content']//label[@class='radio-inline'])[1]\r\n"+ "")).click();
        driver.findElement(By.xpath("//div[@id='content']/form[@class='form-horizontal']/div[@class='buttons']/div[@class='pull-right']/input[1]")).click();
        driver.findElement(By.xpath ("//input[@value='Continue']")).click();
        driver.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        driver.findElement(By.id("input-confirm")).clear();
        driver.findElement(By.id("input-confirm")).sendKeys("Password@12345");
        driver.findElement(By.xpath ("//input[@value='Continue']")).click();
        




    }}
   
