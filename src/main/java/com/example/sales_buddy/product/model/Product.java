package com.example.sales_buddy.product.model;

import com.example.sales_buddy.customer.model.Customer;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "products")
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 100)
	private String name;

	@Column(nullable = true)
	private Long price;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "customer_id", nullable = false)
	private Customer seller;

	@Column(nullable = true, columnDefinition = "TEXT")
	private String description;

	private Product(String name, Long price, Customer seller, String description) {
		this.name = name;
		this.price = price;
		this.seller = seller;
		this.description = description;
	}

	public static Product createProduct(String name, Long price, Customer seller, String description) {
		return new Product(name, price, seller, description);
	}
}
