package NaveenAutomationlab;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Homepage {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
        driver.get("https://naveenautomationlabs.com/opencart/index.php?route=common/home");
        driver.manage().window().maximize();
        driver.executeScript("window.scrollBy(0, 500);");
        driver.findElement(By.xpath("(//img[@title='iPhone'])[1]")).click();
        driver.findElement(By.xpath("//input[@id='input-quantity']")).sendKeys("5");
        driver.findElement(By.xpath("//button[@id='button-cart']")).click();
        WebElement searchbar= driver.findElement(By.xpath("//input[@placeholder='Search']"));
        searchbar.sendKeys("Mac");
        WebElement search=driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']"));
        search.click();
        driver.executeScript("window.scrollBy(0, 600);");
        WebElement imac=driver.findElement(By.xpath("//img[@title='iMac']"));
        imac.click();
        driver.executeScript("window.scrollBy(0, 500);");
        WebElement quantity=driver.findElement(By.xpath("//input[@id='input-quantity']"));
        quantity.clear();
        quantity.sendKeys("5");
Thread.sleep(3000);
        driver.findElement(By.xpath("//button[@id='button-cart']")).click();
        Thread.sleep(3000);

         WebElement Gotocart=driver.findElement(By.xpath("//a[@title='Shopping Cart']//i[@class='fa fa-shopping-cart']"));
         Gotocart.click();
         Thread.sleep(3000);

WebElement delete=driver.findElement(By.xpath("//button[@class='btn btn-danger']"));
delete.click();
driver.executeScript("window.scrollBy(0, 500);");
Thread.sleep(3000);

WebElement checkout=driver.findElement(By.xpath("//a[@class='btn btn-primary']"));
checkout.click();

        
	}

}
