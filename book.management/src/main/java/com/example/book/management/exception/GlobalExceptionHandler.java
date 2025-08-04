package com.example.book.management.exception;

import com.example.book.management.dto.ErrorDetails;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        // Lặp qua tất cả các lỗi trường (field errors) và thêm chúng vào Map
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField(); // Lấy tên trường bị lỗi
            String errorMessage = error.getDefaultMessage(); // Lấy thông báo lỗi đã định nghĩa trong DTO
            errors.put(fieldName, errorMessage);
        });
        // Trả về Map các lỗi với HttpStatus 400 (Bad Request)
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }


    // --- 2. Xử lý EntityNotFoundException (từ JPA/Hibernate) ---
    /**
     * Xử lý EntityNotFoundException, thường được ném ra bởi JPA/Hibernate khi
     * một entity không được tìm thấy trong cơ sở dữ liệu.
     * Trả về HTTP Status 404 Not Found với chi tiết lỗi được chuẩn hóa.
     *
     * @param ex Ngoại lệ EntityNotFoundException.
     * @param request WebRequest chứa thông tin chi tiết về yêu cầu.
     * @return ResponseEntity chứa ErrorDetails và HttpStatus.NOT_FOUND.
     */
    @ExceptionHandler(EntityNotFoundException.class) // <-- Handler mới của bạn
    public ResponseEntity<ErrorDetails> handleJpaEntityNotFoundException(
            EntityNotFoundException ex, WebRequest request) {

        // Bạn có thể tùy chỉnh thông báo lỗi ở đây hoặc dùng trực tiếp ex.getMessage()
        String errorMessage = "Resource not found - " + ex.getMessage();

        ErrorDetails errorDetails = new ErrorDetails(
                LocalDateTime.now(),              // Thời gian xảy ra lỗi
                errorMessage,                     // Thông báo lỗi
                request.getDescription(false),    // Mô tả chi tiết request (ví dụ: uri=/api/products/123)
                HttpStatus.NOT_FOUND.value()      // Mã trạng thái HTTP: 404
        );
        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
    }

    // --- 3. (Tùy chọn) Xử lý lỗi chung (Catch-all) ---
    // Bạn có thể giữ hoặc thêm handler này để bắt các lỗi khác chưa được xử lý
    // và trả về 500 Internal Server Error.
     @ExceptionHandler(Exception.class)
     public ResponseEntity<ErrorDetails> handleGlobalException(
             Exception ex, WebRequest request) {
         ErrorDetails errorDetails = new ErrorDetails(
                 LocalDateTime.now(),
                 "Đã xảy ra lỗi nội bộ máy chủ. Vui lòng thử lại sau.",
                 request.getDescription(false),
                 HttpStatus.INTERNAL_SERVER_ERROR.value()
         );
         log.info("Internal Server Error: {}", ex.getMessage());
         ex.printStackTrace();
         return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
     }
}
