package dev.vladi;
import dev.vladi.metrics.JvmMetricsCollector;
import dev.vladi.model.SystemMetrics;

public class Main {

    public static void main(String[] args) {

        JvmMetricsCollector collector = new JvmMetricsCollector();

        SystemMetrics metrics = collector.collectMetrics();

        System.out.println(metrics);


    }
}
