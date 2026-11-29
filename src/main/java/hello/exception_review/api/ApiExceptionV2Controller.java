package hello.exception_review.api;



import hello.exception_review.exception.UserException;
import hello.exception_review.exceptionhandler.ErrorResult;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@Slf4j
@RestController // 응답이 ErrorResult 객체를 API JSON형태로 격납
public class ApiExceptionV2Controller {

    /**
     * 이 컨트롤러에서 발생한 모든 IllegalArgumentException에 대해서 아래와 같은 처리를 해준다.
     * -> 컨트롤러에 따라 똑같은 IllegalArumentException이여도 API 오류 응답을 다르게 처리 가능
     * ※ExceptionHandlerResolver가 이 ErrorResult 객체를 처리하며, WAS로부터의 컨트롤러 재호출 x
     * -> 아래 코드의 문제점이 1개 있다. return new ErrorResult는 HttpMessageConverter에 의해서 JSON으로 매핑이 돼서 HttpServeltResponse 객체에 그대로 담겨지는
     * 정상적인 흐름의 코드이다. 그래서 API 응답 결과로 HTTP STATUS가 200처리가 되버린다. 그래서@ResponseSdtatus로 상태 코드를 변경해줘야 한다.
     */
    //@ResponseStatus(HttpStatus.BAD_REQUEST) // HttpStatus 200 -> 400으로 변환
    //@ExceptionHandler(IllegalArgumentException.class)
    public ErrorResult illegalExHandlerV1(IllegalArgumentException ex) {
        log.error("[exceptionHandler] ex",ex);
        return new ErrorResult("BAD",ex.getMessage());
    }

//    @ResponseStatus(HttpStatus.BAD_REQUEST)
//    @ExceptionHandler // 매개변수에 IllegalArgumentException이 있으면 IllegalArgumentException.class 생략 가능
//    public ErrorResult illegalExHandlerV2(IllegalArgumentException ex) {
//        log.error("[exceptionHandler] ex",ex);
//        return new ErrorResult("BAD",ex.getMessage());
//    }
//
//    @ResponseStatus
//    @ExceptionHandler(UserException.class)
//    public ResponseEntity<ErrorResult> userExHandler(UserException ex) {
//        log.error("[exceptionHandler] ex",ex);
//        ErrorResult errorResult = new ErrorResult("BAD", ex.getMessage());
//        return new ResponseEntity<>(errorResult,HttpStatus.BAD_REQUEST);
//    }
//
//    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
//    @ExceptionHandler
//    public ErrorResult exHandler(Exception ex) { // 위에서 정의돼지 않은 예외(IllegalExcpetion,UserException 이외)
//        log.error("[exceptionHandler] ex",ex);   // 가 발생되면 여기서 예외 처리!
//        return new ErrorResult("EX",ex.getMessage());
//    }

    @GetMapping("/api2/members/{id}")
    public MemberDto getMember(@PathVariable String id) {

        if(id.equals("ex")) {
            throw new RuntimeException("잘못된 사용자");
        }

        if(id.equals("bad")) {
            throw new IllegalArgumentException("잘못된 입력값");
        }

        if(id.equals("user-ex")) {
            throw new UserException("사용자 오류");
        }

        return new MemberDto(id,"hello" + id);

    }

    @Data
    @AllArgsConstructor
    static class MemberDto {
        private String memberId;
        private String name;
    }


}
