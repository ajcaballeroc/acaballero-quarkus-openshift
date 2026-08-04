package org.acaballero.quarkus;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.nullValue;

@QuarkusTest
class CustomerResourceTest {

    @Test
    void testFindAll() {
        given()
          .when().get("/customer")
          .then()
             .statusCode(200)
             .body("size()", greaterThanOrEqualTo(4));
    }

    @Test
    void testFindById() {
        given()
          .when().get("/customer/1")
          .then()
             .statusCode(200)
             .body("name", is("Ale"));
    }

    @Test
    void testFindByIdNotFound() {
        given()
          .when().get("/customer/9999")
          .then()
             .statusCode(404);
    }

    @Test
    void testFindWithOrders() {
        given()
          .when().get("/customer/1/orders")
          .then()
             .statusCode(200)
             .body("customer.id", is(1))
             .body("orders.size()", greaterThanOrEqualTo(1))
             .body("orders[0].product", notNullValue())
             .body("orders[0].customer", nullValue());
    }

    @Test
    void testFindWithProducts() {
        given()
          .when().get("/customer/1/products")
          .then()
             .statusCode(200)
             .body("customer.id", is(1));
    }

    @Test
    void testFindWithOrdersNotFound() {
        given()
          .when().get("/customer/9999/orders")
          .then()
             .statusCode(404);
    }

    @Test
    void testCreateUpdateDelete() {
        int id =
          given()
            .contentType("application/json")
            .body("""
                {"name":"Test","lastName":"User","accountNumber":"999","phone":"000","address":"QA"}
                """)
          .when().post("/customer")
          .then()
             .statusCode(201)
             .body("name", is("Test"))
             .extract().path("id");

        given()
          .contentType("application/json")
          .body("""
              {"name":"Updated","lastName":"User","accountNumber":"999","phone":"111","address":"QA2"}
              """)
        .when().put("/customer/" + id)
        .then()
           .statusCode(200)
           .body("name", is("Updated"))
           .body("address", is("QA2"));

        given()
          .when().delete("/customer/" + id)
          .then()
             .statusCode(204);

        given()
          .when().get("/customer/" + id)
          .then()
             .statusCode(404);
    }

    @Test
    void testUpdateNotFound() {
        given()
          .contentType("application/json")
          .body("""
              {"name":"Nope","lastName":"Nope","accountNumber":"000","phone":"000","address":"X"}
              """)
        .when().put("/customer/9999")
        .then()
           .statusCode(404);
    }

    @Test
    void testDeleteNotFound() {
        given()
          .when().delete("/customer/9999")
          .then()
             .statusCode(404);
    }

    @Test
    void testDeleteWithOrdersConflict() {
        given()
          .when().delete("/customer/1")
          .then()
             .statusCode(409);
    }
}
