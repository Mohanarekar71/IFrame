package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dream11 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://www.dream11.com/");
//		passed index  
//		driver.switchTo().frame(0);
//		passed string its slower in indexing
//		driver.switchTo().frame("send-sms-iframe");
//		passed web element
		WebElement name = driver.findElement(By.xpath("//iframe[@class='send-sms-iframe']"));
		driver.switchTo().frame(name);
		driver.findElement(By.xpath("//div[@class='txtField']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("regEmail")).sendKeys("9359225094");
		Thread.sleep(1000);
		driver.switchTo().parentFrame();
		driver.findElement(By.id("hamburger")).click();
	}
}
