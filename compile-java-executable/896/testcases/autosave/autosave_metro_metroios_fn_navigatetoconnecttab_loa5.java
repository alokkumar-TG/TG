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

@Listeners(TestListener.class);
public class metro_metroios_fn_navigatetoconnecttab_loa5 {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void metro_metroios_fn_navigatetoconnecttab_loa5() {
		tg.openDevice();
		// [DISABLED] 		tg.testFunction("fnMetroAppIOSOnboardingscreens", new Object[]{});
		// [DISABLED] tg.deactivateApp("com.metropcs.mymetro");
		// [DISABLED] tg.activateApp("com.metropcs.mymetro");
		// [DISABLED] 		tg.testFunction("fnMetroAppIOSLOA05Login", new Object[]{});
				tg.testFunction("fnMetroAppIOSConnecttabnavigation", new Object[]{});
				tg.swipe(Direction.UP);
				tg.swipe(Direction.UP);
				tg.swipe(Direction.DOWN);
		tg.close();
	}
}