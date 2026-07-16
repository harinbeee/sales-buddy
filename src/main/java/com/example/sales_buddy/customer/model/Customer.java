package com.example.sales_buddy.customer.model;

import java.util.ArrayList;
import java.util.List;

import com.example.sales_buddy.user.model.User;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "customers")
public class Customer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String name;

	@Column(nullable = false)
	private String phone;

	@Column(nullable = true)
	private String description;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false)
	private User manager;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private CustomerType customerType;

	// @Column(nullable = false)
	// private InterestedLevel interestedLevel;  -> 중간 엔티티에 있음

	@OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
	@OrderBy("createdAt DESC")
	private List<CustomerHistory> histories = new ArrayList<>();

	public void addHistory(CustomerHistory history) {
		this.histories.add(history);
	}

	private Customer(String name, String phone, String description, User manager, CustomerType customerType,
		List<CustomerHistory> histories) {
		this.name = name;
		this.phone = phone;
		this.description = description;
		this.manager = manager;
		this.customerType = customerType;
		this.histories = histories;
	}

	public static Customer of(String name, String phone, String description, User manager, CustomerType customerType,
		List<CustomerHistory> histories) {
		return new Customer(name, phone, description, manager, customerType, histories);
	}
}
