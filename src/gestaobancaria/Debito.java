package gestaobancaria;
import java.util.Date;
import java.util.Random;

import contas.Conta;


public class Debito extends Conta {
	
	private String debito;
	
	public  boolean levantar(double valor) {
		
		if(saldo >= valor ) {
			saldo -= valor;
			return true;
		}else {
			if(saldo <= valor) {
				System.out.println("Saldo insuficiente");
				return true;
			}
			return true;
		}
		
	}
	
	public boolean transferir(double valor, Conta contadestino) {
		
		if(saldo >= valor) {
			valor = saldo - valor;
		 ;
		}
		return true;
	}
	public String mostrar() {
		System.out.println("deb");
		return null;
	}
	
	public String mostrarInformacoes() {
		
		System.out.println("Conta de D�bito");
		System.out.println("Saldo: " + saldo);
		System.out.println("NIB: " + nib);
		System.out.println("Estado da conta: " + activa);
		return null;
	}
	
	public void mostrarSaldo() {
		
		System.out.println("Saldo da conta Debito: " + saldo);
	}
	
	public String obterTipo() {
		String deb = debito;
		return deb;
		
	}
	
	

}
