package transaccoes;

import java.util.Date;
import contas.Conta;

public class Levantamento extends Transaccao {

    public Levantamento(Date data, Conta conta, double valor) {
        super(data, conta, valor);
    }

    @Override
    public String mostrar() {
        return "Levantamento - " + data.toLocaleString() + " - " + conta.obterNib() + " - " + valor + "€";
    }

    @Override
    public String obterTipo() {
        return "Levantamento";
    }
}


