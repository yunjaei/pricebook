package com.pricebook.category;

import java.util.List;

import org.springframework.data.repository.Repository;

/** 카테고리 DB 조회 */
public interface CategoryRepository extends Repository<Category, Long> {

	/** 전체 카테고리를 번호순으로 조회 */
	List<Category> findAllByOrderById();

}
