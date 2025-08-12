package cinema.UI;

import cinema.modelo.*; // Importa todos os seus modelos

import javax.swing.*;
import java.awt.*;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.List;

public class TelaDebug extends JDialog {

    private JTextArea areaTexto;

    public TelaDebug(Frame owner) {
        super(owner, "Ferramenta de Depuração de Dados", false); // 'false' para não travar a outra tela
        setSize(600, 700);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(10, 10));
        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        areaTexto.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(areaTexto);
        add(scrollPane, BorderLayout.CENTER);
        JPanel painelBotoes = new JPanel(new FlowLayout());
        JButton btnCarregarUsuarios = new JButton("Ver Usuários");
        JButton btnCarregarFilmes = new JButton("Ver Filmes");
        JButton btnCarregarSessoes = new JButton("Ver Sessões");
        JButton btnLimpar = new JButton("Limpar");

        painelBotoes.add(btnCarregarUsuarios);
        painelBotoes.add(btnCarregarFilmes);
        painelBotoes.add(btnCarregarSessoes);
        painelBotoes.add(btnLimpar);
        add(painelBotoes, BorderLayout.SOUTH);
        btnCarregarUsuarios.addActionListener(e -> carregarEExibir("usuarios.dat"));
        btnCarregarFilmes.addActionListener(e -> carregarEExibir("filmes.dat"));
        btnCarregarSessoes.addActionListener(e -> carregarEExibir("sessoes.dat"));
        btnLimpar.addActionListener(e -> areaTexto.setText(""));
    }

    private void carregarEExibir(String nomeArquivo) {
        areaTexto.append("--- Lendo arquivo: " + nomeArquivo + " ---\n");
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomeArquivo))) {
            List<?> listaDeObjetos = (List<?>) ois.readObject();

            if (listaDeObjetos.isEmpty()) {
                areaTexto.append("O arquivo está vazio.\n");
            } else {
                for (int i = 0; i < listaDeObjetos.size(); i++) {
                    Object obj = listaDeObjetos.get(i);
                    areaTexto.append("Item " + (i + 1) + ": " + obj.toString() + "\n");
                    if (obj instanceof Usuario) {
                        Usuario u = (Usuario) obj;
                        areaTexto.append("  -> Login: '" + u.getLogin() + "', Senha: '" + u.getSenha() + "'\n");
                    } else if (obj instanceof Filme) {
                        Filme f = (Filme) obj;
                        areaTexto.append("  -> Título: '" + f.getTitulo() + "', Gênero: '" + f.getGenero() + "'\n");
                    } else if (obj instanceof Sessao) {
                        Sessao s = (Sessao) obj;
                        areaTexto.append("  -> Filme: '" + s.getFilme().getTitulo() + "', Sala: '" + s.getSala() + "'\n");
                    }
                }
            }
        } catch (Exception e) {
            areaTexto.append("ERRO AO LER O ARQUIVO: " + e.getMessage() + "\n");
        }
        areaTexto.append("--- Fim da Leitura ---\n\n");
    }
}