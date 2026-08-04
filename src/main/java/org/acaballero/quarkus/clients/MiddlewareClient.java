package org.acaballero.quarkus.clients;

import java.util.List;

import org.acaballero.quarkus.models.middleware.LocationResponse;
import org.acaballero.quarkus.models.middleware.Sipap;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.annotation.ClientHeaderParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.Path;


@RegisterRestClient(configKey = "middleware-api")
@ClientHeaderParam(name = "X-INTERFISA-BE-VERSION", value = "V1.0")
public interface MiddlewareClient {

    @ConfigProperty(name = "interfisa.jwt.token")
    String getJwtToken();

    @GET
    @Path("/api/commons/centros-servicios?nombreODireccion=Microcentro")
    public LocationResponse getLocations();
    
    @GET
    @Path("/api/commons/sipap/parametros?dominio=motivos-sipap")
    public List<Sipap> getSipap(@HeaderParam("Authorization") String authorizationHeader);
    

}
