package Arithmetic_Operators.Calculator_Net;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class Math_Calculators extends Calculator_launch {
	
	
	@Test
	void links3() throws InterruptedException {
		
		driver.findElement(By.linkText("Scientific Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Fraction Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Percentage Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Random Number Generator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Triangle Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Standard Deviation Calculator")).click();
		driver.navigate().back();
		
			
	}

}
