package dev.vladi.metrics;
import java.lang.management.ManagementFactory;
import com.sun.management.OperatingSystemMXBean;
import java.lang.management.ThreadMXBean;
import java.lang.management.GarbageCollectorMXBean;
import dev.vladi.model.SystemMetrics;

public class JvmMetricsCollector {

    public SystemMetrics collectMetrics() {

        double[] memoryMetrics = collectMemoryMetrics();
        double cpuUsage = collectCpuMetrics();
        int[] threadMetrics = collectThreadMetrics();
        long[] gcMetrics = collectGcMetrics();

        double usedHeapMemoryMB = memoryMetrics[0];
        double maximumHeapMemoryMB = memoryMetrics[1];
        double memoryUsagePercentage = memoryMetrics[2];

        int threadCount = threadMetrics[0];
        int peakThreadCount = threadMetrics[1];

        long gcCollectionCount = gcMetrics[0];
        long gcCollectionTimeMs = gcMetrics[1];

        return new SystemMetrics("Todo Application", cpuUsage, usedHeapMemoryMB, maximumHeapMemoryMB, memoryUsagePercentage, threadCount, peakThreadCount, gcCollectionCount, gcCollectionTimeMs);


    }

    public double[] collectMemoryMetrics() {

        var memoryBean = ManagementFactory.getMemoryMXBean();

        var heapMemory = memoryBean.getHeapMemoryUsage();
        long usedHeapMemory = heapMemory.getUsed();
        long maximumHeapMemory = heapMemory.getMax();

        double usedHeapMemoryMB = usedHeapMemory / (1024.0 * 1024.0);
        double maximumHeapMemoryMB = maximumHeapMemory / (1024.0 * 1024.0);

        System.out.println("Used Heap Memory: " + usedHeapMemoryMB + " MB");
        System.out.println("Maximum Heap Memory: " + maximumHeapMemoryMB + " MB");

        double memoryUsagePercentage = -1;
        if (maximumHeapMemory > 0) {
            memoryUsagePercentage = (usedHeapMemoryMB / maximumHeapMemoryMB) * 100;
            System.out.println("Memory Usage: " + memoryUsagePercentage + "%");
        } else {
            System.out.println("Memory Usage Unavailable");
        }

        return new double[] {usedHeapMemoryMB, maximumHeapMemoryMB, memoryUsagePercentage};

    }

    public double collectCpuMetrics() {

        var osBean = ManagementFactory.getOperatingSystemMXBean();
        OperatingSystemMXBean sunOsBean = (OperatingSystemMXBean) osBean;

        double cpuLoad = sunOsBean.getProcessCpuLoad();

        if(cpuLoad >= 0) {
            return cpuLoad * 100;
        } else {
            return -1;
        }

    }

    public int[] collectThreadMetrics() {

        var threadBean = ManagementFactory.getThreadMXBean();

        int threadCount = threadBean.getThreadCount();
        int peakThreadCount = threadBean.getPeakThreadCount();

        return new int[] {threadCount, peakThreadCount};
    }

    public long[] collectGcMetrics() {

        var gcBeans = ManagementFactory.getGarbageCollectorMXBeans();

        long totalGcCount = 0;
        long totalGcTime = 0;

        for(var gcBean : gcBeans) {

            totalGcCount += gcBean.getCollectionCount();
            totalGcTime += gcBean.getCollectionTime();

        }

        return new long[] {totalGcCount, totalGcTime};

    }

}
