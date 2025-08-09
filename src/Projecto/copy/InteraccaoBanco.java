package Projecto.copy;

import java.util.ArrayList;
import java.util.Scanner;

import contas.Conta;
import gestaobancaria.Cliente;

public abstract class InteraccaoBanco {

	protected static Cliente cli; //� medida que os menus avan�am o cliente a ser usado � guardado nesta variavel
	protected static Conta con;//� medida que os menus avan�am a conta a ser usada � guardada nesta variavel
	
	/**
	 * Este metodo está em repetição a mostrar o menu de operações disponiveis numa conta.
	 * Para cada uma das opções existentes e através de um switch solicita a informação
	 * necessaria ao utilizador e invoca os metodos correspondentes.
	 */
	protected static void processaMenuConta(){
		//implementar o codigo deste m�todo
		
		 Scanner sc = new Scanner(System.in);
		    int opcao;
		    
		    do {
		        System.out.println("\n--- Menu de Operações da Conta ---");
		        System.out.println("1. Consultar saldo");
		        System.out.println("2. Depositar");
		        System.out.println("3. Levantar");
		        System.out.println("4. Transferir");
		        System.out.println("5. Sair");
		        System.out.print("Escolha uma opção: ");
		        
		        opcao = sc.nextInt();
		        
		        switch (opcao) {
	            case 1:
	                // Consultar saldo
	                System.out.println("Saldo disponível: " + con.obterSaldo());
	                break;
	            case 2:
	                // Depositar dinheiro
	                System.out.print("Valor a depositar: ");
	                double valorDeposito = sc.nextDouble();
	                con.depositar(valorDeposito);
	                System.out.println("Depósito realizado com sucesso.");
	                break;
	            case 3:
	                // Levantar dinheiro
	                System.out.print("Valor a levantar: ");
	                double valorLevantamento = sc.nextDouble();
	                boolean sucesso = con.levantar(valorLevantamento);
	                if (sucesso) {
	                    System.out.println("Levantamento realizado com sucesso."); 
	                    } else {
	                        System.out.println("Saldo insuficiente.");
	                    }
	                    break;
	                case 4:
	                    // Transferir dinheiro para outra conta (não implementado completamente)
	                    System.out.print("Valor a transferir: ");
	                    double valorTransferencia = sc.nextDouble();
	                    // Implementar lógica de transferência aqui (ex: selecionar conta de destino)
	                    break;
	                case 5:
	                    System.out.println("Voltando ao menu anterior...");
	                    break;
	                default:
	                    System.out.println("Opção inválida.");
	            }
	        } while (opcao != 5);
	}
	
	/**
	 * Este metodo est� em repeti��o a mostrar o menu de contas disponiveis do cliente.
	 * De notar que APENAS AS CONTAS ACTIVAS s�o mostradas.
	 * Ap�s ser seleccionada uma conta � invocado o metodo processaMenuConta referente � conta escolhida
	 * @param contascliente Cliente sobre o qual se quer visualizar as contas
	 */
	protected static void processaMenuContas(ArrayList<Conta> contascliente) {
		//implementar o codigo deste m�todo
	}	
}
