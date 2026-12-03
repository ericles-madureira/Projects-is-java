package interfaces;

import java.awt.Component;
import java.awt.Container;
import java.awt.Frame;
import java.awt.event.WindowEvent;
import java.lang.reflect.InvocationTargetException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public final class InterfacesTeste {

    private static int verificacoes;

    private InterfacesTeste() {
    }

    public static void main(String[] args) throws Exception {
        try {
            SwingUtilities.invokeAndWait(InterfacesTeste::testarTelas);
        } catch (InvocationTargetException erro) {
            throw new AssertionError("Falha na interface.", erro.getCause());
        }
        System.out.println("Interfaces: " + verificacoes + " verificações aprovadas.");
    }

    private static void testarTelas() {
        try {
            TelaPrincipal principal = new TelaPrincipal();
            exigir(principal.getDefaultCloseOperation() == JFrame.EXIT_ON_CLOSE,
                    "Somente a principal deve encerrar o programa.");
            principal.setLocation(-10000, -10000);
            principal.setVisible(true);
            JFrame[] telas = {new CilindroTela(), new ConeTela(), new CuboTela(),
                new EsferaTela(), new ParalelepipedoTela()};
            String[] figuras = {"Cilindro", "Cone", "Cubo", "Esfera", "Paralelepipedo"};
            String[][] campos = {{"Raio", "Altura"}, {"Raio", "Altura"}, {"Aresta"},
                {"Raio"}, {"Comprimento", "Largura", "Altura"}};
            String[][] valores = {{"2", "5"}, {"3", "4"}, {"2"}, {"3"}, {"2", "3", "6"}};
            String[][] rotulos = {{"Área lateral", "Área total", "Volume"},
                {"Geratriz", "Área lateral", "Área total", "Volume"},
                {"Área da face", "Área lateral", "Área total", "Volume"},
                {"Diâmetro", "Área total", "Volume"}, {"Área total", "Volume", "Diagonal"}};
            double[][] esperados = {{20 * Math.PI, 28 * Math.PI, 20 * Math.PI},
                {5, 15 * Math.PI, 24 * Math.PI, 12 * Math.PI}, {4, 16, 24, 8},
                {6, 36 * Math.PI, 36 * Math.PI}, {72, 36, 7}};

            for (int i = 0; i < telas.length; i++) {
                JFrame tela = telas[i];
                JButton abrir = buscar(principal.getContentPane(), "botao" + figuras[i], JButton.class);
                exigir(abrir.getIcon() != null, "O botão deve conter o ícone.");
                exigir(abrir.getActionListeners().length == 1, "O botão deve abrir a figura.");
                exigir(tela.getDefaultCloseOperation() == JFrame.DISPOSE_ON_CLOSE,
                        "Fechar a figura deve preservar a janela principal.");
                exigir(tela != principal, "Cada figura deve ser outro objeto.");
                tela.setLocation(-10000, -10000);
                tela.setVisible(true);
                exigir(principal.isVisible() && tela.isVisible(),
                        "A principal deve continuar visível com a figura aberta.");
                JTextField[] entradas = new JTextField[campos[i].length];
                for (int j = 0; j < entradas.length; j++) {
                    entradas[j] = buscar(tela.getContentPane(), "campo" + campos[i][j], JTextField.class);
                    entradas[j].setText(valores[i][j]);
                }
                JButton calcular = buscar(tela.getContentPane(), "botaoCalcular", JButton.class);
                JTextArea resultado = buscar(tela.getContentPane(), "areaResultado", JTextArea.class);
                exigir(!resultado.isEditable(), "O resultado não deve ser editável.");
                calcular.doClick(0);
                exigir(resultado.getText().startsWith("Figura: " + figuras[i].toUpperCase()),
                        "Deve mostrar o tipo da figura.");
                for (int j = 0; j < rotulos[i].length; j++) {
                    conferirResultado(resultado.getText(), rotulos[i][j], esperados[i][j]);
                }
                for (JTextField entrada : entradas) {
                    String anterior = entrada.getText();
                    for (String invalido : new String[]{"", "abc", "0", "-1", "NaN", "Infinity", "1e99", "1e-99", "1,2,3"}) {
                        entrada.setText(invalido);
                        calcular.doClick(0);
                        exigir(resultado.getText().startsWith("Erro:"), "Entrada inválida deve informar o erro.");
                    }
                    entrada.setText(anterior);
                    calcular.doClick(0);
                    exigir(resultado.getText().startsWith("Figura:"), "Deve calcular após a correção.");
                }
                entradas[0].setText("2,5");
                entradas[0].postActionEvent();
                exigir(resultado.getText().startsWith("Figura:"), "Enter e vírgula devem funcionar.");
                entradas[0].setText("3.4e38");
                calcular.doClick(0);
                exigir(resultado.getText().startsWith("Erro:"), "Resultado infinito deve informar o erro.");
                buscar(tela.getContentPane(), "botaoVoltar", JButton.class).doClick(0);
                exigir(!tela.isDisplayable(), "Voltar deve fechar somente a figura.");
                exigir(principal.isDisplayable(), "A principal deve permanecer aberta.");
                exigir(principal.isVisible(), "Voltar deve preservar a principal visível.");
            }
            JFrame novaTela = new CuboTela();
            novaTela.dispatchEvent(new WindowEvent(novaTela, WindowEvent.WINDOW_CLOSING));
            exigir(!novaTela.isDisplayable(), "O X da figura deve fechá-la.");
            exigir(principal.isDisplayable(), "O X da figura não deve fechar a principal.");
        } finally {
            for (Frame janela : Frame.getFrames()) {
                janela.dispose();
            }
        }
    }

    private static void conferirResultado(String texto, String rotulo, double esperado) {
        String prefixo = rotulo + ": ";
        for (String linha : texto.split("\n")) {
            if (linha.startsWith(prefixo)) {
                double obtido = Double.parseDouble(linha.substring(prefixo.length()).split(" ")[0].replace(',', '.'));
                exigir(Math.abs(esperado - obtido) < Math.max(0.000002, Math.abs(esperado) * 0.000002),
                        "Resultado incorreto: " + linha);
                return;
            }
        }
        throw new AssertionError("Resultado ausente: " + rotulo);
    }

    private static <T extends Component> T buscar(Container raiz, String nome, Class<T> tipo) {
        T encontrado = procurar(raiz, nome, tipo);
        if (encontrado == null) {
            throw new AssertionError("Componente não encontrado: " + nome);
        }
        return encontrado;
    }

    private static <T extends Component> T procurar(Container raiz, String nome, Class<T> tipo) {
        for (Component componente : raiz.getComponents()) {
            if (nome.equals(componente.getName()) && tipo.isInstance(componente)) {
                return tipo.cast(componente);
            }
            if (componente instanceof Container) {
                T encontrado = procurar((Container) componente, nome, tipo);
                if (encontrado != null) {
                    return encontrado;
                }
            }
        }
        return null;
    }

    private static void exigir(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new AssertionError(mensagem);
        }
        verificacoes++;
    }
}
