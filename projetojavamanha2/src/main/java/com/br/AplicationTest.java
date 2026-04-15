package com.br;

import com.br.model.PessoaModel;
import com.br.model.ProfessorModel;

public class AplicationTest {
    public static void main(String[] args) {
        PessoaModel pessoa = new PessoaModel("Maria Julia", "345.987.946-34", 25, 0.00);
        PessoaModel professor = new ProfessorModel("Jose Pedro", "987.987.712-23", 32, 0.00);

        pessoa.calcularSalario(2500.00);
        System.out.println("O Salário de: " + pessoa.getNome() + "é: R$" + pessoa.getSalario());

        ((ProfessorModel) professor).setHorasTrabalhadas(30);
        professor.calcularSalario(1200.00);
        System.out.println("O salário de: " + professor.getNome() + "É: R$" + professor.getSalario());

    }
}
