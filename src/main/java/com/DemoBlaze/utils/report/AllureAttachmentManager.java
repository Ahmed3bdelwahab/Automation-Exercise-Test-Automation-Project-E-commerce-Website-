package com.DemoBlaze.utils.report;

import com.DemoBlaze.media.ScreenRecordManager;
import com.DemoBlaze.utils.logs.LogsManager;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.LoggerContext;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

import static com.DemoBlaze.utils.dataReader.PropertyReader.getProperty;

public class AllureAttachmentManager {
    //attach screenshots,logs,records

    //screenshots
    public static void attachScreenshot(String name, String path) {

        try {
            Path screenshot = Path.of(path);
            if (Files.exists(screenshot)) {
                Allure.addAttachment(name, Files.newInputStream(screenshot));
            } else {
                LogsManager.error("Screenshot file not found: " + path);
            }
        } catch (Exception e) {
            LogsManager.error("Failed to attach screenshot: " + e.getMessage());
        }
    }

    //logs
    public static void attachLogs() {
        try {
            LogManager.shutdown();
            File logFile = new File(LogsManager.LOGS_PATH + "logs.log");
            ((LoggerContext) LogManager.getContext(false)).reconfigure();
            if (logFile.exists()) {
                Allure.addAttachment("logs.log", Files.readString(logFile.toPath()));
            }
        } catch (Exception e) {
            LogsManager.error("Failed to attach logs: " + e.getMessage());
        }
    }


    //records
    public static void attachRecords(String testMethodName) {
        if (getProperty("recordTests").equalsIgnoreCase("true")) {
            try {
                File record = new File(ScreenRecordManager.RECORDINGS_PATH + testMethodName);
                if (record != null && record.getName().endsWith(".mp4")) {
                    Allure.addAttachment(testMethodName, "video/.mp4", Files.newInputStream(record.toPath()), ".mp4");
                }
            } catch (Exception e) {
                LogsManager.error("Failed to attach video: " + e.getMessage());
            }
        }
    }
}
