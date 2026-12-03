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
public class TS005 {

    public static String var_ra_water = "bottle";

    public static String var_ra_Pen = "riffile";

    public static String var_ra_Age = "28";

    public static String var_ra_Name = "Alok";

    public static int var_gfhfgh = 6;

    @Test(retryAnalyzer = RetryFailedTestCases.class)
    public void tc001sd() {
        tg.openBrowser();
        tg.wait("ele_myaccount293", ComparisonType.IS_VISIBLE);
        tg.click("ele_myaccount293", 1);
        tg.wait("ele_login161", ComparisonType.IS_VISIBLE);
        tg.click("ele_login161", 1);
        tg.click("ele_emailorpho810", 1);
        tg.wait("ele_emailorpho139", ComparisonType.IS_VISIBLE);
        tg.click("ele_emailorpho139", 1);
        tg.wait("ele_emailorpho139", ComparisonType.IS_VISIBLE);
        tg.type("ele_emailorpho139", "4046686547");
        tg.wait("ele_loginemail070", ComparisonType.IS_VISIBLE);
        tg.click("ele_loginemail070", 1);
        tg.wait("ele_passwordte671", ComparisonType.IS_VISIBLE);
        tg.click("ele_passwordte671", 1);
        tg.wait("ele_passwordte671", ComparisonType.IS_VISIBLE);
        tg.typeEncrypted("ele_passwordte671", "fTel/xuew45e4H5sZafyrQ==:MTIzNDU2Nzg5MTAxMTEyMQ==");
        tg.wait("ele_welcome528", ComparisonType.IS_VISIBLE);
        tg.performDoubleClick("ele_welcome528");
        tg.navigateToUrl("https://www.t-mobile.com/my-account/profile/tmobile-id");
        tg.wait("ele_edit127", ComparisonType.IS_VISIBLE);
        tg.wait("ele_edit127", ComparisonType.IS_VISIBLE);
        tg.wait("ele_edit127", ComparisonType.IS_VISIBLE);
        tg.close();
    }

    @Test(retryAnalyzer = RetryFailedTestCases.class)
    public void tc0027() {
        tg.openBrowser();
        tg.testFunction("TC_212", new Object[] {});
        tg.close();
    }

    @Test(retryAnalyzer = RetryFailedTestCases.class)
    public void tc01874832() {
        tg.openBrowser();
        tg.wait(1);
        tg.close();
    }

    @Test(retryAnalyzer = RetryFailedTestCases.class)
    public void tg01() {
        tg.openBrowser();
        tg.wait("ele_youlove848", ComparisonType.IS_VISIBLE, 1);
        tg.wait("ele_explorethe457", ComparisonType.IS_VISIBLE);
        tg.wait("ele_explorethe285", ComparisonType.IS_VISIBLE);
        tg.close();
    }

    @Test(retryAnalyzer = RetryFailedTestCases.class)
    public void uy7yfuv() {
        tg.openBrowser();
        tg.wait("ele_emailaddre346", ComparisonType.IS_VISIBLE);
        tg.click("ele_emailaddre346", 1);
        tg.wait("ele_rc9l6neapp526", ComparisonType.IS_VISIBLE);
        tg.click("ele_rc9l6neapp526", 1);
        tg.wait("ele_rc9l6neapp526", ComparisonType.IS_VISIBLE);
        tg.type("ele_rc9l6neapp526", "dfgdfgdfg");
        tg.wait("ele_rcdl6neapp984", ComparisonType.IS_VISIBLE);
        tg.click("ele_rcdl6neapp984", 1);
        tg.wait("ele_rcdl6neapp984", ComparisonType.IS_VISIBLE);
        tg.typeEncrypted("ele_rcdl6neapp984", "zYInWHxNyafEEv6LbMyTog==:MTIzNDU2Nzg5MTAxMTEyMQ==");
        tg.wait("ele_login679", ComparisonType.IS_VISIBLE);
        tg.click("ele_login679", 1);
        tg.wait("ele_emailaddre965", ComparisonType.IS_VISIBLE);
        tg.click("ele_emailaddre965", 1);
        tg.wait("ele_svg002424c534", ComparisonType.IS_VISIBLE);
        tg.click("ele_svg002424c534", 1);
        tg.wait("ele_forgottenp738", ComparisonType.IS_VISIBLE);
        tg.click("ele_forgottenp738", 1);
        tg.wait("ele_r411", ComparisonType.IS_VISIBLE);
        tg.click("ele_r411", 1);
        tg.wait("ele_r411", ComparisonType.IS_VISIBLE);
        tg.type("ele_r411", "dfgdfgdfg");
        tg.wait("ele_continue543", ComparisonType.IS_VISIBLE);
        tg.click("ele_continue543", 1);
        tg.wait("ele_evenoddeve748", ComparisonType.IS_VISIBLE);
        tg.click("ele_evenoddeve748", 1);
        tg.close();
    }

    public static void tc_212() {
        tg.wait("ele_textip0ele593", ComparisonType.IS_VISIBLE);
        tg.click("ele_textip0ele593", 1);
        tg.wait("ele_textip1ip232", ComparisonType.IS_VISIBLE);
        tg.click("ele_textip1ip232", 1);
        tg.wait("ele_textip1ip232", ComparisonType.IS_VISIBLE);
        tg.type("ele_textip1ip232", "Hello");
    }
}
