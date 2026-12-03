package model;

public class Esfera implements IFiguraGeometrica {
    private float raio;

    public Esfera() throws Exception {
        raio = 1.0f;
    }

    public Esfera(float raio) throws Exception {
        if (raio <= 0 ) {
            throw new Exception("Digite um valor maior que 0 e finito para raio.");
        }
        this.raio = raio;
    }

    public Esfera(Esfera copia) throws Exception {
        if (copia == null) {
            throw new Exception("Informe uma figura válida para realizar a cópia.");
        }
        if (copia.raio <= 0) {
            throw new Exception("Digite um valor maior que 0 e finito para raio.");
        }
        raio = copia.raio;
    }

    public float getRaio() throws Exception {
        if (raio <= 0) {
            throw new Exception("Digite um valor maior que 0 e finito para raio.");
        }
        return raio;
    }

    public void setRaio(float novoRaio) throws Exception {
        if (novoRaio <= 0) {
            throw new Exception("Digite um valor maior que 0 e finito para raio.");
        }
        raio = novoRaio;
    }

    public float calcularDiametro() throws Exception {
        if (raio <= 0) {
            throw new Exception("Digite um valor maior que 0 e finito para raio.");
        }
        double resultado = 2.0 * raio;
        float valor = (float) resultado;
        if (valor <= 0) {
            throw new Exception("Diâmetro: resultado fora do intervalo positivo de float. "
                    + "Utilize medidas em outra escala.");
        }
        return valor;
    }

    @Override
    public float calcularAreaTotal() throws Exception {
        if (raio <= 0) {
            throw new Exception("Digite um valor maior que 0 e finito para raio.");
        }
        double resultado = 4.0 * Math.PI * raio * raio;
        float valor = (float) resultado;
        if (valor <= 0) {
            throw new Exception("Área total: resultado fora do intervalo positivo de float. "
                    + "Utilize medidas em outra escala.");
        }
        return valor;
    }

    @Override
    public float calcularVolume() throws Exception {
        if (raio <= 0) {
            throw new Exception("Digite um valor maior que 0 e finito para raio.");
        }
        double resultado = (4.0 / 3.0) * Math.PI * raio * raio * raio;
        float valor = (float) resultado;
        if (valor <= 0) {
            throw new Exception("Volume: resultado fora do intervalo positivo de float. "
                    + "Utilize medidas em outra escala.");
        }
        return valor;
    }

    @Override
    public EnumFigura obterTipoFigura() throws Exception {
        if (raio <= 0 ) {
            throw new Exception("Digite um valor maior que 0 e finito para raio.");
        }
        return EnumFigura.ESFERA;
    }
}
