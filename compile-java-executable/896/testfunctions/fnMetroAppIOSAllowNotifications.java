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

class fnmetroappiosallownotifications {

	public static void fnmetroappiosallownotifications() {
				tg.wait(5);
				if(tg.performAssert("ele_MetroAppIOSBtnGreetingsContinue", ComparisonType.IS_VISIBLE)){
				tg.click("ele_MetroAppIOSBtnGreetingsContinue", 1);
				}
				if(tg.performAssert("ele_MetroAppIOSBtnNotificationNext", ComparisonType.IS_VISIBLE)){
				tg.wait("ele_MetroAppIOSBtnNotificationNext", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnNotificationNext", 1);
		// [DISABLED] 		tg.wait("ele_MetroAppIOSBtnAllow1", ComparisonType.IS_VISIBLE);
		tg.alertButton("Allow");
		// [DISABLED] 		tg.click("ele_MetroAppIOSBtnAllow1", 1);
				}
				if(tg.performAssert("ele_MetroAppIOSBtnLocationAccessNext", ComparisonType.IS_VISIBLE)){
				tg.wait("ele_MetroAppIOSBtnLocationAccessNext", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnLocationAccessNext", 1);
		// [DISABLED] 		tg.wait("ele_MetroAppIOSBtnAllowWhileUsingAPP2", ComparisonType.IS_VISIBLE);
		tg.alertButton("Don't Allow");
		// [DISABLED] 		tg.click("ele_MetroAppIOSBtnAllowWhileUsingAPP2", 1);
				}
				if(tg.performAssert("ele_MetroAppIOSBtnDismiss", ComparisonType.IS_VISIBLE)){
				tg.click("ele_MetroAppIOSBtnDismiss", 1);
				}
				if(tg.performAssert("ele_MetroAppIOSBtnTuesdays", ComparisonType.IS_VISIBLE)){
				tg.click("ele_MetroAppIOSBtnHometab", 1);
				}
				tg.wait("ele_MetroAppIOSBtnhomeshortcutstooltipmoreshortc", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnhomeshortcutstooltipmoreshortc", 1);
				tg.wait(5);
		// [DISABLED] 		tg.click("ele_MetroAppIOSBtnManage", 1);
		// [DISABLED] 		tg.check.isVisible("ele_MetroAppIOSTextDueAmount");
		// [DISABLED] 		tg.check.isVisible("ele_MetroAppIOSBtnPaynowHome");
				tg.scroll("ele_MetroAppIOSTextDueAmount", Direction.DOWN);
				tg.check.isVisible("ele_MetroAppIOSTextDueAmount");
				tg.check.isVisible("ele_MetroAppIOSTextNextpaymentdue");
				tg.check.isVisible("ele_MetroAppIOSBtnPaynow");
	}
}