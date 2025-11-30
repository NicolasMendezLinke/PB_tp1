package org.example.model;

public class Supervisor extends Funcionario {
    private String departamento;

    public Supervisor(int id, String nome, double salario, String departamento) {
        super(id, nome, salario);
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    @Override
    public String toString() {
        return "Supervisor{id=" + getId() + ", nome='" + getNome() + "', salario=" + getSalario() +
                ", departamento='" + departamento + "'}";
    }
}

