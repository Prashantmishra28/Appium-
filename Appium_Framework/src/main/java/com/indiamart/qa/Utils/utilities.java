package com.indiamart.qa.Utils;

import io.appium.java_client.android.AndroidDriver;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class utilities {

    public static final int Implicit_Wait_Time = 3;
    public static Duration EXPLICIT_WAIT_TIME = Duration.ofSeconds(5);

    public static String getRandomEmail() {
        String characters = "abcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder email = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            int index = (int) (Math.random() * characters.length());
            email.append(characters.charAt(index));
        }
        return email + "@example.com";
    }
    public static Object[][] getTestDataFromExcel(String sheetname) {
        Object[][] data = null;
        XSSFWorkbook workbook = null;

        try {
            File excelfile = new File(System.getProperty("user.dir") + "\\src\\main\\java\\com\\indiamart\\qa\\testdata\\IndiaMARTapptestdata.xlsx");
            FileInputStream excelFis = new FileInputStream(excelfile);
            workbook = new XSSFWorkbook(excelFis);
            XSSFSheet sheet = workbook.getSheet(sheetname);
            int rows = sheet.getLastRowNum();
            int cols = sheet.getRow(0).getLastCellNum();

            data = new Object[rows][cols];

            for (int i = 0; i < rows; i++) {
                XSSFRow row = sheet.getRow(i + 1);
                for (int j = 0; j < cols; j++) {
                    XSSFCell cell = row.getCell(j);

                    if (cell == null) {
                        data[i][j] = "";
                    }
                    switch (cell.getCellType()) {
                        case STRING:
                            data[i][j] = cell.getStringCellValue();
                            break;
                        case NUMERIC:
                            if (DateUtil.isCellDateFormatted(cell)) {
                                data[i][j] = cell.getDateCellValue().toString();
                            }else {
                                long numericValue = (long) cell.getNumericCellValue();
                                data[i][j] = String.valueOf(numericValue);
                                break;
                            }
                        case BOOLEAN:
                            data[i][j] = String.valueOf(cell.getBooleanCellValue());
                            break;
                        case FORMULA:
                            try {
                                data[i][j] = cell.getStringCellValue();
                            } catch (IllegalStateException e) {
                                data[i][j] = String.valueOf(cell.getNumericCellValue());
                            }
                            break;
                        case BLANK:
                            data[i][j] = "";
                            break;
                        default:
                            data[i][j] = "Unsupported Type";
                            break;
                    }
                }
            }
            workbook.close();
            excelFis.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }
    public static String captureScreenshot(AndroidDriver driver, String testName) {

        File srcScreenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        String screenshotPath = System.getProperty("user.dir")+"\\Screenshots\\"+ testName +".png";

        try {
            FileHandler.copy(srcScreenshot,new File(screenshotPath));
        } catch (IOException e) {
            e.printStackTrace();
        }

        return screenshotPath;
    }
    public static void scrollDownToBottom(AndroidDriver driver, double percent) {
        try {
            Dimension size = driver.manage().window().getSize();
            Map<String, Object> params = new HashMap<>();
            params.put("left", (int) (size.width * 0.2));
            params.put("top", (int) (size.height * 0.3));
            params.put("width", (int) (size.width * 0.6));
            params.put("height", (int) (size.height * 0.4));
            params.put("direction", "down");
            params.put("percent", percent);
            driver.executeScript("mobile: scrollGesture", params);
        } catch (Exception e) {
            System.out.println("Scroll failed: " + e.getMessage());
        }
    }
    public static boolean scrollToElement(AndroidDriver driver, By locator, double percent, int maxScrolls) {
        boolean isElementFound = false;

        try {
            Dimension size = driver.manage().window().getSize();

            for (int i = 0; i < maxScrolls; i++) {
                // Check if element is already visible
                List<WebElement> elements = driver.findElements(locator);
                if (!elements.isEmpty()) {
                    System.out.println("Element found after " + (i + 1) + " scroll(s).");
                    isElementFound = true;
                    break;
                }

                // Perform scroll gesture
                Map<String, Object> params = new HashMap<>();
                params.put("left", (int) (size.width * 0.2));
                params.put("top", (int) (size.height * 0.3));
                params.put("width", (int) (size.width * 0.6));
                params.put("height", (int) (size.height * 0.4));
                params.put("direction", "down");
                params.put("percent", percent);

                driver.executeScript("mobile: scrollGesture", params);

                // Optional: small delay to let UI update
                Thread.sleep(800);
            }

            if (!isElementFound) {
                System.out.println("Element not found after maximum scroll attempts.");
            }

        } catch (Exception e) {
            System.out.println("Scroll failed: " + e.getMessage());
        }

        return isElementFound;
    }


}
