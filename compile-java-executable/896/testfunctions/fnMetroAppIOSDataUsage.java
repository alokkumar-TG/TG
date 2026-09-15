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

class fnmetroappiosdatausage {

	public static void fnmetroappiosdatausage() {
				tg.wait(5);
				tg.check.isVisible("ele_actionselectedImage1783958107671");
		// [DISABLED] 		tg.wait("ele_MetroAppIOSBtnPaynowHome", ComparisonType.IS_VISIBLE);
		// [DISABLED] 		tg.wait("ele_MetroAppIOSTextDueAmount", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnManage", 1);
				tg.wait("ele_MetroAppIOSBtnLinesButton", ComparisonType.IS_VISIBLE);
				tg.click("ele_MetroAppIOSBtnlineiconchevronrightfilled", 1);
				tg.wait("ele_IOSTextLinedetails", ComparisonType.IS_VISIBLE);
		// [DISABLED] 		tg.scroll("ele_IOSTextData", Direction.UP);
				tg.swipe(Direction.UP);
				tg.check.isVisible("ele_IOSLinkviewdataandusage");
				tg.click("ele_IOSLinkviewdataandusage", 1);
				tg.wait("ele_UsagedetailsStaticText1783956767939", ComparisonType.IS_VISIBLE);
				tg.click("ele_datausageneedmoredatasectionButton1783956974248", 1);
				tg.wait("ele_adddatatitleStaticText1783957237391", ComparisonType.IS_VISIBLE);
				tg.click("ele_AdddatatopupStaticText1783957382277", 1);
				tg.wait("ele_ConfirmdatatopupStaticText1783957521291", ComparisonType.IS_VISIBLE);
				tg.click("ele_CancelButton1783957627326", 1);
				tg.check.isVisible("ele_AdddatatopupStaticText1783957382277");
	}
}