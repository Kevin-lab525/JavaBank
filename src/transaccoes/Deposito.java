package transaccoes;

import java.util.Date;
import contas.Conta;

public class Deposito extends Transaccao {

    public Deposito(Date data, Conta conta, double valor) {
        super(data, conta, valor);
    }

    @Override
    public String mostrar() {
        return "Deposito - " + data.toLocaleString() + " - " + conta.obterNib() + " - " + valor + "€";
    }

    @Override
    public String obterTipo() {
        return "Deposito";
    }
}


