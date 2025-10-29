package com.mph.PGAccomodation.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.jaxb.SpringDataJaxb.OrderDto;
import org.springframework.stereotype.Service;

import com.mph.PGAccomodation.dao.CityRepository;
import com.mph.PGAccomodation.dao.OwnerRepository;
import com.mph.PGAccomodation.dao.PGRepository;
import com.mph.PGAccomodation.dto.OwnerDTO;
import com.mph.PGAccomodation.dto.PGDTO;
import com.mph.PGAccomodation.model.City;
import com.mph.PGAccomodation.model.Owner;
import com.mph.PGAccomodation.model.PG;

@Service
public class OwnerService
{
	@Autowired
	private OwnerRepository ownerRepo;
	@Autowired
	private PGRepository pgRepo;
	@Autowired
	private CityRepository cityRepo;
	
	public Owner addOwner(OwnerDTO ownerdto)
	{
		if (ownerdto.getAge() < 18) {
	        throw new IllegalArgumentException("Owner must be at least 18 years old.");
	    }
		Owner owner = new Owner();
		owner.setAge(ownerdto.getAge());
		owner.setContactNo(ownerdto.getContactNo());
		owner.setEmailId(ownerdto.getEmailId());
		owner.setName(ownerdto.getName());
		owner.setPgList(new ArrayList<PG>());
		return ownerRepo.save(owner);
	}
	
	public List<PG> getPGsByOwner(Long ownerId)
	{
		return pgRepo.findByOwnerOwnerId(ownerId);
	}
	
	public PG addPG(Long ownerId, PGDTO pgdto)
	{
		 Owner owner = ownerRepo.findById(ownerId)
		            .orElseThrow(() -> new RuntimeException("Owner not found"));

		    City city = cityRepo.findById(pgdto.getCityId())
		            .orElseThrow(() -> new RuntimeException("City not found"));
		    
		    PG pg = new PG();
		    pg.setName(pgdto.getName());
		    pg.setArea(pgdto.getArea());
		    pg.setNumberOfRooms(pgdto.getNumberOfRooms());
		    pg.setAvailableRooms(pgdto.getAvailableRooms());
		    pg.setPopularityCount(pgdto.getPopularityCount());
		    pg.setLocality(pgdto.getLocality());
		    pg.setRentAmount(pgdto.getRentAmount());
		    pg.setAvailable(pgdto.getAvailableRooms() > 0);
		    pg.setOwner(owner);
		    pg.setCity(city);
		    
		    return pgRepo.save(pg);
	}
	
	public OwnerDTO getOwnerByPGId(long pgId) {
	    Owner owner = ownerRepo.findOwnerByPG(pgId);
	    return new OwnerDTO(
	    	    owner.getOwnerId(),
	    	    owner.getName(),
	    	    owner.getAge(),
	    	    owner.getContactNo(),
	    	    owner.getEmailId()
	    	);
	}
	
	public PG editPGDetails(Long ownerId, PGDTO pgdto)
	{
		 PG pg = pgRepo.findById(pgdto.getPgId())
	                .orElseThrow(() -> new RuntimeException("PG not found"));
		 
		 if(!pg.getOwner().getOwnerId().equals(ownerId))
		 {
			 throw new RuntimeException("Unauthorized access: This PG does not belong to owner with this ownerid");
		 }
	        pg.setName(pgdto.getName());
	        pg.setArea(pgdto.getArea());
	        pg.setLocality(pgdto.getLocality());
	        pg.setNumberOfRooms(pgdto.getNumberOfRooms());
	        pg.setAvailableRooms(pgdto.getAvailableRooms());
	        pg.setRentAmount(pgdto.getRentAmount());
	        pg.setAvailable(pgdto.getAvailableRooms() > 0);

	        return pgRepo.save(pg);
	}
	public void deletePG(Long pgId)
	{
		PG pg = pgRepo.findById(pgId)
				.orElseThrow(()->new RuntimeException("PG not found"));
        pgRepo.delete(pg);
    }
}
