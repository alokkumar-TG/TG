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

class fnmetroappiosnointernetconnectionpage {

	public static void fnmetroappiosnointernetconnectionpage() {
		// [DISABLED] tg.deactivateApp("com.metropcs.mymetro");
		tg.activateApp("com.apple.Preferences");
		tg.wait("ele_Airplanemodeoff", ComparisonType.IS_VISIBLE);
		tg_String var_isAirplaneodeDisable = "null";
		var_isAirplaneodeDisable = tg.saveToVariable("ele_Airplanemodeoff", var_isAirplaneodeDisable);
		if(tg.performAssert(var_isAirplaneodeDisable, ComparisonType.EQUAL_TO, 0)){
		tg.click("ele_Airplanemodeoff", 1);
		}
		tg.deactivateApp("com.metropcs.mymetro");
		tg.activateApp("com.metropcs.mymetro");
		tg.check.isVisible("ele_MetroAppiOSTextNointernetconnection");
		tg.check.isVisible("ele_MetroAppiOSBtnTryAgain");
		tg.check.isVisible("ele_MetroAppiOSBtnManagemygateway");
		tg.activateApp("com.apple.Preferences");
		if(tg.performAssert("ele_Airplanemodeoff", ComparisonType.EQUAL_TO, 1)){
		tg.click("ele_Airplanemodeoff", 1);
		}
		tg.activateApp("com.metropcs.mymetro");
		tg.wait("ele_MetroAppiOSBtnTryAgain", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppiOSBtnTryAgain", 1);
		tg.wait(5);
	}
}