package model;

public class Cone extends Cilindro implements IFiguraGeometrica {

    public Cone() {
        super();
    }

    public Cone(float raio, float altura) throws Exception {
        super(raio, altura);
    }

    public Cone(Cone copia) throws Exception {
        super(copia);
    }

    public float calcularGeratriz() {
        return (float) Math.hypot(getAltura(), getRaio());
    }

    public float calcularAreaLateral() {
        return (float) (Math.PI * getRaio() * calcularGeratriz());
    }

    @Override
    public float calcularAreaTotal() throws Exception {
        return (float) (Math.PI * getRaio() * (calcularGeratriz() + getRaio()));
    }

    @Override
    public float calcularVolume() throws Exception {
        return (float) ((1.0 / 3.0) * Math.PI* getRaio() * getRaio() * getAltura());
    }

    @Override
    public EnumFigura obterTipoFigura() throws Exception {
        return EnumFigura.CONE;
    }
}