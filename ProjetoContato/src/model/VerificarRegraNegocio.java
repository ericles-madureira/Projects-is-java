package model;

import interfaces.IRegraNegocio;

public class VerificarRegraNegocio implements IRegraNegocio {

    @Override
    public void verificacaoDosDados(Contato objContato) throws Exception {
        try {
            if (objContato == null) {
                throw new Exception("Objeto contato inválido.");
            }
            if (objContato.getId() <= 0) {
                throw new Exception("O ID deve ser maior que zero.");
            }
            if (objContato.getNome() == null || objContato.getNome().trim().isEmpty()) {
                throw new Exception("O nome é obrigatório.");
            }
            if (objContato.getEmail() == null || !objContato.getEmail().contains("@")) {
                throw new Exception("Informe um e-mail válido.");
            }
            if (objContato.getNome().contains(";") || objContato.getEmail().contains(";")) {
                throw new Exception("Os campos não podem conter ponto e vírgula (;).");
            }
        } catch (Exception erro) {
            throw erro;
        }
    }

    @Override
    public void verificacaoIdContato(int idContato) throws Exception {
        try {
            if (idContato <= 0) {
                throw new Exception("Informe um ID válido maior que zero.");
            }
        } catch (Exception erro) {
            throw erro;
        }
    }
}
