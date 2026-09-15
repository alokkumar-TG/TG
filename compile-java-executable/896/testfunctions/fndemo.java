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

class fndemo {

	public static void fndemo() {
		tg.deactivateApp("com.metropcs.mymetro");
		tg.activateApp("com.metropcs.mymetro");
				tg.wait("ele_MetroAppIOSTextboxEnterPINTextbox", ComparisonType.IS_VISIBLE, 5);
				tg.click("ele_MetroAppIOSTextboxEnterPINTextbox", 1);
				tg.type("ele_MetroAppIOSTextboxEnterPINTextbox", "868429", true);
				tg.click("ele_MetroAppIOSBtnLogin", 1);
				tg.click("ele_MetroAppIOSBtnGreetingsContinue", 1);
				tg.click("ele_MetroAppIOSBtnLetsgetstarted", 1);
				tg.click("ele_MetroAppIOSBtnNotificationNext", 1);
				if(tg.performAssert("ele_MetroAppIOSBtnDismiss", ComparisonType.IS_VISIBLE)){
				tg.click("ele_closetabpopup", 1);
				}
	}
}