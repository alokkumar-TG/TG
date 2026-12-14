import java.util.concurrent.ThreadLocalRandom;
import net.minidev.json.JSONObject;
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
public class tcts1 {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void tcts1() {
		tg.openDevice();
		tg.wait(1);
		tg.wait("ele_TextField1793351174301", ComparisonType.IS_VISIBLE);
		tg.click("ele_Yourcartisempty", 1);
		tg.wait("ele_ContinueButton1793351260744", ComparisonType.IS_VISIBLE);
		tg.click("ele_ContinueButton1793351260744", 1);
		tg.wait("ele_ContinuewithGoogleOpensinnewtabButton1793351269810", ComparisonType.IS_VISIBLE);
		tg.click("ele_ContinuewithGoogleOpensinnewtabButton1793351269810", 1);
		tg.wait("ele_CloseButton1793351279628", ComparisonType.IS_VISIBLE);
		tg.click("ele_CloseButton1793351279628", 1);
		tg.close();
	}
}