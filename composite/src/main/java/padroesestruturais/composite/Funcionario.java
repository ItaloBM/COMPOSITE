package padroesestruturais.composite;

public class Funcionario implements MembroClube {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    @Override
    public double getSalario() {
        return this.salario;
    }
}