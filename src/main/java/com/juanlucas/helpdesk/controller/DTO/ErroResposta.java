package com.juanlucas.helpdesk.controller.DTO;

import org.springframework.http.HttpStatus;

import java.util.List;

public record ErroResposta(int status, String mensagem, List<ErroCampo> erros) {

    public static ErroResposta respostaPadrao(String mensagem) {
        return new ErroResposta(HttpStatus.BAD_REQUEST.value(), mensagem, List.of());
    }

    public static ErroResposta conflito(String mensagem, List<ErroCampo> erros) {
        return new ErroResposta(HttpStatus.CONFLICT.value(), mensagem, erros);
    }

    public static ErroResposta validacao(String mensagem, List<ErroCampo> erros) {
        return new ErroResposta(422, mensagem, erros);
    }

    public static ErroResposta naoEntrado(String mensagem, List<ErroCampo> erros) {
        return new ErroResposta(HttpStatus.NOT_FOUND.value(), mensagem, erros);
    }
}
