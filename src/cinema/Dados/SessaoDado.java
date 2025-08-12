package cinema.Dados;

import cinema.modelo.Sessao;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SessaoDado {

    private List<Sessao> sessoes;
    private final String NOME_ARQUIVO = "sessoes.dat";

    public SessaoDado() {
        this.sessoes = carregarDados();
    }

    public void salvar(Sessao sessao) {
        this.sessoes.add(sessao);
        salvarDados();
    }

    public List<Sessao> buscarPorFilme(String tituloFilme) {
        return sessoes.stream()
                .filter(s -> s.getFilme().getTitulo().equalsIgnoreCase(tituloFilme))
                .collect(Collectors.toList());
    }

    public List<Sessao> listarTodas() {
        return this.sessoes;
    }

    public void remover(Sessao sessaoParaRemover) {
        sessoes.removeIf(sessao ->
                sessao.getFilme().getTitulo().equals(sessaoParaRemover.getFilme().getTitulo()) &&
                        sessao.getSala().equals(sessaoParaRemover.getSala()) &&
                        sessao.getHorario().equals(sessaoParaRemover.getHorario())
        );
        salvarDados();
    }

    public void atualizar(Sessao sessaoAtualizada) {
        for (int i = 0; i < sessoes.size(); i++) {
            Sessao s = sessoes.get(i);
            if (s.getFilme().getTitulo().equals(sessaoAtualizada.getFilme().getTitulo()) &&
                    s.getHorario().equals(sessaoAtualizada.getHorario()) &&
                    s.getSala().equals(sessaoAtualizada.getSala()))
            {
                sessoes.set(i, sessaoAtualizada);
                break;
            }
        }
        salvarDados();
    }

    private void salvarDados() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(NOME_ARQUIVO))) {
            oos.writeObject(sessoes);
        } catch (IOException e) {
            System.err.println("Erro ao salvar sessões: " + e.getMessage());
        }
    }

    private ArrayList<Sessao> carregarDados() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(NOME_ARQUIVO))) {
            return (ArrayList<Sessao>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao carregar sessões: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}