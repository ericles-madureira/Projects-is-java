# Figuras geométricas espaciais

Projeto Swing simples, com componentes padrão e edição pelo Design do NetBeans.

1. Extraia o ZIP e abra a pasta do projeto no NetBeans.
2. Abra uma tela no pacote `interfaces` e clique em Design.
3. Para executar, use Executar projeto. A classe principal é `interfaces.TelaPrincipal`.

Existem somente duas pastas de imagens, sem subpastas:

- `src/imagem`: imagens dos botões da tela principal.
- `src/imagemCabecalho`: imagens menores usadas nas telas das figuras.

Cada tela é um `JFrame`. A principal permanece aberta atrás da figura. O botão cria um objeto da tela e usa `setVisible(true)`:

```java
CilindroTela tela = new CilindroTela();
tela.setVisible(true);
```

Cada figura tem seus campos, a área de resultado e os botões Calcular e Voltar. Os valores aceitam vírgula ou ponto. Voltar usa somente `dispose()` para fechar a figura. O X da figura também fecha somente aquela janela. O programa encerra ao fechar a principal.

Não há `CardLayout`, `requestFocusInWindow()` nem reposicionamento do cursor do resultado.

Os arquivos `.form` devem permanecer junto dos arquivos `.java`. As únicas marcações em forma de comentário são as `//GEN-...`, necessárias para o Design do NetBeans.

O executável também está em `executavel/FigurasGeometricas.jar`.

As classes do modelo foram preservadas. Foram aprovadas 122 verificações do modelo e 170 das telas. Os testes de janelas são realizados fora da área visível da tela.
