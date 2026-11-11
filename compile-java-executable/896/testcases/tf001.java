import java.util.concurrent.ThreadLocalRandom;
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
import io.testgrid.enums.Alert;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.testng.annotations.Test;

@Listeners(TestListener.class);
public class tf001 {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void tf001() {
		tg.openDevice();
				tg.wait("ele_TextField1793123319792", ComparisonType.IS_VISIBLE);
				tg.click("ele_TextField1793123319792", 1);
				tg.wait("ele_TextField1793123322735", ComparisonType.IS_VISIBLE);
				tg.click("ele_TextField1793123322735", 1);
				tg.wait("ele_TextField1793123325776", ComparisonType.IS_VISIBLE);
				tg.click("ele_TextField1793123325776", 1);
				tg.wait("ele_TextField1793123328214", ComparisonType.IS_VISIBLE);
				tg.click("ele_TextField1793123328214", 1);
				tg.wait("ele_TextField1793123350907", ComparisonType.IS_VISIBLE);
				tg.click("ele_TextField1793123350907", 1);
		tg.close();
	}
}