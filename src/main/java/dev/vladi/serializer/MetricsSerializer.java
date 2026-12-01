package dev.vladi.serializer;
import dev.vladi.model.SystemMetrics;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.core.JacksonException;

public class MetricsSerializer {

    public String toJson(SystemMetrics metrics) {

        try {
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.writeValueAsString(metrics);
        } catch (JacksonException e) {
            throw new RuntimeException("Failed to serialize metrics", e);
        }

    }

}
