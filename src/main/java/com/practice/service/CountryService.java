package com.practice.service;

import com.practice.dto.ApiResponse;
import com.practice.entity.Country;
import com.practice.repository.CountryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CountryService {
    private CountryRepository countryRepository;

    public CountryService(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;

    }

    public ApiResponse<Country> createCountry(Country country) {
        Country saved = countryRepository.save(country);
        ApiResponse<Country> response = new ApiResponse<>();
        response.setMsg("Country is saved successfully");
        response.setStatusCode(200);
        response.setData(saved);
        return response;
    }

    public List<Country> getAllCountry() {
        return countryRepository.findAll();
    }

    public ApiResponse<Country> findById(Long id) {
        Optional<Country> opId = countryRepository.findById(id);

        ApiResponse<Country> response = new ApiResponse<>();

        if (opId.isPresent()) {
            Country country = opId.get();
            response.setMsg("Found the country");
            response.setStatusCode(200);
            response.setData(country);
        } else {
            response.setMsg("Country not found");
            response.setStatusCode(404);
            response.setData(null);
        }

        return response;
    }
    public ApiResponse<Country> findByIDAndName(Long id,String name){
        Optional<Country> opIdAndName = countryRepository.findByIdAndName(id, name);
        ApiResponse<Country> response = new ApiResponse<>();
        if(opIdAndName.isPresent()){
            Country country = opIdAndName.get();
            response.setMsg("Found the country");
            response.setStatusCode(200);
            response.setData(country);
        }else {
            response.setMsg("Country not found");
            response.setStatusCode(404);
            response.setData(null);
        }
        return response;
    }
    public ApiResponse<Country> updatecountry(Long id, Country updatecountry){
        Optional<Country> opid = countryRepository.findById(id);
        ApiResponse<Country> response= new ApiResponse<>();
        if(opid.isPresent()){
            Country existingcountry = opid.get();
            existingcountry.setName(updatecountry.getName());
            existingcountry.setCapital(updatecountry.getCapital());
            Country saved = countryRepository.save(existingcountry);
            response.setMsg("Update successfully");
            response.setStatusCode(200);
            response.setData(saved);
        }else{
            response.setMsg("country not found");
            response.setStatusCode(404);
            response.setData(null);
        }
        return response;
    }
}