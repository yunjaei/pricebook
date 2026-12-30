package com.pricebook.product;

/** 목록에 보이는 상품 한 개 (판매처가 없으면 lowestPrice는 null) */
public record ProductSummary(Long id, String name, String imageUrl, Integer lowestPrice) {
}
