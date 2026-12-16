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
import static io.testgrid.enums.KeyboardKeys.*;
import org.openqa.selenium.support.ui.Select;
import java.net.*;
import java.util.*;
import java.io.*;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

@Listeners(TestListener.class);
public class tc013 {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void tc013() {
		tg.openBrowser();
		// [DISABLED] 		tg.wait(1);
				tg.pressKey("F1", 1);
		START_CUSTOM_SCRIPT;
		tg.pressKey("ALT_SHIFT_TAB", 1);
		END_CUSTOM_SCRIPT;
				tg.pressKey("CONTROL_SHIFT_b", 1);
				tg.wait("ele_keysclicks606", ComparisonType.IS_VISIBLE);
				tg.click("ele_keysclicks606", 1);
				tg.wait("ele_keysclicks606", ComparisonType.IS_VISIBLE);
				tg.type("ele_keysclicks606", "[left]hfghfghfgh");
		tg.close();
	}
}