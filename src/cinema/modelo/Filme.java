package cinema.modelo;

import java.io.Serializable;

public class Filme implements Serializable {
    private static final long serialVersionUID = 1L;

    private String titulo;
    private String genero;
    private int duracaoMinutos;
    private String caminhoImagem;

    public Filme(String titulo, String genero, int duracaoMinutos, String caminhoImagem) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracaoMinutos = duracaoMinutos;
        this.caminhoImagem = caminhoImagem;
    }

    public String getTitulo() { return titulo; }
    public String getGenero() { return genero; }
    public int getDuracaoMinutos() { return duracaoMinutos; }
    public String getCaminhoImagem() { return caminhoImagem; }

    @Override
    public String toString() {
        return this.titulo;
    }
}