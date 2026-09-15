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

class fnmetroappiossetupautopay {

	public static void fnmetroappiossetupautopay() {
		tg.wait("ele_MetroAppIOSCardSavedCard", ComparisonType.IS_VISIBLE, 5);
		tg.wait("ele_ManageAutoPayatmanagewallet", ComparisonType.IS_VISIBLE);
		tg.click("ele_ManageAutoPayatmanagewallet", 1);
		tg.wait("ele_MetroAppIOSBtnSetupAutoPay", ComparisonType.IS_VISIBLE);
		tg.check.isVisible("ele_MetroAppIOSCardSavedCard");
		tg.click("ele_MetroAppIOSBtnSetupAutoPay", 1);
		tg.check.isVisible("ele_MetroAppIOSBannerAutoPayissuccessfullyupdate");
		tg.wait(15);
		tg.click("ele_closetheautopay", 1);
		tg.check.isVisible("ele_textEnrolledinAutoPay");
		tg.wait(20);
		tg.click("ele_MetroAppIOSBtnBack1", 1);
		tg.click("ele_MetroAppIOSBtnBack1", 1);
		tg.click("ele_MetroAppIOSBtnBack1", 1);
		tg.click("ele_MetroAppIOSBtnManage", 1);
		tg.wait(5);
		tg.check.isVisible("ele_AutoPayOnatmanagetab");
		tg.scroll("ele_MetroAppIOSTextAutoPayOn", Direction.DOWN);
		tg.check.isVisible("ele_MetroAppIOSTextAutoPayOn");
	}
}