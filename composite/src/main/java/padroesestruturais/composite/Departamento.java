package padroesestruturais.composite;

import java.util.ArrayList;
import java.util.List;

public class Departamento implements MembroClube {
    private String nomeDepartamento;
    // Aqui está a chave do padrão: uma lista da interface!
    private List<MembroClube> componentes = new ArrayList<>();

    public Departamento(String nomeDepartamento) {
        this.nomeDepartamento = nomeDepartamento;
    }

    public void adicionarComponente(MembroClube membro) {
        this.componentes.add(membro);
    }

    public void removerComponente(MembroClube membro) {
        this.componentes.remove(membro);
    }

    @Override
    public double getSalario() {
        double total = 0;
        // O departamento não sabe se está a somar um funcionário ou outro departamento!
        for (MembroClube membro : componentes) {
            total += membro.getSalario();
        }
        return total;
    }
}