package com.indiamart.qa.Listeners;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.indiamart.qa.Utils.extentReporter;
import com.indiamart.qa.Utils.utilities;
import io.appium.java_client.android.AndroidDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class listeners implements ITestListener {
    ExtentReports extentReport;
    ExtentTest extenttest;

    @Override
    public void onStart(ITestContext context) {
        extentReport = extentReporter.createExtentReport();
    }

    @Override
    public void onTestStart(ITestResult result) {
        extenttest = extentReport.createTest(result.getName());
        extenttest.log(Status.INFO, result.getName() +" Started Executing");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        extenttest.log(Status.PASS,result.getName()+" Test Got Successfully Executed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        AndroidDriver driver = null;

        try {
            var field = result.getTestClass().getRealClass().getDeclaredField("driver");
            field.setAccessible(true);
            driver = (AndroidDriver) field.get(result.getInstance());
        } catch (IllegalArgumentException | IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
        }

        String screenshotpath = utilities.captureScreenshot(driver, result.getName());

        extenttest.addScreenCaptureFromPath(screenshotpath);
        extenttest.log(Status.INFO,result.getThrowable());
        extenttest.log(Status.FAIL,result.getName() + " Test Got Failed");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        extenttest.log(Status.INFO, result.getThrowable());
        extenttest.log(Status.SKIP, result.getName() + " Test Got Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        extentReport.flush();
        String PathOfExtentReport = System.getProperty("user.dir")+"\\test-output\\ExtentReports\\";
        File extentReportFis = new File(PathOfExtentReport);
        try {
            Desktop.getDesktop().browse(extentReportFis.toURI());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
