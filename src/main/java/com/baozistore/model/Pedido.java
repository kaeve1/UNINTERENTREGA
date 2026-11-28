package com.baozistore.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;

/**
 * Pedido simples: um cliente compra um unico produto em determinada quantidade.
 * Segue o DER: clienteId e produtoId (Long) sao as chaves estrangeiras para cliente e produto.
 */
@Entity
@Table(name = "pedido")
@JsonPropertyOrder({"id", "clienteId", "produtoId", "quantidade", "cliente", "produto"})
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cliente_id", nullable = false)
    private Long clienteId;

    @Column(name = "produto_id", nullable = false)
    private Long produtoId;

    @Column(nullable = false)
    private Integer quantidade;

    // Relacionamentos do DER (cliente faz pedido, produto vendido em pedido).
    // Usam as mesmas colunas acima e criam as chaves estrangeiras no banco.
    // Aparecem so na resposta, para mostrar os dados do cliente e do produto.
    @ManyToOne
    @JoinColumn(name = "cliente_id", insertable = false, updatable = false)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "produto_id", insertable = false, updatable = false)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Produto produto;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }

    public Long getProdutoId() { return produtoId; }
    public void setProdutoId(Long produtoId) { this.produtoId = produtoId; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Produto getProduto() { return produto; }
    public void setProduto(Produto produto) { this.produto = produto; }
}
