package com.mph.PGAccomodation.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
public class Tenant
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long tenantId;
	private String name;
	private int age;
	private String contactNo;
	
	@ManyToOne
	@JoinColumn(name = "pg_id")
	private PG pg;

	public Long getTenantId() {
		return tenantId;
	}

	public void setTenantId(Long tenantId) {
		this.tenantId = tenantId;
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

	public PG getPg() {
		return pg;
	}

	public void setPg(PG pg) {
		this.pg = pg;
	}

	@Override
	public String toString() {
		return "Tenant [tenantId=" + tenantId + ", name=" + name + ", age=" + age + ", contactNo=" + contactNo + ", pg="
				+ pg + "]";
	}
	
	
}
