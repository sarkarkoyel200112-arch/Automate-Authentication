package authentication;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		
		driver.findElement(By.linkText("My Account")).click();
		driver.findElement(By.linkText("Login")).click();
		
		driver.findElement(By.cssSelector("input[name='email']")).sendKeys("koyels229@gmail.com");
		driver.findElement(By.cssSelector("input[name='password']")).sendKeys("Ks_6arkar");
		
		driver.findElement(By.cssSelector("input[value='Login']")).click();
		
		driver.findElement(By.linkText("Logout")).click();
		
		driver.quit();
		
		


	}

}
