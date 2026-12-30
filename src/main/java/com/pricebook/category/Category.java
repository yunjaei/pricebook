package com.pricebook.category;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/** 상품 분류 */
@Entity
public class Category {

	/** 카테고리 번호 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	/** 카테고리 이름 */
	private String name;

	/** JPA가 객체를 만들 때 사용 */
	protected Category() {
	}

	/** 카테고리 번호 조회 */
	public Long getId() {
		return id;
	}

	/** 카테고리 이름 조회 */
	public String getName() {
		return name;
	}

}
