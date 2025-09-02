package gopal;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
 

public class toi {

	@Test 
	public void registerShopify() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Windows 10\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.shopify.com/in");
		driver.findElement(By.xpath("/html/body/div[2]/header/div[1]/div/div[2]/ul[2]/li[1]/a")).click();
		driver.findElement(By.xpath("//*[@id=\"body-content\"]/div[2]/div/div[3]/div/div/div/div[3]/div/div[3]/a[1]/div")).click();
		WebElement emailField = driver.findElement(By.xpath("//*[@id=\"account_email\"]"));
		emailField.sendKeys("kvinoth391999@gamil.com");
		WebElement paswordFiled = driver.findElement(By.xpath("//*[@id=\"account_password\"]"));
		paswordFiled.sendKeys("vinoth643@+");
		 WebElement loginButton = driver.findElement(By.xpath("//span[@class='content']"));
		
         loginButton.click();
         Thread.sleep(300);
}}