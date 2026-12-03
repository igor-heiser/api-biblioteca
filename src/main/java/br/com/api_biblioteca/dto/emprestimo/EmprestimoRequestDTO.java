package br.com.api_biblioteca.dto.emprestimo;

import java.math.BigDecimal;

public record EmprestimoRequestDTO(
        BigDecimal multas,
        String nomeFuncionario,
        int numeroCopia
) { }