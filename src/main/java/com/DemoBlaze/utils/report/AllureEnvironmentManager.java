package com.DemoBlaze.utils.report;

import com.DemoBlaze.utils.logs.LogsManager;
import com.google.common.collect.ImmutableMap;

import java.io.File;

import static com.DemoBlaze.utils.dataReader.PropertyReader.getProperty;
import static com.github.automatedowl.tools.AllureEnvironmentWriter.allureEnvironmentWriter;

public class AllureEnvironmentManager {



    public static void setEnvironmentVariables() {
        allureEnvironmentWriter(
                ImmutableMap.<String, String>builder()
                        // استخدم System.getProperty للـ OS والـ Java
                        .put("OS", System.getProperty("os.name"))
                        .put("Java version", System.getProperty("java.version"))

                        // الباقي خليهم من الـ PropertyReader بتاعك (تأكد إن الأسماء مطابقة للملف)
                        .put("Browser", getProperty("browserType"))
                        .put("Execution Type", getProperty("executionType"))
                        .put("URL", getProperty("baseUrlWeb")) // تأكد هي baseUrl ولا baseUrlWeb في ملفك
                        .build(),
                AllureConstants.RESULTS_FOLDER.toString() + File.separator
        );
        LogsManager.info("Allure environment variables have been set successfully.");
        AllureBinaryManager.downloadAndExtract();
    }
}
