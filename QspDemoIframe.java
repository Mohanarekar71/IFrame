package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class QspDemoIframe {
     public static void main(String[] args) throws InterruptedException {
    			ChromeDriver driver  =  new ChromeDriver();
    			driver.manage().window().maximize();
    			Thread.sleep(1000);
    			driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
    			Thread.sleep(1000);
    			driver.findElement(By.xpath("//a[text()='Default']")).click();
    			WebElement default_page = driver.findElement(By.xpath("//div[@class='px-8 pt-8 rounded-xl']/iframe"));
    			driver.switchTo().frame(default_page);
    			System.out.println("default page");
    			driver.findElement(By.id("username")).sendKeys("mohan arekar");
    			driver.findElement(By.id("password")).sendKeys("Mohan@123");
    			driver.findElement(By.id("submitButton")).click();
    			Thread.sleep(3000);
    			
    			
	}
}
