package controller;

import interfaces.ICRUDContato;
import interfaces.IRegraNegocio;
import java.util.ArrayList;
import model.Contato;
import model.VerificarRegraNegocio;
import persistence.contatoDAO;

public class contatoController implements ICRUDContato {

    private final ICRUDContato dao;
    private final IRegraNegocio regraNegocio;

    public contatoController() throws Exception {
        this.dao = new contatoDAO();
        this.regraNegocio = new VerificarRegraNegocio();
    }

    @Override
    public void incluir(Contato contato) throws Exception {
        try {
            regraNegocio.verificacaoDosDados(contato);

            if (dao.consultar(contato.getId()) != null) {
                throw new Exception("Já existe um contato cadastrado com o ID " + contato.getId() + ".");
            }

            dao.incluir(contato);
        } catch (Exception erro) {
            throw erro;
        }
    }

    @Override
    public void alterar(Contato contato) throws Exception {
        try {
            regraNegocio.verificacaoDosDados(contato);

            if (dao.consultar(contato.getId()) == null) {
                throw new Exception("Contato não encontrado para alteração.");
            }

            dao.alterar(contato);
        } catch (Exception erro) {
            throw erro;
        }
    }

    @Override
    public void excluir(int id) throws Exception {
        try {
            regraNegocio.verificacaoIdContato(id);

            if (dao.consultar(id) == null) {
                throw new Exception("Contato não encontrado para exclusão.");
            }

            dao.excluir(id);
        } catch (Exception erro) {
            throw erro;
        }
    }

    @Override
    public Contato consultar(int id) throws Exception {
        try {
            regraNegocio.verificacaoIdContato(id);
            return dao.consultar(id);
        } catch (Exception erro) {
            throw erro;
        }
    }

    @Override
    public ArrayList<Contato> listar() throws Exception {
        try {
            return dao.listar();
        } catch (Exception erro) {
            throw erro;
        }
    }
}
