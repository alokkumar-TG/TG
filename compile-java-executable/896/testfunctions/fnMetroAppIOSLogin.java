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

class fnmetroappioslogin {

	public static void fnmetroappioslogin() {
		tg.deactivateApp("com.metropcs.mymetro");
		tg.activateApp("com.metropcs.mymetro");
				tg.wait(5);
				if(tg.performAssert("ele_MetroAppIOSBtnAppEnvironment", ComparisonType.IS_VISIBLE)){
				tg.wait("ele_MetroAppIOSBtnAppEnvironment", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnAppEnvironment", 1);
				}
				if(tg.performAssert(var_ENV, ComparisonType.EQUAL_TO, "PROD")){
				if(tg.performAssert("ele_MetroAppIOSBtnProduction", ComparisonType.IS_VISIBLE)){
				tg.wait("ele_MetroAppIOSBtnProduction", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnProduction", 1);
				tg.wait("ele_MetroAppIOSBtnSave", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnSave", 1);
				tg.wait("ele_MetroAppIOSBtnProceed", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnProceed", 1);
				tg.wait("ele_LetsgetstartedStaticText1784056306790", ComparisonType.IS_VISIBLE, 10);
				tg.click("ele_LetsgetstartedStaticText1784056306790", 1);
				}
				if(tg.performAssert(var_ENV, ComparisonType.EQUAL_TO, "PROD")){
				tg.wait("ele_MetroAppIOSTextboxEnterPINTextbox", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSTextboxEnterPINTextbox", 1);
				tg.type("ele_MetroAppIOSTextboxEnterPINTextbox", var_PRODPIN, true);
				tg.wait("ele_MetroAppIOSBtnLogin", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnLogin", 1);
				}
				}
				if(tg.performAssert(var_ENV, ComparisonType.EQUAL_TO, "QLAB03")){
				if(tg.performAssert("ele_MetroAppIOSBtnQlab03", ComparisonType.IS_VISIBLE)){
				tg.wait("ele_MetroAppIOSBtnQlab03", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnQlab03", 1);
				tg.wait("ele_MetroAppIOSBtnSave", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnSave", 1);
				tg.wait("ele_MetroAppIOSBtnProceed", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnProceed", 1);
				tg.wait("ele_MetroAppIOSBtnLetsgetstarted", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnLetsgetstarted", 1);
				}
				if(tg.performAssert(var_ENV, ComparisonType.EQUAL_TO, "QLAB03")){
				tg.wait("ele_MetroAppIOSTextboxEnterPINTextbox", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSTextboxEnterPINTextbox", 1);
				tg.type("ele_MetroAppIOSTextboxEnterPINTextbox", var_NPEPIN, true);
				tg.wait("ele_MetroAppIOSBtnLogin", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnLogin", 1);
				}
				}
				tg.wait(5);
				if(tg.performAssert("ele_personalizeexperiencenewflowheadingStaticText1784069269602", ComparisonType.IS_VISIBLE)){
				tg.click("ele_AcceptStaticText1784069344973", 1);
				}
				if(tg.performAssert("ele_MetroAppIOSBtnGreetingsContinue", ComparisonType.IS_VISIBLE)){
				tg.click("ele_MetroAppIOSBtnGreetingsContinue", 1);
				}
				if(tg.performAssert("ele_MetroAppIOSBtnAllowNotifiactionsNextButton", ComparisonType.IS_VISIBLE)){
				tg.click("ele_MetroAppIOSBtnAllowNotifiactionsNextButton", 1);
				}
				if(tg.performAssert("ele_MetroAppIOSBtnsendNotificationsAllowOnce", ComparisonType.IS_VISIBLE)){
		tg.alertButton("Allow");
		// [DISABLED] 		tg.click("ele_MetroAppIOSBtnsendNotificationsAllowOnce", 1);
				}
				if(tg.performAssert("ele_MetroAppIOSBtnAllowLocationAccessNext", ComparisonType.IS_VISIBLE)){
				tg.click("ele_MetroAppIOSBtnAllowLocationAccessNext", 1);
				}
				if(tg.performAssert("ele_MetroAppIOSBtnlocationaccesswhileusingapp", ComparisonType.IS_VISIBLE)){
		tg.alertButton("Don't Allow");
		// [DISABLED] 		tg.click("ele_MetroAppIOSBtnlocationaccesswhileusingapp", 1);
				}
				if(tg.performAssert("ele_MetroAppIOSBtnExitPersonalizeshortcut", ComparisonType.IS_VISIBLE)){
				tg.click("ele_MetroAppIOSBtnExitPersonalizeshortcut", 1);
				}
				if(tg.performAssert("ele_MetroAppIOSBtnTuesdays", ComparisonType.IS_VISIBLE)){
				tg.click("ele_MetroAppIOSBtnHometab", 1);
				tg.wait(5);
				}
				tg.swipe(Direction.UP);
				tg.check.isVisible("ele_MetroAppIOSTextDueAmount");
				tg.check.isVisible("ele_MetroAppIOSBtnPaynow");
	}
}