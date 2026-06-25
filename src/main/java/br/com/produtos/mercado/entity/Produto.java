package br.com.produtos.mercado.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nomeProduto",length = 100)
    private String nomeProduto;

    @Column(name = "preco")
    private Long preco;
}
