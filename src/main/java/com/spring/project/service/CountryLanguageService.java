package com.spring.project.service;

import com.spring.project.entity.CountryLanguage;
import com.spring.project.repository.CountryLanguageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CountryLanguageService {

    @Autowired
    private CountryLanguageRepository countryLanguageRepository;

    // Mendapatkan daftar bahasa berdasarkan kode negara dengan sorting berdasarkan percentage desc
    public List<CountryLanguage> getLanguages(String countryCode, Integer pageNo){
        // membuat pageable object dengan sorting berdasarkan percentage des
        Pageable pageable = PageRequest.of(pageNo, 10, Sort.by("percentage").descending());

        Page<CountryLanguage> page = countryLanguageRepository.findByCountryCodeOrderByPercentageDesc(countryCode, pageable);
        return page.getContent();
    }

    // Menambahkan bahasa baru untuk suatu negara
    public void addLanguage(String countryCode, CountryLanguage countryLanguage){
        // set country code ke object
        countryLanguage.setCountryCode(countryCode);

        // save
        countryLanguageRepository.save(countryLanguage);
    }

    // mengecek apakah bahasa sudah ada
    public boolean languageExist(String countryCode, String language){
        return countryLanguageRepository.existsByCountryCodeAndLanguage(countryCode, language);
    }

    // delete language
    public void deleteLanguage(String countryCode, String language){
        // mengecek apakah language ada / exist
        if (!languageExist(countryCode, language)){
            throw new RuntimeException(String.format("Language %s not found for countryCode %s", language, countryCode));
        }

        countryLanguageRepository.deleteByCountryCodeAndLanguage(countryCode, language);

    }
}
