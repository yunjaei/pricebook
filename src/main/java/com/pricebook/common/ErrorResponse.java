package com.pricebook.common;

/** 모든 오류의 응답 모양 */
public record ErrorResponse(String code, String message) {
}
