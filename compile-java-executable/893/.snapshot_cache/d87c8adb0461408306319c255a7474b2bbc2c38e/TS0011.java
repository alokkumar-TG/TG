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
public class TS0011 {

    @Test(retryAnalyzer = RetryFailedTestCases.class)
    public void tc001() {
        tg.openBrowser();
        tg.wait("ele_r1h6kqsqpp937", ComparisonType.IS_VISIBLE);
        tg.click("ele_r1h6kqsqpp937", 1);
        tg.wait("ele_r1h6kqsqpp937", ComparisonType.IS_VISIBLE);
        tg.type("ele_r1h6kqsqpp937", "hghfhgh");
        tg.wait("ele_r1hmkqsqpp584", ComparisonType.IS_VISIBLE);
        tg.click("ele_r1hmkqsqpp584", 1);
        tg.wait("ele_r1hmkqsqpp584", ComparisonType.IS_VISIBLE);
        tg.typeEncrypted("ele_r1hmkqsqpp584", "CjbyrkSM9LRLpLDNqyELKg==:MTIzNDU2Nzg5MTAxMTEyMQ==");
        tg.wait("ele_r1hmkqsqpp703", ComparisonType.IS_VISIBLE);
        tg.click("ele_r1hmkqsqpp703", 1);
        tg.wait("ele_login058", ComparisonType.IS_VISIBLE);
        tg.click("ele_login058", 1);
        tg.wait("ele_login005", ComparisonType.IS_VISIBLE);
        tg.performDoubleClick("ele_login005");
        tg.close();
    }

    @Test(retryAnalyzer = RetryFailedTestCases.class)
    public void deleteiconchck556() {
        tg.openBrowser();
        tg.wait("ele_emailaddre904", ComparisonType.IS_VISIBLE);
        tg.performDoubleClick("ele_emailaddre904");
        tg.wait("ele_r1h6kqsqpp017", ComparisonType.IS_VISIBLE);
        tg.click("ele_r1h6kqsqpp017", 1);
        tg.wait("ele_r1h6kqsqpp017", ComparisonType.IS_VISIBLE);
        tg.type("ele_r1h6kqsqpp017", "dfgdfgdfg");
        tg.wait("ele_r1hmkqsqpp756", ComparisonType.IS_VISIBLE);
        tg.performDoubleClick("ele_r1hmkqsqpp756");
        tg.wait("ele_r1hmkqsqpp756", ComparisonType.IS_VISIBLE);
        tg.click("ele_r1hmkqsqpp756", 1);
        tg.wait("ele_r1hmkqsqpp756", ComparisonType.IS_VISIBLE);
        tg.typeEncrypted("ele_r1hmkqsqpp756", "ydR18r4psOXRv99rQwU4mQ==:MTIzNDU2Nzg5MTAxMTEyMQ==");
        tg.wait("ele_login597", ComparisonType.IS_VISIBLE);
        tg.click("ele_login597", 1);
        tg.close();
    }

    @Test(retryAnalyzer = RetryFailedTestCases.class)
    public void dfgdfg() {
        tg.openBrowser();
        tg.wait(6);
        tg.close();
    }
}
