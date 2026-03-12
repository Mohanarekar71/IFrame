package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedWithMultiple {
     public static void main(String[] args) throws InterruptedException {
    	 ChromeDriver driver  =  new ChromeDriver();
 		driver.manage().window().maximize();
 		Thread.sleep(1000);
 		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
 		Thread.sleep(1000);
 		driver.findElement(By.xpath("//a[text()='Nested with Multiple iframe']")).click();
 		Thread.sleep(2000);
 		WebElement first = driver.findElement(By.xpath("//div[@class='px-8 pt-8 rounded-xl ']/iframe"));
 		driver.switchTo().frame(first);
 		Thread.sleep(2000);
// 		driver.switchTo().parentFrame();
// 		Thread.sleep(2000);
 		WebElement second = driver.findElement(By.xpath("//div[@class='form_container']/iframe"));
 		driver.switchTo().frame(second);
 		Thread.sleep(2000);
// 		driver.switchTo().parentFrame();
// 		Thread.sleep(1000);
 		WebElement Third = driver.findElement(By.xpath("//div[@class='form-group']/iframe[1]"));
    	driver.switchTo().frame(Third);
    	Thread.sleep(1000);
    	driver.findElement(By.id("email")).sendKeys("Admin@gmail.com");
        driver.switchTo().parentFrame();
        Thread.sleep(2000);
    	WebElement Third1 = driver.findElement(By.xpath("//div[@class='form-group'][2]/iframe"));
    	driver.switchTo().frame(Third1);
    	driver.findElement(By.id("password")).sendKeys("Admin@1234");
    	driver.switchTo().parentFrame();
    	WebElement Third2 = driver.findElement(By.xpath("//div[@class='form-group'][3]/iframe"));
    	driver.switchTo().frame(Third2);
    	driver.findElement(By.id("confirm")).sendKeys("Admin@1234");
    	driver.switchTo().parentFrame();
    	
    	WebElement Third3 = driver.findElement(By.xpath("//div[@class='form-group'][4]/iframe"));
    	driver.switchTo().frame(Third3);
    	driver.findElement(By.id("submitButton")).click();
    	driver.switchTo().parentFrame();
	}
}
