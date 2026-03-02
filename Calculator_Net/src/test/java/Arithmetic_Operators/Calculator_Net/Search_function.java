package Arithmetic_Operators.Calculator_Net;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class Search_function extends Calculator_launch{
	
	
	@Test
	void Search() throws InterruptedException {
		
		driver.findElement(By.id("calcSearchTerm")).sendKeys("age calculator");
		driver.findElement(By.linkText("Age Calculator")).click();
		Thread.sleep(1000);
		
		driver.navigate().back();
		driver.close();
	}

}
