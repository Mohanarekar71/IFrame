package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedIframe {
    public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver  =  new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://demo.automationtesting.in/Frames.html");
		Thread.sleep(1000);
		driver.findElement(By.linkText("Iframe with in an Iframe")).click();
		Thread.sleep(1000);
		
//		switching to embedded page
		
		WebElement embbed_page = driver.findElement(By.xpath("//div[@id='Multiple']/iframe"));
		driver.switchTo().frame(embbed_page);
		System.out.println("I am In embedded Page...............");
		Thread.sleep(1000);
		
//		switching to the nested page
		
		
		
		WebElement nested_iframe = driver.findElement(By.xpath("//div[@class='iframe-container']/iframe"));
		
		driver.switchTo().frame(nested_iframe);
		System.out.println("Iam in nested Page.................!!");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Mohan arekar");
	}
}
