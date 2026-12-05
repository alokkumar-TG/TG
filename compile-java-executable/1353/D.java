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

@Listeners(TestListener.class)
public class D {

    public static int var_user_name = 2;

    public static int var_customer = 2;

    public static String var_ra_pp0 = "=";

    public static String var_URL = "url";

    public static String var_ra_env = "env";

    public static String var_user = "0";

    @Test(retryAnalyzer = RetryFailedTestCases.class)
    public void tc002() {
        tg.openBrowser();
        tg.wait(2);
        tg.close();
    }

    public static void tf01_copy() {
        tg.wait(2);
    }
}
