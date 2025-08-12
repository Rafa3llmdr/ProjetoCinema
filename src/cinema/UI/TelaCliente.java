package cinema.UI;

import cinema.Dados.FilmeDado;
import cinema.Dados.SessaoDado;
import cinema.excecoes.SessaoLotadaExcecao;
import cinema.modelo.Filme;
import cinema.modelo.Sessao;
import cinema.servicos.VendasServico;
import cinema.util.FormatadorUtil;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.List;

public class TelaCliente extends JFrame {

    private FilmeDado filmeDado = new FilmeDado();
    private SessaoDado sessaoDado = new SessaoDado();
    private VendasServico vendasServico = new VendasServico(sessaoDado);
    private JList<Filme> listaFilmes;
    private DefaultListModel<Filme> modeloListaFilmes;
    private JList<Sessao> listaSessoes;
    private DefaultListModel<Sessao> modeloListaSessoes = new DefaultListModel<>();
    private JLabel lblTituloFilme, lblGenero, lblDuracao, lblCartaz;
    private JButton btnComprarIngresso;
    private JButton btnDeslogar;

    public TelaCliente() {
        setTitle("CineManager - Filmes em Cartaz");
        ImageIcon iconeAplicacao = new ImageIcon(getClass().getResource("/Recursos/Icons/iconApp.png"));
        setIconImage(iconeAplicacao.getImage());
        setSize(1024, 768);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        JLabel lblTituloJanela = new JLabel("Bem-vindo ao CineManager");
        lblTituloJanela.setFont(UIConstants.TITLE_FONT);
        lblTituloJanela.setForeground(UIConstants.ACCENT_COLOR);
        btnDeslogar = new JButton(new ImageIcon(getClass().getResource("/Recursos/Icons/Logout.png")));
        btnDeslogar.setToolTipText("Deslogar e voltar para a tela de login");
        btnDeslogar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        painelTopo.add(lblTituloJanela, BorderLayout.WEST);
        painelTopo.add(btnDeslogar, BorderLayout.EAST);

        add(painelTopo, BorderLayout.NORTH);
        modeloListaFilmes = new DefaultListModel<>();
        filmeDado.listarTodos().forEach(modeloListaFilmes::addElement);
        listaFilmes = new JList<>(modeloListaFilmes);
        listaFilmes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaFilmes.setCellRenderer(new FilmeListCellRenderer());
        JScrollPane painelListaFilmes = new JScrollPane(listaFilmes);
        painelListaFilmes.setBorder(BorderFactory.createTitledBorder("Filmes em Cartaz"));
        painelListaFilmes.setPreferredSize(new Dimension(300, 0));

        add(painelListaFilmes, BorderLayout.WEST);
        JPanel painelCentral = new JPanel(new BorderLayout(10,10));
        lblTituloFilme = new JLabel("Selecione um filme na lista à esquerda");
        lblTituloFilme.setFont(UIConstants.TITLE_FONT);
        lblTituloFilme.setHorizontalAlignment(SwingConstants.CENTER);
        lblCartaz = new JLabel();
        lblCartaz.setHorizontalAlignment(SwingConstants.CENTER);
        JPanel painelInfoExtra = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        lblGenero = new JLabel();
        lblDuracao = new JLabel();
        painelInfoExtra.add(lblGenero);
        painelInfoExtra.add(lblDuracao);
        painelCentral.add(lblTituloFilme, BorderLayout.NORTH);
        painelCentral.add(lblCartaz, BorderLayout.CENTER);
        painelCentral.add(painelInfoExtra, BorderLayout.SOUTH);

        add(painelCentral, BorderLayout.CENTER);
        JPanel painelAcoes = new JPanel(new BorderLayout(10, 10));
        listaSessoes = new JList<>(modeloListaSessoes);
        JScrollPane painelListaSessoes = new JScrollPane(listaSessoes);
        painelListaSessoes.setBorder(BorderFactory.createTitledBorder("Escolha uma Sessão"));
        painelAcoes.add(painelListaSessoes, BorderLayout.CENTER);
        btnComprarIngresso = new JButton("Comprar Ingresso");
        btnComprarIngresso.setIcon(new ImageIcon(getClass().getResource("/Recursos/Icons/IconsCliente/Ticket.png")));
        btnComprarIngresso.setEnabled(false);
        btnComprarIngresso.setFont(UIConstants.BOLD_FONT);
        btnComprarIngresso.setCursor(new Cursor(Cursor.HAND_CURSOR));
        JPanel painelBotaoCompra = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        painelBotaoCompra.add(btnComprarIngresso);
        painelAcoes.add(painelBotaoCompra, BorderLayout.EAST);

        add(painelAcoes, BorderLayout.SOUTH);
        listaFilmes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && listaFilmes.getSelectedValue() != null) {
                exibirDetalhesDoFilme(listaFilmes.getSelectedValue());
            }
        });

        listaSessoes.getSelectionModel().addListSelectionListener(e -> btnComprarIngresso.setEnabled(listaSessoes.getSelectedIndex() != -1));
        btnComprarIngresso.addActionListener(e -> comprarIngresso());
        btnDeslogar.addActionListener(e -> deslogar());
    }

    private void deslogar() {
        this.dispose();
        new TelaLogin().setVisible(true);
    }

    private void exibirDetalhesDoFilme(Filme filme) {
        lblTituloFilme.setText(filme.getTitulo());
        lblGenero.setFont(UIConstants.MAIN_FONT);
        lblDuracao.setFont(UIConstants.MAIN_FONT);
        lblGenero.setText("Gênero: " + filme.getGenero());
        lblDuracao.setText("Duração: " + FormatadorUtil.formatarDuracao(filme.getDuracaoMinutos()));

        try {
            ImageIcon icone = new ImageIcon(filme.getCaminhoImagem());
            Image imagemRedimensionada = icone.getImage().getScaledInstance(250, 370, Image.SCALE_SMOOTH);
            lblCartaz.setIcon(new ImageIcon(imagemRedimensionada));
        } catch(Exception e) {
            lblCartaz.setIcon(null);
            lblCartaz.setText("Imagem não encontrada");
        }

        atualizarListaSessoes(filme);
    }

    private void atualizarListaSessoes(Filme filme) {
        modeloListaSessoes.clear();
        List<Sessao> sessoesDoFilme = sessaoDado.buscarPorFilme(filme.getTitulo());
        sessoesDoFilme.forEach(modeloListaSessoes::addElement);
        btnComprarIngresso.setEnabled(false);
    }

    private void comprarIngresso() {
        Sessao sessaoSelecionada = listaSessoes.getSelectedValue();
        Filme filmeSelecionado = listaFilmes.getSelectedValue();

        if (sessaoSelecionada == null || filmeSelecionado == null) {
            return;
        }

        try {
            vendasServico.realizarVenda(sessaoSelecionada, 1);
            JOptionPane.showMessageDialog(this, "Ingresso para '" + filmeSelecionado.getTitulo() + "' comprado com sucesso!", "Compra Efetuada", JOptionPane.INFORMATION_MESSAGE);

            atualizarListaSessoes(filmeSelecionado);

        } catch (SessaoLotadaExcecao ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Sessão Lotada", JOptionPane.ERROR_MESSAGE);
        }
    }
}