package com.mph.PGAccomodation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mph.PGAccomodation.dto.OwnerDTO;
import com.mph.PGAccomodation.dto.PGDTO;
import com.mph.PGAccomodation.model.Owner;
import com.mph.PGAccomodation.model.PG;
import com.mph.PGAccomodation.service.OwnerService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "Owner API")
@RequestMapping("/owner")
public class OwnerController
{
	@Autowired
    private OwnerService ownerService;
	
	@PostMapping("/add")
	@Operation
    public ResponseEntity<Owner> addOwner(@RequestBody OwnerDTO ownerDTO) {
        Owner owner = ownerService.addOwner(ownerDTO);
        return ResponseEntity.ok(owner);
    }
	
	@PostMapping("/{ownerId}/places/add")
	@Operation
    public ResponseEntity<PG> addPG(@PathVariable Long ownerId, @RequestBody PGDTO pgdto)
	{
        PG newpg = ownerService.addPG(ownerId, pgdto);
        return ResponseEntity.ok(newpg);
    }
	
	@GetMapping("/{ownerId}/places")
	@Operation
    public ResponseEntity<List<PG>> getPGsByOwner(@PathVariable Long ownerId) {
        List<PG> pgList = ownerService.getPGsByOwner(ownerId);
        return ResponseEntity.ok(pgList);
    }
	
	@PutMapping("{ownerId}/places/edit")
	@Operation
    public ResponseEntity<PG> editPGDetails(@PathVariable Long ownerId, @RequestBody PGDTO pgdto) {
        PG updated = ownerService.editPGDetails(ownerId,pgdto);
        return ResponseEntity.ok(updated);
    }

	@DeleteMapping("/places/delete/{pgId}")
	@Operation
	public ResponseEntity<String> deletePG(@PathVariable Long pgId) {
	        ownerService.deletePG(pgId);
	        return ResponseEntity.ok("PG deleted successfully");
	    }
	
	@GetMapping("/pg/{id}")
	@Operation
	public ResponseEntity<OwnerDTO> getOwnersByPGId(@PathVariable long id) {
	    try {
	        OwnerDTO ownerDto = ownerService.getOwnerByPGId(id);
	        return ResponseEntity.ok(ownerDto);
	    } catch (RuntimeException e) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
	    }
	}
	
}
