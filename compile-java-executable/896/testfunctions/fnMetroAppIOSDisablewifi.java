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

class fnmetroappiosdisablewifi {

	public static void fnmetroappiosdisablewifi() {
		tg.wait(2);
		tg.activateApp("com.apple.Preferences");
		tg.wait("ele_MetroAppIOSBtnWiFi", ComparisonType.IS_VISIBLE, 10);
		tg.click("ele_MetroAppIOSBtnWiFi", 1);
		tg.wait("ele_MetroAppIOSBtnWifiSwitch", ComparisonType.IS_VISIBLE, 10);
		tg_String var_isWifiEnabled = "null";
		var_isWifiEnabled = tg.saveToVariable("ele_MetroAppIOSBtnWifiSwitch", var_isWifiEnabled);
		if(tg.performAssert(var_isWifiEnabled, ComparisonType.EQUAL_TO, 1)){
		tg.click("ele_MetroAppIOSBtnWifiSwitch", 1);
		var_isWifiEnabled = tg.saveToVariable("ele_MetroAppIOSBtnWifiSwitch", var_isWifiEnabled);
		}
		tg.check.isEqualTo(var_isWifiEnabled,"0");
		tg.click("ele_BackButtonButton1788294117121", 1);
		tg.wait("ele_MetroAppIOSBtnCellular", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnCellular", 1);
		tg.wait("ele_MetroAppIOSBtnCellularSwitch", ComparisonType.IS_VISIBLE);
		tg_String var_isCellularEnabled = "null";
		var_isCellularEnabled = tg.saveToVariable("ele_MetroAppIOSBtnCellularSwitch", var_isCellularEnabled);
		if(tg.performAssert(var_isCellularEnabled, ComparisonType.EQUAL_TO, 0)){
		tg.click("ele_MetroAppIOSBtnCellularSwitch", 1);
		var_isCellularEnabled = tg.saveToVariable("ele_MetroAppIOSBtnCellularSwitch", var_isCellularEnabled);
		}
		tg.check.isEqualTo(var_isCellularEnabled,"1");
		tg.deactivateApp("com.apple.Preferences");
	}
}