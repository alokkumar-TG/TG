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

class fnmetroappiosprodenvironment {

	public static void fnmetroappiosprodenvironment() {
		tg.wait(2);
		if(tg.performAssert("ele_MetroAppIOSBtnAppEnvironment", ComparisonType.IS_VISIBLE)){
		tg.click("ele_MetroAppIOSBtnAppEnvironment", 1);
		tg.check.isVisible("ele_MetroAppIOSBtnProduction");
		tg.click("ele_MetroAppIOSBtnProduction", 1);
		tg.click("ele_MetroAppIOSBtnSave", 1);
		tg.check.isVisible("ele_MetroAppIOSBtnProceed");
		tg.click("ele_MetroAppIOSBtnProceed", 1);
		}
		tg.wait(5);
		if(tg.performAssert("ele_LetsgetstartedStaticText1784056306790", ComparisonType.IS_VISIBLE)){
		tg.check.isVisible("ele_LetsgetstartedStaticText1784056306790");
		tg.click("ele_LetsgetstartedStaticText1784056306790", 1);
		}
		tg.wait("ele_MetroAppIOSTextboxEnterPINTextbox", ComparisonType.IS_VISIBLE);
		tg.check.isVisible("ele_MetroAppIOSBtnForgotPIN");
		tg.click("ele_MetroAppIOSBtnForgotPIN", 1);
		tg.wait(5);
		tg.check.isVisible("ele_MetroAppIOSTexttextFieldAnswer1");
		tg.click("ele_MetroAppIOSTexttextFieldAnswer1", 1);
		tg.type("ele_MetroAppIOSTexttextFieldAnswer1", "Test", true);
		tg.check.isVisible("ele_MetroAppIOSTexttextFieldAnswer2");
		tg.click("ele_MetroAppIOSTexttextFieldAnswer2", 1);
		tg.type("ele_MetroAppIOSTexttextFieldAnswer2", "Test", true);
		tg.check.isVisible("ele_MetroAppIOSTexttextFieldAnswer3");
		tg.click("ele_MetroAppIOSTexttextFieldAnswer3", 1);
		tg.type("ele_MetroAppIOSTexttextFieldAnswer3", "Test", true);
		tg.click("ele_taponrandomtext", 1);
		tg.wait("ele_MetroAppIOSBtnSubmit", ComparisonType.IS_VISIBLE, 15);
		tg.click("ele_MetroAppIOSBtnSubmit", 1);
		// [DISABLED] tg.wait("ele_ButtonSubmitatsecurityquestions", ComparisonType.IS_VISIBLE, 10);
		// [DISABLED] tg.click("ele_MetroAppIOSBtnSubmit", 1);
		tg.wait(5);
		tg.wait("ele_UpdateaccountPIN", ComparisonType.IS_VISIBLE);
		tg.check.isVisible("ele_MetroAppIOSTextEnterdigitaccountPIN1");
		tg_String var_OTP = "'Null'";
		START_CUSTOM_SCRIPT;
		String pin = null;
		try{
		while (pin == null) {
		// Generate random 6 digit PIN
		    int len = ThreadLocalRandom.current().nextInt(6, 7);
		    StringBuilder sb = new StringBuilder();
		    sb.append(ThreadLocalRandom.current().nextInt(1, 10));
		    for (int i = 1; i < len; i++) sb.append(ThreadLocalRandom.current().nextInt(0, 10));
		    pin = sb.toString();
		// Repetitive: 3+ same digit in a row (111, 111222, 111111)
		    if (pin.matches(".*(.)\\1{2,}.*")) { pin = null; continue; }
		// Repeating sequence: first half = second half (123123, 20082008)
		    if (pin.matches("^(.+)\\1+$")) { pin = null; continue; }
		// Sequential: 3+ ascending or descending (01234567, 123, 987)
		    for (int i = 0; i <= pin.length() - 3; i++) {
		        int a = pin.charAt(i)-'0', b = pin.charAt(i+1)-'0', c = pin.charAt(i+2)-'0';
		        if ((b-a == 1 && c-b == 1) || (b-a == -1 && c-b == -1)) { pin = null; break; }
		    }
		}
		}catch(Exception e){
		    System.out.println("Sometime Happen while Generate PIN" + e.getMessage());
		    e.printStackTrace();
		}
		var_OTP = pin;
		System.out.println("Generated OTP: " + pin);
		System.out.println("Stored in var_OTP");
		END_CUSTOM_SCRIPT;
		// [DISABLED] tg.wait("ele_MetroAppIOSTextEnterdigitaccountPIN1", ComparisonType.IS_VISIBLE);
		tg.type("ele_MetroAppIOSTextEnterdigitaccountPIN1", var_OTP, true);
		tg.wait("ele_MetroAppIOSTextConfirmdigitaccountPIN2", ComparisonType.IS_VISIBLE);
		tg.type("ele_MetroAppIOSTextConfirmdigitaccountPIN2", var_OTP, true);
		var_NPEPIN = tg.saveToVariable("ele_MetroAppIOSTextConfirmdigitaccountPIN2", var_NPEPIN);
		tg.wait("ele_MetroAppIOSBtnContinue", ComparisonType.IS_VISIBLE);
		tg.click("ele_MetroAppIOSBtnContinue", 1);
		tg.wait(5);
		if(tg.performAssert("ele_ErrorPINdoesntmeetrequirem", ComparisonType.IS_VISIBLE)){
		START_CUSTOM_SCRIPT;
		String pin2 = null;
		try{
		while (pin2 == null) {
		    // Generate random 6 digit PIN
		    int len2 = ThreadLocalRandom.current().nextInt(6, 7);
		    StringBuilder sb2 = new StringBuilder();
		    sb2.append(ThreadLocalRandom.current().nextInt(1, 10));
		    for (int i = 1; i < len2; i++) sb2.append(ThreadLocalRandom.current().nextInt(0, 10));
		    pin2 = sb2.toString();
		    // Repetitive: 3+ same digit in a row (111, 111222, 111111)
		    if (pin2.matches(".*(.)\\1{2,}.*")) { pin2 = null; continue; }
		    // Repeating sequence: first half = second half (123123, 20082008)
		    if (pin2.matches("^(.+)\\1+$")) { pin2 = null; continue; }
		    // Sequential: 3+ ascending or descending (01234567, 123, 987)
		    for (int i = 0; i <= pin.length() - 3; i++) {
		        int a = pin2.charAt(i)-'0', b = pin2.charAt(i+1)-'0', c = pin2.charAt(i+2)-'0';
		        if ((b-a == 1 && c-b == 1) || (b-a == -1 && c-b == -1)) { pin2 = null; break; }
		    }
		}
		}catch(Exception e){
		    System.out.println("Sometime Happen while Generate PIN" + e.getMessage());
		    e.printStackTrace();
		}
		var_OTP = pin2;
		System.out.println("Generated OTP: " + pin2);
		System.out.println("Stored in var_OTP");
		END_CUSTOM_SCRIPT;
		tg.type("ele_MetroAppIOSTextEnterdigitaccountPIN1", var_OTP, true);
		tg.type("ele_MetroAppIOSTextConfirmdigitaccountPIN2", var_OTP, true);
		tg.click("ele_MetroAppIOSBtnContinue", 1);
		}
		if(tg.performAssert("ele_MetroAppIOSTextboxEnterPINTextbox", ComparisonType.IS_VISIBLE)){
		tg.click("ele_MetroAppIOSTextboxEnterPINTextbox");
		tg.type("ele_MetroAppIOSTextboxEnterPINTextbox", var_OTP, true);
		tg.click("ele_MetroAppIOSBtnLogin");
		}
	}
}