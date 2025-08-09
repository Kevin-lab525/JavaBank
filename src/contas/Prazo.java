package contas;
import java.util.Date;

import contas.Conta;

public class Prazo extends Conta {
	
double taxaJuro;
Date dataValidade;
double jurosAcumulados;

public Prazo(double saldoInicial, double taxaJuro) {
	super(saldoInicial);
	this.taxaJuro = taxaJuro;
	// Definir data de validade para um ano após a criação
	this.dataValidade = new Date(System.currentTimeMillis() + 365L * 24 * 60 * 60 * 1000);
	this.jurosAcumulados = 0.0;
}
	
	public void aplicarTaxaJuro(double valorMovimentado) {
		long tempoDecorridoMillis = System.currentTimeMillis() - dataCriacao.getTime();
		long validadeMillis = dataValidade.getTime() - dataCriacao.getTime();
		double percentagemTempo = (double) tempoDecorridoMillis / validadeMillis;
		double juroCalculado = valorMovimentado * taxaJuro * percentagemTempo;
		jurosAcumulados += juroCalculado;
	}
		
	public boolean levantar(double valor) {
		
		if(saldo >= valor ) {
			 aplicarTaxaJuro(valor);
			saldo -= valor;
			return true;
		}else {
			System.out.println("Saldo insuficiente");
			return false;
		}
		
	}
	
	public boolean transferir(double valor, Conta contadestino) {
		
		if(saldo >= valor) {
			 aplicarTaxaJuro(valor);
			saldo -= valor;
			contadestino.depositar(valor);
			return true;
		} else {
			System.out.println("Saldo insuficiente");
			return false;
		}
	}
	public String mostrar() {
		System.out.println("Conta a Prazo - NIB: " + nib);
		return "Conta a Prazo - NIB: " + nib;
	}
	
	public String mostrarInformacoes() {
		
		System.out.println("Conta a prazo");
		System.out.println("Saldo: " + saldo);
		System.out.println("NIB: " + nib);
		System.out.println("Estado da conta: " + activa);
		System.out.println("Taxa de Juro: " + taxaJuro);
		System.out.println("Juros Acumulados: " + jurosAcumulados);
		System.out.println("Data de Validade: " + dataValidade);
		return null;
	}
	
	public void mostrarSaldo() {
		
		System.out.println("Saldo da conta prazo: " + saldo);
		System.out.println("Juros Acumulados: " + jurosAcumulados);
	}
	
	public String obterTipo() {
		return "Prazo";
		
	}
}


