package com.pricebook.product;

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
class ProductListApiTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private JdbcClient jdbc;

	private long categoryId;

	@BeforeEach
	void 테스트용_카테고리를_만든다() {
		categoryId = jdbc.sql("INSERT INTO category (name) VALUES ('테스트') RETURNING id").query(Long.class).single();
	}

	@Test
	void 카테고리의_상품과_최저가를_최근_등록순으로_보낸다() throws Exception {
		long earphone = addProduct("이어폰");
		addOffer(earphone, "A마켓", 92000);
		addOffer(earphone, "B스토어", 89000);
		long battery = addProduct("배터리");

		mockMvc.perform(get("/api/products").param("categoryId", String.valueOf(categoryId)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.items", hasSize(2)))
				.andExpect(jsonPath("$.items[0].id").value(battery))
				.andExpect(jsonPath("$.items[0].lowestPrice").isEmpty())
				.andExpect(jsonPath("$.items[1].id").value(earphone))
				.andExpect(jsonPath("$.items[1].name").value("이어폰"))
				.andExpect(jsonPath("$.items[1].lowestPrice").value(89000));
	}

	@Test
	void 한_페이지에_20개씩_나눠_보낸다() throws Exception {
		for (int i = 0; i < 21; i++) {
			addProduct("상품" + i);
		}

		mockMvc.perform(get("/api/products").param("categoryId", String.valueOf(categoryId)).param("page", "1"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.items", hasSize(1)))
				.andExpect(jsonPath("$.items[0].name").value("상품0"))
				.andExpect(jsonPath("$.page").value(1))
				.andExpect(jsonPath("$.size").value(20))
				.andExpect(jsonPath("$.totalItems").value(21))
				.andExpect(jsonPath("$.totalPages").value(2));
	}

	@Test
	void 카테고리가_없으면_전체_상품을_보낸다() throws Exception {
		mockMvc.perform(get("/api/products"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.items", hasSize(20)))
				.andExpect(jsonPath("$.totalItems").value(100));
	}

	@Test
	void 없는_카테고리와_범위를_넘은_페이지는_빈_목록을_보낸다() throws Exception {
		mockMvc.perform(get("/api/products").param("categoryId", "999999"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.items", hasSize(0)));
		mockMvc.perform(get("/api/products").param("page", String.valueOf(Integer.MAX_VALUE)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.items", hasSize(0)))
				.andExpect(jsonPath("$.totalItems").value(100));
	}

	@Test
	void 잘못된_요청_값은_400을_보낸다() throws Exception {
		mockMvc.perform(get("/api/products").param("page", "-1"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.code").value("INVALID_REQUEST"));
		mockMvc.perform(get("/api/products").param("categoryId", "abc"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.code").value("INVALID_REQUEST"));
	}

	@Test
	void 없는_주소는_404를_보낸다() throws Exception {
		mockMvc.perform(get("/api/nothing"))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.code").value("NOT_FOUND"));
	}

	private long addProduct(String name) {
		return jdbc.sql("INSERT INTO product (category_id, name) VALUES (?, ?) RETURNING id")
				.param(categoryId).param(name).query(Long.class).single();
	}

	private void addOffer(long productId, String seller, int price) {
		jdbc.sql("INSERT INTO offer (product_id, seller, price, updated_at) VALUES (?, ?, ?, now())")
				.param(productId).param(seller).param(price).update();
	}

}
