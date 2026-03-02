package Arithmetic_Operators.Calculator_Net;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class Financial_Calculators_Link extends Calculator_launch{
	
	@Test
	void links1() throws InterruptedException {
		
		driver.findElement(By.linkText("Mortgage Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Loan Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Auto Loan Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Interest Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Payment Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Retirement Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Amortization Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Investment Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Inflation Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Finance Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Income Tax Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Compound Interest Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Salary Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Interest Rate Calculator")).click();
		driver.navigate().back();
		
		Thread.sleep(1000);
		driver.findElement(By.linkText("Sales Tax Calculator")).click();
		driver.navigate().back();
		
		driver.close();
		
	}

}
