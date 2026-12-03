package br.com.api_biblioteca.dto.emprestimo;

import br.com.api_biblioteca.entity.Aluno;
import br.com.api_biblioteca.entity.Livro;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EmprestimoResponseDTO(
        Long id,
        LocalDate dataEmprestimo,
        LocalDate dataDevolucao,
        BigDecimal multas,
        String nomeFuncionario,
        int numeroCopia,
        Aluno aluno,
        Livro livro
) { }