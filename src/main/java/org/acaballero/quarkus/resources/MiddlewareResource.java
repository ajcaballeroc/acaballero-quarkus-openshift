package org.acaballero.quarkus.resources;

import org.acaballero.quarkus.repositories.middleware.MiddlewareRepository;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;

@Path("/api")
public class MiddlewareResource {

    @Inject
    MiddlewareRepository middlewareRepository;

    @GET
    @Path("/sucursales")
    public Response locations() {
        return Response.ok(middlewareRepository.getLocations()).build();
    }

    @GET
    @Path("/sipap")
    public Response sipap() {
        return Response.ok(middlewareRepository.getSipap()).build();
    }

}
