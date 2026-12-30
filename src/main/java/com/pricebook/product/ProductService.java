package com.pricebook.product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** 상품 규칙 처리 */
@Service
@Transactional(readOnly = true)
public class ProductService {

	/** 한 페이지에 보여줄 상품 수 */
	private static final int PAGE_SIZE = 20;

	/** DB가 조회할 수 있는 가장 큰 페이지 번호 */
	private static final int MAX_PAGE = Integer.MAX_VALUE / PAGE_SIZE;

	/** 상품 저장소 */
	private final ProductRepository productRepository;

	/** 가격 저장소 */
	private final OfferRepository offerRepository;

	/** 저장소를 주입받아 생성 */
	public ProductService(ProductRepository productRepository, OfferRepository offerRepository) {
		this.productRepository = productRepository;
		this.offerRepository = offerRepository;
	}

	/** 상품 목록 한 페이지 조회 */
	public ProductListResponse findProducts(Long categoryId, int page) {
		Page<ProductSummary> result = productRepository.findSummaries(categoryId,
				PageRequest.of(Math.min(page, MAX_PAGE), PAGE_SIZE));
		return new ProductListResponse(result.getContent(), page, PAGE_SIZE, result.getTotalElements(),
				result.getTotalPages());
	}

	/** 상품 상세와 판매처별 가격 조회 */
	public ProductDetailResponse findProduct(Long id) {
		Product product = productRepository.findById(id).orElseThrow(ProductNotFoundException::new);
		return ProductDetailResponse.of(product, offerRepository.findAllByProductIdOrderByPriceAscSellerAsc(id));
	}

}
