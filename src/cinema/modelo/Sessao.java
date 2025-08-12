package cinema.modelo;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Sessao implements Serializable {
    private static final long serialVersionUID = 1L;

    public void venderIngressos(int quantidade) {
        if (quantidade <= this.assentosDisponiveis) {
            this.assentosDisponiveis -= quantidade;
        }
    }

    private Filme filme;
    private String sala;
    private LocalDateTime horario;
    private int assentosDisponiveis;

    public Sessao(Filme filme, String sala, LocalDateTime horario) {
        this.filme = filme;
        this.sala = sala;
        this.horario = horario;
        this.assentosDisponiveis = 50;
    }

    public Filme getFilme() { return filme; }
    public String getSala() { return sala; }
    public LocalDateTime getHorario() { return horario; }
    public int getAssentosDisponiveis() { return assentosDisponiveis; }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return String.format("Sala %s | %s | %d assentos disponíveis", sala, horario.format(formatter), assentosDisponiveis);
    }
}