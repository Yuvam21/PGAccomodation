package com.mph.PGAccomodation.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mph.PGAccomodation.model.City;

public interface CityRepository extends JpaRepository<City, Long>
{

}
