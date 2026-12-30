package com.pricebook.category;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** 카테고리 규칙 처리 */
@Service
@Transactional(readOnly = true)
public class CategoryService {

	/** 카테고리 저장소 */
	private final CategoryRepository categoryRepository;

	/** 저장소를 주입받아 생성 */
	public CategoryService(CategoryRepository categoryRepository) {
		this.categoryRepository = categoryRepository;
	}

	/** 카테고리 목록 조회 */
	public List<CategoryResponse> findCategories() {
		return categoryRepository.findAllByOrderById().stream()
				.map(CategoryResponse::from)
				.toList();
	}

}
