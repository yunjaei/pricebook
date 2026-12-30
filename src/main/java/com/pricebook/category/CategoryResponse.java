package com.pricebook.category;

/** 카테고리 응답 (번호, 이름) */
public record CategoryResponse(Long id, String name) {

	/** 카테고리를 응답으로 변환 */
	public static CategoryResponse from(Category category) {
		return new CategoryResponse(category.getId(), category.getName());
	}

}
