package com.pricebook.product;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

/** 상품 DB 조회 */
public interface ProductRepository extends Repository<Product, Long> {

	/** 상품과 최저가를 최근 등록순으로 조회, categoryId가 null이면 전체 */
	@Query(value = """
			SELECT new com.pricebook.product.ProductSummary(p.id, p.name, p.imageUrl, MIN(o.price))
			FROM Product p
			LEFT JOIN Offer o ON o.product = p
			WHERE :categoryId IS NULL OR p.category.id = :categoryId
			GROUP BY p.id, p.name, p.imageUrl
			ORDER BY p.id DESC
			""", countQuery = """
			SELECT COUNT(p)
			FROM Product p
			WHERE :categoryId IS NULL OR p.category.id = :categoryId
			""")
	Page<ProductSummary> findSummaries(Long categoryId, Pageable pageable);

	/** 상품 한 개를 카테고리와 함께 조회 */
	@EntityGraph(attributePaths = "category")
	Optional<Product> findById(Long id);

}
