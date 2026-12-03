package model;

public class Paralelepipedo implements IFiguraGeometrica {

    private float comprimento;
    private float largura;
    private float altura;

    public Paralelepipedo() {
        comprimento = 1.0f;
        largura = 1.0f;
        altura = 1.0f;
    }

    public Paralelepipedo(float comprimento, float largura, float altura) throws Exception {
        setComprimento(comprimento);
        setLargura(largura);
        setAltura(altura);
    }

    public Paralelepipedo(Paralelepipedo copia) throws Exception {
        if (copia == null) {
            throw new Exception("Informe uma figura válida para realizar a cópia.");
        }
        comprimento = copia.getComprimento();
        largura = copia.getLargura();
        altura = copia.getAltura();
    }

    public float getComprimento() {
        return comprimento;
    }

    public void setComprimento(float novoComprimento) throws Exception {
        if (novoComprimento <= 0) {
            throw new Exception("O comprimento deve ser maior que zero.");
        }
        comprimento = novoComprimento;
    }

    public float getLargura() {
        return largura;
    }

    public void setLargura(float novaLargura) throws Exception {
        if (novaLargura <= 0) {
            throw new Exception("A largura deve ser maior que zero.");
        }
        largura = novaLargura;
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float novaAltura) throws Exception {
        if (novaAltura <= 0) {
            throw new Exception("A altura deve ser maior que zero.");
        }
        altura = novaAltura;
    }

    @Override
    public float calcularAreaTotal() throws Exception {
        return (float) (2.0 * (comprimento * largura + comprimento * altura + largura * altura));
    }

    @Override
    public float calcularVolume() throws Exception {
        return comprimento * largura * altura;
    }

    public float calcularDiagonal() throws Exception {
        return (float) Math.hypot(Math.hypot(comprimento, largura), altura);
    }

    @Override
    public EnumFigura obterTipoFigura() throws Exception {
        return EnumFigura.PARALELEPIPEDO;
    }
}
