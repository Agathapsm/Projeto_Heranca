package com.github.agpsm.projetoheranca.core;

public class Estudante extends Pessoa  {
    private int matricula;
    private String curso;

    public Estudante(String email, String nome, String telefone, String curso, int matricula) {
        super(email, nome, telefone);
        this.curso = curso;
        this.matricula = matricula;
    }

    public String toString() {
        return super.nome+","+super.email+","+super.telefone+","+this.matricula+","+this.curso;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }
}
