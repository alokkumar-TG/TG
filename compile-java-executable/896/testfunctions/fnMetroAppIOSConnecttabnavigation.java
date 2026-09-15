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

class fnmetroappiosconnecttabnavigation {

	public static void fnmetroappiosconnecttabnavigation() {
		tg.wait(2);
		tg.wait("ele_actionselectedImage1784057604770", ComparisonType.IS_VISIBLE);
		tg.click("ele_connectImage1784057624526", 1);
		tg.check.isVisible("ele_connecttopmenuitemplacesButton1784057651521");
		tg.check.isVisible("ele_connecttopmenuitemdealsButton1784057661667");
		tg.click("ele_connecttopmenuitemdealsButton1784057661667");
	}
}