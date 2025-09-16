package com.example.weatherspring.weatherapi.repository;

import com.example.weatherspring.weatherapi.model.CidadeFavorita;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WeatherRepository extends JpaRepository<CidadeFavorita, Long> {
}
