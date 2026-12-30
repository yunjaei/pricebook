package com.pricebook.product;

import java.util.List;

/** 상품 목록 응답 (상품, 페이지 정보) */
public record ProductListResponse(List<ProductSummary> items, int page, int size, long totalItems, int totalPages) {
}
