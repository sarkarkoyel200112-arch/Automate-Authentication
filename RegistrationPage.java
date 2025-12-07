package authentication;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegistrationPage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		
		driver.findElement(By.linkText("My Account")).click();
		driver.findElement(By.linkText("Register")).click();
		
		driver.findElement(By.cssSelector("input[name='firstname']")).sendKeys("Koyel");
		driver.findElement(By.cssSelector("input[name='lastname']")).sendKeys("Sarkar");
		driver.findElement(By.cssSelector("input[name='email']")).sendKeys("koyels229@gmail.com");
		driver.findElement(By.cssSelector("input[name='telephone']")).sendKeys("9713687191");
		driver.findElement(By.cssSelector("input[name='password']")).sendKeys("Ks_6arkar");
		driver.findElement(By.cssSelector("input[name='confirm']")).sendKeys("Ks_6arkar");
		
		driver.findElement(By.cssSelector("input[name='newsletter'][value='1']")).click();
		
		driver.findElement(By.cssSelector("input[name='agree'][value='1']")).click();
		
		driver.findElement(By.cssSelector("input[value='Continue']")).click();
		
		driver.quit();
	}

}
