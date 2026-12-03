package br.com.api_biblioteca.dto.tipoLivro;

import br.com.api_biblioteca.entity.Livro;

import java.time.LocalDate;
import java.util.Set;

public record TipoLivroResponseDTO(
        Long id,
        String nome,
        LocalDate dataRegistro,
        Set<Livro> livros
) { }