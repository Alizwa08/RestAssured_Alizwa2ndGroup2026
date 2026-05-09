package testimonialTests;

import commons.Paths;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import payloadBuilder.TestimonialPayloads;
import requestBuilder.TestimonialRequests;

public class TestimonialTests extends Paths {

    // This test case verifies the login functionality with valid credentials
    @Test(priority = 0)
    public void Login() {
        Response response = TestimonialRequests.login(baseURL, TestimonialPayloads.loginPayload());

        System.out.println("Login Status: " + response.getStatusCode());
        System.out.println("Login Body: " + response.getBody().asString());
        Assert.assertEquals(response.getStatusCode(), 200, "Login failed");

        adminToken = response.jsonPath().getString("data.token");
        System.out.println("Token: " + adminToken);
    }

    // This test case verifies the creation of a testimonial with valid payload
    @Test(priority = 1)
    public void CreateTestimonial() {
        Response response = TestimonialRequests.createTestimonial(baseURL, adminToken, TestimonialPayloads.createPayload());

        System.out.println("Create Status: " + response.getStatusCode());
        System.out.println("Create Body: " + response.getBody().asString());
        Assert.assertEquals(response.getStatusCode(), 201, "Create testimonial failed");

        testimonialId = response.jsonPath().getString("data.Id");
        System.out.println("Testimonial ID: " + testimonialId);
    }

    // This test case verifies the update of a testimonial with valid ID and payload
    @Test(priority = 2)
    public void UpdateTestimonial() {
        Response response = TestimonialRequests.updateTestimonial(baseURL, adminToken, testimonialId, TestimonialPayloads.updatePayload());

        System.out.println("Update Status: " + response.getStatusCode());
        System.out.println("Update Body: " + response.getBody().asString());
        Assert.assertEquals(response.getStatusCode(), 200, "Update testimonial failed");
    }

    // This test case verifies the deletion of a testimonial with valid ID
    @Test(priority = 3)
    public void DeleteTestimonial() {
        Response response = TestimonialRequests.deleteTestimonial(baseURL, adminToken, testimonialId);

        System.out.println("Delete Status: " + response.getStatusCode());
        System.out.println("Delete Body: " + response.getBody().asString());
        Assert.assertEquals(response.getStatusCode(), 200, "Delete testimonial failed");
    }

    // This test case verifies the deletion of a testimonial with invalid ID
    @Test(priority = 4)
    public void CreateTestimonialWithoutToken() {
        Response response = TestimonialRequests.createTestimonialWithoutToken(baseURL, TestimonialPayloads.createPayload());

        System.out.println("No Token Status: " + response.getStatusCode());
        System.out.println("No Token Body: " + response.getBody().asString());
        Assert.assertNotEquals(response.getStatusCode(), 201, "Should not create without token");
    }

    // This test case verifies the update of a testimonial with invalid ID
    @Test(priority = 5)
    public void UpdateTestimonialWithInvalidId() {
        Response response = TestimonialRequests.updateTestimonial(baseURL, adminToken, "invalid-id-000", TestimonialPayloads.updatePayload());

        System.out.println("Invalid Update Status: " + response.getStatusCode());
        System.out.println("Invalid Update Body: " + response.getBody().asString());

        boolean success = response.jsonPath().getBoolean("success");
        Assert.assertFalse(success, "Should not update with invalid ID");
    }

    // This test case verifies the deletion of a testimonial with invalid ID
    @Test(priority = 6)
    public void DeleteTestimonialWithInvalidId() {
        Response response = TestimonialRequests.deleteTestimonial(baseURL, adminToken, "invalid-id-000");

        System.out.println("Invalid Delete Status: " + response.getStatusCode());
        System.out.println("Invalid Delete Body: " + response.getBody().asString());

        boolean success = response.jsonPath().getBoolean("success");
        Assert.assertFalse(success, "Should not delete with invalid ID");
    }

}
