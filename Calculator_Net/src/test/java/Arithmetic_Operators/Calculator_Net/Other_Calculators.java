package Arithmetic_Operators.Calculator_Net;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class Other_Calculators extends Calculator_launch {
	
	
	@Test
	void links4() throws InterruptedException {
		
		driver.findElement(By.linkText("Age Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Date Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Time Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Hours Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("GPA Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Grade Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Concrete Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Subnet Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Password Generator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Conversion Calculator")).click();
		driver.navigate().back();
	}

}
