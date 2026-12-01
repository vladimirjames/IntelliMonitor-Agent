package dev.vladi.model;
import tools.jackson.databind.ObjectMapper;

public record SystemMetrics (
        String applicationName,
        double cpuUsage,
        double usedHeapMemoryMB,
        double maximumHeapMemoryMB,
        double memoryUsagePercentage,
        int threadCount,
        int peakThreadCount,
        long gcCollectionCount,
        long gcCollectionTimeMs
) {


}