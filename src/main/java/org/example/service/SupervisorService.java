package org.example.service;

import org.example.model.Supervisor;
import java.util.*;

public class SupervisorService {
    private final Map<Integer, Supervisor> supervisores = new HashMap<>();

    public void cadastrar(Supervisor supervisor) {
        supervisores.put(supervisor.getId(), supervisor);
    }

    public Supervisor buscar(int id) {
        return supervisores.get(id);
    }

    public List<Supervisor> listar() {
        return new ArrayList<>(supervisores.values());
    }

    public void atualizar(Supervisor supervisor) {
        supervisores.put(supervisor.getId(), supervisor);
    }

    public void remover(int id) {
        supervisores.remove(id);
    }
}
