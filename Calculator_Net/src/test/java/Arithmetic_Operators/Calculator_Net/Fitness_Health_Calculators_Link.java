package Arithmetic_Operators.Calculator_Net;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class Fitness_Health_Calculators_Link extends Calculator_launch{
	
	
	@Test
	void links2() throws InterruptedException {
		
		driver.findElement(By.linkText("BMI Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Calorie Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Body Fat Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("BMR Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Ideal Weight Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Pace Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Pregnancy Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Pregnancy Conception Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Due Date Calculator")).click();
		driver.navigate().back();
		
	}

}
