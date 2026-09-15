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

class fnmetroappiosupgrade {

	public static void fnmetroappiosupgrade() {
		tg.wait("ele_MetroAppIOSTextDueAmount", ComparisonType.IS_VISIBLE);
		tg.wait("ele_MetroAppIOSBtnShop", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnShop", 1);
		tg.wait("ele_UpgradeLOOPBACKsBYODIPHONE9132900959Button", ComparisonType.IS_VISIBLE);
		tg.click("ele_UpgradeLOOPBACKsBYODIPHONE9132900959Button", 1);
		tg.wait("ele_MetroAppIOSTextShopphones", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSFirstphone", 1);
		tg.wait("ele_MetroAppIOSTextCustomizeyourdevice", ComparisonType.IS_VISIBLE);
		tg.scroll("ele_MetroAppIOSBtnStorage", Direction.DOWN);
		tg.click("ele_MetroAppIOSBtnStorage", 1);
		tg.check.isVisible("ele_metroIOSBtnShipping");
		tg.scroll("ele_MetroAppIOSBtnSkipaccessories", Direction.DOWN);
		tg.click("ele_MetroAppIOSBtnSkipaccessories", 1);
		tg.wait("ele_MetroAppIOSBtnAddtocartatcustomizedevice", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnAddtocartatcustomizedevice", 1);
		tg.wait(10);
		tg.wait("ele_MetroAppIOSLINKPurchasebreakdown", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSLINKPurchasebreakdown", 1);
		tg.wait("ele_MetroAppIOSLinkSeealltaxes", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSLinkSeealltaxes", 1);
		tg.wait("ele_MetroAppIOSTextEstimatedtaxes", ComparisonType.IS_VISIBLE);
		tg.check.isVisible("ele_MetroAppIOSTexttaxduetoday");
		tg.click("ele_MetroAppIOSBtnCloseatestimatedtax", 1);
		tg.wait("ele_MetroAppIOSBtnCloseatpurchasebreakdownpage", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnCloseatpurchasebreakdownpage", 1);
		tg.scroll("ele_MetroAppIOSBtnCheckoutatcart", Direction.DOWN);
		tg.click("ele_MetroAppIOSBtnCheckoutatcart", 1);
		tg.wait(5);
		tg.wait("ele_MetroAppIOSTextRevieworder", ComparisonType.IS_VISIBLE);
		if(tg.performAssert("ele_MetroAppIOSTextPleaseenteranemailaddressrevieworde", ComparisonType.IS_VISIBLE)){
		tg.click("ele_MetroAppIOSTextPleaseenteranemailaddressrevieworde", 1);
		tg.wait("ele_MetroAppIOSEnteremailatrevieworder", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSEnteremailatrevieworder", 1);
		tg_String var_Email = "null";
		var_Email = tg.saveToVariable(var_Email, "regex", "^[a-z]{5,10}[0-9]{2,4}@[a-z]{4,8}[.](com|net|org)$");
		tg.type("ele_MetroAppIOSEnteremailatrevieworder", var_Email, true);
		tg.click("ele_MetroAppIOSTextemailtap", 1);
		tg.click("ele_MetroAppIOSBtnSaveatemail", 1);
		tg.wait(5);
		}
		tg.check.isVisible("ele_MetroAppIOSBtnAddpaymentmethodatrevieworder");
		tg.click("ele_MetroAppIOSBtnAddpaymentmethodatrevieworder", 1);
	}
}