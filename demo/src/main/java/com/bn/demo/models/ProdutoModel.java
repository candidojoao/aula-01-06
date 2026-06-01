package com.bn.demo.models;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity // Define que a classe eh uma entidade
@Table(name = "TB_PRODUTO") //define que a classe é uma tabela no db e da o nome pra ela
public class ProdutoModel {

    @Id // Cria o id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Como o id vai ser gerado,
    //nesse caso seguido da strategy GenerationType.IDENTITY para gerar automaticamente
    private Long id;
    private String nome;
    @Column(name = "preco_do_produto") //cria uma coluna pra tabela e da o nome dela
    private BigDecimal preco;
    @Column(name = "quant_estoque") //cria uma coluna pra tabela e da o nome dela
    private Integer estoque;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getPreco() { return preco; }

    public void setPreco(BigDecimal preco) { this.preco = preco; }

    public String getNome() { return nome; }

    public void setNome(String nome) { this.nome = nome; }

    public Integer getEstoque() { return estoque; }

    public void setEstoque(Integer estoque) { this.estoque = estoque; }
}
