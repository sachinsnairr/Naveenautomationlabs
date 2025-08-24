package NaveenAutomationlab;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Loginpage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
        driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("sachu1037@gmail.com");
        driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("Password@12345");
        driver.findElement(By.xpath("//div[@id='content']/div[@class='row']/div[@class='col-sm-6'][2]/div[@class='well']/form/input[@class='btn btn-primary']")).click();

	}

}
