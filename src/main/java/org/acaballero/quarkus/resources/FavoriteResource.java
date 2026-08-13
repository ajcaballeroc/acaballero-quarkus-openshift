package org.acaballero.quarkus.resources;

import java.time.LocalDateTime;
import java.util.List;

import org.acaballero.quarkus.models.favorites.Favorite;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PersistenceException;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

@Path("/favoritos")
public class FavoriteResource {

    @PersistenceContext
    EntityManager entityManager;

    @POST
    @Transactional
    public Response create(Favorite favorite) {
        favorite.setRegistrationDate(LocalDateTime.now());
        try {
            entityManager.persist(favorite);
            entityManager.flush();
        } catch (PersistenceException e) {
            return Response.status(Status.CONFLICT).build();
        }
        return Response.status(Status.CREATED).entity(favorite).build();
    }

    @GET
    public Response findAll() {
        List<Favorite> favorites = entityManager
                .createQuery("SELECT f FROM Favorite f", Favorite.class)
                .getResultList();
        return Response.ok(favorites).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") Long id) {
        Favorite favorite = entityManager.find(Favorite.class, id);

        if (favorite == null) {
            return Response.status(Status.NOT_FOUND).build();
        }

        entityManager.remove(favorite);
        return Response.noContent().build();
    }

}
