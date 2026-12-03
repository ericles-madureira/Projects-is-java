package interfaces;

import java.awt.event.ActionEvent;
import javax.swing.JFrame;

public class TelaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    public TelaPrincipal() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        painelMenu = new javax.swing.JPanel();
        titulo = new javax.swing.JLabel();
        botaoCilindro = new javax.swing.JButton();
        botaoCone = new javax.swing.JButton();
        botaoCubo = new javax.swing.JButton();
        botaoEsfera = new javax.swing.JButton();
        botaoParalelepipedo = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Figuras geométricas espaciais");
        setName("telaPrincipal"); // NOI18N
        setPreferredSize(new java.awt.Dimension(600, 500));

        painelMenu.setName("painelMenu"); // NOI18N

        titulo.setText("Figuras geométricas espaciais");

        botaoCilindro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagem/cilindro.png"))); // NOI18N
        botaoCilindro.setText("Cilindro");
        botaoCilindro.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        botaoCilindro.setName("botaoCilindro"); // NOI18N
        botaoCilindro.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        botaoCilindro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botaoCilindroActionPerformed(evt);
            }
        });

        botaoCone.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagem/cone.png"))); // NOI18N
        botaoCone.setText("Cone");
        botaoCone.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        botaoCone.setName("botaoCone"); // NOI18N
        botaoCone.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        botaoCone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botaoConeActionPerformed(evt);
            }
        });

        botaoCubo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagem/cubo.png"))); // NOI18N
        botaoCubo.setText("Cubo");
        botaoCubo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        botaoCubo.setName("botaoCubo"); // NOI18N
        botaoCubo.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        botaoCubo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botaoCuboActionPerformed(evt);
            }
        });

        botaoEsfera.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagem/esfera.png"))); // NOI18N
        botaoEsfera.setText("Esfera");
        botaoEsfera.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        botaoEsfera.setName("botaoEsfera"); // NOI18N
        botaoEsfera.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        botaoEsfera.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botaoEsferaActionPerformed(evt);
            }
        });

        botaoParalelepipedo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagem/paralelepipedo.png"))); // NOI18N
        botaoParalelepipedo.setText("Paralelepípedo");
        botaoParalelepipedo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        botaoParalelepipedo.setName("botaoParalelepipedo"); // NOI18N
        botaoParalelepipedo.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        botaoParalelepipedo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botaoParalelepipedoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout painelMenuLayout = new javax.swing.GroupLayout(painelMenu);
        painelMenu.setLayout(painelMenuLayout);
        painelMenuLayout.setHorizontalGroup(
            painelMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(painelMenuLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(painelMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(titulo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(painelMenuLayout.createSequentialGroup()
                        .addComponent(botaoCilindro, 130, 180, Short.MAX_VALUE)
                        .addGap(12, 12, 12)
                        .addComponent(botaoCone, 130, 180, Short.MAX_VALUE)
                        .addGap(12, 12, 12)
                        .addComponent(botaoCubo, 130, 180, Short.MAX_VALUE))
                    .addGroup(painelMenuLayout.createSequentialGroup()
                        .addComponent(botaoEsfera, 130, 180, Short.MAX_VALUE)
                        .addGap(12, 12, 12)
                        .addComponent(botaoParalelepipedo, 130, 180, Short.MAX_VALUE)
                        .addGap(12, 192, Short.MAX_VALUE)))
                .addGap(18, 18, 18))
        );
        painelMenuLayout.setVerticalGroup(
            painelMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(painelMenuLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(titulo, 24, 24, 24)
                .addGap(18, 18, 18)
                .addGroup(painelMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(botaoCilindro, 125, 180, Short.MAX_VALUE)
                    .addComponent(botaoCone, 125, 180, Short.MAX_VALUE)
                    .addComponent(botaoCubo, 125, 180, Short.MAX_VALUE))
                .addGap(12, 12, 12)
                .addGroup(painelMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(botaoEsfera, 125, 180, Short.MAX_VALUE)
                    .addComponent(botaoParalelepipedo, 125, 180, Short.MAX_VALUE))
                .addGap(18, 18, 18))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(painelMenu, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(painelMenu, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botaoCilindroActionPerformed(ActionEvent evento) {//GEN-FIRST:event_botaoCilindroActionPerformed
        CilindroTela tela = new CilindroTela();
        tela.setVisible(true);
    }//GEN-LAST:event_botaoCilindroActionPerformed

    private void botaoConeActionPerformed(ActionEvent evento) {//GEN-FIRST:event_botaoConeActionPerformed
        ConeTela tela = new ConeTela();
        tela.setVisible(true);
    }//GEN-LAST:event_botaoConeActionPerformed

    private void botaoCuboActionPerformed(ActionEvent evento) {//GEN-FIRST:event_botaoCuboActionPerformed
        CuboTela tela = new CuboTela();
        tela.setVisible(true);
    }//GEN-LAST:event_botaoCuboActionPerformed

    private void botaoEsferaActionPerformed(ActionEvent evento) {//GEN-FIRST:event_botaoEsferaActionPerformed
        EsferaTela tela = new EsferaTela();
        tela.setVisible(true);
    }//GEN-LAST:event_botaoEsferaActionPerformed

    private void botaoParalelepipedoActionPerformed(ActionEvent evento) {//GEN-FIRST:event_botaoParalelepipedoActionPerformed
        ParalelepipedoTela tela = new ParalelepipedoTela();
        tela.setVisible(true);
    }//GEN-LAST:event_botaoParalelepipedoActionPerformed

    public static void main(String[] args) {
                TelaPrincipal tela = new TelaPrincipal();
                tela.setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botaoCilindro;
    private javax.swing.JButton botaoCone;
    private javax.swing.JButton botaoCubo;
    private javax.swing.JButton botaoEsfera;
    private javax.swing.JButton botaoParalelepipedo;
    private javax.swing.JPanel painelMenu;
    private javax.swing.JLabel titulo;
    // End of variables declaration//GEN-END:variables
}
