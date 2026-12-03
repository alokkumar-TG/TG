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
public class G {

    public static int var_user_name = 2;

    public static int var_customer = 2;

    public static String var_ra_pp0 = "=";

    @Test(retryAnalyzer = RetryFailedTestCases.class)
    public void tc001_copy() {
        tg.openBrowser();
        tg.wait(2);
        tg.testFunction("csv", new Object[] {});
        tg.close();
    }

    @Test(retryAnalyzer = RetryFailedTestCases.class)
    public void fdsfsdf() {
        tg.openBrowser();
        tg.wait("ele_sdsdsdsd", ComparisonType.IS_VISIBLE);
        tg.close();
    }

    public static void csv() {
        tg.wait(2);
        tg.testFunction("dfgdf", new Object[] {});
    }

    public static void dfgdf() {
        tg.wait(2);
    }
}
