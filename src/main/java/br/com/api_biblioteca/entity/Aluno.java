package br.com.api_biblioteca.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "aluno")
public class Aluno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 60)
    private String nome;

    @Column(length = 30)
    private String email;

    @Column(length = 20)
    private String fone;

    @Column(length = 20)
    private String celular;

    @OneToMany(mappedBy = "aluno")
    private Set<Emprestimo> emprestimos;
}