package com.DemoBlaze.utils.report;

import com.DemoBlaze.utils.OSUtils;
import com.DemoBlaze.utils.TerminalUtils;
import com.DemoBlaze.utils.logs.LogsManager;
import org.jsoup.Jsoup;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class AllureBinaryManager {

    //download ZIP file for allure
    private static Path downloadZip(String version) {
        try {

            String url = AllureConstants.ALLURE_ZIP_BASE_URL + version + "/allure-commandline-" + version + ".zip";
            Path zipFile = Paths.get(AllureConstants.EXTRACTION_DIR.toString(), "allure-" + version + ".zip");
            if (!Files.exists(zipFile)) {
                Files.createDirectories(AllureConstants.EXTRACTION_DIR);
                try (BufferedInputStream in = new BufferedInputStream(new URI(url).toURL().openStream());
                     OutputStream out = Files.newOutputStream(zipFile)) {
                    in.transferTo(out);
                } catch (Exception e) {
                    LogsManager.error("Failed to download Allure binary: " + e.getMessage());

                }
            }
            return zipFile;
        } catch (Exception e) {
            LogsManager.error("Failed to download Allure binary for version: " + e.getMessage());
            return Paths.get("");
        }

    }

    //extract ZIP file for allure
    private static void extractZip(Path zipFile) {
        try (ZipInputStream zipInputStream = new ZipInputStream(Files.newInputStream(zipFile))) {
            ZipEntry entry;
            while ((entry = zipInputStream.getNextEntry()) != null) {
                Path filepath = Paths.get(AllureConstants.EXTRACTION_DIR.toString(), File.separator, entry.getName());
                if (entry.isDirectory()) {
                    Files.createDirectories(filepath);
                } else {
                    Files.createDirectories(filepath.getParent());
                    Files.copy(zipInputStream, filepath);

                }
            }
        } catch (Exception e) {
            LogsManager.error("Failed to extract Allure binary: " + e.getMessage());
        }

    }

    public static void downloadAndExtract() {
        try {
            String version = LazyHolder.VERSION;
            Path extractedDir = Paths.get(AllureConstants.EXTRACTION_DIR.toString(), "allure-" + version);
            if (Files.exists(extractedDir)) {
                LogsManager.info("Allure binary already exists for version: " + version);
                return;
            }
            //gives execute permission to the binary if not on windows
            if (!OSUtils.getCurrentOS().equals(OSUtils.OS.WINDOWS)) {
                TerminalUtils.executeTerminalCommand("chmod", "u+x" + AllureConstants.USER_DIR.toString());
            }

            Path zipFile = downloadZip(version);
            extractZip(zipFile);
            LogsManager.info("Allure binary downloaded and extracted successfully for version: " + version);


            //gives execute permission to the binary if not on windows
            if (!OSUtils.getCurrentOS().equals(OSUtils.OS.WINDOWS)) {
                TerminalUtils.executeTerminalCommand("chmod", "u+x" + getExecutable().toString());
            }
            Files.deleteIfExists(Files.list(AllureConstants.EXTRACTION_DIR).filter(path -> path.toString().endsWith(".zip")).findFirst().orElse(null));
        } catch (Exception e) {
            LogsManager.error("Failed to download and extract Allure binary: " + e.getMessage());
        }

    }

    public static Path getExecutable() {
        String version = LazyHolder.VERSION;
        Path binaryPath = Paths.get(AllureConstants.EXTRACTION_DIR.toString(), "allure-" + version, "bin", "allure");
        return OSUtils.getCurrentOS() == OSUtils.OS.WINDOWS
                ? binaryPath.resolveSibling(binaryPath.getFileName() + ".bat")
                : binaryPath;
    }

    private static class LazyHolder {
        static final String VERSION = resolveVersion();

        private static String resolveVersion() {
            try {
                String url = Jsoup.connect("https://github.com/allure-framework/allure2/releases/latest")
                        .followRedirects(true).execute().url().toString();
                return url.split("/tag/")[1];

            } catch (Exception e) {
                throw new IllegalStateException("Unable to resolve Allure version.", e);
            }

        }
    }
}
