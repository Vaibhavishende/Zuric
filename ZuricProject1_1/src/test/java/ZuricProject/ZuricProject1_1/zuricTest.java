package ZuricProject.ZuricProject1_1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class zuricTest{

	WebDriverWait wait;
	 WebDriver driver = new ChromeDriver();

	@BeforeTest
	 public void setup()
	   
	 {
		 driver.get("https://app.freely.me/quote/us/state-of-residence");
         driver.manage().window().maximize();
	 }
	
	//Selection of dropdown state
	@Test(priority = 1)
    public void selectState() 
	{
		// 2. Identify the dropdown 
	   wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement stateDropdown = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//*[(@placeholder='Select your state')]//following-sibling::button")
        ));
        stateDropdown.click();

        // 3. Select a specific state (e.g.,Alaska)
        WebElement alska = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//*[text()='Alaska']")
        ));
        alska.click();

        // 4. Click the 'Next' button
        WebElement nextButton = driver.findElement(By.xpath("//button[contains(., 'Next')]"));

        nextButton.click();
        
	}
	
	
	//Validation for when destination is empty 
	@Test(priority = 2)
    public void verifyErrorMessagedestinations() {
	     WebElement nextButton = driver.findElement(By.xpath("//button[contains(., 'Next')]"));
         nextButton.click();
                // Verify the "You haven't selected a destination yet" error is visible
        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[contains(text(), 'You haven’t selected a destination yet')]")
        ));
        Assert.assertTrue(errorMsg.isDisplayed(), "verification of error message should be visible.");
    }
	
	
	//Select destination for france 
	@Test(priority = 3)
    public void chooseDestination() {
	   
             // Verify the "You haven't selected a destination yet" error is visible
        WebElement destination = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//input[(@placeholder='Type or choose your destination(s)')]")
        ));
        destination.sendKeys("France");
        WebElement france = driver.findElement(By.xpath("//div[@data-testid='option-france']"));
        france.click();
        
        
        
    }
	
	
	
	

}
