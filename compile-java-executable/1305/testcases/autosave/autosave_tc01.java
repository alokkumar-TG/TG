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
public class tc01 {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void tc01() {
		tg.openBrowser();
				tg.wait("ele_rc9l6neapp526", ComparisonType.IS_VISIBLE);
				tg.click("ele_rc9l6neapp526", 1);
				tg.wait("ele_rc9l6neapp526", ComparisonType.IS_VISIBLE);
				tg.type("ele_rc9l6neapp526", "fdgdfgdfgdfgdfgdfg");
				tg.wait("ele_rcdl6neapp697", ComparisonType.IS_VISIBLE);
				tg.click("ele_rcdl6neapp697", 1);
				tg.wait("ele_rcdl6neapp697", ComparisonType.IS_VISIBLE);
				tg.typeEncrypted("ele_rcdl6neapp697", "RKXuIfa46Ux4Cw0TtM8sMg==:MTIzNDU2Nzg5MTAxMTEyMQ==");
				tg.wait("ele_rcdl6neapp697", ComparisonType.IS_VISIBLE);
				tg.click("ele_rcdl6neapp697", 1);
				tg.wait("ele_rcdl6neapp697", ComparisonType.IS_VISIBLE);
				tg.click("ele_rcdl6neapp697", 1);
				tg.wait("ele_rc9l6neapp526", ComparisonType.IS_VISIBLE);
				tg.click("ele_rc9l6neapp526", 1);
				tg.wait("ele_rc9l6neapp526", ComparisonType.IS_VISIBLE);
				tg.type("ele_rc9l6neapp526", "sddssddsdsds");
		tg.close();
	}
}