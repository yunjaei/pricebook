package com.pricebook.product;

import java.util.List;

import com.pricebook.category.CategoryResponse;

/** 상품 상세 응답 (상품, 카테고리, 판매처별 가격) */
public record ProductDetailResponse(Long id, String name, String imageUrl, CategoryResponse category,
		List<OfferResponse> offers) {

	/** 상품과 가격 목록을 응답으로 변환 */
	public static ProductDetailResponse of(Product product, List<Offer> offers) {
		return new ProductDetailResponse(product.getId(), product.getName(), product.getImageUrl(),
				CategoryResponse.from(product.getCategory()), offers.stream().map(OfferResponse::from).toList());
	}

}
