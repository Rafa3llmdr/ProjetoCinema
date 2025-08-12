package cinema.UI;

import cinema.Dados.UsuarioDado;
import cinema.modelo.Cliente;
import javax.swing.*;
import java.awt.*;

public class TelaCadastro extends JDialog {

    private UsuarioDado usuarioDado = UsuarioDado.getInstance();
    private JTextField txtLogin = new JTextField(15);
    private JPasswordField txtSenha = new JPasswordField(15);
    private JPasswordField txtConfirmarSenha = new JPasswordField(15);
    private JButton btnCadastrar;

    public TelaCadastro(Frame owner) {
        super(owner, "Cadastro de Novo Usuário", true);
        setSize(400, 250);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(10, 10));

        JPanel painelFormulario = new JPanel(new GridLayout(3, 2, 10, 15));
        painelFormulario.setBackground(UIConstants.BACKGROUND_COLOR);
        painelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblLogin = new JLabel("Login desejado:");
        lblLogin.setFont(UIConstants.BOLD_FONT);

        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setFont(UIConstants.BOLD_FONT);

        JLabel lblConfirmar = new JLabel("Confirmar Senha:");
        lblConfirmar.setFont(UIConstants.BOLD_FONT);

        txtLogin.setFont(UIConstants.MAIN_FONT);
        txtSenha.setFont(UIConstants.MAIN_FONT);
        txtConfirmarSenha.setFont(UIConstants.MAIN_FONT);

        painelFormulario.add(lblLogin);
        painelFormulario.add(txtLogin);
        painelFormulario.add(lblSenha);
        painelFormulario.add(txtSenha);
        painelFormulario.add(lblConfirmar);
        painelFormulario.add(txtConfirmarSenha);

        add(painelFormulario, BorderLayout.CENTER);
        JPanel painelBotao = new JPanel(new GridBagLayout());
        painelBotao.setBackground(UIConstants.BACKGROUND_COLOR);
        painelBotao.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        btnCadastrar = new JButton("Confirmar Cadastro");
        btnCadastrar.setFont(UIConstants.BOLD_FONT);
        btnCadastrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCadastrar.setToolTipText("Finalizar e criar sua conta.");

        painelBotao.add(btnCadastrar, new GridBagConstraints());
        add(painelBotao, BorderLayout.SOUTH);

        btnCadastrar.addActionListener(e -> cadastrarNovoCliente());
    }

    private void cadastrarNovoCliente() {
        String login = txtLogin.getText();
        String senha = new String(txtSenha.getPassword());
        String confirmarSenha = new String(txtConfirmarSenha.getPassword());

        if (login.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Login e senha não podem estar vazios.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!senha.equals(confirmarSenha)) {
            JOptionPane.showMessageDialog(this, "As senhas não coincidem.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (usuarioDado.buscar(login).isPresent()) {
            JOptionPane.showMessageDialog(this, "Este nome de usuário já existe. Por favor, escolha outro.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Cliente novoCliente = new Cliente(login, senha);
        usuarioDado.salvar(novoCliente);

        JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso! Agora você pode fazer o login.", "Sucesso", JOptionPane.INFORMATION_MESSAGE);

        dispose();
    }
}