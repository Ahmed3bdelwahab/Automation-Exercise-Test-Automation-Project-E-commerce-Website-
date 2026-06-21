package com.DemoBlaze.listeners;

import com.DemoBlaze.drivers.UITest;
import com.DemoBlaze.drivers.WebDriverProvider;
import com.DemoBlaze.media.ScreenRecordManager;
import com.DemoBlaze.media.ScreenshotsManager;
import com.DemoBlaze.utils.dataReader.PropertyReader;
import com.DemoBlaze.utils.logs.LogsManager;
import com.DemoBlaze.utils.report.AllureAttachmentManager;
import com.DemoBlaze.utils.report.AllureConstants;
import com.DemoBlaze.utils.report.AllureEnvironmentManager;
import com.DemoBlaze.utils.report.AllureReportGenerator;
import com.DemoBlaze.validations.Validation;
import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.*;

import java.io.File;

public class TestNGListeners implements ISuiteListener, IExecutionListener, IInvokedMethodListener, ITestListener {

    private static final Logger log = LoggerFactory.getLogger(TestNGListeners.class);

    public void onStart(ISuite suite) {
        suite.getXmlSuite().setName("Automation Exercise");
    }

    public void onExecutionStart() {
        LogsManager.info("Test Execution started");
        cleanTestOutputDirectories();
        LogsManager.info("Test output directories cleaned");
        createTestOutputDirectories();
        LogsManager.info("Test output directories created");
        PropertyReader.loadproperties();
        LogsManager.info("Properties file loaded");
        AllureEnvironmentManager.setEnvironmentVariables();
        LogsManager.info("Allure environment variables set");

    }

    public void onExecutionFinish() {
        AllureReportGenerator.generateReports(false);
        AllureReportGenerator.copyHistory();
        AllureReportGenerator.generateReports(true);
        AllureReportGenerator.openReport(AllureReportGenerator.renameReport());
        LogsManager.info("Test Execution finished and Allure report generated");

    }


    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            //if (testResult.getInstance() instanceof UITest) {
            ScreenRecordManager.startRecording();
            //}
            LogsManager.info("test case" + testResult.getName() + " started");
        }
    }

    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {

        WebDriver driver = null;
        if (method.isTestMethod()) {
            if (testResult.getInstance().getClass().isAnnotationPresent(UITest.class)) {
                ScreenRecordManager.stopRecording(testResult.getName());

                if (testResult.getInstance() instanceof WebDriverProvider provider)
                    driver = provider.getWebDriver();

                switch (testResult.getStatus()) {
                    case ITestResult.SUCCESS ->
                            ScreenshotsManager.takeFullPageScreenshot(driver, "passed" + testResult.getName());
                    case ITestResult.FAILURE ->
                            ScreenshotsManager.takeFullPageScreenshot(driver, "failed" + testResult.getName());
                    case ITestResult.SKIP ->
                            ScreenshotsManager.takeFullPageScreenshot(driver, "skipped" + testResult.getName());
                }
                AllureAttachmentManager.attachRecords(testResult.getTestName());
            }
            Validation.assertAll(testResult);
            AllureAttachmentManager.attachLogs();
        }
    }


    public void onTestSuccess(ITestResult result) {
        LogsManager.info("test case" + result.getName() + " passed");
    }

    public void onTestFailure(ITestResult result) {
        LogsManager.info("test case" + result.getName() + " failed");
    }

    public void onTestSkipped(ITestResult result) {
        LogsManager.info("test case" + result.getName() + " skipped");
    }


    //cleaning and creating dirs (logs, screenshots, records, allure-results) before the test execution
    private void cleanTestOutputDirectories() {
        //this is added new
        LogManager.shutdown();

        com.DemoBlaze.FileUtils.cleanDirectory(AllureConstants.RESULTS_FOLDER.toFile());
        com.DemoBlaze.FileUtils.cleanDirectory(new File(ScreenshotsManager.SCREENSHOTS_PATH));
        com.DemoBlaze.FileUtils.cleanDirectory(new File(ScreenRecordManager.RECORDINGS_PATH));
        com.DemoBlaze.FileUtils.cleanDirectory(new File("src/test/resources/downloads/"));
        com.DemoBlaze.FileUtils.forceDelete(new File(LogsManager.LOGS_PATH + File.separator + "logs.log"));
    }

    private void createTestOutputDirectories() {
        com.DemoBlaze.FileUtils.createDirectory(ScreenshotsManager.SCREENSHOTS_PATH);
        com.DemoBlaze.FileUtils.createDirectory(ScreenRecordManager.RECORDINGS_PATH);
        com.DemoBlaze.FileUtils.createDirectory("src/test/resources/downloads/");
    }
}
