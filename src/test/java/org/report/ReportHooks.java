package org.report;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.*;
import org.config.AppiumServerManager;

public class ReportHooks {

    private static ExtentReports extend;
    private static ThreadLocal<ExtentTest> current = new ThreadLocal<>();

    @BeforeAll
    public static void beforeAll() {
        AppiumServerManager.start();
        extend = ExtendManager.getInstance();
        System.out.println("✅ ExtentReports initialized!");
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        if (extend == null) {
            extend = ExtendManager.getInstance();
        }
        ExtentTest test = extend.createTest(scenario.getName());
        current.set(test);
        System.out.println("➡️ Scenario started: " + scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) {

        ExtentTest test = current.get();
        if (test != null) {
            if (scenario.isFailed()) {
                test.fail("❌ Scenario failed: " + scenario.getName());
            } else {
                test.pass("✅ Scenario passed: " + scenario.getName());
            }
        }
        current.remove();
        System.out.println("⬅️ Scenario finished: " + scenario.getName());
    }

    @AfterAll
    public static void afterAll() {
        AppiumServerManager.stop();
        if (extend != null) {
            try {
                extend.flush();
                System.out.println("📄 Extent report flushed successfully!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static ExtentTest getTest() {
        return current.get();
    }
}
