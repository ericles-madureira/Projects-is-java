package interfaces;

import java.util.ArrayList;
import model.Contato;

public interface ICRUDContato {
    public void incluir(Contato contato) throws Exception;
    public void excluir(int id) throws Exception;
    public Contato consultar(int id) throws Exception;
    public void alterar(Contato contato) throws Exception;
    public ArrayList<Contato> listar() throws Exception;
}