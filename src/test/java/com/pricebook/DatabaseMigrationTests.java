package com.pricebook;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class DatabaseMigrationTests {

	@Autowired
	private JdbcClient jdbc;

	@Test
	void 카테고리_3개와_상품_100개가_있다() {
		assertThat(count("category")).isEqualTo(3);
		assertThat(count("product")).isEqualTo(100);
	}

	@Test
	void 판매처가_없는_상품도_있다() {
		int products = jdbc.sql("SELECT count(*) FROM product p WHERE NOT EXISTS (SELECT 1 FROM offer o WHERE o.product_id = p.id)")
				.query(Integer.class).single();

		assertThat(products).isPositive();
	}

	@Test
	void 한_상품에_같은_판매처를_두_번_넣을_수_없다() {
		assertThatThrownBy(() -> jdbc.sql("INSERT INTO offer (product_id, seller, price, updated_at) SELECT product_id, seller, price, now() FROM offer LIMIT 1").update())
				.isInstanceOf(DataIntegrityViolationException.class);
	}

	@Test
	void 가격은_0보다_커야_한다() {
		assertThatThrownBy(() -> jdbc.sql("UPDATE offer SET price = 0").update())
				.isInstanceOf(DataIntegrityViolationException.class);
	}

	private int count(String table) {
		return jdbc.sql("SELECT count(*) FROM " + table).query(Integer.class).single();
	}

}
