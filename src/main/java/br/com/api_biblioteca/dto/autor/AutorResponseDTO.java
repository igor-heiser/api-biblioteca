package br.com.api_biblioteca.dto.autor;

import br.com.api_biblioteca.entity.Livro;

import java.util.Set;

public record AutorResponseDTO(
        Long id,
        String nome,
        Set<Livro> livros
) { }