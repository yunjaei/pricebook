package com.pricebook.product;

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

	/** 원 단위 가격 */
	private int price;

	/** JPA가 객체를 만들 때 사용 */
	protected Offer() {
	}

}
