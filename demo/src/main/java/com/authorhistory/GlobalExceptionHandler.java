package com.authorhistory;

import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({IllegalArgumentException.class, MissingServletRequestParameterException.class})
    public ResponseEntity<Map<String,String>> handleBadRequest(Exception e){
        return ResponseEntity.status(HTTPStatus.BAD_REQUEST).body(Map.of("error",e.getMessage()));
    }
    
    @ExceptionHandler(ExternalApiException.class)
    public ResponseEntity<Map<String,String>> handleExternalApi(ExtenalApiException e){
        return ResponseEntity.status(HTTPStatus.BAD_GATEWAY).body(Map.of("error",e.getMessage()));
    }

     @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,String>> handleOther(Exception e){
        return ResponseEntity.status(HTTPStatus.INERNAL_SERVER_ERROR).body(Map.of("error",e.getMessage()));
    }
}
