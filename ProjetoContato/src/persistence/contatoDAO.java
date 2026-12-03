package persistence;

import interfaces.ICRUDContato;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import model.Contato;

public class contatoDAO implements ICRUDContato {

    private final String caminhoPasta = "bancodedados";
    private final String caminhoArquivo = caminhoPasta + "/contatos.txt";

    public contatoDAO() throws Exception {
        try {
            File pasta = new File(caminhoPasta);
            if (!pasta.exists()) {
                pasta.mkdirs();
            }
            File arquivo = new File(caminhoArquivo);
            if (!arquivo.exists()) {
                arquivo.createNewFile();
            }
        } catch (Exception erro) {
            String msg = "Construtor ContatoDAO - " + erro.getMessage();
            throw new Exception(msg);
        }
    }

    @Override
    public void incluir(Contato contato) throws Exception {
        try {
            FileWriter fw = new FileWriter(caminhoArquivo, true);
            BufferedWriter bw = new BufferedWriter(fw);

            String linha = contato.getId() + ";" + contato.getNome() + ";" + contato.getEmail();
            bw.write(linha);
            bw.newLine();

            bw.close();
            fw.close();
        } catch (Exception erro) {
            String msg = "Metodo Incluir Contato - " + erro.getMessage();
            throw new Exception(msg);
        }
    }

    @Override
    public Contato consultar(int id) throws Exception {
        try {
            FileReader fr = new FileReader(caminhoArquivo);
            BufferedReader br = new BufferedReader(fr);

            String linha;
            Contato contatoEncontrado = null;

            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }
                String[] dados = linha.split(";");
                if (dados.length < 3) {
                    continue;
                }
                int idLido = Integer.parseInt(dados[0]);

                if (idLido == id) {
                    contatoEncontrado = new Contato(idLido, dados[1], dados[2]);
                    break;
                }
            }

            br.close();
            fr.close();
            return contatoEncontrado;
        } catch (Exception erro) {
            String msg = "Metodo Consultar Contato - " + erro.getMessage();
            throw new Exception(msg);
        }
    }

    @Override
    public void alterar(Contato contatoAlterado) throws Exception {
        try {
            ArrayList<Contato> lista = listar();

            FileWriter fw = new FileWriter(caminhoArquivo, false);
            BufferedWriter bw = new BufferedWriter(fw);

            for (Contato c : lista) {
                if (c.getId() == contatoAlterado.getId()) {
                    c.setNome(contatoAlterado.getNome());
                    c.setEmail(contatoAlterado.getEmail());
                }
                bw.write(c.getId() + ";" + c.getNome() + ";" + c.getEmail());
                bw.newLine();
            }

            bw.close();
            fw.close();
        } catch (Exception erro) {
            String msg = "Metodo Alterar Contato - " + erro.getMessage();
            throw new Exception(msg);
        }
    }

    @Override
    public void excluir(int id) throws Exception {
        try {
            ArrayList<Contato> lista = listar();

            FileWriter fw = new FileWriter(caminhoArquivo, false);
            BufferedWriter bw = new BufferedWriter(fw);

            for (Contato c : lista) {
                if (c.getId() != id) {
                    bw.write(c.getId() + ";" + c.getNome() + ";" + c.getEmail());
                    bw.newLine();
                }
            }

            bw.close();
            fw.close();
        } catch (Exception erro) {
            String msg = "Metodo Excluir Contato - " + erro.getMessage();
            throw new Exception(msg);
        }
    }

    @Override
    public ArrayList<Contato> listar() throws Exception {
        try {
            ArrayList<Contato> lista = new ArrayList<>();
            FileReader fr = new FileReader(caminhoArquivo);
            BufferedReader br = new BufferedReader(fr);

            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }
                String[] dados = linha.split(";");
                if (dados.length < 3) {
                    continue;
                }
                int id = Integer.parseInt(dados[0]);
                String nome = dados[1];
                String email = dados[2];

                lista.add(new Contato(id, nome, email));
            }

            br.close();
            fr.close();
            return lista;
        } catch (Exception erro) {
            String msg = "Metodo Listar Contatos - " + erro.getMessage();
            throw new Exception(msg);
        }
    }
}
