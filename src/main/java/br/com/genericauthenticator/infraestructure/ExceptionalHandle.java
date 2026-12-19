package br.com.genericauthenticator.infraestructure;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.persistence.EntityNotFoundException;

@RestControllerAdvice
public class ExceptionalHandle {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Void> treatEntityNotFound() {
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ValidationErrorDTO>> treatValidationError(MethodArgumentNotValidException ex) {
        List<ValidationErrorDTO> errors = ex.getFieldErrors()
                .stream()
                .map(ValidationErrorDTO::new)
                .toList();

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(BusinessRuleException.class)
    public ResponseEntity<String> treatBusinessRule(BusinessRuleException ex){
        return ResponseEntity.badRequest().body(ex.getMessage());
    } 

    private record ValidationErrorDTO(String field, String message) {
        public ValidationErrorDTO(FieldError error) {
            this(error.getField(), error.getDefaultMessage());
        }
    }

    private record ErrorMessageDTO(String message) {}
}
