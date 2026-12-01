package com.example.closed_club.exception.globalHandler;
import com.example.closed_club.exception.NotFoundCodeException;
import com.example.closed_club.exception.NotFoundUserException;
import com.example.closed_club.exception.UserHasCodesException;
import com.example.closed_club.exception.UserUsedCodeException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleOther(Exception e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, "Внутренняя ошибка сервера");
    }

    @ExceptionHandler(NotFoundUserException.class)
    public ProblemDetail handleNotFoundUser(NotFoundUserException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(UserHasCodesException.class)
    public ProblemDetail handleUserHasCodes(UserHasCodesException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(UserUsedCodeException.class)
    public ProblemDetail handleUserUsedCode(UserUsedCodeException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(NotFoundCodeException.class)
    public ProblemDetail handleNotFoundCode(NotFoundCodeException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }
}
