package com.aluno.entity;

import java.util.Arrays;

public class Aluno {
    private String nome;
    private int idade;
    private String sexo;
    private double[] notas;

    public Aluno(String nome, int idade, String sexo, double[] notas) {
        this.nome = nome;
        this.idade = idade;
        this.sexo = sexo;
        this.notas = notas;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public double calculaMedia() {
        if (notas == null || notas.length == 0) {
            System.out.println("ERRO: o aluno não possui notas.");
            return 0;
        }

        double soma = 0;
        for (double nota : notas) {
            if (nota < 0 || nota > 10) {
                System.out.println("ERRO: nota inválida (" + nota + ")");
                continue; // ignora nota inválida
            }
            soma += nota;
        }

        return soma / notas.length;
    }

    public void imprimeDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Sexo: " + sexo);
        System.out.println("Média Final: " + calculaMedia());
    }
}
