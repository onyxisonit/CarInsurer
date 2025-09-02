package com.insurer.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MonitoringUtil {
    private static final Logger logger = LoggerFactory.getLogger(MonitoringUtil.class);

    public static void logPerformanceMetrics(String metricName, long value) {
        logger.info("Performance Metric - {}: {}", metricName, value);
    }

    public static void logHealthCheck(String serviceName, boolean status) {
        if (status) {
            logger.info("Health Check - {}: UP", serviceName);
        } else {
            logger.warn("Health Check - {}: DOWN", serviceName);
        }
    }

    public static void logError(String message, Exception e) {
        logger.error("Error: {} - Exception: {}", message, e.getMessage());
    }
}