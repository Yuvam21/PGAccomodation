package com.mph.PGAccomodation.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mph.PGAccomodation.dao.PGRepository;
import com.mph.PGAccomodation.dto.PGDTO;
import com.mph.PGAccomodation.model.PG;

@Service
public class PGService {

    @Autowired
    private PGRepository pgRepository;

    public List<PGDTO> getAccommodationsByCity(long cityId) {
        List<PG> pgList = pgRepository.findByCity(cityId);
        List<PGDTO> dtoList = new ArrayList<>();

        for (PG pg : pgList) {
            PGDTO dto = new PGDTO(
                pg.getPgId(),
                pg.getName(),
                pg.getArea(),
                pg.getNumberOfRooms(),
                pg.getAvailableRooms(),
                pg.getPopularityCount(),
                pg.getLocality(),
                pg.getRentAmount(),
                pg.isAvailable(),
                pg.getOwner() != null ? pg.getOwner().getOwnerId() : null,
                pg.getCity() != null ? pg.getCity().getCityId() : null
            );
            dtoList.add(dto);
        }

        return dtoList;
    }

    public List<PGDTO> getAccommodationsByLocality(String locality) {
        List<PG> pgList = pgRepository.findByLocality(locality);
        List<PGDTO> dtoList = new ArrayList<>();

        for (PG pg : pgList) {
            PGDTO dto = new PGDTO(
                pg.getPgId(),
                pg.getName(),
                pg.getArea(),
                pg.getNumberOfRooms(),
                pg.getAvailableRooms(),
                pg.getPopularityCount(),
                pg.getLocality(),
                pg.getRentAmount(),
                pg.isAvailable(),
                pg.getOwner() != null ? pg.getOwner().getOwnerId() : null,
                pg.getCity() != null ? pg.getCity().getCityId() : null
            );
            dtoList.add(dto);
        }

        return dtoList;
    }

    public PGDTO getAccommodationById(long id) {
        PG pg = pgRepository.findById(id)
                            .orElseThrow(() -> new RuntimeException("PG not found with id: " + id));
        pg.setPopularityCount(pg.getPopularityCount() + 1);
        pgRepository.save(pg);

        return new PGDTO(
            pg.getPgId(),
            pg.getName(),
            pg.getArea(),
            pg.getNumberOfRooms(),
            pg.getAvailableRooms(),
            pg.getPopularityCount(),
            pg.getLocality(),
            pg.getRentAmount(),
            pg.isAvailable(),
            pg.getOwner() != null ? pg.getOwner().getOwnerId() : null,
            pg.getCity() != null ? pg.getCity().getCityId() : null
        );
    }
}
