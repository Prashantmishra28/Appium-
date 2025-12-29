package com.indiamart.qa.logger;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class loggerUtility {

    public static Logger getLogger(Class<?> clazz) {
        return LogManager.getLogger(clazz);
    }

    public static void info(String message) {
        LogManager.getLogger(loggerUtility.class).info(message);
    }

    public static void error(String message) {
        LogManager.getLogger(loggerUtility.class).error(message);
    }

    public static void warn(String message) {
        LogManager.getLogger(loggerUtility.class).warn(message);
    }

    public static void debug(String message) {
        LogManager.getLogger(loggerUtility.class).debug(message);
    }
}
