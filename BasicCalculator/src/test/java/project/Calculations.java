package project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Calculations {
	WebDriver driver;
	By firstnumber=By.id("number1Field");
	By secondnumber=By.id("number2Field");
	By calculate=By.id("calculateButton");
	By selectoperation=By.id("selectOperationDropdown");
	By answer=By.id("numberAnswerField");
	By bld=By.id("selectBuild");


	@BeforeMethod
	public void launchurl() {
		driver=new ChromeDriver();
		driver.get("https://testsheepnz.github.io/BasicCalculator.html");
		
	}
	@Test(priority=1)
	public void prototypewithaddition() {
		//with addition
		driver.findElement(firstnumber).sendKeys("32");
		driver.findElement(secondnumber).sendKeys("4");
		WebElement calcu=driver.findElement(selectoperation);
		Select s=new Select(calcu);
		s.selectByIndex(0);
		driver.findElement(calculate).click();
		String act=driver.findElement(answer).getAttribute("value");
		String exp="36";
		Assert.assertEquals(act,exp);
	}
	@Test(priority=2)
	public void prototypesubtraction() {
		driver.findElement(firstnumber).sendKeys("12");
		driver.findElement(secondnumber).sendKeys("4");
		WebElement calcu=driver.findElement(selectoperation);
		Select s=new Select(calcu);
		s.selectByIndex(1);
		driver.findElement(calculate).click();
		String act=driver.findElement(answer).getAttribute("value");
		String exp="8";
		Assert.assertEquals(act,exp);
	}
	@Test(priority=3)
	public void build1_addition() {
		
		WebElement build=driver.findElement(bld);
		Select b=new Select(build);
		b.selectByIndex(1);
		driver.findElement(firstnumber).sendKeys("5");
		driver.findElement(secondnumber).sendKeys("4");
		WebElement calcu=driver.findElement(selectoperation);
		Select s=new Select(calcu);
		s.selectByIndex(0);
		driver.findElement(calculate).click();
		String act=driver.findElement(answer).getAttribute("value");
		String exp="9";
		Assert.assertEquals(act,exp);
	}
	
	@Test(priority=4)
	public void build1_subtraction() {
		
		WebElement build=driver.findElement(bld);
		Select b=new Select(build);
		b.selectByIndex(1);
		driver.findElement(firstnumber).sendKeys("10");
		driver.findElement(secondnumber).sendKeys("1");
		WebElement calcu=driver.findElement(selectoperation);
		Select s=new Select(calcu);
		s.selectByIndex(1);
		driver.findElement(calculate).click();
		String act=driver.findElement(answer).getAttribute("value");
		String exp="9";
		Assert.assertEquals(act,exp);
	}
	@Test(priority=5)
	public void build1_multiply() {
		
		WebElement build=driver.findElement(bld);
		Select b=new Select(build);
		b.selectByIndex(1);
		driver.findElement(firstnumber).sendKeys("10");
		driver.findElement(secondnumber).sendKeys("5");
		WebElement calcu=driver.findElement(selectoperation);
		Select s=new Select(calcu);
		s.selectByIndex(2);
		driver.findElement(calculate).click();
		String act=driver.findElement(answer).getAttribute("value");
		String exp="50";
		Assert.assertEquals(act,exp);
	}
	  @Test(priority=6)
      public void build1_divide() throws InterruptedException  {
		
		WebElement build=driver.findElement(bld);
		Select b=new Select(build);
		b.selectByIndex(1);
		driver.findElement(firstnumber).sendKeys("10");
		driver.findElement(secondnumber).sendKeys("4");
		WebElement calcu=driver.findElement(selectoperation);
		Select s=new Select(calcu);
		s.selectByIndex(3);
		driver.findElement(calculate).click();
		Thread.sleep(2000);
		driver.findElement(By.id("integerSelect")).click();
		
		String act=driver.findElement(answer).getAttribute("value");
		String exp="2";
		Assert.assertEquals(act,exp);
	}
	  @Test(priority=7)
      public void build1_concate() {
		
		WebElement build=driver.findElement(bld);
		Select b=new Select(build);
		b.selectByIndex(1);
		driver.findElement(firstnumber).sendKeys("10");
		driver.findElement(secondnumber).sendKeys("5");
		WebElement calcu=driver.findElement(selectoperation);
		Select s=new Select(calcu);
		s.selectByIndex(4);
		driver.findElement(calculate).click();
		String act=driver.findElement(answer).getAttribute("value");
		String exp="105";
		Assert.assertEquals(act,exp);
	}
		@Test(priority=8)
		public void build2_addition() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(2);
			driver.findElement(firstnumber).sendKeys("5");
			driver.findElement(secondnumber).sendKeys("4");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(0);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="9";
			Assert.assertEquals(act,exp);
		}
		@Test(priority=9)
		public void build2_subtraction() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(2);
			driver.findElement(firstnumber).sendKeys("15");
			driver.findElement(secondnumber).sendKeys("4");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(1);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="11";
			Assert.assertEquals(act,exp);
		}
		@Test(priority=10)
		public void build2_multy() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(2);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("4");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(2);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="40";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=11)
	      public void build2_divide() throws InterruptedException  {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(2);
			driver.findElement(firstnumber).sendKeys("21");
			driver.findElement(secondnumber).sendKeys("4");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(3);
			driver.findElement(calculate).click();
			Thread.sleep(2000);
			driver.findElement(By.id("integerSelect")).click();
			
			String act=driver.findElement(answer).getAttribute("value");
			String exp="5";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=12)
	      public void build2_concate() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(2);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(4);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="105";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=13)
			public void build3_addition() {
				
				WebElement build=driver.findElement(bld);
				Select b=new Select(build);
				b.selectByIndex(3);
				driver.findElement(firstnumber).sendKeys("5");
				driver.findElement(secondnumber).sendKeys("4");
				WebElement calcu=driver.findElement(selectoperation);
				Select s=new Select(calcu);
				s.selectByIndex(0);
				driver.findElement(calculate).click();
				String act=driver.findElement(answer).getAttribute("value");
				String exp="9";
				Assert.assertEquals(act,exp);
			}
		  @Test(priority=14)
			public void build3_subtraction() {
				
				WebElement build=driver.findElement(bld);
				Select b=new Select(build);
				b.selectByIndex(3);
				driver.findElement(firstnumber).sendKeys("15");
				driver.findElement(secondnumber).sendKeys("4");
				WebElement calcu=driver.findElement(selectoperation);
				Select s=new Select(calcu);
				s.selectByIndex(1);
				driver.findElement(calculate).click();
				String act=driver.findElement(answer).getAttribute("value");
				String exp="11";
				Assert.assertEquals(act,exp);
			}
		  @Test(priority=15)
			public void build3_multy() {
				
				WebElement build=driver.findElement(bld);
				Select b=new Select(build);
				b.selectByIndex(3);
				driver.findElement(firstnumber).sendKeys("15");
				driver.findElement(secondnumber).sendKeys("4");
				WebElement calcu=driver.findElement(selectoperation);
				Select s=new Select(calcu);
				s.selectByIndex(2);
				driver.findElement(calculate).click();
				String act=driver.findElement(answer).getAttribute("value");
				String exp="60";
				Assert.assertEquals(act,exp);
			}
		  @Test(priority=16)
	      public void build3_divide() throws InterruptedException  {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(3);
			driver.findElement(firstnumber).sendKeys("21");
			driver.findElement(secondnumber).sendKeys("4");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(3);
			driver.findElement(calculate).click();
			Thread.sleep(2000);
			driver.findElement(By.id("integerSelect")).click();
			
			String act=driver.findElement(answer).getAttribute("value");
			String exp="5";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=17)
	      public void build3_concate() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(3);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(4);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="105";
			Assert.assertEquals(act,exp);
		}
		  
		  @Test(priority=18)
	      public void build4_addition() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(4);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(0);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="15";
			Assert.assertEquals(act,exp);
		}
		  
		  @Test(priority=19)
	      public void build4_subtraction() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(4);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(1);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="5";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=20)
	      public void build4_multy() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(4);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(2);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="50";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=21)
	      public void build4_divide(){
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(4);
			driver.findElement(firstnumber).sendKeys("5");
			driver.findElement(secondnumber).sendKeys("2");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(3);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="2.5";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=22)
	      public void build4_concate(){
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(4);
			driver.findElement(firstnumber).sendKeys("5");
			driver.findElement(secondnumber).sendKeys("2");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(4);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="52";
			Assert.assertEquals(act,exp);
		}
		  
		  @Test(priority=23)
	      public void build5_addition() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(5);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(0);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="15";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=24)
	      public void build5_subtraction() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(5);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(1);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="5";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=25)
	      public void build5_multy() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(5);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(2);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="50";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=26)
	      public void build5_divide() throws InterruptedException {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(5);
			driver.findElement(firstnumber).sendKeys("5");
			driver.findElement(secondnumber).sendKeys("2");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(3);
			driver.findElement(calculate).click();
			Thread.sleep(2000);
			driver.findElement(By.id("integerSelect")).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="2";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=27)
	      public void build5_concate() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(5);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(4);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="105";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=28)
	      public void build6_addition() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(6);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(0);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="15";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=29)
	      public void build6_subtraction() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(6);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(1);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="5";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=30)
	      public void build6_multy() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(6);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(2);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="50";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=31)
	      public void build6_divide() throws InterruptedException {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(6);
			driver.findElement(firstnumber).sendKeys("5");
			driver.findElement(secondnumber).sendKeys("2");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(3);
			driver.findElement(calculate).click();
			Thread.sleep(2000);
			driver.findElement(By.id("integerSelect")).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="2";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=32)
	      public void build6_concate() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(6);
			driver.findElement(firstnumber).sendKeys("1");
			driver.findElement(secondnumber).sendKeys("50");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(4);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="150";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=33)
	      public void build7_addition() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(7);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("50");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(0);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="60";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=34)
	      public void build7_subtraction() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(7);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(1);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="5";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=35)
	      public void build7_multy() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(7);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(2);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="50";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=36)
	      public void build7_divide() throws InterruptedException {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(7);
			driver.findElement(firstnumber).sendKeys("5");
			driver.findElement(secondnumber).sendKeys("2");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(3);
			driver.findElement(calculate).click();
			Thread.sleep(2000);
			driver.findElement(By.id("integerSelect")).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="2";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=37)
	      public void build7_concate() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(7);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(4);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="105";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=38)
	      public void build8_addition() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(8);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(0);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="15";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=39)
	      public void build8_subtraction() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(8);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(1);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="5";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=40)
	      public void build8_multy() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(8);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(2);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="50";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=41)
	      public void build8_divide() throws InterruptedException {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(8);
			driver.findElement(firstnumber).sendKeys("5");
			driver.findElement(secondnumber).sendKeys("2");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(3);
			driver.findElement(calculate).click();
			Thread.sleep(2000);
			driver.findElement(By.id("integerSelect")).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="2";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=42)
	      public void build8_concate() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(8);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(4);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="105";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=43)
	      public void build9_addition() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(9);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(0);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="15";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=44)
	      public void build9_subtract() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(9);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(1);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="5";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=45)
	      public void build9_multy() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(9);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(2);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="50";
			Assert.assertEquals(act,exp);
		}
		  @Test(priority=46)
	      public void build9_divide() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(9);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(3);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="2";
			Assert.assertEquals(act,exp);
		}
		  
		  @Test(priority=47)
	      public void build9_concate() {
			
			WebElement build=driver.findElement(bld);
			Select b=new Select(build);
			b.selectByIndex(9);
			driver.findElement(firstnumber).sendKeys("10");
			driver.findElement(secondnumber).sendKeys("5");
			WebElement calcu=driver.findElement(selectoperation);
			Select s=new Select(calcu);
			s.selectByIndex(4);
			driver.findElement(calculate).click();
			String act=driver.findElement(answer).getAttribute("value");
			String exp="105";
			Assert.assertEquals(act,exp);
		}
		  
		  @AfterMethod()
		  
			public void closeurl() {		
		       driver.quit();
			}
		  
}
