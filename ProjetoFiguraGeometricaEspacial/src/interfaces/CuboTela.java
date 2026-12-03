package interfaces;

import java.awt.event.ActionEvent;
import javax.swing.JFrame;
import model.Cubo;

public class CuboTela extends JFrame {

    private static final long serialVersionUID = 1L;

    public CuboTela() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        icone = new javax.swing.JLabel();
        titulo = new javax.swing.JLabel();
        rotuloAresta = new javax.swing.JLabel();
        campoAresta = new javax.swing.JTextField();
        rotuloResultado = new javax.swing.JLabel();
        rolagem = new javax.swing.JScrollPane();
        areaResultado = new javax.swing.JTextArea();
        botaoCalcular = new javax.swing.JButton();
        botaoVoltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cubo");
        setName("telaCubo"); // NOI18N
        setPreferredSize(new java.awt.Dimension(500, 450));

        icone.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagemCabecalho/cubo.png"))); // NOI18N

        titulo.setText("Cubo");

        rotuloAresta.setText("Aresta:");

        campoAresta.setName("campoAresta"); // NOI18N
        campoAresta.setColumns(15);
        campoAresta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botaoCalcularActionPerformed(evt);
            }
        });

        rotuloResultado.setText("Resultado:");

        areaResultado.setName("areaResultado"); // NOI18N
        areaResultado.setEditable(false);
        areaResultado.setColumns(20);
        areaResultado.setRows(6);
        areaResultado.setLineWrap(true);
        areaResultado.setWrapStyleWord(true);
        rolagem.setViewportView(areaResultado);

        botaoCalcular.setName("botaoCalcular"); // NOI18N
        botaoCalcular.setText("Calcular");
        botaoCalcular.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botaoCalcularActionPerformed(evt);
            }
        });

        botaoVoltar.setName("botaoVoltar"); // NOI18N
        botaoVoltar.setText("Voltar");
        botaoVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botaoVoltarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(icone, 50, 50, 50)
                        .addGap(12, 12, 12)
                        .addComponent(titulo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(rolagem, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(rotuloAresta, 95, 95, 95)
                                .addGap(6, 6, 6)
                                .addComponent(campoAresta, 100, 220, 220))
                            .addComponent(rotuloResultado)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(botaoCalcular, 90, 90, 90)
                                .addGap(12, 12, 12)
                                .addComponent(botaoVoltar, 90, 90, 90)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(18, 18, 18))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(icone, 44, 44, 44)
                    .addComponent(titulo, 44, 44, 44))
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(rotuloAresta, 28, 28, 28)
                    .addComponent(campoAresta, 28, 28, 28))
                .addGap(12, 12, 12)
                .addComponent(rotuloResultado, 20, 20, 20)
                .addGap(6, 6, 6)
                .addComponent(rolagem, 100, 250, Short.MAX_VALUE)
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(botaoCalcular, 28, 28, 28)
                    .addComponent(botaoVoltar, 28, 28, 28))
                .addGap(18, 18, 18))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botaoCalcularActionPerformed(ActionEvent evento) {//GEN-FIRST:event_botaoCalcularActionPerformed
        try {
            String textoAresta = campoAresta.getText().trim().replace(',', '.');
            if (textoAresta.isEmpty()) {

                throw new Exception("Informe o valor de aresta.");
            }
            float aresta = Float.parseFloat(textoAresta);
            if (aresta <= 0) {

                throw new Exception("Digite um valor maior que 0 e finito para aresta.");
            }
            Cubo figura = new Cubo(aresta);
            String resultado = "Figura: " + figura.obterTipoFigura()
                    + "\nÁrea da face: " + (figura.calcularAreaFace())
                    + "\nÁrea lateral: " + (figura.calcularAreaLateral())
                    + "\nÁrea total: " + (figura.calcularAreaTotal())
                    + "\nVolume: " + (figura.calcularVolume());
            areaResultado.setText(resultado);
        } catch (NumberFormatException erro) {
            areaResultado.setText("Erro: digite apenas números válidos. Use vírgula ou ponto para decimais.");
        } catch (Exception erro) {
            areaResultado.setText("Erro: " + erro.getMessage());
        }
    }//GEN-LAST:event_botaoCalcularActionPerformed

    private void botaoVoltarActionPerformed(ActionEvent evento) {//GEN-FIRST:event_botaoVoltarActionPerformed
        dispose();
    }//GEN-LAST:event_botaoVoltarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea areaResultado;
    private javax.swing.JButton botaoCalcular;
    private javax.swing.JButton botaoVoltar;
    private javax.swing.JTextField campoAresta;
    private javax.swing.JLabel icone;
    private javax.swing.JScrollPane rolagem;
    private javax.swing.JLabel rotuloAresta;
    private javax.swing.JLabel rotuloResultado;
    private javax.swing.JLabel titulo;
    // End of variables declaration//GEN-END:variables
}
