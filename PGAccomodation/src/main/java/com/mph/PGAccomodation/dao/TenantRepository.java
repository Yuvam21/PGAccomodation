package com.mph.PGAccomodation.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.mph.PGAccomodation.model.Tenant;

@Repository
public interface TenantRepository extends JpaRepository<Tenant, Integer> {
}