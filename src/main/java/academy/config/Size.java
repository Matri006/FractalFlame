package academy.config;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Size(
    @JsonProperty("width") int width,
    @JsonProperty("height") int height
) {
}
