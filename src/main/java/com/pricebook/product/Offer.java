package com.pricebook.product;

import java.time.Instant;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

/** 판매처별 가격 */
@Entity
public class Offer {

	/** 가격 번호 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	/** 판매하는 상품 */
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	private Product product;

	/** 판매처 이름 */
	private String seller;

	/** 원 단위 가격 */
	private int price;

	/** 판매처 상품 페이지 주소, 없으면 null */
	private String productUrl;

	/** 가격을 마지막으로 확인한 시각 */
	private Instant updatedAt;

	/** JPA가 객체를 만들 때 사용 */
	protected Offer() {
	}

	/** 판매처 이름 조회 */
	public String getSeller() {
		return seller;
	}

	/** 가격 조회 */
	public int getPrice() {
		return price;
	}

	/** 판매처 상품 페이지 주소 조회 */
	public String getProductUrl() {
		return productUrl;
	}

	/** 가격 확인 시각 조회 */
	public Instant getUpdatedAt() {
		return updatedAt;
	}

}
