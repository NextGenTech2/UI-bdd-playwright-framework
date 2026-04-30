package com.ui.framework.utils;

import com.microsoft.playwright.Download;
import com.microsoft.playwright.FileChooser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.nio.file.Path;

/**
 * Utility class for handling file uploads and downloads.
 */
public class FileUtils {

    /**
     * Uploads a file using the FileChooser dialog.
     * Useful when clicking a button/icon opens the OS file picker.
     */
    public static void uploadFile(Page page, Locator triggerLocator, Path filePath) {
        FileChooser fileChooser = page.waitForFileChooser(triggerLocator::click);
        fileChooser.setFiles(filePath);
    }

    /**
     * Uploads multiple files using the FileChooser dialog.
     */
    public static void uploadMultipleFiles(Page page, Locator triggerLocator, Path[] filePaths) {
        FileChooser fileChooser = page.waitForFileChooser(triggerLocator::click);
        fileChooser.setFiles(filePaths);
    }

    /**
     * Uploads a file directly to an input element (<input type="file">).
     * This is faster and preferred if the input element is accessible in the DOM.
     */
    public static void setInputFile(Locator inputLocator, Path filePath) {
        inputLocator.setInputFiles(filePath);
    }

    /**
     * Triggers a download, waits for it to complete, and saves it to the specified directory.
     * 
     * @param page                   The Playwright Page instance
     * @param downloadTriggerLocator The locator to click to start the download
     * @param destinationDir         The directory where the file should be saved
     * @return The final Path where the file was saved
     */
    public static Path downloadFile(Page page, Locator downloadTriggerLocator, Path destinationDir) {
        Download download = page.waitForDownload(downloadTriggerLocator::click);
        Path destinationPath = destinationDir.resolve(download.suggestedFilename());
        download.saveAs(destinationPath);
        return destinationPath;
    }
}