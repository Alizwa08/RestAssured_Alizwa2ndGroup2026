package requestBuilder;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class TestimonialRequests {

    // This is the login request for the testimonial API
    public static Response login(String baseURL, String payload) {
        return RestAssured.given()
                .baseUri(baseURL)
                .basePath("/login")
                .header("Content-Type", "application/json")
                .body(payload)
                .log().all()
                .post()
                .then().extract().response();
    }

    // This is the create testimonial request for the testimonial API
    public static Response createTestimonial(String baseURL, String token, String payload) {
        return RestAssured.given()
                .baseUri(baseURL)
                .basePath("/testimonials")
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + token)
                .body(payload)
                .log().all()
                .post()
                .then().extract().response();

    }

    // This is the create testimonial request for the testimonial API without token (Negative Assertion)
    public static Response createTestimonialWithoutToken(String baseURL, String payload) {
        return RestAssured.given()
                .baseUri(baseURL)
                .basePath("/testimonials")
                .header("Content-Type", "application/json")
                .body(payload)
                .log().all()
                .post()
                .then().extract().response();
    }

    // This is the update testimonial request for the testimonial API
    public static Response updateTestimonial(String baseURL, String token, String id, String payload) {
        return RestAssured.given()
                .baseUri(baseURL)
                .basePath("/testimonials/" + id)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + token)
                .body(payload)
                .log().all()
                .put()
                .then().extract().response();
    }

    // This is the delete testimonial request for the testimonial API
    public static Response deleteTestimonial(String baseURL, String token, String id) {
        return RestAssured.given()
                .baseUri(baseURL)
                .basePath("/testimonials/" + id)
                .header("Authorization", "Bearer " + token)
                .log().all()
                .delete()
                .then().extract().response();
    }



}
