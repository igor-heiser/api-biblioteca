package br.com.api_biblioteca.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "tipo_livro")
public class TipoLivro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 30)
    private String nome;

    @Column(name = "data_registro")
    private LocalDate dataRegistro;

    @OneToMany(mappedBy = "tipoLivro")
    private Set<Livro> livros;
}