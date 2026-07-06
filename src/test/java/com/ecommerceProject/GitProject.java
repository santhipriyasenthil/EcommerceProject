package com.ecommerceProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class GitProject {
	public void login() {
		WebDriver driver=new EdgeDriver();
		//1.Login Page:
		driver.get("https://www.omrbranch.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	//Entering Email ID:
		WebElement txtemail = driver.findElement(By.name("email"));
		txtemail.sendKeys("santhipriyasenthil6@gmail.com");
	//Entering Password:
		WebElement txtpass = driver.findElement(By.name("pass"));
		txtpass.sendKeys("Priya30!");
	//Click login Button:
		WebElement btnlogin = driver.findElement(By.xpath("//button[@value='login']"));
		btnlogin.click();
	}
	
	public static void main(String[] args) {
		GitProject g=new GitProject();
		g.login();
	}

}
