package com.tbtester.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ScreenshotUtil - Utility for capturing screenshots during test execution
 */
public class ScreenshotUtil {
    private static final Logger logger = LogManager.getLogger(ScreenshotUtil.class);
    private static final String SCREENSHOT_DIR = "screenshots/";

    /**
     * Take screenshot and save to file
     */
    public static String takeScreenshot(WebDriver driver, String screenshotName) {
        try {
            // Create screenshots directory if it doesn't exist
            File screenshotDir = new File(SCREENSHOT_DIR);
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            // Generate timestamp for unique filename
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            String filename = screenshotName + "_" + timestamp + ".png";
            String filePath = SCREENSHOT_DIR + filename;

            // Take screenshot
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);
            File destinationFile = new File(filePath);

            // Copy screenshot to destination
            FileUtils.copyFile(sourceFile, destinationFile);

            logger.info("Screenshot saved: " + filePath);
            return filePath;

        } catch (IOException e) {
            logger.error("Error taking screenshot", e);
            return null;
        }
    }

    /**
     * Take screenshot with default naming
     */
    public static String takeScreenshot(WebDriver driver) {
        return takeScreenshot(driver, "screenshot");
    }

    /**
     * Clear screenshots directory
     */
    public static void clearScreenshots() {
        try {
            FileUtils.deleteDirectory(new File(SCREENSHOT_DIR));
            logger.info("Screenshots directory cleared");
        } catch (IOException e) {
            logger.error("Error clearing screenshots directory", e);
        }
    }
}
