package utils;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.*;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class Hooks {

    @Before
    public void setup(Scenario scenario) {

        DriverManager.getDriver();

        ErrorTracker.clear();

        StepTracker.setCurrentStep("");

        ExtentTest test =
                ExtentManager.getInstance()
                        .createTest(scenario.getName());

        ExtentTestManager.setTest(test);
    }

    @AfterStep
    public void takeScreenshotAfterStep() {

        try {

            File screenshotsDir = new File("build/screenshots");

            if (!screenshotsDir.exists()) {
                screenshotsDir.mkdirs();
            }

            String fileName =
                    System.currentTimeMillis() + ".png";

            File screenshot =
                    ((TakesScreenshot) DriverManager.getDriver())
                            .getScreenshotAs(OutputType.FILE);

            File destination =
                    new File(screenshotsDir, fileName);

            Files.copy(
                    screenshot.toPath(),
                    destination.toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );

            String stepName = StepTracker.getCurrentStep();

            ExtentTestManager.getTest().info(
                    stepName,
                    MediaEntityBuilder
                            .createScreenCaptureFromPath(
                                    "../screenshots/" + fileName
                            )
                            .build()
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @After
    public void tearDown(Scenario scenario) {

        try {

            if (scenario.isFailed()) {

                Throwable error = ErrorTracker.getError();

                String failedStep = StepTracker.getCurrentStep();

                File screenshotsDir =
                        new File("build/screenshots");

                screenshotsDir.mkdirs();

                String fileName =
                        "FAILED_" +
                                System.currentTimeMillis() +
                                ".png";

                File screenshot =
                        ((TakesScreenshot) DriverManager.getDriver())
                                .getScreenshotAs(OutputType.FILE);

                File destination =
                        new File(screenshotsDir, fileName);

                Files.copy(
                        screenshot.toPath(),
                        destination.toPath(),
                        StandardCopyOption.REPLACE_EXISTING
                );

                ExtentTestManager.getTest()
                        .fail("Scenario Failed");

                ExtentTestManager.getTest()
                        .fail("Step: " + failedStep);

                if (error != null) {

                    String errorMessage = error.getMessage()
                            .replace("<", "&lt;")
                            .replace(">", "&gt;");

                    ExtentTestManager.getTest()
                            .fail("Error: " + errorMessage);

                } else {

                    ExtentTestManager.getTest()
                            .fail("Error: Unknown Error");
                }

                ExtentTestManager.getTest()
                        .fail(
                                MediaEntityBuilder
                                        .createScreenCaptureFromPath(
                                                "../screenshots/" + fileName
                                        )
                                        .build()
                        );

            } else {

                ExtentTestManager.getTest()
                        .pass("Scenario Passed");
            }

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            ExtentManager.getInstance().flush();
            DriverManager.quitDriver();
        }
    }
}