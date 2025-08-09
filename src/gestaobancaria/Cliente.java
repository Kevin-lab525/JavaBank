package gestaobancaria;
import java.util.ArrayList;

import contas.Conta;

public class Cliente {
	
	private String nome;
	private int password,userid;
	private boolean ativo;
	ArrayList<Conta> contacliente;
	public void atribuirnome(String nome_cliente){
		
		
		nome = nome_cliente;
		
	}
	
	public String obternome() {
		
		return nome;
	}
	
	public void atribuirpassword(int password_cliente) {
		
		password = password_cliente;
	}
	
	public int obterpassword() {
		
		return password;
	}
	
	public void userid(int userid_cliente) {
		
		userid = userid_cliente;
	}
	
	public int obteruserid() {
		return userid;
	}
	
	public boolean obterInformacoes() {
		System.out.println("Nome: " + nome);
		System.out.println("Userid: " + userid);
		System.out.println("Password: " + password);
		System.out.println("Estado do cliente " + (ativo ? "ativo" : "inativo"));
		return true;
	}
	
	public void ativacliente() {
		ativo = true;
	}
	public void desativacliente() {
		ativo = false;
	}
	public void adicionarConta(Conta conta) {
		
		 contacliente.add(conta);
	        System.out.println("Conta adicionada com sucesso ao cliente " + nome);
	    }

	
	public void obterContas(ArrayList<Conta>contacliente) {
		
		for(Conta deb : contacliente){
			System.out.println(deb.toString());
		}
			for(Conta pr : contacliente) {
				System.out.println(pr.toString());
			}
		
			
	}
	
	 public ArrayList<Conta> obterContas() {
	        return contacliente;}
	 
	 public Conta obterConta(int nib) {
	        for (Conta conta : contacliente) {
	            if (conta.obterNib() == nib) {
	                return conta;
	            }
	        }
	        return null;
	    }
	
	public Cliente(String nome_cliente, int userid_cliente, int password_cliente) {
		nome = nome_cliente;
		userid = userid_cliente;
		password = password_cliente;
		ativo = false;
		contacliente = new ArrayList<Conta>();
	}
	

}
