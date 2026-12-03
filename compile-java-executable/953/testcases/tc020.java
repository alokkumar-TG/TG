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
public class tc020 {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void tc020() {
		tg.openBrowser();
				tg.wait("ele_rc9l6neapp856", ComparisonType.IS_VISIBLE);
				tg.click("ele_rc9l6neapp856", 1);
				tg.wait("ele_rc9l6neapp856", ComparisonType.IS_VISIBLE);
				tg.type("ele_rc9l6neapp856", "dfdfgdfgg");
		// [DISABLED] 		tg.wait("ele_login187", ComparisonType.IS_VISIBLE);
		// [DISABLED] 		tg.click("ele_login187", 1);
				tg.wait("ele_rc9l6neapp826", ComparisonType.IS_VISIBLE);
				tg.wait("ele_rc9l6neapp826", ComparisonType.IS_VISIBLE);
				tg.type("ele_rc9l6neapp826", "gdfgdfgfg");
				tg.click("ele_rc9l6neapp826", 1);
				tg.wait("ele_rcdl6neapp063", ComparisonType.IS_VISIBLE);
				tg.click("ele_rcdl6neapp063", 1);
				tg.wait("ele_rcdl6neapp063", ComparisonType.IS_VISIBLE);
				tg.typeEncrypted("ele_rcdl6neapp063", "fDuI8TK+yI7SsD50fRCbKw==:MTIzNDU2Nzg5MTAxMTEyMQ==");
		// [DISABLED] 		tg.wait("ele_login363", ComparisonType.IS_VISIBLE);
		// [DISABLED] 		tg.click("ele_login363", 1);
				tg.wait(2);
				tg.wait("ele_login803", ComparisonType.IS_VISIBLE);
				tg.click("ele_login803", 1);
		tg.close();
	}
}