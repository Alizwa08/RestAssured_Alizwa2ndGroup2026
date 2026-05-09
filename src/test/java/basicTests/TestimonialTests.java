package basicTests;


import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
public class TestimonialTests {

    String baseURL = "https://www.ndosiautomation.co.za/APIDEV";
    String adminToken;
    String testimonialId;

    //Login using admin credentials + retrieve token
    @Test(priority = 0)
    public void Login() {

        String payload = "{\n" +
                "  \"email\": \"admin@gmail.com\",\n" +
                "  \"password\": \"@12345678\"\n" +
                "}";

        Response response = RestAssured.given()
                .baseUri(baseURL)
                .basePath("/login")
                .header("Content-Type", "application/json")
                .body(payload)
                .log().all()
                .post()
                .then().extract().response();

        System.out.println("Login Status: " + response.getStatusCode());
        System.out.println("Login Body: " + response.getBody().asString());
        Assert.assertEquals(response.getStatusCode(), 200, "Login failed");

        adminToken = response.jsonPath().getString("data.token");
        System.out.println("Token: " + adminToken);
    }

    //Create a testimonial
    @Test(priority = 1)
    public void CreateTestimonial() {

        String payload = "{\n" +
                "  \"title\": \"Ali Dang's Testimonial\",\n" +
                "  \"content\": \"I am learning so much about automation in this bootcamp!\",\n" +
                "  \"rating\": \"5\",\n" +
                "  \"isPublic\": \"true\"\n" +
                "}";

        Response response = RestAssured.given()
                .baseUri(baseURL)
                .basePath("/testimonials")
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + adminToken)
                .body(payload)
                .log().all()
                .post()
                .then().extract().response();

        System.out.println("Create Status: " + response.getStatusCode());
        System.out.println("Create Body: " + response.getBody().asString());
        Assert.assertEquals(response.getStatusCode(), 201, "Create testimonial failed");

        testimonialId = response.jsonPath().getString("data.Id");
        System.out.println("Testimonial ID: " + testimonialId);
    }

    //Update a testimonial
    @Test(priority = 2)
    public void UpdateTestimonial() {

        String payload = "{\n" +
                "  \"title\": \"Ali Dang's Updated Testimonial\",\n" +
                "  \"content\": \"I have learned even more about automation\",\n" +
                "  \"rating\": \"5\",\n" +
                "  \"isPublic\": \"true\"\n" +
                "}";

        Response response = RestAssured.given()
                .baseUri(baseURL)
                .basePath("/testimonials/" + testimonialId)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + adminToken)
                .body(payload)
                .log().all()
                .put()
                .then().extract().response();

        System.out.println("Update Status: " + response.getStatusCode());
        System.out.println("Update Body: " + response.getBody().asString());
        Assert.assertEquals(response.getStatusCode(), 200, "Update testimonial failed");
    }

    //Delete a testimonial
    @Test(priority = 3)
    public void DeleteTestimonial() {

        Response response = RestAssured.given()
                .baseUri(baseURL)
                .basePath("/testimonials/" + testimonialId)
                .header("Authorization", "Bearer " + adminToken)
                .log().all()
                .delete()
                .then().extract().response();

        System.out.println("Delete Status: " + response.getStatusCode());
        System.out.println("Delete Body: " + response.getBody().asString());
        Assert.assertEquals(response.getStatusCode(), 200, "Delete testimonial failed");
    }

}
