package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerUtils {

    private LoggerUtils() {}

    public static Logger getLogger(Class<?> clazz) {
        return LogManager.getLogger(clazz);
    }

    public static void info(String message) {
        LogManager.getLogger(LoggerUtils.class).info(message);
    }

    public static void error(String message) {
        LogManager.getLogger(LoggerUtils.class).error(message);
    }

    public static void warn(String message) {
        LogManager.getLogger(LoggerUtils.class).warn(message);
    }

    public static void debug(String message) {
        LogManager.getLogger(LoggerUtils.class).debug(message);
    }

    public static void fatal(String message) {
        LogManager.getLogger(LoggerUtils.class).fatal(message);
    }
}
