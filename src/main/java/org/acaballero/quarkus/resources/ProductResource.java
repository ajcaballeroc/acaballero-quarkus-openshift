package org.acaballero.quarkus.resources;

import java.util.List;

import org.acaballero.quarkus.models.customers.Product;
import org.acaballero.quarkus.repositories.customers.ProductRepository;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

@Path("/product")
public class ProductResource {

    @Inject
    ProductRepository productRepository;

    @GET
    public Response findAll() {
        List<Product> products = productRepository.findAll().list();
        return Response.ok(products).build();
    }

    @GET
    @Path("/{id}")
    public Response find(@PathParam("id") Long id) {
        Product product = productRepository.findById(id);
        if (product == null) {
            return Response.status(Status.NOT_FOUND).build();
        }
        return Response.ok(product).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Response update(@PathParam("id") Long id, Product updateProduct) {
        Product product = productRepository.findById(id);
        if (product == null) {
            return Response.status(Status.NOT_FOUND).build();
        }

        product.setName(updateProduct.getName());
        product.setDescription(updateProduct.getDescription());
        return Response.ok(product).build();
    }

    @POST
    @Transactional
    public Response create(Product product) {
        productRepository.persist(product);
        return Response.status(Status.CREATED)
                .entity(product)
                .build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") Long id) {

        Product product = productRepository.findById(id);
        if (product == null) {
            return Response.status(Status.NOT_FOUND).build();
        }

        int orderCount = product.getOrders().size();
        if (orderCount > 0) {
            return Response.status(Status.CONFLICT).entity("Product has existing orders and cannot be deleted").build();
        }

        productRepository.deleteById(id);
        return Response.noContent().build();
    }

}
