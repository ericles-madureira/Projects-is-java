package model;

public interface IFiguraGeometrica {
    float calcularAreaTotal() throws Exception;

    float calcularVolume() throws Exception;

    EnumFigura obterTipoFigura() throws Exception;
}
