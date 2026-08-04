package org.acaballero.quarkus;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;

@QuarkusTest
class ProductResourceTest {

    @Test
    void testFindAll() {
        given()
          .when().get("/product")
          .then()
             .statusCode(200)
             .body("size()", greaterThanOrEqualTo(4));
    }

    @Test
    void testFindById() {
        given()
          .when().get("/product/1")
          .then()
             .statusCode(200)
             .body("name", is("Laptop"));
    }

    @Test
    void testFindByIdNotFound() {
        given()
          .when().get("/product/9999")
          .then()
             .statusCode(404);
    }

    @Test
    void testCreateUpdateDelete() {
        int id =
          given()
            .contentType("application/json")
            .body("""
                {"name":"Webcam","description":"1080p webcam"}
                """)
          .when().post("/product")
          .then()
             .statusCode(201)
             .body("name", is("Webcam"))
             .extract().path("id");

        given()
          .contentType("application/json")
          .body("""
              {"name":"Webcam Pro","description":"4K webcam"}
              """)
        .when().put("/product/" + id)
        .then()
           .statusCode(200)
           .body("name", is("Webcam Pro"))
           .body("description", is("4K webcam"));

        given()
          .when().delete("/product/" + id)
          .then()
             .statusCode(204);

        given()
          .when().get("/product/" + id)
          .then()
             .statusCode(404);
    }

    @Test
    void testUpdateNotFound() {
        given()
          .contentType("application/json")
          .body("""
              {"name":"Nope","description":"Nope"}
              """)
        .when().put("/product/9999")
        .then()
           .statusCode(404);
    }

    @Test
    void testDeleteNotFound() {
        given()
          .when().delete("/product/9999")
          .then()
             .statusCode(404);
    }

    @Test
    void testDeleteWithOrdersConflict() {
        given()
          .when().delete("/product/1")
          .then()
             .statusCode(409);
    }
}
