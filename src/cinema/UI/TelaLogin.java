package cinema.UI;

import cinema.Dados.UsuarioDado;
import cinema.modelo.Usuario;
import javax.swing.*;
import java.awt.*;
import java.util.Optional;

public class TelaLogin extends JFrame {

    private UsuarioDado usuarioDado = UsuarioDado.getInstance();
    private JTextField loginField;
    private JPasswordField senhaField;
    private JButton loginButton;
    private JButton cadastroButton;

    public TelaLogin() {
        setTitle("CineManager - Acesso ao Sistema");
        ImageIcon iconeAplicacao = new ImageIcon(getClass().getResource("/Recursos/Icons/iconApp.png"));
        setIconImage(iconeAplicacao.getImage());

        setSize(450, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        JPanel painelPrincipal = new JPanel(new GridBagLayout());
        painelPrincipal.setBackground(UIConstants.BACKGROUND_COLOR);
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // Espaçamento entre componentes
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        painelPrincipal.add(new JLabel(new ImageIcon(getClass().getResource("/recursos/icons/person.png"))), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        loginField = new JTextField(15);
        loginField.setFont(UIConstants.MAIN_FONT);
        painelPrincipal.add(loginField, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        painelPrincipal.add(new JLabel(new ImageIcon(getClass().getResource("/recursos/icons/lock.png"))), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        senhaField = new JPasswordField(15);
        senhaField.setFont(UIConstants.MAIN_FONT);
        painelPrincipal.add(senhaField, gbc);
        gbc.gridy = 2;
        gbc.gridx = 1;
        gbc.weightx = 0;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;

        JPanel painelBotoes = new JPanel(new GridLayout(1, 2, 10, 0));
        painelBotoes.setOpaque(false);
        cadastroButton = new JButton("Cadastrar-se");
        cadastroButton.setFont(UIConstants.BOLD_FONT);
        cadastroButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cadastroButton.setToolTipText("Criar uma nova conta de cliente.");
        loginButton = new JButton("Entrar", new ImageIcon(getClass().getResource("/recursos/icons/login.png")));
        loginButton.setFont(UIConstants.BOLD_FONT);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.setToolTipText("Acessar o sistema com suas credenciais.");

        painelBotoes.add(cadastroButton);
        painelBotoes.add(loginButton);
        painelPrincipal.add(painelBotoes, gbc);
        add(painelPrincipal);

        loginButton.addActionListener(e -> {
            String login = loginField.getText();
            String senha = new String(senhaField.getPassword());

            if (login.isEmpty() || senha.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, preencha o login e a senha.", "Campos Vazios", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Optional<Usuario> usuarioOpt = usuarioDado.buscar(login);

            if (usuarioOpt.isPresent() && usuarioOpt.get().autenticar(senha)) {
                Usuario usuario = usuarioOpt.get();
                if ("ADMIN".equals(usuario.getTipo())) {
                    new TelaAdmin().setVisible(true);
                } else {
                    new TelaCliente().setVisible(true);
                }
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Login ou senha inválidos.", "Erro de Autenticação", JOptionPane.ERROR_MESSAGE);
            }
        });

        cadastroButton.addActionListener(e -> {
            new TelaCadastro(this).setVisible(true);
        });
    }
}