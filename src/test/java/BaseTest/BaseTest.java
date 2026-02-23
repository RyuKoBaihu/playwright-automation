package BaseTest;

import com.microsoft.playwright.*;
import config.PlaywrightFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {

    protected BrowserContext context;
    protected Page page;

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        context = PlaywrightFactory.getContext();
        page = context.newPage();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (context != null) {
            context.close();
        }
        PlaywrightFactory.cleanup();
    }
}
