package dev.vladi;
import dev.vladi.metrics.JvmMetricsCollector;

public class Main {

    public static void main(String[] args) {

        JvmMetricsCollector collector = new JvmMetricsCollector();

        collector.collectMemoryMetrics();
        collector.collectCpuMetrics();
        collector.collectThreadMetrics();
        collector.collectGcMetrics();



    }
}
