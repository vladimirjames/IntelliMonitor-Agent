package dev.vladi;
import dev.vladi.metrics.JvmMetricsCollector;
import dev.vladi.model.SystemMetrics;
import dev.vladi.serializer.MetricsSerializer;
import dev.vladi.sender.MetricsSender;

public class Main {

    public static void main(String[] args) {

        JvmMetricsCollector collector = new JvmMetricsCollector();

        SystemMetrics metrics = collector.collectMetrics();

        MetricsSerializer serializer = new MetricsSerializer();
        String json = serializer.toJson(metrics);

        MetricsSender sender = new MetricsSender();
        sender.sendMetrics(json);
    }
}
