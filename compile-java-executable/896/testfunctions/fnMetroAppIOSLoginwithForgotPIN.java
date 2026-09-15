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

class fnmetroappiosloginwithforgotpin {

	public static void fnmetroappiosloginwithforgotpin() {
		tg.deactivateApp("com.metropcs.mymetro");
		if(tg.performAssert("ele_MetroAppIOSInternetpopupCouldnotactivatecellularda", ComparisonType.IS_VISIBLE)){
		tg.click("ele_MetroAppIOSBtnpopinternetOK", 1);
		}
		// [DISABLED] tg.wait("ele_MetroAppIOSBtnAppEnvironment", ComparisonType.IS_VISIBLE, 5);
		tg.testFunction("fnMetroAppIOSDisablewifi", new Object[]{});
		// [DISABLED] tg.deactivateApp("com.metropcs.mymetro");
		tg.activateApp("com.metropcs.mymetro");
		tg.testFunction("fnMetroAppIOSPRODEnvironment", new Object[]{});
		tg.testFunction("fnMetroAppIOSAllowNotifications", new Object[]{});
	}
}