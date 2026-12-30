package com.pricebook.category;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** 카테고리 API */
@RestController
@RequestMapping("/api/categories")
public class CategoryController {

	/** 카테고리 서비스 */
	private final CategoryService categoryService;

	/** 서비스를 주입받아 생성 */
	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}

	/** 카테고리 목록 응답 */
	@GetMapping
	public List<CategoryResponse> getCategories() {
		return categoryService.findCategories();
	}

}
