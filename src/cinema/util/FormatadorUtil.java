package cinema.util;

public class FormatadorUtil {

    /**
     * Converte um valor total de minutos para o formato "Xh XXmin".
     * Exemplo: 130 se torna "2h 10min".
     * @param totalMinutos O total de minutos a ser formatado.
     * @return Uma String formatada.
     */
    public static String formatarDuracao(int totalMinutos) {
        if (totalMinutos <= 0) {
            return "N/A";
        }

        int horas = totalMinutos / 60;
        int minutos = totalMinutos % 60;

        return String.format("%dh %02dmin", horas, minutos);
    }
}