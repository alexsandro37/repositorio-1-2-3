package br.ulbra.model;

public class Produto {

    private int id;
    private String nome;
    private String codigoBarra;
    private Integer quantidade;
    private Double preco;
    private String categoria;
    private Boolean ativo;
    
    public Produto() {
    }

    public Produto(int id, String nome, String codigoBarra, Integer quantidade, Double preco, String categoria, Boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.codigoBarra = codigoBarra;
        this.quantidade = quantidade;
        this.preco = preco;
        this.categoria = categoria;
        this.ativo = ativo;
    }

   

    

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigoBarra() {
        return codigoBarra;
    }

    public void setCodigoBarra(String codigoBarra) {
        this.codigoBarra = codigoBarra;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }
}