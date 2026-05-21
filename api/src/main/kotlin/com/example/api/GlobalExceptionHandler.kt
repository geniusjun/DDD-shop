package com.example.api

import com.example.common.exception.BusinessException
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

// ErrorCode에 담긴 HttpStatus를 그대로 반영
// bad example: 모든 예외를 400으로 퉁쳤다
@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException::class)
    fun handleBusiness(e: BusinessException): ResponseEntity<Map<String, String>> =
        ResponseEntity.status(e.errorCode.httpStatus).body(mapOf("error" to e.message!!))

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(e: MethodArgumentNotValidException): ResponseEntity<Map<String, String>> {
        val message = e.bindingResult.fieldErrors.firstOrNull()
            ?.let { "${it.field}: ${it.defaultMessage}" } ?: "입력값이 올바르지 않습니다"
        return ResponseEntity.badRequest().body(mapOf("error" to message))
    }
}
