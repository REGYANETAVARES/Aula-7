package br.regyane.GestaoAlunos2026.model;

import java.io.Serializable;
import java.util.Objects;

public class Aluno implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String nome;
    private String sobrenome;
    private String endereco;
    private String cpf;
    private String numeroMatricula;
    private String curso;
    private String periodo;

    public Aluno() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getSobrenome() { return sobrenome; }
    public void setSobrenome(String sobrenome) { this.sobrenome = sobrenome; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getNumeroMatricula() { return numeroMatricula; }
    public void setNumeroMatricula(String numeroMatricula) { this.numeroMatricula = numeroMatricula; }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }

    public String getPeriodo() { return periodo; }
    public void setPeriodo(String periodo) { this.periodo = periodo; }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome, sobrenome, endereco, cpf, numeroMatricula, curso, periodo);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        Aluno other = (Aluno) obj;
        return Objects.equals(id, other.id)
            && Objects.equals(nome, other.nome)
            && Objects.equals(sobrenome, other.sobrenome)
            && Objects.equals(endereco, other.endereco)
            && Objects.equals(cpf, other.cpf)
            && Objects.equals(numeroMatricula, other.numeroMatricula)
            && Objects.equals(curso, other.curso)
            && Objects.equals(periodo, other.periodo);
    }
}