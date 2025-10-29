package com.mph.PGAccomodation.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mph.PGAccomodation.model.PG;

@Repository
public interface PGRepository extends JpaRepository<PG, Long>
{
	List<PG> findByOwnerOwnerId(Long ownerId);
	
	@Query("SELECT p FROM PG p JOIN p.city c WHERE c.cityId = :cityId")
	List<PG> findByCity(@Param("cityId") long cityId);

	@Query("SELECT p FROM PG p WHERE p.locality = :locality")
    List<PG> findByLocality(@Param("locality") String locality);
}

