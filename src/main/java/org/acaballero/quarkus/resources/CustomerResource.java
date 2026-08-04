package org.acaballero.quarkus.resources;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.acaballero.quarkus.models.customers.Customer;
import org.acaballero.quarkus.models.customers.Order;
import org.acaballero.quarkus.models.customers.Product;
import org.acaballero.quarkus.repositories.customers.CustomerRepository;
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

@Path("/customer")
public class CustomerResource {

    @Inject
    CustomerRepository customerRepository;

    @Inject
    OrderRepository orderRepository;

    @POST
    @Transactional
    public Response create(Customer customer) {
        customerRepository.persist(customer);
        return Response.status(Status.CREATED)
                .entity(customer)
                .build();
    }

    @GET
    public Response findAll() {
        List<Customer> customers = customerRepository.findAll().list();
        return Response.ok(customers).build();
    }

    @GET
    @Path("/{id}")
    public Response find(@PathParam("id") Long id) {
        Customer customer = customerRepository.findById(id);

        if (customer == null) {
            return Response.status(Status.NOT_FOUND).build();
        }
        return Response.ok(customer).build();
    }

    @GET
    @Path("/{id}/orders")
    public Response findWithOrders(@PathParam("id") Long id) {
        Customer customer = customerRepository.findById(id);

        if (customer == null) {
            return Response.status(Status.NOT_FOUND).build();
        }

        List<OrderWithoutCustomer> orders = orderRepository.list("customer.id", id)
                .stream()
                .map(order -> new OrderWithoutCustomer(order.getId(), order.getProduct()))
                .collect(Collectors.toList());
        Map<String, Object> customerWithOrders = Map.of(
                "customer", customer,
                "orders", orders);
        return Response.ok(customerWithOrders).build();

    }

    private record OrderWithoutCustomer(Long id, Product product) {
    }

    @GET
    @Path("/{id}/products")
    public Response findWithProducts(@PathParam("id") Long id) {
        Customer customer = customerRepository.findById(id);

        if (customer == null) {
            return Response.status(Status.NOT_FOUND).build();
        }

        List<Product> products = customer.getOrders()
                .stream()
                .map(Order::getProduct)
                .distinct()
                .collect(Collectors.toList());

        Map<String, Object> customerWithProducts = Map.of(
                "customer", customer,
                "products", products);
        return Response.ok(customerWithProducts).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Response update(@PathParam("id") Long id, Customer updatedCustomer) {
        Customer customer = customerRepository.findById(id);

        if (customer == null) {
            return Response.status(Status.NOT_FOUND).build();
        }

        customer.setName(updatedCustomer.getName());
        customer.setLastName(updatedCustomer.getLastName());
        customer.setAccountNumber(updatedCustomer.getAccountNumber());
        customer.setAddress(updatedCustomer.getAddress());
        customer.setPhone(updatedCustomer.getPhone());

        return Response.ok(customer).build();

    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") Long id) {

        Customer customer = customerRepository.findById(id);

        if (customer == null) {
            return Response.status(Status.NOT_FOUND).build();
        }
        long orderCount = orderRepository.count("customer.id", id);
        if (orderCount > 0) {
            return Response.status(Status.CONFLICT)
                    .entity("Customer has existing orders and cannot be deleted")
                    .build();
        }

        customerRepository.delete(customer);
        return Response.noContent().build();
    }

}
