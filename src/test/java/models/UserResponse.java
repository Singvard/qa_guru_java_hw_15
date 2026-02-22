package models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.assertj.core.api.Assertions;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UserResponse(
        String name,
        String job,
        String id,
        @JsonProperty("createdAt")
        String createdAt,
        @JsonProperty("updatedAt")
        String updatedAt
) {
        public void assertNameEquals(String expected) {
                Assertions.assertThat(this.name).isEqualTo(expected);
        }

        public void assertJobEquals(String expected) {
                Assertions.assertThat(this.job).isEqualTo(expected);
        }

        public void assertIdIsNotNull() {
                Assertions.assertThat(this.id).isNotNull();
        }

        public void assertCreatedAtIsNotNull() {
                Assertions.assertThat(this.createdAt).isNotNull();
        }

        public void assertUpdatedAtIsNotNull() {
                Assertions.assertThat(this.updatedAt).isNotNull();
        }
}
