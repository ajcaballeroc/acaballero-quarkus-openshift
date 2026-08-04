package org.acaballero.quarkus.models.middleware;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Sipap {

    @JsonProperty("codigoMotivo")
    String code;
    @JsonProperty("motivo")
    String motive;
    
}
