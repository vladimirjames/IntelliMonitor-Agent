package dev.vladi.metrics;
import java.lang.management.ManagementFactory;
import com.sun.management.OperatingSystemMXBean;
import java.lang.management.ThreadMXBean;
import java.lang.management.GarbageCollectorMXBean;

public class JvmMetricsCollector {

    public void collectMemoryMetrics() {

        var memoryBean = ManagementFactory.getMemoryMXBean();

        var heapMemory = memoryBean.getHeapMemoryUsage();
        long usedHeapMemory = heapMemory.getUsed();
        long maximumHeapMemory = heapMemory.getMax();

        double usedHeapMemoryMB = usedHeapMemory / (1024.0 * 1024.0);


        double maximumHeapMemoryMB = maximumHeapMemory / (1024.0 * 1024.0);


        System.out.println("Used Heap Memory: " + usedHeapMemoryMB + " MB");
        System.out.println("Maximum Heap Memory: " + maximumHeapMemoryMB + " MB");

        if (maximumHeapMemory > 0) {
            double memoryUsagePercentage = (usedHeapMemoryMB / maximumHeapMemoryMB) * 100;
            System.out.println("Memory Usage: " + memoryUsagePercentage + "%");
        } else {
            System.out.println("Memory Usage Unavailable");
        }


    }

    public void collectCpuMetrics() {

        var osBean = ManagementFactory.getOperatingSystemMXBean();
        OperatingSystemMXBean sunOsBean = (OperatingSystemMXBean) osBean;

        double cpuLoad = sunOsBean.getProcessCpuLoad();

        if(cpuLoad >= 0) {
            double cpuUsage = cpuLoad * 100;
            System.out.printf("CPU Usage: %.2f%%%n", cpuUsage);
        } else {
            System.out.println("CPU Usage Unavailable");
        }

    }

    public void collectThreadMetrics() {

        var threadBean = ManagementFactory.getThreadMXBean();

        int threadCount = threadBean.getThreadCount();
        int peakThreadCount = threadBean.getPeakThreadCount();

        System.out.println("Thread Count: " + threadCount);
        System.out.println("Peak Thread Count: " + peakThreadCount);

    }

    public void collectGcMetrics() {

        var gcBeans = ManagementFactory.getGarbageCollectorMXBeans();

        long totalGcCount = 0;
        long totalGcTime = 0;

        for(var gcBean : gcBeans) {

            totalGcCount += gcBean.getCollectionCount();
            totalGcTime += gcBean.getCollectionTime();

        }

        System.out.println("GC Collection Count: " + totalGcCount);
        System.out.println("GC Collection Time: " + totalGcTime + " ms");

    }

}
