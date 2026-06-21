package com.DemoBlaze.utils.logs;

import com.DemoBlaze.utils.report.AllureConstants;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;

public class LogsManager {
    public static final String LOGS_PATH = AllureConstants.USER_DIR + "/test-output/Logs/";

    private static org.apache.logging.log4j.core.Logger logger() {
        return (Logger) LogManager.getLogger(Thread.currentThread().getStackTrace()[3].getClassName());
    }

    //String.join("",message) instead of message to ---> avoid the issue of message being treated as an array of characters and logged as individual characters instead of a single string message
    public static void info(String... message) {
        logger().info(String.join("", message));
    }

    public static void error(String... message) {
        logger().error(String.join("", message));
    }

    public static void warn(String... message) {
        logger().warn(String.join("", message));
    }

    public static void debug(String... message) {
        logger().debug(String.join("", message));
    }

    public static void fatal(String... message) {
        logger().fatal(String.join("", message));
    }
}
