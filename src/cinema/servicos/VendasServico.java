package cinema.servicos;

import cinema.Dados.SessaoDado;
import cinema.excecoes.SessaoLotadaExcecao;
import cinema.modelo.Sessao;

public class VendasServico {

    private SessaoDado sessaoDado;

    public VendasServico(SessaoDado sessaoDado) {
        this.sessaoDado = sessaoDado;
    }

    public void realizarVenda(Sessao sessao, int quantidade) throws SessaoLotadaExcecao {
        if (sessao.getAssentosDisponiveis() < quantidade) {
            throw new SessaoLotadaExcecao("Não há assentos suficientes disponíveis nesta sessão.");
        }

        sessao.venderIngressos(quantidade);
        sessaoDado.atualizar(sessao);
    }
}