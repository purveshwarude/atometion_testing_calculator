package Arithmetic_Operators.Calculator_Net;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class otherfunction4 extends Calculator_launch {
	
	@Test(priority=2)
	void natural_log() throws InterruptedException {
		
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[4]/span[4]")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[2]/span[5]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[4]/span[4]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(4)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
	}
	
	@Test(priority=4)
	void log() throws InterruptedException {
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[4]/span[5]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(7)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[4]/span[5]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(9)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
			
	}
	
	@Test(priority=3)
	void round_bracket() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[5]/span[1]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(7)']")).click();
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[1]/span[4]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(7)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
	}
	
	
	@Test(priority=5)
	void one_by_x() throws InterruptedException {
		
		driver.findElement(By.xpath("//span[@onclick='r(7)']")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[5]/span[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(7)']")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[5]/span[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
	}
	
	@Test(priority=1)
	void percentage() throws InterruptedException {
		
		Thread.sleep(1000);;
		driver.findElement(By.xpath("//span[@onclick='r(7)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(5)']")).click();
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[5]/span[4]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
	}

}
