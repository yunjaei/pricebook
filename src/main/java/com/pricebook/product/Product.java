package com.pricebook.product;

import com.pricebook.category.Category;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

/** 상품 */
@Entity
public class Product {

	/** 상품 번호 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	/** 상품이 속한 카테고리 */
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	private Category category;

	/** 상품 이름 */
	private String name;

	/** 사진 주소, 없으면 null */
	private String imageUrl;

	/** JPA가 객체를 만들 때 사용 */
	protected Product() {
	}

	/** 상품 번호 조회 */
	public Long getId() {
		return id;
	}

	/** 카테고리 조회 */
	public Category getCategory() {
		return category;
	}

	/** 상품 이름 조회 */
	public String getName() {
		return name;
	}

	/** 사진 주소 조회 */
	public String getImageUrl() {
		return imageUrl;
	}

}
