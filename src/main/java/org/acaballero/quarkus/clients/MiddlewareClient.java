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
import jakarta.ws.rs.QueryParam;


@RegisterRestClient(configKey = "middleware-api")
@ClientHeaderParam(name = "X-INTERFISA-BE-VERSION", value = "V1.0")
public interface MiddlewareClient {

    @ConfigProperty(name = "interfisa.jwt.token")
    String getJwtToken();

    @GET
    @Path("/api/common/centros-servicios")
    public LocationResponse getLocations(@QueryParam("nombreODireccion") String nombreODireccion);
    
    @GET
    @Path("/api/secure/common/parametros")
    public List<Sipap> getSipap(@HeaderParam("Authorization") String authorizationHeader, @QueryParam("dominio") String dominio);
    

}
