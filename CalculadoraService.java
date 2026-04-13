import java.text.DecimalFormat;

public class CalculadoraService {

    private final DecimalFormat formatador;

    public CalculadoraService() {
        this.formatador = new DecimalFormat("#.########");
    }

    public double calcular(double valor1, double valor2, String operador) {
        return switch (operador) {
            case "+" -> valor1 + valor2;
            case "-" -> valor1 - valor2;
            case "×" -> valor1 * valor2;
            case "÷" -> valor2 != 0 ? valor1 / valor2 : Double.NaN;
            default -> valor2;
        };
    }

    public double raizQuadrada(double valor) {
        if (valor < 0) {
            return Double.NaN;
        }
        return Math.sqrt(valor);
    }

    public String formatarNumero(double numero) {
        if (Double.isNaN(numero) || Double.isInfinite(numero)) {
            return "Erro";
        }
        return formatador.format(numero);
    }
}
