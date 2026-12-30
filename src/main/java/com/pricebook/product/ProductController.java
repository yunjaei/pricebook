package com.pricebook.product;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.constraints.Min;

/** 상품 API */
@RestController
@RequestMapping("/api/products")
public class ProductController {

	/** 상품 서비스 */
	private final ProductService productService;

	/** 서비스를 주입받아 생성 */
	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	/** 상품 목록 응답, categoryId가 없으면 전체 */
	@GetMapping
	public ProductListResponse getProducts(@RequestParam(required = false) Long categoryId,
			@RequestParam(defaultValue = "0") @Min(0) int page) {
		return productService.findProducts(categoryId, page);
	}

	/** 상품 상세 응답 */
	@GetMapping("/{id}")
	public ProductDetailResponse getProduct(@PathVariable Long id) {
		return productService.findProduct(id);
	}

}
