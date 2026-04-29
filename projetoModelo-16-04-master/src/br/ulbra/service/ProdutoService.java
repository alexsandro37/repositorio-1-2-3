package br.ulbra.service;

import br.ulbra.model.Produto;
import br.ulbra.dao.*;

import java.util.List;

public class ProdutoService {

    private ProdutoDAO dao;

    public ProdutoService(ProdutoDAO dao) {
        this.dao = dao;
    }

    public void cadastrar(Produto produto) {

        if (produto.getNome() == null || produto.getNome().isEmpty()) {
            throw new RuntimeException("Nome obrigatório!");
        }

        if (produto.getCodigoBarra() == null || produto.getCodigoBarra().isEmpty()) {
            throw new RuntimeException("Código de barras obrigatório");
        }

        if (produto.getQuantidade() == null || produto.getQuantidade() < 0) {
            throw new RuntimeException("Quantidade inválida");
        }

        if (produto.getPreco() == null || produto.getPreco() < 0) {
            throw new RuntimeException("Preço inválido");
        }

        if (produto.getCategoria() == null || produto.getCategoria().isEmpty()) {
            throw new RuntimeException("Categoria obrigatória");
        }

        if (produto.isAtivo() == null) {
            throw new RuntimeException("Status ativo obrigatório");
        }

        dao.cadastrar(produto);
    }

    public List<Produto> listar() {
        return dao.listar();
    }

    public void atualizar(Produto produto) {
        dao.atualizar(produto);
    }

    public void deletar(Long id) {
        dao.deletar(id);
    }

    public Produto buscar(Long id) {
        return dao.buscarPorId(id);
    }
}
