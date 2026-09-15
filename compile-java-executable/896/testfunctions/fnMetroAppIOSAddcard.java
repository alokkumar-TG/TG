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

class fnmetroappiosaddcard {

	public static void fnmetroappiosaddcard() {
				tg_String var_cardNumber = "";
				tg_String var_cvv = "";
				tg.wait(4);
				tg.wait("ele_MetroAppIOSBtnSettings", ComparisonType.IS_VISIBLE, 2);
				tg.click("ele_MetroAppIOSBtnSettings", 1);
				tg.wait("ele_MetroAppIOSBtnBillingpayments", ComparisonType.IS_VISIBLE, 2);
				tg.click("ele_MetroAppIOSBtnBillingpayments", 1);
				tg.wait("ele_Paymentmethodsatbillingandapayments", ComparisonType.IS_VISIBLE, 2);
				tg.click("ele_Paymentmethodsatbillingandapayments", 1);
				tg.wait("ele_MetroAppIOSBtnAddpaymentmethod", ComparisonType.IS_VISIBLE, 3);
				tg.click("ele_MetroAppIOSBtnAddpaymentmethod", 1);
				tg.wait("ele_MetroAppIOSTextNameoncard", ComparisonType.IS_VISIBLE, 2);
				tg.click("ele_MetroAppIOSTextNameoncard1", 1);
				tg.typeEncrypted("ele_MetroAppIOSTextNameoncard1", var_CC_NAME, true);
				tg.wait("ele_MetroAppIOSTextCardnumber1", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSTextCardnumber1", 1);
				tg.typeEncrypted("ele_MetroAppIOSTextCardnumber1", var_CC_NUMBER, true);
				tg.wait("ele_MetroAppIOSTextExpirationdate1", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSTextExpirationdate1", 1);
				tg.type("ele_MetroAppIOSTextExpirationdate1", "05", true);
				tg.type("ele_MetroAppIOSTextExpirationdate1", "29", true);
		// [DISABLED] 		tg.typeEncrypted("ele_MetroAppIOSTextExpirationdate1", "05", true);
		// [DISABLED] 		tg.typeEncrypted("ele_MetroAppIOSTextExpirationdate1", "29", true);
				tg.wait("ele_MetroAppIOSTextCVV1", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSTextCVV1", 1);
				tg.typeEncrypted("ele_MetroAppIOSTextCVV1", var_CC_CVV, true);
				tg.wait("ele_MetroAppIOSTextZipcode1", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSTextZipcode1", 1);
				tg.typeEncrypted("ele_MetroAppIOSTextZipcode1", var_CC_ZIPCODE, true);
				tg.click("ele_MetroAppIOSEmptyDiscovercard", 1);
				tg.wait("ele_Agreeandsubmitwhileaddingcard", ComparisonType.IS_VISIBLE, 2);
				tg.click("ele_Agreeandsubmitwhileaddingcard", 1);
				tg.wait("ele_MetroAppIOSCardSavedCard", ComparisonType.IS_VISIBLE, 2);
				tg.check.isVisible("ele_MetroAppIOSCardSavedCard");
				tg.wait(10);
	}
}