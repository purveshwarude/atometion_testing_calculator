package Arithmetic_Operators.Calculator_Net;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class trignometric extends Calculator_launch {
	
	@Test(priority=2)
	void sin() throws InterruptedException {
		
		//sin(30)
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[1]/span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(3)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(0)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		//sin(45)
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[1]/span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(4)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(5)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		
		//sin(60)
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[1]/span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(6)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(0)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		
		//sin(90)
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[1]/span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(9)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(0)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		
		
		//sin inverse(0.5)
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[2]/span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(0)']")).click();
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[4]/span[2]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(5)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
				
	}
	
	
	@Test(priority=1)
	void cos() throws InterruptedException {
		
		//cos(30)
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[1]/span[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(3)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(0)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		//cos(45)
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[1]/span[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(4)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(5)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		//cos(60)
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[1]/span[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(6)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(0)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		//cos(90)
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[1]/span[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(9)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(0)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		
		//cos inverse(0.707)
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[2]/span[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(0)']")).click();
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[4]/span[2]")).click();
		driver.findElement(By.xpath("//span[@onclick='r(7)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(0)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(7)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
						
	}
	
	
	@Test(priority=3)
	void tan() throws InterruptedException {
		
		//tan(30)
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[1]/span[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(3)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(0)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		//tan(45)
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[1]/span[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(4)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(5)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		//tan(60)
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[1]/span[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(6)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(0)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		//tan(90)
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[1]/span[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(9)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(0)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		
		
		//tan inverse (30)
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"homefunbtn\"]/div[2]/span[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(3)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(0)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
						
	}

}
