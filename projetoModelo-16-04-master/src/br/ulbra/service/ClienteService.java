package br.ulbra.service;

import br.ulbra.model.Cliente;
import br.ulbra.dao.*;

import java.util.List;

public class ClienteService {

    private ClienteDAO dao;

    public ClienteService(ClienteDAO dao) {
        this.dao = dao;
    }

    public void cadastrar(Cliente cliente) {

        if (cliente.getNomeCli() == null || cliente.getNomeCli().isEmpty()) {
            throw new RuntimeException("Nome obrigatório");
        }

        if (cliente.getCpf() == null || cliente.getCpf().isEmpty()) {
            throw new RuntimeException("CPF obrigatório");
        }

        if (cliente.getDataNasc() == null) {
            throw new RuntimeException("Data de nascimento obrigatória");
        }

        dao.salvar(cliente);
    }

    public List<Cliente> listar() {
        return dao.listar();
    }

    public void atualizar(Cliente cliente) {
        dao.atualizar(cliente);
    }

    public void deletar(Long id) {
        dao.deletar(id);
    }

    public Cliente buscar(Long id) {
        return dao.buscarPorId(id);
    }
}