package com.practice;

import com.practice.controller.CountryController;
import com.practice.dto.ApiResponse;
import com.practice.entity.Country;
import com.practice.service.CountryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class CountryControllerTest {

    @Mock
    private CountryService countryService;

    @InjectMocks
    private CountryController countryController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    @Order(1)
    void createCountryTest() {
        // Arrange
        Country country = new Country(1L, "India", "Delhi");
        ApiResponse<Country> response = new ApiResponse<>();
        response.setMsg("country is created");
        response.setStatusCode(201);
        response.setData(country);

        when(countryService.createCountry(country)).thenReturn(response);

        // Act
        ResponseEntity<ApiResponse<Country>> result = countryController.createCountry(country);

        // Assert
        assertThat(result.getStatusCodeValue()).isEqualTo(201);
        assertThat(result.getBody().getData().getName()).isEqualTo("India");
        assertThat(result.getBody().getData().getCapital()).isEqualTo("Delhi");

        verify(countryService).createCountry(country);
    }

    @Test
    @Order(2)
    void testFindAllCountry() {
        List<Country> countries = List.of(new Country(1L, "India", "Delhi"), new Country(2L, "USA", "washington"));
        when(countryService.getAllCountry()).thenReturn(countries);

        ResponseEntity<ApiResponse<List<Country>>> result = countryController.findAllCountry();

        assertThat(result.getStatusCodeValue()).isEqualTo(200);
        assertThat(result.getBody().getData().size()).isEqualTo(2);
        assertThat(result.getBody().getData().get(1).getName()).isEqualTo("USA");

        verify(countryService).getAllCountry();
    }

    @Test
    @Order(3)
    void testFindById() {
        Long id = 1L;
        Country country = new Country(id, "India", "Delhi");
        ApiResponse<Country> response = new ApiResponse<>();
        response.setData(country);
        response.setStatusCode(200);
        response.setMsg("Found");

        when(countryService.findById(id)).thenReturn(response);

        ResponseEntity<ApiResponse<Country>> result = countryController.findById(id);

        assertThat(result.getStatusCodeValue()).isEqualTo(200);
        assertThat(result.getBody().getData().getName()).isEqualTo("India");
        verify(countryService).findById(id);
    }

    @Test
    @Order(4)
    void testFindByIdAndName() {
        Long id = 1L;
        String name = "India";
        Country country = new Country(1L, "India", "Delhi");
        ApiResponse<Country> response = new ApiResponse<>();
        response.setData(country);
        response.setStatusCode(200);
        response.setMsg("Found");

        when(countryService.findByIDAndName(id, name)).thenReturn(response);

        ResponseEntity<ApiResponse<Country>> result = countryController.findByIdAndName(id, name);

        assertThat(result.getStatusCodeValue()).isEqualTo(200);
        assertThat(result.getBody().getData().getName()).isEqualTo("India");
        verify(countryService).findByIDAndName(id, name);
    }

    @Test
    @Order(5)
    void testUpdateCountry() {
        Long id = 1L;
        Country updated = new Country(1L, "USA", "washington");
        ApiResponse<Country> response = new ApiResponse<>();
        response.setData(updated);
        response.setStatusCode(200);
        response.setMsg("Updated");

        when(countryService.updatecountry(id, updated)).thenReturn(response);

        ResponseEntity<ApiResponse<Country>> result = countryController.updateCountry(id, updated);

        assertThat(result.getStatusCodeValue()).isEqualTo(200);
        assertThat(result.getBody().getData().getName()).isEqualTo("USA");
        assertThat(result.getBody().getData().getCapital()).isEqualTo("washington");

        verify(countryService).updatecountry(id, updated);
    }
}