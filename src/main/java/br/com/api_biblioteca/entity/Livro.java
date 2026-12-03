package br.com.api_biblioteca.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "livro")
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50)
    private String titulo;

    private LocalDate lancamento;
    private Integer copias;

    @Column(name = "ISBN", length = 10, nullable = false)
    private String isbn;

    @Column(name = "valor_pago", precision = 6, scale = 2)
    private BigDecimal valorPago;

    @ManyToOne
    @JoinColumn(name = "assunto_id")
    private TipoLivro tipoLivro;

    @OneToMany(mappedBy = "livro")
    private Set<Emprestimo> emprestimos;

    @ManyToMany
    @JoinTable(
            name = "livro_autor",
            joinColumns = @JoinColumn(name = "livro_id"),
            inverseJoinColumns = @JoinColumn(name = "autor_id")
    )
    private Set<Autor> autores;
}