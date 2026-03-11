import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PracticePage {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		
		WebDriver driver = new ChromeDriver();
		
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.findElement(By.xpath("//input[@value='radio1']")).click();
		
		List<WebElement> autosuggestion=driver.findElements(By.xpath("//input[@id='autocomplete']"));
		
		
		for(WebElement e:autosuggestion) {
			e.sendKeys("india");
			System.out.println("options = "+e.getSize());
			if(e.getText().equals("india")) {
				
				e.click();
				break;
			}
			
		}
		
		
		
		WebElement dropdown=driver.findElement(By.cssSelector("#dropdown-class-example"));
		
		Select value=new Select(dropdown);
		
		List<WebElement> list=value.getOptions();
		
		for(WebElement options:list) {
			
			System.out.println("Options = "+options.getText());
		}
		
		value.selectByIndex(1);
		value.selectByVisibleText("Option2");
		
		
		List<WebElement> checkboxs=driver.findElements(By.xpath("//input[@type='checkbox']"));
		
		for(WebElement checkbox:checkboxs) {
			
			checkbox.click();
			
			
			//window handles
			
			WebElement windowhandles=driver.findElement(By.xpath("//*[contains(text(),'Open Window')]"));
			
			windowhandles.click();
			Set<String> window=driver.getWindowHandles();
			List<String> IDs=new ArrayList(window);
			
			String parentID=IDs.get(0);
			String childID=IDs.get(1);
			
			
			driver.switchTo().window(childID);
			driver.manage().window().maximize();
			System.out.println(driver.getTitle());
			
			driver.switchTo().window(parentID);
			
			
			
			driver.findElement(By.xpath("//input[@id='name']")).sendKeys("hemanth");
			
			driver.findElement(By.xpath("//input[@id='alertbtn']")).click();
			
			Thread.sleep(3000);
			driver.switchTo().alert().accept();
			
			
			TakesScreenshot ts=(TakesScreenshot)driver;
			
			File src=ts.getScreenshotAs(OutputType.FILE);
			File trg=new File(".\\Screenshots\\first.png");
			FileUtils.copyFile(src,trg);
			
			
			
			
			
			
			
			driver.close();
			
			
			
			
			
			
			
			
			
		}
		
		
		

	}

}
