package org.acaballero.quarkus.repositories.customers;

import org.acaballero.quarkus.models.customers.Product;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProductRepository implements PanacheRepository<Product> {
}
