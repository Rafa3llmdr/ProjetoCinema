package cinema.Dados;

import cinema.modelo.Administrador;
import cinema.modelo.Cliente;
import cinema.modelo.Usuario;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UsuarioDado {

    private static UsuarioDado instancia;

    private List<Usuario> usuarios;
    private final String NOME_ARQUIVO = "usuarios.dat";

    public UsuarioDado() {
        this.usuarios = carregarDados();
        if (this.usuarios.isEmpty()) {
            this.usuarios.add(new Administrador("admin", "admin"));
            salvarDados();
        }
    }

    public static UsuarioDado getInstance() {
        if (instancia == null) {
            instancia = new UsuarioDado();
        }
        return instancia;
    }

    public void salvar(Usuario usuario) {
        this.usuarios.add(usuario);
        salvarDados();
    }

    public Optional<Usuario> buscar(String login) {
        return usuarios.stream()
                .filter(u -> u.getLogin() != null && u.getLogin().equalsIgnoreCase(login))
                .findFirst();
    }

    private void salvarDados() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(NOME_ARQUIVO))) {
            oos.writeObject(usuarios);
        } catch (IOException e) {
            System.err.println("Erro ao salvar usuários: " + e.getMessage());
        }
    }

    private ArrayList<Usuario> carregarDados() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(NOME_ARQUIVO))) {
            return (ArrayList<Usuario>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao carregar usuários: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}