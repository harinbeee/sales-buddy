package com.example.sales_buddy.customer.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.example.sales_buddy.communicationLog.CommunicationLog;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EntityListeners(AuditingEntityListener.class)
@Table(name = "customer_histories")
public class CustomerHistory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne (fetch = FetchType.LAZY)
	@JoinColumn(name = "customer_id", nullable = false)
	private Customer customer;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private ActivityType activityType;

	@Column(nullable = false)
	private String title;

	@Column(nullable = false, columnDefinition = "TEXT")
	private String content;

	@OneToOne(fetch = FetchType.LAZY) // 1:1 관계로 변경
	@JoinColumn(name = "communication_log_id", nullable = true) // CALL/SMS 아닐 경우 null
	private CommunicationLog communicationLog;

	@CreatedDate
	@Column(nullable = false, updatable = false)
	private LocalDateTime createdAt;

	// 문자나 대화가 아닌 경우
	private CustomerHistory(Customer customer, ActivityType activityType, String title, String content) {
		this.customer = customer;
		this.activityType = activityType;
		this.title = title;
		this.content = content;
	}

	public static CustomerHistory of(Customer customer, ActivityType activityType, String title, String content) {
		CustomerHistory history = new CustomerHistory(customer, activityType, title, content);
		customer.addHistory(history);
		return history;
	}

	// 문자나 대화인 경우
	private CustomerHistory(Customer customer, ActivityType activityType, String title, String content, CommunicationLog communicationLog) {
		this.customer = customer;
		this.activityType = activityType;
		this.title = title;
		this.content = content;
		this.communicationLog = communicationLog;
	}

	public static CustomerHistory ofWithLog(Customer customer, ActivityType activityType, String title, String content, CommunicationLog communicationLog) {
		return new CustomerHistory(customer, activityType, title, content, communicationLog);
	}

}
