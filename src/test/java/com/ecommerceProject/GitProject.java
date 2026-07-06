package com.ecommerceProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class GitProject {
	WebDriver driver;
	public void login() {
		driver=new EdgeDriver();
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
	public void searchProduct() throws Exception {
		//2.Search Product Page: Print Welcome
		WebElement txthead = driver.findElement(By.xpath("//a[contains(text(),' Welcome ')]"));
		String text = txthead.getText();
		System.out.println(text);
	//Enter the product nuts in search
		Actions action=new Actions(driver);
		WebElement txtsearch=driver.findElement(By.id("search"));
	    txtsearch.sendKeys("nuts");
	//Click Search Button
	    WebElement btnsearch = driver.findElement(By.xpath("//button[contains(@type,'submit')][1]"));
	    btnsearch.click();
	//3. Product Listing Page - Print Search Result - nuts
		Actions actions=new Actions(driver);
	    WebElement txtheading = driver.findElement(By.xpath("//h5[contains(text(),'Search ')]"));
	    String text2 = txtheading.getText();
	    System.out.println(text2);
	// Select 1st product name
	    WebElement btnadd1 = driver.findElement(By.xpath("//a[@class='hover1 font16 fontsemibold colorWhite bgTheme px-4 py-1 radius50 dyna_btn addBtn-18']"));
	    btnadd1.click();
	//Select 1Kg Product:
	    WebElement btnadd2 = driver.findElement(By.id("cart-24"));
	    btnadd2.click();
	    Thread.sleep(3000);
	}
	
	public static void main(String[] args) throws Exception {
		GitProject g=new GitProject();
		g.login();
		g.searchProduct();
	}

}
