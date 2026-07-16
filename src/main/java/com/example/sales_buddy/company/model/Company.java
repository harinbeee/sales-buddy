package com.example.sales_buddy.company.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "companies")
public class Company {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 100)
	private String name;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private CompanyType companyType;

	//임시 - 기능 on/off를 위한 필드들
	@Column(nullable = false)
	private boolean useCustomerType;

	@Column(nullable = false)
	private boolean useProductMatching;

	private Company(String name, CompanyType companyType, boolean useCustomerType, boolean useProductMatching) {
		this.name = name;
		this.companyType = companyType;
		this.useCustomerType = useCustomerType;
		this.useProductMatching = useProductMatching;
	}

	public static Company createCompany(String name, CompanyType companyType, boolean useCustomerType, boolean useProductMatching) {
		return new Company(name, companyType, useCustomerType, useProductMatching);
	}

}
