package StepDefinition;

import Utils.CommonMethods;
import Utils.DBUtils;
import org.junit.After;
import org.junit.Before;

public class Hooks extends CommonMethods {
    @Before
    public void start() {
        openBrowser();
        DBUtils.createConnection();
    }
    @After
    public void end() {
        DBUtils.closeConnection();
        closeBrowser();
    }
}
