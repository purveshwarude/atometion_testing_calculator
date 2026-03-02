package Arithmetic_Operators.Calculator_Net;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class otherfunction2 extends Calculator_launch {
	
	@Test(priority=2)
	void e_any_power() throws InterruptedException {
		
		//e^x
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[3]/span[4]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(2)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[3]/span[4]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(3)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[3]/span[4]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(4)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[3]/span[4]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(6)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		driver.close();
	}
	
	
	@Test(priority=1)
	void ten_any_power() throws InterruptedException {
		
		//10^x
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[3]/span[5]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(6)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		
		
	}
	

}
