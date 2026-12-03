package br.com.api_biblioteca.dto.tipoLivro;

import java.time.LocalDate;

public record TipoLivroRequestDTO(
        String nome,
        LocalDate dataRegistro
) { }