package Arithmetic_Operators.Calculator_Net;

import org.openqa.selenium.By;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class log_function extends Calculator_launch {
	
	@Test
	void logfirst() throws InterruptedException {
		
		//log(1)
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[4]/span[5]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(1)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		//log(2)
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[4]/span[5]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(2)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		
		//log(3)
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[4]/span[5]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(3)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		
		//log(4)
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[4]/span[5]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(4)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		//log(5)
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[4]/span[5]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(5)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		
		
	}

	
	@AfterTest
	void logsecond() throws InterruptedException {
		
		//log(6)
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[4]/span[5]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(6)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		//log(7)
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[4]/span[5]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(7)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		//log(8)
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[4]/span[5]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(8)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		
		//log(9)
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[4]/span[5]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(9)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
			
	}
}
