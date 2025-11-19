package com.gs.gs_project.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmailJaExisteException.class)
    public ResponseEntity<Object> handleEmailJaExiste(EmailJaExisteException ex) {

        Map<String, Object> body = new HashMap<>();
        body.put("erro", "Validação");
        body.put("mensagem", ex.getMessage());
        body.put("timestamp", Instant.now());
        body.put("status", 409);

        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }

    // OPCIONAL: fallback para qualquer outra RuntimeException
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Object> handleRuntime(RuntimeException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("erro", "Erro interno");
        body.put("mensagem", ex.getMessage());
        body.put("timestamp", Instant.now());
        body.put("status", 500);

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }
}
