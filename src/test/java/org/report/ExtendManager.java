package org.report;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtendManager {

    private static ExtentReports extent;
    private static String reportPath;

    public static ExtentReports getInstance() {


        //testRemove

        if (extent != null) return extent;
        try {
            Path reportsDir = Path.of(System.getProperty("user.dir"), "report");
            Files.createDirectories(reportsDir);

            System.out.println("Working directory: " + System.getProperty("user.dir"));
            System.out.println("Creating reports folder at: " + reportsDir.toAbsolutePath());

            String ts = new SimpleDateFormat("yyyy-MM-dd__HH-mm-ss").format(new Date());
            reportPath = reportsDir.resolve("AutomationExtendReport_" + ts + ".html").toString();

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);



            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Environment", "Production");

        } catch (Exception e) {
            System.out.println("ExtendManager failed!");
            extent = new ExtentReports();
        }

        return extent;
    }

    public static void logStepWithScreenshot(ExtentTest scenarioTest,
                                             AppiumDriver driver,
                                             String stepText,
                                             boolean isPass,
                                             Throwable errorIfAny) {
        if (scenarioTest == null) return;
        ExtentTest node = scenarioTest.createNode(stepText != null ? stepText : "Step");

        String clean = sanitize(stepText);
        String ts = new SimpleDateFormat("yyyy_MM_dd___HH_mm_ss").format(new Date());

        try {
            String relPath = null;
            if (driver instanceof TakesScreenshot) {
                byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Path dir = Path.of(System.getProperty("user.dir"), "report", "screenshots");
                Files.createDirectories(dir);

                String fileName = clean + "_" + ts + "_" + System.nanoTime() + ".png";
                Path file = dir.resolve(fileName);
                Files.write(file, png);
                relPath = ("screenshots/" + fileName).replace('\\', '/');
            }

            if(isPass){
                if(relPath!=null){
                    node.pass("Step passed!", MediaEntityBuilder.createScreenCaptureFromPath(relPath, clean).build());
                }else{
                    node.pass("Step passed without screenshot");
                }
            }else{
                String msg = (errorIfAny == null ? "Step failed" : "Step failed: " + errorIfAny.getMessage());

                if(relPath!=null){
                    node.fail(msg, MediaEntityBuilder.createScreenCaptureFromPath(relPath, clean).build());
                }else{
                    node.fail(msg);
                }
            }
        }catch(Exception e){
            if(isPass)node.pass("Step passed (screenshot write failed: " + e + ")");
            else node.fail("Step failed (screenshot write failed: " + e + ")");
        }





    }

//    private static String sanitize(String s){
//        if(s == null || s.isBlank()) return  "Step";
//        return s.replace("[^a-zA-Z0-9-_\\.\\S]", "_").trim().replaceAll("\\s+", "_");
//    }

    private static String sanitize(String s) {
        if (s == null || s.isBlank()) return "Step";
        return s.replaceAll("[^a-zA-Z0-9-_\\.]", "_")
                .trim()
                .replaceAll("\\s+", "_");
    }



}
