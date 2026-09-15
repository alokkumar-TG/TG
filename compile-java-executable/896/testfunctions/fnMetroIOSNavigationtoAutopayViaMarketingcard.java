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

class fnmetroiosnavigationtoautopayviamarketingcard {

	public static void fnmetroiosnavigationtoautopayviamarketingcard() {
		tg.wait(5);
		tg.scroll("ele_MetroAppIOSTextDueAmount", Direction.DOWN);
		tg.check.isVisible("ele_MetroAppIOSTextDueAmount");
		tg.check.isEnabled("ele_MetroAppIOSBtnPaynow");
		tg.wait("ele_MetroAppIOSCardSetupAutoPay", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSCardSetupAutoPay", 1);
		tg.check.isVisible("ele_MetroAppIOSTextTurnonAutoPay");
		tg.check.isClickable("ele_MetroAppIOSBtnAddpaymentmethod");
	}
}