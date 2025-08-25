package NaveenAutomationlab;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class aboutuscontactuspage {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
        driver.get("https://naveenautomationlabs.com/opencart/index.php?route=common/home");
        driver.manage().window().maximize();
        driver.executeScript("window.scrollTo(0,680);");
        Thread.sleep(4000);
        
        WebElement Aboutus=driver.findElement(By.xpath("//a[normalize-space()='About Us']"));
        Aboutus.click();
        Thread.sleep(4000);
        
        driver.executeScript("window.scrollTo(0,680);");
        Thread.sleep(4000);

        WebElement Contactus=driver.findElement(By.xpath("//a[normalize-space()='Contact Us']"));
        Contactus.click();
        
        driver.executeScript("window.scrollTo(0,640);");

        Thread.sleep(4000);

        WebElement name=driver.findElement(By.xpath("//input[@id='input-name']"));
        name.sendKeys("Sachin");
        
        Thread.sleep(4000);
        WebElement mail=driver.findElement(By.xpath("//input[@id='input-email']"));
        		mail.sendKeys("sachu1037@gmail.com");
                Thread.sleep(4000);
                
                WebElement enquiry=driver.findElement(By.xpath("//textarea[@id='input-enquiry']"));
                enquiry.sendKeys("This is a testing message");
                Thread.sleep(4000);
       WebElement Submiit=driver.findElement(By.xpath(" //input[@value='Submit']"));
       Submiit.click();
 //WebElement title=driver.findElement(By.xpath("//img[@title='naveenopencart']"));
 //title.click();
 //Thread.sleep(4000);
 driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

Thread.sleep(4000);


driver.manage().window().maximize();
driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("sachu1037@gmail.com");
driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("Password@12345");
driver.findElement(By.xpath("//div[@id='content']/div[@class='row']/div[@class='col-sm-6'][2]/div[@class='well']/form/input[@class='btn btn-primary']")).click();
driver.findElement(By.xpath("//a[@title='My Account']")).click();
Thread.sleep(4000);
driver.findElement(By.xpath("//a[normalize-space()='Logout']")).click();

	}

}
