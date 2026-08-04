package org.acaballero.quarkus.models.middleware;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class LocationResponse {

    @JsonProperty("ubicaciones")
    List<Location> locations;
}
