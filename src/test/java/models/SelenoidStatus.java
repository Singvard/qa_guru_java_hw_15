package models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.assertj.core.api.Assertions;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SelenoidStatus(
        int total,
        int used,
        int queued,
        int pending,
        Browsers browsers
) {
    public void assertCountersConsistent() {
        Assertions.assertThat(total).isEqualTo(5);
        Assertions.assertThat(used).isBetween(0, total);
        Assertions.assertThat(queued).isGreaterThanOrEqualTo(0);
        Assertions.assertThat(pending).isGreaterThanOrEqualTo(0);
    }

    public void assertBrowsersPresent(String... expectedBrowsers) {
        var actualBrowsers = browsers.browsers().keySet();
        Assertions.assertThat(actualBrowsers).contains(expectedBrowsers);
    }

    public void assertBrowserVersionPresent(String browser, String... versions) {
        var editions = browsers.browsers().get(browser);
        Assertions.assertThat(editions).containsOnlyKeys(versions);
    }
}
