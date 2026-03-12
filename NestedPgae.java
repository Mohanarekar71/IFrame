package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedPgae {
   public static void main(String[] args) throws InterruptedException {
	   ChromeDriver driver  =  new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='Nested iframe']")).click();
		Thread.sleep(2000);
		WebElement first = driver.findElement(By.xpath("//div[@class='px-8 pt-8 rounded-xl ']/iframe"));
		driver.switchTo().frame(first);
		Thread.sleep(1000);
		WebElement nested_page = driver.findElement(By.xpath("//div[@class='frame-content']/section/div[2]/iframe"));
		Thread.sleep(5000);
		driver.switchTo().frame(nested_page);
		Thread.sleep(4000);
		System.out.println("I am nested page");
		driver.findElement(By.id("email")).sendKeys("Admin@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.id("password")).sendKeys("Admin@1234");
		Thread.sleep(1000);
		driver.findElement(By.id("confirm-password")).sendKeys("Admin@1234");
		driver.findElement(By.id("submitButton")).click();
		Thread.sleep(1000);
}
}
