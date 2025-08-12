package cinema.UI;

import cinema.modelo.Filme;
import javax.swing.*;
import java.awt.*;

public class FilmeListCellRenderer extends JPanel implements ListCellRenderer<Filme> {

    private JLabel lblIcone = new JLabel();
    private JLabel lblTitulo = new JLabel();
    private JLabel lblGenero = new JLabel();
    private JPanel painelTexto;

    public FilmeListCellRenderer() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        painelTexto = new JPanel(new GridLayout(2, 1));

        lblTitulo.setFont(UIConstants.BOLD_FONT);
        lblGenero.setFont(UIConstants.DETAIL_FONT);

        painelTexto.add(lblTitulo);
        painelTexto.add(lblGenero);
        add(lblIcone, BorderLayout.WEST);
        add(painelTexto, BorderLayout.CENTER);
    }

    @Override
    public Component getListCellRendererComponent(JList<? extends Filme> list, Filme filme, int index, boolean isSelected, boolean cellHasFocus) {

        lblTitulo.setText(filme.getTitulo());
        lblGenero.setText(filme.getGenero());

        try {
            ImageIcon icone = new ImageIcon(filme.getCaminhoImagem());
            Image imagemRedimensionada = icone.getImage().getScaledInstance(60, 90, Image.SCALE_SMOOTH);
            lblIcone.setIcon(new ImageIcon(imagemRedimensionada));
        } catch (Exception e) {
            lblIcone.setIcon(null);
            lblIcone.setText("Sem Imagem");
        }

        if (isSelected) {
            setBackground(UIConstants.ACCENT_COLOR);
            painelTexto.setBackground(UIConstants.ACCENT_COLOR);
            lblTitulo.setForeground(Color.WHITE);
            lblGenero.setForeground(Color.WHITE);
        } else {
            setBackground(list.getBackground());
            painelTexto.setBackground(list.getBackground());
            lblTitulo.setForeground(UIConstants.TEXT_COLOR);
            lblGenero.setForeground(Color.GRAY);
        }

        return this;
    }
}