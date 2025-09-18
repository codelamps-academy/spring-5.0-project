package com.spring.project.repository;

import com.spring.project.entity.CountryLanguage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CountryLanguageRepository extends JpaRepository<CountryLanguage, String> {

    // find languages by country code, ordered by percentage
    Page<CountryLanguage> findByCountryCodeOrderByPercentageDesc(String countryCode, Pageable pageNo);

    // Mengecek apakah kombinasi country code dan language sudah ada
    boolean existsByCountryCodeAndLanguage(String countryCode, String language);

    // menghapus bahasa berdasarkan country code dan language
    long deleteByCountryCodeAndLanguage(String countryCode, String language);
}
