package payloadBuilder;

public class TestimonialPayloads {

    // This is the payload for logging in to the application
    public static String loginPayload() {
        return "{\n" +
                "  \"email\": \"admin@gmail.com\",\n" +
                "  \"password\": \"@12345678\"\n" +
                "}";
    }

    // This is the payload for creating a new testimonial
    public static String createPayload() {
        return "{\n" +
                "  \"title\": \"Ali Dang's Testimonial\",\n" +
                "  \"content\": \"I am learning so much about automation in this bootcamp!\",\n" +
                "  \"rating\": \"5\",\n" +
                "  \"isPublic\": \"true\"\n" +
                "}";
    }


    // This is the payload for updating an existing testimonial
    public static String updatePayload() {
        return "{\n" +
                "  \"title\": \"Ali Dang's Updated Testimonial\",\n" +
                "  \"content\": \"I have learned even more about automation\",\n" +
                "  \"rating\": \"5\",\n" +
                "  \"isPublic\": \"true\"\n" +
                "}";
    }



}


