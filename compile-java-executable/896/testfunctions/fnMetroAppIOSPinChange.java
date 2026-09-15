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

class fnmetroappiospinchange {

	public static void fnmetroappiospinchange() {
		tg.deactivateApp("com.metropcs.mymetro");
		tg.activateApp("com.metropcs.mymetro");
		tg.wait(5);
		if(tg.performAssert("ele_MetroAppIOSBtnAppEnvironment", ComparisonType.IS_VISIBLE)){
		tg.wait("ele_MetroAppIOSBtnAppEnvironment", ComparisonType.IS_VISIBLE);
		}
		if(tg.performAssert(var_ENV, ComparisonType.EQUAL_TO, "PROD")){
		if(tg.performAssert("ele_MetroAppIOSBtnAppEnvironment", ComparisonType.IS_VISIBLE)){
		tg.click("ele_MetroAppIOSBtnAppEnvironment", 1);
		tg.wait("ele_MetroAppIOSBtnProduction", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnProduction", 1);
		}
		}
		if(tg.performAssert(var_ENV, ComparisonType.EQUAL_TO, "QLAB03")){
		tg.click("ele_MetroAppIOSBtnAppEnvironment", 1);
		tg.wait("ele_MetroAppIOSBtnQlab03", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnQlab03", 1);
		}
		if(tg.performAssert("ele_MetroAppIOSBtnSave", ComparisonType.IS_VISIBLE)){
		tg.wait("ele_MetroAppIOSBtnSave", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnSave", 1);
		tg.wait("ele_MetroAppIOSBtnProceed", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnProceed", 1);
		tg.wait("ele_MetroAppIOSBtnLetsgetstarted", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnLetsgetstarted", 1);
		}
		tg.check.isClickable("ele_MetroAppIOSBtnForgotPIN");
		tg.click("ele_MetroAppIOSBtnForgotPIN", 1);
		tg.wait(3);
		tg.wait("ele_MetroAppIOSTexttextFieldAnswer1", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSTexttextFieldAnswer1", 1);
		tg.type("ele_MetroAppIOSTexttextFieldAnswer1", "Test", true);
		tg.wait("ele_MetroAppIOSTexttextFieldAnswer2", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSTexttextFieldAnswer2", 1);
		tg.type("ele_MetroAppIOSTexttextFieldAnswer2", "Test", true);
		tg.wait("ele_MetroAppIOSTexttextFieldAnswer3", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSTexttextFieldAnswer3", 1);
		tg.type("ele_MetroAppIOSTexttextFieldAnswer3", "Test", true);
		tg.check.isClickable("ele_MetroAppIOSBtnSubmit");
		tg.click("ele_MetroAppIOSBtnSubmit", 1);
		tg.wait("ele_MetroAppIOSTextEnterdigitaccountPIN1", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSTextEnterdigitaccountPIN1", 1);
		tg.type("ele_MetroAppIOSTextEnterdigitaccountPIN1", var_PRODPIN, true);
		tg.wait("ele_MetroAppIOSTextConfirmdigitaccountPIN2", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSTextConfirmdigitaccountPIN2", 1);
		tg.type("ele_MetroAppIOSTextConfirmdigitaccountPIN2", var_PRODPIN, true);
		tg.check.isClickable("ele_MetroAppIOSBtnContinue");
		tg.click("ele_MetroAppIOSBtnContinue", 1);
		if(tg.performAssert("ele_ErrorPINdoesntmeetrequirem", ComparisonType.IS_VISIBLE)){
		tg.click("ele_MetroAppIOSTextEnterdigitaccountPIN1", 1);
		tg.type("ele_MetroAppIOSTextEnterdigitaccountPIN1", var_NPEPIN, true);
		tg.click("ele_MetroAppIOSTextConfirmdigitaccountPIN2", 1);
		tg.type("ele_MetroAppIOSTextConfirmdigitaccountPIN2", var_NPEPIN, true);
		tg.click("ele_MetroAppIOSBtnContinue", 1);
		}
		tg.wait(4);
	}
}