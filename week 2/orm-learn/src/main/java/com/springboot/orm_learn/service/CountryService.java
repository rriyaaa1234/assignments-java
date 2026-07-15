package com.springboot.orm_learn.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.springboot.orm_learn.model.Country;
import com.springboot.orm_learn.repository.CountryRepository;
import com.springboot.orm_learn.service.exception.CountryNotFoundException;

@Service
public class CountryService {

    @Autowired
    private CountryRepository countryRepository;

    @Transactional
    public List<Country> getAllcountries() {
        return countryRepository.findAll();

    }

    @Transactional
    public Country findCountryByCode(String Code) throws CountryNotFoundException{
        return countryRepository.findById(Code)
              .orElseThrow(()-> new CountryNotFoundException("country not found"));

    }

    @Transactional
    public void addCountry(Country country){
        countryRepository.save(country);
    }

    @Transactional
public void updateCountry(Country country) {
    countryRepository.save(country);
}

@Transactional
public void deleteCountry(String code) {
    countryRepository.deleteById(code);
}
    @Transactional
public List<Country> searchCountries(String text) {
    return countryRepository
            .findByNameContainingIgnoreCase(text);
}
}

//Why @Transactional?

//Spring automatically:

//Opens DB connection
//Starts transaction
//Executes query
//Commits transaction
//Closes connection

//You don't write JDBC code.