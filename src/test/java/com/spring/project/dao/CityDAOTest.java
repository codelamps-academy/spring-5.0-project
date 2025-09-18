package com.spring.project.dao;

import com.spring.project.entity.City;
import com.spring.project.service.CityService;
import jakarta.transaction.Transactional;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.Before;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ContextConfiguration;
import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;


import java.util.List;

@SpringBootTest
@ContextConfiguration(classes = {CityService.class})
@Transactional
public class CityDAOTest {

    @Autowired
    private CityService cityService;


    @BeforeEach
    public void setup(){

    }

    @Test
    public void testGetCities(){
        List<City> cities = cityService.getCities("IND", 1);
        assertNotNull(cities);
        assertFalse(cities.isEmpty());

        // verfikasi maksimal 10 data
        assertTrue(cities.size() <= 10);

        // verifikasi semua kota memiliki country code "IND"
//        for (City city : cities){
//            assertEquals("IND", city.getCountryCode());
//        }
    }

    @Test
    public void testGetCitiesWithNullPage(){
        // test tanpa pagination
        List<City> cities = cityService.getCities("IND", null);

        assertNotNull(cities);

        assertTrue(cities.size() >= 10);
    }

}
