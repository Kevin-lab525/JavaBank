package transaccoes;

import java.util.Date;
import contas.Conta;

public class Transferencia extends Transaccao {
    private Conta contaDestino;

    public Transferencia(Date data, Conta contaOrigem, double valor, Conta contaDestino) {
        super(data, contaOrigem, valor);
        this.contaDestino = contaDestino;
    }

    @Override
    public String mostrar() {
        return "Transferencia - " + data.toLocaleString() + " - " + conta.obterNib() + " para " + contaDestino.obterNib() + " - " + valor + "€";
    }

    @Override
    public String obterTipo() {
        return "Transferencia";
    }
}


