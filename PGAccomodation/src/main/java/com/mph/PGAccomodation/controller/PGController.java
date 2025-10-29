package com.mph.PGAccomodation.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mph.PGAccomodation.dto.PGDTO;
import com.mph.PGAccomodation.service.PGService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@Tag(name="PG API")
@RequestMapping("/pg")
public class PGController {

    @Autowired
    private PGService pgService;

    @GetMapping("/{city_id}")
    @Operation
    public ResponseEntity<List<PGDTO>> getPGsByCity(@PathVariable long city_id) {
        List<PGDTO> pgList = pgService.getAccommodationsByCity(city_id);
        if (pgList.isEmpty()) {
            return ResponseEntity.noContent().build(); 
        }
        return ResponseEntity.ok(pgList);
    }

    @GetMapping("/locality/{locality}")
    @Operation
    public ResponseEntity<List<PGDTO>> getPGsByLocality(@PathVariable String locality) {
        List<PGDTO> pgList = pgService.getAccommodationsByLocality(locality);
        if (pgList.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(pgList);
    }

    @GetMapping("/details/{id}")
    @Operation
    public ResponseEntity<PGDTO> getPGsById(@PathVariable long id) {
        try {
            PGDTO pgDto = pgService.getAccommodationById(id);
            return ResponseEntity.ok(pgDto);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
