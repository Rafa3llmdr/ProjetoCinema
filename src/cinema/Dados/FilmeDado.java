package cinema.Dados;

import cinema.modelo.Filme;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FilmeDado implements Dado<cinema.modelo.Filme>{
    private List<Filme> filmes;
    private final String NOME_ARQUIVO = "filmes.dat";

    public FilmeDado() {
        this.filmes = carregarDados();
    }

    @Override
    public void salvar(Filme filme) {
        this.filmes.add(filme);
        salvarDados();
    }
    @Override
    public Optional<Filme> buscar(String titulo) {
        return filmes.stream()
                .filter(f -> f.getTitulo().equalsIgnoreCase(titulo))
                .findFirst();
    }

    public List<Filme> listarTodos() {
        return this.filmes;
    }

    private void salvarDados() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(NOME_ARQUIVO))) {
            oos.writeObject(filmes);
        } catch (IOException e) {
            System.err.println("Erro ao salvar filmes: " + e.getMessage());
        }
    }

    private ArrayList<Filme> carregarDados() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(NOME_ARQUIVO))) {
            return (ArrayList<Filme>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao carregar filmes: " + e.getMessage());
            return new ArrayList<>();
        }

    }

    public void remover(String titulo) {
        filmes.removeIf(filme -> filme.getTitulo().equalsIgnoreCase(titulo));
        salvarDados();
    }


    public void atualizar(Filme filmeAtualizado) {
        for (int i = 0; i < filmes.size(); i++) {
            if (filmes.get(i).getTitulo().equalsIgnoreCase(filmeAtualizado.getTitulo())) {
                filmes.set(i, filmeAtualizado);
                break;
            }
        }
        salvarDados();
    }
}
