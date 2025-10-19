package com.practice;

import com.practice.dto.ApiResponse;
import com.practice.entity.Country;
import com.practice.repository.CountryRepository;
import com.practice.service.CountryService;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class CountryServiceTest {

    @Mock
    private CountryRepository countryRepository;

    @InjectMocks
    private CountryService countryService;

    public CountryServiceTest() {
        MockitoAnnotations.openMocks(this); // This sets up the @Mock and @InjectMocks
    }

    @Test
    public void testCreateCountry() {
        // Given input country
        Country country = new Country(1L, "India", "Delhi");

        // When repository is called, return the same country
        when(countryRepository.save(country)).thenReturn(country);

        // Call the service method
        ApiResponse<Country> response = countryService.createCountry(country);

        // Then assert the expected output
        assertNotNull(response);
        assertEquals(200, response.getStatusCode());
        assertEquals("Country is saved successfully", response.getMsg());
        assertEquals("India", response.getData().getName());
        assertEquals("Delhi", response.getData().getCapital());

        // And verify the save() was called once
        verify(countryRepository, times(1)).save(country);
    }

    @Test
    @Order(2)
    public void testGetAllCountry() {
        Country country = new Country(1L, "India", "Delhi");
        Country country1 = new Country(2L, "Kuwait", "Kuwait City");

        List<Country> listCountry = Arrays.asList(country, country1);

        when(countryRepository.findAll()).thenReturn(listCountry);

        List<Country> allCountry = countryService.getAllCountry();

        assertEquals(2, allCountry.size());
        assertEquals("India", allCountry.get(0).getName());
        assertEquals("Kuwait", allCountry.get(1).getName());

        verify(countryRepository, times(1)).findAll();

    }
    @Test
    @Order(3)
    public void testFindById_WhenCountryExists() {
        // Arrange
        Country country = new Country(1L, "India", "Delhi");
        when(countryRepository.findById(1L)).thenReturn(Optional.of(country));

        // Act
        ApiResponse<Country> response = countryService.findById(1L);

        // Assert
        assertNotNull(response);
        assertEquals(200, response.getStatusCode());
        assertEquals("Found the country", response.getMsg());
        assertNotNull(response.getData());
        assertEquals("India", response.getData().getName());

        verify(countryRepository, times(1)).findById(1L);
    }

    @Test
    @Order(4)
    public void testFindById_WhenCountryNotFound() {
        // Arrange
        when(countryRepository.findById(2L)).thenReturn(Optional.empty());

        // Act
        ApiResponse<Country> response = countryService.findById(2L);

        // Assert
        assertNotNull(response);
        assertEquals(404, response.getStatusCode());
        assertEquals("Country not found", response.getMsg());
        assertNull(response.getData());

        verify(countryRepository, times(1)).findById(2L);
    }
    @Test
    @Order(5)
    public void testFindByIdAndName_Found() {
        // Arrange
        Long id = 1L;
        String name = "India";
        Country country = new Country(id, name, "Delhi");

        when(countryRepository.findByIdAndName(id, name)).thenReturn(Optional.of(country));

        // Act
        ApiResponse<Country> response = countryService.findByIDAndName(id, name);

        // Assert
        assertNotNull(response);
        assertEquals(200, response.getStatusCode());
        assertEquals("Found the country", response.getMsg());
        assertEquals("India", response.getData().getName());
        assertEquals("Delhi", response.getData().getCapital());

        verify(countryRepository, times(1)).findByIdAndName(id, name);
    }
    @Test
    @Order(6)
    public void testFindByIdAndName_NotFound() {
        // Arrange
        Long id = 2L;
        String name = "USA";

        when(countryRepository.findByIdAndName(id, name)).thenReturn(Optional.empty());

        // Act
        ApiResponse<Country> response = countryService.findByIDAndName(id, name);

        // Assert
        assertNotNull(response);
        assertEquals(404, response.getStatusCode());
        assertEquals("Country not found", response.getMsg());
        assertNull(response.getData());

        verify(countryRepository, times(1)).findByIdAndName(id, name);
    }
    @Test
    @Order(7)
    public void testUpdateCountry_WhenCountryExists() {
        // Arrange
        Long id = 1L;
        Country existingCountry = new Country(id, "India", "Delhi");
        Country updatedInput = new Country(null, "Bharat", "New Delhi"); // id null, just input data

        when(countryRepository.findById(id)).thenReturn(Optional.of(existingCountry));
        when(countryRepository.save(any(Country.class))).thenAnswer(i -> i.getArguments()[0]);

        // Act
        ApiResponse<Country> response = countryService.updatecountry(id, updatedInput);

        // Assert
        assertNotNull(response);
        assertEquals(200, response.getStatusCode());
        assertEquals("Update successfully", response.getMsg());
        assertEquals("Bharat", response.getData().getName());
        assertEquals("New Delhi", response.getData().getCapital());

        verify(countryRepository, times(1)).findById(id);
        verify(countryRepository, times(1)).save(existingCountry);
    }
    @Test
    @Order(8)
    public void testUpdateCountry_WhenCountryNotFound() {
        // Arrange
        Long id = 2L;
        Country updatedInput = new Country(null, "USA", "Washington");

        when(countryRepository.findById(id)).thenReturn(Optional.empty());

        // Act
        ApiResponse<Country> response = countryService.updatecountry(id, updatedInput);

        // Assert
        assertNotNull(response);
        assertEquals(404, response.getStatusCode());
        assertEquals("country not found", response.getMsg());
        assertNull(response.getData());

        verify(countryRepository, times(1)).findById(id);
        verify(countryRepository, never()).save(any(Country.class));
    }



}