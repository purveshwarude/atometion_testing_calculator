package Arithmetic_Operators.Calculator_Net;

import org.openqa.selenium.By;

public class Operators extends Calculator_net_launch {
	
	void addition() throws InterruptedException {
		
		driver.findElement(By.xpath("//span[@onclick='r(5)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[1]/span[4]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(4)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
		}
	
	void substraction() throws InterruptedException {
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(7)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(7)']")).click();
		
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[2]/span[4]")).click();
		
		driver.findElement(By.xpath("//span[@onclick='r(3)']")).click();
		driver.findElement(By.xpath("//span[@onclick='r(4)']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
	}
	
	void multiplication() throws InterruptedException {
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(7)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[3]/span[4]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(5)']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
	}
	
	void division() throws InterruptedException {
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(9)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[4]/span[4]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@onclick='r(3)']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//*[@id=\"sciout\"]/tbody/tr[2]/td[2]/div/div[5]/span[3]")).click();
	}
	
	
public static void main(String[] args) throws InterruptedException {
	Operators ob=new Operators();
	ob.launch();
	ob.addition();
	ob.substraction();
	ob.multiplication();
	ob.division();
}
}
