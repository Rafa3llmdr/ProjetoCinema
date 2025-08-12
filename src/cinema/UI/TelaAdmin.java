package cinema.UI;

import cinema.Dados.FilmeDado;
import cinema.Dados.SessaoDado;
import cinema.modelo.Filme;
import cinema.modelo.Sessao;
import cinema.util.FormatadorUtil;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class TelaAdmin extends JFrame {

    private FilmeDado filmeDado = new FilmeDado();
    private SessaoDado sessaoDAO = new SessaoDado();

    private JTextField txtTitulo;
    private JTextField txtGenero;
    private JSpinner spnHoras;
    private JSpinner spnMinutos;
    private JButton btnEscolherImagem;
    private JLabel lblCaminhoImagem;
    private JButton btnSalvarFilme, btnNovoFilme, btnRemoverFilme;
    private JTable tabelaFilmes;
    private DefaultTableModel modeloTabelaFilmes;
    private JTable tabelaSessoes;
    private DefaultTableModel modeloTabelaSessoes;
    private JComboBox<Filme> comboFilmesParaSessao;
    private JComboBox<String> comboSalas;
    private JTextField txtDataHora;
    private JButton btnAgendarSessao, btnRemoverSessao;

    private JButton btnDeslogar;

    public TelaAdmin() {
        setTitle("Painel do Administrador");
        ImageIcon iconeAplicacao = new ImageIcon(getClass().getResource("/Recursos/Icons/iconApp.png"));
        setIconImage(iconeAplicacao.getImage());
        setSize(950, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        JLabel lblTituloJanela = new JLabel("Administração do CineManager");
        lblTituloJanela.setFont(UIConstants.TITLE_FONT);
        lblTituloJanela.setForeground(UIConstants.ACCENT_COLOR);
        btnDeslogar = new JButton(new ImageIcon(getClass().getResource("/Recursos/Icons/Logout.png")));
        btnDeslogar.setToolTipText("Deslogar e voltar para a tela de login");
        btnDeslogar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        painelTopo.add(lblTituloJanela, BorderLayout.WEST);
        painelTopo.add(btnDeslogar, BorderLayout.EAST);

        add(painelTopo, BorderLayout.NORTH);
        JTabbedPane abas = new JTabbedPane();
        abas.setFont(UIConstants.MAIN_FONT);

        JPanel painelGerenciarFilmes = criarPainelGerenciarFilmes();
        abas.addTab("Gerenciar Filmes", new ImageIcon(getClass().getResource("/Recursos/Icons/IconsAdmin/Movie.png")), painelGerenciarFilmes, "Gerenciar filmes em cartaz");

        JPanel painelGerenciarSessoes = criarPainelGerenciarSessoes();
        abas.addTab("Gerenciar Sessões", new ImageIcon(getClass().getResource("/Recursos/Icons/IconsAdmin/Calendar.png")), painelGerenciarSessoes, "Agendar e remover sessões");

        add(abas, BorderLayout.CENTER);

        btnNovoFilme.addActionListener(e -> limparFormularioFilme());
        btnSalvarFilme.addActionListener(e -> salvarFilme());
        btnRemoverFilme.addActionListener(e -> removerFilme());
        tabelaFilmes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabelaFilmes.getSelectedRow() != -1) {
                preencherFormularioComLinhaSelecionada();
            }
        });
        btnEscolherImagem.addActionListener(e -> escolherImagem());
        btnAgendarSessao.addActionListener(e -> agendarSessao());
        btnRemoverSessao.addActionListener(e -> removerSessao());
        btnDeslogar.addActionListener(e -> deslogar());
        preencherTabelaFilmes();
        preencherTabelaSessoes();
    }

    private void deslogar() {
        this.dispose();
        new TelaLogin().setVisible(true);
    }

    private JPanel criarPainelGerenciarFilmes() {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel painelFormulario = new JPanel(new GridLayout(4, 2, 10, 10));
        painelFormulario.setBorder(BorderFactory.createTitledBorder("Cadastro / Edição de Filme"));
        txtTitulo = new JTextField(20);
        txtGenero = new JTextField(20);
        btnEscolherImagem = new JButton("Escolher Cartaz...");
        lblCaminhoImagem = new JLabel("Nenhum arquivo selecionado.");

        JPanel painelDuracao = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        spnHoras = new JSpinner(new SpinnerNumberModel(2, 0, 10, 1));
        spnMinutos = new JSpinner(new SpinnerNumberModel(10, 0, 59, 1));
        painelDuracao.add(spnHoras);
        painelDuracao.add(new JLabel("h"));
        painelDuracao.add(spnMinutos);
        painelDuracao.add(new JLabel("min"));

        painelFormulario.add(new JLabel("Título:"));
        painelFormulario.add(txtTitulo);
        painelFormulario.add(new JLabel("Gênero:"));
        painelFormulario.add(txtGenero);
        painelFormulario.add(new JLabel("Duração:"));
        painelFormulario.add(painelDuracao);
        painelFormulario.add(btnEscolherImagem);
        painelFormulario.add(lblCaminhoImagem);

        String[] colunas = {"Título", "Gênero", "Duração"};
        modeloTabelaFilmes = new DefaultTableModel(colunas, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        tabelaFilmes = new JTable(modeloTabelaFilmes);
        tabelaFilmes.getTableHeader().setFont(UIConstants.BOLD_FONT);
        JScrollPane painelTabela = new JScrollPane(tabelaFilmes);
        painelTabela.setBorder(BorderFactory.createTitledBorder("Filmes Cadastrados"));

        JPanel painelAcoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnNovoFilme = new JButton("Novo");
        btnSalvarFilme = new JButton("Salvar");
        btnRemoverFilme = new JButton("Remover");
        painelAcoes.add(btnNovoFilme);
        painelAcoes.add(btnSalvarFilme);
        painelAcoes.add(btnRemoverFilme);

        painel.add(painelFormulario, BorderLayout.NORTH);
        painel.add(painelTabela, BorderLayout.CENTER);
        painel.add(painelAcoes, BorderLayout.SOUTH);

        return painel;
    }

    private void preencherTabelaFilmes() {
        modeloTabelaFilmes.setRowCount(0);
        filmeDado.listarTodos().forEach(filme -> modeloTabelaFilmes.addRow(new Object[]{filme.getTitulo(), filme.getGenero(), FormatadorUtil.formatarDuracao(filme.getDuracaoMinutos())}));
        atualizarComboFilmes();
    }

    private void limparFormularioFilme() {
        txtTitulo.setText("");
        txtGenero.setText("");
        spnHoras.setValue(0);
        spnMinutos.setValue(0);
        lblCaminhoImagem.setText("Nenhum arquivo selecionado.");
        txtTitulo.setEditable(true);
        tabelaFilmes.clearSelection();
    }

    private void preencherFormularioComLinhaSelecionada() {
        String titulo = (String) tabelaFilmes.getValueAt(tabelaFilmes.getSelectedRow(), 0);
        filmeDado.buscar(titulo).ifPresent(filme -> {
            txtTitulo.setText(filme.getTitulo());
            txtGenero.setText(filme.getGenero());
            int totalMinutos = filme.getDuracaoMinutos();
            spnHoras.setValue(totalMinutos / 60);
            spnMinutos.setValue(totalMinutos % 60);
            lblCaminhoImagem.setText(filme.getCaminhoImagem());
            txtTitulo.setEditable(false);
        });
    }

    private void salvarFilme() {
        if (txtTitulo.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha o título.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            int horas = (int) spnHoras.getValue();
            int minutos = (int) spnMinutos.getValue();
            int duracaoTotalMinutos = (horas * 60) + minutos;

            Filme filme = new Filme(txtTitulo.getText(), txtGenero.getText(), duracaoTotalMinutos, lblCaminhoImagem.getText());

            if (!txtTitulo.isEditable()) {
                filmeDado.atualizar(filme);
                JOptionPane.showMessageDialog(this, "Filme atualizado com sucesso!");
            } else {
                if (filmeDado.buscar(filme.getTitulo()).isPresent()) {
                    JOptionPane.showMessageDialog(this, "Já existe um filme com este título.", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                filmeDado.salvar(filme);
                JOptionPane.showMessageDialog(this, "Filme salvo com sucesso!");
            }
            limparFormularioFilme();
            preencherTabelaFilmes();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ocorreu um erro ao salvar.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void removerFilme() {
        int linhaSelecionada = tabelaFilmes.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um filme na tabela para remover.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String titulo = (String) tabelaFilmes.getValueAt(linhaSelecionada, 0);
        int confirmacao = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja remover o filme '" + titulo + "'?", "Confirmar Remoção", JOptionPane.YES_NO_OPTION);
        if (confirmacao == JOptionPane.YES_OPTION) {
            filmeDado.remover(titulo);
            preencherTabelaFilmes();
            limparFormularioFilme();
        }
    }

    private void escolherImagem() {
        JFileChooser seletor = new JFileChooser();
        if (seletor.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            lblCaminhoImagem.setText(seletor.getSelectedFile().getAbsolutePath());
        }
    }

    private void atualizarComboFilmes() {
        if(comboFilmesParaSessao != null) {
            comboFilmesParaSessao.removeAllItems();
            filmeDado.listarTodos().forEach(comboFilmesParaSessao::addItem);
        }
    }

    private JPanel criarPainelGerenciarSessoes() {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel painelFormulario = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        painelFormulario.setBorder(BorderFactory.createTitledBorder("Agendar Nova Sessão"));
        comboFilmesParaSessao = new JComboBox<>();
        atualizarComboFilmes();
        comboSalas = new JComboBox<>(new String[]{"Sala 1", "Sala 2", "Sala 3", "Sala 4", "Sala VIP"});
        txtDataHora = new JTextField("dd/MM/yyyy HH:mm", 15);
        btnAgendarSessao = new JButton("Agendar");
        painelFormulario.add(new JLabel("Filme:"));
        painelFormulario.add(comboFilmesParaSessao);
        painelFormulario.add(new JLabel("Sala:"));
        painelFormulario.add(comboSalas);
        painelFormulario.add(new JLabel("Data e Hora:"));
        painelFormulario.add(txtDataHora);
        painelFormulario.add(btnAgendarSessao);

        String[] colunas = {"Filme", "Sala", "Horário"};
        modeloTabelaSessoes = new DefaultTableModel(colunas, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        tabelaSessoes = new JTable(modeloTabelaSessoes);
        tabelaSessoes.getTableHeader().setFont(UIConstants.BOLD_FONT);
        JScrollPane painelTabela = new JScrollPane(tabelaSessoes);
        painelTabela.setBorder(BorderFactory.createTitledBorder("Sessões Agendadas"));

        JPanel painelAcao = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnRemoverSessao = new JButton("Remover Sessão Selecionada");
        btnRemoverSessao.setIcon(new ImageIcon(getClass().getResource("/Recursos/Icons/IconsAdmin/Delete.png")));
        painelAcao.add(btnRemoverSessao);

        painel.add(painelFormulario, BorderLayout.NORTH);
        painel.add(painelTabela, BorderLayout.CENTER);
        painel.add(painelAcao, BorderLayout.SOUTH);

        return painel;
    }

    private void preencherTabelaSessoes() {
        modeloTabelaSessoes.setRowCount(0);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm");
        sessaoDAO.listarTodas().forEach(sessao -> modeloTabelaSessoes.addRow(new Object[]{sessao.getFilme().getTitulo(), sessao.getSala(), sessao.getHorario().format(formatter)}));
    }

    private void agendarSessao() {
        Filme filmeSelecionado = (Filme) comboFilmesParaSessao.getSelectedItem();
        if (filmeSelecionado == null) {
            JOptionPane.showMessageDialog(this, "Nenhum filme disponível para agendar.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            Sessao novaSessao = new Sessao(filmeSelecionado, (String) comboSalas.getSelectedItem(), LocalDateTime.parse(txtDataHora.getText(), DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
            sessaoDAO.salvar(novaSessao);
            preencherTabelaSessoes();
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Formato de data e hora inválido. Use dd/MM/yyyy HH:mm", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void removerSessao() {
        int linhaSelecionada = tabelaSessoes.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma sessão na tabela para remover.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirmacao = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja remover a sessão selecionada?", "Confirmar Remoção", JOptionPane.YES_NO_OPTION);
        if (confirmacao == JOptionPane.YES_OPTION) {
            Sessao sessaoParaRemover = sessaoDAO.listarTodas().get(linhaSelecionada);
            sessaoDAO.remover(sessaoParaRemover);
            preencherTabelaSessoes();
        }
    }
}