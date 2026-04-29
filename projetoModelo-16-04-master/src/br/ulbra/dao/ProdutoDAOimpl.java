package br.ulbra.dao;

import br.ulbra.model.Produto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAOimpl implements ProdutoDAO {

    @Override
    public void cadastrar(Produto produto) {
        String sql = "INSERT INTO produto (nome,codigoBarra, quantidade, preco, categoria, ativo) VALUES (?,?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getCodigoBarra());
            stmt.setInt(3, produto.getQuantidade());
            stmt.setDouble(4, produto.getPreco());
            stmt.setString(5, produto.getCategoria());
            stmt.setBoolean(6, produto.isAtivo());

            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Produto> listar() {
        String sql = "SELECT * FROM produto";
        List<Produto> lista = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Produto p = new Produto(
                        rs.getInt("ID"),
                        rs.getString("nome"),
                        rs.getString("codigoBarra"),
                        rs.getInt("quantidade"),
                        rs.getDouble("preco"),
                        rs.getString("categoria"),
                        rs.getBoolean("ativo")
                        
                );
                lista.add(p);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return lista;
    }

    @Override
    public Produto buscarPorId(Long id) {
        String sql = "SELECT * FROM produto WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Produto(
                        rs.getInt("ID"),
                        rs.getString("nome"),
                        rs.getString("codigo_barra"),
                        rs.getInt("quantidade"),
                        rs.getDouble("preco"),
                        rs.getString("categoria"),
                        rs.getBoolean("ativo")
                        
                );
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    @Override
    public void atualizar(Produto produto) {
        String sql = "UPDATE produto SET codigo_barra = ?, quantidade = ?, preco = ?, categoria = ?, ativo = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             stmt.setString(1, produto.getNome());
            stmt.setString(1, produto.getCodigoBarra());
            stmt.setInt(2, produto.getQuantidade());
            stmt.setDouble(3, produto.getPreco());
            stmt.setString(4, produto.getCategoria());
            stmt.setBoolean(5, produto.isAtivo());
            stmt.setLong(6, produto.getId());

            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deletar(Long id) {
        String sql = "DELETE FROM produto WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    
}