package com.insurer.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggingUtil {
    private static final Logger logger = LoggerFactory.getLogger(LoggingUtil.class);

    public static void logInfo(String message) {
        logger.info(message);
    }

    public static void logError(String message, Throwable throwable) {
        logger.error(message, throwable);
    }

    public static void logDebug(String message) {
        logger.debug(message);
    }

    public static void logWarning(String message) {
        logger.warn(message);
    }

    public static void logQuoteGenerated(String customerId, Object quote) {
        logger.info("Quote generated for customer ID: " + customerId + ", Quote Details: " + quote);
    }
}