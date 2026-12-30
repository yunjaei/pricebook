package com.pricebook.category;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.json.JsonCompareMode;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class CategoryApiTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void 카테고리_목록을_번호순으로_보낸다() throws Exception {
		mockMvc.perform(get("/api/categories"))
				.andExpect(status().isOk())
				.andExpect(content().json("""
						[
						  { "id": 1, "name": "전자기기" },
						  { "id": 2, "name": "생활용품" },
						  { "id": 3, "name": "패션" }
						]
						""", JsonCompareMode.STRICT));
	}

}
