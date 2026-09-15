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

class fnmdtroappiosremoveorderfromcart {

	public static void fnmdtroappiosremoveorderfromcart() {
				tg.wait(5);
				tg.click("ele_revieworderback", 1);
				tg.scroll("ele_MetroAppIOSLINKPurchasebreakdown", Direction.UP);
				tg.click("ele_MetroAppIOSBtnMorethreedots", 1);
				tg.wait("ele_MetroAppIOSBtnRemovelineatcart", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnRemovelineatcart", 1);
				tg.click("ele_MetroAppIOSBtnRemoveline", 1);
				tg.wait(5);
				tg.click("ele_MetroAppIOSBTNcloseatcartafterlineremoval", 1);
	}
}