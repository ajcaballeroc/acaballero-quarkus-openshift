package org.acaballero.quarkus.models.middleware;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Location {

    @JsonProperty("titulo")
    String title;
    @JsonProperty("nombre")
    String name;
    @JsonProperty("descripcion")
    String description;
    @JsonProperty("direccion")
    String direction;
    @JsonProperty("ciudad")
    String city;
    @JsonProperty("departamento")
    String department;
    @JsonProperty("barrio")
    String neighborhood;
    @JsonProperty("latitud")
    Double latitude;
    @JsonProperty("longitud")
    Double longitude;
    @JsonProperty("tipo")
    String type;
    
}
