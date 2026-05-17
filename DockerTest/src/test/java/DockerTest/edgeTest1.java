package DockerTest;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class edgeTest1 {
	
	@Test
	public void test7() throws MalformedURLException, InterruptedException {
		//ChromeOptions op=new ChromeOptions();
		//FirefoxOptions op=new FirefoxOptions();
		EdgeOptions op=new EdgeOptions();
		URL url=new URL("http://localhost:4444/wd/hub");
		
		//URL url =new URL(url1);
		RemoteWebDriver driver = new RemoteWebDriver(url, op);
		
		driver.get("https://www.amazon.com/");
		Thread.sleep(2000);
	    String title=driver.getTitle();
	    System.out.println("Current Page Title is Edge_1 : "+title);
	    Thread.sleep(2000);
	    driver.quit();
	}

}
