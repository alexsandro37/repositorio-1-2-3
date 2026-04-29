package br.ulbra.dao;

import br.ulbra.model.Produto;
import java.util.List;

public interface ProdutoDAO {
    void cadastrar(Produto produto);
    List<Produto> listar();
    Produto buscarPorId(Long id);
    void atualizar(Produto produto);
    void deletar(Long id);
}
