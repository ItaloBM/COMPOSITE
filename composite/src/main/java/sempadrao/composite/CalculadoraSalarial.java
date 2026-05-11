package sempadrao.composite;

import java.util.ArrayList;
import java.util.List;

public class CalculadoraSalarial {
    // O PROBLEMA: O sistema precisa conhecer exatamente quem é quem.
    // Listas separadas significam código engessado e muita repetição.
    private List<Double> salariosJogadores = new ArrayList<>();
    private List<Double> salariosTreinadores = new ArrayList<>();

    public void adicionarJogador(double salario) {
        salariosJogadores.add(salario);
    }

    public void adicionarTreinador(double salario) {
        salariosTreinadores.add(salario);
    }

    public double calcularFolhaTotal() {
        double total = 0;

        for (double salario : salariosJogadores) {
            total += salario;
        }

        for (double salario : salariosTreinadores) {
            total += salario;
        }

        return total;
    }
}