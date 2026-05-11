package padroesestruturais.composite;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MembroClubeTest {

    @Test
    void deveCalcularFolhaSalarialDeTodaAEstrutura() {
        // 1. Criar os funcionários isolados (Folhas)
        Funcionario atacante = new Funcionario("Pedro", 200000.0);
        Funcionario zagueiro = new Funcionario("Léo Pereira", 150000.0);
        Funcionario tecnico = new Funcionario("Tite", 100000.0);
        Funcionario fisioterapeuta = new Funcionario("Dr. Márcio", 30000.0);

        // 2. Criar os sub-departamentos (Composites)
        Departamento elencoPrincipal = new Departamento("Elenco Principal");
        elencoPrincipal.adicionarComponente(atacante);
        elencoPrincipal.adicionarComponente(zagueiro); // Total: 350.000

        Departamento comissaoTecnica = new Departamento("Comissão Técnica");
        comissaoTecnica.adicionarComponente(tecnico);
        comissaoTecnica.adicionarComponente(fisioterapeuta); // Total: 130.000

        // 3. Criar o departamento MÁSTER que engloba os outros departamentos
        Departamento clubeInteiro = new Departamento("Clube de Regatas");
        clubeInteiro.adicionarComponente(elencoPrincipal);
        clubeInteiro.adicionarComponente(comissaoTecnica);

        // 4. O cliente não precisa saber como somar, apenas pede o total ao "nó" principal!
        // 350.000 + 130.000 = 480.000
        assertEquals(480000.0, clubeInteiro.getSalario());
    }
}