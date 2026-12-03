package model;

import java.lang.reflect.InvocationTargetException;

public final class FigurasGeometricasTeste {

    private static int verificacoes;

    private FigurasGeometricasTeste() {
    }

    public static void main(String[] args) throws Exception {
        testarFormulas();
        testarConstrutoresEAcessores();
        System.out.println("Modelo: " + verificacoes + " verificações aprovadas.");
    }

    private static void testarFormulas() throws Exception {
        Esfera esfera = new Esfera(3);
        conferir(6, esfera.calcularDiametro());
        conferir(36 * Math.PI, esfera.calcularAreaTotal());
        conferir(36 * Math.PI, esfera.calcularVolume());

        Cilindro cilindro = new Cilindro(2, 5);
        conferir(20 * Math.PI, cilindro.calcularAreaLateral());
        conferir(28 * Math.PI, cilindro.calcularAreaTotal());
        conferir(20 * Math.PI, cilindro.calcularVolume());

        Cone cone = new Cone(3, 4);
        conferir(5, cone.calcularGeratriz());
        conferir(15 * Math.PI, cone.calcularAreaLateral());
        conferir(24 * Math.PI, cone.calcularAreaTotal());
        conferir(12 * Math.PI, cone.calcularVolume());

        Cubo cubo = new Cubo(2);
        conferir(4, cubo.calcularAreaFace());
        conferir(16, cubo.calcularAreaLateral());
        conferir(24, cubo.calcularAreaTotal());
        conferir(8, cubo.calcularVolume());

        Paralelepipedo bloco = new Paralelepipedo(2, 3, 6);
        conferir(72, bloco.calcularAreaTotal());
        conferir(36, bloco.calcularVolume());
        conferir(7, bloco.calcularDiagonal());

        IFiguraGeometrica[] figuras = {esfera, cilindro, cone, cubo, bloco};
        EnumFigura[] tipos = {EnumFigura.ESFERA, EnumFigura.CILINDRO, EnumFigura.CONE,
                EnumFigura.CUBO, EnumFigura.PARALELEPIPEDO};
        for (int i = 0; i < figuras.length; i++) {
            exigir(figuras[i].obterTipoFigura() == tipos[i], "Tipo incorreto.");
            exigir(figuras[i].calcularAreaTotal() > 0, "Área não positiva.");
            exigir(figuras[i].calcularVolume() > 0, "Volume não positivo.");
        }
        conferir(Math.PI / 6, new Esfera(0.5f).calcularVolume());
        conferir(Math.PI / 12, new Cone(0.5f, 1).calcularVolume());
    }

    private static void testarConstrutoresEAcessores() throws Exception {
        Class<?>[] classes = {Esfera.class, Cilindro.class, Cone.class, Cubo.class,
                Paralelepipedo.class};
        for (Class<?> classe : classes) {
            Object original = classe.getConstructor().newInstance();
            Object copia = classe.getConstructor(classe).newInstance(original);
            exigir(copia != original, "A cópia deve ser um objeto independente.");
            try {
                classe.getConstructor(classe).newInstance((Object) null);
                throw new AssertionError("A cópia de null deve lançar exceção.");
            } catch (InvocationTargetException erro) {
                exigir(erro.getCause() instanceof Exception, "Exceção esperada para cópia nula.");
            }
            for (java.lang.reflect.Field campo : classe.getDeclaredFields()) {
                if (campo.getType() != float.class) {
                    continue;
                }
                String sufixo = Character.toUpperCase(campo.getName().charAt(0))
                        + campo.getName().substring(1);
                java.lang.reflect.Method getter = classe.getMethod("get" + sufixo);
                java.lang.reflect.Method setter = classe.getMethod("set" + sufixo, float.class);
                float valorInicial = classe == Cilindro.class ? 0 : 1;
                conferir(valorInicial, ((Number) getter.invoke(original)).floatValue());
                setter.invoke(original, 2.5f);
                conferir(2.5, ((Number) getter.invoke(original)).floatValue());
                conferir(valorInicial, ((Number) getter.invoke(copia)).floatValue());
                for (float invalido : new float[]{0, -1}) {
                    try {
                        setter.invoke(original, invalido);
                        throw new AssertionError("Medida inválida deve lançar exceção.");
                    } catch (InvocationTargetException erro) {
                        exigir(erro.getCause() instanceof Exception, "Exceção esperada no setter.");
                    }
                    conferir(2.5, ((Number) getter.invoke(original)).floatValue());
                }
            }
            Object copiaAtualizada = classe.getConstructor(classe).newInstance(original);
            IFiguraGeometrica figura = (IFiguraGeometrica) original;
            IFiguraGeometrica figuraCopiada = (IFiguraGeometrica) copiaAtualizada;
            conferir(figura.calcularAreaTotal(), figuraCopiada.calcularAreaTotal());
            conferir(figura.calcularVolume(), figuraCopiada.calcularVolume());
            exigir(figura.obterTipoFigura() == figuraCopiada.obterTipoFigura(), "Tipo da cópia.");
        }
    }

    private static void conferir(double esperado, float obtido) {
        exigir(!Float.isNaN(obtido) && !Float.isInfinite(obtido)
                && Math.abs(esperado - obtido) <= Math.max(0.000001, Math.abs(esperado) * 0.000002),
                "Esperado: " + esperado + "; obtido: " + obtido);
    }

    private static void exigir(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new AssertionError(mensagem);
        }
        verificacoes++;
    }
}
