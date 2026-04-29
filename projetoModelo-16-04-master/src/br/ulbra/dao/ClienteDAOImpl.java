package br.ulbra.dao;

import br.ulbra.model.Cliente;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAOImpl implements ClienteDAO {

    
    public void salvar(Cliente cli) {
        String sql = "INSERT INTO cliente (nomeCli, cpf, dataNasc) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cli.getNomeCli());
            stmt.setString(2, cli.getCpf());
            stmt.setDate(3, java.sql.Date.valueOf(cli.getDataNasc()));

            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public List<Cliente> listar() {
        String sql = "SELECT * FROM cliente";
        List<Cliente> lista = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Cliente cli = new Cliente(
                        rs.getLong("ID"),
                        rs.getString("nomeCli"),
                        rs.getString("cpf"),
                        rs.getDate("dataNasc").toLocalDate()
                );
                lista.add(cli);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return lista;
    }

   
    public Cliente buscarPorId(Long id) {
        String sql = "SELECT * FROM cliente WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Cliente(
                        rs.getLong("id"),
                        rs.getString("nomeCli"),
                        rs.getString("cpf"),
                        rs.getDate("dataNasc").toLocalDate()
                );
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return null;
    }


    public void atualizar(Cliente cli) {
        String sql = "UPDATE cliente SET nomeCli = ?, cpf = ?, dataNasc = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cli.getNomeCli());
            stmt.setString(2, cli.getCpf());
            stmt.setDate(3, java.sql.Date.valueOf(cli.getDataNasc()));
            stmt.setLong(4, cli.getId());

            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

  
    public void deletar(Long id) {
        String sql = "DELETE FROM cliente WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
