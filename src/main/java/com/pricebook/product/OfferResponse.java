package com.pricebook.product;

import java.time.Instant;

/** 판매처별 가격 응답 (판매처, 가격, 링크, 확인 시각) */
public record OfferResponse(String seller, int price, String productUrl, Instant updatedAt) {

	/** 가격을 응답으로 변환 */
	public static OfferResponse from(Offer offer) {
		return new OfferResponse(offer.getSeller(), offer.getPrice(), offer.getProductUrl(), offer.getUpdatedAt());
	}

}
