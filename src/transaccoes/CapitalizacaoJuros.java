package transaccoes;

import java.util.Date;
import contas.Conta;

public class CapitalizacaoJuros extends Transaccao {

    public CapitalizacaoJuros(Date data, Conta conta, double valor) {
        super(data, conta, valor);
    }

    @Override
    public String mostrar() {
        return "Capitalizacao de Juros - " + data.toLocaleString() + " - " + conta.obterNib() + " - " + valor + "€";
    }

    @Override
    public String obterTipo() {
        return "CapitalizacaoJuros";
    }
}


