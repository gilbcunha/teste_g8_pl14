package pt.ul.fc;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class BolaMoveTest {

    private static final double EPS = 1e-9;

    @Test
    void bolaDeslocaSeComAVelocidadeInicial() {
        Simulacao simulacao = new Simulacao(new Bola(6.3, 3.9, 1.8, -2.4));
        simulacao.passo(0.05);
        Bola bola = simulacao.getBola();
        assertEquals(6.3 + 1.8 * 0.05, bola.getX(), EPS);
        assertEquals(3.9 - 2.4 * 0.05, bola.getY(), EPS);
    }
}
