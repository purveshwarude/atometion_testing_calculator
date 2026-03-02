package Arithmetic_Operators.Calculator_Net;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class create_account extends Calculator_launch {
	
	@Test
	void account() {
		
		driver.findElement(By.linkText("sign in")).click();
		driver.findElement(By.name("signinForm"));
		
		driver.findElement(By.linkText("Create a free account")).click();
		
		driver.findElement(By.name("name")).sendKeys("sakshi");
		driver.findElement(By.name("email")).sendKeys("sakshi@gmail.com");
		
		driver.findElement(By.name("password")).sendKeys("1234sakshi");
		driver.findElement(By.name("password2")).sendKeys("1234sakshi");
		
		driver.findElement(By.name("code")).sendKeys("mdk2rf");
		
		driver.findElement(By.name("agreeterm")).click();
		
		//driver.findElement(By.name("submit")).click();
		driver.findElement(By.name("reset")).click();
		
	}

}
