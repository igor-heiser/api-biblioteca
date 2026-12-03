package br.com.api_biblioteca.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "emprestimo")
public class Emprestimo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    @Column(precision = 5, scale = 2)
    private BigDecimal multas;

    @Column(name = "nome_funcionario", length = 50, nullable = false)
    private String nomeFuncionario;

    @Column(name = "numero_copia", nullable = false)
    private Integer numeroCopia;

    @ManyToOne
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    @ManyToOne
    @JoinColumn(name = "livro_id")
    private Livro livro;
}