package com.br.model;

public class ProfessorModel extends PessoaModel{

    private double horasTrabalhadas;

    public ProfessorModel(String nome, String cpf, int idade, double salario) {
        super(nome, cpf, idade, salario);
    }

    public double getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(double horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public void baterPonto(String horaEntrada, String horaSaida, String justificativa){

    }

    @Override
    public void calcularSalario(double valor) {
        double salarioFinal;
        salarioFinal = valor + getHorasTrabalhadas();
        setSalario(salarioFinal);
    }

}
