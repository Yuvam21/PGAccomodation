package com.mph.PGAccomodation.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mph.PGAccomodation.model.Owner;

@Repository
public interface OwnerRepository extends JpaRepository<Owner, Long>
{
	@Query("SELECT p.owner FROM PG p WHERE p.pgId = :pgId")
	Owner findOwnerByPG(@Param("pgId") long pgId);
}
