package org.acaballero.quarkus.resources;

import java.util.List;

import org.acaballero.quarkus.models.customers.Order;
import org.acaballero.quarkus.repositories.customers.OrderRepository;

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

@Path("/order")
public class OrderResource {

    @Inject
    OrderRepository orderRepository;

    @GET
    public Response findAll() {
        List<Order> orders = orderRepository.findAll().list();
        return Response.ok(orders).build();
    }

    @GET
    @Path("/{id}")
    public Response find(@PathParam("id") Long id) {
        Order order = orderRepository.findById(id);
        if (order == null) {
            return Response.status(Status.NOT_FOUND).build();
        }
        return Response.ok(order).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Response update(@PathParam("id") Long id, Order newOrder) {
        Order order = orderRepository.findById(id);
        if (order == null) {
            return Response.status(Status.NOT_FOUND).build();
        }
        order.setCustomer(newOrder.getCustomer());
        order.setProduct(newOrder.getProduct());
        return Response.ok(order).build();
    }

    @POST
    @Transactional
    public Response create(Order order) {
        orderRepository.persist(order);
        return Response.status(Status.CREATED).entity(order).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") Long id) {
        Order order = orderRepository.findById(id);
        if (order == null) {
            return Response.status(Status.NOT_FOUND).build();
        }
        orderRepository.deleteById(id);
        return Response.status(Status.NO_CONTENT).build();
    }
}
