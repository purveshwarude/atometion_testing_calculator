package Arithmetic_Operators.Calculator_Net;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class otherfunction5 extends Calculator_launch{
	
	
	@Test
	void factorial() throws InterruptedException {
		
		driver.findElement(By.xpath("//span[@onclick='r(4)']")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[5]/span[5]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(7)']")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[5]/span[5]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
	}
	
	@Test
	void equalto() throws InterruptedException {
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(7)']")).click();
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[4]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
	}
}
