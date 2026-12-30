package com.pricebook.common;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/** 오류를 같은 모양의 응답으로 변환 */
@RestControllerAdvice
public class ApiExceptionHandler extends ResponseEntityExceptionHandler {

	/** 서버 오류 기록용 */
	private static final Logger log = LoggerFactory.getLogger(ApiExceptionHandler.class);

	/** 찾는 대상이 없는 오류 */
	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<ErrorResponse> handleNotFound(NotFoundException e) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse(e.getCode(), e.getMessage()));
	}

	/** 예상하지 못한 오류는 로그에만 자세히 남긴다 */
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleUnexpected(Exception e) {
		log.error("예상하지 못한 오류", e);
		return ResponseEntity.internalServerError().body(internalError());
	}

	/** 잘못된 요청처럼 스프링이 찾아낸 오류 */
	@Override
	protected ResponseEntity<Object> handleExceptionInternal(Exception e, Object body, HttpHeaders headers,
			HttpStatusCode status, WebRequest request) {
		if (status.is5xxServerError()) {
			log.error("요청 처리 오류", e);
		}
		return ResponseEntity.status(status).headers(headers).body(toResponse(status));
	}

	/** 상태 코드에 맞는 오류 응답 */
	private ErrorResponse toResponse(HttpStatusCode status) {
		if (status.is5xxServerError()) {
			return internalError();
		}
		if (status.isSameCodeAs(HttpStatus.NOT_FOUND)) {
			return new ErrorResponse("NOT_FOUND", "요청한 주소를 찾을 수 없습니다.");
		}
		return new ErrorResponse("INVALID_REQUEST", "요청 값이 올바르지 않습니다.");
	}

	/** 서버 오류 응답 */
	private ErrorResponse internalError() {
		return new ErrorResponse("INTERNAL_ERROR", "서버에 문제가 생겼습니다. 잠시 후 다시 시도해 주세요.");
	}

}
