// Victor Nieves Britto Medeiros - RM554557
package br.fiap.qa;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ApdexTest {

    private Apdex apdex;

    @BeforeEach
    void setUp() {
        apdex = new Apdex();
    }

    @Test
    void testExcelente() {
        double score = apdex.calcularApdex(100, 0, 0);
        assertTrue(score >= 0.94 && score <= 1.0, "Deve ser Excelente");
    }

    @Test
    void testBom() {
        double score = apdex.calcularApdex(85, 5, 10); // 0.875
        assertTrue(score >= 0.85 && score <= 0.93, "Deve ser Bom");
    }

    @Test
    void testRazoavel() {
        double score = apdex.calcularApdex(70, 5, 25); // 0.725
        assertTrue(score >= 0.70 && score <= 0.84, "Deve ser Razoável");
    }

    @Test
    void testRuim() {
        double score = apdex.calcularApdex(50, 5, 45); // 0.525
        assertTrue(score >= 0.50 && score <= 0.69, "Deve ser Ruim");
    }

    @Test
    void testInaceitavel() {
        double score = apdex.calcularApdex(30, 5, 65); // 0.325
        assertTrue(score >= 0.0 && score <= 0.49, "Deve ser Inaceitável");
    }

    @Test
    void testContagensNegativas() {
        assertThrows(IllegalArgumentException.class, () -> apdex.calcularApdex(-1, 0, 0));
    }

    @Test
    void testTotalZero() {
        assertThrows(IllegalArgumentException.class, () -> apdex.calcularApdex(0, 0, 0));
    }
}
