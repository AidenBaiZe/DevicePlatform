package org.example.exception.GlobalExceptionHandlerAdvice;

import jakarta.servlet.http.HttpServlet;
import org.example.pojo.ResponseMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandlerAdvice {

    Logger log = LoggerFactory.getLogger(GlobalExceptionHandlerAdvice.class);

    @ExceptionHandler({Exception.class})
    public ResponseMessage handlerException(Exception e, HttpServlet request, HttpServlet response) {
        log.error("异常",e);
        return new ResponseMessage(500,"error", null);
    }
}
