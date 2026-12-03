package br.com.api_biblioteca.dto.aluno;

public record AlunoRequestDTO(
        String nome,
        String email,
        String fone,
        String celular
) { }