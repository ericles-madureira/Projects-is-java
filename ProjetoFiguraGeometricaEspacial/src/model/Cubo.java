package model;

public class Cubo implements IFiguraGeometrica {

    private float aresta;

    public Cubo() {
        aresta = 1.0f;
    }

    public Cubo(float aresta) throws Exception {
        setAresta(aresta);
    }

    public Cubo(Cubo copia) throws Exception {
        if (copia == null) {
            throw new Exception("Informe uma figura válida para realizar a cópia.");
        }
        aresta = copia.getAresta();
    }

    public float getAresta() {
        return aresta;
    }

    public void setAresta(float novaAresta) throws Exception {
        if (novaAresta <= 0) {
            throw new Exception("A aresta deve ser maior que zero.");
        }
        aresta = novaAresta;
    }

    public float calcularAreaFace() {
        return aresta * aresta;
    }

    public float calcularAreaLateral() {
        return 4.0f * calcularAreaFace();
    }

    @Override
    public float calcularAreaTotal() throws Exception {
        return 6.0f * calcularAreaFace();
    }

    @Override
    public float calcularVolume() throws Exception {
        return aresta * aresta * aresta;
    }

    @Override
    public EnumFigura obterTipoFigura() throws Exception {
        return EnumFigura.CUBO;
    }
}
