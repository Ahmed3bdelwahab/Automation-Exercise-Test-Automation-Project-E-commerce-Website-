package com.DemoBlaze;

import com.DemoBlaze.utils.dataReader.PropertyReader;
import com.DemoBlaze.utils.logs.LogsManager;

import java.io.File;

import static org.aspectj.util.FileUtil.copyFile;

public class FileUtils {
    private static final String USER_DIR = PropertyReader.getProperty("user.dir") + File.separator;

    private FileUtils() {
        // Private constructor to prevent instantiation
    }


    //Renaming
    public static void renameFile(String oldName, String newName) {
        try {
            var targetFile = new File(oldName);
            String targetDirectory = targetFile.getParentFile().getAbsolutePath();
            File newFile = new File(targetDirectory + File.separator + newName);
            if (!targetFile.getPath().equals(newFile.getPath())) {
                copyFile(targetFile, newFile);
                org.apache.commons.io.FileUtils.deleteQuietly(targetFile);
                LogsManager.info("Target File Path: \"" + oldName + "\", file was renamed to \"" + newName + "\".");
            } else {
                LogsManager.info("Target File Path: \"" + oldName + "\", already has the desired name \"" + newName + "\".");
            }
        } catch (Exception e) {
            LogsManager.error(e.getMessage());
        }
    }


    //creating Directory
    public static void createDirectory(String path) {
        try {
            File file = new File(USER_DIR + path);
            if (!file.exists()) {
                file.mkdirs();
                LogsManager.info("Directory created successfully: " + path);
            }

        } catch (Exception e) {
            LogsManager.error("Error while creating directory: " + path, e.getMessage());
        }
    }

    //force delete
    public static void forceDelete(File file) {
        try {
            org.apache.commons.io.FileUtils.forceDelete(file);
            LogsManager.info("File deleted successfully: " + file.getAbsolutePath());

        } catch (Exception e) {
            LogsManager.error("Error while deleting file: " + file.getAbsolutePath(), e.getMessage());
        }
    }

    //clearing directory
    public static void cleanDirectory(File file) {
        try {
            org.apache.commons.io.FileUtils.deleteQuietly(file);//deleteQuietly skip if the file in use

        } catch (Exception e) {
            LogsManager.error("Error while cleaning directory: " + file.getAbsolutePath(), e.getMessage());
        }
    }

    //check if the file exists
    public static boolean isFileExists(String fileName) {
        String downloadPath = System.getProperty("user.dir") + File.separator + "/src/test/resources/downloads/";

        File file = new File(downloadPath + fileName);
        return file.exists();
    }

    //wait for file download
    public static boolean isFileExist(String fileName, int numberOfRetries) {
        boolean isFileExist = false;
        int i = 0;
        while (i < numberOfRetries) {
            try {
                String filePath = USER_DIR + "src/test/resources/downloads/";
                isFileExist = new File(filePath + fileName).getAbsoluteFile().exists();
            } catch (Exception e) {
                LogsManager.error("Error while checking file existence: " + fileName, e.getMessage());
            }
            if (!isFileExist) {
                try {
                    Thread.sleep(500);
                } catch (Exception e) {
                    LogsManager.error("Error while waiting for file: " + fileName, e.getMessage());
                }
            }
            i++;
        }
        return isFileExist;
    }

}
