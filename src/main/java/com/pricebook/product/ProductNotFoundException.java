package com.pricebook.product;

import com.pricebook.common.NotFoundException;

/** 없는 상품을 찾을 때 던지는 오류 */
public class ProductNotFoundException extends NotFoundException {

	/** 상품용 코드와 문구로 생성 */
	public ProductNotFoundException() {
		super("PRODUCT_NOT_FOUND", "상품을 찾을 수 없습니다.");
	}

}
