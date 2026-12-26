package utils;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public final class ScreenshotUtil {

    private ScreenshotUtil() {
    }

    public static void captureScreenshot(WebDriver driver, String testName) {
        if (driver == null) {
            return;
        }

        try {
            Path screenshotDirectory = Paths.get("test-output", "screenshots");
            Files.createDirectories(screenshotDirectory);

            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            String safeTestName = testName.replaceAll("[^a-zA-Z0-9-_]", "_");
            Path destination = screenshotDirectory.resolve(safeTestName + ".png");

            Files.copy(source.toPath(), destination,
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Screenshot saved: " + destination.toAbsolutePath());
        } catch (Exception exception) {
            System.err.println("Could not capture screenshot: "
                    + exception.getMessage());
        }
    }
}
