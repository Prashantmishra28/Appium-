package com.indiamart.qa.Utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;
import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

public class extentReporter {
    public static ExtentReports createExtentReport() {

        ExtentReports extentRpt = new ExtentReports();
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        File extentrptfile = new File(System.getProperty("user.dir")+"\\test-output\\ExtentReports\\ExtentReport_"+ timestamp + ".html");
        ExtentSparkReporter sparkRpt = new ExtentSparkReporter(extentrptfile);
        sparkRpt.config().setTheme(Theme.DARK);
        sparkRpt.config().setReportName("IndiaMART Tele-M App Automation Results Report");
        sparkRpt.config().setDocumentTitle("IndiaMART Tele-M App Report");
        sparkRpt.config().setTimeStampFormat("dd/MM/yyyy hh:mm:ss");

        extentRpt.attachReporter(sparkRpt);

        Properties configProp = new Properties();
        File configpropfile = new File(System.getProperty("user.dir")+"\\src\\main\\java\\com\\indiamart\\qa\\config\\config.properties");
        try {
            FileInputStream fisConfigProp = new FileInputStream(configpropfile);
            configProp.load(fisConfigProp);
        }catch(Throwable e) {
            e.printStackTrace();
        }
        extentRpt.setSystemInfo("Application URL",configProp.getProperty("url1"));
//        extentRpt.setSystemInfo("Browser Name",configProp.getProperty("browser"));
        extentRpt.setSystemInfo("Operation System", System.getProperty("os.name"));
        extentRpt.setSystemInfo("User Name", System.getProperty("user.name"));
        extentRpt.setSystemInfo("Java Version", System.getProperty("java.version"));

        return extentRpt;
    }

}
