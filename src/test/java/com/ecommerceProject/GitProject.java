package com.ecommerceProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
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

	public void myCart() throws Exception {
		//My cart Page - Print My Cart
	    String cartText = driver.findElement(By.xpath("//h5[text()='My Cart']")).getText();
	    System.out.println(cartText);
	//Print Address
	    WebElement txtaddress = driver.findElement(By.xpath("//p[text()='12 Meenambakkam, Chennai, India (600027)']"));
	    String text4 = txtaddress.getText();
	    System.out.println("Address:" +text4);
	    Thread.sleep(3000);
	//Entering address details
	    WebElement btnaddress = driver.findElement(By.xpath("//div[contains(@data-toggle,'modal')]"));
	    btnaddress.click();
	//Entering details
	    WebElement txtname = driver.findElement(By.id("address_type"));
	    Select s1=new Select(txtname);
	    s1.selectByVisibleText("Home");
	    
	    WebElement textname = driver.findElement(By.name("first_name"));
	    textname.sendKeys("Santhi");
	    WebElement textlast = driver.findElement(By.name("last_name"));
	    textlast.sendKeys("Priya");
	    WebElement textmobile = driver.findElement(By.name("mobile"));
	    textmobile.sendKeys("9940423094");
	    WebElement texthousenumber = driver.findElement(By.name("apartment"));
	    texthousenumber.sendKeys("No:12");
	    WebElement textaddress = driver.findElement(By.name("address"));
	    textaddress.sendKeys("Meenambakkam");
	    WebElement textcountry = driver.findElement(By.name("country"));
	    Select s2=new Select(textcountry);
	    s2.selectByVisibleText("India");
	    Thread.sleep(3000);
	    WebElement txtstate = driver.findElement(By.name("state"));
	    Select select2=new Select(txtstate);
	    select2.selectByVisibleText("Tamil Nadu");
	    WebElement txtcity = driver.findElement(By.name("city"));
	    Select select3=new Select(txtcity);
	    select3.selectByVisibleText("Chennai");
	    Thread.sleep(3000);
	    WebElement txtzip = driver.findElement(By.name("zipcode"));
	    txtzip.sendKeys("600027");    
	    WebElement btnsave = driver.findElement(By.xpath("//button[contains(@class,'saveAddress ')]"));
	    btnsave.click();   
	    
	 // Add Payment
	    Thread.sleep(3000);
	    WebElement txtpayment=driver.findElement(By.id("payment_type")); 
	    Select s=new Select(txtpayment);
	    s.selectByVisibleText("Debit Card");
	//Locator for Visa button
		JavascriptExecutor js=(JavascriptExecutor)driver;
		WebElement btnvisa = driver.findElement(By.id("visa_card"));
		js.executeScript("arguments[0].click()", btnvisa);    
	    Thread.sleep(3000);
	//Enter card number
	    WebElement txtcardnumber = driver.findElement(By.name("card_no"));
	    txtcardnumber.sendKeys("5555555555552222");
	    WebElement txtMonth = driver.findElement(By.xpath("//option[text()=' January ']"));
	    txtMonth.click();
	    WebElement txtyear = driver.findElement(By.id("year"));
	    txtyear.sendKeys("2026");
	    WebElement txtcvv = driver.findElement(By.name("cvv"));
	    txtcvv.sendKeys("123");
	//Place order
	    WebElement btnplaceorder = driver.findElement(By.id("placeOrder"));
	    btnplaceorder.click();
	//Relogin
	    WebElement txtemail1 = driver.findElement(By.id("email"));
	    txtemail1.sendKeys("santhipriyasenthil6@gmail.com");
	//Re-Entering Password:
	  	WebElement txtpass1 = driver.findElement(By.name("pass"));
	  	txtpass1.sendKeys("Priya30!"); 
	//Click login Button for re-login:
	  	WebElement btnlogin1 = driver.findElement(By.xpath("//button[@value='login']"));
	  	btnlogin1.click();    
	//Click Welcome
		WebElement txthead1 = driver.findElement(By.xpath("//a[contains(text(),' Welcome ')]"));
		txthead1.click();
	//Click My Account
		WebElement btnMyAccount = driver.findElement(By.xpath("//a[text()='My Account']"));
		btnMyAccount.click();
	//Click Orders	
		WebElement btnorders = driver.findElement(By.xpath("//a[text()='orders']"));
		btnorders.click();
		Thread.sleep(3000);
	//Print Order No:
		WebElement txtorder = driver.findElement(By.xpath("//p[text()='Order No :']"));
		String text5 = txtorder.getText();
		System.out.println(text5);       
	    //driver.quit();
	}
		
	public static void main(String[] args) throws Exception {
		GitProject g=new GitProject();
		g.login();
		g.searchProduct();
		g.myCart();

	}

}
