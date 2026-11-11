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
public class stage2 {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void stage2() {
		tg.openDevice();
				tg.wait("ele_TextField1793351025660", ComparisonType.IS_VISIBLE);
				tg.click("ele_TextField1793351025660", 1);
				tg.wait("ele_TextField1793351031768", ComparisonType.IS_VISIBLE);
				tg.click("ele_TextField1793351031768", 1);
				tg.wait("ele_TextField1793351035556", ComparisonType.IS_VISIBLE);
				tg.click("ele_TextField1793351035556", 1);
				tg.wait("ele_TextField1793351040227", ComparisonType.IS_VISIBLE);
				tg.click("ele_TextField1793351040227", 1);
				tg.wait("ele_TextField1793351040227", ComparisonType.IS_VISIBLE);
				tg.type("ele_TextField1793351040227", "fdggfg", true);
				tg.wait("ele_TextField1793351045328", ComparisonType.IS_VISIBLE);
				tg.click("ele_TextField1793351045328", 1);
				tg.wait("ele_TextField1793351045328", ComparisonType.IS_VISIBLE);
				tg.type("ele_TextField1793351045328", "fgdfgdfg", true);
				tg.wait("ele_TextField1793351048904", ComparisonType.IS_VISIBLE);
				tg.click("ele_TextField1793351048904", 1);
				tg.wait("ele_TextField1793351048904", ComparisonType.IS_VISIBLE);
				tg.type("ele_TextField1793351048904", "dfgdfggf", true);
		tg.close();
	}
}