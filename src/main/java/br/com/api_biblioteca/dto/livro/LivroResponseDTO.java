package br.com.api_biblioteca.dto.livro;

import br.com.api_biblioteca.entity.Emprestimo;
import br.com.api_biblioteca.entity.TipoLivro;

import java.math.BigDecimal;
import java.util.Set;

public record LivroResponseDTO(
        Long id,
        String titulo,
        int copias,
        String isbn,
        BigDecimal valorPago,
        TipoLivro tipoLivro,
        Set<Emprestimo> emprestimos
) { }