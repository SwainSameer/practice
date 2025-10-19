package com.practice.controller;

import com.practice.dto.ApiResponse;
import com.practice.entity.Country;
import com.practice.service.CountryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/countries")
public class CountryController {

    private final CountryService countryService;

    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<Country>> createCountry(@RequestBody Country country) {
        ApiResponse<Country> response = countryService.createCountry(country);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<Country>>> findAllCountry() {
        List<Country> allCountry = countryService.getAllCountry();
        ApiResponse<List<Country>> response = new ApiResponse<>();
        response.setMsg("fetch all Country");
        response.setStatusCode(200);
        response.setData(allCountry);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Country>> findById(@PathVariable Long id) {
        ApiResponse<Country> response = countryService.findById(id);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Country>> findByIdAndName(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) String name
    ) {
        ApiResponse<Country> response = countryService.findByIDAndName(id, name);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Country>> updateCountry(
            @PathVariable Long id,
            @RequestBody Country country
    ) {
        ApiResponse<Country> response = countryService.updatecountry(id, country);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

}