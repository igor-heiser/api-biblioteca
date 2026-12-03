package br.com.api_biblioteca.dto.aluno;

public record AlunoResponseDTO(
        Long id,
        String nome,
        String email,
        String fone,
        String celular
) { }