package model;

public class Cilindro implements IFiguraGeometrica {

    private float raio;
    private float altura;

    public Cilindro() {
        raio = 0;
        altura = 0;
    }

    public Cilindro(float raio, float altura) throws Exception {
        setRaio(raio);
        setAltura(altura);
    }

    public Cilindro(Cilindro copia) throws Exception {
        if (copia == null) {
            throw new Exception("Informe uma figura válida para realizar a cópia.");
        }
        raio = copia.getRaio();
        altura = copia.getAltura();
    }

    public float getRaio() {
        return raio;
    }

    public void setRaio(float novoRaio) throws Exception {
        if (novoRaio <= 0) {
            throw new Exception("O raio deve ser maior que zero.");
        }
        raio = novoRaio;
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

    public float calcularAreaLateral() {
        return (float) (2.0 * Math.PI * raio * altura);
    }

    @Override
    public float calcularAreaTotal() throws Exception {
        return (float) (2.0 * Math.PI * raio * (altura + raio));
    }

    @Override
    public float calcularVolume() throws Exception {
        return (float) (Math.PI * raio * raio * altura);
    }

    @Override
    public EnumFigura obterTipoFigura() throws Exception {
        return EnumFigura.CILINDRO;
    }
}
