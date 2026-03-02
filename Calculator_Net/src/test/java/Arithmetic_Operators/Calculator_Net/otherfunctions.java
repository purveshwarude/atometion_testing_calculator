package Arithmetic_Operators.Calculator_Net;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class otherfunctions extends Calculator_launch {
	
	
	@Test(priority=2)
	void anypower() throws InterruptedException{
		
		//x^y
		driver.findElement(By.xpath("//span[@onclick='r(2)']")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[3]/span[1]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(6)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(3)']")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[3]/span[1]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(5)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
			
	}
	
	@Test(priority=1)
	void cube() throws InterruptedException {
		
		//cube of number
		driver.findElement(By.xpath("//span[@onclick='r(1)']")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[3]/span[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(2)']")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[3]/span[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(3)']")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[3]/span[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(4)']")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[3]/span[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(5)']")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[3]/span[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(6)']")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[3]/span[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(7)']")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[3]/span[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(8)']")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[3]/span[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(9)']")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[3]/span[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(1)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(0)']")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[3]/span[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
	}

}
