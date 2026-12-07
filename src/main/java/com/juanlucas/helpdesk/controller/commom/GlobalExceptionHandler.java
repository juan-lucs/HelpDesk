package com.juanlucas.helpdesk.controller.commom;

import com.juanlucas.helpdesk.Exception.EmailJaCadastradoException;
import com.juanlucas.helpdesk.controller.DTO.ErroCampo;
import com.juanlucas.helpdesk.controller.DTO.ErroResposta;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice // ele vai capturar exceptione  dar uma resposta REST de ERRO
public class GlobalExceptionHandler {

    @ExceptionHandler(EmailJaCadastradoException.class) // quando essa exception for lançada, vai vir direto para esse Handler
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErroResposta handleEmailJaCadastradoException(EmailJaCadastradoException e) {
        return ErroResposta.conflito("Conflito de dados", List.of(new ErroCampo("Email", e.getMessage()))); // o jakarta vai transformar isso em JSON
        // eu NÃO retorno um ResponseENtity aqui porque ele é mais usado para resultados bons, tipo 200,201 e afins
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
    public ErroResposta handleMethodArgumentNotValidException (MethodArgumentNotValidException e) {
        List<FieldError> fieldErrors = e.getFieldErrors();
        List<ErroCampo> errosCampo = fieldErrors.stream().map(fe -> (new ErroCampo(fe.getField(), fe.getDefaultMessage()))).toList();
        return new ErroResposta(HttpStatus.UNPROCESSABLE_ENTITY.value(), "Erro de validação", errosCampo);
    }


}
