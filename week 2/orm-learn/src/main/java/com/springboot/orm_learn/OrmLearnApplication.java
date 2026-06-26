//package com.springboot.orm_learn;

//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;

//@SpringBootApplication
//public class OrmLearnApplication {

	//public static void main(String[] args) {
		//SpringApplication.run(OrmLearnApplication.class, args);
	//}

//}

// this code works for handson 1 
/*package com.springboot.orm_learn;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.springboot.orm_learn.model.Country;
import com.springboot.orm_learn.service.CountryService;

@SpringBootApplication
public class OrmLearnApplication {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(OrmLearnApplication.class);

    private static CountryService countryService;

    public static void main(String[] args) {

        ApplicationContext context =
                SpringApplication.run(OrmLearnApplication.class, args);

        countryService = context.getBean(CountryService.class);

        testGetAllCountries();
    }

    private static void testGetAllCountries() {

        LOGGER.info("Start");

        List<Country> countries =
                countryService.getAllcountries();

        LOGGER.debug("Countries: {}", countries);
				        System.out.println(countries);


        LOGGER.info("End");
    }
}
    */

    // this for handson 5

    package com.springboot.orm_learn;
    import java.util.List;
    import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
    import org.springframework.boot.autoconfigure.SpringBootApplication;
    import org.springframework.context.ApplicationContext;
    import com.springboot.orm_learn.model.Country;
    import com.springboot.orm_learn.service.CountryService;
    import com.springboot.orm_learn.service.exception.*;

    @SpringBootApplication
    public class OrmLearnApplication{
        private static final Logger LOGGER=LoggerFactory.getLogger((OrmLearnApplication.class));

        private static CountryService countryservice ;
        public static void main(String[] args) throws Exception {
            ApplicationContext context=SpringApplication.run(OrmLearnApplication.class,args);
            countryservice=context.getBean(CountryService.class);
             testGetAllCountries();
             testFindCountries();
             testAddCountry();
             testUpdateCountry();
             testDeleteCountry();
             testSearchCountry();
        }
        private static void testGetAllCountries(){
            LOGGER.info("start");
            List<Country> countries=countryservice.getAllcountries();
            LOGGER.debug("Countries:{}",countries);
            LOGGER.info("End");
        }

        private static void testFindCountries() throws Exception{
            LOGGER.info("start");
            Country country=countryservice.findCountryByCode("IN");
            LOGGER.info("Country={}",country);
            System.out.println(country);

            LOGGER.info("End");
        }

        public static void testAddCountry() throws Exception{
            LOGGER.info("start");
            Country country=new Country("JP","Japan");
             countryservice.addCountry(country);
             Country result=countryservice.findCountryByCode("JP");
             LOGGER.debug("Country:{}",result);
             LOGGER.info(("End"));
        }
        private static void testUpdateCountry() throws Exception {

    LOGGER.info("Start");

    Country country =
            countryservice.findCountryByCode("JP");

    country.setName("Japan Updated");

    countryservice.updateCountry(country);

    Country result =
            countryservice.findCountryByCode("JP");

    System.out.println(result);

    LOGGER.info("End");
}
private static void testDeleteCountry() throws Exception {

    LOGGER.info("Start");

    countryservice.deleteCountry("JP");

    LOGGER.info("Deleted");

    LOGGER.info("End");
}
private static void testSearchCountry() {

    LOGGER.info("Start");

    List<Country> countries =
            countryservice.searchCountries("Uni");

    System.out.println(countries);

    LOGGER.info("End");
}
    
    }

