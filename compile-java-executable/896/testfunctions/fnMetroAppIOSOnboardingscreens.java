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

class fnmetroappiosonboardingscreens {

	public static void fnmetroappiosonboardingscreens() {
		tg.wait(5);
		tg.deactivateApp("com.metropcs.mymetro");
		if(tg.performAssert("ele_MetroAppIOSInternetpopupCouldnotactivatecellularda", ComparisonType.IS_VISIBLE)){
		tg.click("ele_MetroAppIOSBtnpopinternetOK");
		}
		tg.testFunction("fnMetroAppIOSDisablewifi", new Object[]{});
		tg.activateApp("com.metropcs.mymetro");
		if(tg.performAssert("ele_MetroAppIOSBtnAppEnvironment", ComparisonType.IS_VISIBLE)){
		tg.wait("ele_MetroAppIOSBtnAppEnvironment", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnAppEnvironment", 1);
		tg.wait("ele_MetroAppIOSBtnProduction", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnProduction", 1);
		tg.click("ele_MetroAppIOSBtnSave", 1);
		}
		if(tg.performAssert("ele_MetroAppIOSBtnProceed", ComparisonType.IS_VISIBLE)){
		tg.wait("ele_MetroAppIOSBtnProceed", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnProceed", 1);
		}
		tg.wait(5);
		tg.wait("ele_welcomeintroslidesheadertitleStaticText1784055648010", ComparisonType.IS_VISIBLE);
		tg.check.isVisible("ele_welcomeintroslidesimage1Image1784055925430");
		tg.swipe(Direction.LEFT);
		tg.check.isVisible("ele_welcomeintroslidesimage2Image1784056015581");
		tg.swipe(Direction.LEFT);
		tg.check.isVisible("ele_welcomeintroslidesimage3Image1784056040803");
		tg.swipe(Direction.LEFT);
		tg.click("ele_LetsgetstartedStaticText1784056306790", 1);
		tg.wait(5);
		tg.check.isVisible("ele_MetroAppIOSTextboxEnterPINTextbox");
	}
}