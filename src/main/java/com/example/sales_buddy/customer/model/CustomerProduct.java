package com.example.sales_buddy.customer.model;

import com.example.sales_buddy.product.model.Product;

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
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "customer_products")
public class CustomerProduct {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "buyer_id", nullable = false)
	private Customer buyer;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "product_id", nullable = false)
	private Product product;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private InterestedLevel interestedLevel;

	private CustomerProduct(Customer buyer, Product product, InterestedLevel interestedLevel) {
		this.buyer = buyer;
		this.product = product;
		this.interestedLevel = interestedLevel;
	}

	public static CustomerProduct match(Customer buyer, Product product, InterestedLevel interestedLevel) {
		if (buyer.getCustomerType() != CustomerType.BUYER) {
			throw new IllegalArgumentException("매수자 타입의 고객만 상품 매칭이 가능합니다.");
		}
		return new CustomerProduct(buyer, product, interestedLevel);
	}
}
