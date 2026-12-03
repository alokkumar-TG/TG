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
public class dgdfgfdg {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void dgdfgfdg() {
		tg.openBrowser();
				tg.wait("ele_rc9l6neapp077", ComparisonType.IS_VISIBLE);
				tg.click("ele_rc9l6neapp077", 1);
				tg.wait("ele_rc9l6neapp077", ComparisonType.IS_VISIBLE);
				tg.type("ele_rc9l6neapp077", "dfgdfgdfg");
				tg.wait("ele_rcdl6neapp442", ComparisonType.IS_VISIBLE);
				tg.click("ele_rcdl6neapp442", 1);
				tg.wait("ele_rcdl6neapp442", ComparisonType.IS_VISIBLE);
				tg.typeEncrypted("ele_rcdl6neapp442", "0S4ejM0q7nv86eqc3MzZwA==:MTIzNDU2Nzg5MTAxMTEyMQ==");
				tg.wait("ele_login666", ComparisonType.IS_VISIBLE);
				tg.click("ele_login666", 1);
				tg.wait("ele_login992", ComparisonType.IS_VISIBLE);
				tg.click("ele_login992", 1);
				tg.wait("ele_forgottenp705", ComparisonType.IS_VISIBLE);
				tg.click("ele_forgottenp705", 1);
				tg.wait("ele_r1mi9okpil120", ComparisonType.IS_VISIBLE);
				tg.click("ele_r1mi9okpil120", 1);
				tg.wait("ele_r1mi9okpil120", ComparisonType.IS_VISIBLE);
				tg.type("ele_r1mi9okpil120", "dfgfdgfdgfd");
				tg.wait("ele_continue040", ComparisonType.IS_VISIBLE);
				tg.click("ele_continue040", 1);
				tg.wait("ele_continue063", ComparisonType.IS_VISIBLE);
				tg.click("ele_continue063", 1);
				tg.wait("ele_svg002424c147", ComparisonType.IS_VISIBLE);
				tg.click("ele_svg002424c147", 1);
				tg.wait("ele_login405", ComparisonType.IS_VISIBLE);
				tg.click("ele_login405", 1);
		tg.close();
	}
}