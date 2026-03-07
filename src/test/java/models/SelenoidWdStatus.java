package models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.assertj.core.api.Assertions;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SelenoidWdStatus(
        Value value
) {
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Value(
            String message,
            boolean ready
    ) {
        public void assertMessageEquals(String expected) {
            Assertions.assertThat(message).isEqualTo(expected);
        }

        public void assertReadyIsTrue() {
            Assertions.assertThat(ready).isTrue();
        }
    }
}
