import com.mongodb.*;
import org.bson.BsonDocument;
import org.bson.BsonInt64;
import org.bson.Document;
import org.bson.conversions.Bson;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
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

class Dedfs {

	public static void dedfs() {
				tg.wait("ele_emailaddre838", ComparisonType.IS_VISIBLE);
				tg.click("ele_emailaddre838", 1, true);
				tg.wait("ele_r32ekqtmap698", ComparisonType.IS_VISIBLE);
				tg.click("ele_r32ekqtmap698", 1, true);
				tg.wait("ele_r32ekqtmap698", ComparisonType.IS_VISIBLE);
				tg.type("ele_r32ekqtmap698", "gdfgdfgdfg", true);
				tg.wait("ele_r33ekqtmap638", ComparisonType.IS_VISIBLE);
				tg.click("ele_r33ekqtmap638", 1, true);
				tg.wait("ele_r33ekqtmap638", ComparisonType.IS_VISIBLE);
				tg.typeEncrypted("ele_r33ekqtmap638", "6gghS9JBJdO1Ncly/qNOVQ==:MTIzNDU2Nzg5MTAxMTEyMQ==", true);
				tg.wait("ele_login308", ComparisonType.IS_VISIBLE);
				tg.click("ele_login308", 1, true);
	}
}