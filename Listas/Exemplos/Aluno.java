package Listas.Exemplos;

import java.util.Objects;

public class Aluno {
    private final String matricula;
    private String nome;
    private String senha;

    public Aluno(String matricula, String nome, String senha) {
        this.matricula = Objects.requireNonNull(matricula, "Matrícula obrigatoria");
        this.nome = nome;
        this.senha = senha;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Aluno outro = (Aluno) obj;
        return Objects.equals(this.matricula, outro.matricula);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.matricula);
    }

    @Override
    public String toString() {
        return "Aluno{matricula='" + matricula + "', nome='" + nome + "'}";
    }
}
