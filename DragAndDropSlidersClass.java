package dragAndDropSliders;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DragAndDropSlidersClass {

	private RemoteWebDriver driver;
	private String Status = "passed";

	@BeforeMethod
	public void setup(Method m, ITestContext ctx) throws MalformedURLException {
		ChromeOptions browserOptions = new ChromeOptions();
		browserOptions.setPlatformName("Windows 11");
		browserOptions.setBrowserVersion("dev");
		browserOptions.setCapability("build", "LambdaTest");
		browserOptions.setCapability("name", m.getName() + " - " + ctx.getCurrentXmlTest().getName());
		browserOptions.setCapability("network", true);
		HashMap<String, Object> ltOptions = new HashMap<String, Object>();
		ltOptions.put("username", "arun13111996");
		ltOptions.put("accessKey", "LT_ehsGOx2poGWkL55aF3XGeOp4RPZGsInRNvfXHq6xSpk5QBM");
		ltOptions.put("build", "LambdaTest");
		ltOptions.put("geoLocation", "IN");
		ltOptions.put("video", true);
		ltOptions.put("network", true);
		ltOptions.put("project", "LambdaTest");
		ltOptions.put("networkThrottling", "Offline");
		ltOptions.put("w3c", true);
		ltOptions.put("plugin", "java-java");
		browserOptions.setCapability("LT:Options", ltOptions);
	}

	@Test

	public void TestScenario2() throws InterruptedException {

		driver.get("https://www.testmuai.com/selenium-playground/");
		driver.manage().window().maximize();
		Thread.sleep(2000);

		WebElement DrageAndDroplink = driver
				.findElement(By.xpath("//*[@id=\"__next\"]/div/main/div/section[2]/div/ul/li[13]/a"));
		DrageAndDroplink.click();

		Thread.sleep(1000);
		WebElement slider3 = driver.findElement(By.xpath(".//*[@id='slider3']/div/input"));
		Thread.sleep(1000);
		Actions move = new Actions(driver);
		Actions action = (Actions) move.dragAndDropBy(slider3, 95, 0);
		action.perform();

		WebElement Expected_Range = driver.findElement(By.xpath(".//*[@id='slider3']/div/output"));
		String Expe_range = Expected_Range.getText();
		String Actual_Range = "95";

		if (Expe_range.contains(Actual_Range)) {
			System.out.println("Range is matched");
		} else {
			System.out.println("Range is not matched!");
		}

	}

	@AfterMethod

	public void tearDown() {
		driver.executeScript("lambda-status=" + Status);
		driver.quit();
	}

}
