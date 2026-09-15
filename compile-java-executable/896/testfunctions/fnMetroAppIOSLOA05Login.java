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

class fnmetroappiosloa05login {

	public static void fnmetroappiosloa05login() {
		tg.wait(5);
		if(tg.performAssert("ele_MetroAppIOSBtnAppEnvironment", ComparisonType.IS_VISIBLE)){
		tg.wait("ele_MetroAppIOSBtnAppEnvironment", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnAppEnvironment", 1);
		tg.click("ele_MetroAppIOSBtnProduction", 1);
		tg.click("ele_MetroAppIOSBtnSave", 1);
		tg.click("ele_MetroAppIOSBtnProceed", 1);
		}
		if(tg.performAssert("ele_LetsgetstartedStaticText1784056306790", ComparisonType.IS_VISIBLE)){
		tg.click("ele_LetsgetstartedStaticText1784056306790", 1);
		}
		tg.wait("ele_MetroAppIOSTextboxEnterPINTextbox", ComparisonType.IS_VISIBLE);
		tg.click("ele_ContinuewithoutlogginginStaticText1784056967184", 1);
		if(tg.performAssert("ele_MetroAppIOSBtnGreetingsContinue", ComparisonType.IS_VISIBLE)){
		tg.click("ele_MetroAppIOSBtnGreetingsContinue", 1);
		}
		if(tg.performAssert("ele_personalizeexperiencenewflowheadingStaticText1784069269602", ComparisonType.IS_VISIBLE)){
		tg.click("ele_AcceptStaticText1784069344973", 1);
		}
		if(tg.performAssert("ele_MetroAppIOSBtnNotificationNext", ComparisonType.IS_VISIBLE)){
		tg.click("ele_MetroAppIOSBtnNotificationNext", 1);
		tg.alertButton("Allow");
		}
		// [DISABLED] tg.click("ele_MetroAppIOSBtnsendnotificationAllow", 1);
		if(tg.performAssert("ele_MetroAppIOSBtnLocationAccessNext", ComparisonType.IS_VISIBLE)){
		tg.click("ele_MetroAppIOSBtnLocationAccessNext", 1);
		tg.click("ele_MetroAppIOSBtnAllowWhileUsingApp", 1);
		}
		if(tg.performAssert("ele_MetroAppIOSBtnTuesdays", ComparisonType.IS_VISIBLE)){
		tg.click("ele_MetroAppIOSBtnHometab", 1);
		}
	}
}