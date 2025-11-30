package org.example.service;

import org.example.model.Funcionario;
import java.util.*;

public class FuncionarioService {
    private final Map<Integer, Funcionario> funcionarios = new HashMap<>();

    public void cadastrar(Funcionario funcionario) {
        funcionarios.put(funcionario.getId(), funcionario);
    }

    public Funcionario buscar(int id) {
        return funcionarios.get(id);
    }

    public List<Funcionario> listar() {
        return new ArrayList<>(funcionarios.values());
    }

    public void atualizar(Funcionario funcionario) {
        funcionarios.put(funcionario.getId(), funcionario);
    }

    public void remover(int id) {
        funcionarios.remove(id);
    }
}

