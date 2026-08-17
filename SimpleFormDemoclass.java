package simpleFormDemo;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SimpleFormDemoclass {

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

	public void TestScenario1() throws InterruptedException {

		driver.get("https://www.testmuai.com/selenium-playground/");
		driver.manage().window().maximize();
		Thread.sleep(2000);

		WebElement SimpleFormDemoLink = driver
				.findElement(By.xpath("/html/body/div[1]/div/main/div/section[2]/div/ul/li[34]/a"));
		SimpleFormDemoLink.click();

		String Expectedurl = driver.getCurrentUrl();
		String Actualurl = "simple-form-demo";

		if (Expectedurl.contains(Actualurl)) {
			System.out.println("URL matched");
		} else {
			System.out.println("URL does not matched!");
		}

		String message = "Welcome to TestMu AI";
		WebElement mess_send = driver.findElement(By.ByLinkText.xpath("Please enter your Message:"));
		Thread.sleep(1000);
		mess_send.sendKeys(message);

		Thread.sleep(1000);
		WebElement button = driver.findElement(By.id("showInput"));
		button.click();

		WebElement your_mess = driver.findElement(
				By.xpath("/html/body/div[1]/div/main/div/section[2]/div/div/div/div[1]/div[2]/div/div[2]/div/p"));
		String print_mess = your_mess.getText();

		if (print_mess.contains(message)) {
			System.out.println("Message is matched");
		} else {
			System.out.println("Message is not matched!");
		}

	}

	@AfterMethod
	public void tearDown() {
		driver.executeScript("lambda-status=" + Status);
		driver.quit();
	}

}
