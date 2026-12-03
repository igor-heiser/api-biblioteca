package br.com.api_biblioteca.mapper;

import br.com.api_biblioteca.dto.aluno.AlunoRequestDTO;
import br.com.api_biblioteca.dto.aluno.AlunoResponseDTO;
import br.com.api_biblioteca.entity.Aluno;

import java.util.List;

public class AlunoMapper {

    public Aluno toEntity(AlunoRequestDTO requestDTO) {
        return Aluno.builder()
                .nome(requestDTO.nome())
                .build();
    }

    public AlunoResponseDTO toResponse(Aluno aluno) {
        return new AlunoResponseDTO(
                aluno.getId(),
                aluno.getNome(),
                aluno.getEmail(),
                aluno.getFone(),
                aluno.getCelular()
        );
    }

    public List<AlunoResponseDTO> toResponseList(List<Aluno> listaAlunos){
        return listaAlunos.stream()
                .map(this::toResponse)
                .toList();
    }
}