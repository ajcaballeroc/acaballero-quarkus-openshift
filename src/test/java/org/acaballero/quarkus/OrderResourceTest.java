package org.acaballero.quarkus;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;

@QuarkusTest
class OrderResourceTest {

    @Test
    void testFindAll() {
        given()
          .when().get("/order")
          .then()
             .statusCode(200)
             .body("size()", greaterThanOrEqualTo(5));
    }

    @Test
    void testFindById() {
        given()
          .when().get("/order/1")
          .then()
             .statusCode(200)
             .body("customer.id", is(1))
             .body("product.id", is(1));
    }

    @Test
    void testFindByIdNotFound() {
        given()
          .when().get("/order/9999")
          .then()
             .statusCode(404);
    }

    @Test
    void testCreateUpdateDelete() {
        int id =
          given()
            .contentType("application/json")
            .body("""
                {"customer":{"id":2},"product":{"id":2}}
                """)
          .when().post("/order")
          .then()
             .statusCode(201)
             .body("customer.id", is(2))
             .body("product.id", is(2))
             .extract().path("id");

        given()
          .contentType("application/json")
          .body("""
              {"customer":{"id":3},"product":{"id":3}}
              """)
        .when().put("/order/" + id)
        .then()
           .statusCode(200)
           .body("customer.id", is(3))
           .body("product.id", is(3));

        given()
          .when().delete("/order/" + id)
          .then()
             .statusCode(204);

        given()
          .when().get("/order/" + id)
          .then()
             .statusCode(404);
    }

    @Test
    void testUpdateNotFound() {
        given()
          .contentType("application/json")
          .body("""
              {"customer":{"id":1},"product":{"id":1}}
              """)
        .when().put("/order/9999")
        .then()
           .statusCode(404);
    }

    @Test
    void testDeleteNotFound() {
        given()
          .when().delete("/order/9999")
          .then()
             .statusCode(404);
    }
}
