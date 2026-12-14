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
public class szdsf {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void szdsf() {
		tg.openDevice();
				tg.wait("ele_FirstNameTextField1797254593772", ComparisonType.IS_VISIBLE);
				tg.click("ele_FirstNameTextField1797254593772", 1);
				tg.wait("ele_LastNameTextField1797254599213", ComparisonType.IS_VISIBLE);
				tg.click("ele_LastNameTextField1797254599213", 1);
				tg.wait("ele_EmailTextField1797254604658", ComparisonType.IS_VISIBLE);
				tg.click("ele_EmailTextField1797254604658", 1);
				tg.wait("ele_passwordSecureTextField1797254608166", ComparisonType.IS_VISIBLE);
				tg.click("ele_passwordSecureTextField1797254608166", 1);
				tg.wait("ele_ContinueButton1793351260744", ComparisonType.IS_VISIBLE);
				tg.click("ele_ContinueButton1793351260744", 1);
				tg.wait("ele_CancelButton1797254904156", ComparisonType.IS_VISIBLE);
				tg.click("ele_CancelButton1797254904156", 1);
				tg.wait("ele_CancelButton1797254904156", ComparisonType.IS_VISIBLE);
				tg.click("ele_CancelButton1797254904156", 1);
		tg.close();
	}
}