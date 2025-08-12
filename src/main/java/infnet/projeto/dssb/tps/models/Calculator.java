package infnet.projeto.dssb.tps.models;

public class Calculator {
    public static Double adicao(Double primeiraParcela, Double segundaParcela) {
        return primeiraParcela + segundaParcela;
    }

    public static Double subtracao(Double minuendo, Double subtraendo) {
        return minuendo - subtraendo;
    }

    public static Double multiplicacao(Double multiplicando, Double multiplicador) {
        return multiplicando * multiplicador;
    }

    public static Double divisao(Double dividendo, Double divisor) {
        return dividendo / divisor;
    }

    public static Double exponenciacao(Double base, Double expoente) {
        return Math.pow(base, expoente);
    }
}
