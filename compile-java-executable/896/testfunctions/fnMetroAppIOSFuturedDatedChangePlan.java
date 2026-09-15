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

class fnmetroappiosfutureddatedchangeplan {

	public static void fnmetroappiosfutureddatedchangeplan() {
		tg.wait(5);
		// [DISABLED] tg.swipe(Direction.UP);
		tg.check.isVisible("ele_MetroAppIOSTextDueAmount");
		tg.check.isVisible("ele_MetroAppIOSTextNextpaymentdue");
		tg.check.isVisible("ele_MetroAppIOSBtnPaynow");
		tg.wait("ele_MetroAppIOSBtnManage", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnManage", 1);
		tg.wait("ele_MetroAppIOSBtnLinesButton", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnLinesButton", 1);
		tg.swipe(Direction.UP);
		tg.wait("ele_MetroAppIOSBtnChangePlan", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnChangePlan", 1);
		tg.wait(3);
		tg.wait("ele_MetroAppIOSRBtnPlan", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSRBtnPlan", 1);
		tg.check.isVisible("ele_MetroAppIOSBtnChangeplan2");
		tg.click("ele_MetroAppIOSBtnChangeplan2", 1);
		tg.wait("ele_MetroAppIOSRBtnNextbillingcycle", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSRBtnNextbillingcycle", 1);
		tg.check.isVisible("ele_MetroAppIOSBtnConfirm1");
		tg.click("ele_MetroAppIOSBtnConfirm1", 1);
		tg.wait(3);
		tg.wait("ele_MetroAppIOSBtnAgreeandsubmit", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnAgreeandsubmit", 1);
		tg.check.isVisible("ele_MetroAppIOSTextSuccess");
		tg.wait("ele_MetroAppIOSBtnConfirmationpageDone", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnConfirmationpageDone", 1);
		tg.swipe("ele_MetroAppIOSBtnLinesButton", Direction.DOWN);
		tg.click("ele_MetroAppIOSBtnLinesButton", 1);
		tg.pullToRefresh("ele_MetroAppIOSTextUsername");
		tg.swipe(Direction.UP);
		tg.check.isVisible("ele_MetroAppIOSTextYoucurrentlyhavependingcha");
		tg.check.isVisible("ele_Viewpendingchangesbutton");
		tg.click("ele_Viewpendingchangesbutton", 1);
		tg.check.isVisible("ele_Pendingchanges");
		// [DISABLED] tg.click("ele_MetroAppIOSTextYoucurrentlyhavependingcha", 1);
	}
}