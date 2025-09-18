package com.spring.project.repository;

import com.spring.project.entity.Country;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CountryRepository extends JpaRepository<Country, String> {

    List<Country> findByNameContaining(String search);
    List<Country> findByContinent(String continent);

}
