package com.juanlucas.helpdesk.controller.DTO;

import java.time.LocalDateTime;

public record ComentarioRetornoDTO(String nomeAutor, String conteudo, LocalDateTime data) {
}
