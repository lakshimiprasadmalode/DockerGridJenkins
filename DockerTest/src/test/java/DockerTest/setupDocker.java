package DockerTest;

import java.io.IOException;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class setupDocker {

	@BeforeTest
	public void startDocker() throws IOException, InterruptedException {
		Runtime.getRuntime().exec("cmd /c start StartDocker.bat");
		Thread.sleep(15000);
	}
	
	@AfterTest
	public void stopDocker() throws IOException, InterruptedException {
		Runtime.getRuntime().exec("cmd /c start StopDocker.bat");
		Thread.sleep(5000);
		Runtime.getRuntime().exec("taskkill /f /im cmd.exe");
	}
}
