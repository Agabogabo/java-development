package Listas.Exemplos;

public class Temperatura {

    public static final double ZERO_ABSOLUTO_C = -273.15;

    private static int totalCriados;

    static {
        totalCriados = 0;
        System.out.println("Classe Temperatura carregada.");
    }

    private final double celsius;

    private Temperatura(double celsius) {
        if (celsius < ZERO_ABSOLUTO_C) {
            throw new IllegalArgumentException("Abaixo do zero absoluto");
        }
        this.celsius = celsius;
        totalCriados++;
    }

    public static Temperatura deCelsius(double valor) {
        return new Temperatura(valor);
    }

    public static Temperatura deFahrenheit(double valor) {
        return new Temperatura((valor - 32) * 5.0 / 9.0);
    }

    public static int getTotalCriadas() {
        return totalCriados;
    }

    public double emCelsius() {
        return this.celsius;
    }

    public String emCelsius(int casasDecimais) {
        return String.format("%." + casasDecimais + "f °C", this.celsius);
    }
}
