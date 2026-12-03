package br.com.api_biblioteca.dto.livro;

import java.math.BigDecimal;

public record LivroRequestDTO(
        String titulo,
        int copias,
        String isbn,
        BigDecimal valorPago
) { }