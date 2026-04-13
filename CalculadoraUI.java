import javax.swing.*;
import java.awt.*;

public class CalculadoraUI extends JFrame implements java.awt.event.ActionListener {

    private static final Color COR_FUNDO = new Color(30, 30, 30);
    private static final Color COR_VISOR = new Color(50, 50, 50);
    private static final Color COR_BORDA = new Color(80, 80, 80);
    private static final Color COR_NUMEROS = new Color(60, 60, 60);
    private static final Color COR_OPERADORES = new Color(255, 149, 0);
    private static final Color COR_FUNCOES = new Color(165, 165, 165);
    private static final Color COR_TEXTO_CLARO = Color.WHITE;
    private static final Color COR_TEXTO_OPERADORES = Color.BLACK;

    private static final String FONTE_PADRAO = "Segoe UI";
    private static final int TAMANHO_FONTE_VISOR = 36;
    private static final int TAMANHO_FONTE_BOTOES = 24;
    private static final int LARGURA_JANELA = 380;
    private static final int ALTURA_JANELA = 560;
    private static final int ESPACAMENTO_PADRAO = 10;

    private JTextField visor;
    private double valorAtual;
    private String operador;
    private boolean novoNumero;
    private final CalculadoraService service;

    public CalculadoraUI(CalculadoraService service) {
        this.service = service;

        setTitle("Calculadora Científica");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painelPrincipal = new JPanel(new BorderLayout(ESPACAMENTO_PADRAO, ESPACAMENTO_PADRAO));
        painelPrincipal.setBackground(COR_FUNDO);
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        visor = new JTextField("0");
        visor.setEditable(false);
        visor.setFont(new Font(FONTE_PADRAO, Font.PLAIN, TAMANHO_FONTE_VISOR));
        visor.setHorizontalAlignment(SwingConstants.RIGHT);
        visor.setBackground(COR_VISOR);
        visor.setForeground(COR_TEXTO_CLARO);
        visor.setCaretColor(COR_TEXTO_CLARO);
        visor.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_BORDA, 2),
                BorderFactory.createEmptyBorder(15, 20, 15, 20)));

        painelPrincipal.add(visor, BorderLayout.NORTH);

        JPanel painelBotoes = new JPanel(new GridLayout(5, 4, ESPACAMENTO_PADRAO, ESPACAMENTO_PADRAO));
        painelBotoes.setBackground(COR_FUNDO);

        String[] botoes = {
                "C", "±", "√", "÷",
                "7", "8", "9", "×",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "0", ".", "="
        };

        for (String textoBotao : botoes) {
            JButton botao = criarBotao(textoBotao);
            painelBotoes.add(botao);
        }

        JPanel filler = new JPanel();
        filler.setBackground(COR_FUNDO);
        filler.setBorder(BorderFactory.createEmptyBorder());
        painelBotoes.add(filler);

        painelPrincipal.add(painelBotoes, BorderLayout.CENTER);

        setContentPane(painelPrincipal);
        setSize(LARGURA_JANELA, ALTURA_JANELA);
    }

    private JButton criarBotao(String texto) {
        JButton botao = new JButton(texto);
        botao.setOpaque(true);
        botao.setContentAreaFilled(true);
        botao.setBorderPainted(false);
        botao.setFont(new Font(FONTE_PADRAO, Font.BOLD, TAMANHO_FONTE_BOTOES));
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        botao.addActionListener(this);

        Color corFundo;
        Color corTexto;

        if (texto.matches("[+\\-×÷=√]")) {
            corFundo = COR_OPERADORES;
            corTexto = COR_TEXTO_OPERADORES;
        } else if (texto.equals("C") || texto.equals("±")) {
            corFundo = COR_FUNCOES;
            corTexto = COR_TEXTO_OPERADORES;
        } else {
            corFundo = COR_NUMEROS;
            corTexto = COR_TEXTO_CLARO;
        }

        botao.setBackground(corFundo);
        botao.setForeground(corTexto);

        final Color corOriginal = corFundo;
        botao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                botao.setBackground(corOriginal.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                botao.setBackground(corOriginal);
            }
        });

        return botao;
    }

    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {
        String comando = e.getActionCommand();

        switch (comando) {
            case "C" -> {
                visor.setText("0");
                valorAtual = 0;
                operador = null;
                novoNumero = false;
            }
            case "±" -> {
                if (!visor.getText().equals("0")) {
                    String textoVisor = visor.getText();
                    visor.setText(textoVisor.startsWith("-") ? textoVisor.substring(1) : "-" + textoVisor);
                }
            }
            case "√" -> {
                double valor = Double.parseDouble(visor.getText());
                visor.setText(service.formatarNumero(service.raizQuadrada(valor)));
                novoNumero = true;
            }
            case "+", "-", "×", "÷" -> {
                valorAtual = Double.parseDouble(visor.getText());
                operador = comando;
                novoNumero = true;
            }
            case "=" -> {
                if (operador != null) {
                    double segundoValor = Double.parseDouble(visor.getText());
                    visor.setText(service.formatarNumero(service.calcular(valorAtual, segundoValor, operador)));
                    operador = null;
                    novoNumero = true;
                }
            }
            case "." -> {
                if (novoNumero) {
                    visor.setText("0.");
                    novoNumero = false;
                } else if (!visor.getText().contains(".")) {
                    visor.setText(visor.getText() + ".");
                }
            }
            default -> {
                if (novoNumero) {
                    visor.setText(comando);
                    novoNumero = false;
                } else {
                    String textoAtual = visor.getText();
                    visor.setText(textoAtual.equals("0") ? comando : textoAtual + comando);
                }
            }
        }
    }
}
