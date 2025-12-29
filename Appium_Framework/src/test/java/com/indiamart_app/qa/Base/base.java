package com.indiamart_app.qa.Base;

import com.indiamart.qa.Utils.utilities;
import com.indiamart.qa.logger.loggerUtility;
import io.appium.java_client.android.AndroidDriver;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.File;
import java.io.FileInputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Properties;

public class base {
    protected final Logger log = loggerUtility.getLogger(this.getClass());
    public DesiredCapabilities capabilities;
    public AndroidDriver driver;
    public Properties prop;

    public base(){
        prop = new Properties();
        File propertiesfile = new File(System.getProperty("user.dir") + "\\src\\main\\java\\com\\indiamart\\qa\\config\\config.properties");
        try {
            FileInputStream fis = new FileInputStream(propertiesfile);
            prop.load(fis);
        }
        catch(Throwable e ){
            e.printStackTrace();
        }
    }

    public AndroidDriver setting_up_launching_app(AndroidDriver driver) {

        capabilities = new DesiredCapabilities();
        capabilities.setCapability("platformName", "Android");
        capabilities.setCapability("appium:deviceName", "7cc58b4d");
        capabilities.setCapability("appium:appPackage", "com.telemerp");
        capabilities.setCapability("appium:appActivity", "com.telemerp.login_module.view.LoginScreen");
        capabilities.setCapability("appium:autoGrantPermissions", true);
        capabilities.setCapability("appium:automationName", "UiAutomator2");
        capabilities.setCapability("appium:noReset", true);
        capabilities.setCapability("appium:fullReset", false);

        URI url = null;
        try {
            url = new URI(prop.getProperty("url1"));
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
        try {
            driver = new AndroidDriver(url.toURL(), capabilities);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(utilities.Implicit_Wait_Time));
        return driver;
    }
}