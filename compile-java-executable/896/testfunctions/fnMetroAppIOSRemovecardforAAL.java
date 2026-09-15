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

class fnmetroappiosremovecardforaal {

	public static void fnmetroappiosremovecardforaal() {
				tg.wait(2);
				tg.wait("ele_MetroAppIOSTextRevieworder", ComparisonType.IS_VISIBLE);
				tg.click("ele_revieworderback", 1);
				tg.wait("ele_MetroAppIOSBtncloseatcartforAAL", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtncloseatcartforAAL", 1);
				tg.wait("ele_MetroAppIOSBtnCartwithitem", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnCartwithitem", 1);
				tg.wait(5);
				tg.wait("ele_MetroAppIOSBtnMorethreedots", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnMorethreedots", 1);
				tg.wait("ele_MetroAppIOSBtnRemovelineatcart", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnRemovelineatcart", 1);
				tg.wait("ele_MetroAppIOSBtnRemoveline", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnRemoveline", 1);
				tg.wait(2);
				tg.check.isVisible("ele_Yourcartisempty");
				tg.click("ele_Shopdevices", 1);
				tg.click("ele_MetroAppIOSBtnHometab", 1);
	}
}