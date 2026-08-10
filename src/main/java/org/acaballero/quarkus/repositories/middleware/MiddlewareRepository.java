package org.acaballero.quarkus.repositories.middleware;

import java.util.List;

import org.acaballero.quarkus.clients.MiddlewareClient;
import org.acaballero.quarkus.models.middleware.Location;
import org.acaballero.quarkus.models.middleware.LocationResponse;
import org.acaballero.quarkus.models.middleware.Sipap;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class MiddlewareRepository {
    
    @Inject
    @RestClient
    MiddlewareClient middlewareClient;

    @ConfigProperty(name = "interfisa.jwt.token")
    String jwtToken;

    public List<Sipap> getSipap() {
        String authorizationHeader = "Bearer " + jwtToken;
        List<Sipap> sipapList = middlewareClient.getSipap(authorizationHeader, "motivos-sipap");
        return sipapList;
    }

    public List<Location> getLocations() {
        LocationResponse response = middlewareClient.getLocations("Microcentro");
        return response.getLocations();
    }
    
}
