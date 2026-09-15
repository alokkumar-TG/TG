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
public class metro_metroios_payments_addcardfromwallet {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void metro_metroios_payments_addcardfromwallet() {
		tg.openDevice();
		tg.testFunction("fnMetroAppIOSLoginwithForgotPIN", new Object[]{});
		tg.testFunction("fnMetroAppIOSAddcardtowallet", new Object[]{});
		tg.testFunction("fnMetroApIOSRemovecardmanagewallet", new Object[]{});
		tg.close();
	}
}