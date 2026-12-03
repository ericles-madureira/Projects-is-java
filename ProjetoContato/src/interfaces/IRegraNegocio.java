package interfaces;

import model.Contato;

public interface IRegraNegocio {
    public void verificacaoDosDados(Contato objContato) throws Exception;
    public void verificacaoIdContato(int idContato) throws Exception;
}
