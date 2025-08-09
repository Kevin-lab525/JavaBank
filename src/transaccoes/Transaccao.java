package transaccoes;

import java.util.Date;
import contas.Conta;

public abstract class Transaccao {
    protected Date data;
    protected Conta conta;
    protected double valor;

    public Transaccao(Date data, Conta conta, double valor) {
        this.data = data;
        this.conta = conta;
        this.valor = valor;
    }

    public abstract String mostrar();
    public abstract String obterTipo();

    public Date getData() {
        return data;
    }

    public Conta getConta() {
        return conta;
    }

    public double getValor() {
        return valor;
    }
}


