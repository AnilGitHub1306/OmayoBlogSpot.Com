package test;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DateDropDown1 {

	@Test
	public void handlingOfDateDropDown() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		Reporter.log("Chrome browser is opened");

		driver.manage().window().maximize();
		Reporter.log("Chrome browser is maximized");

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		Reporter.log("Implicit wait added");

		driver.get("https://www.redbus.com/");
		Reporter.log("URL is opned in browser");

		WebElement popAlert = driver.findElement(By.xpath("//div[text()='How we use cookies']"));
		if (popAlert.isDisplayed()) {
			WebElement popAlertOkayButton = driver.findElement(By.xpath("//button[text()='Okay']"));
			popAlertOkayButton.click();
		}

		WebElement dateBox = driver.findElement(By.xpath("//div[@id='date-box']"));
		dateBox.click();

		WebElement DateYearValue = driver.findElement(By.xpath("(//div[@class='DayNavigator__IconBlock-sc-1tlckkc-2 eTppvw'])[2]"));

		String monthValue = DateYearValue.getText().split(" ")[0].trim();
		String yearValue = DateYearValue.getText().split(" ")[1].trim();

		while(!(monthValue.equals("December") && yearValue.equals("2024"))) {
			WebElement nextButton = driver.findElement(By.xpath("//div[@id='next']"));
			nextButton.click();
			
			 DateYearValue = driver.findElement(By.xpath("(//div[@class='DayNavigator__IconBlock-sc-1tlckkc-2 eTppvw'])[2]"));

			 monthValue = DateYearValue.getText().split(" ")[0].trim();
			 yearValue = DateYearValue.getText().split(" ")[1].trim();
			 
		}

	List<WebElement>  dates= driver.findElements(By.xpath("(//div[@class='DatePicker__MainBlock-sc-1x9sb82-1 gTgSRP'])[1]//span"));
		
	for(WebElement date:dates)
	{
		if(date.getText().equals("31")) {
			date.click();break;
		}
	}
	
	Thread.sleep(5);
	WebElement selectedDate= driver.findElement(By.xpath("(//div[@class='input-area']//input)[3]"));
	System.out.println(selectedDate.isDisplayed());
	System.out.println(selectedDate.getAttribute("value"));
	
	driver.close();
	}
}


