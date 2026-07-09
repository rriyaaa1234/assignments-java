package com.cognizant.springlearn.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Service;

import com.cognizant.springlearn.Country;

@Service
public class CountryService {

    public List<Country> getAllCountries() {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("country.xml");

        List<Country> list = new ArrayList<>();

        list.add(context.getBean("country1", Country.class));
        list.add(context.getBean("country2", Country.class));
        list.add(context.getBean("country3", Country.class));
        list.add(context.getBean("country4", Country.class));

        return list;
    }
    public Country getCountry(String code) {

    return getAllCountries()
            .stream()
            .filter(c ->
                c.getCode().equalsIgnoreCase(code))
            .findFirst()
            .orElse(null);
}
}