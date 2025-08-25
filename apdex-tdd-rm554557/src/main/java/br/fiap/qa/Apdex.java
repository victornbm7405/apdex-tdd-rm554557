// Victor Nieves Britto Medeiros - RM554557
package br.fiap.qa;

/**
 * Classe responsável pelo cálculo do índice Apdex.
 * Fórmula: (Satisfatórias + 0.5 × Toleráveis) / Total
 */
public class Apdex {

    public double calcularApdex(int satisfeitas, int toleraveis, int frustradas) {
        if (satisfeitas < 0 || toleraveis < 0 || frustradas < 0) {
            throw new IllegalArgumentException("As contagens não podem ser negativas.");
        }

        int total = satisfeitas + toleraveis + frustradas;
        if (total == 0) {
            throw new IllegalArgumentException("O total de amostras não pode ser zero.");
        }

        return (satisfeitas + 0.5 * toleraveis) / total;
    }
}
