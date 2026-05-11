package sempadrao.composite;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraSalarialTest {

    @Test
    void deveCalcularComListasSeparadas() {
        CalculadoraSalarial calc = new CalculadoraSalarial();
        calc.adicionarJogador(100000.0);
        calc.adicionarJogador(150000.0);
        calc.adicionarTreinador(50000.0);

        assertEquals(300000.0, calc.calcularFolhaTotal());
    }
}