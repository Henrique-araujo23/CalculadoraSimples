import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CalculadoraService service = new CalculadoraService();
            CalculadoraUI calculadora = new CalculadoraUI(service);
            calculadora.setVisible(true);
        });
    }
}
