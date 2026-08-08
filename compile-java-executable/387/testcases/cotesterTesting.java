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
public class cotestertesting {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void cotestertesting() {
		tg.openBrowser();
		tg.type("ele_FirstName44212927468313", "John");
		tg.type("ele_LastName45212927468313", "Doe");
		tg.type("ele_Email47212927468313", "john.doe@example.com");
		tg.click("ele_Male49212927468313", 1);
		tg.type("ele_MobileNumber57212927468313", "9876543210");
		tg.type("ele_DateofBirth59212927468313", "08 Jul 1995");
		tg.type("ele_Subjects62212927468313", "Mathematics");
		tg.pressKey(ENTER, 1);
		tg.click("ele_Sports64212927468313", 1);
		tg.click("ele_Reading66212927468313", 1);
		tg.click("ele_Music68212927468313", 1);
		tg.type("ele_CurrentAddress73212927468313", "123 Main Street");
		tg.type("ele_State77212927468313", "California");
		tg.pressKey(ENTER, 1);
		tg.type("ele_City80212927468313", "Los Angeles");
		tg.pressKey(ENTER, 1);
		tg.click("ele_Submit81212927468313", 1);
		tg.wait("ele_Thanksforsubmittingthediv84213039795959", ComparisonType.IS_VISIBLE);
		tg.check.contains("ele_StudentNametd88213039795959","John Doe");
		tg.check.contains("ele_StudentEmailtd90213039795959","john.doe@example.com");
		tg.check.contains("ele_Gendertd92213039795959","Male");
		tg.check.contains("ele_Mobiletd94213039795959","9876543210");
		tg.check.contains("ele_DateofBirthtd96213039795959","08 July,2026");
		tg.check.contains("ele_Hobbiestd99213039795959","Sports, Reading, Music");
		tg.check.contains("ele_Addresstd101213039795959","123 Main Street, Springfield");
		tg.check.contains("ele_StateandCitytd102213039795959","California Los Angeles");
		tg.click("ele_Close103213039795959", 1);
		tg.close();
	}
}