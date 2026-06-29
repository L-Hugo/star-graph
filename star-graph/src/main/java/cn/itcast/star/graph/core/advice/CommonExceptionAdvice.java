package cn.itcast.star.graph.core.advice;

import cn.itcast.star.graph.core.dto.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class CommonExceptionAdvice {

    /**
     * @param e 异常
     * @return
     */
    @ExceptionHandler({Exception.class})
    public ResponseEntity commonException(Exception e) {
        log.error("请求异常，", e);
        return ResponseEntity.status(HttpStatus.OK.value()).body(Result.error(e.getLocalizedMessage()));
    }

}
