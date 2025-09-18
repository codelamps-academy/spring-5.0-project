package com.spring.project.repository;

import com.spring.project.entity.City;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CityRepository extends JpaRepository<City, Long> {

    // find by country code
    List<City> findByCountryCode(String countryCode, Pageable pageable);
    // find by country code and order by population descending
    List<City> findByCountryCodeOrderByPopulationDesc(String countryCode, Pageable pageable);
}
