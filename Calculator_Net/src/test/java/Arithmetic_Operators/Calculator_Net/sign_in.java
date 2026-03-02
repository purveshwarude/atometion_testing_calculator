package Arithmetic_Operators.Calculator_Net;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class sign_in extends Calculator_launch {
	
	
	@Test
	void signin() {
		
		driver.findElement(By.linkText("sign in")).click();
		driver.findElement(By.name("signinForm"));
		driver.findElement(By.name("email")).sendKeys("sakshi@gmail.com");
		driver.findElement(By.name("password")).sendKeys("1234sakshi");
		driver.findElement(By.name("rememberme")).click();
		
		driver.findElement(By.name("submit")).click();
		//driver.findElement(By.name("reset")).click();
		
		driver.findElement(By.linkText("Sign out")).click();
		
	}
	
	@Test
	void forgot_password() throws InterruptedException {
		driver.findElement(By.linkText("sign in")).click();
		driver.findElement(By.name("signinForm"));
		driver.findElement(By.linkText("Forget password?")).click();
		
		driver.findElement(By.name("email")).sendKeys("sakshi@gmail.com");
		Thread.sleep(10000);
		
		driver.findElement(By.name("submit")).click();
		
		driver.navigate().back();
		driver.findElement(By.name("reset")).click();
	}

}
