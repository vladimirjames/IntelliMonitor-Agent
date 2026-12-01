package dev.vladi;
import dev.vladi.metrics.JvmMetricsCollector;
import dev.vladi.model.SystemMetrics;
import dev.vladi.serializer.MetricsSerializer;

public class Main {

    public static void main(String[] args) {

        JvmMetricsCollector collector = new JvmMetricsCollector();

        SystemMetrics metrics = collector.collectMetrics();

        MetricsSerializer serializer = new MetricsSerializer();
        String json = serializer.toJson(metrics);

        System.out.println(json);

    }
}
