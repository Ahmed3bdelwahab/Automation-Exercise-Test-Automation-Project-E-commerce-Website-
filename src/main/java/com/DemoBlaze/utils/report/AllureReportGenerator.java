package com.DemoBlaze.utils.report;

import com.DemoBlaze.utils.OSUtils;
import com.DemoBlaze.utils.TerminalUtils;
import com.DemoBlaze.utils.TimeManager;
import com.DemoBlaze.utils.logs.LogsManager;
import org.apache.commons.io.FileUtils;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static com.DemoBlaze.utils.dataReader.PropertyReader.getProperty;
import static com.DemoBlaze.utils.report.AllureConstants.HISTORY_FOLDER;
import static com.DemoBlaze.utils.report.AllureConstants.RESULTS_HISTORY_FOLDER;

public class AllureReportGenerator {

    //generate allure report
    public static void generateReports(boolean isSingleFile) {

        Path outputFolder = isSingleFile ? AllureConstants.REPORT_PATH : AllureConstants.FULL_REPORT_PATH;
        //allure generate -o reports --single-file --clean
        List<String> command = new ArrayList<>(List.of(
                AllureBinaryManager.getExecutable().toString(),
                "generate",
                AllureConstants.RESULTS_FOLDER.toString(),
                "-o", outputFolder.toString(),
                "--clean"
        ));
        if (isSingleFile) command.add("--single-file");
        TerminalUtils.executeTerminalCommand(command.toArray(new String[0]));

    }

    //rename report file toAllureReport_timestamp.html
    public static String renameReport() {
        String newFileName = AllureConstants.REPORT_PREFIX + TimeManager.getTimestamp() + AllureConstants.REPORT_EXTENSION;
        com.DemoBlaze.FileUtils.renameFile(AllureConstants.REPORT_PATH.resolve(AllureConstants.INDEX_HTML).toString(), newFileName);
        return newFileName;
    }

    //open allure report
    public static void openReport(String reportFileName) {
        if (!getProperty("executionType").toLowerCase().contains("local")) return;
        Path reportPath = AllureConstants.REPORT_PATH.resolve(reportFileName);
        switch (OSUtils.getCurrentOS()) {
            case WINDOWS -> TerminalUtils.executeTerminalCommand("cmd", "/c", "start", reportPath.toString());
            case MAC, LINUX -> TerminalUtils.executeTerminalCommand("open", reportPath.toString());
            default -> LogsManager.warn("Opening allure report is not supported on this OS.");
        }
    }

    //copy history to result folder
    public static void copyHistory() {
        try {
            FileUtils.copyDirectory(HISTORY_FOLDER.toFile(), RESULTS_HISTORY_FOLDER.toFile());
        } catch (Exception e) {
            LogsManager.error("Failed to copy allure history: " + e.getMessage());
        }
    }

}
