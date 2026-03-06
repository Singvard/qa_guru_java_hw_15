package models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Browsers(
        @JsonProperty("chrome")
        Map<String, Object> chrome,
        @JsonProperty("firefox")
        Map<String, Object> firefox,
        @JsonProperty("opera")
        Map<String, Object> opera
) {
    public Map<String, Map<String, Object>> browsers() {
        return Map.of(
                "chrome", chrome,
                "firefox", firefox,
                "opera", opera
        );
    }
}
