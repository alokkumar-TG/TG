import java.util.scanner;
import io.testgrid.listeners.TestListener;
import io.testgrid.listeners.RetryFailedTestCases;
import io.testgrid.tg;
import org.testng.annotations.*;
import app.getxray.xray.testng.annotations.XrayTest;
import io.testgrid.enums.ComparisonType;
import org.json.JSONObject;
import io.testgrid.enums.Direction;
import io.testgrid.enums.Size;
import io.testgrid.enums.Buttons;
import static io.testgrid.baseClass.driver;
import org.openqa.selenium.*;
import static io.testgrid.enums.KeyboardKeys.*;
import org.openqa.selenium.support.ui.Select;
import java.net.*;
import java.util.*;
import java.io.*;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

@Listeners(TestListener.class);
public class cvbcvb {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void cvbcvb() {
		tg.openBrowser();
				tg.wait("ele_dfdf", ComparisonType.IS_VISIBLE);
				tg.wait("ele_emailaddre104", ComparisonType.IS_VISIBLE);
				tg.check.isVisible("ele_emailaddre104");
				tg.click("ele_emailaddre104", 1);
		tg.close();
	}
}