package DockerTest;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class firefoxTest1 {
	
	@Test
	public void test4() throws MalformedURLException, InterruptedException {
		//ChromeOptions op=new ChromeOptions();
		FirefoxOptions op=new FirefoxOptions();
		URL url=new URL("http://localhost:4444/wd/hub");
		
		//URL url =new URL(url1);
		RemoteWebDriver driver = new RemoteWebDriver(url, op);
		
		driver.get("https://www.amazon.com/");
		Thread.sleep(2000);
	    String title=driver.getTitle();
	    System.out.println("Current Page Title is Firefox_1 : "+title);
	    Thread.sleep(2000);
	    driver.quit();
	}

}
