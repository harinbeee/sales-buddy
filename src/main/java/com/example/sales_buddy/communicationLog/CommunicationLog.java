package com.example.sales_buddy.communicationLog;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.example.sales_buddy.customer.model.Customer;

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
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor (access = AccessLevel.PROTECTED)
@EntityListeners(AuditingEntityListener.class)
@Table(name = "commucication_logs")
public class CommunicationLog {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "customer_id", nullable = false)
	private Customer customer;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private CommunicationType communicationType;

	// AI가 제목까지 추출해주지만 수정가능하게!
	@Column(nullable = false, length = 100)
	private String title;

	// AI의 한줄요약
	@Column(nullable = false, columnDefinition = "TEXT")
	private String summary;

	// 통화녹음/문자 주고받은 전문
	@Column(nullable = false, columnDefinition = "TEXT")
	private String transscript;

	@CreatedDate
	@Column(nullable = false)
	private LocalDateTime createdAt;

	private CommunicationLog(Customer customer, CommunicationType communicationType, String title, String summary,
		String transscript) {
		this.customer = customer;
		this.communicationType = communicationType;
		this.title = title;
		this.summary = summary;
		this.transscript = transscript;
	}

	public static CommunicationLog of(Customer customer, CommunicationType communicationType, String title, String summary,
		String transscript) {
		return new CommunicationLog(customer, communicationType, title, summary, transscript);
	}
}
