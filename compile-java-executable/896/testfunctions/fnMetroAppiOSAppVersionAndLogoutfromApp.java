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

class fnmetroappiosappversionandlogoutfromapp {

	public static void fnmetroappiosappversionandlogoutfromapp() {
		tg.wait(2);
		tg.wait("ele_MetroAppIOSBtnSettings", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnSettings", 1);
		tg.scroll("ele_MetroAppiOSTextAppVersion", Direction.DOWN);
		tg.check.isVisible("ele_MetroAppiOSTextAppVersion");
		tg.check.isVisible("ele_MetroAppiOSBtnLogoutofMetro");
		tg.click("ele_MetroAppiOSBtnLogoutofMetro", 1);
		tg.wait(10);
		if(tg.performAssert("ele_MetroAppIOSBtnTuesdays", ComparisonType.IS_VISIBLE)){
		tg.click("ele_MetroAppIOSBtnHometab");
		}
		tg.wait("ele_MetroAppIOSBtnSettings", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnSettings", 1);
		tg.wait(5);
		tg.check.isVisible("ele_MetroAppIOSBtnManageLogin");
	}
}