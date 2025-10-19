package com.practice;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.practice.entity.Country;
import com.practice.dto.ApiResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class CountryControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateCountryWithExpectedJson() throws Exception {
        String url = "/api/v1/countries/create";

        Country country = new Country();
        country.setName("India");
        country.setCapital("Delhi");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Country> request = new HttpEntity<>(country, headers);

        ResponseEntity<ApiResponse> response = restTemplate.postForEntity(
                url,
                request,
                ApiResponse.class
        );

        assertEquals(HttpStatus.CREATED, response.getStatusCode());

        // Convert response to JSON string
        String actualJson = objectMapper.writeValueAsString(response.getBody());

        // Define the expected JSON structure (update as per your ApiResponse structure)
        String expectedJson = """
            {
              "statusCode": 201,
              "msg": "success",
              "data": {
                "name": "India",
                "capital": "Delhi"
              }
            }
            """;

        // Optional: Clean up whitespace if needed
        String expected = objectMapper.readTree(expectedJson).toString();
        String actual = objectMapper.readTree(actualJson).toString();

        assertEquals(expected, actual);
    }
}
