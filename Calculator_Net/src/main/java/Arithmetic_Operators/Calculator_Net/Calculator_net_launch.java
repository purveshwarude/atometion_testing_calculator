package Arithmetic_Operators.Calculator_Net;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

public class Calculator_net_launch {
	
	ChromeDriver driver;
	
	void launch() {
		driver=new ChromeDriver();
		driver.get("https://www.calculator.net/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	}

}
