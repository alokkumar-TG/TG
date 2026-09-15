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

class fnmetroappiosremovecard {

	public static void fnmetroappiosremovecard() {
		tg.wait(4);
		// [DISABLED] tg.wait("ele_MetroAppIOSBtnSettings", ComparisonType.IS_VISIBLE);
		// [DISABLED] tg.click("ele_MetroAppIOSBtnSettings", 1);
		// [DISABLED] tg.click("ele_MetroAppIOSBtnBillingpayments", 1);
		// [DISABLED] tg.click("ele_Paymentmethodsatbillingandapayments", 1);
		// [DISABLED] tg.wait("ele_MetroAppIOSBtnAutopaybanner", ComparisonType.IS_VISIBLE);
		// [DISABLED] tg.click("ele_MetroAppIOSBtnAutopaybanner", 1);
		// [DISABLED] if(tg.performAssert("ele_MetroAppIOSBtnClose", ComparisonType.IS_VISIBLE)){
		// [DISABLED] tg.wait("ele_MetroAppIOSBtnClose", ComparisonType.IS_VISIBLE, 2);
		// [DISABLED] tg.click("ele_MetroAppIOSBtnClose", 1);
		// [DISABLED] }
		// [DISABLED] tg.check.isVisible("ele_MetroAppIOSTextAutoPayOn");
		tg.wait("ele_MetroAppIOSBtnSettings", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnSettings", 1);
		tg.wait("ele_MetroAppIOSBtnBillingpayments", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnBillingpayments", 1);
		tg.wait("ele_MetroAppIOSBtnAddpaymentmethod", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnAddpaymentmethod", 1);
		tg.wait("ele_MetroAppIOSBtnEdit", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnEdit", 1);
		tg.wait("ele_MetroAppIOSBtnDelete", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnDelete", 1);
		tg.wait("ele_MetroAppIOSBtnRemove", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnRemove", 1);
		tg.check.isVisible("ele_MetroAppIOSTextAutoPayhasbeendisabled");
		tg.wait(20);
		tg.wait("ele_MetroAppIOSBtnBack1", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnBack1", 1);
		tg.wait("ele_MetroAppIOSBtnXCUIElementTypeButton", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnXCUIElementTypeButton", 1);
		tg.wait("ele_MetroAppIOSBtnBack1", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnBack1", 1);
		tg.scroll("ele_MetroAppIOSTextAutoPayOff", Direction.DOWN);
		tg.check.isVisible("ele_MetroAppIOSTextAutoPayOff");
	}
}