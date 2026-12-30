package com.pricebook.common;

/** 찾는 대상이 없을 때 던지는 오류 */
public abstract class NotFoundException extends RuntimeException {

	/** 응답에 넣을 오류 코드 */
	private final String code;

	/** 오류 코드와 안내 문구로 생성 */
	protected NotFoundException(String code, String message) {
		super(message);
		this.code = code;
	}

	/** 오류 코드 조회 */
	public String getCode() {
		return code;
	}

}
