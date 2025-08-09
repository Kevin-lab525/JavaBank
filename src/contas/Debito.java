package contas;
import java.util.Date;
import java.util.Random;

import contas.Conta;


public class Debito extends Conta {
	
	public Debito(double saldoInicial) {
		super(saldoInicial);
	}
	
	public boolean levantar(double valor) {
		
		if(saldo >= valor ) {
			saldo -= valor;
			return true;
		}else {
			System.out.println("Saldo insuficiente");
			return false;
		}
		
	}
	
	public boolean transferir(double valor, Conta contadestino) {
		
		if(saldo >= valor) {
			saldo -= valor;
			contadestino.depositar(valor);
		 return true;
		}else {
			System.out.println("Saldo insuficiente");
			return false;
		}
	}
	public String mostrar() {
		System.out.println("Conta de Débito - NIB: " + nib);
		return "Conta de Débito - NIB: " + nib;
	}
	
	public String mostrarInformacoes() {
		
		System.out.println("Conta de Debito");
		System.out.println("Saldo: " + saldo);
		System.out.println("NIB: " + nib);
		System.out.println("Estado da conta: " + activa);
	  return null;	
	}
	
	public void mostrarSaldo() {
		
		System.out.println("Saldo da conta Debito: " + saldo);
	}
	
	public String obterTipo() {
		return "Debito";
		
	}
	
	

}


