package com.juanlucas.helpdesk.controller.common;

import com.juanlucas.helpdesk.exception.*;
import com.juanlucas.helpdesk.controller.DTO.ErroCampo;
import com.juanlucas.helpdesk.controller.DTO.ErroResposta;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice // ele vai capturar exceptione  dar uma resposta REST de ERRO
public class GlobalExceptionHandler {

    @ExceptionHandler(UsuarioNaoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErroResposta handleUsuarioNaoEncontradoException(UsuarioNaoEncontradoException e) {
        return ErroResposta.naoEntrado("Usuario não encontrado!", List.of(new ErroCampo("Usuario", e.getMessage())));
    }

    @ExceptionHandler(ChamadoNaoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErroResposta handleChamadoNaoEncontradoException(ChamadoNaoEncontradoException e) {
        return ErroResposta.naoEntrado("Chamado não encontrado!", List.of(new ErroCampo("Chamado", e.getMessage())));
    }


    @ExceptionHandler(ChamadocomTecnicojaResponsavelException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErroResposta handlerChamadocomTecnicojaResponsavelException(ChamadocomTecnicojaResponsavelException e ){
        return ErroResposta.conflito("Este chamado já possui técnico atribuíto!", List.of(new ErroCampo("Chamado", e.getMessage())));
    }
    @ExceptionHandler(ChamadoFechadoouCanceladoException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErroResposta handleChamadoFechadoouCanceladoException(ChamadoFechadoouCanceladoException e ) {
        return ErroResposta.conflito("Este chamado está cancelado/fechado!", List.of(new ErroCampo("Chamado", e.getMessage())));
    }

    @ExceptionHandler(TransicaoInvalidaException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErroResposta handleTransicaoinvalidaException (TransicaoInvalidaException e ) {
        return ErroResposta.conflito("Erro na alteração de Status do Chamado", List.of(new ErroCampo("Chamado", e.getMessage())));
    }

    @ExceptionHandler(EmailJaCadastradoException.class) // quando essa exception for lançada, vai vir direto para esse Handler
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErroResposta handleEmailJaCadastradoException(EmailJaCadastradoException e) {
        return ErroResposta.conflito("Conflito de dados", List.of(new ErroCampo("Email", e.getMessage()))); // o jakarta vai transformar isso em JSON
        // eu NÃO retorno um ResponseENtity aqui porque ele é mais usado para resultados bons, tipo 200,201 e afins
    }

    @ExceptionHandler(MethodArgumentNotValidException.class) // lançado quando o cliente manda dados que não passam no @Valid do Controller, que faz os DTO'S
    @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
    public ErroResposta handleMethodArgumentNotValidException (MethodArgumentNotValidException e) {
        List<FieldError> fieldErrors = e.getFieldErrors();
        List<ErroCampo> errosCampo = fieldErrors.stream().map(fe -> (new ErroCampo(fe.getField(), fe.getDefaultMessage()))).toList();
        return new ErroResposta(HttpStatus.UNPROCESSABLE_ENTITY.value(), "Erro de validação", errosCampo);
    }


}
