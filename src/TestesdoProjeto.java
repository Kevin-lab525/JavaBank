import contas.Conta;


import java.util.ArrayList;
import java.util.Date;

import transaccoes.CapitalizacaoJuros;
import transaccoes.Deposito;
import transaccoes.Levantamento;
import transaccoes.Transaccao;
import transaccoes.Transferencia;
import contas.Conta;
import contas.Debito;
import contas.Prazo;
import gestaobancaria.Cliente;

public class TestesdoProjeto {
	public static void testarClientes(){
		Cliente joao = new Cliente("joao",111,222);
		Cliente pedro = new Cliente("pedro",123,456);
		
		System.out.println(joao.obterInformacoes());
		System.out.println(pedro.obterInformacoes());
	}
	
	public static void testarContas(){
		Conta deb = new Debito(0);
		Conta pr = new Prazo(0, 0.05);
		

		
		System.out.println("Saldo da conta debito " + deb.obterSaldo());
		deb.depositar(500);
		deb.levantar(150);		
		System.out.println("Informações conta debito " + deb.mostrarInformacoes());
		System.out.println("Nib da conta " + deb.obterNib());
		deb.transferir(100, pr);
		deb.levantar(1200);
		System.out.println("Saldo da conta debito " + deb.obterSaldo());
		
		System.out.println("Saldo da conta prazo " + pr.obterSaldo());
		pr.depositar(900);
		pr.levantar(400);		
		System.out.println("Saldo pr " + pr.obterSaldo());
		System.out.println("Informa��es conta prazo " + pr.mostrarInformacoes());
		System.out.println("Nib da conta " + pr.obterNib());
		System.out.println("Saldo da conta prazo " + pr.obterSaldo());
	}
	
	
	
	public static void testarContasComClientes(){
		Cliente joao = new Cliente("joao",111,222);
				Conta debito = new Debito(0);
				Conta prazo = new Prazo(0, 0.05);
		  joao.adicionarConta(debito);
		    joao.adicionarConta(prazo);
		    
		    // Obter todas as contas do João
		    ArrayList<Conta> contasjoao = joao.obterContas();
		    
		    // Percorrer todas as contas do João e mostrar as informações
		    for (Conta conta : contasjoao) {
		        System.out.println(conta.mostrarInformacoes());
		    }
		    
		    // Procurar a conta de débito de João pelo NIB
		    Conta contadebitojoao = joao.obterConta(debito.obterNib());
		    
		    if (contadebitojoao != null) {
		        System.out.println("Conta Débito do João encontrada");
		        }
	}
	
	
	public static void testarTransaccoes(){
		Conta deb = new Debito(0);
		Conta deb2 = new Debito(0);
		
		Transaccao dep = new Deposito(new Date(), deb, 500);
		Transaccao lev = new Levantamento(new Date(), deb, 100);		
		Transaccao cap = new CapitalizacaoJuros(new Date(), deb, 25);
		Transaccao transf = new Transferencia(new Date(), deb, 25,deb2);
		
		System.out.println(dep.mostrar());
		System.out.println(lev.mostrar());
		System.out.println(cap.mostrar());
		System.out.println(transf.mostrar());
		System.out.println();
		System.out.println(dep.obterTipo());
		System.out.println(lev.obterTipo());
		System.out.println(cap.obterTipo());
		System.out.println(transf.obterTipo());
	}
	
	public static void testarTransaccoesComContas(){
		
		Conta deb = new Debito(0);
		Conta deb2 = new Debito(0);
		
		Transaccao dep = new Deposito(new Date(), deb, 500);
		Transaccao lev = new Levantamento(new Date(), deb, 100);		
		Transaccao cap = new CapitalizacaoJuros(new Date(), deb, 25);
		Transaccao transf = new Transferencia(new Date(), deb, 25,deb2);
		
		deb.adicionarTransaccao(dep);
		deb.adicionarTransaccao(lev);
		deb.adicionarTransaccao(cap);
		deb.adicionarTransaccao(transf);
		
		ArrayList<Transaccao> transaccoes = deb.obterTransaccoes();
		
		System.out.println("A conta tem " + transaccoes.size() + " transac��es");
		deb.mostrarExtracto();
	}
	
	public static void testarBancoClientes(){
		Banco.iniciar();
		
		Banco.criarCliente("joao", 123, 456);
		Banco.criarCliente("pedro", 232, 454);
		
		System.out.println("Listar clientes sem criterio \n");
		Banco.listarClientes("");
		
		System.out.println("Listar clientes com criterio 'pedro' \n");
		Banco.listarClientes("pedro");
		
		Cliente cli = Banco.procurarCliente(123);
		System.out.println("Mostrar o cliente com id 123:\n" + cli.obterInformacoes() + "\n"); 
		
		
		Banco.desactivarCliente(123);
		
		System.out.println("Listar clientes ap�s desactiva��o");
		Banco.listarClientes("");		
	}
	
	public static void testarBancoContas(){
		Banco.iniciar();
		
		Banco.criarCliente("joao", 123, 456);
		
		Cliente joao = Banco.procurarCliente(123);
		
		
		Banco.criarConta(joao, 1); //Debito
		Banco.criarConta(joao, 2); //Credito
			
		ArrayList<Conta> contasjoao = joao.obterContas();
		
		for (Conta c:contasjoao){
			System.out.println(c.mostrarInformacoes() + "\n");
		}
	}
	
	public static void testarInteraccaoBanco(){
		Cliente c = new Cliente("joao",123,456);
		
		Conta deb = new Debito(0);
		Conta pr = new Prazo(0, 0.05);
		c.adicionarConta(deb);
		c.adicionarConta(pr);
		InteraccaoBanco.cli =c; 
		
		InteraccaoBanco.processaMenuContas(InteraccaoBanco.cli.obterContas());
	}
		
	public static void main(String[] args) {
		testarClientes();
		testarContas();
		testarContasComClientes();
		testarTransaccoes();
		testarTransaccoesComContas();		
		//testarBancoClientes();
		//testarBancoContas();
		//testarInteraccaoBanco();
	}
}



