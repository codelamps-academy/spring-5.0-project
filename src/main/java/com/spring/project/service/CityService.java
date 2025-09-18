package com.spring.project.service;

import com.spring.project.entity.City;
import com.spring.project.repository.CityRepository;
import lombok.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@Data
public class CityService {

    private static final int PAGE_SIZE = 10;

    @Autowired
    private CityRepository cityRepository;

    public CityService(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    public List<City> getCities(String countryCode, Integer pageNo){
        if (pageNo == null){
            return cityRepository.findByCountryCode(countryCode, Pageable.unpaged());
        }

        int page = pageNo - 1;
        Pageable pageable = PageRequest.of(page, PAGE_SIZE);
        return cityRepository.findByCountryCodeOrderByPopulationDesc(countryCode, pageable);
    }

    public City getCityDetail(Long cityId){
        Optional<City> cityOptional = cityRepository.findById(cityId);
        return cityOptional.orElse(null);
    }

    public Long addCity(String countryCode, City cities){
        if (cities == null) {
            throw new IllegalArgumentException("City object cannot be null");
        }
        cities.setCountryCode(countryCode);
        var savedCity = cityRepository.save(cities);
        return savedCity.getId();
    }

    public boolean deleteCity(Long cityId){
        if (cityId == null){
            throw new IllegalArgumentException("City ID cannot be null");
        }
        if (cityRepository.existsById(cityId)){
            cityRepository.deleteById(cityId);
            return true; // menghapus berhasil
        }
        return false; // kota tidak ditemukan
    }

}
