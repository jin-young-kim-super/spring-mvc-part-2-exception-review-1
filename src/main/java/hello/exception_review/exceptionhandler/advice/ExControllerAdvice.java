package hello.exception_review.exceptionhandler.advice;

import hello.exception_review.exception.UserException;
import hello.exception_review.exceptionhandler.ErrorResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
//@ControllerAdvice
//@RestController
// ApiExceptionV1~~V3Controller 모두에 적용!
@RestControllerAdvice("hello.exception_review_api") // @RestController = @ControllerAdvice + @ResponseBody
public class ExControllerAdvice {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler // 매개변수에 IllegalArgumentException이 있으면 IllegalArgumentException.class 생략 가능
    public ErrorResult illegalExHandlerV2(IllegalArgumentException ex) {
        log.error("[exceptionHandler] ex",ex);
        return new ErrorResult("BAD",ex.getMessage());
    }

    @ResponseStatus
    @ExceptionHandler(UserException.class)
    public ResponseEntity<ErrorResult> userExHandler(UserException ex) {
        log.error("[exceptionHandler] ex",ex);
        ErrorResult errorResult = new ErrorResult("BAD", ex.getMessage());
        return new ResponseEntity<>(errorResult,HttpStatus.BAD_REQUEST);
    }

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler
    public ErrorResult exHandler(Exception ex) { // 위에서 정의돼지 않은 예외(IllegalExcpetion,UserException 이외)
        log.error("[exceptionHandler] ex",ex);   // 가 발생되면 여기서 예외 처리!
        return new ErrorResult("EX",ex.getMessage());
    }
}
