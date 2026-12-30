package com.pricebook.product;

import java.util.List;

import org.springframework.data.repository.Repository;

/** 판매처별 가격 DB 조회 */
public interface OfferRepository extends Repository<Offer, Long> {

	/** 상품의 가격을 싼 순서로, 같으면 판매처 이름순으로 조회 */
	List<Offer> findAllByProductIdOrderByPriceAscSellerAsc(Long productId);

}
