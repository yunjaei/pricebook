package com.pricebook.product;

import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ProductDetailApiTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private JdbcClient jdbc;

	private long productId;

	@BeforeEach
	void 테스트용_상품을_만든다() {
		productId = jdbc.sql("INSERT INTO product (category_id, name) VALUES (1, '이어폰') RETURNING id")
				.query(Long.class).single();
	}

	@Test
	void 판매처별_가격을_싼_순서로_같으면_이름순으로_보낸다() throws Exception {
		addOffer("다마켓", 95000, null);
		addOffer("나마켓", 89000, null);
		addOffer("가마켓", 89000, "https://example.com/1");

		mockMvc.perform(get("/api/products/{id}", productId))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(productId))
				.andExpect(jsonPath("$.name").value("이어폰"))
				.andExpect(jsonPath("$.category.name").value("전자기기"))
				.andExpect(jsonPath("$.offers[*].seller", contains("가마켓", "나마켓", "다마켓")))
				.andExpect(jsonPath("$.offers[*].price", contains(89000, 89000, 95000)))
				.andExpect(jsonPath("$.offers[0].productUrl").value("https://example.com/1"))
				.andExpect(jsonPath("$.offers[0].updatedAt").value("2026-12-26T03:00:00Z"))
				.andExpect(jsonPath("$.offers[1].productUrl").isEmpty());
	}

	@Test
	void 판매처가_없으면_빈_배열을_보낸다() throws Exception {
		mockMvc.perform(get("/api/products/{id}", productId))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.offers", hasSize(0)));
	}

	@Test
	void 없는_상품은_404를_보낸다() throws Exception {
		mockMvc.perform(get("/api/products/999999999"))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.code").value("PRODUCT_NOT_FOUND"))
				.andExpect(jsonPath("$.message").value("상품을 찾을 수 없습니다."));
	}

	@Test
	void 숫자가_아닌_번호는_400을_보낸다() throws Exception {
		mockMvc.perform(get("/api/products/abc"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.code").value("INVALID_REQUEST"));
	}

	private void addOffer(String seller, int price, String url) {
		jdbc.sql("INSERT INTO offer (product_id, seller, price, product_url, updated_at) VALUES (?, ?, ?, ?, '2026-12-26T03:00:00Z')")
				.param(productId).param(seller).param(price).param(url).update();
	}

}
