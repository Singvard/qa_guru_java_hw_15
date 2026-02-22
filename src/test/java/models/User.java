package models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.assertj.core.api.Assertions;

@JsonIgnoreProperties(ignoreUnknown = true)
public record User(
        int id,
        String email,
        @JsonProperty("first_name")
        String firstName,
        @JsonProperty("last_name")
        String lastName,
        String avatar
) {
        public void assertIdEquals(int expected) {
                Assertions.assertThat(this.id).isEqualTo(expected);
        }

        public void assertEmailEquals(String expected) {
                Assertions.assertThat(this.email).isEqualTo(expected);
        }

        public void assertFirstNameEquals(String expected) {
                Assertions.assertThat(this.firstName).isEqualTo(expected);
        }

        public void assertLastNameEquals(String expected) {
                Assertions.assertThat(this.lastName).isEqualTo(expected);
        }

        public void assertAvatarIsNotNull() {
                Assertions.assertThat(this.avatar).isNotNull();
        }
}
