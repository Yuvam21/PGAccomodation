package com.mph.PGAccomodation.dto;

import com.mph.PGAccomodation.model.Owner;

public class OwnerDTO
{
	private Long ownerId;
    private String name;
    private int age;
    private String contactNo;
    private String emailId;
    
    
	public Long getOwnerId() {
		return ownerId;
	}


	public void setOwnerId(Long ownerId) {
		this.ownerId = ownerId;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getAge() {
		return age;
	}


	public void setAge(int age) {
		this.age = age;
	}


	public String getContactNo() {
		return contactNo;
	}


	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}


	public String getEmailId() {
		return emailId;
	}


	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}


	public OwnerDTO(Long ownerId, String name, int age, String contactNo, String emailId) {
		super();
		this.ownerId = ownerId;
		this.name = name;
		this.age = age;
		this.contactNo = contactNo;
		this.emailId = emailId;
	}
    
//	public OwnerDTO(Owner owner) {
//        this.ownerId = owner.getOwnerId();
//        this.name = owner.getName();
//        this.age = owner.getAge();
//        this.contactNo = owner.getContactNo();
//        this.emailId = owner.getEmailId();
//    }
}
