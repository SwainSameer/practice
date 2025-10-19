package com.practice;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.practice.controller.CountryController;
import com.practice.dto.ApiResponse;
import com.practice.entity.Country;
import com.practice.service.CountryService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CountryController.class)
public class CountryControllerWebMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CountryService countryService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @Order(1)
    @DisplayName("POST /api/v1/countries/create")
    void testCreateCountry() throws Exception {
        Country input = new Country(1L, "India", "Delhi");

        ApiResponse<Country> response = new ApiResponse<>();
        response.setData(input);
        response.setMsg("Created");
        response.setStatusCode(201);

        when(countryService.createCountry(any(Country.class))).thenReturn(response);

        mockMvc.perform(post("/api/v1/countries/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.name").value("India"))
                .andExpect(jsonPath("$.data.capital").value("Delhi"))
                .andExpect(jsonPath("$.msg").value("Created"))
                .andExpect(jsonPath("$.statusCode").value(201));
    }

    @Test
    @Order(2)
    @DisplayName("GET /api/v1/countries/all")
    void testGetAllCountries() throws Exception {
        List<Country> countries = List.of(
                new Country(1L, "India", "Delhi"),
                new Country(2L, "USA", "Washington")
        );

        when(countryService.getAllCountry()).thenReturn(countries);

        mockMvc.perform(get("/api/v1/countries/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.length()").value(2))
                .andExpect(jsonPath("$.data[0].name").value("India"))
                .andExpect(jsonPath("$.data[1].capital").value("Washington"))
                .andExpect(jsonPath("$.msg").value("fetch all Country"))
                .andExpect(jsonPath("$.statusCode").value(200));
    }

    @Test
    @Order(3)
    @DisplayName("GET /api/v1/countries/{id}")
    void testGetCountryById() throws Exception {
        Long id = 1L;
        Country country = new Country(id, "India", "Delhi");

        ApiResponse<Country> response = new ApiResponse<>();
        response.setData(country);
        response.setMsg("Found");
        response.setStatusCode(200);

        Mockito.when(countryService.findById(id)).thenReturn(response);

        mockMvc.perform(get("/api/v1/countries/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value("India"))
                .andExpect(jsonPath("$.data.capital").value("Delhi"))
                .andExpect(jsonPath("$.msg").value("Found"))
                .andExpect(jsonPath("$.statusCode").value(200));
    }

    @Test
    @Order(4)
    @DisplayName("GET /api/v1/countries/search?id=1&name=India")
    void testSearchCountryByIdAndName() throws Exception {
        Long id = 1L;
        String name = "India";
        Country country = new Country(id, name, "Delhi");

        ApiResponse<Country> response = new ApiResponse<>();
        response.setData(country);
        response.setMsg("Found");
        response.setStatusCode(200);

        Mockito.when(countryService.findByIDAndName(id, name)).thenReturn(response);

        mockMvc.perform(get("/api/v1/countries/search")
                        .param("id", String.valueOf(id))
                        .param("name", name))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value("India"))
                .andExpect(jsonPath("$.data.capital").value("Delhi"))
                .andExpect(jsonPath("$.msg").value("Found"))
                .andExpect(jsonPath("$.statusCode").value(200));
    }

    @Test
    @Order(5)
    @DisplayName("PUT /api/v1/countries/{id}")
    void testUpdateCountry() throws Exception {
        Long id = 1L;
        Country updatedCountry = new Country(id, "USA", "Washington");

        ApiResponse<Country> response = new ApiResponse<>();
        response.setData(updatedCountry);
        response.setMsg("Updated");
        response.setStatusCode(200);

        when(countryService.updatecountry(eq(id), any(Country.class))).thenReturn(response);

        mockMvc.perform(put("/api/v1/countries/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedCountry)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value("USA"))
                .andExpect(jsonPath("$.data.capital").value("Washington"))
                .andExpect(jsonPath("$.msg").value("Updated"))
                .andExpect(jsonPath("$.statusCode").value(200));
    }
}
