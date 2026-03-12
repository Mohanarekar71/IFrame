package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Multiple_page {
    public static void main(String[] args) throws InterruptedException {
    	ChromeDriver driver  =  new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='Multiple iframe']")).click();
		Thread.sleep(1000);
		WebElement multiple_page = driver.findElement(By.xpath("//div[@class='px-8 pt-8 rounded-xl ']/section/div[1]/iframe"));
		Thread.sleep(2000);
		driver.switchTo().frame(multiple_page);
		Thread.sleep(2000);
		driver.findElement(By.id("email")).sendKeys("Admin@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Admin@1234");
		driver.findElement(By.id("confirm-password")).sendKeys("Admin@1234");
		driver.findElement(By.id("submitButton")).click();
		
		driver.switchTo().parentFrame();
		Thread.sleep(2000);
		WebElement multiple_page1 = driver.findElement(By.xpath("//div[@class='px-8 pt-8 rounded-xl ']/section/div[2]/iframe"));
		Thread.sleep(2000);
		driver.switchTo().frame(multiple_page1);
		Thread.sleep(2000);
		driver.findElement(By.id("username")).sendKeys("mohan arekar");
		Thread.sleep(2000);
		driver.findElement(By.id("password")).sendKeys("Mohan@123");
		Thread.sleep(1000);
		driver.findElement(By.id("submitButton")).click();
	}
}
