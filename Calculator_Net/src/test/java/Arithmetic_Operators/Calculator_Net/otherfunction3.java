package Arithmetic_Operators.Calculator_Net;

import org.openqa.selenium.By;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class otherfunction3 extends Calculator_launch {
	
	@Test
	void nth_root() throws InterruptedException {
		
		
		driver.findElement(By.xpath("//span[@onclick='r(6)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(4)']")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[4]/span[1]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(5)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(8)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(5)']")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[4]/span[1]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(9)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
	}
	
	@AfterTest
	void cube_root() throws InterruptedException {
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[4]/span[2]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(1)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(2)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(5)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[4]/span[2]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(2)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(7)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
			
	}
	
	@BeforeMethod
	void square_root() throws InterruptedException {
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[4]/span[3]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(2)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(7)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[4]/span[3]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(1)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(6)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
			
	}
	


}
